package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: FloatDecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/animation/core/b1;", "", "startValue", "startVelocity", "Landroidx/compose/animation/core/g;", "Landroidx/compose/animation/core/r;", "a", "(Landroidx/compose/animation/core/b1;FF)Landroidx/compose/animation/core/g;", "F", "ExponentialDecayFriction", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f6504a = -4.2f;

    @qd.l
    public static final g<Float, r> a(@qd.l b1 b1Var, float f10, float f11) {
        return k.c(b1Var, f10, f11);
    }

    public static g b(b1 b1Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        return k.c(b1Var, f10, f11);
    }
}