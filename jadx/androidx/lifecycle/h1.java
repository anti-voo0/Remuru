package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.d0;
import androidx.lifecycle.k1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 *2\u00020\u0001:\u0002\u0013\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Landroidx/lifecycle/h1;", "Landroidx/lifecycle/o0;", "<init>", "()V", "", "f", "e", "d", "g", "j", "k", "Landroid/content/Context;", "context", "h", "(Landroid/content/Context;)V", "", "a", "I", "startedCounter", "b", "resumedCounter", "", "c", "Z", "pauseSent", "stopSent", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/lifecycle/q0;", "Landroidx/lifecycle/q0;", "registry", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "delayedPauseRunnable", "Landroidx/lifecycle/k1$a;", "Landroidx/lifecycle/k1$a;", "initializationListener", "Landroidx/lifecycle/d0;", "getLifecycle", "()Landroidx/lifecycle/d0;", "lifecycle", "i", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h1 implements o0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f46782j = 700;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46785b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Handler f46788e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final b f46781i = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final h1 f46783k = new h1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46786c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46787d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final q0 f46789f = new q0(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Runnable f46790g = new Runnable() { // from class: androidx.lifecycle.g1
        @Override // java.lang.Runnable
        public final void run() {
            h1.i(this.f46774a);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final k1.a f46791h = new d();

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/h1$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/app/Application$ActivityLifecycleCallbacks;", "callback", "", "a", "(Landroid/app/Activity;Landroid/app/Application$ActivityLifecycleCallbacks;)V", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.x0(29)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f46792a = new a();

        private a() {
        }

        @JvmStatic
        public static final void a(@qd.l Activity activity, @qd.l Application.ActivityLifecycleCallbacks callback) {
            Intrinsics.p(activity, "activity");
            Intrinsics.p(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0000X\u0081T¢\u0006\f\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u000f\u0010\u0003R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/h1$b;", "", "<init>", "()V", "Landroidx/lifecycle/o0;", "a", "()Landroidx/lifecycle/o0;", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)V", "", "TIMEOUT_MS", "J", "b", "Landroidx/lifecycle/h1;", "newInstance", "Landroidx/lifecycle/h1;", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @androidx.annotation.m1
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        @qd.l
        public final o0 a() {
            return h1.f46783k;
        }

        @JvmStatic
        public final void c(@qd.l Context context) {
            Intrinsics.p(context, "context");
            h1.f46783k.h(context);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"androidx/lifecycle/h1$c", "Landroidx/lifecycle/u;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityCreated", "onActivityPaused", "(Landroid/app/Activity;)V", "onActivityStopped", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends u {

        /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/lifecycle/h1$c$a", "Landroidx/lifecycle/u;", "Landroid/app/Activity;", "activity", "", "onActivityPostStarted", "(Landroid/app/Activity;)V", "onActivityPostResumed", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a extends u {
            final /* synthetic */ h1 this$0;

            a(h1 h1Var) {
                this.this$0 = h1Var;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                Intrinsics.p(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                Intrinsics.p(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.u, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.p(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                k1.f46846b.b(activity).h(h1.this.f46791h);
            }
        }

        @Override // androidx.lifecycle.u, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.p(activity, "activity");
            h1.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @androidx.annotation.x0(29)
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            Intrinsics.p(activity, "activity");
            a.a(activity, new a(h1.this));
        }

        @Override // androidx.lifecycle.u, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.p(activity, "activity");
            h1.this.g();
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"androidx/lifecycle/h1$d", "Landroidx/lifecycle/k1$a;", "", "onCreate", "()V", "onStart", "onResume", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements k1.a {
        d() {
        }

        @Override // androidx.lifecycle.k1.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.k1.a
        public void onResume() {
            h1.this.e();
        }

        @Override // androidx.lifecycle.k1.a
        public void onStart() {
            h1.this.f();
        }
    }

    private h1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(h1 h1Var) {
        h1Var.j();
        h1Var.k();
    }

    @JvmStatic
    @qd.l
    public static final o0 l() {
        f46781i.getClass();
        return f46783k;
    }

    @JvmStatic
    public static final void m(@qd.l Context context) {
        f46781i.c(context);
    }

    public final void d() {
        int i10 = this.f46785b - 1;
        this.f46785b = i10;
        if (i10 == 0) {
            Handler handler = this.f46788e;
            Intrinsics.m(handler);
            handler.postDelayed(this.f46790g, 700L);
        }
    }

    public final void e() {
        int i10 = this.f46785b + 1;
        this.f46785b = i10;
        if (i10 == 1) {
            if (this.f46786c) {
                this.f46789f.o(d0.a.ON_RESUME);
                this.f46786c = false;
            } else {
                Handler handler = this.f46788e;
                Intrinsics.m(handler);
                handler.removeCallbacks(this.f46790g);
            }
        }
    }

    public final void f() {
        int i10 = this.f46784a + 1;
        this.f46784a = i10;
        if (i10 == 1 && this.f46787d) {
            this.f46789f.o(d0.a.ON_START);
            this.f46787d = false;
        }
    }

    public final void g() {
        this.f46784a--;
        k();
    }

    @Override // androidx.lifecycle.o0
    @qd.l
    public d0 getLifecycle() {
        return this.f46789f;
    }

    public final void h(@qd.l Context context) {
        Intrinsics.p(context, "context");
        this.f46788e = new Handler();
        this.f46789f.o(d0.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f46785b == 0) {
            this.f46786c = true;
            this.f46789f.o(d0.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f46784a == 0 && this.f46786c) {
            this.f46789f.o(d0.a.ON_STOP);
            this.f46787d = true;
        }
    }
}