package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.z3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import o0.g;

/* JADX INFO: compiled from: ScrollExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\t\u001a\u00020\b*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\b2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\u00020\b*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001e\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001e\u0010\u0014\u001a\u00020\u0011*\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/gestures/b5;", "", "value", "Landroidx/compose/animation/core/n;", "animationSpec", "a", "(Landroidx/compose/foundation/gestures/b5;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/l4;", "Lo0/g;", "c", "(Landroidx/compose/foundation/gestures/l4;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Landroidx/compose/foundation/gestures/b5;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Landroidx/compose/foundation/gestures/l4;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/z4;", "scrollPriority", "", "h", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z3 {

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {40}, m = "animateScrollBy", n = {"previousValue"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9509c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9508b = obj;
            this.f9509c |= Integer.MIN_VALUE;
            return z3.a(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f9512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f9513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f9514e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f10, androidx.compose.animation.core.n<Float> nVar, Ref.FloatRef floatRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9512c = f10;
            this.f9513d = nVar;
            this.f9514e = floatRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.FloatRef floatRef, d4 d4Var, float f10, float f11) {
            float f12 = floatRef.f108333a;
            floatRef.f108333a = d4Var.f(f10 - f12) + f12;
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f9512c, this.f9513d, this.f9514e, continuation);
            bVar.f9511b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9510a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final d4 d4Var = (d4) this.f9511b;
                float f10 = this.f9512c;
                androidx.compose.animation.core.n<Float> nVar = this.f9513d;
                final Ref.FloatRef floatRef = this.f9514e;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.a4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return z3.b.n(floatRef, d4Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f9510a = 1;
                if (androidx.compose.animation.core.h3.o(0.0f, f10, 0.0f, nVar, function2, this, 4, null) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((b) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {62}, m = "animateScrollBy-ubNVwUQ", n = {"previousValue"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9517c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9516b = obj;
            this.f9517c |= Integer.MIN_VALUE;
            return z3.c(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/x3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/x3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$4", f = "ScrollExtensions.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<x3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f9520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<o0.g> f9521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f9522e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, androidx.compose.animation.core.n<o0.g> nVar, Ref.LongRef longRef, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9520c = j10;
            this.f9521d = nVar;
            this.f9522e = longRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.LongRef longRef, x3 x3Var, o0.g gVar, o0.g gVar2) {
            longRef.f108335a = o0.g.w(longRef.f108335a, x3Var.a(o0.g.v(gVar.B(), longRef.f108335a)));
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f9520c, this.f9521d, this.f9522e, continuation);
            dVar.f9519b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9518a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final x3 x3Var = (x3) this.f9519b;
                g.a aVar = o0.g.f114490b;
                androidx.compose.animation.core.b4 b4VarR = androidx.compose.animation.core.v4.R(aVar);
                aVar.getClass();
                o0.g gVarD = o0.g.d(o0.g.f114491c);
                o0.g gVarD2 = o0.g.d(this.f9520c);
                androidx.compose.animation.core.n<o0.g> nVar = this.f9521d;
                final Ref.LongRef longRef = this.f9522e;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.b4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return z3.d.n(longRef, x3Var, (o0.g) obj2, (o0.g) obj3);
                    }
                };
                this.f9518a = 1;
                if (androidx.compose.animation.core.h3.q(b4VarR, gVarD, gVarD2, null, nVar, function2, this, 8, null) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(x3 x3Var, Continuation<? super Unit> continuation) {
            return ((d) create(x3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {org.objectweb.asm.w.f117744v1}, m = "scrollBy", n = {"consumed"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9525c;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9524b = obj;
            this.f9525c |= Integer.MIN_VALUE;
            return z3.e(null, 0.0f, this);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f9528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9529d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ref.FloatRef floatRef, float f10, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9528c = floatRef;
            this.f9529d = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f9528c, this.f9529d, continuation);
            fVar.f9527b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f9526a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            d4 d4Var = (d4) this.f9527b;
            this.f9528c.f108333a = d4Var.f(this.f9529d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((f) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", i = {0}, l = {org.objectweb.asm.w.K1}, m = "scrollBy-d-4ec7I", n = {"consumed"}, s = {"L$0"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9532c;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9531b = obj;
            this.f9532c |= Integer.MIN_VALUE;
            return z3.f(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/x3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/x3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$4", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<x3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f9535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f9536d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Ref.LongRef longRef, long j10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f9535c = longRef;
            this.f9536d = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f9535c, this.f9536d, continuation);
            hVar.f9534b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f9533a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            x3 x3Var = (x3) this.f9534b;
            this.f9535c.f108335a = x3Var.a(this.f9536d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(x3 x3Var, Continuation<? super Unit> continuation) {
            return ((h) create(x3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$2", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9537a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f9537a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((i) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/x3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/x3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$4", f = "ScrollExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<x3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9538a;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f9538a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(x3 x3Var, Continuation<? super Unit> continuation) {
            return ((j) create(x3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@qd.l b5 b5Var, float f10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Float> continuation) {
        a aVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9509c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9509c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar2 = aVar;
        Object obj = aVar2.f9508b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f9509c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            b bVar = new b(f10, nVar, floatRef2, null);
            aVar2.f9507a = floatRef2;
            aVar2.f9509c = 1;
            if (b5.i(b5Var, null, bVar, aVar2, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) aVar2.f9507a;
            ResultKt.n(obj);
        }
        return new Float(floatRef.f108333a);
    }

    public static /* synthetic */ Object b(b5 b5Var, float f10, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        }
        return a(b5Var, f10, nVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@qd.l l4 l4Var, long j10, @qd.l androidx.compose.animation.core.n<o0.g> nVar, @qd.l Continuation<? super o0.g> continuation) {
        c cVar;
        Ref.LongRef longRef;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f9517c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9517c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        c cVar2 = cVar;
        Object obj = cVar2.f9516b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f9517c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            o0.g.f114490b.getClass();
            longRef2.f108335a = o0.g.f114491c;
            d dVar = new d(j10, nVar, longRef2, null);
            cVar2.f9515a = longRef2;
            cVar2.f9517c = 1;
            if (l4.d(l4Var, null, dVar, cVar2, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            longRef = longRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) cVar2.f9515a;
            ResultKt.n(obj);
        }
        return o0.g.d(longRef.f108335a);
    }

    public static /* synthetic */ Object d(l4 l4Var, long j10, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        }
        return c(l4Var, j10, nVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(@qd.l b5 b5Var, float f10, @qd.l Continuation<? super Float> continuation) {
        e eVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f9525c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f9525c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        e eVar2 = eVar;
        Object obj = eVar2.f9524b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar2.f9525c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            f fVar = new f(floatRef2, f10, null);
            eVar2.f9523a = floatRef2;
            eVar2.f9525c = 1;
            if (b5.i(b5Var, null, fVar, eVar2, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) eVar2.f9523a;
            ResultKt.n(obj);
        }
        return new Float(floatRef.f108333a);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(@qd.l l4 l4Var, long j10, @qd.l Continuation<? super o0.g> continuation) {
        g gVar;
        Ref.LongRef longRef;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f9532c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f9532c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        g gVar2 = gVar;
        Object obj = gVar2.f9531b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar2.f9532c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            o0.g.f114490b.getClass();
            longRef2.f108335a = o0.g.f114491c;
            h hVar = new h(longRef2, j10, null);
            gVar2.f9530a = longRef2;
            gVar2.f9532c = 1;
            if (l4.d(l4Var, null, hVar, gVar2, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            longRef = longRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) gVar2.f9530a;
            ResultKt.n(obj);
        }
        return o0.g.d(longRef.f108335a);
    }

    @qd.m
    public static final Object g(@qd.l l4 l4Var, @qd.l androidx.compose.foundation.z4 z4Var, @qd.l Continuation<? super Unit> continuation) {
        Object objC = l4Var.c(z4Var, new j(2, null), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @qd.m
    public static final Object h(@qd.l b5 b5Var, @qd.l androidx.compose.foundation.z4 z4Var, @qd.l Continuation<? super Unit> continuation) {
        Object objC = b5Var.c(z4Var, new i(2, null), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    public static /* synthetic */ Object i(l4 l4Var, androidx.compose.foundation.z4 z4Var, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return g(l4Var, z4Var, continuation);
    }

    public static /* synthetic */ Object j(b5 b5Var, androidx.compose.foundation.z4 z4Var, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return h(b5Var, z4Var, continuation);
    }
}