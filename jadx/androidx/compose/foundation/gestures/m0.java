package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: BringIntoViewSpec.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\"&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\" \u0010\u000e\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/g6;", "Landroidx/compose/foundation/gestures/k0;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "d", "()V", "LocalBringIntoViewSpec", "b", "Landroidx/compose/foundation/gestures/k0;", "e", "()Landroidx/compose/foundation/gestures/k0;", "f", "PivotBringIntoViewSpec", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<k0> f8851a = new androidx.compose.runtime.h1(new l0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final k0 f8852b = new a();

    /* JADX INFO: compiled from: BringIntoViewSpec.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"androidx/compose/foundation/gestures/m0$a", "Landroidx/compose/foundation/gestures/k0;", "", "offset", "size", "containerSize", "b", "(FFF)F", "F", "e", "()F", "parentFraction", "c", "d", "childFraction", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements k0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f8853b = 0.3f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f8854c;

        a() {
        }

        @Override // androidx.compose.foundation.gestures.k0
        public float b(float f10, float f11, float f12) {
            float fAbs = Math.abs((f11 + f10) - f10);
            boolean z10 = fAbs <= f12;
            float f13 = (this.f8853b * f12) - (this.f8854c * fAbs);
            float f14 = f12 - f13;
            if (z10 && f14 < fAbs) {
                f13 = f12 - fAbs;
            }
            return f10 - f13;
        }

        public final float d() {
            return this.f8854c;
        }

        public final float e() {
            return this.f8853b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 b(androidx.compose.runtime.s0 s0Var) {
        return !((Context) s0Var.T(AndroidCompositionLocals_androidKt.c())).getPackageManager().hasSystemFeature("android.software.leanback") ? k0.f8805a.b() : f8852b;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<k0> c() {
        return f8851a;
    }

    @androidx.compose.foundation.w2
    public static /* synthetic */ void d() {
    }

    @qd.l
    public static final k0 e() {
        return f8852b;
    }

    public static /* synthetic */ void f() {
    }
}