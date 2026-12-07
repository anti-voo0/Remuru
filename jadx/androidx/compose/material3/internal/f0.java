package androidx.compose.material3.internal;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedShape.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010,R$\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010,R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010,¨\u00062"}, d2 = {"Landroidx/compose/material3/internal/f0;", "", "Landroidx/compose/foundation/shape/n;", "shape", "Landroidx/compose/animation/core/z0;", "", "spec", "<init>", "(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;)V", "Lo0/n;", "size", "Landroidx/compose/ui/unit/e;", "density", "r", "(JLandroidx/compose/ui/unit/e;)F", "p", "h", "f", "Landroidx/compose/foundation/shape/e;", "Lkotlinx/coroutines/m2;", "e", "(Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/foundation/shape/n;", "k", "()Landroidx/compose/foundation/shape/n;", "b", "Landroidx/compose/animation/core/z0;", "m", "()Landroidx/compose/animation/core/z0;", "c", "J", "l", "()J", "o", "(J)V", "d", "Landroidx/compose/ui/unit/e;", "j", "()Landroidx/compose/ui/unit/e;", "n", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/c;", "topStart", "topEnd", "g", "bottomStart", "bottomEnd", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f23215i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.n f23216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<Float> f23217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f23218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f23219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f23220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f23221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f23222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f23223h;

    /* JADX INFO: compiled from: AnimatedShape.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeState$animateToShape$2", f = "AnimatedShape.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super kotlinx.coroutines.m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f23225b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.shape.e f23227d;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimatedShape.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeState$animateToShape$2$1", f = "AnimatedShape.kt", i = {}, l = {org.objectweb.asm.w.f117739u1}, m = "invokeSuspend", n = {}, s = {})
        static final class C0176a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23228a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f23229b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.shape.e f23230c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0176a(f0 f0Var, androidx.compose.foundation.shape.e eVar, Continuation<? super C0176a> continuation) {
                super(2, continuation);
                this.f23229b = f0Var;
                this.f23230c = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0176a(this.f23229b, this.f23230c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23228a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f23229b.f23220e;
                    if (cVar != null) {
                        Float f10 = new Float(this.f23230c.j().a(this.f23229b.l(), this.f23229b.j()));
                        androidx.compose.animation.core.z0<Float> z0VarM = this.f23229b.m();
                        this.f23228a = 1;
                        obj = androidx.compose.animation.core.c.i(cVar, f10, z0VarM, null, null, this, 12, null);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0176a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AnimatedShape.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeState$animateToShape$2$2", f = "AnimatedShape.kt", i = {}, l = {org.objectweb.asm.w.f117744v1}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23231a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f23232b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.shape.e f23233c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(f0 f0Var, androidx.compose.foundation.shape.e eVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f23232b = f0Var;
                this.f23233c = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f23232b, this.f23233c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23231a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f23232b.f23221f;
                    if (cVar != null) {
                        Float f10 = new Float(this.f23233c.i().a(this.f23232b.l(), this.f23232b.j()));
                        androidx.compose.animation.core.z0<Float> z0VarM = this.f23232b.m();
                        this.f23231a = 1;
                        obj = androidx.compose.animation.core.c.i(cVar, f10, z0VarM, null, null, this, 12, null);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AnimatedShape.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeState$animateToShape$2$3", f = "AnimatedShape.kt", i = {}, l = {org.objectweb.asm.w.f117749w1}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23234a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f23235b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.shape.e f23236c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(f0 f0Var, androidx.compose.foundation.shape.e eVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f23235b = f0Var;
                this.f23236c = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f23235b, this.f23236c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23234a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f23235b.f23222g;
                    if (cVar != null) {
                        Float f10 = new Float(this.f23236c.h().a(this.f23235b.l(), this.f23235b.j()));
                        androidx.compose.animation.core.z0<Float> z0VarM = this.f23235b.m();
                        this.f23234a = 1;
                        obj = androidx.compose.animation.core.c.i(cVar, f10, z0VarM, null, null, this, 12, null);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AnimatedShape.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeState$animateToShape$2$4", f = "AnimatedShape.kt", i = {}, l = {org.objectweb.asm.w.f117754x1}, m = "invokeSuspend", n = {}, s = {})
        static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23237a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f23238b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.shape.e f23239c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(f0 f0Var, androidx.compose.foundation.shape.e eVar, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f23238b = f0Var;
                this.f23239c = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f23238b, this.f23239c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23237a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f23238b.f23223h;
                    if (cVar != null) {
                        Float f10 = new Float(this.f23239c.g().a(this.f23238b.l(), this.f23238b.j()));
                        androidx.compose.animation.core.z0<Float> z0VarM = this.f23238b.m();
                        this.f23237a = 1;
                        obj = androidx.compose.animation.core.c.i(cVar, f10, z0VarM, null, null, this, 12, null);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.shape.e eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23227d = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = f0.this.new a(this.f23227d, continuation);
            aVar.f23225b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f23224a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f23225b;
            kotlinx.coroutines.k.f(r0Var, null, null, new C0176a(f0.this, this.f23227d, null), 3, null);
            kotlinx.coroutines.k.f(r0Var, null, null, new b(f0.this, this.f23227d, null), 3, null);
            kotlinx.coroutines.k.f(r0Var, null, null, new c(f0.this, this.f23227d, null), 3, null);
            return kotlinx.coroutines.k.f(r0Var, null, null, new d(f0.this, this.f23227d, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super kotlinx.coroutines.m2> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public f0(@qd.l androidx.compose.foundation.shape.n nVar, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f23216a = nVar;
        this.f23217b = z0Var;
        o0.n.f114514b.getClass();
        this.f23218c = o0.n.f114515c;
        this.f23219d = androidx.compose.ui.unit.g.a(0.0f, 0.0f);
    }

    public static /* synthetic */ float g(f0 f0Var, long j10, androidx.compose.ui.unit.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f0Var.f23218c;
        }
        if ((i10 & 2) != 0) {
            eVar = f0Var.f23219d;
        }
        return f0Var.f(j10, eVar);
    }

    public static /* synthetic */ float i(f0 f0Var, long j10, androidx.compose.ui.unit.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f0Var.f23218c;
        }
        if ((i10 & 2) != 0) {
            eVar = f0Var.f23219d;
        }
        return f0Var.h(j10, eVar);
    }

    public static /* synthetic */ float q(f0 f0Var, long j10, androidx.compose.ui.unit.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f0Var.f23218c;
        }
        if ((i10 & 2) != 0) {
            eVar = f0Var.f23219d;
        }
        return f0Var.p(j10, eVar);
    }

    public static /* synthetic */ float s(f0 f0Var, long j10, androidx.compose.ui.unit.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f0Var.f23218c;
        }
        if ((i10 & 2) != 0) {
            eVar = f0Var.f23219d;
        }
        return f0Var.r(j10, eVar);
    }

    @qd.m
    public final Object e(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l Continuation<? super kotlinx.coroutines.m2> continuation) {
        return kotlinx.coroutines.s0.g(new a(eVar, null), continuation);
    }

    public final float f(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarB = this.f23223h;
        if (cVarB == null) {
            cVarB = androidx.compose.animation.core.d.b(this.f23216a.g().a(j10, eVar), 0.0f, 2, null);
            this.f23223h = cVarB;
        }
        return ((Number) cVarB.v()).floatValue();
    }

    public final float h(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarB = this.f23222g;
        if (cVarB == null) {
            cVarB = androidx.compose.animation.core.d.b(this.f23216a.h().a(j10, eVar), 0.0f, 2, null);
            this.f23222g = cVarB;
        }
        return ((Number) cVarB.v()).floatValue();
    }

    @qd.l
    public final androidx.compose.ui.unit.e j() {
        return this.f23219d;
    }

    @qd.l
    public final androidx.compose.foundation.shape.n k() {
        return this.f23216a;
    }

    public final long l() {
        return this.f23218c;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> m() {
        return this.f23217b;
    }

    public final void n(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f23219d = eVar;
    }

    public final void o(long j10) {
        this.f23218c = j10;
    }

    public final float p(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarB = this.f23221f;
        if (cVarB == null) {
            cVarB = androidx.compose.animation.core.d.b(this.f23216a.i().a(j10, eVar), 0.0f, 2, null);
            this.f23221f = cVarB;
        }
        return ((Number) cVarB.v()).floatValue();
    }

    public final float r(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarB = this.f23220e;
        if (cVarB == null) {
            cVarB = androidx.compose.animation.core.d.b(this.f23216a.j().a(j10, eVar), 0.0f, 2, null);
            this.f23220e = cVarB;
        }
        return ((Number) cVarB.v()).floatValue();
    }
}