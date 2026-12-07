package dagger.android;

import android.app.DialogFragment;
import android.content.Context;

/* JADX INFO: compiled from: DaggerDialogFragment.java */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class h extends DialogFragment implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96456a;

    @Override // dagger.android.m
    public d<Object> a() {
        return this.f96456a;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        a.c(this);
        super.onAttach(context);
    }
}