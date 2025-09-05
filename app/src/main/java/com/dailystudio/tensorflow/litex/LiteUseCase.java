package com.dailystudio.tensorflow.litex;

import android.content.Context;
import java.util.List;

public abstract class LiteUseCase<T> {
    protected Context context;
    
    public LiteUseCase(Context context) {
        this.context = context;
    }
    
    public abstract List<Model> createModels();
    public abstract InferenceInfo createInferenceInfo();
    public abstract T runInference(Object inputData);
}
