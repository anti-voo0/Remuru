package androidx.lifecycle;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import x2.g;

/* JADX INFO: compiled from: ViewTreeViewModelStoreOwner.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/o2;", "viewModelStoreOwner", "", "b", "(Landroid/view/View;Landroidx/lifecycle/o2;)V", "a", "(Landroid/view/View;)Landroidx/lifecycle/o2;", "lifecycle-viewmodel_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ViewTreeViewModelStoreOwner")
public final class s2 {
    @qd.m
    @JvmName(name = "get")
    public static final o2 a(@qd.l View view) {
        Intrinsics.p(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(g.a.f119646a);
            o2 o2Var = tag instanceof o2 ? (o2) tag : null;
            if (o2Var != null) {
                return o2Var;
            }
            Object objA = r1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@qd.l View view, @qd.m o2 o2Var) {
        Intrinsics.p(view, "<this>");
        view.setTag(g.a.f119646a, o2Var);
    }
}