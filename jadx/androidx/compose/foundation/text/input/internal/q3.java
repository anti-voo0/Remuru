package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ImeEditCommand.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0015\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0015\u0010\u000b\u001a#\u0010\u0016\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0016\u0010\u000b\u001a\u0013\u0010\u0017\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0019\u0010\u000b\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010\"\u001a\u00020\u0005*\u00020 2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020!H\u0001¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u00020\u0005*\u00020 2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0001¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/foundation/text/input/internal/i3;", "", "text", "", "newCursorPosition", "", "h", "(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;I)V", "start", "end", "s", "(Landroidx/compose/foundation/text/input/internal/i3;II)V", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "annotations", "u", "(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;ILjava/util/List;)V", "lengthBeforeCursor", "lengthAfterCursor", "j", "l", "n", "(Landroidx/compose/foundation/text/input/internal/i3;)V", "x", "", "high", "low", "", "r", "(CC)Z", "Landroidx/compose/foundation/text/input/k;", "", "q", "(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;)V", "p", "(Landroidx/compose/foundation/text/input/k;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImeEditCommand.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/ImeEditCommand_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,515:1\n105#2:516\n105#2:517\n101#2,10:533\n101#2,10:543\n97#3,4:518\n97#3,4:529\n25#4,3:522\n32#4,4:525\n*S KotlinDebug\n*F\n+ 1 ImeEditCommand.android.kt\nandroidx/compose/foundation/text/input/internal/ImeEditCommand_androidKt\n*L\n214#1:516\n215#1:517\n415#1:533,10\n416#1:543,10\n306#1:518,4\n352#1:529,4\n320#1:522,3\n327#1:525,4\n*E\n"})
public final class q3 {
    public static Unit g(androidx.compose.foundation.text.input.k kVar) {
        kVar.i();
        return Unit.f107790a;
    }

    public static final void h(@qd.l i3 i3Var, @qd.l final String str, final int i10) {
        i3Var.c(new Function1() { // from class: androidx.compose.foundation.text.input.internal.m3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.i(str, i10, (androidx.compose.foundation.text.input.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, int i10, androidx.compose.foundation.text.input.k kVar) {
        androidx.compose.ui.text.t4 t4VarP = kVar.p();
        if (t4VarP != null) {
            q(kVar, (int) (t4VarP.r() >> 32), (int) (t4VarP.r() & 4294967295L), str);
        } else {
            q(kVar, androidx.compose.ui.text.t4.l(kVar.w()), androidx.compose.ui.text.t4.k(kVar.w()), str);
        }
        int I = RangesKt.I(i10 > 0 ? (r0 + i10) - 1 : (androidx.compose.ui.text.t4.l(kVar.w()) + i10) - str.length(), 0, kVar.r());
        kVar.O(androidx.compose.ui.text.u4.b(I, I));
        return Unit.f107790a;
    }

    public static final void j(@qd.l final i3 i3Var, final int i10, final int i11) {
        i3Var.c(new Function1() { // from class: androidx.compose.foundation.text.input.internal.n3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.k(i10, i11, i3Var, (androidx.compose.foundation.text.input.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(int i10, int i11, i3 i3Var, androidx.compose.foundation.text.input.k kVar) {
        if (!(i10 >= 0 && i11 >= 0)) {
            androidx.compose.foundation.internal.g.g("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
        }
        long jH = i3Var.h(kVar.w());
        int iK = androidx.compose.ui.text.t4.k(jH);
        int iE = iK + i11;
        if (((i11 ^ iE) & (iK ^ iE)) < 0) {
            iE = i3Var.e();
        }
        long jI = i3Var.i(androidx.compose.ui.text.u4.b(androidx.compose.ui.text.t4.k(jH), Math.min(iE, i3Var.e())));
        p(kVar, androidx.compose.ui.text.t4.l(jI), androidx.compose.ui.text.t4.k(jI));
        int iL = androidx.compose.ui.text.t4.l(jH);
        int i12 = iL - i10;
        if (((i10 ^ iL) & (iL ^ i12)) < 0) {
            i12 = 0;
        }
        long jI2 = i3Var.i(androidx.compose.ui.text.u4.b(Math.max(0, i12), androidx.compose.ui.text.t4.l(jH)));
        p(kVar, androidx.compose.ui.text.t4.l(jI2), androidx.compose.ui.text.t4.k(jI2));
        return Unit.f107790a;
    }

    public static final void l(@qd.l i3 i3Var, final int i10, final int i11) {
        i3Var.c(new Function1() { // from class: androidx.compose.foundation.text.input.internal.j3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.m(i10, i11, (androidx.compose.foundation.text.input.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(int i10, int i11, androidx.compose.foundation.text.input.k kVar) {
        int i12 = 0;
        if (!(i10 >= 0 && i11 >= 0)) {
            androidx.compose.foundation.internal.g.g("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
        }
        int i13 = 0;
        int iL = 0;
        while (true) {
            if (i13 < i10) {
                int i14 = iL + 1;
                if (androidx.compose.ui.text.t4.l(kVar.w()) <= i14) {
                    iL = androidx.compose.ui.text.t4.l(kVar.w());
                    break;
                }
                iL = r(((q4) kVar.e()).b((androidx.compose.ui.text.t4.l(kVar.w()) - i14) - 1), ((q4) kVar.e()).b(androidx.compose.ui.text.t4.l(kVar.w()) - i14)) ? iL + 2 : i14;
                i13++;
            } else {
                break;
            }
        }
        int iR = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            int i15 = iR + 1;
            if (androidx.compose.ui.text.t4.k(kVar.w()) + i15 >= kVar.r()) {
                iR = kVar.r() - androidx.compose.ui.text.t4.k(kVar.w());
                break;
            }
            iR = r(((q4) kVar.e()).b((androidx.compose.ui.text.t4.k(kVar.w()) + i15) - 1), ((q4) kVar.e()).b(androidx.compose.ui.text.t4.k(kVar.w()) + i15)) ? iR + 2 : i15;
            i12++;
        }
        p(kVar, androidx.compose.ui.text.t4.k(kVar.w()), androidx.compose.ui.text.t4.k(kVar.w()) + iR);
        p(kVar, androidx.compose.ui.text.t4.l(kVar.w()) - iL, androidx.compose.ui.text.t4.l(kVar.w()));
        return Unit.f107790a;
    }

    public static final void n(@qd.l i3 i3Var) {
        i3Var.c(new o3());
    }

    private static final Unit o(androidx.compose.foundation.text.input.k kVar) {
        kVar.i();
        return Unit.f107790a;
    }

    @androidx.annotation.m1
    public static final void p(@qd.l androidx.compose.foundation.text.input.k kVar, int i10, int i11) {
        androidx.compose.ui.text.t4 t4VarP = kVar.p();
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        androidx.compose.foundation.text.input.l.b(kVar, iMin, iMax);
        if (t4VarP != null) {
            long jA = androidx.compose.foundation.text.input.l.a(t4VarP.r(), iMin, iMax, 0);
            if (androidx.compose.ui.text.t4.h(jA)) {
                kVar.i();
            } else {
                androidx.compose.foundation.text.input.k.K(kVar, androidx.compose.ui.text.t4.l(jA), androidx.compose.ui.text.t4.k(jA), null, 4, null);
            }
        }
    }

    @androidx.annotation.m1
    public static final void q(@qd.l androidx.compose.foundation.text.input.k kVar, int i10, int i11, @qd.l CharSequence charSequence) {
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i12 = 0;
        int i13 = iMin;
        while (i13 < iMax && i12 < charSequence.length() && charSequence.charAt(i12) == ((q4) kVar.e()).b(i13)) {
            i12++;
            i13++;
        }
        int length = charSequence.length();
        while (iMax > i13 && length > i12) {
            if (charSequence.charAt(length - 1) != ((q4) kVar.e()).b(iMax - 1)) {
                break;
            }
            length--;
            iMax--;
        }
        if (i13 == iMax && i12 == length) {
            kVar.i();
            kVar.h();
        } else {
            kVar.C(i13, iMax, charSequence.subSequence(i12, length));
        }
        int length2 = charSequence.length() + iMin;
        kVar.O(androidx.compose.ui.text.u4.b(length2, length2));
    }

    private static final boolean r(char c10, char c11) {
        return Character.isHighSurrogate(c10) && Character.isLowSurrogate(c11);
    }

    public static final void s(@qd.l final i3 i3Var, final int i10, final int i11) {
        i3Var.c(new Function1() { // from class: androidx.compose.foundation.text.input.internal.p3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.t(i10, i11, i3Var, (androidx.compose.foundation.text.input.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(int i10, int i11, i3 i3Var, androidx.compose.foundation.text.input.k kVar) {
        if (kVar.x()) {
            kVar.i();
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        long jI = i3Var.i(androidx.compose.ui.text.u4.b(i10, i11));
        int I = RangesKt.I(androidx.compose.ui.text.t4.l(jI), 0, kVar.r());
        int I2 = RangesKt.I(androidx.compose.ui.text.t4.k(jI), 0, kVar.r());
        if (I != I2) {
            if (I < I2) {
                androidx.compose.foundation.text.input.k.K(kVar, I, I2, null, 4, null);
            } else {
                androidx.compose.foundation.text.input.k.K(kVar, I2, I, null, 4, null);
            }
        }
        return Unit.f107790a;
    }

    public static final void u(@qd.l i3 i3Var, @qd.l final String str, final int i10, @qd.m final List<f.e<f.a>> list) {
        i3Var.c(new Function1() { // from class: androidx.compose.foundation.text.input.internal.l3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.w(str, list, i10, (androidx.compose.foundation.text.input.k) obj);
            }
        });
    }

    public static /* synthetic */ void v(i3 i3Var, String str, int i10, List list, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            list = null;
        }
        u(i3Var, str, i10, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String str, List list, int i10, androidx.compose.foundation.text.input.k kVar) {
        androidx.compose.ui.text.t4 t4VarP = kVar.p();
        if (t4VarP != null) {
            q(kVar, (int) (t4VarP.r() >> 32), (int) (t4VarP.r() & 4294967295L), str);
            if (str.length() > 0) {
                kVar.J((int) (t4VarP.r() >> 32), str.length() + ((int) (t4VarP.r() >> 32)), list);
            }
        } else {
            int iL = androidx.compose.ui.text.t4.l(kVar.w());
            q(kVar, iL, androidx.compose.ui.text.t4.k(kVar.w()), str);
            if (str.length() > 0) {
                kVar.J(iL, str.length() + iL, list);
            }
        }
        int I = RangesKt.I(i10 > 0 ? (r9 + i10) - 1 : (androidx.compose.ui.text.t4.l(kVar.w()) + i10) - str.length(), 0, kVar.r());
        kVar.O(androidx.compose.ui.text.u4.b(I, I));
        return Unit.f107790a;
    }

    public static final void x(@qd.l final i3 i3Var, final int i10, final int i11) {
        i3Var.c(new Function1() { // from class: androidx.compose.foundation.text.input.internal.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.y(i3Var, i10, i11, (androidx.compose.foundation.text.input.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(i3 i3Var, int i10, int i11, androidx.compose.foundation.text.input.k kVar) {
        long jH = i3Var.h(androidx.compose.ui.text.u4.b(0, kVar.r()));
        int iL = androidx.compose.ui.text.t4.l(jH);
        int iK = androidx.compose.ui.text.t4.k(jH);
        if (i10 < iL) {
            i10 = iL;
        }
        if (i10 <= iK) {
            iK = i10;
        }
        int iL2 = androidx.compose.ui.text.t4.l(jH);
        int iK2 = androidx.compose.ui.text.t4.k(jH);
        if (i11 < iL2) {
            i11 = iL2;
        }
        if (i11 <= iK2) {
            iK2 = i11;
        }
        kVar.O(i3Var.i(androidx.compose.ui.text.u4.b(iK, iK2)));
        return Unit.f107790a;
    }
}