package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.g6;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\u000b\u001a\u00020\n2K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001ao\u0010\u000f\u001a\u00020\n2`\u0010\t\u001a\\\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\\\u0010\u0011\u001a\u00020\n2K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aq\u0010\u0013\u001a\u00020\n2`\u0010\t\u001a\\\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a,\u0010\u0018\u001a\u00020\b*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0087@¢\u0006\u0004\b\u0018\u0010\u0019\u001a6\u0010\u001a\u001a\u00020\b*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b\u001a,\u0010\u001d\u001a\u00020\b*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0087@¢\u0006\u0004\b\u001d\u0010\u0019\u001a6\u0010\u001e\u001a\u00020\b*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001e\u0010\u001b\u001a,\u0010 \u001a\u00020\b*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00052\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0087@¢\u0006\u0004\b \u0010!\u001a6\u0010\"\u001a\u00020\b*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00052\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\"\u0010#\u001a\\\u0010)\u001a\u00020\b*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016H\u0087@¢\u0006\u0004\b)\u0010*\u001af\u0010+\u001a\u00020\b*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b+\u0010,\u001a\u001c\u0010-\u001a\u00020\b*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b-\u0010.\u001a&\u0010/\u001a\u00020\b*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b/\u00100\u001a\u001c\u00101\u001a\u00020\b*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b1\u0010.\u001a&\u00102\u001a\u00020\b*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b2\u00100\u001a\u001c\u00103\u001a\u00020\b*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0005H\u0087@¢\u0006\u0004\b3\u00104\u001a&\u00105\u001a\u00020\b*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b5\u00106\u001a\u001e\u00109\u001a\u00020\b*\u00020\n2\b\b\u0002\u00108\u001a\u000207H\u0086@¢\u0006\u0004\b9\u0010:\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "zoomChange", "Lo0/g;", "panChange", "rotationChange", "", "onTransformation", "Landroidx/compose/foundation/gestures/b6;", "d", "(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/b6;", "Lkotlin/Function4;", "centroid", "e", "(Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/gestures/b6;", "A", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;", "B", "(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;", "zoomFactor", "Landroidx/compose/animation/core/n;", "animationSpec", "t", "(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "degrees", "p", "r", "offset", "l", "(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "panOffset", "rotationDegrees", "zoomAnimationSpec", "panAnimationSpec", "rotationAnimationSpec", "h", "(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "(Landroidx/compose/foundation/gestures/b6;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "F", "z", "(Landroidx/compose/foundation/gestures/b6;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Landroidx/compose/foundation/gestures/b6;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/z4;", "terminationPriority", "H", "(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/d0;", "a", "Landroidx/compose/foundation/gestures/d0;", "ZeroAnimationVelocity", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,704:1\n1047#2,6:705\n1047#2,6:711\n97#3,4:717\n97#3,4:721\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n*L\n190#1:705,6\n213#1:711,6\n249#1:717,4\n402#1:721,4\n*E\n"})
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final d0 f8503a;

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateBy$4", f = "TransformableState.kt", i = {}, l = {HttpStatus.SC_REQUEST_TOO_LONG}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<d0> f8506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0 f8507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z0 f8508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8509f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref.ObjectRef<d0> objectRef, d0 d0Var, z0 z0Var, long j10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8506c = objectRef;
            this.f8507d = d0Var;
            this.f8508e = z0Var;
            this.f8509f = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v1, types: [T, java.lang.Object] */
        public static final Unit n(Ref.ObjectRef objectRef, u5 u5Var, long j10, androidx.compose.animation.core.m mVar) {
            u5Var.b(j10, ((d0) objectRef.f108336a).h() == 0.0f ? 1.0f : ((d0) mVar.g()).h() / ((d0) objectRef.f108336a).h(), o0.g.v(((d0) mVar.g()).g(), ((d0) objectRef.f108336a).g()), ((d0) mVar.g()).f() - ((d0) objectRef.f108336a).f());
            objectRef.f108336a = mVar.g();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8506c, this.f8507d, this.f8508e, this.f8509f, continuation);
            aVar.f8505b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8504a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final u5 u5Var = (u5) this.f8505b;
                androidx.compose.animation.core.p pVarD = androidx.compose.animation.core.q.d(g0.f8462a, this.f8506c.f108336a, g6.f8503a, 0L, 0L, false, 56, null);
                d0 d0Var = this.f8507d;
                z0 z0Var = this.f8508e;
                final Ref.ObjectRef<d0> objectRef = this.f8506c;
                final long j10 = this.f8509f;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.f6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return g6.a.n(objectRef, u5Var, j10, (androidx.compose.animation.core.m) obj2);
                    }
                };
                this.f8504a = 1;
                if (androidx.compose.animation.core.h3.D(pVarD, d0Var, z0Var, false, function1, this, 4, null) == coroutineSingletons) {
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
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((a) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$3", f = "TransformableState.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f8512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f8513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<o0.g> f8514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8515f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.LongRef longRef, long j10, androidx.compose.animation.core.n<o0.g> nVar, long j11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8512c = longRef;
            this.f8513d = j10;
            this.f8514e = nVar;
            this.f8515f = j11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.LongRef longRef, u5 u5Var, long j10, androidx.compose.animation.core.m mVar) {
            u5.d(u5Var, j10, 0.0f, o0.g.v(((o0.g) mVar.g()).B(), longRef.f108335a), 0.0f, 10, null);
            longRef.f108335a = ((o0.g) mVar.g()).B();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f8512c, this.f8513d, this.f8514e, this.f8515f, continuation);
            bVar.f8511b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8510a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final u5 u5Var = (u5) this.f8511b;
                androidx.compose.animation.core.p pVar = new androidx.compose.animation.core.p(androidx.compose.animation.core.v4.R(o0.g.f114490b), o0.g.d(this.f8512c.f108335a), null, 0L, 0L, false, 60, null);
                o0.g gVarD = o0.g.d(this.f8513d);
                androidx.compose.animation.core.n<o0.g> nVar = this.f8514e;
                final Ref.LongRef longRef = this.f8512c;
                final long j10 = this.f8515f;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.h6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return g6.b.n(longRef, u5Var, j10, (androidx.compose.animation.core.m) obj2);
                    }
                };
                this.f8510a = 1;
                if (androidx.compose.animation.core.h3.D(pVar, gVarD, nVar, false, function1, this, 4, null) == coroutineSingletons) {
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
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((b) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$3", f = "TransformableState.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f8518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f8520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8521f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.FloatRef floatRef, float f10, androidx.compose.animation.core.n<Float> nVar, long j10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8518c = floatRef;
            this.f8519d = f10;
            this.f8520e = nVar;
            this.f8521f = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.FloatRef floatRef, u5 u5Var, long j10, androidx.compose.animation.core.m mVar) {
            u5.d(u5Var, j10, 0.0f, 0L, ((Number) mVar.g()).floatValue() - floatRef.f108333a, 6, null);
            floatRef.f108333a = ((Number) mVar.g()).floatValue();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f8518c, this.f8519d, this.f8520e, this.f8521f, continuation);
            cVar.f8517b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8516a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final u5 u5Var = (u5) this.f8517b;
                androidx.compose.animation.core.p pVarC = androidx.compose.animation.core.q.c(this.f8518c.f108333a, 0.0f, 0L, 0L, false, 30, null);
                Float f10 = new Float(this.f8519d);
                androidx.compose.animation.core.n<Float> nVar = this.f8520e;
                final Ref.FloatRef floatRef = this.f8518c;
                final long j10 = this.f8521f;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.i6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return g6.c.n(floatRef, u5Var, j10, (androidx.compose.animation.core.m) obj2);
                    }
                };
                this.f8516a = 1;
                if (androidx.compose.animation.core.h3.D(pVarC, f10, nVar, false, function1, this, 4, null) == coroutineSingletons) {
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
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((c) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$4", f = "TransformableState.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f8524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f8526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8527f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.FloatRef floatRef, float f10, androidx.compose.animation.core.n<Float> nVar, long j10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8524c = floatRef;
            this.f8525d = f10;
            this.f8526e = nVar;
            this.f8527f = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.FloatRef floatRef, u5 u5Var, long j10, androidx.compose.animation.core.m mVar) {
            u5.d(u5Var, j10, floatRef.f108333a == 0.0f ? 1.0f : ((Number) mVar.g()).floatValue() / floatRef.f108333a, 0L, 0.0f, 12, null);
            floatRef.f108333a = ((Number) mVar.g()).floatValue();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f8524c, this.f8525d, this.f8526e, this.f8527f, continuation);
            dVar.f8523b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8522a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final u5 u5Var = (u5) this.f8523b;
                androidx.compose.animation.core.p pVarC = androidx.compose.animation.core.q.c(this.f8524c.f108333a, 0.0f, 0L, 0L, false, 30, null);
                Float f10 = new Float(this.f8525d);
                androidx.compose.animation.core.n<Float> nVar = this.f8526e;
                final Ref.FloatRef floatRef = this.f8524c;
                final long j10 = this.f8527f;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.j6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return g6.d.n(floatRef, u5Var, j10, (androidx.compose.animation.core.m) obj2);
                    }
                };
                this.f8522a = 1;
                if (androidx.compose.animation.core.h3.D(pVarC, f10, nVar, false, function1, this, 4, null) == coroutineSingletons) {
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
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((d) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$panBy$3", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f8531d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10, long j11, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8530c = j10;
            this.f8531d = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f8530c, this.f8531d, continuation);
            eVar.f8529b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8528a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            ((u5) this.f8529b).b(this.f8530c, 1.0f, this.f8531d, 0.0f);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((e) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$3", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8535d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j10, float f10, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f8534c = j10;
            this.f8535d = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f8534c, this.f8535d, continuation);
            fVar.f8533b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8532a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            u5 u5Var = (u5) this.f8533b;
            long j10 = this.f8534c;
            o0.g.f114490b.getClass();
            u5Var.b(j10, 1.0f, o0.g.f114491c, this.f8535d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((f) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8536a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8536a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((g) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$3", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f8539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f8540d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j10, float f10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f8539c = j10;
            this.f8540d = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f8539c, this.f8540d, continuation);
            hVar.f8538b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8537a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            u5 u5Var = (u5) this.f8538b;
            long j10 = this.f8539c;
            float f10 = this.f8540d;
            o0.g.f114490b.getClass();
            u5Var.b(j10, f10, o0.g.f114491c, 0.0f);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
            return ((h) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        o0.g.f114490b.getClass();
        f8503a = new d0(0.0f, o0.g.f114491c, 0.0f, null);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9491, key = 1681419281, startOffset = 9273)
    @qd.l
    @Deprecated(message = "Prefer remembering a TransformableState with a onTransformation lambda that takes the centroid. This centroid (if specified) is the point at which zooming or rotation should happen around which allows for more natural transformations.")
    @androidx.compose.runtime.q
    public static final b6 A(@qd.l final Function3<? super Float, ? super o0.g, ? super Float, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1681419281, i10, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:189)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(function3)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function4() { // from class: androidx.compose.foundation.gestures.e6
                @Override // kotlin.jvm.functions.Function4
                public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                    return g6.C(function3, (o0.g) obj, ((Float) obj2).floatValue(), (o0.g) obj3, ((Float) obj4).floatValue());
                }
            };
            h0Var.h0(objR0);
        }
        b6 b6VarB = B((Function4) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return b6VarB;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10755, key = -963411216, startOffset = 10421)
    @qd.l
    @androidx.compose.runtime.q
    public static final b6 B(@qd.l Function4<? super o0.g, ? super Float, ? super o0.g, ? super Float, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-963411216, i10, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:210)");
        }
        final d9 d9VarW = t8.w(function4, h0Var, i10 & 14);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            y0 y0Var = new y0(new Function4() { // from class: androidx.compose.foundation.gestures.d6
                @Override // kotlin.jvm.functions.Function4
                public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                    return g6.D(d9VarW, (o0.g) obj, ((Float) obj2).floatValue(), (o0.g) obj3, ((Float) obj4).floatValue());
                }
            });
            h0Var.h0(y0Var);
            objR0 = y0Var;
        }
        b6 b6Var = (b6) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return b6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function3 function3, o0.g gVar, float f10, o0.g gVar2, float f11) {
        function3.r(Float.valueOf(f10), gVar2, Float.valueOf(f11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(d9 d9Var, o0.g gVar, float f10, o0.g gVar2, float f11) {
        ((Function4) d9Var.getValue()).H(gVar, Float.valueOf(f10), gVar2, Float.valueOf(f11));
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object E(b6 b6Var, float f10, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objF = F(b6Var, f10, o0.g.f114493e, continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
    }

    @qd.m
    public static final Object F(@qd.l b6 b6Var, float f10, long j10, @qd.l Continuation<? super Unit> continuation) {
        Object objA = b6.a(b6Var, null, new f(j10, f10, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object G(b6 b6Var, float f10, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114493e;
        }
        return F(b6Var, f10, j10, continuation);
    }

    @qd.m
    public static final Object H(@qd.l b6 b6Var, @qd.l androidx.compose.foundation.z4 z4Var, @qd.l Continuation<? super Unit> continuation) {
        Object objC = b6Var.c(z4Var, new g(2, null), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    public static /* synthetic */ Object I(b6 b6Var, androidx.compose.foundation.z4 z4Var, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return H(b6Var, z4Var, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object J(b6 b6Var, float f10, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objK = K(b6Var, f10, o0.g.f114493e, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    @qd.m
    public static final Object K(@qd.l b6 b6Var, float f10, long j10, @qd.l Continuation<? super Unit> continuation) {
        Object objA = b6.a(b6Var, null, new h(j10, f10, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object L(b6 b6Var, float f10, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114493e;
        }
        return K(b6Var, f10, j10, continuation);
    }

    @Deprecated(message = "Prefer creating TransformableState with a onTransformation lambda that takes the centroid. This centroid (if specified) is the point at which zooming or rotation should happen around which allows for more natural transformations.")
    @qd.l
    public static final b6 d(@qd.l final Function3<? super Float, ? super o0.g, ? super Float, Unit> function3) {
        return new y0(new Function4() { // from class: androidx.compose.foundation.gestures.c6
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                return g6.f(function3, (o0.g) obj, ((Float) obj2).floatValue(), (o0.g) obj3, ((Float) obj4).floatValue());
            }
        });
    }

    @qd.l
    public static final b6 e(@qd.l Function4<? super o0.g, ? super Float, ? super o0.g, ? super Float, Unit> function4) {
        return new y0(function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function3 function3, o0.g gVar, float f10, o0.g gVar2, float f11) {
        function3.r(Float.valueOf(f10), gVar2, Float.valueOf(f11));
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object h(b6 b6Var, float f10, long j10, float f11, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.n nVar2, androidx.compose.animation.core.n nVar3, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objJ = j(b6Var, f10, j10, f11, nVar, nVar2, nVar3, o0.g.f114493e, continuation);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.compose.foundation.gestures.d0] */
    @qd.m
    public static final Object j(@qd.l b6 b6Var, float f10, long j10, float f11, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<o0.g> nVar2, @qd.l androidx.compose.animation.core.n<Float> nVar3, long j11, @qd.l Continuation<? super Unit> continuation) {
        if (!(f10 > 0.0f)) {
            androidx.compose.foundation.internal.g.g("zoom value should be greater than 0");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        o0.g.f114490b.getClass();
        objectRef.f108336a = new d0(1.0f, o0.g.f114491c, 0.0f, null);
        Object objA = b6.a(b6Var, null, new a(objectRef, new d0(f10, j10, f11, null), new z0(nVar, nVar2, nVar3), j11, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object k(b6 b6Var, float f10, long j10, float f11, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.n nVar2, androidx.compose.animation.core.n nVar3, long j11, Continuation continuation, int i10, Object obj) {
        long j12;
        androidx.compose.animation.core.n s2Var = (i10 & 8) != 0 ? new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null) : nVar;
        androidx.compose.animation.core.n s2Var2 = (i10 & 16) != 0 ? new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null) : nVar2;
        androidx.compose.animation.core.n s2Var3 = (i10 & 32) != 0 ? new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null) : nVar3;
        if ((i10 & 64) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114493e;
        } else {
            j12 = j11;
        }
        return j(b6Var, f10, j10, f11, s2Var, s2Var2, s2Var3, j12, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object l(b6 b6Var, long j10, androidx.compose.animation.core.n nVar, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objN = n(b6Var, j10, nVar, o0.g.f114493e, continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    public static /* synthetic */ Object m(b6 b6Var, long j10, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null);
        }
        return l(b6Var, j10, nVar, continuation);
    }

    @qd.m
    public static final Object n(@qd.l b6 b6Var, long j10, @qd.l androidx.compose.animation.core.n<o0.g> nVar, long j11, @qd.l Continuation<? super Unit> continuation) {
        Ref.LongRef longRef = new Ref.LongRef();
        o0.g.f114490b.getClass();
        longRef.f108335a = o0.g.f114491c;
        Object objA = b6.a(b6Var, null, new b(longRef, j10, nVar, j11, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object o(b6 b6Var, long j10, androidx.compose.animation.core.n nVar, long j11, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null);
        }
        if ((i10 & 4) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114493e;
        }
        return n(b6Var, j10, nVar, j11, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object p(b6 b6Var, float f10, androidx.compose.animation.core.n nVar, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objR = r(b6Var, f10, nVar, o0.g.f114493e, continuation);
        return objR == CoroutineSingletons.COROUTINE_SUSPENDED ? objR : Unit.f107790a;
    }

    public static /* synthetic */ Object q(b6 b6Var, float f10, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null);
        }
        return p(b6Var, f10, nVar, continuation);
    }

    @qd.m
    public static final Object r(@qd.l b6 b6Var, float f10, @qd.l androidx.compose.animation.core.n<Float> nVar, long j10, @qd.l Continuation<? super Unit> continuation) {
        Object objA = b6.a(b6Var, null, new c(new Ref.FloatRef(), f10, nVar, j10, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object s(b6 b6Var, float f10, androidx.compose.animation.core.n nVar, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null);
        }
        if ((i10 & 4) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114493e;
        }
        return r(b6Var, f10, nVar, j10, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object t(b6 b6Var, float f10, androidx.compose.animation.core.n nVar, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objV = v(b6Var, f10, nVar, o0.g.f114493e, continuation);
        return objV == CoroutineSingletons.COROUTINE_SUSPENDED ? objV : Unit.f107790a;
    }

    public static /* synthetic */ Object u(b6 b6Var, float f10, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null);
        }
        return t(b6Var, f10, nVar, continuation);
    }

    @qd.m
    public static final Object v(@qd.l b6 b6Var, float f10, @qd.l androidx.compose.animation.core.n<Float> nVar, long j10, @qd.l Continuation<? super Unit> continuation) {
        if (!(f10 > 0.0f)) {
            androidx.compose.foundation.internal.g.g("zoom value should be greater than 0");
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.f108333a = 1.0f;
        Object objA = b6.a(b6Var, null, new d(floatRef, f10, nVar, j10, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object w(b6 b6Var, float f10, androidx.compose.animation.core.n nVar, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 200.0f, null, 5, null);
        }
        if ((i10 & 4) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114493e;
        }
        return v(b6Var, f10, nVar, j10, continuation);
    }

    @qd.m
    public static final Object x(@qd.l b6 b6Var, long j10, long j11, @qd.l Continuation<? super Unit> continuation) {
        Object objA = b6.a(b6Var, null, new e(j11, j10, null), continuation, 1, null);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    public static Object y(b6 b6Var, long j10, long j11, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114493e;
        }
        return x(b6Var, j10, j11, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final Object z(b6 b6Var, long j10, Continuation continuation) {
        o0.g.f114490b.getClass();
        Object objX = x(b6Var, j10, o0.g.f114493e, continuation);
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }
}