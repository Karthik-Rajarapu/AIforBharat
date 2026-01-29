package com.ai4bharat.revision.model;

import java.time.LocalDate;

public class ConceptMemory {

    private String conceptName;
    private int revisionCount;
    private LocalDate lastRevisedOn;

    public ConceptMemory(String conceptName) {
        this.conceptName = conceptName;
        this.revisionCount = 0;
        this.lastRevisedOn = LocalDate.now();
    }

    public String getConceptName() {
        return conceptName;
    }

    public int getRevisionCount() {
        return revisionCount;
    }

    public LocalDate getLastRevisedOn() {
        return lastRevisedOn;
    }

    public void markRevised() {
        this.revisionCount++;
        this.lastRevisedOn = LocalDate.now();
    }
}
