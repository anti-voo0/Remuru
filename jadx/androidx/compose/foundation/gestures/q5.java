package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import kotlinx.coroutines.channels.t;

/* JADX INFO: compiled from: TrackpadScrollingLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u00017BJ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00121\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010 \u001a\u00020\n*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b \u0010!J\u001b\u0010%\u001a\u00020#*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J'\u0010+\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00105¨\u00068"}, d2 = {"Landroidx/compose/foundation/gestures/q5;", "Landroidx/compose/foundation/gestures/n3;", "Landroidx/compose/foundation/gestures/g5;", "scrollingLogic", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/d0;", "Lkotlin/ParameterName;", "name", "velocity", "Lkotlin/coroutines/Continuation;", "", "", "onScrollStopped", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "", "x", "(Landroidx/compose/ui/input/pointer/s;)Z", "Lkotlinx/coroutines/channels/p;", "Landroidx/compose/foundation/gestures/q5$a;", "y", "(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;", "Lo0/g;", "scrollDelta", "u", "(Landroidx/compose/foundation/gestures/g5;J)Z", "A", "(Landroidx/compose/foundation/gestures/q5$a;)V", "w", "(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/m3;", "", "delta", "v", "(Landroidx/compose/foundation/gestures/m3;F)F", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "h", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "k", "(Lkotlinx/coroutines/r0;)V", "g", "Lkotlinx/coroutines/channels/p;", "channel", "Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/m2;", "receivingPanEventsJob", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTrackpadScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackpadScrollingLogic.kt\nandroidx/compose/foundation/gestures/TrackpadScrollingLogic\n+ 2 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,200:1\n46#2:201\n103#3:202\n35#3,5:203\n104#3:208\n35#3,3:209\n39#3:213\n150#4:212\n150#4:214\n*S KotlinDebug\n*F\n+ 1 TrackpadScrollingLogic.kt\nandroidx/compose/foundation/gestures/TrackpadScrollingLogic\n*L\n54#1:201\n54#1:202\n54#1:203,5\n54#1:208\n115#1:209,3\n115#1:213\n116#1:212\n130#1:214\n*E\n"})
public final class q5 extends n3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f8987i = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<a> f8988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f8989h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TrackpadScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/gestures/q5$a;", "", "Lo0/g;", "value", "", "timeMillis", "", "isEnd", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "d", "(Landroidx/compose/foundation/gestures/q5$a;)Landroidx/compose/foundation/gestures/q5$a;", "a", "J", "b", "()J", "c", "Z", "()Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f8990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8992c;

        public /* synthetic */ a(long j10, long j11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, j11, z10);
        }

        public final long a() {
            return this.f8991b;
        }

        public final long b() {
            return this.f8990a;
        }

        public final boolean c() {
            return this.f8992c;
        }

        @qd.l
        public final a d(@qd.l a aVar) {
            return new a(o0.g.w(this.f8990a, aVar.f8990a), Math.max(this.f8991b, aVar.f8991b), this.f8992c || aVar.f8992c);
        }

        private a(long j10, long j11, boolean z10) {
            this.f8990a = j10;
            this.f8991b = j11;
            this.f8992c = z10;
        }
    }

    /* JADX INFO: compiled from: TrackpadScrollingLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic", f = "TrackpadScrollingLogic.kt", i = {}, l = {org.objectweb.asm.w.f117676h3, org.objectweb.asm.w.f117761y3}, m = "dispatchTrackpadScroll", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f8993a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8995c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8993a = obj;
            this.f8995c |= Integer.MIN_VALUE;
            return q5.this.w(null, null, this);
        }
    }

    /* JADX INFO: compiled from: TrackpadScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3", f = "TrackpadScrollingLogic.kt", i = {0}, l = {org.objectweb.asm.w.f117701m3}, m = "invokeSuspend", n = {"$this$userScroll"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f8998c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g5 f9000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<a> f9001f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g5 g5Var, Ref.ObjectRef<a> objectRef, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9000e = g5Var;
            this.f9001f = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = q5.this.new c(this.f9000e, this.f9001f, continuation);
            cVar.f8998c = obj;
            return cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
        /* JADX WARN: Type inference failed for: r7v16, types: [T, androidx.compose.foundation.gestures.q5$a] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005c -> B:14:0x005f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            m3 m3Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8997b;
            if (i10 == 0) {
                ResultKt.n(obj);
                m3 m3Var2 = (m3) this.f8998c;
                q5 q5Var = q5.this;
                g5 g5Var = this.f9000e;
                q5Var.v(m3Var2, g5Var.K(g5Var.A(this.f9001f.f108336a.b())));
                m3Var = m3Var2;
                if (!this.f9001f.f108336a.c()) {
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ref.ObjectRef<a> objectRef = (Ref.ObjectRef) this.f8996a;
                m3Var = (m3) this.f8998c;
                ResultKt.n(obj);
                T t10 = obj;
                objectRef.f108336a = t10;
                q5.this.A(this.f9001f.f108336a);
                q5 q5Var2 = q5.this;
                a aVarY = q5Var2.y(q5Var2.f8988g);
                if (aVarY != null) {
                    q5 q5Var3 = q5.this;
                    Ref.ObjectRef<a> objectRef2 = this.f9001f;
                    q5Var3.A(aVarY);
                    objectRef2.f108336a = objectRef2.f108336a.d(aVarY);
                }
                q5 q5Var4 = q5.this;
                g5 g5Var2 = this.f9000e;
                q5Var4.v(m3Var, g5Var2.K(g5Var2.A(this.f9001f.f108336a.b())));
                if (!this.f9001f.f108336a.c()) {
                    objectRef = this.f9001f;
                    kotlinx.coroutines.channels.p pVar = q5.this.f8988g;
                    this.f8998c = m3Var;
                    this.f8996a = objectRef;
                    this.f8997b = 1;
                    Object objA = p3.a(pVar, this);
                    t10 = objA;
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    objectRef.f108336a = t10;
                    q5.this.A(this.f9001f.f108336a);
                    q5 q5Var22 = q5.this;
                    a aVarY2 = q5Var22.y(q5Var22.f8988g);
                    if (aVarY2 != null) {
                    }
                    q5 q5Var42 = q5.this;
                    g5 g5Var22 = this.f9000e;
                    q5Var42.v(m3Var, g5Var22.K(g5Var22.A(this.f9001f.f108336a.b())));
                    if (!this.f9001f.f108336a.c()) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((c) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TrackpadScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1", f = "TrackpadScrollingLogic.kt", i = {0, 1}, l = {org.objectweb.asm.w.L1, org.objectweb.asm.w.L1}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f9005d;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = q5.this.new d(continuation);
            dVar.f9005d = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0070 -> B:17:0x0037). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.r0 r0Var;
            kotlinx.coroutines.r0 r0Var2;
            q5 q5Var;
            g5 g5VarD;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9004c;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    r0Var = (kotlinx.coroutines.r0) this.f9005d;
                } else {
                    if (i10 == 1) {
                        g5VarD = (g5) this.f9003b;
                        q5Var = (q5) this.f9002a;
                        r0Var2 = (kotlinx.coroutines.r0) this.f9005d;
                        ResultKt.n(obj);
                        this.f9005d = r0Var2;
                        this.f9002a = null;
                        this.f9003b = null;
                        this.f9004c = 2;
                        if (q5Var.w(g5VarD, (a) obj, this) != coroutineSingletons) {
                            r0Var = r0Var2;
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlinx.coroutines.r0 r0Var3 = (kotlinx.coroutines.r0) this.f9005d;
                    ResultKt.n(obj);
                    r0Var = r0Var3;
                }
                if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                    q5.this.f8989h = null;
                    return Unit.f107790a;
                }
                q5Var = q5.this;
                g5VarD = q5Var.d();
                kotlinx.coroutines.channels.p pVar = q5.this.f8988g;
                this.f9005d = r0Var;
                this.f9002a = q5Var;
                this.f9003b = g5VarD;
                this.f9004c = 1;
                Object objX = pVar.X(this);
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r0Var2 = r0Var;
                obj = objX;
                this.f9005d = r0Var2;
                this.f9002a = null;
                this.f9003b = null;
                this.f9004c = 2;
                if (q5Var.w(g5VarD, (a) obj, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                q5.this.f8989h = null;
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public q5(@qd.l g5 g5Var, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l androidx.compose.ui.unit.e eVar) {
        super(g5Var, function2, eVar);
        this.f8988g = kotlinx.coroutines.channels.s.d(Integer.MAX_VALUE, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        e().a(aVar.a(), aVar.b());
    }

    private final boolean u(g5 g5Var, long j10) {
        return !(g5Var.K(g5Var.A(j10)) == 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float v(m3 m3Var, float f10) {
        g5 g5VarD = d();
        long J = g5VarD.J(g5VarD.z(f10));
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        return g5VarD.I(g5VarD.A(m3Var.a(J, androidx.compose.ui.input.nestedscroll.g.f33760c)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r6.invoke(r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, androidx.compose.foundation.gestures.q5$a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(g5 g5Var, a aVar, Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f8995c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8995c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f8993a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f8995c;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = aVar;
            A(aVar);
            a aVarY = y(this.f8988g);
            if (aVarY != null) {
                A(aVarY);
                objectRefA.f108336a = ((a) objectRefA.f108336a).d(aVarY);
            }
            Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> cVar = new c(g5Var, objectRefA, null);
            bVar.f8995c = 1;
            if (m(cVar, bVar) != obj2) {
            }
            return obj2;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }
        ResultKt.n(obj);
        Function2<androidx.compose.ui.unit.d0, Continuation<? super Unit>, Object> function2C = c();
        androidx.compose.ui.unit.d0 d0VarB = androidx.compose.ui.unit.d0.b(e().b());
        bVar.f8995c = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean x(androidx.compose.ui.input.pointer.s sVar) {
        boolean z10;
        if (!androidx.compose.foundation.k2.f9699k) {
            return false;
        }
        androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.L2(sVar.e());
        if (f0Var != null) {
            List<androidx.compose.ui.input.pointer.e> listT = f0Var.t();
            int size = listT.size();
            z10 = false;
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.input.pointer.e eVar = listT.get(i10);
                long jB = eVar.b() ^ (-9223372034707292160L);
                if (u(d(), jB)) {
                    z10 = !(this.f8988g.n(new a(jB, eVar.e(), false, null)) instanceof t.c) || z10;
                }
            }
            long jW = f0Var.w() ^ (-9223372034707292160L);
            int iJ = sVar.j();
            androidx.compose.ui.input.pointer.w.f33972b.getClass();
            boolean z11 = iJ == androidx.compose.ui.input.pointer.w.f33985o;
            if (u(d(), jW) || z11) {
                z10 = !(this.f8988g.n(new a(jW, f0Var.H(), z11, null)) instanceof t.c) || z10;
            }
        }
        return z10 || g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a y(final kotlinx.coroutines.channels.p<a> pVar) {
        a aVarD = null;
        for (a aVar : (SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1) p3.b(new Function0() { // from class: androidx.compose.foundation.gestures.p5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q5.z(pVar);
            }
        })) {
            aVarD = aVarD == null ? aVar : aVarD.d(aVar);
        }
        return aVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a z(kotlinx.coroutines.channels.p pVar) {
        return (a) kotlinx.coroutines.channels.t.h(pVar.B());
    }

    @Override // androidx.compose.foundation.gestures.n3
    public void h(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        if (androidx.compose.foundation.k2.f9699k) {
            int iJ = sVar.j();
            w.a aVar = androidx.compose.ui.input.pointer.w.f33972b;
            aVar.getClass();
            if (iJ != androidx.compose.ui.input.pointer.w.f33983m) {
                int iJ2 = sVar.j();
                aVar.getClass();
                if (iJ2 != androidx.compose.ui.input.pointer.w.f33984n) {
                    int iJ3 = sVar.j();
                    aVar.getClass();
                    if (iJ3 != androidx.compose.ui.input.pointer.w.f33985o) {
                        return;
                    }
                }
            }
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (listE.get(i10).J()) {
                    return;
                }
            }
            if (uVar == androidx.compose.ui.input.pointer.u.Initial && g()) {
                x(sVar);
                a(sVar);
            }
            if (uVar == androidx.compose.ui.input.pointer.u.Main && !g() && x(sVar)) {
                a(sVar);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.n3
    public void k(@qd.l kotlinx.coroutines.r0 r0Var) {
        if (this.f8989h == null) {
            this.f8989h = kotlinx.coroutines.k.f(r0Var, null, null, new d(null), 3, null);
        }
    }
}