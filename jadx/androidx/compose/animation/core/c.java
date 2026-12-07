package androidx.compose.animation.core;

import androidx.compose.animation.core.c;
import androidx.compose.animation.core.v;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.y8;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Animatable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B;\b\u0007\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\rJ_\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0010\u001a\u00028\u00002%\u0010\u0014\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001f\u0010 Jg\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\u0006\u0010!\u001a\u00028\u00002\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\b\b\u0002\u0010\u0010\u001a\u00028\u00002'\b\u0002\u0010\u0014\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013H\u0086@¢\u0006\u0004\b$\u0010%J[\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000&2'\b\u0002\u0010\u0014\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\b\u0013H\u0086@¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\u00122\u0006\u0010!\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-¢\u0006\u0004\b.\u0010/R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R&\u0010?\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R+\u0010H\u001a\u00020@2\u0006\u0010A\u001a\u00020@8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR+\u0010!\u001a\u00028\u00002\u0006\u0010A\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010C\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR(\u0010\u001d\u001a\u0004\u0018\u00018\u00002\b\u0010\u0018\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u00105\u001a\u0004\bN\u0010JR(\u0010\u001e\u001a\u0004\u0018\u00018\u00002\b\u0010\u0018\u001a\u0004\u0018\u00018\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\bO\u0010JR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010[\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0019\u0010Y\u0012\u0004\bZ\u0010\u001cR\u001a\u0010]\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001b\u0010Y\u0012\u0004\b\\\u0010\u001cR\u0016\u0010^\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010YR\u0016\u0010_\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010YR\u0011\u0010\u0018\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b`\u0010JR\u0011\u0010c\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0011\u0010e\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bd\u0010J¨\u0006f"}, d2 = {"Landroidx/compose/animation/core/c;", "T", "Landroidx/compose/animation/core/v;", "V", "", "initialValue", "Landroidx/compose/animation/core/b4;", "typeConverter", "visibilityThreshold", "", "label", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;)V", "(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;)V", "Landroidx/compose/animation/core/g;", "animation", "initialVelocity", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/animation/core/l;", "z", "(Landroidx/compose/animation/core/g;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "k", "(Ljava/lang/Object;)Ljava/lang/Object;", "l", "()V", "lowerBound", "upperBound", "E", "(Ljava/lang/Object;Ljava/lang/Object;)V", "targetValue", "Landroidx/compose/animation/core/n;", "animationSpec", "h", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/g0;", "f", "(Ljava/lang/Object;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/d9;", "j", "()Landroidx/compose/runtime/d9;", "a", "Landroidx/compose/animation/core/b4;", "t", "()Landroidx/compose/animation/core/b4;", "b", "Ljava/lang/Object;", "c", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "Landroidx/compose/animation/core/p;", "d", "Landroidx/compose/animation/core/p;", "n", "()Landroidx/compose/animation/core/p;", "internalState", "", "<set-?>", "e", "Landroidx/compose/runtime/e5;", "y", "()Z", "A", "(Z)V", "isRunning", "s", "()Ljava/lang/Object;", "B", "(Ljava/lang/Object;)V", "g", "p", "u", "Landroidx/compose/animation/core/b2;", "i", "Landroidx/compose/animation/core/b2;", "mutatorMutex", "Landroidx/compose/animation/core/s2;", "Landroidx/compose/animation/core/s2;", "m", "()Landroidx/compose/animation/core/s2;", "defaultSpringSpec", "Landroidx/compose/animation/core/v;", "q", "negativeInfinityBounds", "r", "positiveInfinityBounds", "lowerBoundVector", "upperBoundVector", "v", "x", "()Landroidx/compose/animation/core/v;", "velocityVector", "w", "velocity", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animatable.kt\nandroidx/compose/animation/core/Animatable\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n*L\n1#1,496:1\n85#2:497\n117#2,2:498\n85#2:500\n117#2,2:501\n1#3:503\n53#4,4:504\n*S KotlinDebug\n*F\n+ 1 Animatable.kt\nandroidx/compose/animation/core/Animatable\n*L\n89#1:497\n89#1:498,2\n96#1:500\n96#1:501,2\n174#1:504,4\n*E\n"})
public final class c<T, V extends v> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f6461o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b4<T, V> f6462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final T f6463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f6464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final p<T, V> f6465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private T f6468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private T f6469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final b2 f6470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final s2<T> f6471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final V f6472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final V f6473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private V f6474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private V f6475n;

    /* JADX INFO: compiled from: Animatable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/l;", "<anonymous>", "()Landroidx/compose/animation/core/l;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {308}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends SuspendLambda implements Function1<Continuation<? super l<T, V>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c<T, V> f6479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ T f6480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g<T, V> f6481f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f6482g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<c<T, V>, Unit> f6483h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(c<T, V> cVar, T t10, g<T, V> gVar, long j10, Function1<? super c<T, V>, Unit> function1, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f6479d = cVar;
            this.f6480e = t10;
            this.f6481f = gVar;
            this.f6482g = j10;
            this.f6483h = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit n(c cVar, p pVar, Function1 function1, Ref.BooleanRef booleanRef, m mVar) {
            h3.K(mVar, cVar.n());
            Object objK = cVar.k(mVar.g());
            if (!Intrinsics.g(objK, mVar.g())) {
                cVar.n().b0(objK);
                pVar.b0(objK);
                if (function1 != null) {
                    function1.invoke(cVar);
                }
                mVar.a();
                booleanRef.f108329a = true;
            } else if (function1 != null) {
                function1.invoke(cVar);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f6479d, this.f6480e, this.f6481f, this.f6482g, this.f6483h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p pVar;
            Ref.BooleanRef booleanRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6478c;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    this.f6479d.n().c0(this.f6479d.t().a().invoke(this.f6480e));
                    this.f6479d.B(this.f6481f.c());
                    this.f6479d.A(true);
                    final p pVarH = q.h(this.f6479d.n(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    g<T, V> gVar = this.f6481f;
                    long j10 = this.f6482g;
                    final c<T, V> cVar = this.f6479d;
                    final Function1<c<T, V>, Unit> function1 = this.f6483h;
                    Function1 function12 = new Function1() { // from class: androidx.compose.animation.core.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return c.a.n(cVar, pVarH, function1, booleanRef2, (m) obj2);
                        }
                    };
                    this.f6476a = pVarH;
                    this.f6477b = booleanRef2;
                    this.f6478c = 1;
                    if (h3.m(pVarH, gVar, j10, function12, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pVar = pVarH;
                    booleanRef = booleanRef2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) this.f6477b;
                    pVar = (p) this.f6476a;
                    ResultKt.n(obj);
                }
                i iVar = booleanRef.f108329a ? i.BoundReached : i.Finished;
                this.f6479d.l();
                return new l(pVar, iVar);
            } catch (CancellationException e10) {
                this.f6479d.l();
                throw e10;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super l<T, V>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Animatable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T, V> f6485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f6486c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c<T, V> cVar, T t10, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f6485b = cVar;
            this.f6486c = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f6485b, this.f6486c, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f6484a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f6485b.l();
            Object objK = this.f6485b.k(this.f6486c);
            this.f6485b.n().b0(objK);
            this.f6485b.B(objK);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Animatable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.Animatable$stop$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0035c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T, V> f6488b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0035c(c<T, V> cVar, Continuation<? super C0035c> continuation) {
            super(1, continuation);
            this.f6488b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0035c(this.f6488b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f6487a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f6488b.l();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C0035c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @d0.d
    public c(T t10, @qd.l b4<T, V> b4Var, @qd.m T t11, @qd.l String str) {
        this.f6462a = b4Var;
        this.f6463b = t11;
        this.f6464c = str;
        p<T, V> pVar = new p<>(b4Var, t10, null, 0L, 0L, false, 60, null);
        this.f6465d = pVar;
        this.f6466e = y8.g(Boolean.FALSE, null, 2, null);
        this.f6467f = y8.g(t10, null, 2, null);
        this.f6470i = new b2();
        this.f6471j = new s2<>(0.0f, 0.0f, t11, 3, null);
        v vVarQ = pVar.Q();
        V v10 = vVarQ instanceof r ? d.f6521e : vVarQ instanceof s ? d.f6522f : vVarQ instanceof t ? d.f6523g : d.f6524h;
        Intrinsics.n(v10, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f6472k = v10;
        v vVarQ2 = pVar.Q();
        V v11 = vVarQ2 instanceof r ? d.f6517a : vVarQ2 instanceof s ? d.f6518b : vVarQ2 instanceof t ? d.f6519c : d.f6520d;
        Intrinsics.n(v11, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f6473l = v11;
        this.f6474m = v10;
        this.f6475n = v11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(boolean z10) {
        this.f6466e.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(T t10) {
        this.f6467f.setValue(t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void F(c cVar, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = cVar.f6468g;
        }
        if ((i10 & 2) != 0) {
            obj2 = cVar.f6469h;
        }
        cVar.E(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object g(c cVar, Object obj, g0 g0Var, Function1 function1, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        return cVar.f(obj, g0Var, function1, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object i(c cVar, Object obj, n nVar, Object obj2, Function1 function1, Continuation continuation, int i10, Object obj3) {
        if ((i10 & 2) != 0) {
            nVar = cVar.f6471j;
        }
        n nVar2 = nVar;
        if ((i10 & 4) != 0) {
            obj2 = cVar.w();
        }
        Object obj4 = obj2;
        if ((i10 & 8) != 0) {
            function1 = null;
        }
        return cVar.h(obj, nVar2, obj4, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T k(T t10) {
        if (Intrinsics.g(this.f6474m, this.f6472k) && Intrinsics.g(this.f6475n, this.f6473l)) {
            return t10;
        }
        V vInvoke = this.f6462a.a().invoke(t10);
        int iB = vInvoke.b();
        boolean z10 = false;
        for (int i10 = 0; i10 < iB; i10++) {
            if (vInvoke.a(i10) < this.f6474m.a(i10) || vInvoke.a(i10) > this.f6475n.a(i10)) {
                vInvoke.e(i10, RangesKt.H(vInvoke.a(i10), this.f6474m.a(i10), this.f6475n.a(i10)));
                z10 = true;
            }
        }
        return z10 ? this.f6462a.b().invoke(vInvoke) : t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        p<T, V> pVar = this.f6465d;
        pVar.Q().d();
        pVar.Z(Long.MIN_VALUE);
        A(false);
    }

    private static /* synthetic */ void q() {
    }

    private static /* synthetic */ void r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(g<T, V> gVar, T t10, Function1<? super c<T, V>, Unit> function1, Continuation<? super l<T, V>> continuation) {
        return b2.e(this.f6470i, null, new a(this, t10, gVar, this.f6465d.w(), function1, null), continuation, 1, null);
    }

    @qd.m
    public final Object C(T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objE = b2.e(this.f6470i, null, new b(this, t10, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @qd.m
    public final Object D(@qd.l Continuation<? super Unit> continuation) {
        Object objE = b2.e(this.f6470i, null, new C0035c(this, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public final void E(@qd.m T t10, @qd.m T t11) {
        V vInvoke;
        V vInvoke2;
        if (t10 == null || (vInvoke = this.f6462a.a().invoke(t10)) == null) {
            vInvoke = this.f6472k;
        }
        if (t11 == null || (vInvoke2 = this.f6462a.a().invoke(t11)) == null) {
            vInvoke2 = this.f6473l;
        }
        int iB = vInvoke.b();
        for (int i10 = 0; i10 < iB; i10++) {
            if (vInvoke.a(i10) > vInvoke2.a(i10)) {
                d2.e("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + vInvoke + " is greater than upper bound " + vInvoke2 + " on index " + i10);
            }
        }
        this.f6474m = vInvoke;
        this.f6475n = vInvoke2;
        this.f6469h = t11;
        this.f6468g = t10;
        if (y()) {
            return;
        }
        T tK = k(this.f6465d.getValue());
        if (Intrinsics.g(tK, this.f6465d.getValue())) {
            return;
        }
        this.f6465d.b0(tK);
    }

    @qd.m
    public final Object f(T t10, @qd.l g0<T> g0Var, @qd.m Function1<? super c<T, V>, Unit> function1, @qd.l Continuation<? super l<T, V>> continuation) {
        return z(new f0((g0) g0Var, (b4) this.f6462a, (Object) this.f6465d.getValue(), (v) this.f6462a.a().invoke(t10)), t10, function1, continuation);
    }

    @qd.m
    public final Object h(T t10, @qd.l n<T> nVar, T t11, @qd.m Function1<? super c<T, V>, Unit> function1, @qd.l Continuation<? super l<T, V>> continuation) {
        return z(k.e(nVar, this.f6462a, this.f6465d.getValue(), t10, t11), t11, function1, continuation);
    }

    @qd.l
    public final d9<T> j() {
        return this.f6465d;
    }

    @qd.l
    public final s2<T> m() {
        return this.f6471j;
    }

    @qd.l
    public final p<T, V> n() {
        return this.f6465d;
    }

    @qd.l
    public final String o() {
        return this.f6464c;
    }

    @qd.m
    public final T p() {
        return this.f6468g;
    }

    public final T s() {
        return this.f6467f.getValue();
    }

    @qd.l
    public final b4<T, V> t() {
        return this.f6462a;
    }

    @qd.m
    public final T u() {
        return this.f6469h;
    }

    public final T v() {
        return this.f6465d.getValue();
    }

    public final T w() {
        return (T) this.f6462a.b().invoke(this.f6465d.Q());
    }

    @qd.l
    public final V x() {
        return (V) this.f6465d.Q();
    }

    public final boolean y() {
        return ((Boolean) this.f6466e.getValue()).booleanValue();
    }

    public /* synthetic */ c(Object obj, b4 b4Var, Object obj2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, b4Var, (i10 & 4) != 0 ? null : obj2, (i10 & 8) != 0 ? "Animatable" : str);
    }

    public /* synthetic */ c(Object obj, b4 b4Var, Object obj2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, b4Var, (i10 & 4) != 0 ? null : obj2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility", replaceWith = @ReplaceWith(expression = "Animatable(initialValue, typeConverter, visibilityThreshold, \"Animatable\")", imports = {}))
    public /* synthetic */ c(Object obj, b4 b4Var, Object obj2) {
        this(obj, b4Var, obj2, "Animatable");
    }
}