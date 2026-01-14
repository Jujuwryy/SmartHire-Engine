package com.george.dto;

import com.george.model.JobMatch;
import java.util.List;

public class JobMatchResponse {

    private List<JobMatch> matches;
    private int totalMatches;

    public JobMatchResponse() {}

    public JobMatchResponse(List<JobMatch> matches) {
        this.matches = matches;
        this.totalMatches = matches != null ? matches.size() : 0;
    }

    public List<JobMatch> getMatches() {
        return matches;
    }

    public void setMatches(List<JobMatch> matches) {
        this.matches = matches;
        this.totalMatches = matches != null ? matches.size() : 0;
    }

    public int getTotalMatches() {
        return totalMatches;
    }
}

