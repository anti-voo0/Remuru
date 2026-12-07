package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/aa;", "Landroidx/compose/animation/core/b1;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "", "velocity", "", "g", "(F)D", "f", "(F)F", "initialValue", "initialVelocity", "d", "(FF)F", "", "playTimeNanos", "e", "(JFF)F", "c", "(FF)J", "b", "a", "F", "magicPhysicalCoefficient", "()F", "absVelocityThreshold", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class aa implements androidx.compose.animation.core.b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9758a;

    public aa(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f9758a = eVar.a() * 386.0878f * 160.0f * 0.84f;
    }

    private final double g(float f10) {
        return j.f10071a.a(f10, ua.f10553b * this.f9758a);
    }

    @Override // androidx.compose.animation.core.b1
    public float a() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.b1
    public float b(long j10, float f10, float f11) {
        long jC = c(0.0f, f11);
        return ((j.a.f(j.f10071a.b(jC > 0 ? j10 / jC : 1.0f)) * f(f11)) / jC) * 1.0E9f;
    }

    @Override // androidx.compose.animation.core.b1
    public long c(float f10, float f11) {
        return (long) (Math.exp(g(f11) / ua.f10557f) * 1.0E9d);
    }

    @Override // androidx.compose.animation.core.b1
    public float d(float f10, float f11) {
        return f10 + f(f11);
    }

    @Override // androidx.compose.animation.core.b1
    public float e(long j10, float f10, float f11) {
        long jC = c(0.0f, f11);
        return (j.a.e(j.f10071a.b(jC > 0 ? j10 / jC : 1.0f)) * f(f11)) + f10;
    }

    public final float f(float f10) {
        double dG = g(f10);
        return Math.signum(f10) * ((float) (Math.exp((ua.f10556e / ua.f10557f) * dG) * ((double) (ua.f10553b * this.f9758a))));
    }
}