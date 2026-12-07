package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.selection.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a$\u0010\f\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0004\b\f\u0010\r\u001a$\u0010\u0012\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a,\u0010\u0016\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a,\u0010\u001b\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\u0010*\u00020\u000eH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%\"\u0014\u0010(\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "", "", "updateTouchMode", "r", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/foundation/text/selection/v;", "mouseSelectionObserver", "Landroidx/compose/foundation/text/r6;", "textDragObserver", "i", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/c;", "observer", "Landroidx/compose/ui/input/pointer/s;", "downEvent", "n", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clicks", "p", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/s;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/selection/o;", "clicksCounter", "down", "k", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/selection/o;Landroidx/compose/ui/input/pointer/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "Landroidx/compose/ui/input/pointer/f0;", "change1", "change2", "j", "(Landroidx/compose/ui/platform/l5;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z", "a", "I", "STATIC_KEY", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,362:1\n35#2,5:363\n35#2,5:368\n35#2,5:373\n35#2,5:378\n88#2:383\n35#2,5:384\n89#2:389\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n*L\n151#1:363,5\n239#1:368,5\n274#1:373,5\n302#1:378,5\n341#1:383\n341#1:384,5\n341#1:389\n*E\n"})
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f15767a = 8675309;

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0}, l = {340}, m = "awaitDown", n = {"$this$awaitDown"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f15769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15770c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15769b = obj;
            this.f15770c |= Integer.MIN_VALUE;
            return y1.h(null, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2", f = "SelectionGestures.kt", i = {0}, l = {org.objectweb.asm.w.X1, org.objectweb.asm.w.f117665f2, 122, org.objectweb.asm.w.f117690k2}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$awaitSelectionGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,362:1\n88#2:363\n35#2,5:364\n89#2:369\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$awaitSelectionGestures$2\n*L\n117#1:363\n117#1:364,5\n117#1:369\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f15772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o f15773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v f15774e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ r6 f15775f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o oVar, v vVar, r6 r6Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15773d = oVar;
            this.f15774e = vVar;
            this.f15775f = r6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f15773d, this.f15774e, this.f15775f, continuation);
            bVar.f15772c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
        
            if (androidx.compose.foundation.text.selection.y1.k(r1, r2, r3, r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
        
            if (androidx.compose.foundation.text.selection.y1.n(r1, r2, r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
        
            if (androidx.compose.foundation.text.selection.y1.p(r1, r3, r13, r4, r12) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.input.pointer.c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15771b;
            if (i10 == 0) {
                ResultKt.n(obj);
                cVar = (androidx.compose.ui.input.pointer.c) this.f15772c;
                this.f15772c = cVar;
                this.f15771b = 1;
                obj = y1.h(cVar, this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3 && i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            cVar = (androidx.compose.ui.input.pointer.c) this.f15772c;
            ResultKt.n(obj);
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            this.f15773d.g(sVar);
            boolean zB = a2.b(sVar);
            if (zB && androidx.compose.ui.input.pointer.x.o(sVar.d())) {
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                int size = listE.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (!listE.get(i11).J()) {
                    }
                }
                v vVar = this.f15774e;
                o oVar = this.f15773d;
                this.f15772c = null;
                this.f15771b = 2;
            }
            if (!zB) {
                if (this.f15773d.a() == 1) {
                    r6 r6Var = this.f15775f;
                    this.f15772c = null;
                    this.f15771b = 3;
                } else {
                    r6 r6Var2 = this.f15775f;
                    int iA = this.f15773d.a();
                    this.f15772c = null;
                    this.f15771b = 4;
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 1, 1, 1}, l = {267, 294}, m = "mouseSelection", n = {"$this$mouseSelection", "observer", "$this$mouseSelection", "observer", "dragConsumed"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f15778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f15779d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15780e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15779d = obj;
            this.f15780e |= Integer.MIN_VALUE;
            return y1.k(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 1, 1}, l = {org.objectweb.asm.w.B2, org.objectweb.asm.w.F2}, m = "touchSelectionFirstPress", n = {"$this$touchSelectionFirstPress", "observer", "firstDown", "$this$touchSelectionFirstPress", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f15783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f15784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15785e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15784d = obj;
            this.f15785e |= Integer.MIN_VALUE;
            return y1.n(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 0, 1, 1}, l = {org.objectweb.asm.w.B3, 232}, m = "touchSelectionSubsequentPress", n = {"$this$touchSelectionSubsequentPress", "observer", "overSlop", "pointerId", "$this$touchSelectionSubsequentPress", "observer"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1"}, v = 1)
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f15788c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f15789d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f15790e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15791f;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15790e = obj;
            this.f15791f |= Integer.MIN_VALUE;
            return y1.p(null, null, null, 0, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/foundation/text/selection/s;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)Landroidx/compose/foundation/text/selection/s;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", i = {0}, l = {org.objectweb.asm.w.D3}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,362:1\n273#2:363\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1\n*L\n201#1:363\n*E\n"})
    static final class f extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super s>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f15793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f15794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f15795e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j10, Ref.LongRef longRef, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f15794d = j10;
            this.f15795e = longRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.LongRef longRef, androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
            f0Var.a();
            longRef.f108335a = gVar.B();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f15794d, this.f15795e, continuation);
            fVar.f15793c = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.input.pointer.c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15792b;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f15793c;
                long j10 = this.f15794d;
                final Ref.LongRef longRef = this.f15795e;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text.selection.z1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return y1.f.n(longRef, (androidx.compose.ui.input.pointer.f0) obj2, (o0.g) obj3);
                    }
                };
                this.f15793c = cVar2;
                this.f15792b = 1;
                Object objF = androidx.compose.foundation.gestures.x1.F(cVar2, j10, function2, this);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                cVar = cVar2;
                obj = objF;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (androidx.compose.ui.input.pointer.c) this.f15793c;
                ResultKt.n(obj);
            }
            if (((androidx.compose.ui.input.pointer.f0) obj) != null && (this.f15795e.f108335a & 9223372034707292159L) != o0.d.f114479d) {
                return s.Drag;
            }
            androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(cVar.Z8().e());
            if (!androidx.compose.ui.input.pointer.t.e(f0Var)) {
                return s.Cancel;
            }
            f0Var.a();
            return s.Up;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super s> continuation) {
            return ((f) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f15796a;

        /* JADX INFO: compiled from: SelectionGestures.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", f = "SelectionGestures.kt", i = {0}, l = {org.objectweb.asm.w.G1}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"}, v = 1)
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f15797b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f15798c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f15799d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f15799d = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f15799d, continuation);
                aVar.f15798c = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r4.f15797b
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    java.lang.Object r1 = r4.f15798c
                    androidx.compose.ui.input.pointer.c r1 = (androidx.compose.ui.input.pointer.c) r1
                    kotlin.ResultKt.n(r5)
                    goto L2e
                L11:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L19:
                    kotlin.ResultKt.n(r5)
                    java.lang.Object r5 = r4.f15798c
                    androidx.compose.ui.input.pointer.c r5 = (androidx.compose.ui.input.pointer.c) r5
                    r1 = r5
                L21:
                    androidx.compose.ui.input.pointer.u r5 = androidx.compose.ui.input.pointer.u.Initial
                    r4.f15798c = r1
                    r4.f15797b = r2
                    java.lang.Object r5 = r1.W8(r5, r4)
                    if (r5 != r0) goto L2e
                    return r0
                L2e:
                    androidx.compose.ui.input.pointer.s r5 = (androidx.compose.ui.input.pointer.s) r5
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r3 = r4.f15799d
                    boolean r5 = androidx.compose.foundation.text.selection.a2.b(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                    r3.invoke(r5)
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.y1.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super Boolean, Unit> function1) {
            this.f15796a = function1;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objT6 = n0Var.T6(new a(this.f15796a, null), continuation);
            return objT6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objT6 : Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0040 -> B:18:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h(androidx.compose.ui.input.pointer.c cVar, Continuation<? super androidx.compose.ui.input.pointer.s> continuation) {
        a aVar;
        int size;
        int i10;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i11 = aVar.f15770c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f15770c = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objW8 = aVar.f15769b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f15770c;
        if (i12 == 0) {
            ResultKt.n(objW8);
            androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Main;
            aVar.f15768a = cVar;
            aVar.f15770c = 1;
            objW8 = cVar.W8(uVar, aVar);
            if (objW8 == coroutineSingletons) {
            }
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) objW8;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            i10 = 0;
            while (i10 < size) {
            }
            return sVar;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        cVar = (androidx.compose.ui.input.pointer.c) aVar.f15768a;
        ResultKt.n(objW8);
        androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) objW8;
        List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
        size = listE2.size();
        i10 = 0;
        while (i10 < size) {
            if (androidx.compose.ui.input.pointer.t.b(listE2.get(i10))) {
                i10++;
            } else {
                androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Main;
                aVar.f15768a = cVar;
                aVar.f15770c = 1;
                objW8 = cVar.W8(uVar2, aVar);
                if (objW8 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                androidx.compose.ui.input.pointer.s sVar22 = (androidx.compose.ui.input.pointer.s) objW8;
                List<androidx.compose.ui.input.pointer.f0> listE22 = sVar22.e();
                size = listE22.size();
                i10 = 0;
                while (i10 < size) {
                }
            }
        }
        return sVar22;
    }

    @qd.m
    public static final Object i(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l v vVar, @qd.l r6 r6Var, @qd.l Continuation<? super Unit> continuation) {
        Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new b(new o(n0Var.c()), vVar, r6Var, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(androidx.compose.ui.platform.l5 l5Var, androidx.compose.ui.input.pointer.f0 f0Var, androidx.compose.ui.input.pointer.f0 f0Var2) {
        return o0.g.m(o0.g.v(f0Var.x(), f0Var2.x())) < androidx.compose.foundation.gestures.x1.r0(l5Var, f0Var.G());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0095 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:20:0x004c, B:31:0x008d, B:33:0x0095, B:35:0x00a6, B:37:0x00b2, B:28:0x0073), top: B:69:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:54:0x0118, B:56:0x0120, B:58:0x0124, B:60:0x0135, B:62:0x0141, B:50:0x00eb), top: B:69:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l final v vVar, @qd.l o oVar, @qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l Continuation<? super Unit> continuation) {
        c cVar2;
        androidx.compose.ui.input.pointer.c cVar3;
        Ref.BooleanRef booleanRef;
        int size;
        if (continuation instanceof c) {
            cVar2 = (c) continuation;
            int i10 = cVar2.f15780e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f15780e = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(continuation);
            }
        }
        Object objO0 = cVar2.f15779d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f15780e;
        int i12 = 0;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.n(objO0);
                    androidx.compose.ui.input.pointer.f0 f0Var = sVar.e().get(0);
                    if (!androidx.compose.ui.input.pointer.x.r(sVar.h())) {
                        int iA = oVar.a();
                        final c1 c1VarN = iA != 1 ? iA != 2 ? c1.f15314a.n() : c1.f15314a.o() : c1.f15314a.m();
                        if (vVar.b(f0Var.x(), c1VarN, oVar.a())) {
                            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                            booleanRef2.f108329a = !Intrinsics.g(c1VarN, c1.f15314a.m());
                            long jU = f0Var.u();
                            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.selection.v1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return y1.m(vVar, c1VarN, booleanRef2, (androidx.compose.ui.input.pointer.f0) obj);
                                }
                            };
                            cVar2.f15776a = cVar;
                            cVar2.f15777b = vVar;
                            cVar2.f15778c = booleanRef2;
                            cVar2.f15780e = 2;
                            objO0 = androidx.compose.foundation.gestures.x1.o0(cVar, jU, function1, cVar2);
                            if (objO0 != coroutineSingletons) {
                                cVar3 = cVar;
                                booleanRef = booleanRef2;
                                if (((Boolean) objO0).booleanValue()) {
                                    List<androidx.compose.ui.input.pointer.f0> listE = cVar3.Z8().e();
                                    size = listE.size();
                                    while (i12 < size) {
                                    }
                                }
                                vVar.c();
                            }
                            return coroutineSingletons;
                        }
                    } else if (vVar.e(f0Var.x())) {
                        f0Var.a();
                        long jU2 = f0Var.u();
                        Function1 function12 = new Function1() { // from class: androidx.compose.foundation.text.selection.u1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return y1.l(vVar, (androidx.compose.ui.input.pointer.f0) obj);
                            }
                        };
                        cVar2.f15776a = cVar;
                        cVar2.f15777b = vVar;
                        cVar2.f15780e = 1;
                        objO0 = androidx.compose.foundation.gestures.x1.o0(cVar, jU2, function12, cVar2);
                        if (objO0 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (((Boolean) objO0).booleanValue()) {
                        }
                    }
                } else if (i11 == 1) {
                    vVar = (v) cVar2.f15777b;
                    cVar = (androidx.compose.ui.input.pointer.c) cVar2.f15776a;
                    ResultKt.n(objO0);
                    if (((Boolean) objO0).booleanValue()) {
                        List<androidx.compose.ui.input.pointer.f0> listE2 = cVar.Z8().e();
                        int size2 = listE2.size();
                        while (i12 < size2) {
                            androidx.compose.ui.input.pointer.f0 f0Var2 = listE2.get(i12);
                            if (androidx.compose.ui.input.pointer.t.d(f0Var2)) {
                                f0Var2.a();
                            }
                            i12++;
                        }
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) cVar2.f15778c;
                    vVar = (v) cVar2.f15777b;
                    cVar3 = (androidx.compose.ui.input.pointer.c) cVar2.f15776a;
                    ResultKt.n(objO0);
                    if (((Boolean) objO0).booleanValue() && booleanRef.f108329a) {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = cVar3.Z8().e();
                        size = listE3.size();
                        while (i12 < size) {
                            androidx.compose.ui.input.pointer.f0 f0Var3 = listE3.get(i12);
                            if (androidx.compose.ui.input.pointer.t.d(f0Var3)) {
                                f0Var3.a();
                            }
                            i12++;
                        }
                    }
                    vVar.c();
                }
                return Unit.f107790a;
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(v vVar, androidx.compose.ui.input.pointer.f0 f0Var) {
        if (vVar.d(f0Var.x())) {
            f0Var.a();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(v vVar, c1 c1Var, Ref.BooleanRef booleanRef, androidx.compose.ui.input.pointer.f0 f0Var) {
        if (vVar.a(f0Var.x(), c1Var)) {
            f0Var.a();
            booleanRef.f108329a = true;
        }
        return Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object n(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l final r6 r6Var, @qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l Continuation<? super Unit> continuation) {
        d dVar;
        androidx.compose.ui.input.pointer.f0 f0Var;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f15785e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f15785e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objB = dVar.f15784d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f15785e;
        try {
            if (i11 == 0) {
                ResultKt.n(objB);
                f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar.e());
                long jU = f0Var.u();
                dVar.f15781a = cVar;
                dVar.f15782b = r6Var;
                dVar.f15783c = f0Var;
                dVar.f15785e = 1;
                objB = androidx.compose.foundation.gestures.x1.B(cVar, jU, dVar);
                if (objB == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r6Var = (r6) dVar.f15782b;
                cVar = (androidx.compose.ui.input.pointer.c) dVar.f15781a;
                ResultKt.n(objB);
                if (((Boolean) objB).booleanValue()) {
                    List<androidx.compose.ui.input.pointer.f0> listE = cVar.Z8().e();
                    int size = listE.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        androidx.compose.ui.input.pointer.f0 f0Var2 = listE.get(i12);
                        if (androidx.compose.ui.input.pointer.t.d(f0Var2)) {
                            f0Var2.a();
                        }
                    }
                    r6Var.onStop();
                } else {
                    r6Var.onCancel();
                }
                return Unit.f107790a;
            }
            androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) dVar.f15783c;
            r6Var = (r6) dVar.f15782b;
            androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) dVar.f15781a;
            ResultKt.n(objB);
            f0Var = f0Var3;
            cVar = cVar2;
            androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) objB;
            if (f0Var4 != null && j(cVar.c(), f0Var, f0Var4)) {
                r6Var.c(f0Var4.x(), a2.a());
                long jU2 = f0Var4.u();
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.selection.w1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return y1.o(r6Var, (androidx.compose.ui.input.pointer.f0) obj);
                    }
                };
                dVar.f15781a = cVar;
                dVar.f15782b = r6Var;
                dVar.f15783c = null;
                dVar.f15785e = 2;
                objB = androidx.compose.foundation.gestures.x1.o0(cVar, jU2, function1, dVar);
            }
            return Unit.f107790a;
        } catch (CancellationException e10) {
            r6Var.onCancel();
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(r6 r6Var, androidx.compose.ui.input.pointer.f0 f0Var) {
        r6Var.b(androidx.compose.ui.input.pointer.t.k(f0Var));
        f0Var.a();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e2, code lost:
    
        if (r14 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p(androidx.compose.ui.input.pointer.c cVar, final r6 r6Var, androidx.compose.ui.input.pointer.s sVar, int i10, Continuation<? super Unit> continuation) {
        e eVar;
        long jU;
        Ref.LongRef longRef;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i11 = eVar.f15791f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f15791f = i11 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objG7 = eVar.f15790e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = eVar.f15791f;
        try {
            if (i12 == 0) {
                ResultKt.n(objG7);
                androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar.e());
                jU = f0Var.u();
                r6Var.c(f0Var.x(), i10 > 2 ? c1.f15314a.n() : c1.f15314a.o());
                longRef = new Ref.LongRef();
                o0.g.f114490b.getClass();
                longRef.f108335a = o0.g.f114493e;
                long j10 = cVar.c().j();
                f fVar = new f(jU, longRef, null);
                eVar.f15786a = cVar;
                eVar.f15787b = r6Var;
                eVar.f15788c = longRef;
                eVar.f15789d = jU;
                eVar.f15791f = 1;
                objG7 = cVar.g7(j10, fVar, eVar);
                if (objG7 == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r6Var = (r6) eVar.f15787b;
                cVar = (androidx.compose.ui.input.pointer.c) eVar.f15786a;
                ResultKt.n(objG7);
                if (((Boolean) objG7).booleanValue()) {
                    List<androidx.compose.ui.input.pointer.f0> listE = cVar.Z8().e();
                    int size = listE.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        androidx.compose.ui.input.pointer.f0 f0Var2 = listE.get(i13);
                        if (androidx.compose.ui.input.pointer.t.d(f0Var2)) {
                            f0Var2.a();
                        }
                    }
                    r6Var.onStop();
                } else {
                    r6Var.onCancel();
                }
                return Unit.f107790a;
            }
            long j11 = eVar.f15789d;
            longRef = (Ref.LongRef) eVar.f15788c;
            r6 r6Var2 = (r6) eVar.f15787b;
            androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) eVar.f15786a;
            try {
                ResultKt.n(objG7);
                jU = j11;
                r6Var = r6Var2;
                cVar = cVar2;
            } catch (CancellationException e10) {
                e = e10;
                r6Var = r6Var2;
                r6Var.onCancel();
                throw e;
            }
            s sVar2 = (s) objG7;
            if (sVar2 == null) {
                sVar2 = s.Timeout;
            }
            if (sVar2 == s.Cancel) {
                r6Var.onCancel();
                return Unit.f107790a;
            }
            if (sVar2 == s.Up) {
                r6Var.onStop();
                return Unit.f107790a;
            }
            if (sVar2 == s.Drag) {
                r6Var.b(longRef.f108335a);
            }
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.selection.x1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y1.q(r6Var, (androidx.compose.ui.input.pointer.f0) obj);
                }
            };
            eVar.f15786a = cVar;
            eVar.f15787b = r6Var;
            eVar.f15788c = null;
            eVar.f15791f = 2;
            objG7 = androidx.compose.foundation.gestures.x1.o0(cVar, jU, function1, eVar);
        } catch (CancellationException e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(r6 r6Var, androidx.compose.ui.input.pointer.f0 f0Var) {
        r6Var.b(androidx.compose.ui.input.pointer.t.k(f0Var));
        f0Var.a();
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 r(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super Boolean, Unit> function1) {
        return androidx.compose.ui.input.pointer.a1.e(g0Var, Integer.valueOf(f15767a), new g(function1));
    }
}