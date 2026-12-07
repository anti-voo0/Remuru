package androidx.emoji2.text;

import android.content.Context;
import android.os.Trace;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.emoji2.text.g;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.d0;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class EmojiCompatInitializer implements androidx.startup.b<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f45445a = 500;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f45446b = "EmojiCompatInitializer";

    class a implements androidx.lifecycle.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0 f45447a;

        a(d0 d0Var) {
            this.f45447a = d0Var;
        }

        @Override // androidx.lifecycle.p
        public void onResume(@o0 androidx.lifecycle.o0 o0Var) {
            EmojiCompatInitializer.this.d();
            this.f45447a.g(this);
        }
    }

    @x0(19)
    static class b extends g.d {
        protected b(Context context) {
            super(new c(context));
            f(1);
        }
    }

    @x0(19)
    static class c implements g.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f45449a;

        class a extends g.k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g.k f45450a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f45451b;

            a(g.k kVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f45450a = kVar;
                this.f45451b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.g.k
            public void a(@q0 Throwable th) {
                try {
                    this.f45450a.a(th);
                } finally {
                    this.f45451b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.g.k
            public void b(@o0 q qVar) {
                try {
                    this.f45450a.b(qVar);
                } finally {
                    this.f45451b.shutdown();
                }
            }
        }

        c(Context context) {
            this.f45449a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.g.j
        public void a(@o0 final g.k kVar) {
            final ThreadPoolExecutor threadPoolExecutorC = androidx.emoji2.text.d.c("EmojiCompatInitializer");
            threadPoolExecutorC.execute(new Runnable() { // from class: androidx.emoji2.text.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45623a.c(kVar, threadPoolExecutorC);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @n1
        public void c(@o0 g.k kVar, @o0 ThreadPoolExecutor threadPoolExecutor) {
            try {
                m mVarA = e.a(this.f45449a);
                if (mVarA == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                mVarA.m(threadPoolExecutor);
                mVarA.f45610a.a(new a(kVar, threadPoolExecutor));
            } catch (Throwable th) {
                kVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                androidx.core.os.q0.b("EmojiCompat.EmojiCompatInitializer.run");
                if (g.q()) {
                    g.c().t();
                }
                Trace.endSection();
            } catch (Throwable th) {
                androidx.core.os.q0.d();
                throw th;
            }
        }
    }

    @Override // androidx.startup.b
    @o0
    public /* bridge */ /* synthetic */ Boolean a(@o0 Context context) {
        b(context);
        return Boolean.TRUE;
    }

    @o0
    public Boolean b(@o0 Context context) {
        g.p(new b(context));
        c(context);
        return Boolean.TRUE;
    }

    @x0(19)
    void c(@o0 Context context) {
        d0 lifecycle = ((androidx.lifecycle.o0) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.c(new a(lifecycle));
    }

    @x0(19)
    void d() {
        androidx.emoji2.text.d.d().postDelayed(new d(), 500L);
    }

    @Override // androidx.startup.b
    @o0
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}