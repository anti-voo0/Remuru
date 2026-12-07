package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.w0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\b*\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/m4;", "layoutResult", "", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "Landroidx/compose/ui/text/t4;", "previousSelectionRange", "", "isStartOfSelection", "isStartHandle", "Landroidx/compose/foundation/text/selection/f2;", "b", "(Landroidx/compose/ui/text/m4;IIIJZZ)Landroidx/compose/foundation/text/selection/f2;", "Landroidx/compose/foundation/text/selection/r;", "x", "y", "e", "(Landroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)Landroidx/compose/foundation/text/selection/r;", "Landroidx/compose/foundation/text/selection/w0;", "layout", "c", "(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/f2;)Z", "a", "I", "UNASSIGNED_SLOT", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f15492a = -1;

    /* JADX INFO: compiled from: SelectionLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15493a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15493a = iArr;
        }
    }

    @qd.l
    public static final f2 b(@qd.l androidx.compose.ui.text.m4 m4Var, int i10, int i11, int i12, long j10, boolean z10, boolean z11) {
        w0 w0Var;
        if (z10) {
            w0Var = null;
        } else {
            int i13 = (int) (4294967295L & j10);
            w0Var = new w0(new w0.a(e2.a(m4Var, androidx.compose.ui.text.t4.n(j10)), (int) (j10 >> 32), 1L), new w0.a(e2.a(m4Var, i13), i13, 1L), androidx.compose.ui.text.t4.m(j10));
        }
        return new i4(z11, 1, 1, w0Var, new u0(1L, 1, i10, i11, i12, m4Var));
    }

    public static final boolean c(@qd.m w0 w0Var, @qd.m f2 f2Var) {
        if (w0Var == null || f2Var == null) {
            return true;
        }
        if (w0Var.h().h() == w0Var.f().h()) {
            return w0Var.h().g() == w0Var.f().g();
        }
        if ((w0Var.g() ? w0Var.h() : w0Var.f()).g() != 0) {
            return false;
        }
        if (f2Var.j().l() != (w0Var.g() ? w0Var.f() : w0Var.h()).g()) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f108329a = true;
        f2Var.l(new Function1() { // from class: androidx.compose.foundation.text.selection.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i2.d(booleanRef, (u0) obj);
            }
        });
        return booleanRef.f108329a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Ref.BooleanRef booleanRef, u0 u0Var) {
        if (u0Var.c().length() > 0) {
            booleanRef.f108329a = false;
        }
        return Unit.f107790a;
    }

    @qd.l
    public static final r e(@qd.l r rVar, @qd.l r rVar2) {
        int[] iArr = a.f15493a;
        int i10 = iArr[rVar2.ordinal()];
        if (i10 == 1) {
            return r.BEFORE;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return r.AFTER;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i11 = iArr[rVar.ordinal()];
        if (i11 == 1) {
            return r.BEFORE;
        }
        if (i11 == 2) {
            return r.ON;
        }
        if (i11 == 3) {
            return r.AFTER;
        }
        throw new NoWhenBranchMatchedException();
    }
}