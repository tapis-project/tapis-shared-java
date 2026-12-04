package edu.utexas.tacc.tapis.shared.ssh.stats;

import java.util.ArrayList;
import java.util.List;

public class ConnectionGroupDetails {
    String status;

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    List<ConnectionContextDetails> connectionContextDetails = new ArrayList<>();

    public List<ConnectionContextDetails> getConnectionContextDetails() {
        return connectionContextDetails;
    }
}
