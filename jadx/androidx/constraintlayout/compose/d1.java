package androidx.constraintlayout.compose;

import kotlin.Metadata;

/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Landroidx/constraintlayout/compose/d1;", "", "<init>", "()V", "Landroidx/compose/ui/unit/c;", "oldConstraints", "newConstraints", "", "skipCount", "threshold", "", "b", "(JJII)Z", "a", "I", "widthRateCount", "heightRateCount", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37819c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37821b;

    public final boolean a(long j10, long j11, int i10, int i11) {
        if (androidx.compose.ui.unit.c.l(j10) && androidx.compose.ui.unit.c.l(j11)) {
            int iAbs = Math.abs(androidx.compose.ui.unit.c.o(j11) - androidx.compose.ui.unit.c.o(j10));
            if (iAbs >= i11) {
                this.f37821b = 0;
                return true;
            }
            if (iAbs != 0) {
                int i12 = this.f37821b + 1;
                this.f37821b = i12;
                if (i12 > i10) {
                    this.f37821b = 0;
                    return true;
                }
            }
        } else {
            this.f37821b = 0;
        }
        return false;
    }

    public final boolean b(long j10, long j11, int i10, int i11) {
        if (androidx.compose.ui.unit.c.n(j10) && androidx.compose.ui.unit.c.n(j11)) {
            int iAbs = Math.abs(androidx.compose.ui.unit.c.p(j11) - androidx.compose.ui.unit.c.p(j10));
            if (iAbs >= i11) {
                this.f37820a = 0;
                return true;
            }
            if (iAbs != 0) {
                int i12 = this.f37820a + 1;
                this.f37820a = i12;
                if (i12 > i10) {
                    this.f37820a = 0;
                    return true;
                }
            }
        } else {
            this.f37820a = 0;
        }
        return false;
    }
}