package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.ComposeView;
import androidx.savedstate.a;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import u2.a;

/* JADX INFO: compiled from: ComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\"\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\"2\u0010\u001c\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b8@@@X\u0080\u000e¢\u0006\u0012\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/platform/ComposeView$a;", "", "b", "(Landroidx/compose/ui/platform/ComposeView$a;)V", "Landroid/view/View;", "e", "(Landroid/view/View;)Landroid/view/View;", "", "tag", "c", "(Landroid/view/View;I)I", "Landroidx/compose/ui/platform/l1;", "d", "(Landroid/view/View;)Landroidx/compose/ui/platform/l1;", "", "a", "Z", "f", "()Z", "i", "(Z)V", "areWindowInsetsRulersEnabled", "value", "g", "j", "(Landroid/view/View;Landroidx/compose/ui/platform/l1;)V", "h", "(Landroid/view/View;)V", "composeViewContext", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f35489a = true;

    @androidx.compose.ui.q
    public static final void b(@qd.l ComposeView.a aVar) {
        f35489a = false;
    }

    private static final int c(View view, int i10) {
        int i11 = 0;
        int i12 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i10);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i12 = i11;
            }
            i11++;
            Object objA = r1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return i12;
    }

    @qd.m
    @a2
    public static final l1 d(@qd.l View view) {
        return g(e(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View e(View view) {
        if (!view.isAttachedToWindow() || !androidx.compose.ui.f.f32010b) {
            return view;
        }
        int iMin = Math.min(c(view, a.C1316a.f118878a), c(view, a.C0599a.f63036a));
        View view2 = view;
        int i10 = 0;
        View view3 = view2;
        while (view != null) {
            if (i10 == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (g(view) == null) {
                i10++;
                Object objA = r1.b.a(view);
                View view4 = view2;
                view2 = view;
                view = objA instanceof View ? (View) objA : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static final boolean f() {
        return f35489a;
    }

    @qd.m
    public static final l1 g(@qd.l View view) {
        Object tag = view.getTag(i0.b.G);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (l1) weakReference.get();
        }
        return null;
    }

    public static /* synthetic */ void h(View view) {
    }

    public static final void i(boolean z10) {
        f35489a = z10;
    }

    public static final void j(@qd.l View view, @qd.m l1 l1Var) {
        view.setTag(i0.b.G, new WeakReference(l1Var));
    }
}