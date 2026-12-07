package androidx.navigationevent;

import android.view.View;
import androidx.navigationevent.q;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewTreeNavigationEventDispatcherOwner.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/navigationevent/d;", "navigationEventDispatcherOwner", "", "b", "(Landroid/view/View;Landroidx/navigationevent/d;)V", "a", "(Landroid/view/View;)Landroidx/navigationevent/d;", "navigationevent"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ViewTreeNavigationEventDispatcherOwner")
public final class r {
    @qd.m
    @JvmName(name = "get")
    public static final d a(@qd.l View view) {
        Intrinsics.p(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(q.a.f59579a);
            d dVar = tag instanceof d ? (d) tag : null;
            if (dVar != null) {
                return dVar;
            }
            Object objA = r1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@qd.l View view, @qd.m d dVar) {
        Intrinsics.p(view, "<this>");
        view.setTag(q.a.f59579a, dVar);
    }
}