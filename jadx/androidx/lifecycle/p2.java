package androidx.lifecycle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: ViewModelStores.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class p2 {
    private p2() {
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    @Deprecated
    public static n2 a(@androidx.annotation.o0 Fragment fragment) {
        return fragment.getViewModelStore();
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    @Deprecated
    public static n2 b(@androidx.annotation.o0 FragmentActivity fragmentActivity) {
        return fragmentActivity.getViewModelStore();
    }
}