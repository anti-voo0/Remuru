package androidx.fragment.app;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FragmentManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a7\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\n\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\b¢\u0006\u0004\b\n\u0010\t\u001aA\u0010\f\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "", "allowStateLoss", "Lkotlin/Function1;", "Landroidx/fragment/app/w0;", "", "Lkotlin/ExtensionFunctionType;", "body", "a", "(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;)V", "c", "now", "e", "(Landroidx/fragment/app/FragmentManager;ZZLkotlin/jvm/functions/Function1;)V", "fragment-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class l0 {
    public static final void a(@qd.l FragmentManager fragmentManager, boolean z10, @qd.l Function1<? super w0, Unit> function1) {
        w0 w0VarW = fragmentManager.w();
        function1.invoke(w0VarW);
        if (z10) {
            ((b) w0VarW).X(true, true);
        } else {
            w0VarW.q();
        }
    }

    public static void b(FragmentManager fragmentManager, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        w0 w0VarW = fragmentManager.w();
        function1.invoke(w0VarW);
        if (z10) {
            ((b) w0VarW).X(true, true);
        } else {
            w0VarW.q();
        }
    }

    @androidx.annotation.l0
    public static final void c(@qd.l FragmentManager fragmentManager, boolean z10, @qd.l Function1<? super w0, Unit> function1) {
        w0 w0VarW = fragmentManager.w();
        function1.invoke(w0VarW);
        if (z10) {
            w0VarW.t();
        } else {
            w0VarW.s();
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        w0 w0VarW = fragmentManager.w();
        function1.invoke(w0VarW);
        if (z10) {
            w0VarW.t();
        } else {
            w0VarW.s();
        }
    }

    @Deprecated(message = "Use commit { .. } or commitNow { .. } extensions")
    public static final void e(@qd.l FragmentManager fragmentManager, boolean z10, boolean z11, @qd.l Function1<? super w0, Unit> function1) {
        w0 w0VarW = fragmentManager.w();
        function1.invoke(w0VarW);
        if (z10) {
            if (z11) {
                w0VarW.t();
                return;
            } else {
                w0VarW.s();
                return;
            }
        }
        if (z11) {
            ((b) w0VarW).X(true, true);
        } else {
            w0VarW.q();
        }
    }

    public static void f(FragmentManager fragmentManager, boolean z10, boolean z11, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        w0 w0VarW = fragmentManager.w();
        function1.invoke(w0VarW);
        if (z10) {
            if (z11) {
                w0VarW.t();
                return;
            } else {
                w0VarW.s();
                return;
            }
        }
        if (z11) {
            ((b) w0VarW).X(true, true);
        } else {
            w0VarW.q();
        }
    }
}