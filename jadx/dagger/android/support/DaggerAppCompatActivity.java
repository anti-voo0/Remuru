package dagger.android.support;

import android.os.Bundle;
import androidx.annotation.j0;
import androidx.annotation.o;
import androidx.annotation.q0;
import androidx.appcompat.app.AppCompatActivity;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.m;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DaggerAppCompatActivity extends AppCompatActivity implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96462a;

    public DaggerAppCompatActivity() {
    }

    @Override // dagger.android.m
    public dagger.android.d<Object> a() {
        return this.f96462a;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@q0 Bundle savedInstanceState) {
        dagger.android.a.b(this);
        super.onCreate(savedInstanceState);
    }

    @o
    public DaggerAppCompatActivity(@j0 int contentLayoutId) {
        super(contentLayoutId);
    }
}