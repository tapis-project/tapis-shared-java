package edu.utexas.tacc.tapis.shared.ssh.stats;

import java.util.ArrayList;
import java.util.List;

public class ConnectionContextDetails {
    long connectionAge;
    long idleTime;
    boolean expired;
    int activeSshSessionHolders;
    int activeSftpSessionHolders;
    int parkedSftpSessionHolders;
    List<SessionHolderDetails> activeSshSessionHolderDetails = new ArrayList<>();
    List<SessionHolderDetails> activeSftpSessionHolderDetails = new ArrayList<>();
    List<SessionHolderDetails> parkedSftpSessionHolderDetails = new ArrayList<>();

    public long getConnectionAge() {
        return connectionAge;
    }

    public void setConnectionAge(long connectionAge) {
        this.connectionAge = connectionAge;
    }

    public long getIdleTime() {
        return idleTime;
    }

    public void setIdleTime(long idleTime) {
        this.idleTime = idleTime;
    }

    public boolean isExpired() {
        return expired;
    }

    public void setExpired(boolean expired) {
        this.expired = expired;
    }

    public int getActiveSshSessionHolders() {
        return activeSshSessionHolders;
    }

    public void setActiveSshSessionHolders(int activeSshSessionHolders) {
        this.activeSshSessionHolders = activeSshSessionHolders;
    }

    public int getActiveSftpSessionHolders() {
        return activeSftpSessionHolders;
    }

    public void setActiveSftpSessionHolders(int activeSftpSessionHolders) {
        this.activeSftpSessionHolders = activeSftpSessionHolders;
    }

    public int getParkedSftpSessionHolders() {
        return parkedSftpSessionHolders;
    }

    public void setParkedSftpSessionHolders(int parkedSftpSessionHolders) {
        this.parkedSftpSessionHolders = parkedSftpSessionHolders;
    }

    public List<SessionHolderDetails> getActiveSshSessionHolderDetails() {
        return activeSshSessionHolderDetails;
    }

    public List<SessionHolderDetails> getActiveSftpSessionHolderDetails() {
        return activeSftpSessionHolderDetails;
    }

    public List<SessionHolderDetails> getParkedSftpSessionHolderDetails() {
        return parkedSftpSessionHolderDetails;
    }

}
