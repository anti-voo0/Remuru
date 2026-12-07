package androidx.compose.foundation.text.input.internal.selection;

import androidx.annotation.m1;
import androidx.compose.foundation.text.input.internal.n7;
import androidx.compose.foundation.text.input.internal.p7;
import androidx.compose.foundation.text.input.internal.r3;
import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "proposedCursor", "cursor", "Landroidx/compose/foundation/text/input/internal/n7;", "transformedTextFieldState", "Landroidx/compose/foundation/text/input/internal/selection/c;", "a", "(IILandroidx/compose/foundation/text/input/internal/n7;)J", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n*L\n1#1,587:1\n744#2,23:588\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n*L\n492#1:588,23\n*E\n"})
public final class p0 {

    /* JADX INFO: compiled from: TextPreparedSelection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14428a;

        static {
            int[] iArr = new int[r3.values().length];
            try {
                iArr[r3.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r3.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r3.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[r3.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14428a = iArr;
        }
    }

    @m1
    public static final long a(int i10, int i11, @qd.l n7 n7Var) {
        if (i10 == -1) {
            return c.d(i11);
        }
        boolean z10 = i10 > i11;
        long jZ = n7Var.z(i10);
        long jD = n7Var.D(jZ);
        int i12 = a.f14428a[((t4.h(jZ) && t4.h(jD)) ? r3.Untransformed : (t4.h(jZ) || t4.h(jD)) ? (!t4.h(jZ) || t4.h(jD)) ? r3.Deletion : r3.Insertion : r3.Replacement).ordinal()];
        if (i12 == 1) {
            return c.e(i10, z10 ? p7.Start : p7.End);
        }
        if (i12 == 2) {
            return c.d(i10);
        }
        if (i12 == 3) {
            return z10 ? c.e((int) (jD & 4294967295L), p7.Start) : c.e((int) (jD >> 32), p7.End);
        }
        if (i12 == 4) {
            return z10 ? i10 == ((int) (jD >> 32)) ? c.e(i10, p7.Start) : c.e((int) (jD & 4294967295L), p7.End) : i10 == ((int) (jD & 4294967295L)) ? c.e(i10, p7.End) : c.e((int) (jD >> 32), p7.Start);
        }
        throw new NoWhenBranchMatchedException();
    }
}