package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: MotionScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Landroidx/compose/material3/im;", "Lc0/h1;", "value", "Landroidx/compose/animation/core/z0;", "a", "(Landroidx/compose/material3/im;Lc0/h1;)Landroidx/compose/animation/core/z0;", "b", "(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class jm {

    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23887a;

        static {
            int[] iArr = new int[c0.h1.values().length];
            try {
                iArr[c0.h1.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c0.h1.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c0.h1.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c0.h1.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c0.h1.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c0.h1.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f23887a = iArr;
        }
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final <T> androidx.compose.animation.core.z0<T> a(@qd.l im imVar, @qd.l c0.h1 h1Var) {
        switch (a.f23887a[h1Var.ordinal()]) {
            case 1:
                return imVar.e();
            case 2:
                return imVar.a();
            case 3:
                return imVar.b();
            case 4:
                return imVar.f();
            case 5:
                return imVar.d();
            case 6:
                return imVar.c();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @androidx.compose.runtime.j6
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> androidx.compose.animation.core.z0<T> b(@qd.l c0.h1 h1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-19828261, i10, -1, "androidx.compose.material3.value (MotionScheme.kt:288)");
        }
        androidx.compose.animation.core.z0<T> z0VarA = a(qj.f26453a.c(h0Var, 6), h1Var);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return z0VarA;
    }
}