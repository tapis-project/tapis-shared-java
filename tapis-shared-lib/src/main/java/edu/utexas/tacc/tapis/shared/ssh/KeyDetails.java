package edu.utexas.tacc.tapis.shared.ssh;

import java.util.Objects;

public class KeyDetails {
    int keyHash;
    String tenant;
    String host;
    int port;
    String effectiveUserId;
    String connectionMethod;

    public String getTenant() {
        return tenant;
    }

    public void setTenant(String tenant) {
        this.tenant = tenant;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getEffectiveUserId() {
        return effectiveUserId;
    }

    public void setEffectiveUserId(String effectiveUserId) {
        this.effectiveUserId = effectiveUserId;
    }

    public String getConnectionMethod() {
        return connectionMethod;
    }

    public void setConnectionMethod(String connectionMethod) {
        this.connectionMethod = connectionMethod;
    }

    public int getKeyHash() {
        return keyHash;
    }

    public void setKeyHash(int keyHash) {
        this.keyHash = keyHash;
    }

    @Override
    public int hashCode() {
        return keyHash;
    }
}