package androidx.compose.material.ripple;

import androidx.compose.animation.core.a4;
import androidx.compose.animation.core.v0;
import androidx.compose.animation.f1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: RippleAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\n*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R+\u00100\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R+\u00103\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/¨\u00064"}, d2 = {"Landroidx/compose/material/ripple/m;", "", "Lo0/g;", "origin", "", "radius", "", "bounded", "<init>", "(Lo0/g;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "f", "j", "()V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/h2;", "color", "g", "(Landroidx/compose/ui/graphics/drawscope/f;J)V", "a", "Lo0/g;", "b", "F", "c", "Z", "d", "Ljava/lang/Float;", "startRadius", "e", "targetCenter", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/c;", "animatedAlpha", "animatedRadiusPercent", "animatedCenterPercent", "Lkotlinx/coroutines/x;", "Lkotlinx/coroutines/x;", "finishSignalDeferred", "<set-?>", "Landroidx/compose/runtime/e5;", "l", "()Z", "n", "(Z)V", "finishedFadingIn", "k", "m", "finishRequested", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRippleAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,182:1\n85#2:183\n117#2,2:184\n85#2:186\n117#2,2:187\n225#3,8:189\n272#3,14:197\n*S KotlinDebug\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimation\n*L\n73#1:183\n73#1:184,2\n74#1:186\n74#1:187,2\n150#1:189,8\n150#1:197,14\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f19129l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private o0.g f19130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Float f19133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private o0.g f19134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f19135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f19136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f19137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.x<Unit> f19138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e5 f19139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final e5 f19140k;

    /* JADX INFO: compiled from: RippleAnimation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation", f = "RippleAnimation.kt", i = {}, l = {77, org.objectweb.asm.w.f117724r1, 80}, m = "animate", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f19141a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f19143c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f19141a = obj;
            this.f19143c |= Integer.MIN_VALUE;
            return m.this.f(this);
        }
    }

    /* JADX INFO: compiled from: RippleAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2", f = "RippleAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f19145b;

        /* JADX INFO: compiled from: RippleAnimation.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$1", f = "RippleAnimation.kt", i = {}, l = {org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f19147a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f19148b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f19148b = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f19148b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f19147a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f19148b.f19135f;
                    Float f10 = new Float(1.0f);
                    a4 a4VarT = androidx.compose.animation.core.o.t(75, 0, v0.e(), 2, null);
                    this.f19147a = 1;
                    if (androidx.compose.animation.core.c.i(cVar, f10, a4VarT, null, null, this, 12, null) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material.ripple.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RippleAnimation.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$2", f = "RippleAnimation.kt", i = {}, l = {org.objectweb.asm.w.E1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0145b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f19149a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f19150b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0145b(m mVar, Continuation<? super C0145b> continuation) {
                super(2, continuation);
                this.f19150b = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0145b(this.f19150b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f19149a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f19150b.f19136g;
                    Float f10 = new Float(1.0f);
                    a4 a4VarT = androidx.compose.animation.core.o.t(225, 0, v0.d(), 2, null);
                    this.f19149a = 1;
                    if (androidx.compose.animation.core.c.i(cVar, f10, a4VarT, null, null, this, 12, null) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0145b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: RippleAnimation.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$3", f = "RippleAnimation.kt", i = {}, l = {org.objectweb.asm.w.K1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f19151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f19152b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(m mVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f19152b = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f19152b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f19151a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f19152b.f19137h;
                    Float f10 = new Float(1.0f);
                    a4 a4VarT = androidx.compose.animation.core.o.t(225, 0, v0.e(), 2, null);
                    this.f19151a = 1;
                    if (androidx.compose.animation.core.c.i(cVar, f10, a4VarT, null, null, this, 12, null) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = m.this.new b(continuation);
            bVar.f19145b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f19144a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            r0 r0Var = (r0) this.f19145b;
            kotlinx.coroutines.k.f(r0Var, null, null, new a(m.this, null), 3, null);
            kotlinx.coroutines.k.f(r0Var, null, null, new C0145b(m.this, null), 3, null);
            return kotlinx.coroutines.k.f(r0Var, null, null, new c(m.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super m2> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RippleAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation$fadeOut$2", f = "RippleAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f19154b;

        /* JADX INFO: compiled from: RippleAnimation.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.ripple.RippleAnimation$fadeOut$2$1", f = "RippleAnimation.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f19156a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f19157b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f19157b = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f19157b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f19156a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f19157b.f19135f;
                    Float f10 = new Float(0.0f);
                    a4 a4VarT = androidx.compose.animation.core.o.t(150, 0, v0.e(), 2, null);
                    this.f19156a = 1;
                    if (androidx.compose.animation.core.c.i(cVar, f10, a4VarT, null, null, this, 12, null) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = m.this.new c(continuation);
            cVar.f19154b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f19153a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return kotlinx.coroutines.k.f((r0) this.f19154b, null, null, new a(m.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super m2> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ m(o0.g gVar, float f10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, f10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(Continuation<? super Unit> continuation) {
        Object objG = s0.g(new b(null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object i(Continuation<? super Unit> continuation) {
        Object objG = s0.g(new c(null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean k() {
        return ((Boolean) this.f19140k.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean l() {
        return ((Boolean) this.f19139j.getValue()).booleanValue();
    }

    private final void m(boolean z10) {
        this.f19140k.setValue(Boolean.valueOf(z10));
    }

    private final void n(boolean z10) {
        this.f19139j.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (i(r0) != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@qd.l Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f19143c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f19143c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f19141a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f19143c;
        if (i11 == 0) {
            ResultKt.n(obj);
            aVar.f19143c = 1;
            if (h(aVar) != obj2) {
            }
            return obj2;
        }
        if (i11 == 1) {
            ResultKt.n(obj);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            aVar.f19143c = 3;
        }
        n(true);
        kotlinx.coroutines.x<Unit> xVar = this.f19138i;
        aVar.f19143c = 2;
        if (xVar.f(aVar) != obj2) {
            aVar.f19143c = 3;
        }
        return obj2;
    }

    public final void g(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10) {
        if (this.f19133d == null) {
            this.f19133d = Float.valueOf(n.b(fVar.e()));
        }
        if (this.f19130a == null) {
            this.f19130a = o0.g.d(fVar.d0());
        }
        if (this.f19134e == null) {
            this.f19134e = o0.g.d(o0.h.a(o0.n.t(fVar.e()) / 2.0f, o0.n.m(fVar.e()) / 2.0f));
        }
        float fFloatValue = (!k() || l()) ? ((Number) this.f19135f.v()).floatValue() : 1.0f;
        Float f10 = this.f19133d;
        Intrinsics.m(f10);
        float fR = androidx.compose.ui.util.f.r(f10.floatValue(), this.f19131b, ((Number) this.f19136g.v()).floatValue());
        o0.g gVar = this.f19130a;
        Intrinsics.m(gVar);
        float fQ = o0.g.q(gVar.B());
        o0.g gVar2 = this.f19134e;
        Intrinsics.m(gVar2);
        float fR2 = androidx.compose.ui.util.f.r(fQ, o0.g.q(gVar2.B()), ((Number) this.f19137h.v()).floatValue());
        o0.g gVar3 = this.f19130a;
        Intrinsics.m(gVar3);
        float fS = o0.g.s(gVar3.B());
        o0.g gVar4 = this.f19134e;
        Intrinsics.m(gVar4);
        long jA = o0.h.a(fR2, androidx.compose.ui.util.f.r(fS, o0.g.s(gVar4.B()), ((Number) this.f19137h.v()).floatValue()));
        long jW = h2.w(j10, h2.A(j10) * fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.f19132c) {
            androidx.compose.ui.graphics.drawscope.f.X5(fVar, jW, fR, jA, 0.0f, null, null, 0, 120, null);
            return;
        }
        float fT = o0.n.t(fVar.e());
        float fM = o0.n.m(fVar.e());
        g2.f32486b.getClass();
        int i10 = g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(0.0f, 0.0f, fT, fM, i10);
            androidx.compose.ui.graphics.drawscope.f.X5(fVar, jW, fR, jA, 0.0f, null, null, 0, 120, null);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public final void j() {
        m(true);
        this.f19138i.h(Unit.f107790a);
    }

    private m(o0.g gVar, float f10, boolean z10) {
        this.f19130a = gVar;
        this.f19131b = f10;
        this.f19132c = z10;
        this.f19135f = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
        this.f19136g = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
        this.f19137h = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
        this.f19138i = kotlinx.coroutines.z.b(null);
        Boolean bool = Boolean.FALSE;
        this.f19139j = y8.g(bool, null, 2, null);
        this.f19140k = y8.g(bool, null, 2, null);
    }
}