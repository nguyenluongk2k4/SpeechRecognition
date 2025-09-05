package com.dailystudio.tensorflow.litex.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public abstract class LiteUseCaseActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResId());
        
        Fragment fragment = createBaseFragment();
        if (fragment != null) {
            getSupportFragmentManager().beginTransaction()
                .replace(android.R.id.content, fragment)
                .commit();
        }
    }
    
    protected abstract int getLayoutResId();
    protected abstract Fragment createBaseFragment();
    protected abstract View createResultsView();
    protected abstract void onResultsUpdated(Object results);
    
    protected abstract String getExampleName();
    protected abstract int getExampleIconResource(); 
    protected abstract String getExampleDesc();
    protected abstract int getExampleThumbVideoResource();
    
    protected Fragment findFragment(Class<?> fragmentClass) {
        return getSupportFragmentManager().findFragmentByTag(fragmentClass.getSimpleName());
    }
}
