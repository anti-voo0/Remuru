package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.compose.foundation.layout.kb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u000fJ\u001f\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b*\u0010+J \u0010,\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u00102\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010\u000fJ\u0017\u00104\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b6\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR \u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010Y¨\u0006["}, d2 = {"Landroidx/compose/foundation/layout/kb;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroid/view/WindowInsetsAnimationControlListener;", "Landroidx/compose/foundation/layout/k;", "windowInsets", "Landroid/view/View;", "view", "Landroidx/compose/foundation/layout/s9;", "sideCalculator", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/foundation/layout/k;Landroid/view/View;Landroidx/compose/foundation/layout/s9;Landroidx/compose/ui/unit/e;)V", "", "t", "()V", "Landroid/view/WindowInsetsAnimationController;", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo0/g;", "available", "", "scrollAmount", "u", "(JF)J", "Landroidx/compose/ui/unit/d0;", "flingAmount", "", "towardShown", "m", "(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inset", "j", "(F)V", "k", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "controller", "", "types", "onReady", "(Landroid/view/WindowInsetsAnimationController;I)V", "l", "onFinished", "(Landroid/view/WindowInsetsAnimationController;)V", "onCancelled", "a", "Landroidx/compose/foundation/layout/k;", "r", "()Landroidx/compose/foundation/layout/k;", "b", "Landroid/view/View;", "q", "()Landroid/view/View;", "c", "Landroidx/compose/foundation/layout/s9;", "p", "()Landroidx/compose/foundation/layout/s9;", "d", "Landroidx/compose/ui/unit/e;", "o", "()Landroidx/compose/ui/unit/e;", "e", "Landroid/view/WindowInsetsAnimationController;", "animationController", "f", "Z", "isControllerRequested", "Landroid/os/CancellationSignal;", "g", "Landroid/os/CancellationSignal;", "cancellationSignal", "h", "F", "partialConsumption", "Lkotlinx/coroutines/m2;", "i", "Lkotlinx/coroutines/m2;", "animationJob", "Lkotlinx/coroutines/n;", "Lkotlinx/coroutines/n;", "continuation", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(30)
@SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,708:1\n351#2,11:709\n65#3:720\n69#3:723\n65#3:725\n69#3:728\n60#4:721\n70#4:724\n60#4:726\n70#4:729\n23#5:722\n23#5:727\n27#5:730\n27#5:731\n27#5:732\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n*L\n202#1:709,11\n209#1:720\n209#1:723\n216#1:725\n216#1:728\n209#1:721\n209#1:724\n216#1:726\n216#1:729\n209#1:722\n216#1:727\n256#1:730\n257#1:731\n370#1:732\n*E\n"})
final class kb implements androidx.compose.ui.input.nestedscroll.a, WindowInsetsAnimationControlListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k f10133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final View f10134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final s9 f10135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f10136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private WindowInsetsAnimationController f10137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final CancellationSignal f10139g = new CancellationSignal();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f10141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.n<? super WindowInsetsAnimationController> f10142j;

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10143a = new a();

        a() {
        }

        public final void d(Throwable th, Void r22, CoroutineContext coroutineContext) {
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10144a = new b();

        b() {
        }

        public final void d(Throwable th, Void r22, CoroutineContext coroutineContext) {
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection", f = "WindowInsetsConnection.android.kt", i = {0, 0, 1, 1, 2}, l = {301, 327, 352}, m = "fling-huYlsQE", n = {"available", "flingAmount", "endVelocity", "available", "available"}, s = {"J$0", "F$0", "L$0", "J$0", "J$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f10145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f10147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f10148d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f10150f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f10148d = obj;
            this.f10150f |= Integer.MIN_VALUE;
            return kb.this.m(0L, 0.0f, false, this);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", f = "WindowInsetsConnection.android.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f10152b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f10155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ aa f10156f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f10157g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f10158h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f10159i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ WindowInsetsAnimationController f10160j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f10161k;

        /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1", f = "WindowInsetsConnection.android.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10162a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f10163b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f10164c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ aa f10165d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f10166e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f10167f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ kb f10168g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Ref.FloatRef f10169h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ WindowInsetsAnimationController f10170i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ boolean f10171j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i10, float f10, aa aaVar, int i11, int i12, kb kbVar, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10163b = i10;
                this.f10164c = f10;
                this.f10165d = aaVar;
                this.f10166e = i11;
                this.f10167f = i12;
                this.f10168g = kbVar;
                this.f10169h = floatRef;
                this.f10170i = windowInsetsAnimationController;
                this.f10171j = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit n(int i10, int i11, kb kbVar, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z10, float f10, float f11) {
                float f12 = i10;
                if (f10 > i11 || f12 > f10) {
                    floatRef.f108333a = f11;
                    hb.a(windowInsetsAnimationController, z10);
                    kbVar.f10137e = null;
                    kotlinx.coroutines.m2 m2Var = kbVar.f10141i;
                    if (m2Var != null) {
                        m2Var.d(new ra());
                    }
                } else {
                    kbVar.j(f10);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f10163b, this.f10164c, this.f10165d, this.f10166e, this.f10167f, this.f10168g, this.f10169h, this.f10170i, this.f10171j, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f10162a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    float f10 = this.f10163b;
                    float f11 = this.f10164c;
                    aa aaVar = this.f10165d;
                    final int i11 = this.f10166e;
                    final int i12 = this.f10167f;
                    final kb kbVar = this.f10168g;
                    final Ref.FloatRef floatRef = this.f10169h;
                    final WindowInsetsAnimationController windowInsetsAnimationController = this.f10170i;
                    final boolean z10 = this.f10171j;
                    Function2 function2 = new Function2() { // from class: androidx.compose.foundation.layout.lb
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return kb.d.a.n(i11, i12, kbVar, floatRef, windowInsetsAnimationController, z10, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f10162a = 1;
                    if (androidx.compose.animation.core.h3.x(f10, f11, aaVar, function2, this) == coroutineSingletons) {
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
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10, float f10, aa aaVar, int i11, int i12, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f10154d = i10;
            this.f10155e = f10;
            this.f10156f = aaVar;
            this.f10157g = i11;
            this.f10158h = i12;
            this.f10159i = floatRef;
            this.f10160j = windowInsetsAnimationController;
            this.f10161k = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = kb.this.new d(this.f10154d, this.f10155e, this.f10156f, this.f10157g, this.f10158h, this.f10159i, this.f10160j, this.f10161k, continuation);
            dVar.f10152b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f10151a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f10152b;
                kb kbVar = kb.this;
                kbVar.f10141i = kotlinx.coroutines.k.f(r0Var, null, null, new a(this.f10154d, this.f10155e, this.f10156f, this.f10157g, this.f10158h, kbVar, this.f10159i, this.f10160j, this.f10161k, null), 3, null);
                kotlinx.coroutines.m2 m2Var = kb.this.f10141i;
                if (m2Var != null) {
                    this.f10151a = 1;
                    if (m2Var.o0(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            kb.this.f10141i = null;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", f = "WindowInsetsConnection.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f10173b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10175d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f10176e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f10177f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ WindowInsetsAnimationController f10178g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f10179h;

        /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1", f = "WindowInsetsConnection.android.kt", i = {}, l = {355}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10180a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f10181b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f10182c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ float f10183d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ WindowInsetsAnimationController f10184e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f10185f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ kb f10186g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i10, int i11, float f10, WindowInsetsAnimationController windowInsetsAnimationController, boolean z10, kb kbVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f10181b = i10;
                this.f10182c = i11;
                this.f10183d = f10;
                this.f10184e = windowInsetsAnimationController;
                this.f10185f = z10;
                this.f10186g = kbVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit n(kb kbVar, androidx.compose.animation.core.c cVar) {
                kbVar.j(((Number) cVar.v()).floatValue());
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f10181b, this.f10182c, this.f10183d, this.f10184e, this.f10185f, this.f10186g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                a aVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f10180a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVarB = androidx.compose.animation.core.d.b(this.f10181b, 0.0f, 2, null);
                    Float f10 = new Float(this.f10182c);
                    Float f11 = new Float(this.f10183d);
                    final kb kbVar = this.f10186g;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.layout.mb
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return kb.e.a.n(kbVar, (androidx.compose.animation.core.c) obj2);
                        }
                    };
                    this.f10180a = 1;
                    aVar = this;
                    if (androidx.compose.animation.core.c.i(cVarB, f10, null, f11, function1, aVar, 2, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    aVar = this;
                }
                hb.a(aVar.f10184e, aVar.f10185f);
                aVar.f10186g.f10137e = null;
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i10, int i11, float f10, WindowInsetsAnimationController windowInsetsAnimationController, boolean z10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f10175d = i10;
            this.f10176e = i11;
            this.f10177f = f10;
            this.f10178g = windowInsetsAnimationController;
            this.f10179h = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = kb.this.new e(this.f10175d, this.f10176e, this.f10177f, this.f10178g, this.f10179h, continuation);
            eVar.f10173b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f10172a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f10173b;
            kb kbVar = kb.this;
            kbVar.f10141i = kotlinx.coroutines.k.f(r0Var, null, null, new a(this.f10175d, this.f10176e, this.f10177f, this.f10178g, this.f10179h, kbVar, null), 3, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public kb(@qd.l k kVar, @qd.l View view, @qd.l s9 s9Var, @qd.l androidx.compose.ui.unit.e eVar) {
        this.f10133a = kVar;
        this.f10134b = view;
        this.f10135c = s9Var;
        this.f10136d = eVar;
    }

    public static Unit a(Throwable th, WindowInsetsAnimationController windowInsetsAnimationController, CoroutineContext coroutineContext) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(float f10) {
        WindowInsetsAnimationController windowInsetsAnimationController = this.f10137e;
        if (windowInsetsAnimationController != null) {
            ab.a(windowInsetsAnimationController, this.f10135c.e(windowInsetsAnimationController.getCurrentInsets(), Math.round(f10)), 1.0f, 0.0f);
        }
    }

    private final void k() {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.f10137e;
        if (windowInsetsAnimationController2 != null && ib.a(windowInsetsAnimationController2) && (windowInsetsAnimationController = this.f10137e) != null) {
            hb.a(windowInsetsAnimationController, this.f10133a.g());
        }
        this.f10137e = null;
        kotlinx.coroutines.n<? super WindowInsetsAnimationController> nVar = this.f10142j;
        if (nVar != null) {
            nVar.M(null, a.f10143a);
        }
        this.f10142j = null;
        kotlinx.coroutines.m2 m2Var = this.f10141i;
        if (m2Var != null) {
            m2Var.d(new ra());
        }
        this.f10141i = null;
        this.f10140h = 0.0f;
        this.f10138f = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(long j10, float f10, boolean z10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        c cVar;
        Object objN;
        long j11;
        Ref.FloatRef floatRef;
        long j12;
        long j13;
        float f11 = f10;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f10150f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f10150f = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        c cVar2 = cVar;
        Object obj = cVar2.f10148d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f10150f;
        if (i11 == 0) {
            ResultKt.n(obj);
            kotlinx.coroutines.m2 m2Var = this.f10141i;
            if (m2Var != null) {
                m2Var.d(new ra());
            }
            this.f10141i = null;
            this.f10140h = 0.0f;
            if ((f11 == 0.0f && !z10) || (this.f10137e == null && this.f10133a.g() == z10)) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
            }
            cVar2.f10145a = j10;
            cVar2.f10146b = f11;
            cVar2.f10150f = 1;
            objN = n(cVar2);
            if (objN != obj2) {
                j11 = j10;
            }
            return obj2;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                j12 = cVar2.f10145a;
                floatRef = (Ref.FloatRef) cVar2.f10147c;
                ResultKt.n(obj);
                return androidx.compose.ui.unit.d0.b(this.f10135c.g(j12, floatRef.f108333a));
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j13 = cVar2.f10145a;
            ResultKt.n(obj);
            return androidx.compose.ui.unit.d0.b(this.f10135c.g(j13, 0.0f));
        }
        f11 = cVar2.f10146b;
        j11 = cVar2.f10145a;
        ResultKt.n(obj);
        objN = obj;
        float f12 = f11;
        WindowInsetsAnimationController windowInsetsAnimationControllerA = eb.a(objN);
        if (windowInsetsAnimationControllerA == null) {
            androidx.compose.ui.unit.d0.f37227b.getClass();
            return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
        }
        int iF = this.f10135c.f(fb.a(windowInsetsAnimationControllerA));
        int iF2 = this.f10135c.f(gb.a(windowInsetsAnimationControllerA));
        int iF3 = this.f10135c.f(windowInsetsAnimationControllerA.getCurrentInsets());
        if ((f12 <= 0.0f && iF3 == iF) || (f12 >= 0.0f && iF3 == iF2)) {
            hb.a(windowInsetsAnimationControllerA, iF3 == iF2);
            this.f10137e = null;
            androidx.compose.ui.unit.d0.f37227b.getClass();
            return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
        }
        aa aaVar = new aa(this.f10136d);
        float f13 = iF3 + aaVar.f(f12);
        float f14 = iF;
        boolean z11 = (f13 - f14) / ((float) (iF2 - iF)) > 0.5f;
        int i12 = z11 ? iF2 : iF;
        if (f13 > iF2 || f13 < f14) {
            boolean z12 = z11;
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            d dVar = new d(iF3, f12, aaVar, iF, iF2, floatRef2, windowInsetsAnimationControllerA, z12, null);
            cVar2.f10147c = floatRef2;
            cVar2.f10145a = j11;
            cVar2.f10150f = 2;
            if (kotlinx.coroutines.s0.g(dVar, cVar2) != obj2) {
                floatRef = floatRef2;
                j12 = j11;
                return androidx.compose.ui.unit.d0.b(this.f10135c.g(j12, floatRef.f108333a));
            }
        } else {
            e eVar = new e(iF3, i12, f12, windowInsetsAnimationControllerA, z11, null);
            cVar2.f10145a = j11;
            cVar2.f10150f = 3;
            if (kotlinx.coroutines.s0.g(eVar, cVar2) != obj2) {
                j13 = j11;
                return androidx.compose.ui.unit.d0.b(this.f10135c.g(j13, 0.0f));
            }
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n(Continuation<? super WindowInsetsAnimationController> continuation) {
        WindowInsetsAnimationController windowInsetsAnimationController = this.f10137e;
        if (windowInsetsAnimationController != null) {
            return windowInsetsAnimationController;
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        this.f10142j = pVar;
        t();
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    private static final Unit s(Throwable th, WindowInsetsAnimationController windowInsetsAnimationController, CoroutineContext coroutineContext) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (this.f10138f) {
            return;
        }
        this.f10138f = true;
        WindowInsetsController windowInsetsControllerA = bb.a(this.f10134b);
        if (windowInsetsControllerA != null) {
            db.a(windowInsetsControllerA, this.f10133a.f(), -1L, null, this.f10139g, cb.a(this));
        }
    }

    private final long u(long j10, float f10) {
        kotlinx.coroutines.m2 m2Var = this.f10141i;
        if (m2Var != null) {
            m2Var.d(new ra());
            this.f10141i = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.f10137e;
        if (f10 != 0.0f) {
            if (this.f10133a.g() != (f10 > 0.0f) || windowInsetsAnimationController != null) {
                if (windowInsetsAnimationController == null) {
                    this.f10140h = 0.0f;
                    t();
                    return this.f10135c.c(j10);
                }
                int iF = this.f10135c.f(fb.a(windowInsetsAnimationController));
                int iF2 = this.f10135c.f(gb.a(windowInsetsAnimationController));
                Insets currentInsets = windowInsetsAnimationController.getCurrentInsets();
                int iF3 = this.f10135c.f(currentInsets);
                if (iF3 == (f10 > 0.0f ? iF2 : iF)) {
                    this.f10140h = 0.0f;
                    o0.g.f114490b.getClass();
                    return o0.g.f114491c;
                }
                float f11 = iF3 + f10 + this.f10140h;
                int I = RangesKt.I(Math.round(f11), iF, iF2);
                this.f10140h = f11 - Math.round(f11);
                if (I != iF3) {
                    ab.a(windowInsetsAnimationController, this.f10135c.e(currentInsets, I), 1.0f, 0.0f);
                }
                return this.f10135c.c(j10);
            }
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        return u(j11, this.f10135c.a(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (4294967295L & j11))));
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    public Object M0(long j10, long j11, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        return m(j11, this.f10135c.a(androidx.compose.ui.unit.d0.l(j11), androidx.compose.ui.unit.d0.n(j11)), true, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long ja(long j10, int i10) {
        return u(j10, this.f10135c.b(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (4294967295L & j10))));
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    public Object k5(long j10, @qd.l Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        return m(j10, this.f10135c.b(androidx.compose.ui.unit.d0.l(j10), androidx.compose.ui.unit.d0.n(j10)), false, continuation);
    }

    public final void l() {
        kotlinx.coroutines.n<? super WindowInsetsAnimationController> nVar = this.f10142j;
        if (nVar != null) {
            nVar.M(null, b.f10144a);
        }
        kotlinx.coroutines.m2 m2Var = this.f10141i;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.f10137e;
        if (windowInsetsAnimationController != null) {
            hb.a(windowInsetsAnimationController, !Intrinsics.g(windowInsetsAnimationController.getCurrentInsets(), fb.a(windowInsetsAnimationController)));
        }
    }

    @qd.l
    public final androidx.compose.ui.unit.e o() {
        return this.f10136d;
    }

    public void onCancelled(@qd.m WindowInsetsAnimationController windowInsetsAnimationController) {
        k();
    }

    public void onFinished(@qd.l WindowInsetsAnimationController windowInsetsAnimationController) {
        k();
    }

    public void onReady(@qd.l WindowInsetsAnimationController windowInsetsAnimationController, int i10) {
        this.f10137e = windowInsetsAnimationController;
        this.f10138f = false;
        kotlinx.coroutines.n<? super WindowInsetsAnimationController> nVar = this.f10142j;
        if (nVar != null) {
            nVar.M(windowInsetsAnimationController, new jb());
        }
        this.f10142j = null;
    }

    @qd.l
    public final s9 p() {
        return this.f10135c;
    }

    @qd.l
    public final View q() {
        return this.f10134b;
    }

    @qd.l
    public final k r() {
        return this.f10133a;
    }
}