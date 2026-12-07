package androidx.lifecycle;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.k2;

/* JADX INFO: compiled from: ViewModelProviders.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class m2 {

    /* JADX INFO: compiled from: ViewModelProviders.java */
    @Deprecated
    public static class a extends k2.a {
        @Deprecated
        public a(@androidx.annotation.o0 Application application) {
            super(application);
        }
    }

    @Deprecated
    public m2() {
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    @Deprecated
    public static k2 a(@androidx.annotation.o0 Fragment fragment) {
        return new k2(fragment);
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    @Deprecated
    public static k2 b(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 k2.c cVar) {
        if (cVar == null) {
            cVar = fragment.getDefaultViewModelProviderFactory();
        }
        return new k2(fragment.getViewModelStore(), cVar);
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    @Deprecated
    public static k2 c(@androidx.annotation.o0 FragmentActivity fragmentActivity) {
        return new k2(fragmentActivity);
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    @Deprecated
    public static k2 d(@androidx.annotation.o0 FragmentActivity fragmentActivity, @androidx.annotation.q0 k2.c cVar) {
        if (cVar == null) {
            cVar = fragmentActivity.getDefaultViewModelProviderFactory();
        }
        return new k2(fragmentActivity.getViewModelStore(), cVar);
    }
}