package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scrollable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001J\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0014\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'JC\u00100\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020(2'\u0010/\u001a#\b\u0001\u0012\u0004\u0012\u00020+\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0,\u0012\u0006\u0012\u0004\u0018\u00010-0*¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b2\u00103R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010C\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u000b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b9\u0010'R\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006R"}, d2 = {"Landroidx/compose/foundation/gestures/i5;", "Landroidx/compose/foundation/gestures/c4;", "Landroidx/compose/foundation/gestures/l4;", "scrollableState", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/ui/input/nestedscroll/b;", "nestedScrollDispatcher", "Lkotlin/Function0;", "", "isScrollableNodeAttached", "<init>", "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/gestures/x3;", "Lo0/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "y", "(Landroidx/compose/foundation/gestures/x3;JI)J", "scroll", "s", "(J)J", "offset", "E", "(J)Z", "Landroidx/compose/ui/unit/d0;", "velocity", "D", "c", "initialVelocity", "", "x", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", "a", "F", "()Z", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/m3;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "A", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G", "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z", "Landroidx/compose/foundation/gestures/l4;", "w", "()Landroidx/compose/foundation/gestures/l4;", "C", "(Landroidx/compose/foundation/gestures/l4;)V", "b", "Landroidx/compose/foundation/f5;", "Landroidx/compose/foundation/gestures/y2;", "d", "Landroidx/compose/ui/input/nestedscroll/b;", "e", "Lkotlin/jvm/functions/Function0;", "value", "f", "Z", "isFlinging", "g", "I", "latestScrollSource", "h", "Landroidx/compose/foundation/gestures/x3;", "outerStateScope", "androidx/compose/foundation/gestures/i5$c", "i", "Landroidx/compose/foundation/gestures/i5$c;", "nestedScrollScope", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "performScrollForOverscroll", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,528:1\n30#2:529\n30#2:539\n30#2:543\n53#3,3:530\n60#3:535\n70#3:538\n53#3,3:540\n53#3,3:544\n1#4:533\n65#5:534\n69#5:537\n23#6:536\n*S KotlinDebug\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D\n*L\n365#1:529\n415#1:539\n417#1:543\n365#1:530,3\n407#1:535\n407#1:538\n415#1:540,3\n417#1:544,3\n407#1:534\n407#1:537\n407#1:536\n*E\n"})
final class i5 implements c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private l4 f8564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.f5 f8565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private y2 f8566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.input.nestedscroll.b f8567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f8568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private x3 f8571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final c f8572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Function1<o0.g, o0.g> f8573j;

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D", f = "Scrollable2D.kt", i = {0}, l = {439}, m = "doFlingAnimation-QWom1Mo", n = {"result"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8575b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8577d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8575b = obj;
            this.f8577d |= Integer.MIN_VALUE;
            return i5.this.a(0L, this);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D$doFlingAnimation$2", f = "Scrollable2D.kt", i = {}, l = {461}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f8580c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f8582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f8583f;

        /* JADX INFO: compiled from: Scrollable2D.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/i5$b$a", "Landroidx/compose/foundation/gestures/d4;", "", "pixels", "f", "(F)F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements d4 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i5 f8584a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m3 f8585b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f8586c;

            a(i5 i5Var, m3 m3Var, long j10) {
                this.f8584a = i5Var;
                this.f8585b = m3Var;
                this.f8586c = j10;
            }

            @Override // androidx.compose.foundation.gestures.d4
            public float f(float f10) {
                long jT = i5.t(f10, this.f8586c);
                o0.g.f114490b.getClass();
                if (!o0.g.l(jT, o0.g.f114491c) && !((Boolean) this.f8584a.f8568e.invoke()).booleanValue()) {
                    throw new FlingCancellationException();
                }
                m3 m3Var = this.f8585b;
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                return i5.v(m3Var.a(jT, androidx.compose.ui.input.nestedscroll.g.f33761d));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, Ref.LongRef longRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8582e = j10;
            this.f8583f = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = i5.this.new b(this.f8582e, this.f8583f, continuation);
            bVar.f8580c = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.LongRef longRef;
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8579b;
            if (i10 == 0) {
                ResultKt.n(obj);
                m3 m3Var = (m3) this.f8580c;
                i5 i5Var = i5.this;
                long j11 = this.f8582e;
                a aVar = new a(i5Var, m3Var, j11);
                Ref.LongRef longRef2 = this.f8583f;
                y2 y2Var = i5Var.f8566c;
                float fB = f4.b(j11);
                this.f8580c = longRef2;
                this.f8578a = j11;
                this.f8579b = 1;
                Object objA = y2Var.a(aVar, fB, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                longRef = longRef2;
                obj = objA;
                j10 = j11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f8578a;
                longRef = (Ref.LongRef) this.f8580c;
                ResultKt.n(obj);
            }
            longRef.f108335a = i5.u(((Number) obj).floatValue(), j10);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((b) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"androidx/compose/foundation/gestures/i5$c", "Landroidx/compose/foundation/gestures/m3;", "Lo0/g;", "offset", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "b", "(JI)J", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScrollable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2D.kt\nandroidx/compose/foundation/gestures/ScrollingLogic2D$nestedScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"})
    public static final class c implements m3 {
        c() {
        }

        @Override // androidx.compose.foundation.gestures.m3
        public long a(long j10, int i10) {
            i5.this.f8570g = i10;
            androidx.compose.foundation.f5 f5Var = i5.this.f8565b;
            if (f5Var != null) {
                i5.this.E(j10);
                return f5Var.C(j10, i5.this.f8570g, i5.this.f8573j);
            }
            return i5.this.y(i5.this.f8571h, j10, i10);
        }

        @Override // androidx.compose.foundation.gestures.m3
        public long b(long j10, int i10) {
            return i5.this.y(i5.this.f8571h, j10, i10);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/d0;", "velocity", "<anonymous>", "(Landroidx/compose/ui/unit/d0;)Landroidx/compose/ui/unit/d0;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D$onScrollStopped$performFling$1", f = "Scrollable2D.kt", i = {0, 1, 1, 2, 2}, l = {383, 386, 389}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"}, v = 1)
    static final class d extends SuspendLambda implements Function2<androidx.compose.ui.unit.d0, Continuation<? super androidx.compose.ui.unit.d0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ long f8590c;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = i5.this.new d(continuation);
            dVar.f8590c = ((androidx.compose.ui.unit.d0) obj).v();
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(androidx.compose.ui.unit.d0 d0Var, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            return j(d0Var.v(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
        
            if (r0 != r6) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC;
            long j10;
            Object objA;
            long j11;
            long j12;
            long j13;
            Object objA2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8589b;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j14 = this.f8590c;
                androidx.compose.ui.input.nestedscroll.b bVar = i5.this.f8567d;
                this.f8590c = j14;
                this.f8589b = 1;
                objC = bVar.c(j14, this);
                if (objC != coroutineSingletons) {
                    j10 = j14;
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                j10 = this.f8590c;
                ResultKt.n(obj);
                objC = obj;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j15 = this.f8588a;
                    long j16 = this.f8590c;
                    ResultKt.n(obj);
                    j11 = j16;
                    j13 = j15;
                    objA2 = obj;
                    return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.p(j11, androidx.compose.ui.unit.d0.p(j13, ((androidx.compose.ui.unit.d0) objA2).v())));
                }
                j12 = this.f8588a;
                j11 = this.f8590c;
                ResultKt.n(obj);
                objA = obj;
                long jV = ((androidx.compose.ui.unit.d0) objA).v();
                androidx.compose.ui.input.nestedscroll.b bVar2 = i5.this.f8567d;
                long jP = androidx.compose.ui.unit.d0.p(j12, jV);
                this.f8590c = j11;
                this.f8588a = jV;
                this.f8589b = 3;
                j13 = jV;
                objA2 = bVar2.a(jP, j13, this);
            }
            long jP2 = androidx.compose.ui.unit.d0.p(j10, ((androidx.compose.ui.unit.d0) objC).v());
            i5 i5Var = i5.this;
            this.f8590c = j10;
            this.f8588a = jP2;
            this.f8589b = 2;
            objA = i5Var.a(jP2, this);
            if (objA != coroutineSingletons) {
                j11 = j10;
                j12 = jP2;
                long jV2 = ((androidx.compose.ui.unit.d0) objA).v();
                androidx.compose.ui.input.nestedscroll.b bVar22 = i5.this.f8567d;
                long jP3 = androidx.compose.ui.unit.d0.p(j12, jV2);
                this.f8590c = j11;
                this.f8588a = jV2;
                this.f8589b = 3;
                j13 = jV2;
                objA2 = bVar22.a(jP3, j13, this);
            }
            return coroutineSingletons;
        }

        public final Object j(long j10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            return ((d) create(androidx.compose.ui.unit.d0.b(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/x3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/x3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D$scroll$2", f = "Scrollable2D.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<x3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8593b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m3, Continuation<? super Unit>, Object> f8595d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8595d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = i5.this.new e(this.f8595d, continuation);
            eVar.f8593b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8592a;
            if (i10 == 0) {
                ResultKt.n(obj);
                i5.this.f8571h = (x3) this.f8593b;
                Function2<m3, Continuation<? super Unit>, Object> function2 = this.f8595d;
                c cVar = i5.this.f8572i;
                this.f8592a = 1;
                if (function2.invoke(cVar, this) == coroutineSingletons) {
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
        public final Object invoke(x3 x3Var, Continuation<? super Unit> continuation) {
            return ((e) create(x3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public i5(@qd.l l4 l4Var, @qd.m androidx.compose.foundation.f5 f5Var, @qd.l y2 y2Var, @qd.l androidx.compose.ui.input.nestedscroll.b bVar, @qd.l Function0<Boolean> function0) {
        this.f8564a = l4Var;
        this.f8565b = f5Var;
        this.f8566c = y2Var;
        this.f8567d = bVar;
        this.f8568e = function0;
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        this.f8570g = androidx.compose.ui.input.nestedscroll.g.f33760c;
        this.f8571h = f4.c();
        this.f8572i = new c();
        this.f8573j = new Function1() { // from class: androidx.compose.foundation.gestures.h5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i5.z(this.f8558a, (o0.g) obj);
            }
        };
    }

    public static /* synthetic */ Object B(i5 i5Var, androidx.compose.foundation.z4 z4Var, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return i5Var.A(z4Var, function2, continuation);
    }

    private final long s(long j10) {
        return this.f8564a.f(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long t(float f10, long j10) {
        if (Float.isNaN(f4.a(j10))) {
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        }
        float fSignum = Math.signum(androidx.compose.ui.unit.d0.l(j10)) * Math.abs(((float) Math.cos(f4.a(j10))) * f10);
        return (((long) Float.floatToRawIntBits(Math.signum(androidx.compose.ui.unit.d0.n(j10)) * Math.abs(((float) Math.sin(f4.a(j10))) * f10))) & 4294967295L) | (Float.floatToRawIntBits(fSignum) << 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long u(float f10, long j10) {
        if (Float.isNaN(f4.a(j10))) {
            return androidx.compose.ui.unit.e0.a(0.0f, f10);
        }
        return androidx.compose.ui.unit.e0.a(Math.signum(androidx.compose.ui.unit.d0.l(j10)) * Math.abs(((float) Math.cos(f4.a(j10))) * f10), Math.signum(androidx.compose.ui.unit.d0.n(j10)) * Math.abs(((float) Math.sin(f4.a(j10))) * f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float v(long j10) {
        double d10 = 2;
        return (float) Math.sqrt(((float) Math.pow(Float.intBitsToFloat((int) (j10 >> 32)), d10)) + ((float) Math.pow(Float.intBitsToFloat((int) (j10 & 4294967295L)), d10)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(x3 x3Var, long j10, int i10) {
        long jD = this.f8567d.d(j10, i10);
        long jV = o0.g.v(j10, jD);
        long jA = x3Var.a(jV);
        return o0.g.w(o0.g.w(jD, jA), this.f8567d.b(jA, o0.g.v(jV, jA), i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g z(i5 i5Var, o0.g gVar) {
        return o0.g.d(i5Var.y(i5Var.f8571h, gVar.B(), i5Var.f8570g));
    }

    @qd.m
    public final Object A(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f8564a.c(z4Var, new e(function2, null), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    public final void C(@qd.l l4 l4Var) {
        this.f8564a = l4Var;
    }

    public final boolean D(long j10) {
        l4 l4Var = this.f8564a;
        float fL = androidx.compose.ui.unit.d0.l(j10);
        float fN = androidx.compose.ui.unit.d0.n(j10);
        Float.floatToRawIntBits(fL);
        Float.floatToRawIntBits(fN);
        l4Var.getClass();
        return true;
    }

    public final boolean E(long j10) {
        this.f8564a.getClass();
        return true;
    }

    public final boolean F() {
        if (this.f8564a.a()) {
            return true;
        }
        androidx.compose.foundation.f5 f5Var = this.f8565b;
        return f5Var != null ? f5Var.A() : false;
    }

    public final boolean G(@qd.l l4 l4Var, @qd.m androidx.compose.foundation.f5 f5Var, @qd.l y2 y2Var, @qd.l androidx.compose.ui.input.nestedscroll.b bVar) {
        boolean z10;
        if (Intrinsics.g(this.f8564a, l4Var)) {
            z10 = false;
        } else {
            this.f8564a = l4Var;
            z10 = true;
        }
        this.f8565b = f5Var;
        this.f8566c = y2Var;
        this.f8567d = bVar;
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.c4
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(long j10, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) throws Throwable {
        a aVar;
        i5 i5Var;
        Throwable th;
        Ref.LongRef longRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f8577d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8577d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f8575b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f8577d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) aVar.f8574a;
            try {
                ResultKt.n(obj);
                i5Var = this;
                i5Var.f8569f = false;
                return androidx.compose.ui.unit.d0.b(longRef.f108335a);
            } catch (Throwable th2) {
                th = th2;
                i5Var = this;
                i5Var.f8569f = false;
                throw th;
            }
        }
        ResultKt.n(obj);
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.f108335a = j10;
        this.f8569f = true;
        try {
            androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.Default;
            i5Var = this;
            try {
                b bVar = i5Var.new b(j10, longRef2, null);
                aVar.f8574a = longRef2;
                aVar.f8577d = 1;
                if (A(z4Var, bVar, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                longRef = longRef2;
                i5Var.f8569f = false;
                return androidx.compose.ui.unit.d0.b(longRef.f108335a);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                i5Var.f8569f = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            i5Var = this;
        }
    }

    @Override // androidx.compose.foundation.gestures.c4
    public boolean b() {
        return this.f8569f;
    }

    @Override // androidx.compose.foundation.gestures.c4
    public long c(long j10) {
        if (!this.f8564a.a()) {
            return this.f8564a.f(j10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @qd.l
    public final l4 w() {
        return this.f8564a;
    }

    @qd.m
    public final Object x(long j10, @qd.l Continuation<? super Unit> continuation) {
        d dVar = new d(null);
        androidx.compose.foundation.f5 f5Var = this.f8565b;
        if (f5Var == null) {
            Object objInvoke = dVar.invoke(androidx.compose.ui.unit.d0.b(j10), continuation);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f107790a;
        }
        D(j10);
        Object objD = f5Var.D(j10, dVar, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }
}