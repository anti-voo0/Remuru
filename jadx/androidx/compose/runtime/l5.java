package androidx.compose.runtime;

import androidx.compose.runtime.internal.f;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: NextFrameEndCallbackQueue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00032\f\b\u0002\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/runtime/l5;", "", "Lkotlin/Function0;", "", "onNewAwaiters", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "action", "Landroidx/compose/runtime/m;", "j", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "h", "()V", "f", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancellationException", "c", "(Ljava/util/concurrent/CancellationException;)V", "Landroidx/compose/runtime/internal/b;", "a", "Landroidx/compose/runtime/internal/c;", "isFrameOngoing", "Landroidx/compose/runtime/internal/f;", "Landroidx/compose/runtime/l5$a;", "b", "Landroidx/compose/runtime/internal/f;", "frameEndQueue", "Lkotlin/jvm/functions/Function0;", "", "e", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class l5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30846d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.c f30847a = new androidx.compose.runtime.internal.c(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.f<a> f30848b = new androidx.compose.runtime.internal.f<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f30849c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NextFrameEndCallbackQueue.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/l5$a;", "Landroidx/compose/runtime/internal/f$a;", "Lkotlin/Function0;", "", "onNextFrameEnd", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "a", "()V", "c", "", "exception", "b", "(Ljava/lang/Throwable;)V", "Lkotlin/jvm/functions/Function0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class a extends f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private Function0<Unit> f30850b;

        public a(@qd.l Function0<Unit> function0) {
            this.f30850b = function0;
        }

        @Override // androidx.compose.runtime.internal.f.a
        public void a() {
            this.f30850b = null;
        }

        @Override // androidx.compose.runtime.internal.f.a
        public void b(@qd.l Throwable th) throws Throwable {
            throw th;
        }

        public final void c() {
            Function0<Unit> function0 = this.f30850b;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public l5(@qd.l final Function0<Unit> function0) {
        this.f30849c = new Function0() { // from class: androidx.compose.runtime.k5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l5.i(this.f30831a, function0);
            }
        };
    }

    public static Unit b(a aVar) {
        aVar.c();
        return Unit.f107790a;
    }

    public static /* synthetic */ void d(l5 l5Var, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = new CancellationException("scheduler cancelled");
        }
        l5Var.c(cancellationException);
    }

    private static final Unit g(a aVar) {
        aVar.c();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(l5 l5Var, Function0 function0) {
        if (!androidx.compose.runtime.internal.b.g(l5Var.f30847a)) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    public final void c(@qd.l CancellationException cancellationException) {
        this.f30848b.d(cancellationException);
    }

    public final boolean e() {
        return this.f30848b.f();
    }

    public final void f() {
        this.f30847a.set(0);
        this.f30848b.e(new j5());
    }

    public final void h() {
        this.f30847a.set(1);
    }

    @qd.l
    public final m j(@qd.l Function0<Unit> function0) {
        return this.f30848b.b(new a(function0), this.f30849c);
    }
}