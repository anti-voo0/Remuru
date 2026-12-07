package dagger.android.support;

import android.content.Context;
import androidx.annotation.j0;
import androidx.annotation.o;
import androidx.fragment.app.Fragment;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.m;

/* JADX INFO: compiled from: DaggerFragment.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h extends Fragment implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    DispatchingAndroidInjector<Object> f96469a;

    public h() {
    }

    @Override // dagger.android.m
    public dagger.android.d<Object> a() {
        return this.f96469a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }

    @o
    public h(@j0 int contentLayoutId) {
        super(contentLayoutId);
    }
}