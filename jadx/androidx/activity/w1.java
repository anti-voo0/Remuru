package androidx.activity;

import android.view.View;
import androidx.activity.q1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/activity/l1;", "onBackPressedDispatcherOwner", "", "b", "(Landroid/view/View;Landroidx/activity/l1;)V", "a", "(Landroid/view/View;)Landroidx/activity/l1;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ViewTreeOnBackPressedDispatcherOwner")
public final class w1 {
    @qd.m
    @JvmName(name = "get")
    public static final l1 a(@qd.l View view) {
        Intrinsics.p(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(q1.a.f1426b);
            l1 l1Var = tag instanceof l1 ? (l1) tag : null;
            if (l1Var != null) {
                return l1Var;
            }
            Object objA = r1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@qd.l View view, @qd.l l1 onBackPressedDispatcherOwner) {
        Intrinsics.p(view, "<this>");
        Intrinsics.p(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(q1.a.f1426b, onBackPressedDispatcherOwner);
    }
}