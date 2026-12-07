package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001am\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\u0004\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u001d\u0010\u001e\u001a\u00020\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/p;", "value", "velocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", "f", "(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/v;JJZ)Landroidx/compose/animation/core/p;", "", "Landroidx/compose/animation/core/r;", "velocity", "e", "(Landroidx/compose/animation/core/p;FFJJZ)Landroidx/compose/animation/core/p;", "initialValue", "initialVelocity", "a", "(FFJJZ)Landroidx/compose/animation/core/p;", "Landroidx/compose/animation/core/b4;", "typeConverter", "b", "(Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;JJZ)Landroidx/compose/animation/core/p;", "i", "(Landroidx/compose/animation/core/b4;Ljava/lang/Object;)Landroidx/compose/animation/core/v;", "j", "(Landroidx/compose/animation/core/p;)Z", "isFinished", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1#2:330\n*E\n"})
public final class q {
    @qd.l
    public static final p<Float, r> a(float f10, float f11, long j10, long j11, boolean z10) {
        return new p<>(v4.P(FloatCompanionObject.f108300a), Float.valueOf(f10), new r(f11), j10, j11, z10);
    }

    @qd.l
    public static final <T, V extends v> p<T, V> b(@qd.l b4<T, V> b4Var, T t10, T t11, long j10, long j11, boolean z10) {
        return new p<>(b4Var, t10, b4Var.a().invoke(t11), j10, j11, z10);
    }

    public static /* synthetic */ p c(float f10, float f11, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            j10 = Long.MIN_VALUE;
        }
        if ((i10 & 8) != 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return a(f10, f11, j10, j11, z10);
    }

    public static /* synthetic */ p d(b4 b4Var, Object obj, Object obj2, long j10, long j11, boolean z10, int i10, Object obj3) {
        if ((i10 & 8) != 0) {
            j10 = Long.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        return b(b4Var, obj, obj2, j10, j11, z10);
    }

    @qd.l
    public static final p<Float, r> e(@qd.l p<Float, r> pVar, float f10, float f11, long j10, long j11, boolean z10) {
        return new p<>(pVar.z(), Float.valueOf(f10), new r(f11), j10, j11, z10);
    }

    @qd.l
    public static final <T, V extends v> p<T, V> f(@qd.l p<T, V> pVar, T t10, @qd.m V v10, long j10, long j11, boolean z10) {
        return new p<>(pVar.z(), t10, v10, j10, j11, z10);
    }

    public static /* synthetic */ p g(p pVar, float f10, float f11, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = ((Number) pVar.getValue()).floatValue();
        }
        if ((i10 & 2) != 0) {
            f11 = ((r) pVar.Q()).f();
        }
        if ((i10 & 4) != 0) {
            j10 = pVar.w();
        }
        if ((i10 & 8) != 0) {
            j11 = pVar.c();
        }
        if ((i10 & 16) != 0) {
            z10 = pVar.X();
        }
        boolean z11 = z10;
        long j12 = j11;
        return e(pVar, f10, f11, j10, j12, z11);
    }

    public static /* synthetic */ p h(p pVar, Object obj, v vVar, long j10, long j11, boolean z10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = pVar.getValue();
        }
        if ((i10 & 2) != 0) {
            vVar = w.e(pVar.Q());
        }
        if ((i10 & 4) != 0) {
            j10 = pVar.w();
        }
        if ((i10 & 8) != 0) {
            j11 = pVar.c();
        }
        if ((i10 & 16) != 0) {
            z10 = pVar.X();
        }
        boolean z11 = z10;
        long j12 = j11;
        return f(pVar, obj, vVar, j10, j12, z11);
    }

    @qd.l
    public static final <T, V extends v> V i(@qd.l b4<T, V> b4Var, T t10) {
        V vInvoke = b4Var.a().invoke(t10);
        vInvoke.d();
        return vInvoke;
    }

    public static final boolean j(@qd.l p<?, ?> pVar) {
        return pVar.c() != Long.MIN_VALUE;
    }
}