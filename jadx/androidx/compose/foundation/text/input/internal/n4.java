package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OffsetMappingCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/input/internal/n4;", "", "<init>", "()V", "", "offset", "", "fromSource", "Landroidx/compose/ui/text/t4;", "a", "(IZ)J", "opOffset", "untransformedLen", "transformedLen", "d", "(IIIIZ)J", "sourceStart", "sourceEnd", "newLength", "", "e", "(III)V", "c", "(I)J", "b", "Landroidx/compose/foundation/text/input/internal/p4;", "[I", "ops", "I", "opsSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOffsetMappingCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OpArray\n*L\n1#1,419:1\n97#2,4:420\n395#3,21:424\n*S KotlinDebug\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n*L\n266#1:420,4\n302#1:424,21\n*E\n"})
public final class n4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14110c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f14111a = new int[30];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14112b;

    private final long a(int i10, boolean z10) {
        int i11;
        int iMax;
        int[] iArr = this.f14111a;
        int i12 = this.f14112b;
        if (i12 < 0) {
            i11 = i10;
            iMax = i11;
        } else if (z10) {
            i11 = i10;
            int iMax2 = i11;
            int i13 = 0;
            while (i13 < i12) {
                int i14 = i13 * 3;
                int i15 = iArr[i14];
                int i16 = iArr[i14 + 1];
                int i17 = iArr[i14 + 2];
                long jD = d(i11, i15, i16, i17, z10);
                long jD2 = d(iMax2, i15, i16, i17, z10);
                int iMin = Math.min(androidx.compose.ui.text.t4.n(jD), (int) (jD2 >> 32));
                iMax2 = Math.max((int) (jD & 4294967295L), (int) (jD2 & 4294967295L));
                i13++;
                i11 = iMin;
            }
            iMax = iMax2;
        } else {
            i11 = i10;
            int i18 = i12 - 1;
            iMax = i11;
            while (-1 < i18) {
                int i19 = i18 * 3;
                int i20 = iArr[i19];
                int i21 = iArr[i19 + 1];
                int i22 = iArr[i19 + 2];
                long jD3 = d(i11, i20, i21, i22, z10);
                long jD4 = d(iMax, i20, i21, i22, z10);
                int iMin2 = Math.min(androidx.compose.ui.text.t4.n(jD3), (int) (jD4 >> 32));
                iMax = Math.max((int) (jD3 & 4294967295L), (int) (jD4 & 4294967295L));
                i18--;
                i11 = iMin2;
            }
        }
        return androidx.compose.ui.text.u4.b(i11, iMax);
    }

    private final long d(int i10, int i11, int i12, int i13, boolean z10) {
        int i14 = z10 ? i12 : i13;
        if (z10) {
            i12 = i13;
        }
        if (i10 < i11) {
            return androidx.compose.ui.text.u4.b(i10, i10);
        }
        if (i10 == i11) {
            return i14 == 0 ? androidx.compose.ui.text.u4.b(i11, i12 + i11) : androidx.compose.ui.text.u4.b(i11, i11);
        }
        if (i10 < i11 + i14) {
            return i12 == 0 ? androidx.compose.ui.text.u4.b(i11, i11) : androidx.compose.ui.text.u4.b(i11, i12 + i11);
        }
        int i15 = (i10 - i14) + i12;
        return androidx.compose.ui.text.u4.b(i15, i15);
    }

    public final long b(int i10) {
        return a(i10, false);
    }

    public final long c(int i10) {
        return a(i10, true);
    }

    public final void e(int i10, int i11, int i12) {
        if (!(i12 >= 0)) {
            androidx.compose.foundation.internal.g.g("Expected newLen to be ≥ 0, was " + i12);
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(iMin, i11) - iMin;
        if (iMax >= 2 || iMax != i12) {
            int i13 = this.f14112b + 1;
            int[] iArr = this.f14111a;
            if (i13 > iArr.length / 3) {
                this.f14111a = p4.d(this.f14111a, Math.max(i13 * 2, (iArr.length / 3) * 2));
            }
            p4.k(this.f14111a, this.f14112b, iMin, iMax, i12);
            this.f14112b = i13;
        }
    }
}