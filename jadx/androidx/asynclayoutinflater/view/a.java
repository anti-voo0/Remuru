package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.j0;
import androidx.annotation.l1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.s;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: AsyncLayoutInflater.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3133e = "AsyncLayoutInflater";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LayoutInflater f3134a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler.Callback f3137d = new C0012a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Handler f3135b = new Handler(this.f3137d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f3136c = d.b();

    /* JADX INFO: renamed from: androidx.asynclayoutinflater.view.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncLayoutInflater.java */
    class C0012a implements Handler.Callback {
        C0012a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f3143d == null) {
                cVar.f3143d = a.this.f3134a.inflate(cVar.f3142c, cVar.f3141b, false);
            }
            cVar.f3144e.a(cVar.f3143d, cVar.f3142c, cVar.f3141b);
            a.this.f3136c.d(cVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: AsyncLayoutInflater.java */
    private static class b extends LayoutInflater {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f3139a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            View viewCreateView;
            for (String str2 : f3139a) {
                try {
                    viewCreateView = createView(str, str2, attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* JADX INFO: compiled from: AsyncLayoutInflater.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f3140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f3141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f3143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e f3144e;

        c() {
        }
    }

    /* JADX INFO: compiled from: AsyncLayoutInflater.java */
    private static class d extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f3145c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayBlockingQueue<c> f3146a = new ArrayBlockingQueue<>(10);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s.c<c> f3147b = new s.c<>(10);

        static {
            d dVar = new d();
            f3145c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d b() {
            return f3145c;
        }

        public void a(c cVar) {
            try {
                this.f3146a.put(cVar);
            } catch (InterruptedException e10) {
                throw new RuntimeException("Failed to enqueue async inflate request", e10);
            }
        }

        public c c() {
            c cVarA = this.f3147b.a();
            return cVarA == null ? new c() : cVarA;
        }

        public void d(c cVar) {
            cVar.f3144e = null;
            cVar.f3140a = null;
            cVar.f3141b = null;
            cVar.f3142c = 0;
            cVar.f3143d = null;
            this.f3147b.b(cVar);
        }

        public void e() {
            try {
                c cVarTake = this.f3146a.take();
                try {
                    cVarTake.f3143d = cVarTake.f3140a.f3134a.inflate(cVarTake.f3142c, cVarTake.f3141b, false);
                } catch (RuntimeException unused) {
                }
                Message.obtain(cVarTake.f3140a.f3135b, 0, cVarTake).sendToTarget();
            } catch (InterruptedException unused2) {
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                e();
            }
        }
    }

    /* JADX INFO: compiled from: AsyncLayoutInflater.java */
    public interface e {
        void a(@o0 View view, @j0 int i10, @q0 ViewGroup viewGroup);
    }

    public a(@o0 Context context) {
        this.f3134a = new b(context);
    }

    @l1
    public void a(@j0 int i10, @q0 ViewGroup viewGroup, @o0 e eVar) {
        if (eVar == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarC = this.f3136c.c();
        cVarC.f3140a = this;
        cVarC.f3142c = i10;
        cVarC.f3141b = viewGroup;
        cVarC.f3144e = eVar;
        this.f3136c.a(cVarC);
    }
}