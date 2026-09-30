package edu.utexas.tacc.tapis.shared.ssh;

import java.util.HashMap;

public class SessionPoolDetails {
    private int keyCount;
    private PolicyDetails policyDetails;
    private SshSessionPoolStats sshSessionPoolStats;
    private HashMap<KeyDetails, PerKeyDetails> perKeyDetails = new HashMap<>();

    public int getKeyCount() {
        return keyCount;
    }

    public void setKeyCount(int keyCount) {
        this.keyCount = keyCount;
    }

    public PolicyDetails getPolicyDetails() {
        return policyDetails;
    }

    public void setPolicyDetails(PolicyDetails policyDetails) {
        this.policyDetails = policyDetails;
    }

    public SshSessionPoolStats getSshSessionPoolStats() {
        return sshSessionPoolStats;
    }

    public void setSshSessionPoolStats(SshSessionPoolStats sshSessionPoolStats) {
        this.sshSessionPoolStats = sshSessionPoolStats;
    }

    public HashMap<KeyDetails, PerKeyDetails> getPerKeyDetails() {
        return perKeyDetails;
    }
}
