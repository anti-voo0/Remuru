package dagger.android.support;

import android.content.Context;
import androidx.fragment.app.o;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.m;

/* JADX INFO: compiled from: DaggerDialogFragment.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f extends o implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96467a;

    @Override // dagger.android.m
    public dagger.android.d<Object> a() {
        return this.f96467a;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }
}