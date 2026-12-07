package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u000b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0019\u001dB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u001c\u0010)\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010#R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/foundation/lazy/layout/b;", "Landroidx/compose/foundation/lazy/layout/h3;", "Landroidx/compose/foundation/lazy/layout/j3;", "Landroid/view/View$OnAttachStateChangeListener;", "Ljava/lang/Runnable;", "Landroid/view/Choreographer$FrameCallback;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "h", "()Z", "", "i", "()V", "run", "", "frameTimeNanos", "doFrame", "(J)V", "Landroidx/compose/foundation/lazy/layout/f3;", "prefetchRequest", "c", "(Landroidx/compose/foundation/lazy/layout/f3;)V", "b", "v", "onViewAttachedToWindow", "onViewDetachedFromWindow", "a", "Landroid/view/View;", "Ljava/util/PriorityQueue;", "Landroidx/compose/foundation/lazy/layout/k3;", "Ljava/util/PriorityQueue;", "prefetchRequests", "Z", "prefetchScheduled", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "d", "Landroid/view/Choreographer;", "choreographer", "Landroidx/compose/foundation/lazy/layout/b$b;", "e", "Landroidx/compose/foundation/lazy/layout/b$b;", "scope", "f", "isActive", "g", "J", "frameStartTimeNanos", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n27#2,5:303\n1#3:308\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n*L\n158#1:303,5\n*E\n"})
public final class b implements h3, j3, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f11334h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f11335i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static long f11336j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f11337a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11339c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11343g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final PriorityQueue<k3> f11338b = new PriorityQueue<>(11, new androidx.compose.foundation.lazy.layout.a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Choreographer f11340d = Choreographer.getInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final C0082b f11341e = new C0082b();

    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/b$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "b", "(Landroid/view/View;)V", "", "frameIntervalNs", "J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(View view) {
            float refreshRate;
            if (b.f11336j == 0) {
                Display display = view.getDisplay();
                if (view.isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                    }
                }
                b.f11336j = (long) (1000000000 / refreshRate);
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/lazy/layout/b$b;", "Landroidx/compose/foundation/lazy/layout/g3;", "<init>", "()V", "", "a", "()J", "", "Z", "c", "()Z", "d", "(Z)V", "isFrameIdle", "b", "J", "e", "(J)V", "nextFrameTimeNs", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class C0082b implements g3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f11344c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f11346b;

        @Override // androidx.compose.foundation.lazy.layout.g3
        public long a() {
            if (this.f11345a) {
                return Long.MAX_VALUE;
            }
            return Math.max(0L, this.f11346b - System.nanoTime());
        }

        public final long b() {
            return this.f11346b;
        }

        public final boolean c() {
            return this.f11345a;
        }

        public final void d(boolean z10) {
            this.f11345a = z10;
        }

        public final void e(long j10) {
            this.f11346b = j10;
        }
    }

    public b(@qd.l View view) {
        this.f11337a = view;
        f11334h.b(view);
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.f11342f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(k3 k3Var, k3 k3Var2) {
        return Intrinsics.t(k3Var2.c(), k3Var.c());
    }

    private final boolean h() {
        long jA = this.f11341e.a();
        androidx.compose.ui.util.b.b("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z10 = true;
        if (jA > 0) {
            k3 k3VarPeek = this.f11338b.peek();
            Intrinsics.m(k3VarPeek);
            if (!k3VarPeek.d().d(this.f11341e)) {
                this.f11338b.poll();
                z10 = false;
            }
            this.f11341e.d(false);
        }
        return z10;
    }

    private final void i() {
        if (this.f11339c) {
            return;
        }
        this.f11339c = true;
        this.f11337a.post(this);
    }

    @Override // androidx.compose.foundation.lazy.layout.j3
    public void b(@qd.l f3 f3Var) {
        PriorityQueue<k3> priorityQueue = this.f11338b;
        k3.f11544c.getClass();
        priorityQueue.add(new k3(k3.f11547f, f3Var));
        i();
    }

    @Override // androidx.compose.foundation.lazy.layout.j3
    public void c(@qd.l f3 f3Var) {
        PriorityQueue<k3> priorityQueue = this.f11338b;
        k3.f11544c.getClass();
        priorityQueue.add(new k3(k3.f11546e, f3Var));
        i();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        if (this.f11342f) {
            this.f11343g = j10;
            this.f11337a.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@qd.l View view) {
        this.f11342f = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@qd.l View view) {
        this.f11342f = false;
        this.f11337a.removeCallbacks(this);
        this.f11340d.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f11338b.isEmpty() || !this.f11339c || !this.f11342f || this.f11337a.getWindowVisibility() != 0) {
            this.f11339c = false;
            return;
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(this.f11337a.getDrawingTime());
        this.f11341e.d(System.nanoTime() > (((long) 2) * f11336j) + nanos);
        this.f11341e.e(Math.max(this.f11343g, nanos) + f11336j);
        boolean zH = false;
        while (!this.f11338b.isEmpty() && !zH) {
            if (this.f11341e.c()) {
                Trace.beginSection("compose:lazy:prefetch:idle_frame");
                try {
                    zH = h();
                } finally {
                    Trace.endSection();
                }
            } else {
                zH = h();
            }
        }
        if (zH) {
            this.f11340d.postFrameCallback(this);
        } else {
            this.f11339c = false;
        }
        androidx.compose.ui.util.b.b("compose:lazy:prefetch:available_time_nanos", 0L);
    }
}