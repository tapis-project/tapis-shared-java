package edu.utexas.tacc.tapis.shared.ssh.stats;

import edu.utexas.tacc.tapis.shared.ssh.SshSessionPoolPolicy;

import java.time.Duration;

public class PolicyDetails {
    private long cleanupIntervalMillis;
    private long maxConnectionDurationMillis;
    private long maxConnectionIdleTimeMillis;
    private long maxSessionLifetimeMillis;
    private int maxConnectionsPerKey;
    private int maxSessionsPewrConenction;
    private int traceDuringCleanupFrequency;

    public PolicyDetails(SshSessionPoolPolicy policy) {
        this.cleanupIntervalMillis = policy.getCleanupInterval().toMillis();
        this.maxConnectionDurationMillis = policy.getMaxConnectionDuration().toMillis();
        this.maxConnectionIdleTimeMillis = policy.getMaxConnectionIdleTime().toMillis();
        this. maxSessionLifetimeMillis = policy.getMaxSessionLifetime().toMillis();
        this.maxConnectionsPerKey = policy.getMaxConnectionsPerKey();
        this.maxSessionsPewrConenction = policy.getMaxSessionsPerConnection();
        this.traceDuringCleanupFrequency = policy.getTraceDuringCleanupFrequency();
    }

    public long getMaxConnectionDurationMillis() {
        return maxConnectionDurationMillis;
    }

    public void setMaxConnectionDurationMillis(long maxConnectionDurationMillis) {
        this.maxConnectionDurationMillis = maxConnectionDurationMillis;
    }

    public long getMaxConnectionIdleTimeMillis() {
        return maxConnectionIdleTimeMillis;
    }

    public void setMaxConnectionIdleTimeMillis(long maxConnectionIdleTime) {
        this.maxConnectionIdleTimeMillis = maxConnectionIdleTimeMillis;
    }

    public long getMaxSessionLifetimeMillis() {
        return maxSessionLifetimeMillis;
    }

    public void setMaxSessionLifetimeMillis(long maxSessionLifetimeMillis) {
        this.maxSessionLifetimeMillis = maxSessionLifetimeMillis;
    }

    public int getMaxConnectionsPerKey() {
        return maxConnectionsPerKey;
    }

    public void setMaxConnectionsPerKey(int maxConnectionsPerKey) {
        this.maxConnectionsPerKey = maxConnectionsPerKey;
    }

    public int getMaxSessionsPewrConenction() {
        return maxSessionsPewrConenction;
    }

    public void setMaxSessionsPewrConenction(int maxSessionsPewrConenction) {
        this.maxSessionsPewrConenction = maxSessionsPewrConenction;
    }

    public int getTraceDuringCleanupFrequency() {
        return traceDuringCleanupFrequency;
    }

    public void setTraceDuringCleanupFrequency(int traceDuringCleanupFrequency) {
        this.traceDuringCleanupFrequency = traceDuringCleanupFrequency;
    }

    public long getCleanupIntervalMillis() {
        return cleanupIntervalMillis;
    }

    public void setCleanupIntervalMillis(long cleanupIntervalMillis) {
        this.cleanupIntervalMillis = cleanupIntervalMillis;
    }
}
