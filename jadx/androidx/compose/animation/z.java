package androidx.compose.animation;

import androidx.compose.animation.core.v4;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import o0.n;

/* JADX INFO: compiled from: AnimateBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\bJ\u001d\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R$\u0010(\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010+\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0016\u0010.\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u00105\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u00102\"\u0004\b3\u00104R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%R\"\u00108\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010%\u001a\u0004\b,\u0010'\"\u0004\b7\u0010\bR/\u0010?\u001a\u0004\u0018\u00010\r2\b\u00109\u001a\u0004\u0018\u00010\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b$\u0010<\"\u0004\b=\u0010>R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010%R\u0013\u0010F\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b)\u0010<R\u0011\u0010H\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\bB\u0010GR\u0013\u0010#\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b:\u0010<¨\u0006I"}, d2 = {"Landroidx/compose/animation/z;", "", "<init>", "()V", "Lo0/g;", "offset", "", "n", "(J)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/animation/y;", "boundsTransform", "Lo0/j;", "a", "(Lkotlinx/coroutines/r0;Landroidx/compose/animation/y;)Lo0/j;", "Lo0/n;", "size", "p", "position", "m", "(JJ)V", "Landroidx/compose/ui/layout/b1;", "lookaheadScope", "Landroidx/compose/ui/layout/t2$a;", "placementScope", "", "directManipulationParentsDirty", "includeMotionFrameOfReference", "o", "(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/t2$a;Lkotlinx/coroutines/r0;ZZLandroidx/compose/animation/y;)V", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/u;", "Landroidx/compose/animation/core/c;", "animatable", "value", "b", "J", "g", "()J", "targetSize", "c", "f", "targetOffset", "d", "Z", "isPending", "Landroidx/compose/animation/g1;", "e", "Landroidx/compose/animation/g1;", "()Landroidx/compose/animation/g1;", "l", "(Landroidx/compose/animation/g1;)V", "lookaheadAnimationVisualDebugHelper", "currentPosition", "k", "currentSize", "<set-?>", "h", "Landroidx/compose/runtime/e5;", "()Lo0/j;", "j", "(Lo0/j;)V", "animatedValue", "", "Landroidx/compose/ui/layout/j0;", "i", "Ljava/util/List;", "directManipulationParents", "additionalOffset", "currentBounds", "()Z", "isIdle", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsTransformDeferredAnimation\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,555:1\n136#2:556\n141#2:557\n136#2:561\n136#2:567\n273#3:558\n278#3:559\n273#3:560\n273#3:566\n85#4:562\n117#4,2:563\n150#5:565\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsTransformDeferredAnimation\n*L\n396#1:556\n402#1:557\n430#1:561\n512#1:567\n412#1:558\n417#1:559\n430#1:560\n512#1:566\n445#1:562\n445#1:563,2\n506#1:565\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f7703k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> f7704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private g1 f7708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f7709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f7710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5 f7711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private List<androidx.compose.ui.layout.j0> f7712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f7713j;

    /* JADX INFO: compiled from: AnimateBoundsModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.BoundsTransformDeferredAnimation$animate$1", f = "AnimateBoundsModifier.kt", i = {}, l = {537}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> f7715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0.j f7716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y f7717d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z f7718e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> cVar, o0.j jVar, y yVar, z zVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7715b = cVar;
            this.f7716c = jVar;
            this.f7717d = yVar;
            this.f7718e = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f7715b, this.f7716c, this.f7717d, this.f7718e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7714a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> cVar = this.f7715b;
                o0.j jVar = this.f7716c;
                y yVar = this.f7717d;
                o0.j jVarC = this.f7718e.c();
                Intrinsics.m(jVarC);
                androidx.compose.animation.core.z0<o0.j> z0VarA = yVar.a(jVarC, this.f7716c);
                this.f7714a = 1;
                if (androidx.compose.animation.core.c.i(cVar, jVar, z0VarA, null, null, this, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public z() {
        n.a aVar = o0.n.f114514b;
        aVar.getClass();
        this.f7705b = o0.n.f114516d;
        g.a aVar2 = o0.g.f114490b;
        aVar2.getClass();
        this.f7706c = o0.g.f114493e;
        aVar2.getClass();
        this.f7709f = o0.g.f114493e;
        aVar.getClass();
        this.f7710g = o0.n.f114516d;
        this.f7711h = y8.g(null, null, 2, null);
        aVar2.getClass();
        this.f7713j = o0.g.f114491c;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final o0.j a(kotlinx.coroutines.r0 r0Var, y yVar) {
        z zVar;
        o0.j jVar;
        long j10 = this.f7706c;
        if ((9223372034707292159L & j10) != o0.d.f114479d) {
            long j11 = this.f7705b;
            if (j11 != o0.d.f114479d) {
                o0.j jVarC = o0.k.c(j10, j11);
                androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> cVar = this.f7704a;
                if (cVar == null) {
                    cVar = new androidx.compose.animation.core.c<>(jVarC, v4.S(o0.j.f114495e), null, null, 12, null);
                }
                this.f7704a = cVar;
                if (this.f7707d) {
                    this.f7707d = false;
                    kotlinx.coroutines.t0 t0Var = kotlinx.coroutines.t0.UNDISPATCHED;
                    a aVar = new a(cVar, jVarC, yVar, this, null);
                    zVar = this;
                    kotlinx.coroutines.k.f(r0Var, null, t0Var, aVar, 1, null);
                } else {
                    zVar = this;
                }
            }
        }
        androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> cVar2 = zVar.f7704a;
        if (cVar2 != null && (jVar = (o0.j) cVar2.v()) != null) {
            return jVar;
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final o0.j b() {
        return (o0.j) this.f7711h.getValue();
    }

    private final void j(o0.j jVar) {
        this.f7711h.setValue(jVar);
    }

    private final void n(long j10) {
        if ((this.f7706c & 9223372034707292159L) != o0.d.f114479d && !androidx.compose.ui.unit.r.k(androidx.compose.ui.unit.s.g(j10), androidx.compose.ui.unit.s.g(this.f7706c))) {
            this.f7707d = true;
        }
        this.f7706c = j10;
        if ((this.f7709f & 9223372034707292159L) == o0.d.f114479d) {
            this.f7709f = j10;
        }
    }

    @qd.m
    public final o0.j c() {
        long j10 = this.f7710g;
        long j11 = this.f7709f;
        if ((9223372034707292159L & j11) == o0.d.f114479d || j10 == o0.d.f114479d) {
            return null;
        }
        return o0.k.c(j11, j10);
    }

    public final long d() {
        return this.f7710g;
    }

    @qd.m
    public final g1 e() {
        return this.f7708e;
    }

    public final long f() {
        return this.f7706c;
    }

    public final long g() {
        return this.f7705b;
    }

    @qd.m
    public final o0.j h() {
        if (i()) {
            return null;
        }
        return b();
    }

    public final boolean i() {
        if (this.f7707d) {
            return false;
        }
        androidx.compose.animation.core.c<o0.j, androidx.compose.animation.core.u> cVar = this.f7704a;
        return cVar == null || !cVar.y();
    }

    public final void k(long j10) {
        this.f7710g = j10;
    }

    public final void l(@qd.m g1 g1Var) {
        this.f7708e = g1Var;
    }

    public final void m(long j10, long j11) {
        this.f7709f = j10;
        this.f7710g = j11;
    }

    public final void o(@qd.l androidx.compose.ui.layout.b1 b1Var, @qd.l t2.a aVar, @qd.l kotlinx.coroutines.r0 r0Var, boolean z10, boolean z11, @qd.l y yVar) {
        androidx.compose.ui.layout.j0 j0VarX = aVar.X();
        if (j0VarX != null) {
            androidx.compose.ui.layout.j0 j0VarT = b1Var.T(aVar);
            o0.g.f114490b.getClass();
            long jV = o0.g.f114491c;
            if (!z11 && z10) {
                List<androidx.compose.ui.layout.j0> arrayList = this.f7712i;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                int i10 = 0;
                androidx.compose.ui.layout.j0 j0VarX0 = j0VarX;
                while (!Intrinsics.g(b1Var.O(j0VarX0), j0VarT)) {
                    if (j0VarX0.P()) {
                        if (arrayList.size() == i10) {
                            arrayList.add(j0VarX0);
                            jV = o0.g.w(jV, androidx.compose.ui.layout.k0.g(j0VarX0));
                        } else if (!Intrinsics.g(arrayList.get(i10), j0VarX0)) {
                            long jV2 = o0.g.v(jV, androidx.compose.ui.layout.k0.g(arrayList.get(i10)));
                            arrayList.set(i10, j0VarX0);
                            jV = o0.g.w(jV2, androidx.compose.ui.layout.k0.g(j0VarX0));
                        }
                        i10++;
                    }
                    j0VarX0 = j0VarX0.x0();
                    if (j0VarX0 == null) {
                        break;
                    }
                }
                int size = arrayList.size() - 1;
                if (i10 <= size) {
                    while (true) {
                        jV = o0.g.v(jV, androidx.compose.ui.layout.k0.g(arrayList.get(size)));
                        arrayList.remove(arrayList.size() - 1);
                        if (size == i10) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
                this.f7712i = arrayList;
            }
            this.f7713j = o0.g.w(this.f7713j, jV);
            n(o0.g.w(androidx.compose.ui.layout.b1.Y(b1Var, j0VarT, j0VarX, 0L, z11, 2, null), this.f7713j));
            j(a(r0Var, yVar).T(this.f7713j ^ (-9223372034707292160L)));
        }
    }

    public final void p(long j10) {
        if (this.f7705b != o0.d.f114479d && !androidx.compose.ui.unit.v.h(androidx.compose.ui.unit.w.d(j10), androidx.compose.ui.unit.w.d(this.f7705b))) {
            this.f7707d = true;
        }
        this.f7705b = j10;
        if (this.f7710g == o0.d.f114479d) {
            this.f7710g = j10;
        }
    }
}