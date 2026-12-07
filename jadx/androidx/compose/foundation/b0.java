package androidx.compose.foundation;

import android.view.Surface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006Jw\u0010\u0015\u001a\u00020\u00112f\u0010\u0014\u001ab\b\u0001\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u0019\u001a\u00020\u0011*\u00020\t2A\u0010\u0018\u001a=\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00110\u0017¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001d\u001a\u00020\u0011*\u00020\t2\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u001b¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b%\u0010&Rx\u0010\u0014\u001ad\b\u0001\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0007¢\u0006\u0002\b\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'RS\u0010)\u001a?\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0017¢\u0006\u0002\b\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010(R)\u0010,\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001b¢\u0006\u0002\b\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/foundation/b0;", "Landroidx/compose/foundation/j;", "Landroidx/compose/foundation/z6;", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Lkotlinx/coroutines/r0;)V", "Lkotlin/Function5;", "Landroidx/compose/foundation/y6;", "Landroid/view/Surface;", "Lkotlin/ParameterName;", "name", "surface", "", "width", "height", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onSurface", "c", "(Lkotlin/jvm/functions/Function5;)V", "Lkotlin/Function3;", "onChanged", "a", "(Landroid/view/Surface;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function1;", "onDestroyed", "b", "(Landroid/view/Surface;Lkotlin/jvm/functions/Function1;)V", "g", "(Landroid/view/Surface;II)V", "f", "h", "(Landroid/view/Surface;)V", "Lkotlinx/coroutines/r0;", "i", "()Lkotlinx/coroutines/r0;", "Lkotlin/jvm/functions/Function5;", "Lkotlin/jvm/functions/Function3;", "onSurfaceChanged", "d", "Lkotlin/jvm/functions/Function1;", "onSurfaceDestroyed", "Lkotlinx/coroutines/m2;", "e", "Lkotlinx/coroutines/m2;", "job", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class b0 implements j, z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f7820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function5<? super y6, ? super Surface, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> f7821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Function3<? super Surface, ? super Integer, ? super Integer, Unit> f7822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Function1<? super Surface, Unit> f7823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f7824e;

    /* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1", f = "AndroidExternalSurface.android.kt", i = {0}, l = {130, 136}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7826b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Surface f7828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f7830f;

        /* JADX INFO: renamed from: androidx.compose.foundation.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
        @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003JW\u0010\u000e\u001a\u00020\u000b*\u00020\u00042A\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0002\b\fH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0012\u001a\u00020\u000b*\u00020\u00042\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"androidx/compose/foundation/b0$a$a", "Landroidx/compose/foundation/y6;", "Landroidx/compose/foundation/z6;", "Lkotlinx/coroutines/r0;", "Landroid/view/Surface;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "width", "height", "", "Lkotlin/ExtensionFunctionType;", "onChanged", "a", "(Landroid/view/Surface;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function1;", "onDestroyed", "b", "(Landroid/view/Surface;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0047a implements y6, z6, kotlinx.coroutines.r0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ b0 f7831a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final /* synthetic */ kotlinx.coroutines.r0 f7832b;

            C0047a(b0 b0Var, kotlinx.coroutines.r0 r0Var) {
                this.f7831a = b0Var;
                this.f7832b = r0Var;
            }

            @Override // androidx.compose.foundation.z6
            public void a(Surface surface, Function3<? super Surface, ? super Integer, ? super Integer, Unit> function3) {
                this.f7831a.a(surface, function3);
            }

            @Override // androidx.compose.foundation.z6
            public void b(Surface surface, Function1<? super Surface, Unit> function1) {
                this.f7831a.b(surface, function1);
            }

            @Override // kotlinx.coroutines.r0
            public CoroutineContext getCoroutineContext() {
                return this.f7832b.getCoroutineContext();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Surface surface, int i10, int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7828d = surface;
            this.f7829e = i10;
            this.f7830f = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = b0.this.new a(this.f7828d, this.f7829e, this.f7830f, continuation);
            aVar.f7826b = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
        
            if (r3.v(r4, r5, r6, r7, r9) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7825a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0Var = (kotlinx.coroutines.r0) this.f7826b;
                kotlinx.coroutines.m2 m2Var = b0.this.f7824e;
                if (m2Var != null) {
                    this.f7826b = r0Var;
                    this.f7825a = 1;
                    if (kotlinx.coroutines.o2.l(m2Var, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                r0Var = (kotlinx.coroutines.r0) this.f7826b;
                ResultKt.n(obj);
            }
            b0 b0Var = b0.this;
            C0047a c0047a = new C0047a(b0Var, r0Var);
            Function5 function5 = b0Var.f7821b;
            if (function5 != null) {
                Surface surface = this.f7828d;
                Integer num = new Integer(this.f7829e);
                Integer num2 = new Integer(this.f7830f);
                this.f7826b = null;
                this.f7825a = 2;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public b0(@qd.l kotlinx.coroutines.r0 r0Var) {
        this.f7820a = r0Var;
    }

    @Override // androidx.compose.foundation.z6
    public void a(@qd.l Surface surface, @qd.l Function3<? super Surface, ? super Integer, ? super Integer, Unit> function3) {
        this.f7822c = function3;
    }

    @Override // androidx.compose.foundation.z6
    public void b(@qd.l Surface surface, @qd.l Function1<? super Surface, Unit> function1) {
        this.f7823d = function1;
    }

    @Override // androidx.compose.foundation.j
    public void c(@qd.l Function5<? super y6, ? super Surface, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function5) {
        this.f7821b = function5;
    }

    public final void f(@qd.l Surface surface, int i10, int i11) {
        Function3<? super Surface, ? super Integer, ? super Integer, Unit> function3 = this.f7822c;
        if (function3 != null) {
            function3.r(surface, Integer.valueOf(i10), Integer.valueOf(i11));
        }
    }

    public final void g(@qd.l Surface surface, int i10, int i11) {
        if (this.f7821b != null) {
            this.f7824e = kotlinx.coroutines.k.f(this.f7820a, null, kotlinx.coroutines.t0.UNDISPATCHED, new a(surface, i10, i11, null), 1, null);
        }
    }

    public final void h(@qd.l Surface surface) {
        Function1<? super Surface, Unit> function1 = this.f7823d;
        if (function1 != null) {
            function1.invoke(surface);
        }
        kotlinx.coroutines.m2 m2Var = this.f7824e;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
    }

    @qd.l
    public final kotlinx.coroutines.r0 i() {
        return this.f7820a;
    }
}