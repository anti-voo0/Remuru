package androidx.lifecycle;

import androidx.annotation.c1;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComputableLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H%¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u001a\u0010!\u001a\u00020\u001e8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u0012\u0004\b \u0010\tR\u001a\u0010#\u001a\u00020\u001e8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u0012\u0004\b\"\u0010\t¨\u0006$"}, d2 = {"Landroidx/lifecycle/k;", "T", "", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "", "j", "()V", "c", "()Ljava/lang/Object;", "a", "Ljava/util/concurrent/Executor;", "e", "()Ljava/util/concurrent/Executor;", "Landroidx/lifecycle/v0;", "b", "Landroidx/lifecycle/v0;", "_liveData", "h", "()Landroidx/lifecycle/v0;", "liveData", "Ljava/util/concurrent/atomic/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "f", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "computing", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "i", "refreshRunnable", "g", "invalidationRunnable", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Executor f46837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v0<T> f46838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final v0<T> f46839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f46840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f46841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Runnable f46842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Runnable f46843g;

    /* JADX INFO: compiled from: ComputableLiveData.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/lifecycle/k$a", "Landroidx/lifecycle/v0;", "", "m", "()V", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends v0<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f46844m;

        a(k<T> kVar) {
            this.f46844m = kVar;
        }

        @Override // androidx.lifecycle.v0
        protected void m() {
            this.f46844m.e().execute(this.f46844m.f46842f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public k() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @androidx.annotation.m1
    public static /* synthetic */ void g() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(k kVar) {
        boolean zH = kVar.h().h();
        if (kVar.f46840d.compareAndSet(false, true) && zH) {
            kVar.f46837a.execute(kVar.f46842f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(k kVar) {
        do {
            boolean z10 = false;
            if (kVar.f46841e.compareAndSet(false, true)) {
                Object objC = null;
                boolean z11 = false;
                while (kVar.f46840d.compareAndSet(true, false)) {
                    try {
                        objC = kVar.c();
                        z11 = true;
                    } catch (Throwable th) {
                        kVar.f46841e.set(false);
                        throw th;
                    }
                }
                if (z11) {
                    kVar.h().o(objC);
                }
                kVar.f46841e.set(false);
                z10 = z11;
            }
            if (!z10) {
                return;
            }
        } while (kVar.f46840d.get());
    }

    @androidx.annotation.n1
    protected abstract T c();

    @qd.l
    public final AtomicBoolean d() {
        return this.f46841e;
    }

    @qd.l
    public final Executor e() {
        return this.f46837a;
    }

    @qd.l
    public final AtomicBoolean f() {
        return this.f46840d;
    }

    @qd.l
    public v0<T> h() {
        return this.f46839c;
    }

    public void j() {
        androidx.arch.core.executor.c.h().b(this.f46843g);
    }

    @JvmOverloads
    public k(@qd.l Executor executor) {
        Intrinsics.p(executor, "executor");
        this.f46837a = executor;
        a aVar = new a(this);
        this.f46838b = aVar;
        this.f46839c = aVar;
        this.f46840d = new AtomicBoolean(true);
        this.f46841e = new AtomicBoolean(false);
        this.f46842f = new Runnable() { // from class: androidx.lifecycle.i
            @Override // java.lang.Runnable
            public final void run() {
                k.l(this.f46795a);
            }
        };
        this.f46843g = new Runnable() { // from class: androidx.lifecycle.j
            @Override // java.lang.Runnable
            public final void run() {
                k.k(this.f46800a);
            }
        };
    }

    public /* synthetic */ k(Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.arch.core.executor.c.g() : executor);
    }
}