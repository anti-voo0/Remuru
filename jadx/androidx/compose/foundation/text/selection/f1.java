package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.i6;
import androidx.compose.foundation.text.selection.w0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionAdjustment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\t*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0011\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a#\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\"\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/f2;", "Landroidx/compose/foundation/text/selection/u0;", "info", "Landroidx/compose/foundation/text/selection/w0$a;", "previousSelectionAnchor", "l", "(Landroidx/compose/foundation/text/selection/f2;Landroidx/compose/foundation/text/selection/u0;Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/w0$a;", "", "currentRawOffset", "", "isStart", "j", "(Landroidx/compose/foundation/text/selection/u0;IZ)Z", "currentLine", "currentOffset", "otherOffset", "crossed", "k", "(Landroidx/compose/foundation/text/selection/u0;IIIZZ)Landroidx/compose/foundation/text/selection/w0$a;", "layout", "Landroidx/compose/foundation/text/selection/n;", "boundaryFunction", "Landroidx/compose/foundation/text/selection/w0;", "e", "(Landroidx/compose/foundation/text/selection/f2;Landroidx/compose/foundation/text/selection/n;)Landroidx/compose/foundation/text/selection/w0;", "slot", "f", "(Landroidx/compose/foundation/text/selection/u0;ZZILandroidx/compose/foundation/text/selection/n;)Landroidx/compose/foundation/text/selection/w0$a;", "h", "(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/f2;)Landroidx/compose/foundation/text/selection/w0;", "i", "newOffset", "g", "(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/u0;I)Landroidx/compose/foundation/text/selection/w0$a;", "currentRawLine", "anchorSnappedToWordBoundary", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionAdjustment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAdjustment.kt\nandroidx/compose/foundation/text/selection/SelectionAdjustmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
public final class f1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final w0 e(f2 f2Var, n nVar) {
        boolean z10 = f2Var.d() == p.CROSSED;
        return new w0(f(f2Var.h(), z10, true, f2Var.i(), nVar), f(f2Var.g(), z10, false, f2Var.k(), nVar), z10);
    }

    private static final w0.a f(u0 u0Var, boolean z10, boolean z11, int i10, n nVar) {
        int iG = z11 ? u0Var.g() : u0Var.e();
        if (i10 != u0Var.i()) {
            return u0Var.a(iG);
        }
        long jA = nVar.a(u0Var, iG);
        return u0Var.a(z10 ^ z11 ? androidx.compose.ui.text.t4.n(jA) : androidx.compose.ui.text.t4.i(jA));
    }

    private static final w0.a g(w0.a aVar, u0 u0Var, int i10) {
        return w0.a.e(aVar, u0Var.k().c(i10), i10, 0L, 4, null);
    }

    @qd.l
    public static final w0 h(@qd.l w0 w0Var, @qd.l f2 f2Var) {
        if (i2.c(w0Var, f2Var)) {
            return (f2Var.m() > 1 || f2Var.e() == null || f2Var.c().c().length() == 0) ? w0Var : i(w0Var, f2Var);
        }
        return w0Var;
    }

    private static final w0 i(w0 w0Var, f2 f2Var) {
        u0 u0VarC = f2Var.c();
        String strC = u0VarC.c();
        int iG = u0VarC.g();
        int length = strC.length();
        if (iG == 0) {
            int iC = i6.c(strC, 0);
            return f2Var.a() ? w0.e(w0Var, g(w0Var.h(), u0VarC, iC), null, true, 2, null) : w0.e(w0Var, null, g(w0Var.f(), u0VarC, iC), false, 1, null);
        }
        if (iG == length) {
            int iD = i6.d(strC, length);
            return f2Var.a() ? w0.e(w0Var, g(w0Var.h(), u0VarC, iD), null, false, 2, null) : w0.e(w0Var, null, g(w0Var.f(), u0VarC, iD), true, 1, null);
        }
        w0 w0VarE = f2Var.e();
        boolean z10 = w0VarE != null && w0VarE.g();
        int iD2 = f2Var.a() ^ z10 ? i6.d(strC, iG) : i6.c(strC, iG);
        return f2Var.a() ? w0.e(w0Var, g(w0Var.h(), u0VarC, iD2), null, z10, 2, null) : w0.e(w0Var, null, g(w0Var.f(), u0VarC, iD2), z10, 1, null);
    }

    private static final boolean j(u0 u0Var, int i10, boolean z10) {
        if (u0Var.f() == -1) {
            return true;
        }
        if (i10 == u0Var.f()) {
            return false;
        }
        return z10 ^ (u0Var.d() == p.CROSSED) ? i10 < u0Var.f() : i10 > u0Var.f();
    }

    private static final w0.a k(u0 u0Var, int i10, int i11, int i12, boolean z10, boolean z11) {
        long jD = u0Var.k().D(i11);
        int iV = u0Var.k().r(androidx.compose.ui.text.t4.n(jD)) == i10 ? (int) (jD >> 32) : i10 >= u0Var.k().o() ? u0Var.k().v(u0Var.k().o() - 1) : u0Var.k().v(i10);
        int iQ = (int) (jD & 4294967295L);
        if (u0Var.k().r(iQ) != i10) {
            iQ = i10 >= u0Var.k().o() ? androidx.compose.ui.text.m4.q(u0Var.k(), u0Var.k().o() - 1, false, 2, null) : androidx.compose.ui.text.m4.q(u0Var.k(), i10, false, 2, null);
        }
        if (iV == i12) {
            return u0Var.a(iQ);
        }
        if (iQ == i12) {
            return u0Var.a(iV);
        }
        if (!(z10 ^ z11) ? i11 >= iV : i11 > iQ) {
            iV = iQ;
        }
        return u0Var.a(iV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w0.a l(final f2 f2Var, final u0 u0Var, w0.a aVar) {
        final int iG = f2Var.a() ? u0Var.g() : u0Var.e();
        if ((f2Var.a() ? f2Var.i() : f2Var.k()) != u0Var.i()) {
            return u0Var.a(iG);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazyB = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.foundation.text.selection.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(f1.m(u0Var, iG));
            }
        });
        final int iE = f2Var.a() ? u0Var.e() : u0Var.g();
        Lazy lazyB2 = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.foundation.text.selection.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return f1.o(u0Var, iG, iE, f2Var, lazyB);
            }
        });
        if (u0Var.h() != aVar.h()) {
            return (w0.a) lazyB2.getValue();
        }
        int iF = u0Var.f();
        if (iG == iF) {
            return aVar;
        }
        if (((Number) lazyB.getValue()).intValue() != u0Var.k().r(iF)) {
            return (w0.a) lazyB2.getValue();
        }
        int iG2 = aVar.g();
        long jD = u0Var.k().D(iG2);
        return !j(u0Var, iG, f2Var.a()) ? u0Var.a(iG) : (iG2 == androidx.compose.ui.text.t4.n(jD) || iG2 == ((int) (jD & 4294967295L))) ? (w0.a) lazyB2.getValue() : u0Var.a(iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(u0 u0Var, int i10) {
        return u0Var.k().r(i10);
    }

    private static final int n(Lazy<Integer> lazy) {
        return lazy.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w0.a o(u0 u0Var, int i10, int i11, f2 f2Var, Lazy lazy) {
        return k(u0Var, n(lazy), i10, i11, f2Var.a(), f2Var.d() == p.CROSSED);
    }

    private static final w0.a p(Lazy<w0.a> lazy) {
        return lazy.getValue();
    }
}