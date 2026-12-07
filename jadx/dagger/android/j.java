package dagger.android;

import android.app.Fragment;
import android.content.Context;

/* JADX INFO: compiled from: DaggerFragment.java */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class j extends Fragment implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96458a;

    @Override // dagger.android.m
    public d<Object> a() {
        return this.f96458a;
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        a.c(this);
        super.onAttach(context);
    }
}