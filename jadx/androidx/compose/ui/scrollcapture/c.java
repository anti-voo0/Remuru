package androidx.compose.ui.scrollcapture;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import androidx.annotation.x0;
import androidx.compose.runtime.b4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.v4;
import androidx.compose.ui.semantics.f0;
import androidx.compose.ui.semantics.p;
import androidx.compose.ui.semantics.z;
import androidx.compose.ui.unit.t;
import java.util.function.Consumer;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.y2;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001'B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J5\u0010#\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00104¨\u00066"}, d2 = {"Landroidx/compose/ui/scrollcapture/c;", "Landroid/view/ScrollCaptureCallback;", "Landroidx/compose/ui/semantics/z;", "node", "Landroidx/compose/ui/unit/t;", "viewportBoundsInWindow", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/scrollcapture/c$a;", "listener", "Landroid/view/View;", "composeView", "<init>", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/unit/t;Lkotlinx/coroutines/r0;Landroidx/compose/ui/scrollcapture/c$a;Landroid/view/View;)V", "Landroid/view/ScrollCaptureSession;", "session", "captureArea", "g", "(Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Canvas;", "", "e", "(Landroid/graphics/Canvas;)V", "f", "Landroid/os/CancellationSignal;", "signal", "Ljava/util/function/Consumer;", "Landroid/graphics/Rect;", "onReady", "onScrollCaptureSearch", "(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V", "Ljava/lang/Runnable;", "onScrollCaptureStart", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V", "onComplete", "onScrollCaptureImageRequest", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V", "onScrollCaptureEnd", "(Ljava/lang/Runnable;)V", "a", "Landroidx/compose/ui/semantics/z;", "b", "Landroidx/compose/ui/unit/t;", "c", "Landroidx/compose/ui/scrollcapture/c$a;", "d", "Landroid/view/View;", "Lkotlinx/coroutines/r0;", "Landroidx/compose/ui/scrollcapture/g;", "Landroidx/compose/ui/scrollcapture/g;", "scrollTracker", "", "I", "requestCount", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(31)
@y0(parameters = 0)
public final class c implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f35835h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z f35836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t f35837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a f35838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final View f35839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final r0 f35840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final g f35841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35842g;

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/scrollcapture/c$a;", "", "", "b", "()V", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35843a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Runnable f35845c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f35845c = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.f35845c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35843a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g gVar = c.this.f35841f;
                this.f35843a = 1;
                if (gVar.g(0.0f, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            c.this.f35838c.a();
            this.f35845c.run();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0276c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35846a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ScrollCaptureSession f35848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Rect f35849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Consumer<Rect> f35850e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0276c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super C0276c> continuation) {
            super(2, continuation);
            this.f35848c = scrollCaptureSession;
            this.f35849d = rect;
            this.f35850e = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0276c(this.f35848c, this.f35849d, this.f35850e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35846a;
            if (i10 == 0) {
                ResultKt.n(obj);
                c cVar = c.this;
                ScrollCaptureSession scrollCaptureSession = this.f35848c;
                t tVarD = v4.d(this.f35849d);
                this.f35846a = 1;
                obj = cVar.g(scrollCaptureSession, tVarD, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            this.f35850e.accept(v4.a((t) obj));
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((C0276c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {134, w.f117755x2}, m = "onScrollCaptureImageRequest", n = {"session", "captureArea", "targetMin", "targetMax", "session", "captureArea", "targetMin", "targetMax"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f35852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f35853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f35854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f35855e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f35857g;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35855e = obj;
            this.f35857g |= Integer.MIN_VALUE;
            return c.this.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(J)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<Long, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f35858b = new e(1);

        e() {
            super(1);
        }

        public final void d(long j10) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            l10.longValue();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "delta"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", f = "ComposeScrollCaptureCallback.android.kt", i = {0}, l = {89}, m = "invokeSuspend", n = {"reverseScrolling"}, s = {"Z$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,307:1\n91#2,5:308\n30#3:313\n53#4,3:314\n70#4:318\n69#5:317\n23#6:319\n*S KotlinDebug\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n*L\n76#1:308,5\n89#1:313\n89#1:314,3\n90#1:318\n90#1:317\n90#1:319\n*E\n"})
    static final class f extends SuspendLambda implements Function2<Float, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f35859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ float f35861c;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = c.this.new f(continuation);
            fVar.f35861c = ((Number) obj).floatValue();
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Float f10, Continuation<? super Float> continuation) {
            return j(f10.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35860b;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f35861c;
                Function2<o0.g, Continuation<? super o0.g>, Object> function2C = m.c(c.this.f35836a);
                if (function2C == null) {
                    throw androidx.compose.ui.autofill.a.a("Required value was null.");
                }
                boolean zB = ((p) c.this.f35836a.G().l(f0.f35911a.U())).b();
                if (zB) {
                    f10 = -f10;
                }
                o0.g gVarD = o0.g.d((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
                this.f35859a = zB;
                this.f35860b = 1;
                obj = function2C.invoke(gVarD, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z10 = zB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f35859a;
                ResultKt.n(obj);
            }
            long jB = ((o0.g) obj).B();
            return new Float(z10 ? -Float.intBitsToFloat((int) (jB & 4294967295L)) : Float.intBitsToFloat((int) (jB & 4294967295L)));
        }

        public final Object j(float f10, Continuation<? super Float> continuation) {
            return ((f) create(Float.valueOf(f10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public c(@qd.l z zVar, @qd.l t tVar, @qd.l r0 r0Var, @qd.l a aVar, @qd.l View view) {
        this.f35836a = zVar;
        this.f35837b = tVar;
        this.f35838c = aVar;
        this.f35839d = view;
        this.f35840e = s0.m(r0Var, androidx.compose.ui.scrollcapture.f.f35867a);
        this.f35841f = new g(tVar.r(), new f(null));
    }

    private final void e(Canvas canvas) {
        canvas.drawColor(j2.t(h2.a.B(h2.f32494b, Random.f108403a.k() * 360.0f, 0.75f, 0.5f, 1.0f, null, 16, null)));
    }

    private final void f(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setTextSize(48.0f);
        canvas.drawCircle(0.0f, 0.0f, 20.0f, paint);
        canvas.drawCircle(canvas.getWidth(), 0.0f, 20.0f, paint);
        canvas.drawCircle(canvas.getWidth(), canvas.getHeight(), 20.0f, paint);
        canvas.drawCircle(0.0f, canvas.getHeight(), 20.0f, paint);
        canvas.drawText(String.valueOf(this.f35842g), canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, paint);
        this.f35842g++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ScrollCaptureSession scrollCaptureSession, t tVar, Continuation<? super t> continuation) {
        d dVar;
        int iB;
        int iJ;
        t tVar2;
        int i10;
        ScrollCaptureSession scrollCaptureSession2;
        int i11;
        int iC;
        int iC2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i12 = dVar.f35857g;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                dVar.f35857g = i12 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f35855e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = dVar.f35857g;
        if (i13 == 0) {
            ResultKt.n(obj);
            iB = tVar.B();
            iJ = tVar.j();
            g gVar = this.f35841f;
            dVar.f35851a = scrollCaptureSession;
            dVar.f35852b = tVar;
            dVar.f35853c = iB;
            dVar.f35854d = iJ;
            dVar.f35857g = 1;
            if (gVar.f(iB, iJ, dVar) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i13 != 1) {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = dVar.f35854d;
            i10 = dVar.f35853c;
            t tVar3 = (t) dVar.f35852b;
            ScrollCaptureSession scrollCaptureSessionA = androidx.compose.ui.scrollcapture.a.a(dVar.f35851a);
            ResultKt.n(obj);
            scrollCaptureSession2 = scrollCaptureSessionA;
            tVar2 = tVar3;
            iC = this.f35841f.c(i10);
            iC2 = this.f35841f.c(i11);
            t tVarH = t.h(tVar2, 0, iC, 0, iC2, 5, null);
            if (iC != iC2) {
                t.f37259e.getClass();
                return t.f37261g;
            }
            Canvas canvasLockHardwareCanvas = androidx.compose.ui.scrollcapture.b.a(scrollCaptureSession2).lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.save();
                canvasLockHardwareCanvas.translate(-tVarH.t(), -tVarH.B());
                canvasLockHardwareCanvas.translate(-this.f35837b.t(), -this.f35837b.B());
                this.f35839d.getRootView().draw(canvasLockHardwareCanvas);
                androidx.compose.ui.scrollcapture.b.a(scrollCaptureSession2).unlockCanvasAndPost(canvasLockHardwareCanvas);
                return tVarH.N(0, MathKt.L0(this.f35841f.b()));
            } catch (Throwable th) {
                androidx.compose.ui.scrollcapture.b.a(scrollCaptureSession2).unlockCanvasAndPost(canvasLockHardwareCanvas);
                throw th;
            }
        }
        int i14 = dVar.f35854d;
        int i15 = dVar.f35853c;
        t tVar4 = (t) dVar.f35852b;
        ScrollCaptureSession scrollCaptureSessionA2 = androidx.compose.ui.scrollcapture.a.a(dVar.f35851a);
        ResultKt.n(obj);
        iB = i15;
        tVar = tVar4;
        iJ = i14;
        scrollCaptureSession = scrollCaptureSessionA2;
        e eVar = e.f35858b;
        dVar.f35851a = scrollCaptureSession;
        dVar.f35852b = tVar;
        dVar.f35853c = iB;
        dVar.f35854d = iJ;
        dVar.f35857g = 2;
        if (b4.a(dVar.getContext()).z(eVar, dVar) != coroutineSingletons) {
            tVar2 = tVar;
            i10 = iB;
            scrollCaptureSession2 = scrollCaptureSession;
            i11 = iJ;
            iC = this.f35841f.c(i10);
            iC2 = this.f35841f.c(i11);
            t tVarH2 = t.h(tVar2, 0, iC, 0, iC2, 5, null);
            if (iC != iC2) {
            }
        }
        return coroutineSingletons;
    }

    public void onScrollCaptureEnd(@qd.l Runnable runnable) {
        kotlinx.coroutines.k.f(this.f35840e, y2.f110855b, null, new b(runnable, null), 2, null);
    }

    public void onScrollCaptureImageRequest(@qd.l ScrollCaptureSession scrollCaptureSession, @qd.l CancellationSignal cancellationSignal, @qd.l Rect rect, @qd.l Consumer<Rect> consumer) {
        androidx.compose.ui.scrollcapture.e.c(this.f35840e, cancellationSignal, new C0276c(scrollCaptureSession, rect, consumer, null));
    }

    public void onScrollCaptureSearch(@qd.l CancellationSignal cancellationSignal, @qd.l Consumer<Rect> consumer) {
        consumer.accept(v4.a(this.f35837b));
    }

    public void onScrollCaptureStart(@qd.l ScrollCaptureSession scrollCaptureSession, @qd.l CancellationSignal cancellationSignal, @qd.l Runnable runnable) {
        this.f35841f.d();
        this.f35842g = 0;
        this.f35838c.b();
        runnable.run();
    }
}