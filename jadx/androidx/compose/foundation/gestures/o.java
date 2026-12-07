package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.d1;
import androidx.compose.foundation.gestures.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BW\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010\"\u001a\u00020\u0019*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\u0019*\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010#J\u0013\u0010%\u001a\u00020 *\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010\u0015JO\u00103\u001a\u00020\u00132=\u00102\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00130+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001300\u0012\u0006\u0012\u0004\u0018\u0001010*H\u0096@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u001dH\u0016¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00132\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0016¢\u0006\u0004\b<\u0010=J]\u0010>\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b>\u0010\u0012R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010DR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010N\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bJ\u0010I\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\u0018R\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010=¨\u0006U"}, d2 = {"Landroidx/compose/foundation/gestures/o;", "T", "Landroidx/compose/foundation/gestures/e2;", "Landroidx/compose/foundation/gestures/y;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/f5;", "overscrollEffect", "startDragImmediately", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "<init>", "(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Ljava/lang/Boolean;Landroidx/compose/foundation/gestures/y2;)V", "", "Jd", "()V", "newFlingBehavior", "Kd", "(Landroidx/compose/foundation/gestures/y2;)V", "", "velocity", "yd", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo0/g;", "Gd", "(F)J", "Landroidx/compose/ui/unit/d0;", "Hd", "Ed", "(J)F", "Fd", "Bd", "(J)J", "Cd", "Pb", "r0", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/d1$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "yc", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "Qc", "(J)V", "Landroidx/compose/foundation/gestures/d1$d;", "event", "Rc", "(Landroidx/compose/foundation/gestures/d1$d;)V", "ld", "()Z", "Id", "Y", "Landroidx/compose/foundation/gestures/y;", "Z", "Landroidx/compose/foundation/gestures/u3;", "p0", "Ljava/lang/Boolean;", "p1", "Landroidx/compose/foundation/f5;", "Q1", "p2", "Landroidx/compose/foundation/gestures/y2;", "w2", "zd", "()Landroidx/compose/foundation/gestures/y2;", "Dd", "resolvedFlingBehavior", "Landroidx/compose/ui/unit/e;", "x2", "Landroidx/compose/ui/unit/e;", "density", "Ad", "isReverseDirection", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1819:1\n1#2:1820\n30#3:1821\n53#4,3:1822\n70#4:1826\n60#4:1829\n69#5:1825\n65#5:1828\n23#6:1827\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableNode\n*L\n521#1:1821\n521#1:1822,3\n534#1:1826\n534#1:1829\n534#1:1825\n534#1:1828\n534#1:1827\n*E\n"})
final class o<T> extends e2 {

    @qd.m
    private Boolean Q1;

    @qd.l
    private y<T> Y;

    @qd.l
    private u3 Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.m
    private Boolean f8924p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.f5 f8925p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.m
    private y2 f8926p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public y2 f8927w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f8928x2;

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/p2;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {HttpStatus.SC_PRECONDITION_FAILED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.a, p2<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> f8931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o<T> f8932d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, o<T> oVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f8931c = function2;
            this.f8932d = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(final o oVar, final androidx.compose.foundation.gestures.a aVar, d1.b bVar) {
            float fFd = oVar.Fd(oVar.Cd(bVar.a()));
            if (oVar.f8925p1 == null) {
                androidx.compose.foundation.gestures.a.b(aVar, oVar.Y.M(fFd), 0.0f, 2, null);
            } else {
                androidx.compose.foundation.f5 f5Var = oVar.f8925p1;
                Intrinsics.m(f5Var);
                long jGd = oVar.Gd(fFd);
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                f5Var.C(jGd, androidx.compose.ui.input.nestedscroll.g.f33760c, new Function1() { // from class: androidx.compose.foundation.gestures.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o.a.z(oVar, aVar, (o0.g) obj);
                    }
                });
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o0.g z(o oVar, androidx.compose.foundation.gestures.a aVar, o0.g gVar) {
            float fM = oVar.Y.M(oVar.Fd(gVar.B()));
            long jGd = oVar.Gd(fM - oVar.Y.P());
            androidx.compose.foundation.gestures.a.b(aVar, fM, 0.0f, 2, null);
            return o0.g.d(jGd);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8929a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final androidx.compose.foundation.gestures.a aVar = (androidx.compose.foundation.gestures.a) this.f8930b;
                Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f8931c;
                final o<T> oVar = this.f8932d;
                Function1<? super d1.b, Unit> function1 = new Function1() { // from class: androidx.compose.foundation.gestures.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return o.a.q(oVar, aVar, (d1.b) obj2);
                    }
                };
                this.f8929a = 1;
                if (function2.invoke(function1, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object r(androidx.compose.foundation.gestures.a aVar, p2<T> p2Var, Continuation<? super Unit> continuation) {
            a aVar2 = new a(this.f8931c, this.f8932d, continuation);
            aVar2.f8930b = aVar;
            return aVar2.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode", f = "AnchoredDraggable.kt", i = {1}, l = {459, 462}, m = "fling", n = {"leftoverVelocity"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o<T> f8935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8936d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o<T> oVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f8935c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8934b = obj;
            this.f8936d |= Integer.MIN_VALUE;
            return this.f8935c.yd(0.0f, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/p2;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2", f = "AnchoredDraggable.kt", i = {}, l = {473}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.a, p2<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o<T> f8939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f8940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f8941e;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/o$c$a", "Landroidx/compose/foundation/gestures/d4;", "", "pixels", "f", "(F)F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements d4 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o<T> f8942a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.gestures.a f8943b;

            a(o<T> oVar, androidx.compose.foundation.gestures.a aVar) {
                this.f8942a = oVar;
                this.f8943b = aVar;
            }

            @Override // androidx.compose.foundation.gestures.d4
            public float f(float f10) {
                float fM = ((o) this.f8942a).Y.M(f10);
                float fA = fM - ((o) this.f8942a).Y.A();
                androidx.compose.foundation.gestures.a.b(this.f8943b, fM, 0.0f, 2, null);
                return fA;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o<T> oVar, Ref.FloatRef floatRef, float f10, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f8939c = oVar;
            this.f8940d = floatRef;
            this.f8941e = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.FloatRef floatRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8937a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.gestures.a aVar = (androidx.compose.foundation.gestures.a) this.f8938b;
                o<T> oVar = this.f8939c;
                a aVar2 = new a(oVar, aVar);
                y2 y2VarZd = oVar.zd();
                Ref.FloatRef floatRef2 = this.f8940d;
                float f10 = this.f8941e;
                this.f8938b = floatRef2;
                this.f8937a = 1;
                obj = y2VarZd.a(aVar2, f10, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                floatRef = floatRef2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                floatRef = (Ref.FloatRef) this.f8938b;
                ResultKt.n(obj);
            }
            floatRef.f108333a = ((Number) obj).floatValue();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(androidx.compose.foundation.gestures.a aVar, p2<T> p2Var, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f8939c, this.f8940d, this.f8941e, continuation);
            cVar.f8938b = aVar;
            return cVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", f = "AnchoredDraggable.kt", i = {}, l = {438, 440}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o<T> f8945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d1.d f8946c;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/d0;", "availableVelocity", "<anonymous>", "(Landroidx/compose/ui/unit/d0;)Landroidx/compose/ui/unit/d0;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", f = "AnchoredDraggable.kt", i = {0}, l = {442}, m = "invokeSuspend", n = {"availableVelocity"}, s = {"J$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<androidx.compose.ui.unit.d0, Continuation<? super androidx.compose.ui.unit.d0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8947a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ long f8948b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o<T> f8949c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o<T> oVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8949c = oVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8949c, continuation);
                aVar.f8948b = ((androidx.compose.ui.unit.d0) obj).v();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(androidx.compose.ui.unit.d0 d0Var, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
                return j(d0Var.v(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long jHd;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8947a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    long j10 = this.f8948b;
                    o<T> oVar = this.f8949c;
                    float fEd = oVar.Ed(j10);
                    this.f8948b = j10;
                    this.f8947a = 1;
                    obj = oVar.yd(fEd, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    jHd = j10;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jHd = this.f8948b;
                    ResultKt.n(obj);
                }
                float fFloatValue = ((Number) obj).floatValue();
                float fP = ((o) this.f8949c).Y.P();
                float fH = ((o) this.f8949c).Y.t().h();
                if (fP >= ((o) this.f8949c).Y.t().f() || fP <= fH) {
                    jHd = this.f8949c.Hd(fFloatValue);
                }
                return androidx.compose.ui.unit.d0.b(jHd);
            }

            public final Object j(long j10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
                return ((a) create(androidx.compose.ui.unit.d0.b(j10), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(o<T> oVar, d1.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8945b = oVar;
            this.f8946c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f8945b, this.f8946c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r1.yd(r8, r7) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
        
            if (r1.D(r3, r8, r7) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8944a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o<T> oVar = this.f8945b;
                float fEd = oVar.Ed(oVar.Bd(this.f8946c.a()));
                if (((o) this.f8945b).f8925p1 == null) {
                    o<T> oVar2 = this.f8945b;
                    this.f8944a = 1;
                } else {
                    androidx.compose.foundation.f5 f5Var = ((o) this.f8945b).f8925p1;
                    Intrinsics.m(f5Var);
                    long jHd = this.f8945b.Hd(fEd);
                    a aVar = new a(this.f8945b, null);
                    this.f8944a = 2;
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                ResultKt.n(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                Unit unit = Unit.f107790a;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public o(@qd.l y<T> yVar, @qd.l u3 u3Var, boolean z10, @qd.m Boolean bool, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m Boolean bool2, @qd.m y2 y2Var) {
        super(k.f8751a, z10, jVar, u3Var);
        this.Y = yVar;
        this.Z = u3Var;
        this.f8924p0 = bool;
        this.f8925p1 = f5Var;
        this.Q1 = bool2;
        this.f8926p2 = y2Var;
    }

    private final boolean Ad() {
        Boolean bool = this.f8924p0;
        if (bool == null) {
            return androidx.compose.ui.node.k.z(this).getLayoutDirection() == androidx.compose.ui.unit.x.Rtl && this.Z == u3.Horizontal;
        }
        Intrinsics.m(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Bd(long j10) {
        return androidx.compose.ui.unit.d0.s(j10, Ad() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Cd(long j10) {
        return o0.g.y(j10, Ad() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float Ed(long j10) {
        return this.Z == u3.Vertical ? androidx.compose.ui.unit.d0.n(j10) : androidx.compose.ui.unit.d0.l(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float Fd(long j10) {
        return Float.intBitsToFloat((int) (this.Z == u3.Vertical ? j10 & 4294967295L : j10 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Gd(float f10) {
        u3 u3Var = this.Z;
        float f11 = u3Var == u3.Horizontal ? f10 : 0.0f;
        if (u3Var != u3.Vertical) {
            f10 = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Hd(float f10) {
        u3 u3Var = this.Z;
        float f11 = u3Var == u3.Horizontal ? f10 : 0.0f;
        if (u3Var != u3.Vertical) {
            f10 = 0.0f;
        }
        return androidx.compose.ui.unit.e0.a(f11, f10);
    }

    private final void Jd() {
        androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
        androidx.compose.ui.unit.e eVar = this.f8928x2;
        if (eVar == null || !Intrinsics.g(eVar, eVarA)) {
            this.f8928x2 = eVarA;
            Kd(this.f8926p2);
        }
    }

    private final void Kd(y2 y2Var) {
        if (y2Var == null) {
            androidx.compose.foundation.gestures.c cVar = androidx.compose.foundation.gestures.c.f8354a;
            androidx.compose.animation.core.n nVarF = cVar.f();
            Function1 function1E = cVar.e();
            androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
            this.f8928x2 = eVarA;
            y2Var = k.F(this.Y, eVarA, function1E, nVarF);
        }
        this.f8927w2 = y2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object yd(float f10, Continuation<? super Float> continuation) {
        b bVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f8936d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8936d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        b bVar2 = bVar;
        Object obj = bVar2.f8934b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f8936d;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.Y.I()) {
                y<T> yVar = this.Y;
                bVar2.f8936d = 1;
                Object objB0 = yVar.b0(f10, bVar2);
                if (objB0 != coroutineSingletons) {
                    return objB0;
                }
            } else {
                Ref.FloatRef floatRef2 = new Ref.FloatRef();
                floatRef2.f108333a = f10;
                y<T> yVar2 = this.Y;
                c cVar = new c(this, floatRef2, f10, null);
                bVar2.f8933a = floatRef2;
                bVar2.f8936d = 2;
                if (y.n(yVar2, null, cVar, bVar2, 1, null) != coroutineSingletons) {
                    floatRef = floatRef2;
                }
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            ResultKt.n(obj);
            return obj;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        floatRef = (Ref.FloatRef) bVar2.f8933a;
        ResultKt.n(obj);
        return new Float(floatRef.f108333a);
    }

    public final void Dd(@qd.l y2 y2Var) {
        this.f8927w2 = y2Var;
    }

    public final void Id(@qd.l y<T> yVar, @qd.l u3 u3Var, boolean z10, @qd.m Boolean bool, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m Boolean bool2, @qd.m y2 y2Var) {
        boolean z11;
        boolean z12;
        this.f8926p2 = y2Var;
        if (Intrinsics.g(this.Y, yVar)) {
            z11 = false;
        } else {
            this.Y = yVar;
            Kd(y2Var);
            z11 = true;
        }
        if (this.Z != u3Var) {
            this.Z = u3Var;
            z11 = true;
        }
        if (Intrinsics.g(this.f8924p0, bool)) {
            z12 = z11;
        } else {
            this.f8924p0 = bool;
            z12 = true;
        }
        this.Q1 = bool2;
        this.f8925p1 = f5Var;
        e2.od(this, null, z10, jVar, u3Var, z12, 1, null);
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        Kd(this.f8926p2);
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Qc(long j10) {
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Rc(@qd.l d1.d dVar) {
        if (Lb()) {
            kotlinx.coroutines.k.f(Bb(), null, null, new d(this, dVar, null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    public boolean ld() {
        Boolean bool = this.Q1;
        return bool != null ? bool.booleanValue() : this.Y.L();
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        s4();
        if (Lb()) {
            Jd();
        }
    }

    @Override // androidx.compose.foundation.gestures.e2
    @qd.m
    public Object yc(@qd.l Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objN = y.n(this.Y, null, new a(function2, this, null), continuation, 1, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @qd.l
    public final y2 zd() {
        y2 y2Var = this.f8927w2;
        if (y2Var != null) {
            return y2Var;
        }
        Intrinsics.S("resolvedFlingBehavior");
        throw null;
    }
}