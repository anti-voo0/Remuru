package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.d7;
import androidx.compose.foundation.text.input.internal.e7;
import androidx.compose.foundation.text.input.internal.n7;
import androidx.compose.foundation.text.m4;
import androidx.compose.foundation.text.selection.i3;
import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldMagnifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "selectionState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/ui/unit/v;", "magnifierSize", "Lo0/g;", "a", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;J)J", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n278#2:124\n30#2:130\n65#3:125\n60#4:126\n85#4:129\n53#4,3:131\n23#5:127\n54#6:128\n1#7:134\n*S KotlinDebug\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n*L\n73#1:124\n117#1:130\n89#1:125\n89#1:126\n107#1:129\n117#1:131,3\n89#1:127\n107#1:128\n*E\n"})
public final class h {

    /* JADX INFO: compiled from: TextFieldMagnifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14380a;

        static {
            int[] iArr = new int[m4.values().length];
            try {
                iArr[m4.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m4.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m4.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14380a = iArr;
        }
    }

    public static final long a(@qd.l n7 n7Var, @qd.l a0 a0Var, @qd.l d7 d7Var, long j10) {
        int iN;
        long jQ0 = a0Var.q0();
        if ((9223372034707292159L & jQ0) == o0.d.f114479d || n7Var.w().length() == 0) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        long jH = n7Var.w().h();
        m4 m4VarM0 = a0Var.m0();
        int i10 = m4VarM0 == null ? -1 : a.f14380a[m4VarM0.ordinal()];
        if (i10 == -1) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        if (i10 == 1 || i10 == 2) {
            iN = t4.n(jH);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iN = t4.i(jH);
        }
        androidx.compose.ui.text.m4 m4VarF = d7Var.f();
        if (m4VarF == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jQ0 >> 32));
        int iR = m4VarF.r(iN);
        float fT = m4VarF.t(iR);
        float fU = m4VarF.u(iR);
        float fH = RangesKt.H(fIntBitsToFloat, Math.min(fT, fU), Math.max(fT, fU));
        if (!androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, j10) && Math.abs(fIntBitsToFloat - fH) > ((int) (j10 >> 32)) / 2) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        float fW = m4VarF.w(iR);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((m4VarF.n(iR) - fW) / 2) + fW)) & 4294967295L) | (((long) Float.floatToRawIntBits(fH)) << 32);
        androidx.compose.ui.layout.j0 j0VarK = d7Var.k();
        if (j0VarK != null) {
            if (!j0VarK.z()) {
                j0VarK = null;
            }
            if (j0VarK != null) {
                jFloatToRawIntBits = e7.a(jFloatToRawIntBits, i3.q(j0VarK));
            }
        }
        return e7.c(d7Var, jFloatToRawIntBits);
    }
}