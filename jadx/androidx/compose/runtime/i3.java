package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Latch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\u0003J\u0010\u0010\f\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u00060\u0001j\u0002`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/i3;", "", "<init>", "()V", "R", "Lkotlin/Function0;", "block", "g", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "d", "f", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/platform/SynchronizedObject;", "a", "Ljava/lang/Object;", "lock", "", "Lkotlin/coroutines/Continuation;", "b", "Ljava/util/List;", "awaiters", "spareList", "", "Z", "_isOpen", "e", "()Z", "isOpen", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,86:1\n26#2,4:87\n33#2:91\n33#2:92\n33#2:93\n33#2:103\n351#3,9:94\n360#3,2:104\n*S KotlinDebug\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch\n*L\n36#1:87,4\n42#1:91\n54#1:92\n58#1:93\n80#1:103\n79#1:94,9\n79#1:104,2\n*E\n"})
public final class i3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30477e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f30478a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private List<Continuation<Unit>> f30479b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private List<Continuation<Unit>> f30480c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30481d = true;

    /* JADX INFO: compiled from: Latch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch$await$2$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,86:1\n33#2:87\n*S KotlinDebug\n*F\n+ 1 Latch.kt\nandroidx/compose/runtime/Latch$await$2$2\n*L\n82#1:87\n*E\n"})
    static final class a implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<Unit> f30483b;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.n<? super Unit> nVar) {
            this.f30483b = nVar;
        }

        public final void d(Throwable th) {
            Object obj = i3.this.f30478a;
            i3 i3Var = i3.this;
            kotlinx.coroutines.n<Unit> nVar = this.f30483b;
            synchronized (obj) {
                i3Var.f30479b.remove(nVar);
                Unit unit = Unit.f107790a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    @qd.m
    public final Object c(@qd.l Continuation<? super Unit> continuation) {
        if (e()) {
            return Unit.f107790a;
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        synchronized (this.f30478a) {
            this.f30479b.add(pVar);
        }
        pVar.Y(new a(pVar));
        Object objX = pVar.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }

    public final void d() {
        synchronized (this.f30478a) {
            this.f30481d = false;
            Unit unit = Unit.f107790a;
        }
    }

    public final boolean e() {
        boolean z10;
        synchronized (this.f30478a) {
            z10 = this.f30481d;
        }
        return z10;
    }

    public final void f() {
        synchronized (this.f30478a) {
            try {
                if (e()) {
                    return;
                }
                List<Continuation<Unit>> list = this.f30479b;
                this.f30479b = this.f30480c;
                this.f30480c = list;
                this.f30481d = true;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Continuation<Unit> continuation = list.get(i10);
                    Result.Companion companion = Result.f107742b;
                    continuation.resumeWith(Unit.f107790a);
                }
                list.clear();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <R> R g(@qd.l Function0<? extends R> function0) {
        d();
        try {
            return function0.invoke();
        } finally {
            f();
        }
    }
}