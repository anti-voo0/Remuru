package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FloatDecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/d1;", "Landroidx/compose/animation/core/b1;", "", "frictionMultiplier", "absVelocityThreshold", "<init>", "(FF)V", "", "playTimeNanos", "initialValue", "initialVelocity", "e", "(JFF)F", "b", "c", "(FF)J", "d", "(FF)F", "a", "F", "()F", "friction", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class d1 implements b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6525c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6527b;

    /* JADX WARN: Illegal instructions before constructor call */
    public d1() {
        float f10 = 0.0f;
        this(f10, f10, 3, null);
    }

    @Override // androidx.compose.animation.core.b1
    public float a() {
        return this.f6526a;
    }

    @Override // androidx.compose.animation.core.b1
    public float b(long j10, float f10, float f11) {
        return f11 * ((float) Math.exp(((j10 / 1000000) / 1000.0f) * this.f6527b));
    }

    @Override // androidx.compose.animation.core.b1
    public long c(float f10, float f11) {
        return ((long) ((((float) Math.log(this.f6526a / Math.abs(f11))) * 1000.0f) / this.f6527b)) * 1000000;
    }

    @Override // androidx.compose.animation.core.b1
    public float d(float f10, float f11) {
        if (Math.abs(f11) <= this.f6526a) {
            return f10;
        }
        double dLog = Math.log(Math.abs(r1 / f11));
        float f12 = this.f6527b;
        return ((f11 / f12) * ((float) Math.exp((((double) f12) * ((dLog / ((double) f12)) * ((double) 1000))) / ((double) 1000.0f)))) + (f10 - (f11 / f12));
    }

    @Override // androidx.compose.animation.core.b1
    public float e(long j10, float f10, float f11) {
        float f12 = this.f6527b;
        return ((f11 / f12) * ((float) Math.exp((f12 * (j10 / 1000000)) / 1000.0f))) + (f10 - (f11 / f12));
    }

    public d1(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f11) {
        this.f6526a = Math.max(1.0E-7f, Math.abs(f11));
        this.f6527b = Math.max(1.0E-4f, f10) * (-4.2f);
    }

    public /* synthetic */ d1(float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 0.1f : f11);
    }
}