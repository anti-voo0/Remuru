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

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001a\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\"\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010\u0019J\u0011\u0010&\u001a\u00020\u001e*\u00020\u0015¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b(\u0010\u0019J\u0011\u0010)\u001a\u00020\u0015*\u00020\u001e¢\u0006\u0004\b)\u0010\u0017J\u0011\u0010*\u001a\u00020\u0015*\u00020\u001e¢\u0006\u0004\b*\u0010\u0017J\u0011\u0010+\u001a\u00020\u0014*\u00020\u0015¢\u0006\u0004\b+\u0010'J\u0011\u0010,\u001a\u00020\u0015*\u00020\u0015¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b.\u0010\u0019J\u0017\u0010/\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b/\u0010\u0019J \u00103\u001a\u0002022\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\nH\u0086@¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u00109JC\u0010B\u001a\u0002022\b\b\u0002\u0010;\u001a\u00020:2'\u0010A\u001a#\b\u0001\u0012\u0004\u0012\u00020=\u0012\n\u0012\b\u0012\u0004\u0012\u0002020>\u0012\u0006\u0012\u0004\u0018\u00010?0<¢\u0006\u0002\b@H\u0086@¢\u0006\u0004\bB\u0010CJ?\u0010D\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\n¢\u0006\u0004\bF\u00109R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010NR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010[\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bZ\u0010R\u001a\u0004\bL\u00109R\u0016\u0010]\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010)R\u0016\u0010`\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR \u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u00109¨\u0006k"}, d2 = {"Landroidx/compose/foundation/gestures/g5;", "Landroidx/compose/foundation/gestures/c4;", "Landroidx/compose/foundation/gestures/b5;", "scrollableState", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "reverseDirection", "Landroidx/compose/ui/input/nestedscroll/b;", "nestedScrollDispatcher", "Landroidx/compose/foundation/gestures/t3;", "onScrollChangedDispatcher", "Lkotlin/Function0;", "isScrollableNodeAttached", "<init>", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/input/nestedscroll/b;Landroidx/compose/foundation/gestures/t3;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/unit/d0;", "", "H", "(J)F", "G", "(J)J", "newValue", "N", "(JF)J", "Landroidx/compose/foundation/gestures/d4;", "Lo0/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "x", "(Landroidx/compose/foundation/gestures/d4;JI)J", "scroll", "s", "J", "(F)J", "F", "I", "K", "L", "z", "(F)F", "A", "c", "initialVelocity", "isMouseWheel", "", "w", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "()Z", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/m3;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "B", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/ui/input/nestedscroll/b;)Z", "v", "Landroidx/compose/foundation/gestures/b5;", "t", "()Landroidx/compose/foundation/gestures/b5;", "D", "(Landroidx/compose/foundation/gestures/b5;)V", "b", "Landroidx/compose/foundation/f5;", "Landroidx/compose/foundation/gestures/y2;", "d", "Landroidx/compose/foundation/gestures/u3;", "e", "Z", "f", "Landroidx/compose/ui/input/nestedscroll/b;", "g", "Landroidx/compose/foundation/gestures/t3;", "h", "Lkotlin/jvm/functions/Function0;", "value", "i", "isFlinging", "j", "latestScrollSource", "k", "Landroidx/compose/foundation/gestures/d4;", "outerStateScope", "androidx/compose/foundation/gestures/g5$c", "l", "Landroidx/compose/foundation/gestures/g5$c;", "nestedScrollScope", "Lkotlin/Function1;", "m", "Lkotlin/jvm/functions/Function1;", "performScrollForOverscroll", "u", "shouldDispatchOverscroll", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n30#2:1171\n30#2:1175\n53#3,3:1172\n53#3,3:1176\n60#3:1180\n70#3:1183\n70#3:1185\n60#3:1188\n70#3:1190\n60#3:1193\n65#4:1179\n69#4:1182\n69#4:1184\n65#4:1187\n69#4:1189\n65#4:1192\n23#5:1181\n23#5:1186\n23#5:1191\n23#5:1194\n1#6:1195\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n*L\n739#1:1171\n740#1:1175\n739#1:1172,3\n740#1:1176,3\n746#1:1180\n746#1:1183\n759#1:1185\n759#1:1188\n761#1:1190\n763#1:1193\n746#1:1179\n746#1:1182\n759#1:1184\n759#1:1187\n761#1:1189\n763#1:1192\n746#1:1181\n759#1:1186\n761#1:1191\n763#1:1194\n*E\n"})
public final class g5 implements c4 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f8466n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private b5 f8467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.f5 f8468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private y2 f8469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private u3 f8470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.input.nestedscroll.b f8472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private t3 f8473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f8474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private d4 f8477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final c f8478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Function1<o0.g, o0.g> f8479m;

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", i = {0}, l = {888}, m = "doFlingAnimation-QWom1Mo", n = {"result"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8481b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8483d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8481b = obj;
            this.f8483d |= Integer.MIN_VALUE;
            return g5.this.a(0L, this);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", i = {}, l = {921}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f8486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8487d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f8488e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f8490g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f8491h;

        /* JADX INFO: compiled from: Scrollable.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/g5$b$a", "Landroidx/compose/foundation/gestures/d4;", "", "pixels", "f", "(F)F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements d4 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g5 f8492a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m3 f8493b;

            a(g5 g5Var, m3 m3Var) {
                this.f8492a = g5Var;
                this.f8493b = m3Var;
            }

            @Override // androidx.compose.foundation.gestures.d4
            public float f(float f10) {
                if (Math.abs(f10) != 0.0f && !((Boolean) this.f8492a.f8474h.invoke()).booleanValue()) {
                    throw new FlingCancellationException();
                }
                g5 g5Var = this.f8492a;
                m3 m3Var = this.f8493b;
                long jA = g5Var.A(g5Var.J(f10));
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                return g5Var.z(g5Var.I(m3Var.a(jA, androidx.compose.ui.input.nestedscroll.g.f33761d)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.LongRef longRef, long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8490g = longRef;
            this.f8491h = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = g5.this.new b(this.f8490g, this.f8491h, continuation);
            bVar.f8488e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            g5 g5Var;
            Ref.LongRef longRef;
            g5 g5Var2;
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8487d;
            if (i10 == 0) {
                ResultKt.n(obj);
                m3 m3Var = (m3) this.f8488e;
                g5Var = g5.this;
                a aVar = new a(g5Var, m3Var);
                Ref.LongRef longRef2 = this.f8490g;
                long j11 = this.f8491h;
                y2 y2Var = g5Var.f8469c;
                long j12 = longRef2.f108335a;
                float fZ = g5Var.z(g5Var.H(j11));
                this.f8488e = g5Var;
                this.f8484a = g5Var;
                this.f8485b = longRef2;
                this.f8486c = j12;
                this.f8487d = 1;
                Object objA = y2Var.a(aVar, fZ, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                longRef = longRef2;
                obj = objA;
                g5Var2 = g5Var;
                j10 = j12;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f8486c;
                longRef = (Ref.LongRef) this.f8485b;
                g5Var = (g5) this.f8484a;
                g5Var2 = (g5) this.f8488e;
                ResultKt.n(obj);
            }
            longRef.f108335a = g5Var.N(j10, g5Var2.z(((Number) obj).floatValue()));
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((b) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"androidx/compose/foundation/gestures/g5$c", "Landroidx/compose/foundation/gestures/m3;", "Lo0/g;", "offset", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "b", "(JI)J", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1170:1\n1#2:1171\n*E\n"})
    public static final class c implements m3 {
        c() {
        }

        @Override // androidx.compose.foundation.gestures.m3
        public long a(long j10, int i10) {
            g5.this.f8476j = i10;
            androidx.compose.foundation.f5 f5Var = g5.this.f8468b;
            if (f5Var != null && g5.this.u()) {
                return f5Var.C(j10, g5.this.f8476j, g5.this.f8479m);
            }
            return g5.this.x(g5.this.f8477k, j10, i10);
        }

        @Override // androidx.compose.foundation.gestures.m3
        public long b(long j10, int i10) {
            return g5.this.x(g5.this.f8477k, j10, i10);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/d0;", "velocity", "<anonymous>", "(Landroidx/compose/ui/unit/d0;)Landroidx/compose/ui/unit/d0;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {864, 867, 870}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"}, v = 1)
    static final class d extends SuspendLambda implements Function2<androidx.compose.ui.unit.d0, Continuation<? super androidx.compose.ui.unit.d0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ long f8497c;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = g5.this.new d(continuation);
            dVar.f8497c = ((androidx.compose.ui.unit.d0) obj).v();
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
            int i10 = this.f8496b;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j14 = this.f8497c;
                androidx.compose.ui.input.nestedscroll.b bVar = g5.this.f8472f;
                this.f8497c = j14;
                this.f8496b = 1;
                objC = bVar.c(j14, this);
                if (objC != coroutineSingletons) {
                    j10 = j14;
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                j10 = this.f8497c;
                ResultKt.n(obj);
                objC = obj;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j15 = this.f8495a;
                    long j16 = this.f8497c;
                    ResultKt.n(obj);
                    j11 = j16;
                    j13 = j15;
                    objA2 = obj;
                    return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.p(j11, androidx.compose.ui.unit.d0.p(j13, ((androidx.compose.ui.unit.d0) objA2).v())));
                }
                j12 = this.f8495a;
                j11 = this.f8497c;
                ResultKt.n(obj);
                objA = obj;
                long jV = ((androidx.compose.ui.unit.d0) objA).v();
                androidx.compose.ui.input.nestedscroll.b bVar2 = g5.this.f8472f;
                long jP = androidx.compose.ui.unit.d0.p(j12, jV);
                this.f8497c = j11;
                this.f8495a = jV;
                this.f8496b = 3;
                j13 = jV;
                objA2 = bVar2.a(jP, j13, this);
            }
            long jP2 = androidx.compose.ui.unit.d0.p(j10, ((androidx.compose.ui.unit.d0) objC).v());
            g5 g5Var = g5.this;
            this.f8497c = j10;
            this.f8495a = jP2;
            this.f8496b = 2;
            objA = g5Var.a(jP2, this);
            if (objA != coroutineSingletons) {
                j11 = j10;
                j12 = jP2;
                long jV2 = ((androidx.compose.ui.unit.d0) objA).v();
                androidx.compose.ui.input.nestedscroll.b bVar22 = g5.this.f8472f;
                long jP3 = androidx.compose.ui.unit.d0.p(j12, jV2);
                this.f8497c = j11;
                this.f8495a = jV2;
                this.f8496b = 3;
                j13 = jV2;
                objA2 = bVar22.a(jP3, j13, this);
            }
            return coroutineSingletons;
        }

        public final Object j(long j10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            return ((d) create(androidx.compose.ui.unit.d0.b(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", i = {}, l = {945}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8500b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m3, Continuation<? super Unit>, Object> f8502d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8502d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = g5.this.new e(this.f8502d, continuation);
            eVar.f8500b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8499a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g5.this.f8477k = (d4) this.f8500b;
                Function2<m3, Continuation<? super Unit>, Object> function2 = this.f8502d;
                c cVar = g5.this.f8478l;
                this.f8499a = 1;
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
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((e) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public g5(@qd.l b5 b5Var, @qd.m androidx.compose.foundation.f5 f5Var, @qd.l y2 y2Var, @qd.l u3 u3Var, boolean z10, @qd.l androidx.compose.ui.input.nestedscroll.b bVar, @qd.l t3 t3Var, @qd.l Function0<Boolean> function0) {
        this.f8467a = b5Var;
        this.f8468b = f5Var;
        this.f8469c = y2Var;
        this.f8470d = u3Var;
        this.f8471e = z10;
        this.f8472f = bVar;
        this.f8473g = t3Var;
        this.f8474h = function0;
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        this.f8476j = androidx.compose.ui.input.nestedscroll.g.f33760c;
        this.f8477k = t4.f9136b;
        this.f8478l = new c();
        this.f8479m = new Function1() { // from class: androidx.compose.foundation.gestures.f5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g5.y(this.f8458a, (o0.g) obj);
            }
        };
    }

    public static /* synthetic */ Object C(g5 g5Var, androidx.compose.foundation.z4 z4Var, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return g5Var.B(z4Var, function2, continuation);
    }

    private final long G(long j10) {
        return this.f8470d == u3.Horizontal ? androidx.compose.ui.unit.d0.g(j10, 0.0f, 0.0f, 1, null) : androidx.compose.ui.unit.d0.g(j10, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float H(long j10) {
        return this.f8470d == u3.Horizontal ? androidx.compose.ui.unit.d0.l(j10) : androidx.compose.ui.unit.d0.n(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long N(long j10, float f10) {
        return this.f8470d == u3.Horizontal ? androidx.compose.ui.unit.d0.g(j10, f10, 0.0f, 2, null) : androidx.compose.ui.unit.d0.g(j10, 0.0f, f10, 1, null);
    }

    private final long s(long j10) {
        return J(z(this.f8467a.b(z(I(j10)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u() {
        return this.f8467a.g() || this.f8467a.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long x(d4 d4Var, long j10, int i10) {
        long jD = this.f8472f.d(j10, i10);
        long jV = o0.g.v(j10, jD);
        long jA = A(J(d4Var.f(I(A(F(jV))))));
        this.f8473g.S1(jA);
        return o0.g.w(o0.g.w(jD, jA), this.f8472f.b(jA, o0.g.v(jV, jA), i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g y(g5 g5Var, o0.g gVar) {
        return o0.g.d(g5Var.x(g5Var.f8477k, gVar.B(), g5Var.f8476j));
    }

    public final long A(long j10) {
        return this.f8471e ? o0.g.y(j10, -1.0f) : j10;
    }

    @qd.m
    public final Object B(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f8467a.c(z4Var, new e(function2, null), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    public final void D(@qd.l b5 b5Var) {
        this.f8467a = b5Var;
    }

    public final boolean E() {
        if (this.f8467a.a()) {
            return true;
        }
        androidx.compose.foundation.f5 f5Var = this.f8468b;
        return f5Var != null ? f5Var.A() : false;
    }

    public final long F(long j10) {
        return this.f8470d == u3.Horizontal ? o0.g.i(j10, 0.0f, 0.0f, 1, null) : o0.g.i(j10, 0.0f, 0.0f, 2, null);
    }

    public final float I(long j10) {
        return Float.intBitsToFloat((int) (this.f8470d == u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public final long J(float f10) {
        long jFloatToRawIntBits;
        long j10;
        if (f10 == 0.0f) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        if (this.f8470d == u3.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(f10);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j10 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            j10 = jFloatToRawIntBits3 << 32;
        }
        return j10 | (jFloatToRawIntBits & 4294967295L);
    }

    public final float K(long j10) {
        int i10 = (int) (4294967295L & j10);
        int i11 = (int) (j10 >> 32);
        if (((float) Math.atan2(Math.abs(Float.intBitsToFloat(i10)), Math.abs(Float.intBitsToFloat(i11)))) >= 0.7853981633974483d) {
            if (this.f8470d == u3.Vertical) {
                return Float.intBitsToFloat(i10);
            }
            return 0.0f;
        }
        if (this.f8470d == u3.Horizontal) {
            return Float.intBitsToFloat(i11);
        }
        return 0.0f;
    }

    public final long L(float f10) {
        if (f10 != 0.0f) {
            return this.f8470d == u3.Horizontal ? androidx.compose.ui.unit.e0.a(f10, 0.0f) : androidx.compose.ui.unit.e0.a(0.0f, f10);
        }
        androidx.compose.ui.unit.d0.f37227b.getClass();
        return androidx.compose.ui.unit.d0.f37228c;
    }

    public final boolean M(@qd.l b5 b5Var, @qd.l u3 u3Var, @qd.m androidx.compose.foundation.f5 f5Var, boolean z10, @qd.l y2 y2Var, @qd.l androidx.compose.ui.input.nestedscroll.b bVar) {
        boolean z11;
        boolean z12 = true;
        if (Intrinsics.g(this.f8467a, b5Var)) {
            z11 = false;
        } else {
            this.f8467a = b5Var;
            z11 = true;
        }
        this.f8468b = f5Var;
        if (this.f8470d != u3Var) {
            this.f8470d = u3Var;
            z11 = true;
        }
        if (this.f8471e != z10) {
            this.f8471e = z10;
        } else {
            z12 = z11;
        }
        this.f8469c = y2Var;
        this.f8472f = bVar;
        return z12;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.c4
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(long j10, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) throws Throwable {
        a aVar;
        g5 g5Var;
        Throwable th;
        Ref.LongRef longRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f8483d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8483d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f8481b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f8483d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) aVar.f8480a;
            try {
                ResultKt.n(obj);
                g5Var = this;
                g5Var.f8475i = false;
                return androidx.compose.ui.unit.d0.b(longRef.f108335a);
            } catch (Throwable th2) {
                th = th2;
                g5Var = this;
                g5Var.f8475i = false;
                throw th;
            }
        }
        ResultKt.n(obj);
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.f108335a = j10;
        this.f8475i = true;
        try {
            androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.Default;
            g5Var = this;
            try {
                b bVar = g5Var.new b(longRef2, j10, null);
                aVar.f8480a = longRef2;
                aVar.f8483d = 1;
                if (B(z4Var, bVar, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                longRef = longRef2;
                g5Var.f8475i = false;
                return androidx.compose.ui.unit.d0.b(longRef.f108335a);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                g5Var.f8475i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            g5Var = this;
        }
    }

    @Override // androidx.compose.foundation.gestures.c4
    public boolean b() {
        return this.f8475i;
    }

    @Override // androidx.compose.foundation.gestures.c4
    public long c(long j10) {
        if (!this.f8467a.a()) {
            return s(j10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @qd.l
    public final b5 t() {
        return this.f8467a;
    }

    public final boolean v() {
        return this.f8470d == u3.Vertical;
    }

    @qd.m
    public final Object w(long j10, boolean z10, @qd.l Continuation<? super Unit> continuation) {
        if (z10 && !t4.d(this.f8469c)) {
            return Unit.f107790a;
        }
        long jG = G(j10);
        d dVar = new d(null);
        androidx.compose.foundation.f5 f5Var = this.f8468b;
        if (f5Var == null || !u()) {
            Object objInvoke = dVar.invoke(androidx.compose.ui.unit.d0.b(jG), continuation);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f107790a;
        }
        Object objD = f5Var.D(jG, dVar, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    public final float z(float f10) {
        return this.f8471e ? f10 * (-1) : f10;
    }
}