package dagger.android.support;

import android.content.Context;
import androidx.appcompat.app.q;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.m;

/* JADX INFO: compiled from: DaggerAppCompatDialogFragment.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d extends q implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96465a;

    @Override // dagger.android.m
    public dagger.android.d<Object> a() {
        return this.f96465a;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }
}