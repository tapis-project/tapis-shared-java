package edu.utexas.tacc.tapis.shared.ssh;

import java.time.Duration;

public class PolicyDetails {
    private Duration cleanupInterval;
    private Duration maxConnectionDuration;
    private Duration maxConnectionIdleTime;
    private Duration maxSessionLifetime;
    private int maxConnectionsPerKey;
    private int maxSessionsPewrConenction;
    private int traceDuringCleanupFrequency;

    public PolicyDetails(SshSessionPoolPolicy policy) {
        this.cleanupInterval = policy.getCleanupInterval();
        this.maxConnectionDuration = policy.getMaxConnectionDuration();
        this.maxConnectionIdleTime = policy.getMaxConnectionIdleTime();
        this. maxSessionLifetime = policy.getMaxSessionLifetime();
        this.maxConnectionsPerKey = policy.getMaxConnectionsPerKey();
        this.maxSessionsPewrConenction = policy.getMaxSessionsPerConnection();
        this.traceDuringCleanupFrequency = policy.getTraceDuringCleanupFrequency();
    }

    public Duration getMaxConnectionDuration() {
        return maxConnectionDuration;
    }

    public void setMaxConnectionDuration(Duration maxConnectionDuration) {
        this.maxConnectionDuration = maxConnectionDuration;
    }

    public Duration getMaxConnectionIdleTime() {
        return maxConnectionIdleTime;
    }

    public void setMaxConnectionIdleTime(Duration maxConnectionIdleTime) {
        this.maxConnectionIdleTime = maxConnectionIdleTime;
    }

    public Duration getMaxSessionLifetime() {
        return maxSessionLifetime;
    }

    public void setMaxSessionLifetime(Duration maxSessionLifetime) {
        this.maxSessionLifetime = maxSessionLifetime;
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

    public Duration getCleanupInterval() {
        return cleanupInterval;
    }

    public void setCleanupInterval(Duration cleanupInterval) {
        this.cleanupInterval = cleanupInterval;
    }
}
