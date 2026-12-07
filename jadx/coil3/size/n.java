package coil3.size;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;

/* JADX INFO: compiled from: ViewSizeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "T", "view", "", "subtractPadding", "Lcoil3/size/m;", "b", "(Landroid/view/View;Z)Lcoil3/size/m;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n {
    @JvmOverloads
    @qd.l
    public static final <T extends View> m<T> a(@qd.l T t10) {
        return c(t10, false, 2, null);
    }

    @JvmOverloads
    @qd.l
    public static final <T extends View> m<T> b(@qd.l T t10, boolean z10) {
        return new e(t10, z10);
    }

    public static m c(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return new e(view, z10);
    }
}