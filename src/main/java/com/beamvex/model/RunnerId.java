package com.beamvex.model;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import java.io.Serializable;

public class RunnerId implements Serializable {

    private String url;

    private String runnerName;

    public RunnerId(String url, String runnerName) {
        this.url = url;
        this.runnerName = runnerName;
    }

    public RunnerId() {

    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getRunnerName() {
        return runnerName;
    }

    public void setRunnerName(String runnerName) {
        this.runnerName = runnerName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RunnerId other = (RunnerId) obj;
        return new EqualsBuilder()
                .append(url, other.url)
                .append(runnerName, other.runnerName)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder()
                .append(url)
                .append(runnerName)
                .toHashCode();
    }
}
