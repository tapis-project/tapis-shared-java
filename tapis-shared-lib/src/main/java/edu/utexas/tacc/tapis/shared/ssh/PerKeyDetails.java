package edu.utexas.tacc.tapis.shared.ssh;

import java.util.ArrayList;
import java.util.List;

public class PerKeyDetails {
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
