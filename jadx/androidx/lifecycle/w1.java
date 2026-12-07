package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/w1;", "", "Landroidx/lifecycle/o0;", "provider", "<init>", "(Landroidx/lifecycle/o0;)V", "Landroidx/lifecycle/d0$a;", "event", "", "f", "(Landroidx/lifecycle/d0$a;)V", "c", "()V", "b", "e", "d", "Landroidx/lifecycle/q0;", "a", "Landroidx/lifecycle/q0;", "registry", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/lifecycle/w1$a;", "Landroidx/lifecycle/w1$a;", "lastDispatchRunnable", "Landroidx/lifecycle/d0;", "()Landroidx/lifecycle/d0;", "lifecycle", "lifecycle-service_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q0 f47009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Handler f47010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private a f47011c;

    /* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/lifecycle/w1$a;", "Ljava/lang/Runnable;", "Landroidx/lifecycle/q0;", "registry", "Landroidx/lifecycle/d0$a;", "event", "<init>", "(Landroidx/lifecycle/q0;Landroidx/lifecycle/d0$a;)V", "", "run", "()V", "a", "Landroidx/lifecycle/q0;", "b", "Landroidx/lifecycle/d0$a;", "()Landroidx/lifecycle/d0$a;", "", "c", "Z", "wasExecuted", "lifecycle-service_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final q0 f47012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final d0.a f47013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f47014c;

        public a(@qd.l q0 registry, @qd.l d0.a event) {
            Intrinsics.p(registry, "registry");
            Intrinsics.p(event, "event");
            this.f47012a = registry;
            this.f47013b = event;
        }

        @qd.l
        public final d0.a a() {
            return this.f47013b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f47014c) {
                return;
            }
            this.f47012a.o(this.f47013b);
            this.f47014c = true;
        }
    }

    public w1(@qd.l o0 provider) {
        Intrinsics.p(provider, "provider");
        this.f47009a = new q0(provider);
        this.f47010b = new Handler();
    }

    private final void f(d0.a aVar) {
        a aVar2 = this.f47011c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f47009a, aVar);
        this.f47011c = aVar3;
        this.f47010b.postAtFrontOfQueue(aVar3);
    }

    @qd.l
    public d0 a() {
        return this.f47009a;
    }

    public void b() {
        f(d0.a.ON_START);
    }

    public void c() {
        f(d0.a.ON_CREATE);
    }

    public void d() {
        f(d0.a.ON_STOP);
        f(d0.a.ON_DESTROY);
    }

    public void e() {
        f(d0.a.ON_START);
    }
}