package androidx.navigation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.navigation.b4;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Navigation.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u00062\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Landroidx/navigation/q3;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "viewId", "Landroidx/navigation/y0;", "k", "(Landroid/app/Activity;I)Landroidx/navigation/y0;", "Landroid/view/View;", "view", "l", "(Landroid/view/View;)Landroidx/navigation/y0;", "resId", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "Landroid/view/View$OnClickListener;", "f", "(ILandroid/os/Bundle;)Landroid/view/View$OnClickListener;", "Landroidx/navigation/e2;", "directions", "g", "(Landroidx/navigation/e2;)Landroid/view/View$OnClickListener;", "controller", "", "q", "(Landroid/view/View;Landroidx/navigation/y0;)V", "m", "p", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q3 f59283a = new q3();

    private q3() {
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final View.OnClickListener e(@androidx.annotation.d0 int i10) {
        return h(i10, null, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final View.OnClickListener f(@androidx.annotation.d0 int i10, @qd.m Bundle bundle) {
        return new n3(i10, bundle);
    }

    @JvmStatic
    @qd.l
    public static final View.OnClickListener g(@qd.l final e2 directions) {
        Intrinsics.p(directions, "directions");
        return new View.OnClickListener() { // from class: androidx.navigation.m3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q3.j(directions, view);
            }
        };
    }

    public static View.OnClickListener h(int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        return new n3(i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(int i10, Bundle bundle, View view) {
        Intrinsics.m(view);
        l(view).c0(i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(e2 e2Var, View view) {
        Intrinsics.m(view);
        l(view).m0(e2Var);
    }

    @JvmStatic
    @qd.l
    public static final y0 k(@qd.l Activity activity, @androidx.annotation.d0 int i10) {
        Intrinsics.p(activity, "activity");
        View viewL = androidx.core.app.b.l(activity, i10);
        Intrinsics.o(viewL, "requireViewById(...)");
        y0 y0VarM = f59283a.m(viewL);
        if (y0VarM != null) {
            return y0VarM;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + i10);
    }

    @JvmStatic
    @qd.l
    public static final y0 l(@qd.l View view) {
        Intrinsics.p(view, "view");
        y0 y0VarM = f59283a.m(view);
        if (y0VarM != null) {
            return y0VarM;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final y0 m(View view) {
        return (y0) SequencesKt.i1(SequencesKt.S1(SequencesKt.t(view, new o3()), new p3()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View n(View it) {
        Intrinsics.p(it, "it");
        Object parent = it.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y0 o(View it) {
        Intrinsics.p(it, "it");
        return f59283a.p(it);
    }

    private final y0 p(View view) {
        Object tag = view.getTag(b4.b.f58669a);
        if (tag instanceof WeakReference) {
            return (y0) ((WeakReference) tag).get();
        }
        if (tag instanceof y0) {
            return (y0) tag;
        }
        return null;
    }

    @JvmStatic
    public static final void q(@qd.l View view, @qd.m y0 y0Var) {
        Intrinsics.p(view, "view");
        view.setTag(b4.b.f58669a, y0Var);
    }
}