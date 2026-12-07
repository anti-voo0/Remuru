package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.collection.o3;
import java.util.ArrayList;

/* JADX INFO: compiled from: AnimationHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal<c> f45370j = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f45375e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    @m1
    public e f45379i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o3<InterfaceC0395c, Long> f45371a = new o3<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<InterfaceC0395c> f45372b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f45373c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f45374d = new Runnable() { // from class: androidx.dynamicanimation.animation.b
        @Override // java.lang.Runnable
        public final void run() {
            this.f45369a.f45373c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f45376f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45377g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    @m1
    public float f45378h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AnimationHandler.java */
    class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            c.this.f45376f = SystemClock.uptimeMillis();
            c cVar = c.this;
            cVar.f(cVar.f45376f);
            if (c.this.f45372b.size() > 0) {
                c.this.f45375e.a(c.this.f45374d);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimationHandler.java */
    interface InterfaceC0395c {
        boolean a(long j10);
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    @m1
    @c1({c1.a.LIBRARY})
    @x0(api = 33)
    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f45381a;

        public d() {
        }

        @Override // androidx.dynamicanimation.animation.c.e
        public boolean a() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f45381a);
            this.f45381a = null;
            return zUnregisterDurationScaleChangeListener;
        }

        @Override // androidx.dynamicanimation.animation.c.e
        public boolean b() {
            if (this.f45381a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: androidx.dynamicanimation.animation.f
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f10) {
                    c.this.f45378h = f10;
                }
            };
            this.f45381a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    @c1({c1.a.LIBRARY})
    @m1
    public interface e {
        boolean a();

        boolean b();
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    static final class f implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f45383a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f45384b = Looper.myLooper();

        f() {
        }

        @Override // androidx.dynamicanimation.animation.m
        public void a(final Runnable runnable) {
            this.f45383a.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.dynamicanimation.animation.g
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    runnable.run();
                }
            });
        }

        @Override // androidx.dynamicanimation.animation.m
        public boolean b() {
            return Thread.currentThread() == this.f45384b.getThread();
        }
    }

    public c(m mVar) {
        this.f45375e = mVar;
    }

    private void e() {
        if (this.f45377g) {
            for (int size = this.f45372b.size() - 1; size >= 0; size--) {
                if (this.f45372b.get(size) == null) {
                    this.f45372b.remove(size);
                }
            }
            if (this.f45372b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f45379i.a();
            }
            this.f45377g = false;
        }
    }

    static c h() {
        ThreadLocal<c> threadLocal = f45370j;
        if (threadLocal.get() == null) {
            threadLocal.set(new c(new f()));
        }
        return threadLocal.get();
    }

    private boolean j(InterfaceC0395c interfaceC0395c, long j10) {
        Long l10 = (Long) this.f45371a.get(interfaceC0395c);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f45371a.remove(interfaceC0395c);
        return true;
    }

    void d(InterfaceC0395c interfaceC0395c, long j10) {
        if (this.f45372b.size() == 0) {
            this.f45375e.a(this.f45374d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f45378h = androidx.dynamicanimation.animation.a.a();
                if (this.f45379i == null) {
                    this.f45379i = new d();
                }
                this.f45379i.b();
            }
        }
        if (!this.f45372b.contains(interfaceC0395c)) {
            this.f45372b.add(interfaceC0395c);
        }
        if (j10 > 0) {
            this.f45371a.put(interfaceC0395c, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    void f(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f45372b.size(); i10++) {
            InterfaceC0395c interfaceC0395c = this.f45372b.get(i10);
            if (interfaceC0395c != null && j(interfaceC0395c, jUptimeMillis)) {
                interfaceC0395c.a(j10);
            }
        }
        e();
    }

    @m1
    public float g() {
        return this.f45378h;
    }

    m i() {
        return this.f45375e;
    }

    boolean k() {
        return this.f45375e.b();
    }

    void l(InterfaceC0395c interfaceC0395c) {
        this.f45371a.remove(interfaceC0395c);
        int iIndexOf = this.f45372b.indexOf(interfaceC0395c);
        if (iIndexOf >= 0) {
            this.f45372b.set(iIndexOf, null);
            this.f45377g = true;
        }
    }
}