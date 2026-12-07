package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.d1;
import androidx.compose.foundation.gestures.n2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Draggable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0004\u0012!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\r*\u00020\rH\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019JO\u0010 \u001a\u00020\u00112=\u0010\u001f\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00110\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001aH\u0096@¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)J\u0091\u0001\u0010*\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u00042!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\u0004\b*\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010-R\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R1\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R1\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100¨\u00062"}, d2 = {"Landroidx/compose/foundation/gestures/n2;", "Landroidx/compose/foundation/gestures/e2;", "Landroidx/compose/foundation/gestures/o2;", "state", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/t0;", "", "canDrag", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "startDragImmediately", "reverseDirection", "Lo0/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "", "onDragStarted", "Landroidx/compose/ui/unit/d0;", "velocity", "onDragStopped", "<init>", "(Landroidx/compose/foundation/gestures/o2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "qd", "(J)J", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d1$b;", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "yc", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Qc", "(J)V", "Landroidx/compose/foundation/gestures/d1$d;", "event", "Rc", "(Landroidx/compose/foundation/gestures/d1$d;)V", "ld", "()Z", "rd", "Y", "Landroidx/compose/foundation/gestures/o2;", "Z", "p0", "p1", "Lkotlin/jvm/functions/Function1;", "Q1", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDraggable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DNode\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,329:1\n150#2:330\n*S KotlinDebug\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DNode\n*L\n306#1:330\n*E\n"})
public final class n2 extends e2 {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f8903p2 = 8;

    @qd.l
    private Function1<? super androidx.compose.ui.unit.d0, Unit> Q1;

    @qd.l
    private o2 Y;
    private boolean Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f8904p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @qd.l
    private Function1<? super o0.g, Unit> f8905p1;

    /* JADX INFO: compiled from: Draggable2D.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/b1;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.Draggable2DNode$drag$2", f = "Draggable2D.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDraggable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DNode$drag$2\n+ 2 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DNode\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,329:1\n306#2:330\n150#3:331\n*S KotlinDebug\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DNode$drag$2\n*L\n257#1:330\n257#1:331\n*E\n"})
    static final class a extends SuspendLambda implements Function2<b1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> f8908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n2 f8909d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, n2 n2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f8908c = function2;
            this.f8909d = n2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(b1 b1Var, n2 n2Var, d1.b bVar) {
            long jA = bVar.a();
            if (n2Var.f8904p0) {
                jA ^= -9223372034707292160L;
            }
            b1Var.a(jA);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f8908c, this.f8909d, continuation);
            aVar.f8907b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8906a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final b1 b1Var = (b1) this.f8907b;
                Function2<Function1<? super d1.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f8908c;
                final n2 n2Var = this.f8909d;
                Function1<? super d1.b, Unit> function1 = new Function1() { // from class: androidx.compose.foundation.gestures.m2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return n2.a.n(b1Var, n2Var, (d1.b) obj2);
                    }
                };
                this.f8906a = 1;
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b1 b1Var, Continuation<? super Unit> continuation) {
            return ((a) create(b1Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public n2(@qd.l o2 o2Var, @qd.l Function1<? super androidx.compose.ui.input.pointer.t0, Boolean> function1, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z11, boolean z12, @qd.l Function1<? super o0.g, Unit> function12, @qd.l Function1<? super androidx.compose.ui.unit.d0, Unit> function13) {
        super(function1, z10, jVar, null);
        this.Y = o2Var;
        this.Z = z11;
        this.f8904p0 = z12;
        this.f8905p1 = function12;
        this.Q1 = function13;
    }

    private final long qd(long j10) {
        return this.f8904p0 ? j10 ^ (-9223372034707292160L) : j10;
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Qc(long j10) {
        this.f8905p1.invoke(o0.g.d(j10));
    }

    @Override // androidx.compose.foundation.gestures.e2
    public void Rc(@qd.l d1.d dVar) {
        this.Q1.invoke(androidx.compose.ui.unit.d0.b(dVar.a()));
    }

    @Override // androidx.compose.foundation.gestures.e2
    public boolean ld() {
        return this.Z;
    }

    public final void rd(@qd.l o2 o2Var, @qd.l Function1<? super androidx.compose.ui.input.pointer.t0, Boolean> function1, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z11, boolean z12, @qd.l Function1<? super o0.g, Unit> function12, @qd.l Function1<? super androidx.compose.ui.unit.d0, Unit> function13) {
        boolean z13;
        boolean z14 = true;
        if (Intrinsics.g(this.Y, o2Var)) {
            z13 = false;
        } else {
            this.Y = o2Var;
            z13 = true;
        }
        if (this.f8904p0 != z12) {
            this.f8904p0 = z12;
        } else {
            z14 = z13;
        }
        this.f8905p1 = function12;
        this.Q1 = function13;
        this.Z = z11;
        nd(function1, z10, jVar, null, z14);
    }

    @Override // androidx.compose.foundation.gestures.e2
    @qd.m
    public Object yc(@qd.l Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objA = this.Y.a(androidx.compose.foundation.z4.UserInput, new a(function2, this, null), continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }
}