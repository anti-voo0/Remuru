package androidx.compose.ui.platform;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.m0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010#\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/platform/i0;", "Landroidx/compose/ui/platform/i3;", "Lkotlinx/coroutines/r0;", "Landroid/view/View;", "view", "Landroidx/compose/ui/text/input/a1;", "textInputService", "coroutineScope", "<init>", "(Landroid/view/View;Landroidx/compose/ui/text/input/a1;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/ui/platform/e3;", "request", "", "a", "(Landroidx/compose/ui/platform/e3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "e", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Landroidx/compose/ui/text/input/a1;", "c", "Lkotlinx/coroutines/r0;", "Landroidx/compose/ui/m0;", "Landroidx/compose/ui/platform/i2;", "d", "Ljava/util/concurrent/atomic/AtomicReference;", "methodSessionMutex", "", "f", "()Z", "isReadyForConnection", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class i0 implements i3, kotlinx.coroutines.r0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35345e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f35346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.a1 f35347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f35348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final AtomicReference<m0.a<i2>> f35349d = androidx.compose.ui.m0.b();

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", f = "AndroidPlatformTextInputSession.android.kt", i = {}, l = {71}, m = "startInputMethod", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f35350a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f35352c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35350a = obj;
            this.f35352c |= Integer.MIN_VALUE;
            return i0.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "it", "Landroidx/compose/ui/platform/i2;", "d", "(Lkotlinx/coroutines/r0;)Landroidx/compose/ui/platform/i2;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<kotlinx.coroutines.r0, i2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e3 f35353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i0 f35354c;

        /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i0 f35355b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i0 i0Var) {
                super(0);
                this.f35355b = i0Var;
            }

            public final void d() {
                kotlinx.coroutines.s0.f(this.f35355b.f35348c, null, 1, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e3 e3Var, i0 i0Var) {
            super(1);
            this.f35353b = e3Var;
            this.f35354c = i0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final i2 invoke(kotlinx.coroutines.r0 r0Var) {
            return new i2(this.f35353b, new a(this.f35354c));
        }
    }

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/i2;", "methodSession", "", "<anonymous>", "(Landroidx/compose/ui/platform/i2;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", i = {0}, l = {184}, m = "invokeSuspend", n = {"methodSession"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/AndroidPlatformTextInputSession$startInputMethod$3\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,183:1\n351#2,11:184\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/AndroidPlatformTextInputSession$startInputMethod$3\n*L\n80#1:184,11\n*E\n"})
    static final class c extends SuspendLambda implements Function2<i2, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f35358c;

        /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i2 f35360b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i0 f35361c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i2 i2Var, i0 i0Var) {
                super(1);
                this.f35360b = i2Var;
                this.f35361c = i0Var;
            }

            public final void d(Throwable th) {
                this.f35360b.d();
                this.f35361c.f35347b.f();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                d(th);
                return Unit.f107790a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = i0.this.new c(continuation);
            cVar.f35358c = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35357b;
            if (i10 == 0) {
                ResultKt.n(obj);
                i2 i2Var = (i2) this.f35358c;
                i0 i0Var = i0.this;
                this.f35358c = i2Var;
                this.f35356a = i0Var;
                this.f35357b = 1;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(this), 1);
                pVar.j0();
                i0Var.f35347b.e();
                pVar.Y(new a(i2Var, i0Var));
                if (pVar.x() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i2 i2Var, Continuation<?> continuation) {
            return ((c) create(i2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public i0(@qd.l View view, @qd.l androidx.compose.ui.text.input.a1 a1Var, @qd.l kotlinx.coroutines.r0 r0Var) {
        this.f35346a = view;
        this.f35347b = a1Var;
        this.f35348c = r0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.platform.h3
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l e3 e3Var, @qd.l Continuation<?> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f35352c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f35352c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f35350a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f35352c;
        if (i11 == 0) {
            ResultKt.n(obj);
            AtomicReference<m0.a<i2>> atomicReference = this.f35349d;
            b bVar = new b(e3Var, this);
            c cVar = new c(null);
            aVar.f35352c = 1;
            if (androidx.compose.ui.m0.j(atomicReference, bVar, cVar, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        throw new KotlinNothingValueException();
    }

    @qd.m
    public final InputConnection e(@qd.l EditorInfo editorInfo) {
        i2 i2Var = (i2) androidx.compose.ui.m0.f(this.f35349d);
        if (i2Var != null) {
            return i2Var.c(editorInfo);
        }
        return null;
    }

    public final boolean f() {
        i2 i2Var = (i2) androidx.compose.ui.m0.f(this.f35349d);
        return i2Var != null && i2Var.e();
    }

    @Override // kotlinx.coroutines.r0
    @qd.l
    public CoroutineContext getCoroutineContext() {
        return this.f35348c.getCoroutineContext();
    }

    @Override // androidx.compose.ui.platform.h3
    @qd.l
    public View getView() {
        return this.f35346a;
    }
}