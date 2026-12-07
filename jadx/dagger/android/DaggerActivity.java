package dagger.android;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.q0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DaggerActivity extends Activity implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96448a;

    @Override // dagger.android.m
    public d<Object> a() {
        return this.f96448a;
    }

    @Override // android.app.Activity
    protected void onCreate(@q0 Bundle savedInstanceState) {
        a.b(this);
        super.onCreate(savedInstanceState);
    }
}