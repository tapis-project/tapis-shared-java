package edu.utexas.tacc.tapis.shared.s3;

import java.net.URI;
import java.net.URISyntaxException;
import javax.ws.rs.core.UriBuilder;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3ClientBuilder;
import software.amazon.awssdk.services.s3.S3Configuration;
import edu.utexas.tacc.tapis.shared.exceptions.TapisException;
import edu.utexas.tacc.tapis.shared.i18n.MsgUtils;

/**
 * This class represents an S3 connection to a host+bucket.
 */
public class S3Connection implements AutoCloseable
{
  /* ********************************************************************** */
  /*                               Constants                                */
  /* ********************************************************************** */
  private static final Logger log = LoggerFactory.getLogger(S3Connection.class);

  /* ********************************************************************** */
  /*                                Fields                                  */
  /* ********************************************************************** */
  private final S3Client client;

  @Override
  public void close() { if (client != null) client.close(); }

  public S3Connection(String host, int port, String bucketName, String username,
                      String accessKey, String accessSecret)
          throws TapisException
  {
    // Check for missing inputs. This is unlikely, so no need yet to determine which ones.
    if (StringUtils.isBlank(host) || StringUtils.isBlank(bucketName) || StringUtils.isBlank(username) ||
        StringUtils.isBlank(accessKey) || StringUtils.isBlank(accessSecret))
    {
      throw new TapisException(MsgUtils.getMsg("TAPIS_S3_CLIENT_MISSING_INPUT"));
    }

    // Determine the s3 region
    String reg = S3Utils.getS3Region(host);
    Region region;
    //For minio/other S3 compliant APIs, the region is not needed, but it must be set
    if (reg == null) region = Region.US_EAST_1;
    else region = Region.of(reg);

    // Determine endpoint and construct credentials
    AwsCredentials cred;
    URI endpoint;
    // We catch Exception here because AwsBasicCredentials.create() throws various exceptions.
    try
    {
      // Construct endpoint URI and create s3 credential object based on access key and secret.
      endpoint = configEndpoint(host, port);
      cred = AwsBasicCredentials.create(accessKey, accessSecret);
    }
    catch (Exception e)
    {
      String msg = MsgUtils.getMsg("TAPIS_S3_CLIENT_ERR", host, port, bucketName, username, e.getMessage());
      log.warn(msg);
      throw new TapisException(msg, e);
    }
    // If AWS returned null for credentials we cannot go on
    if (cred == null)
    {
      String msg = MsgUtils.getMsg("TAPIS_S3_CLIENT_ERR", host, port, bucketName, username,
                                   "AwsBasicCredentials.create returned null");
      log.warn(msg);
      throw new TapisException(msg);
    }
    S3ClientBuilder builder =
            S3Client.builder().region(region).credentialsProvider(StaticCredentialsProvider.create(cred));

    // For non-AWS use pathStyle = true
    boolean usePathStyle = false;
    // Have to do the endpoint override if it is not an amazon AWS type URI, as is the case for minio, ceph s3.
    if (!S3Utils.isAWSUrl(host))
    {
      usePathStyle = true;
      log.debug(MsgUtils.getMsg("TAPIS_S3_CLIENT_EP_OVER", host, port, bucketName, username, reg, endpoint.toString()));
      builder.endpointOverride(endpoint)
              .serviceConfiguration(S3Configuration.builder().pathStyleAccessEnabled(usePathStyle).build());
    }
    // Log info about client we are building
    log.debug(MsgUtils.getMsg("TAPIS_S3_CLIENT_BUILD", host, port, bucketName, username, reg, usePathStyle, endpoint.toString()));
    // Build the client
    try { client = builder.build(); }
    catch (Exception e)
    {
      String msg = MsgUtils.getMsg("TAPIS_S3_CLIENT_ERR", host, port, bucketName, username, e.getMessage());
      log.warn(msg);
      throw new TapisException(msg, e);
    }
  }

  /**
   * Build a URI using host, scheme, port
   *
   * @param host Host from the System
   * @param port port from the System
   * @return a URI
   * @throws URISyntaxException on error
   */
  URI configEndpoint(String host, int port) throws URISyntaxException
  {
    URI tmpURI = new URI(host);
    // Build a URI setting host, scheme, port
    UriBuilder uriBuilder = UriBuilder.fromUri("");
    uriBuilder.host(tmpURI.getHost()).scheme(tmpURI.getScheme());
    if (port > 0) uriBuilder.port(port);
    if (StringUtils.isBlank(tmpURI.getHost())) uriBuilder.host(host);
    //Make sure there is a scheme, and default to https if not.
    if (StringUtils.isBlank(tmpURI.getScheme())) uriBuilder.scheme("https");
    return uriBuilder.build();
  }

  public S3Client getClient() { return client; }
}