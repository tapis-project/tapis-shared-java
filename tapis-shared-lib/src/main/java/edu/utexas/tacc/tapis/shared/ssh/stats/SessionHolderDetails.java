package edu.utexas.tacc.tapis.shared.ssh.stats;

public class SessionHolderDetails {
    int sessionHolderIdentityHash;
    int sessionIdentityHash;

    public SessionHolderDetails(int sessionHolderIdentityHash, int sessionIdentityHash) {
        this.sessionHolderIdentityHash = sessionHolderIdentityHash;
        this.sessionIdentityHash = sessionIdentityHash;
    }
}
