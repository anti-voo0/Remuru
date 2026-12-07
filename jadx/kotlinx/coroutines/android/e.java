package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.k;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.w2;
import kotlinx.coroutines.z2;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lkotlinx/coroutines/android/e;", "Lkotlinx/coroutines/android/f;", "Lkotlinx/coroutines/b1;", "Landroid/os/Handler;", "handler", "", "name", "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "m1", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "H0", "(Lkotlin/coroutines/CoroutineContext;)Z", "q0", "", "timeMillis", "Lkotlinx/coroutines/n;", "continuation", "c0", "(JLkotlinx/coroutines/n;)V", "Lkotlinx/coroutines/m1;", "l0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "Landroid/os/Handler;", "d", "Ljava/lang/String;", "e", "Z", "f", "Lkotlinx/coroutines/android/e;", "r1", "()Lkotlinx/coroutines/android/e;", "immediate", "kotlinx-coroutines-android"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,212:1\n13#2:213\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n*L\n140#1:213\n*E\n"})
public final class e extends f implements b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Handler f108936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final String f108937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f108938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final e f108939f;

    /* JADX INFO: compiled from: Runnable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n141#2:14\n142#2:16\n1#3:15\n*E\n"})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f108940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f108941b;

        public a(n nVar, e eVar) {
            this.f108940a = nVar;
            this.f108941b = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f108940a.h0(this.f108941b, Unit.f107790a);
        }
    }

    private e(Handler handler, String str, boolean z10) {
        super(null);
        this.f108936c = handler;
        this.f108937d = str;
        this.f108938e = z10;
        this.f108939f = z10 ? this : new e(handler, str, true);
    }

    private final void m1(CoroutineContext coroutineContext, Runnable runnable) {
        o2.f(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        j1.c().q0(coroutineContext, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(e eVar, Runnable runnable) {
        eVar.f108936c.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y1(e eVar, Runnable runnable, Throwable th) {
        eVar.f108936c.removeCallbacks(runnable);
        return Unit.f107790a;
    }

    @Override // kotlinx.coroutines.m0
    public boolean H0(@l CoroutineContext coroutineContext) {
        return (this.f108938e && Intrinsics.g(Looper.myLooper(), this.f108936c.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.w2
    public w2 U0() {
        return this.f108939f;
    }

    @Override // kotlinx.coroutines.android.f
    public f W0() {
        return this.f108939f;
    }

    @Override // kotlinx.coroutines.b1
    public void c0(long j10, @l n<? super Unit> nVar) {
        final a aVar = new a(nVar, this);
        Handler handler = this.f108936c;
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (handler.postDelayed(aVar, j10)) {
            nVar.Y(new Function1() { // from class: kotlinx.coroutines.android.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e.y1(this.f108934a, aVar, (Throwable) obj);
                }
            });
        } else {
            m1(nVar.getContext(), aVar);
        }
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f108936c == this.f108936c && eVar.f108938e == this.f108938e;
    }

    public int hashCode() {
        return System.identityHashCode(this.f108936c) ^ (this.f108938e ? 1231 : 1237);
    }

    @Override // kotlinx.coroutines.android.f, kotlinx.coroutines.b1
    @l
    public m1 l0(long j10, @l final Runnable runnable, @l CoroutineContext coroutineContext) {
        Handler handler = this.f108936c;
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (handler.postDelayed(runnable, j10)) {
            return new m1() { // from class: kotlinx.coroutines.android.c
                @Override // kotlinx.coroutines.m1
                public final void dispose() {
                    e.u1(this.f108932a, runnable);
                }
            };
        }
        m1(coroutineContext, runnable);
        return z2.f110858a;
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@l CoroutineContext coroutineContext, @l Runnable runnable) {
        if (this.f108936c.post(runnable)) {
            return;
        }
        m1(coroutineContext, runnable);
    }

    @l
    public e r1() {
        return this.f108939f;
    }

    @Override // kotlinx.coroutines.w2, kotlinx.coroutines.m0
    @l
    public String toString() {
        String strV0 = V0();
        if (strV0 != null) {
            return strV0;
        }
        String string = this.f108937d;
        if (string == null) {
            string = this.f108936c.toString();
        }
        return this.f108938e ? k.a(string, ".immediate") : string;
    }

    public e(@l Handler handler, @m String str) {
        this(handler, str, false);
    }

    public e(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str, false);
    }
}