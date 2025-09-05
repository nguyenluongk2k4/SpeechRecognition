package com.dailystudio.tensorflow.litex;

import android.content.Context;

public abstract class Model {
    protected Context context;
    
    public Model(Context context) {
        this.context = context;
    }
    
    public abstract void open();
    public abstract void close();
    public abstract Object runInference(Object inputData);
}
