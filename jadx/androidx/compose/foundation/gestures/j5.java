package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.f3;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u008d\u0001\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0095\u0001\u0010\u0014\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012-\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0016\u001a\u00020\u0003*\u00020\u000fH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0018*\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001b\u001a]\u0010\u001c\u001a\u00020\u0003*\u00020\u00002/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001e\u0010 \u001a\u00020\u0018*\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0087@¢\u0006\u0004\b \u0010!\u001a(\u0010$\u001a\u00020\u0018*\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b$\u0010%\u001a(\u0010&\u001a\u00020\u0018*\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\"H\u0080@¢\u0006\u0004\b&\u0010%\u001a%\u0010)\u001a\u00020\u001e*\u00020'2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u001eH\u0000¢\u0006\u0004\b)\u0010*\u001a\u0016\u0010+\u001a\u0004\u0018\u00010\u0018*\u00020\u000fH\u0087@¢\u0006\u0004\b+\u0010\u0017\u001a \u0010,\u001a\u0004\u0018\u00010\u0018*\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020.*\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020\"H\u0080@¢\u0006\u0004\b/\u0010-\u001aN\u00106\u001a\u000200*\u00020\u00102\u0006\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022'\u00105\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t04¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b6\u00107\";\u0010:\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Lkotlin/Function1;", "Lo0/g;", "", "onDoubleTap", "onLongPress", "Lkotlin/Function3;", "Landroidx/compose/foundation/gestures/v3;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onPress", "onTap", "n", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/c;", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/compose/foundation/gestures/w3;", "pressScope", "t", "(Landroidx/compose/ui/input/pointer/c;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/w3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/f0;", "firstUp", "j", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requireUnconsumed", "e", "(Landroidx/compose/ui/input/pointer/c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/u;", "pass", "d", "(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "Landroidx/compose/ui/input/pointer/s;", "onlyPrimaryMouseButton", "p", "(Landroidx/compose/ui/input/pointer/s;ZZ)Z", "x", "w", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/f3;", "u", "Lkotlinx/coroutines/m2;", "resetJob", "Lkotlinx/coroutines/t0;", "start", "Lkotlin/Function2;", "block", "r", "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;", "a", "Lkotlin/jvm/functions/Function3;", "NoPressGesture", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,521:1\n35#2,5:522\n103#2:527\n35#2,5:528\n104#2:533\n88#2:534\n35#2,5:535\n89#2:540\n88#2:541\n35#2,5:542\n89#2:547\n88#2:548\n35#2,5:549\n89#2:554\n103#2:555\n35#2,5:556\n104#2:561\n103#2:562\n35#2,5:563\n104#2:568\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt\n*L\n237#1:522,5\n238#1:527\n238#1:528,5\n238#1:533\n347#1:534\n347#1:535,5\n347#1:540\n350#1:541\n350#1:542,5\n350#1:547\n379#1:548\n379#1:549,5\n379#1:554\n385#1:555\n385#1:556,5\n385#1:561\n393#1:562\n393#1:563,5\n393#1:568\n*E\n"})
public final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function3<v3, o0.g, Continuation<? super Unit>, Object> f8640a = new a(3, null);

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function3<v3, o0.g, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8641a;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8641a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        public final Object j(v3 v3Var, long j10, Continuation<? super Unit> continuation) {
            return new a(3, continuation).invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
            return j(v3Var, gVar.B(), continuation);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {v.a.f39365r}, m = "awaitFirstDown", n = {"$this$awaitFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8646e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8645d = obj;
            this.f8646e |= Integer.MIN_VALUE;
            return j5.d(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {330}, m = "awaitPrimaryFirstDown", n = {"$this$awaitPrimaryFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8651e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8650d = obj;
            this.f8651e |= Integer.MIN_VALUE;
            return j5.h(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/f0;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)Landroidx/compose/ui/input/pointer/f0;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", i = {0, 0}, l = {254}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"}, v = 1)
    static final class d extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super androidx.compose.ui.input.pointer.f0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f8652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f8654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.f0 f8655e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.input.pointer.f0 f0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8655e = f0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f8655e, continuation);
            dVar.f8654d = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0044 -> B:12:0x0047). Please report as a decompilation issue!!! */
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
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r13.f8653c
                r2 = 1
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L14
                long r3 = r13.f8652b
                java.lang.Object r1 = r13.f8654d
                androidx.compose.ui.input.pointer.c r1 = (androidx.compose.ui.input.pointer.c) r1
                kotlin.ResultKt.n(r14)
                r7 = r1
                goto L47
            L14:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1c:
                kotlin.ResultKt.n(r14)
                java.lang.Object r14 = r13.f8654d
                androidx.compose.ui.input.pointer.c r14 = (androidx.compose.ui.input.pointer.c) r14
                androidx.compose.ui.input.pointer.f0 r1 = r13.f8655e
                long r3 = r1.H()
                androidx.compose.ui.platform.l5 r1 = r14.c()
                r1.getClass()
                r5 = 40
                long r5 = r5 + r3
                r7 = r14
                r3 = r5
            L35:
                r13.f8654d = r7
                r13.f8652b = r3
                r13.f8653c = r2
                r11 = 3
                r12 = 0
                r8 = 0
                r9 = 0
                r10 = r13
                java.lang.Object r14 = androidx.compose.foundation.gestures.j5.f(r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L47
                return r0
            L47:
                androidx.compose.ui.input.pointer.f0 r14 = (androidx.compose.ui.input.pointer.f0) r14
                long r5 = r14.H()
                int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r1 < 0) goto L35
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.j5.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
            return ((d) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {236}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8658c;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8657b = obj;
            this.f8658c |= Integer.MIN_VALUE;
            return j5.k(null, this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.n0 f8661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f8663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w3 f8664f;

        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {0, 0, 1}, l = {277, 283}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "resetJob", "resetJob"}, s = {"L$0", "L$1", "L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapAndPress$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f8665b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f8666c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private /* synthetic */ Object f8667d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f8668e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8669f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1<o0.g, Unit> f8670g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ w3 f8671h;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.j5$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0061a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f8672a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8673b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ w3 f8674c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.input.pointer.f0 f8675d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0061a(Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, w3 w3Var, androidx.compose.ui.input.pointer.f0 f0Var, Continuation<? super C0061a> continuation) {
                    super(2, continuation);
                    this.f8673b = function3;
                    this.f8674c = w3Var;
                    this.f8675d = f0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0061a(this.f8673b, this.f8674c, this.f8675d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f8672a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        Function3<v3, o0.g, Continuation<? super Unit>, Object> function3 = this.f8673b;
                        w3 w3Var = this.f8674c;
                        o0.g gVarD = o0.g.d(this.f8675d.x());
                        this.f8672a = 1;
                        if (function3.r(w3Var, gVarD, this) == coroutineSingletons) {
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
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0061a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f8676a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ w3 f8677b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(w3 w3Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f8677b = w3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f8677b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.f8676a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    this.f8677b.i();
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f8678a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ w3 f8679b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(w3 w3Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f8679b = w3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f8679b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.f8678a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    this.f8679b.o();
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$resetJob$1", f = "TapGestureDetector.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f8680a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ w3 f8681b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(w3 w3Var, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f8681b = w3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f8681b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f8680a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        w3 w3Var = this.f8681b;
                        this.f8680a = 1;
                        if (w3Var.w(this) == coroutineSingletons) {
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
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(kotlinx.coroutines.r0 r0Var, Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super o0.g, Unit> function1, w3 w3Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8668e = r0Var;
                this.f8669f = function3;
                this.f8670g = function1;
                this.f8671h = w3Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8668e, this.f8669f, this.f8670g, this.f8671h, continuation);
                aVar.f8667d = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
            
                if (r0 == r6) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                androidx.compose.ui.input.pointer.c cVar;
                Object objF;
                kotlinx.coroutines.m2 m2Var;
                Object objY;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8666c;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    cVar = (androidx.compose.ui.input.pointer.c) this.f8667d;
                    kotlinx.coroutines.m2 m2VarF = kotlinx.coroutines.k.f(this.f8668e, null, kotlinx.coroutines.t0.UNDISPATCHED, new d(this.f8671h, null), 1, null);
                    this.f8667d = cVar;
                    this.f8665b = m2VarF;
                    this.f8666c = 1;
                    objF = j5.f(cVar, false, null, this, 3, null);
                    if (objF != coroutineSingletons) {
                        m2Var = m2VarF;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlinx.coroutines.m2 m2Var2 = (kotlinx.coroutines.m2) this.f8667d;
                    ResultKt.n(obj);
                    m2Var = m2Var2;
                    objY = obj;
                    androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) objY;
                    if (f0Var == null) {
                        j5.s(this.f8668e, m2Var, null, new b(this.f8671h, null), 2, null);
                    } else {
                        f0Var.a();
                        j5.s(this.f8668e, m2Var, null, new c(this.f8671h, null), 2, null);
                        Function1<o0.g, Unit> function1 = this.f8670g;
                        if (function1 != null) {
                            function1.invoke(o0.g.d(f0Var.x()));
                        }
                    }
                    return Unit.f107790a;
                }
                kotlinx.coroutines.m2 m2Var3 = (kotlinx.coroutines.m2) this.f8665b;
                androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f8667d;
                ResultKt.n(obj);
                m2Var = m2Var3;
                cVar = cVar2;
                objF = obj;
                androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) objF;
                f0Var2.a();
                if (this.f8669f != j5.f8640a) {
                    j5.s(this.f8668e, m2Var, null, new C0061a(this.f8669f, this.f8671h, f0Var2, null), 2, null);
                }
                this.f8667d = m2Var;
                this.f8665b = null;
                this.f8666c = 2;
                objY = j5.y(cVar, null, this, 1, null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(androidx.compose.ui.input.pointer.n0 n0Var, Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super o0.g, Unit> function1, w3 w3Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f8661c = n0Var;
            this.f8662d = function3;
            this.f8663e = function1;
            this.f8664f = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f8661c, this.f8662d, this.f8663e, this.f8664f, continuation);
            fVar.f8660b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8659a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f8660b;
                androidx.compose.ui.input.pointer.n0 n0Var = this.f8661c;
                a aVar = new a(r0Var, this.f8662d, this.f8663e, this.f8664f, null);
                this.f8659a = 1;
                if (z2.e(n0Var, aVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.n0 f8684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f8685d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f8686e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8687f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f8688g;

        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f8689b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f8690c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f8691d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ w3 f8692e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Function1<o0.g, Unit> f8693f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1<o0.g, Unit> f8694g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8695h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Function1<o0.g, Unit> f8696i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(kotlinx.coroutines.r0 r0Var, w3 w3Var, Function1<? super o0.g, Unit> function1, Function1<? super o0.g, Unit> function12, Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super o0.g, Unit> function13, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8691d = r0Var;
                this.f8692e = w3Var;
                this.f8693f = function1;
                this.f8694g = function12;
                this.f8695h = function3;
                this.f8696i = function13;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8691d, this.f8692e, this.f8693f, this.f8694g, this.f8695h, this.f8696i, continuation);
                aVar.f8690c = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8689b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) this.f8690c;
                    kotlinx.coroutines.r0 r0Var = this.f8691d;
                    w3 w3Var = this.f8692e;
                    Function1<o0.g, Unit> function1 = this.f8693f;
                    Function1<o0.g, Unit> function12 = this.f8694g;
                    Function3<v3, o0.g, Continuation<? super Unit>, Object> function3 = this.f8695h;
                    Function1<o0.g, Unit> function13 = this.f8696i;
                    this.f8689b = 1;
                    if (j5.t(cVar, r0Var, w3Var, function1, function12, function3, function13, this) == coroutineSingletons) {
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
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(androidx.compose.ui.input.pointer.n0 n0Var, Function1<? super o0.g, Unit> function1, Function1<? super o0.g, Unit> function12, Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super o0.g, Unit> function13, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f8684c = n0Var;
            this.f8685d = function1;
            this.f8686e = function12;
            this.f8687f = function3;
            this.f8688g = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f8684c, this.f8685d, this.f8686e, this.f8687f, this.f8688g, continuation);
            gVar.f8683b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8682a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f8683b;
                w3 w3Var = new w3(this.f8684c);
                androidx.compose.ui.input.pointer.n0 n0Var = this.f8684c;
                a aVar = new a(r0Var, w3Var, this.f8685d, this.f8686e, this.f8687f, this.f8688g, null);
                this.f8682a = 1;
                if (z2.e(n0Var, aVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", f = "TapGestureDetector.kt", i = {0}, l = {474, 475}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m2 f8699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f8700d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(kotlinx.coroutines.m2 m2Var, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f8699c = m2Var;
            this.f8700d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f8699c, this.f8700d, continuation);
            hVar.f8698b = obj;
            return hVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8697a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0Var = (kotlinx.coroutines.r0) this.f8698b;
                kotlinx.coroutines.m2 m2Var = this.f8699c;
                this.f8698b = r0Var;
                this.f8697a = 1;
                if (m2Var.o0(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            r0Var = (kotlinx.coroutines.r0) this.f8698b;
            ResultKt.n(obj);
            Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> function2 = this.f8700d;
            this.f8698b = null;
            this.f8697a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7}, l = {131, org.objectweb.asm.w.C2, org.objectweb.asm.w.F2, org.objectweb.asm.w.I2, 176, org.objectweb.asm.w.C3, 196, 207}, m = "processTapGesture", n = {"$this$processTapGesture", "scope", "pressScope", "onDoubleTap", "onLongPress", "onPress", "onTap", "$this$processTapGesture", "scope", "pressScope", "onDoubleTap", "onLongPress", "onPress", "onTap", "resetJob", "$this$processTapGesture", "scope", "pressScope", "onDoubleTap", "onLongPress", "onPress", "onTap", "down", "resetJob", "scope", "pressScope", "resetJob", "$this$processTapGesture", "scope", "pressScope", "onDoubleTap", "onLongPress", "onPress", "onTap", "upOrCancel", "cancelOrReleaseJob", "scope", "pressScope", "onDoubleTap", "onTap", "resetJob", "upOrCancel", "$this$processTapGesture", "scope", "pressScope", "onDoubleTap", "onLongPress", "onTap", "resetJob", "upOrCancel", "secondDown", "scope", "pressScope", "resetJob"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2"}, v = 1)
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f8703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f8704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f8705e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f8706f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f8707g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f8708h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f8709i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f8710j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f8711k;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8710j = obj;
            this.f8711k |= Integer.MIN_VALUE;
            return j5.t(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$2", f = "TapGestureDetector.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3 f8714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.f0 f8715d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, w3 w3Var, androidx.compose.ui.input.pointer.f0 f0Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f8713b = function3;
            this.f8714c = w3Var;
            this.f8715d = f0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f8713b, this.f8714c, this.f8715d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8712a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Function3<v3, o0.g, Continuation<? super Unit>, Object> function3 = this.f8713b;
                w3 w3Var = this.f8714c;
                o0.g gVarD = o0.g.d(this.f8715d.x());
                this.f8712a = 1;
                if (function3.r(w3Var, gVarD, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8717b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(w3 w3Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f8717b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f8717b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8716a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f8717b.o();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((k) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8719b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(w3 w3Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f8719b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f8719b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8718a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f8719b.i();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((l) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$5", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8721b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(w3 w3Var, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f8721b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f8721b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8720a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f8721b.o();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((m) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$6", f = "TapGestureDetector.kt", i = {}, l = {184, org.objectweb.asm.w.f117736t3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m2 f8723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3 f8724c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(kotlinx.coroutines.m2 m2Var, w3 w3Var, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f8723b = m2Var;
            this.f8724c = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f8723b, this.f8724c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
        
            if (r5.w(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8722a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.m2 m2Var = this.f8723b;
                this.f8722a = 1;
                if (m2Var.o0(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            w3 w3Var = this.f8724c;
            this.f8722a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((n) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$7", f = "TapGestureDetector.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<v3, o0.g, Continuation<? super Unit>, Object> f8726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3 f8727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.f0 f8728d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        o(Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, w3 w3Var, androidx.compose.ui.input.pointer.f0 f0Var, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f8726b = function3;
            this.f8727c = w3Var;
            this.f8728d = f0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.f8726b, this.f8727c, this.f8728d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8725a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Function3<v3, o0.g, Continuation<? super Unit>, Object> function3 = this.f8726b;
                w3 w3Var = this.f8727c;
                o0.g gVarD = o0.g.d(this.f8728d.x());
                this.f8725a = 1;
                if (function3.r(w3Var, gVarD, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((o) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$8", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8730b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(w3 w3Var, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f8730b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f8730b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8729a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f8730b.o();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((p) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$9", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class q extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8732b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(w3 w3Var, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f8732b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f8732b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8731a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f8732b.i();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((q) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$resetJob$1", f = "TapGestureDetector.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class r extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8734b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(w3 w3Var, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f8734b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new r(this.f8734b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8733a;
            if (i10 == 0) {
                ResultKt.n(obj);
                w3 w3Var = this.f8734b;
                this.f8733a = 1;
                if (w3Var.w(this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((r) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$processTapGesture$secondUp$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class s extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w3 f8736b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(w3 w3Var, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f8736b = w3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.f8736b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8735a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f8736b.o();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((s) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {HttpStatus.SC_GONE}, m = "waitForLongPress", n = {"result"}, s = {"L$0"}, v = 1)
    static final class t extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8739c;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8738b = obj;
            this.f8739c |= Integer.MIN_VALUE;
            return j5.u(null, null, this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", i = {0, 1}, l = {HttpStatus.SC_PRECONDITION_FAILED, 435}, m = "invokeSuspend", n = {"$this$withTimeout", "$this$withTimeout"}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,521:1\n88#2:522\n35#2,5:523\n89#2:528\n103#2:529\n35#2,5:530\n104#2:535\n103#2:536\n35#2,5:537\n104#2:542\n*S KotlinDebug\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$waitForLongPress$2\n*L\n413#1:522\n413#1:523,5\n413#1:528\n425#1:529\n425#1:530,5\n425#1:535\n436#1:536\n436#1:537,5\n436#1:542\n*E\n"})
    static final class u extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f8741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.u f8742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<f3> f8743e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(androidx.compose.ui.input.pointer.u uVar, Ref.ObjectRef<f3> objectRef, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f8742d = uVar;
            this.f8743e = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            u uVar = new u(this.f8742d, this.f8743e, continuation);
            uVar.f8741c = obj;
            return uVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r14.f() != 2) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        
            r13.f8743e.f108336a = androidx.compose.foundation.gestures.f3.c.f8448b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            r14 = r14.e();
            r5 = r14.size();
            r6 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
        
            if (r6 >= r5) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
        
            r7 = r14.get(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
        
            if (r7.J() != false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
        
            if (androidx.compose.ui.input.pointer.t.j(r7, r1.b(), r1.n0()) == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
        
            r6 = r6 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0094, code lost:
        
            r13.f8743e.f108336a = androidx.compose.foundation.gestures.f3.a.f8444b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
        
            r14 = androidx.compose.ui.input.pointer.u.Final;
            r13.f8741c = r1;
            r13.f8740b = 2;
            r14 = r1.W8(r14, r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
        
            if (r14 != r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c4, code lost:
        
            r13.f8743e.f108336a = androidx.compose.foundation.gestures.f3.a.f8444b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
        
            return kotlin.Unit.f107790a;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d5 A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.compose.foundation.gestures.f3$a] */
        /* JADX WARN: Type inference failed for: r0v3, types: [T, androidx.compose.foundation.gestures.f3$c] */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, androidx.compose.foundation.gestures.f3$a] */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.foundation.gestures.f3$b] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a5 -> B:34:0x00a8). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.input.pointer.c cVar;
            androidx.compose.ui.input.pointer.c cVar2;
            int size;
            int i10;
            Object objW8;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f8740b;
            if (i11 == 0) {
                ResultKt.n(obj);
                cVar = (androidx.compose.ui.input.pointer.c) this.f8741c;
                androidx.compose.ui.input.pointer.u uVar = this.f8742d;
                this.f8741c = cVar;
                this.f8740b = 1;
                objW8 = cVar.W8(uVar, this);
                if (objW8 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i11 == 1) {
                cVar2 = (androidx.compose.ui.input.pointer.c) this.f8741c;
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                size = listE.size();
                i10 = 0;
                while (true) {
                    if (i10 >= size) {
                    }
                    i10++;
                }
                return coroutineSingletons;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = (androidx.compose.ui.input.pointer.c) this.f8741c;
            ResultKt.n(obj);
            List<androidx.compose.ui.input.pointer.f0> listE2 = ((androidx.compose.ui.input.pointer.s) obj).e();
            int size2 = listE2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                if (listE2.get(i12).J()) {
                    break;
                }
            }
            cVar = cVar2;
            androidx.compose.ui.input.pointer.u uVar2 = this.f8742d;
            this.f8741c = cVar;
            this.f8740b = 1;
            objW8 = cVar.W8(uVar2, this);
            if (objW8 != coroutineSingletons) {
                cVar2 = cVar;
                obj = objW8;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                size = listE3.size();
                i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        this.f8743e.f108336a = new f3.b(sVar2.e().get(0));
                        break;
                    }
                    if (!androidx.compose.ui.input.pointer.t.d(listE3.get(i10))) {
                        break;
                    }
                    i10++;
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((u) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 1, 1}, l = {378, 392}, m = "waitForUpOrCancellation", n = {"$this$waitForUpOrCancellation", "pass", "$this$waitForUpOrCancellation", "pass"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class v extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8747d;

        v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8746c = obj;
            this.f8747d |= Integer.MIN_VALUE;
            return j5.w(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:18:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object d(@qd.l androidx.compose.ui.input.pointer.c r7, boolean r8, @qd.l androidx.compose.ui.input.pointer.u r9, @qd.l kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.f0> r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.j5.b
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.j5$b r0 = (androidx.compose.foundation.gestures.j5.b) r0
            int r1 = r0.f8646e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8646e = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.j5$b r0 = new androidx.compose.foundation.gestures.j5$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f8645d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f8646e
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            boolean r7 = r0.f8644c
            java.lang.Object r8 = r0.f8643b
            androidx.compose.ui.input.pointer.u r8 = (androidx.compose.ui.input.pointer.u) r8
            java.lang.Object r9 = r0.f8642a
            androidx.compose.ui.input.pointer.c r9 = (androidx.compose.ui.input.pointer.c) r9
            kotlin.ResultKt.n(r10)
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
            goto L4f
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.n(r10)
        L40:
            r0.f8642a = r7
            r0.f8643b = r9
            r0.f8644c = r8
            r0.f8646e = r3
            java.lang.Object r10 = r7.W8(r9, r0)
            if (r10 != r1) goto L4f
            return r1
        L4f:
            androidx.compose.ui.input.pointer.s r10 = (androidx.compose.ui.input.pointer.s) r10
            r2 = 0
            r4 = 2
            r5 = 0
            boolean r4 = q(r10, r8, r2, r4, r5)
            if (r4 == 0) goto L40
            java.util.List r7 = r10.e()
            java.lang.Object r7 = r7.get(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.j5.d(androidx.compose.ui.input.pointer.c, boolean, androidx.compose.ui.input.pointer.u, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object f(androidx.compose.ui.input.pointer.c cVar, boolean z10, androidx.compose.ui.input.pointer.u uVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Main;
        }
        return d(cVar, z10, uVar, continuation);
    }

    public static /* synthetic */ Object g(androidx.compose.ui.input.pointer.c cVar, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return d(cVar, z10, androidx.compose.ui.input.pointer.u.Main, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:18:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object h(@qd.l androidx.compose.ui.input.pointer.c r5, boolean r6, @qd.l androidx.compose.ui.input.pointer.u r7, @qd.l kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.f0> r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.j5.c
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.j5$c r0 = (androidx.compose.foundation.gestures.j5.c) r0
            int r1 = r0.f8651e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8651e = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.j5$c r0 = new androidx.compose.foundation.gestures.j5$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f8650d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f8651e
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            boolean r5 = r0.f8649c
            java.lang.Object r6 = r0.f8648b
            androidx.compose.ui.input.pointer.u r6 = (androidx.compose.ui.input.pointer.u) r6
            java.lang.Object r7 = r0.f8647a
            androidx.compose.ui.input.pointer.c r7 = (androidx.compose.ui.input.pointer.c) r7
            kotlin.ResultKt.n(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4f
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.n(r8)
        L40:
            r0.f8647a = r5
            r0.f8648b = r7
            r0.f8649c = r6
            r0.f8651e = r3
            java.lang.Object r8 = r5.W8(r7, r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            androidx.compose.ui.input.pointer.s r8 = (androidx.compose.ui.input.pointer.s) r8
            boolean r2 = p(r8, r6, r3)
            if (r2 == 0) goto L40
            java.util.List r5 = r8.e()
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.j5.h(androidx.compose.ui.input.pointer.c, boolean, androidx.compose.ui.input.pointer.u, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object i(androidx.compose.ui.input.pointer.c cVar, boolean z10, androidx.compose.ui.input.pointer.u uVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Main;
        }
        return h(cVar, z10, uVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.f0 f0Var, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        return cVar.g7(cVar.c().i(), new d(f0Var, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[LOOP:0: B:19:0x0051->B:20:0x0053, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003f -> B:18:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
        e eVar;
        int size;
        int i10;
        int i11;
        int size2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i12 = eVar.f8658c;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                eVar.f8658c = i12 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objX1 = eVar.f8657b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = eVar.f8658c;
        if (i13 == 0) {
            ResultKt.n(objX1);
            eVar.f8656a = cVar;
            eVar.f8658c = 1;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar, null, eVar, 1, null);
            if (objX1 == coroutineSingletons) {
            }
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) objX1;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            i10 = 0;
            while (i11 < size) {
            }
            List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
            size2 = listE2.size();
            while (i10 < size2) {
            }
            return Unit.f107790a;
        }
        if (i13 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        cVar = (androidx.compose.ui.input.pointer.c) eVar.f8656a;
        ResultKt.n(objX1);
        androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) objX1;
        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
        size = listE3.size();
        i10 = 0;
        for (i11 = 0; i11 < size; i11++) {
            listE3.get(i11).a();
        }
        List<androidx.compose.ui.input.pointer.f0> listE22 = sVar2.e();
        size2 = listE22.size();
        while (i10 < size2) {
            if (listE22.get(i10).z()) {
                eVar.f8656a = cVar;
                eVar.f8658c = 1;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar, null, eVar, 1, null);
                if (objX1 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                androidx.compose.ui.input.pointer.s sVar22 = (androidx.compose.ui.input.pointer.s) objX1;
                List<androidx.compose.ui.input.pointer.f0> listE32 = sVar22.e();
                size = listE32.size();
                i10 = 0;
                while (i11 < size) {
                }
                List<androidx.compose.ui.input.pointer.f0> listE222 = sVar22.e();
                size2 = listE222.size();
                while (i10 < size2) {
                }
            } else {
                i10++;
            }
        }
        return Unit.f107790a;
    }

    @qd.m
    public static final Object l(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.m Function1<? super o0.g, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new f(n0Var, function3, function1, new w3(n0Var), null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public static /* synthetic */ Object m(androidx.compose.ui.input.pointer.n0 n0Var, Function3 function3, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function3 = f8640a;
        }
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        return l(n0Var, function3, function1, continuation);
    }

    @qd.m
    public static final Object n(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.m Function1<? super o0.g, Unit> function1, @qd.m Function1<? super o0.g, Unit> function12, @qd.l Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.m Function1<? super o0.g, Unit> function13, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new g(n0Var, function1, function12, function3, function13, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public static /* synthetic */ Object o(androidx.compose.ui.input.pointer.n0 n0Var, Function1 function1, Function1 function12, Function3 function3, Function1 function13, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        if ((i10 & 2) != 0) {
            function12 = null;
        }
        if ((i10 & 4) != 0) {
            function3 = f8640a;
        }
        if ((i10 & 8) != 0) {
            function13 = null;
        }
        return n(n0Var, function1, function12, function3, function13, continuation);
    }

    public static final boolean p(@qd.l androidx.compose.ui.input.pointer.s sVar, boolean z10, boolean z11) {
        if (z11) {
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    int iG = listE.get(i10).G();
                    androidx.compose.ui.input.pointer.t0.f33964b.getClass();
                    if (iG != androidx.compose.ui.input.pointer.t0.f33967e) {
                        break;
                    }
                    i10++;
                } else if (!androidx.compose.ui.input.pointer.x.o(sVar.d())) {
                    return false;
                }
            }
        }
        List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
        int size2 = listE2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            androidx.compose.ui.input.pointer.f0 f0Var = listE2.get(i11);
            if (!(z10 ? androidx.compose.ui.input.pointer.t.b(f0Var) : androidx.compose.ui.input.pointer.t.c(f0Var))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean q(androidx.compose.ui.input.pointer.s sVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return p(sVar, z10, z11);
    }

    private static final kotlinx.coroutines.m2 r(kotlinx.coroutines.r0 r0Var, kotlinx.coroutines.m2 m2Var, kotlinx.coroutines.t0 t0Var, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return kotlinx.coroutines.k.f(r0Var, null, t0Var, new h(m2Var, function2, null), 1, null);
    }

    static /* synthetic */ kotlinx.coroutines.m2 s(kotlinx.coroutines.r0 r0Var, kotlinx.coroutines.m2 m2Var, kotlinx.coroutines.t0 t0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            t0Var = kotlinx.coroutines.t0.UNDISPATCHED;
        }
        return r(r0Var, m2Var, t0Var, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x040b  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object t(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l w3 w3Var, @qd.m Function1<? super o0.g, Unit> function1, @qd.m Function1<? super o0.g, Unit> function12, @qd.l Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.m Function1<? super o0.g, Unit> function13, @qd.l Continuation<? super Unit> continuation) {
        i iVar;
        Function1<? super o0.g, Unit> function14;
        Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function32;
        Function1<? super o0.g, Unit> function15;
        w3 w3Var2;
        Function1<? super o0.g, Unit> function16;
        androidx.compose.ui.input.pointer.c cVar2;
        kotlinx.coroutines.r0 r0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var;
        kotlinx.coroutines.m2 m2Var;
        Function1<? super o0.g, Unit> function17;
        Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function33;
        androidx.compose.ui.input.pointer.c cVar3;
        w3 w3Var3;
        Function1<? super o0.g, Unit> function18;
        Function1<? super o0.g, Unit> function19;
        Function1<? super o0.g, Unit> function110;
        Function1<? super o0.g, Unit> function111;
        androidx.compose.ui.input.pointer.c cVar4;
        kotlinx.coroutines.r0 r0Var3;
        w3 w3Var4;
        Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function34;
        Function1<? super o0.g, Unit> function112;
        androidx.compose.ui.input.pointer.f0 f0VarA;
        kotlinx.coroutines.m2 m2VarS;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.c cVar5;
        kotlinx.coroutines.r0 r0Var4;
        Function1<? super o0.g, Unit> function113;
        Function1<? super o0.g, Unit> function114;
        Function1<? super o0.g, Unit> function115;
        w3 w3Var5;
        f3 f3Var;
        kotlinx.coroutines.m2 m2Var2;
        kotlinx.coroutines.r0 r0Var5;
        w3 w3Var6;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        kotlinx.coroutines.m2 m2VarF;
        androidx.compose.ui.input.pointer.f0 f0Var4;
        androidx.compose.ui.input.pointer.f0 f0Var5;
        w3 w3Var7;
        Function1<? super o0.g, Unit> function116;
        Function1<? super o0.g, Unit> function117;
        Function1<? super o0.g, Unit> function118;
        kotlinx.coroutines.r0 r0Var6;
        androidx.compose.ui.input.pointer.c cVar6;
        androidx.compose.ui.input.pointer.f0 f0Var6;
        Function1<? super o0.g, Unit> function119;
        Function1<? super o0.g, Unit> function120;
        kotlinx.coroutines.r0 r0Var7;
        androidx.compose.ui.input.pointer.f0 f0VarA2;
        f3 f3Var2;
        kotlinx.coroutines.m2 m2Var3;
        w3 w3Var8;
        kotlinx.coroutines.r0 r0Var8;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f8711k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f8711k = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        i iVar2 = iVar;
        Object objV = iVar2.f8710j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (iVar2.f8711k) {
            case 0:
                ResultKt.n(objV);
                iVar2.f8701a = cVar;
                iVar2.f8702b = r0Var;
                iVar2.f8703c = w3Var;
                iVar2.f8704d = function1;
                function14 = function12;
                iVar2.f8705e = function14;
                function32 = function3;
                iVar2.f8706f = function32;
                function15 = function13;
                iVar2.f8707g = function15;
                iVar2.f8711k = 1;
                Object objF = f(cVar, false, null, iVar2, 3, null);
                if (objF != coroutineSingletons) {
                    w3Var2 = w3Var;
                    function16 = function1;
                    cVar2 = cVar;
                    r0Var2 = r0Var;
                    objV = objF;
                    f0Var = (androidx.compose.ui.input.pointer.f0) objV;
                    f0Var.a();
                    kotlinx.coroutines.m2 m2VarF2 = kotlinx.coroutines.k.f(r0Var2, null, kotlinx.coroutines.t0.UNDISPATCHED, new r(w3Var2, null), 1, null);
                    if (function32 == f8640a) {
                        s(r0Var2, m2VarF2, null, new j(function32, w3Var2, f0Var, null), 2, null);
                        m2Var = m2VarF2;
                    } else {
                        m2Var = m2VarF2;
                    }
                    if (function14 != null) {
                        iVar2.f8701a = cVar2;
                        iVar2.f8702b = r0Var2;
                        iVar2.f8703c = w3Var2;
                        iVar2.f8704d = function16;
                        iVar2.f8705e = function14;
                        iVar2.f8706f = function32;
                        iVar2.f8707g = function15;
                        iVar2.f8708h = m2Var;
                        iVar2.f8711k = 2;
                        objV = y(cVar2, null, iVar2, 1, null);
                        if (objV != coroutineSingletons) {
                            w3 w3Var9 = w3Var2;
                            function110 = function16;
                            function111 = function14;
                            cVar4 = cVar2;
                            r0Var3 = r0Var2;
                            w3Var4 = w3Var9;
                            function34 = function32;
                            function112 = function15;
                            f0VarA = (androidx.compose.ui.input.pointer.f0) objV;
                            if (f0VarA == null) {
                                m2VarS = s(r0Var3, m2Var, null, new l(w3Var4, null), 2, null);
                            } else {
                                f0VarA.a();
                                m2VarS = s(r0Var3, m2Var, null, new m(w3Var4, null), 2, null);
                            }
                            if (f0VarA != null) {
                                if (function110 != null) {
                                    iVar2.f8701a = cVar4;
                                    iVar2.f8702b = r0Var3;
                                    iVar2.f8703c = w3Var4;
                                    iVar2.f8704d = function110;
                                    iVar2.f8705e = function111;
                                    iVar2.f8706f = function34;
                                    iVar2.f8707g = function112;
                                    iVar2.f8708h = f0VarA;
                                    iVar2.f8709i = m2VarS;
                                    iVar2.f8711k = 5;
                                    Object objJ = j(cVar4, f0VarA, iVar2);
                                    if (objJ != coroutineSingletons) {
                                        Function1<? super o0.g, Unit> function121 = function112;
                                        f0Var2 = f0VarA;
                                        objV = objJ;
                                        cVar5 = cVar4;
                                        r0Var4 = r0Var3;
                                        function113 = function110;
                                        function114 = function121;
                                        w3 w3Var10 = w3Var4;
                                        function115 = function111;
                                        w3Var5 = w3Var10;
                                        f0Var3 = (androidx.compose.ui.input.pointer.f0) objV;
                                        if (f0Var3 == null) {
                                            m2VarF = kotlinx.coroutines.k.f(r0Var4, null, kotlinx.coroutines.t0.UNDISPATCHED, new n(m2VarS, w3Var5, null), 1, null);
                                            if (function34 != f8640a) {
                                                s(r0Var4, m2VarF, null, new o(function34, w3Var5, f0Var3, null), 2, null);
                                            }
                                            if (function115 == null) {
                                                iVar2.f8701a = r0Var4;
                                                iVar2.f8702b = w3Var5;
                                                iVar2.f8703c = function113;
                                                iVar2.f8704d = function114;
                                                iVar2.f8705e = m2VarF;
                                                iVar2.f8706f = f0Var2;
                                                iVar2.f8707g = null;
                                                iVar2.f8708h = null;
                                                iVar2.f8709i = null;
                                                iVar2.f8711k = 6;
                                                objV = y(cVar5, null, iVar2, 1, null);
                                                if (objV != coroutineSingletons) {
                                                    f0Var6 = f0Var2;
                                                    function119 = function114;
                                                    function120 = function113;
                                                    r0Var7 = r0Var4;
                                                    f0VarA2 = (androidx.compose.ui.input.pointer.f0) objV;
                                                    if (f0VarA2 != null) {
                                                        f0VarA2.a();
                                                        s(r0Var7, m2VarF, null, new p(w3Var5, null), 2, null);
                                                        function120.invoke(o0.g.d(f0VarA2.x()));
                                                    } else {
                                                        s(r0Var7, m2VarF, null, new q(w3Var5, null), 2, null);
                                                        if (function119 != null) {
                                                            function119.invoke(o0.g.d(f0Var6.x()));
                                                        }
                                                    }
                                                }
                                            } else {
                                                iVar2.f8701a = cVar5;
                                                iVar2.f8702b = r0Var4;
                                                iVar2.f8703c = w3Var5;
                                                iVar2.f8704d = function113;
                                                iVar2.f8705e = function115;
                                                iVar2.f8706f = function114;
                                                iVar2.f8707g = m2VarF;
                                                iVar2.f8708h = f0Var2;
                                                iVar2.f8709i = f0Var3;
                                                iVar2.f8711k = 7;
                                                Object objV2 = v(cVar5, null, iVar2, 1, null);
                                                if (objV2 != coroutineSingletons) {
                                                    androidx.compose.ui.input.pointer.f0 f0Var7 = f0Var2;
                                                    f0Var4 = f0Var3;
                                                    objV = objV2;
                                                    f0Var5 = f0Var7;
                                                    Function1<? super o0.g, Unit> function122 = function115;
                                                    w3Var7 = w3Var5;
                                                    function116 = function114;
                                                    function117 = function122;
                                                    function118 = function113;
                                                    r0Var6 = r0Var4;
                                                    cVar6 = cVar5;
                                                    f3Var2 = (f3) objV;
                                                    if (Intrinsics.g(f3Var2, f3.c.f8448b)) {
                                                        if (f3Var2 instanceof f3.b) {
                                                            f0VarA2 = ((f3.b) f3Var2).a();
                                                            f0Var6 = f0Var5;
                                                            function119 = function116;
                                                            function120 = function118;
                                                        } else {
                                                            if (!(f3Var2 instanceof f3.a)) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            f0Var6 = f0Var5;
                                                            function119 = function116;
                                                            function120 = function118;
                                                            f0VarA2 = null;
                                                        }
                                                        w3Var5 = w3Var7;
                                                        r0Var7 = r0Var6;
                                                        if (f0VarA2 != null) {
                                                        }
                                                    } else {
                                                        function117.invoke(o0.g.d(f0Var4.x()));
                                                        iVar2.f8701a = r0Var6;
                                                        iVar2.f8702b = w3Var7;
                                                        iVar2.f8703c = m2VarF;
                                                        iVar2.f8704d = null;
                                                        iVar2.f8705e = null;
                                                        iVar2.f8706f = null;
                                                        iVar2.f8707g = null;
                                                        iVar2.f8708h = null;
                                                        iVar2.f8709i = null;
                                                        iVar2.f8711k = 8;
                                                        if (k(cVar6, iVar2) != coroutineSingletons) {
                                                            m2Var3 = m2VarF;
                                                            w3Var8 = w3Var7;
                                                            r0Var8 = r0Var6;
                                                            s(r0Var8, m2Var3, null, new s(w3Var8, null), 2, null);
                                                            return Unit.f107790a;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function114 != null) {
                                            function114.invoke(o0.g.d(f0Var2.x()));
                                        }
                                    }
                                } else if (function112 != null) {
                                    function112.invoke(o0.g.d(f0VarA.x()));
                                }
                            }
                            return Unit.f107790a;
                        }
                    } else {
                        iVar2.f8701a = cVar2;
                        iVar2.f8702b = r0Var2;
                        iVar2.f8703c = w3Var2;
                        iVar2.f8704d = function16;
                        iVar2.f8705e = function14;
                        iVar2.f8706f = function32;
                        iVar2.f8707g = function15;
                        iVar2.f8708h = f0Var;
                        iVar2.f8709i = m2Var;
                        iVar2.f8711k = 3;
                        objV = v(cVar2, null, iVar2, 1, null);
                        if (objV != coroutineSingletons) {
                            Function1<? super o0.g, Unit> function123 = function14;
                            function17 = function16;
                            function33 = function32;
                            cVar3 = cVar2;
                            w3Var3 = w3Var2;
                            function18 = function123;
                            function19 = function15;
                            f3Var = (f3) objV;
                            if (Intrinsics.g(f3Var, f3.c.f8448b)) {
                                if (f3Var instanceof f3.b) {
                                    f0VarA = ((f3.b) f3Var).a();
                                } else {
                                    if (!(f3Var instanceof f3.a)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    f0VarA = null;
                                }
                                w3 w3Var11 = w3Var3;
                                r0Var3 = r0Var2;
                                w3Var4 = w3Var11;
                                function112 = function19;
                                function34 = function33;
                                function111 = function18;
                                function110 = function17;
                                cVar4 = cVar3;
                                if (f0VarA == null) {
                                }
                                if (f0VarA != null) {
                                }
                                return Unit.f107790a;
                            }
                            function18.invoke(o0.g.d(f0Var.x()));
                            iVar2.f8701a = r0Var2;
                            iVar2.f8702b = w3Var3;
                            iVar2.f8703c = m2Var;
                            iVar2.f8704d = null;
                            iVar2.f8705e = null;
                            iVar2.f8706f = null;
                            iVar2.f8707g = null;
                            iVar2.f8708h = null;
                            iVar2.f8709i = null;
                            iVar2.f8711k = 4;
                            if (k(cVar3, iVar2) != coroutineSingletons) {
                                m2Var2 = m2Var;
                                r0Var5 = r0Var2;
                                w3Var6 = w3Var3;
                                s(r0Var5, m2Var2, null, new k(w3Var6, null), 2, null);
                                return Unit.f107790a;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                Function1<? super o0.g, Unit> function124 = (Function1) iVar2.f8707g;
                Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function35 = (Function3) iVar2.f8706f;
                Function1<? super o0.g, Unit> function125 = (Function1) iVar2.f8705e;
                function16 = (Function1) iVar2.f8704d;
                w3Var2 = (w3) iVar2.f8703c;
                r0Var2 = (kotlinx.coroutines.r0) iVar2.f8702b;
                cVar2 = (androidx.compose.ui.input.pointer.c) iVar2.f8701a;
                ResultKt.n(objV);
                function15 = function124;
                function32 = function35;
                function14 = function125;
                f0Var = (androidx.compose.ui.input.pointer.f0) objV;
                f0Var.a();
                kotlinx.coroutines.m2 m2VarF22 = kotlinx.coroutines.k.f(r0Var2, null, kotlinx.coroutines.t0.UNDISPATCHED, new r(w3Var2, null), 1, null);
                if (function32 == f8640a) {
                }
                if (function14 != null) {
                }
                return coroutineSingletons;
            case 2:
                m2Var = (kotlinx.coroutines.m2) iVar2.f8708h;
                function112 = (Function1) iVar2.f8707g;
                function34 = (Function3) iVar2.f8706f;
                function111 = (Function1) iVar2.f8705e;
                function110 = (Function1) iVar2.f8704d;
                w3Var4 = (w3) iVar2.f8703c;
                r0Var3 = (kotlinx.coroutines.r0) iVar2.f8702b;
                cVar4 = (androidx.compose.ui.input.pointer.c) iVar2.f8701a;
                ResultKt.n(objV);
                f0VarA = (androidx.compose.ui.input.pointer.f0) objV;
                if (f0VarA == null) {
                }
                if (f0VarA != null) {
                }
                return Unit.f107790a;
            case 3:
                m2Var = (kotlinx.coroutines.m2) iVar2.f8709i;
                f0Var = (androidx.compose.ui.input.pointer.f0) iVar2.f8708h;
                function19 = (Function1) iVar2.f8707g;
                function33 = (Function3) iVar2.f8706f;
                function18 = (Function1) iVar2.f8705e;
                Function1<? super o0.g, Unit> function126 = (Function1) iVar2.f8704d;
                w3Var3 = (w3) iVar2.f8703c;
                kotlinx.coroutines.r0 r0Var9 = (kotlinx.coroutines.r0) iVar2.f8702b;
                cVar3 = (androidx.compose.ui.input.pointer.c) iVar2.f8701a;
                ResultKt.n(objV);
                function17 = function126;
                r0Var2 = r0Var9;
                f3Var = (f3) objV;
                if (Intrinsics.g(f3Var, f3.c.f8448b)) {
                }
                break;
            case 4:
                m2Var2 = (kotlinx.coroutines.m2) iVar2.f8703c;
                w3Var6 = (w3) iVar2.f8702b;
                r0Var5 = (kotlinx.coroutines.r0) iVar2.f8701a;
                ResultKt.n(objV);
                s(r0Var5, m2Var2, null, new k(w3Var6, null), 2, null);
                return Unit.f107790a;
            case 5:
                m2VarS = (kotlinx.coroutines.m2) iVar2.f8709i;
                f0Var2 = (androidx.compose.ui.input.pointer.f0) iVar2.f8708h;
                Function1<? super o0.g, Unit> function127 = (Function1) iVar2.f8707g;
                Function3<? super v3, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function36 = (Function3) iVar2.f8706f;
                Function1<? super o0.g, Unit> function128 = (Function1) iVar2.f8705e;
                Function1<? super o0.g, Unit> function129 = (Function1) iVar2.f8704d;
                w3 w3Var12 = (w3) iVar2.f8703c;
                r0Var4 = (kotlinx.coroutines.r0) iVar2.f8702b;
                cVar5 = (androidx.compose.ui.input.pointer.c) iVar2.f8701a;
                ResultKt.n(objV);
                function114 = function127;
                function34 = function36;
                w3Var5 = w3Var12;
                function113 = function129;
                function115 = function128;
                f0Var3 = (androidx.compose.ui.input.pointer.f0) objV;
                if (f0Var3 == null) {
                }
                break;
            case 6:
                f0Var6 = (androidx.compose.ui.input.pointer.f0) iVar2.f8706f;
                m2VarF = (kotlinx.coroutines.m2) iVar2.f8705e;
                function119 = (Function1) iVar2.f8704d;
                function120 = (Function1) iVar2.f8703c;
                w3Var5 = (w3) iVar2.f8702b;
                r0Var7 = (kotlinx.coroutines.r0) iVar2.f8701a;
                ResultKt.n(objV);
                f0VarA2 = (androidx.compose.ui.input.pointer.f0) objV;
                if (f0VarA2 != null) {
                }
                return Unit.f107790a;
            case 7:
                androidx.compose.ui.input.pointer.f0 f0Var8 = (androidx.compose.ui.input.pointer.f0) iVar2.f8709i;
                androidx.compose.ui.input.pointer.f0 f0Var9 = (androidx.compose.ui.input.pointer.f0) iVar2.f8708h;
                kotlinx.coroutines.m2 m2Var4 = (kotlinx.coroutines.m2) iVar2.f8707g;
                function116 = (Function1) iVar2.f8706f;
                function117 = (Function1) iVar2.f8705e;
                function118 = (Function1) iVar2.f8704d;
                w3Var7 = (w3) iVar2.f8703c;
                r0Var6 = (kotlinx.coroutines.r0) iVar2.f8702b;
                cVar6 = (androidx.compose.ui.input.pointer.c) iVar2.f8701a;
                ResultKt.n(objV);
                f0Var4 = f0Var8;
                m2VarF = m2Var4;
                f0Var5 = f0Var9;
                f3Var2 = (f3) objV;
                if (Intrinsics.g(f3Var2, f3.c.f8448b)) {
                }
                break;
            case 8:
                m2Var3 = (kotlinx.coroutines.m2) iVar2.f8703c;
                w3Var8 = (w3) iVar2.f8702b;
                r0Var8 = (kotlinx.coroutines.r0) iVar2.f8701a;
                ResultKt.n(objV);
                s(r0Var8, m2Var3, null, new s(w3Var8, null), 2, null);
                return Unit.f107790a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.compose.foundation.gestures.f3$a] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object u(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar, @qd.l Continuation<? super f3> continuation) {
        t tVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i10 = tVar.f8739c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f8739c = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        }
        Object obj = tVar.f8738b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = tVar.f8739c;
        try {
            if (i11 == 0) {
                Ref.ObjectRef objectRefA = i3.a(obj);
                objectRefA.f108336a = f3.a.f8444b;
                long j10 = cVar.c().j();
                u uVar2 = new u(uVar, objectRefA, null);
                tVar.f8737a = objectRefA;
                tVar.f8739c = 1;
                if (cVar.G2(j10, uVar2, tVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRefA;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) tVar.f8737a;
                ResultKt.n(obj);
            }
            return objectRef.f108336a;
        } catch (PointerEventTimeoutCancellationException unused) {
            return f3.c.f8448b;
        }
    }

    public static /* synthetic */ Object v(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.u uVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Main;
        }
        return u(cVar, uVar, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        if (r15 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b2 -> B:13:0x0032). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object w(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        v vVar;
        androidx.compose.ui.input.pointer.c cVar2;
        androidx.compose.ui.input.pointer.u uVar2;
        int size;
        int i10;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i11 = vVar.f8747d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                vVar.f8747d = i11 - Integer.MIN_VALUE;
            } else {
                vVar = new v(continuation);
            }
        }
        Object objW8 = vVar.f8746c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = vVar.f8747d;
        if (i12 == 0) {
            ResultKt.n(objW8);
            vVar.f8744a = cVar;
            vVar.f8745b = uVar;
            vVar.f8747d = 1;
            objW8 = cVar.W8(uVar, vVar);
            if (objW8 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i12 == 1) {
            uVar2 = (androidx.compose.ui.input.pointer.u) vVar.f8745b;
            cVar2 = (androidx.compose.ui.input.pointer.c) vVar.f8744a;
            ResultKt.n(objW8);
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) objW8;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            while (i10 < size) {
            }
            return sVar.e().get(0);
        }
        if (i12 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uVar2 = (androidx.compose.ui.input.pointer.u) vVar.f8745b;
        cVar2 = (androidx.compose.ui.input.pointer.c) vVar.f8744a;
        ResultKt.n(objW8);
        androidx.compose.ui.input.pointer.c cVar3 = cVar2;
        uVar = uVar2;
        cVar = cVar3;
        List<androidx.compose.ui.input.pointer.f0> listE2 = ((androidx.compose.ui.input.pointer.s) objW8).e();
        int size2 = listE2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            if (listE2.get(i13).J()) {
                return null;
            }
        }
        vVar.f8744a = cVar;
        vVar.f8745b = uVar;
        vVar.f8747d = 1;
        objW8 = cVar.W8(uVar, vVar);
        if (objW8 != coroutineSingletons) {
            androidx.compose.ui.input.pointer.u uVar3 = uVar;
            cVar2 = cVar;
            uVar2 = uVar3;
            androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) objW8;
            List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
            size = listE3.size();
            for (i10 = 0; i10 < size; i10++) {
                if (!androidx.compose.ui.input.pointer.t.d(listE3.get(i10))) {
                    List<androidx.compose.ui.input.pointer.f0> listE4 = sVar2.e();
                    int size3 = listE4.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        androidx.compose.ui.input.pointer.f0 f0Var = listE4.get(i14);
                        if (f0Var.J() || androidx.compose.ui.input.pointer.t.j(f0Var, cVar2.b(), cVar2.n0())) {
                            return null;
                        }
                    }
                    androidx.compose.ui.input.pointer.u uVar4 = androidx.compose.ui.input.pointer.u.Final;
                    vVar.f8744a = cVar2;
                    vVar.f8745b = uVar2;
                    vVar.f8747d = 2;
                    objW8 = cVar2.W8(uVar4, vVar);
                }
            }
            return sVar2.e().get(0);
        }
        return coroutineSingletons;
    }

    public static /* synthetic */ Object y(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.u uVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Main;
        }
        return w(cVar, uVar, continuation);
    }
}