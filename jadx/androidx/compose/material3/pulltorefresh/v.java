package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.v4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.g0;
import androidx.compose.runtime.saveable.h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0010B\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/pulltorefresh/v;", "Landroidx/compose/material3/pulltorefresh/s;", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "anim", "<init>", "(Landroidx/compose/animation/core/c;)V", "()V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "targetValue", "d", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/animation/core/c;", "()F", "distanceFraction", "", "b", "()Z", "isAnimating", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
public final class v implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f26232c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f26234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f26231b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final d0<v, Float> f26233d = g0.e(new t(), new u());

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/pulltorefresh/v$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/pulltorefresh/v;", "", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final d0<v, Float> a() {
            return v.f26233d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private v(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar) {
        this.f26234a = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float h(h0 h0Var, v vVar) {
        return (Float) vVar.f26234a.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v i(float f10) {
        return new v(new androidx.compose.animation.core.c(Float.valueOf(f10), v4.P(FloatCompanionObject.f108300a), null, null, 12, null));
    }

    @Override // androidx.compose.material3.pulltorefresh.s
    public float a() {
        return ((Number) this.f26234a.v()).floatValue();
    }

    @Override // androidx.compose.material3.pulltorefresh.s
    public boolean b() {
        return this.f26234a.y();
    }

    @Override // androidx.compose.material3.pulltorefresh.s
    @qd.m
    public Object c(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f26234a, new Float(0.0f), null, null, null, continuation, 14, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.material3.pulltorefresh.s
    @qd.m
    public Object d(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f26234a.C(new Float(f10), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @Override // androidx.compose.material3.pulltorefresh.s
    @qd.m
    public Object e(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f26234a, new Float(1.0f), null, null, null, continuation, 14, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    public v() {
        this(new androidx.compose.animation.core.c(Float.valueOf(0.0f), v4.P(FloatCompanionObject.f108300a), null, null, 12, null));
    }
}