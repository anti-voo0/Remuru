package androidx.camera.camera2.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoUsageControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/camera/camera2/internal/i6;", "", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "", "g", "()V", "d", "i", "k", "", "f", "()I", "a", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "mVideoUsage", "camera-camera2_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Executor f3579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AtomicInteger f3580b;

    public i6(@qd.l Executor executor) {
        Intrinsics.p(executor, "executor");
        this.f3579a = executor;
        this.f3580b = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(i6 this$0) {
        Intrinsics.p(this$0, "this$0");
        int iDecrementAndGet = this$0.f3580b.decrementAndGet();
        if (iDecrementAndGet >= 0) {
            androidx.camera.core.j2.a("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet);
        } else {
            androidx.camera.core.j2.q("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet + ", which is less than 0!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(i6 this$0) {
        Intrinsics.p(this$0, "this$0");
        androidx.camera.core.j2.a("VideoUsageControl", "incrementUsage: mVideoUsage = " + this$0.f3580b.incrementAndGet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(i6 this$0) {
        Intrinsics.p(this$0, "this$0");
        this$0.k();
    }

    public final void d() {
        this.f3579a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.f6
            @Override // java.lang.Runnable
            public final void run() {
                i6.e(this.f3521a);
            }
        });
    }

    public final int f() {
        return this.f3580b.get();
    }

    public final void g() {
        this.f3579a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.h6
            @Override // java.lang.Runnable
            public final void run() {
                i6.h(this.f3544a);
            }
        });
    }

    public final void i() {
        this.f3579a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.g6
            @Override // java.lang.Runnable
            public final void run() {
                i6.j(this.f3535a);
            }
        });
    }

    public final void k() {
        this.f3580b.set(0);
        androidx.camera.core.j2.a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}