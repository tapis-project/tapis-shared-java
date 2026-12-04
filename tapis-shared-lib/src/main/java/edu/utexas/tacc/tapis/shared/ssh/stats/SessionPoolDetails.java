package edu.utexas.tacc.tapis.shared.ssh.stats;

import edu.utexas.tacc.tapis.shared.ssh.SshSessionPoolStats;

import java.util.ArrayList;
import java.util.List;

public class SessionPoolDetails {
    private final int keyCount;
    private final PolicyDetails policyDetails;
    private final SshSessionPoolStats sshSessionPoolStats;
    private final List<KeyDetails> perKeyDetails = new ArrayList<>();

    public SessionPoolDetails(PolicyDetails policyDetails, int keyCount, SshSessionPoolStats sshSessionPoolStats) {
        this.keyCount = keyCount;
        this.policyDetails = policyDetails;
        this.sshSessionPoolStats = sshSessionPoolStats;
    }

    public int getKeyCount() {
        return keyCount;
    }

    public PolicyDetails getPolicyDetails() {
        return policyDetails;
    }

    public SshSessionPoolStats getSshSessionPoolStats() {
        return sshSessionPoolStats;
    }

    public List<KeyDetails> getPerKeyDetails() {
        return perKeyDetails;
    }
}
