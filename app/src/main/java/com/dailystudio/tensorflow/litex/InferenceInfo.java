package com.dailystudio.tensorflow.litex;

import java.util.List;

public class InferenceInfo {
    protected long inferenceTime;
    protected long analysisTime;
    
    public InferenceInfo() {
        this.inferenceTime = 0;
        this.analysisTime = 0;
    }
    
    public long getInferenceTime() {
        return inferenceTime;
    }
    
    public void setInferenceTime(long inferenceTime) {
        this.inferenceTime = inferenceTime;
    }
    
    public long getAnalysisTime() {
        return analysisTime;
    }
    
    public void setAnalysisTime(long analysisTime) {
        this.analysisTime = analysisTime;
    }
    
    public List<InferenceInfoItem> toInfoItems() {
        // Override this method in subclasses
        return null;
    }
}
