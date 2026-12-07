package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.util.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemHandlerWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
final class a1 implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f48808b = 50;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("messagePool")
    private static final List<b> f48809c = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f48810a;

    /* JADX INFO: compiled from: SystemHandlerWrapper.java */
    private static final class b implements x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private Message f48811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private a1 f48812b;

        private b() {
        }

        private void b() {
            this.f48811a = null;
            this.f48812b = null;
            a1.s(this);
        }

        @Override // androidx.media3.common.util.x.a
        public void a() {
            Message message = this.f48811a;
            message.getClass();
            message.sendToTarget();
            b();
        }

        @Override // androidx.media3.common.util.x.a
        public x c() {
            a1 a1Var = this.f48812b;
            a1Var.getClass();
            return a1Var;
        }

        public boolean d(Handler handler) {
            Message message = this.f48811a;
            message.getClass();
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
            b();
            return zSendMessageAtFrontOfQueue;
        }

        @y5.a
        public b e(Message message, a1 a1Var) {
            this.f48811a = message;
            this.f48812b = a1Var;
            return this;
        }
    }

    public a1(Handler handler) {
        this.f48810a = handler;
    }

    private static b r() {
        b bVar;
        List<b> list = f48809c;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(b bVar) {
        List<b> list = f48809c;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.common.util.x
    public boolean a(int i10, int i11) {
        return this.f48810a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // androidx.media3.common.util.x
    public boolean b(Runnable runnable) {
        return this.f48810a.postAtFrontOfQueue(runnable);
    }

    @Override // androidx.media3.common.util.x
    public x.a c(int i10) {
        b bVarR = r();
        bVarR.e(this.f48810a.obtainMessage(i10), this);
        return bVarR;
    }

    @Override // androidx.media3.common.util.x
    public boolean d(int i10) {
        com.google.common.base.j0.d(i10 != 0);
        return this.f48810a.hasMessages(i10);
    }

    @Override // androidx.media3.common.util.x
    public x.a e(int i10, @androidx.annotation.q0 Object obj) {
        b bVarR = r();
        bVarR.e(this.f48810a.obtainMessage(i10, obj), this);
        return bVarR;
    }

    @Override // androidx.media3.common.util.x
    public void f(@androidx.annotation.q0 Object obj) {
        this.f48810a.removeCallbacksAndMessages(obj);
    }

    @Override // androidx.media3.common.util.x
    public x.a g(int i10, int i11, int i12) {
        b bVarR = r();
        bVarR.e(this.f48810a.obtainMessage(i10, i11, i12), this);
        return bVarR;
    }

    @Override // androidx.media3.common.util.x
    public boolean h(x.a aVar) {
        return ((b) aVar).d(this.f48810a);
    }

    @Override // androidx.media3.common.util.x
    public void i(Runnable runnable) {
        this.f48810a.removeCallbacks(runnable);
    }

    @Override // androidx.media3.common.util.x
    public x.a j(int i10, int i11, int i12, @androidx.annotation.q0 Object obj) {
        b bVarR = r();
        bVarR.e(this.f48810a.obtainMessage(i10, i11, i12, obj), this);
        return bVarR;
    }

    @Override // androidx.media3.common.util.x
    public Looper k() {
        return this.f48810a.getLooper();
    }

    @Override // androidx.media3.common.util.x
    public boolean l(Runnable runnable) {
        return this.f48810a.post(runnable);
    }

    @Override // androidx.media3.common.util.x
    public boolean m(Runnable runnable, long j10) {
        return this.f48810a.postDelayed(runnable, j10);
    }

    @Override // androidx.media3.common.util.x
    public boolean n(int i10) {
        return this.f48810a.sendEmptyMessage(i10);
    }

    @Override // androidx.media3.common.util.x
    public boolean o(int i10, long j10) {
        return this.f48810a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // androidx.media3.common.util.x
    public void p(int i10) {
        com.google.common.base.j0.d(i10 != 0);
        this.f48810a.removeMessages(i10);
    }
}