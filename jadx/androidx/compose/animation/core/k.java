package androidx.compose.animation.core;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: Animation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a5\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0002*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0010\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00162\b\b\u0002\u0010\u000b\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c\" \u0010\"\u001a\u00020\u0004*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/g;", "", "playTimeNanos", "j", "(Landroidx/compose/animation/core/g;J)Ljava/lang/Object;", "Landroidx/compose/animation/core/w4;", "initialValue", "targetValue", "initialVelocity", "Landroidx/compose/animation/core/i3;", "f", "(Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/i3;", "Landroidx/compose/animation/core/n;", "animationSpec", "Landroidx/compose/animation/core/b4;", "typeConverter", "e", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/animation/core/i3;", "Landroidx/compose/animation/core/b1;", "", "Landroidx/compose/animation/core/f0;", "Landroidx/compose/animation/core/r;", "c", "(Landroidx/compose/animation/core/b1;FF)Landroidx/compose/animation/core/f0;", "a", "J", "MillisToNanos", "b", "SecondsToMillis", "i", "(Landroidx/compose/animation/core/g;)J", "durationMillis", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f6703a = 1000000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6704b = 1000;

    public static v a(v vVar) {
        return vVar;
    }

    public static v b(v vVar) {
        return vVar;
    }

    @qd.l
    public static final f0<Float, r> c(@qd.l b1 b1Var, float f10, float f11) {
        h0 h0Var = new h0(b1Var);
        b4<Float, r> b4VarP = v4.P(FloatCompanionObject.f108300a);
        return new f0<>((y4<r>) h0Var.a(b4VarP), b4VarP, Float.valueOf(f10), new r(f11));
    }

    public static /* synthetic */ f0 d(b1 b1Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        return c(b1Var, f10, f11);
    }

    @qd.l
    public static final <T, V extends v> i3<T, V> e(@qd.l n<T> nVar, @qd.l b4<T, V> b4Var, T t10, T t11, T t12) {
        return new i3<>(nVar, b4Var, t10, t11, (v) b4Var.a().invoke(t12));
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY})
    public static final <V extends v> i3<V, V> f(@qd.l w4<V> w4Var, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return new i3<>(w4Var, new c4(new j(), new j()), v10, v11, v12);
    }

    private static final v g(v vVar) {
        return vVar;
    }

    private static final v h(v vVar) {
        return vVar;
    }

    public static final long i(@qd.l g<?, ?> gVar) {
        return gVar.e() / 1000000;
    }

    public static final <T, V extends v> T j(@qd.l g<T, V> gVar, long j10) {
        return (T) gVar.f().b().invoke(gVar.i(j10));
    }
}