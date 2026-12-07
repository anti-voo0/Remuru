package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.g0;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.offline.a;
import androidx.media3.exoplayer.offline.u;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.a;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DownloadManager.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n {
    private static final int A = 5;
    private static final int B = 6;
    private static final int C = 7;
    private static final int D = 8;
    private static final int E = 9;
    private static final int F = 10;
    private static final int G = 11;
    private static final int H = 12;
    private static final int I = 13;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f52620q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f52621r = 5;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f52623t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f52624u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f52625v = 3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f52626w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f52627x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f52628y = 3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f52629z = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f52630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f52631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f52632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f52633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.c f52634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet<d> f52635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f52637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f52638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f52639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f52640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f52641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f52642m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f52643n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<androidx.media3.exoplayer.offline.c> f52644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.media3.exoplayer.scheduler.a f52645p;
    private static final String J = "DownloadManager";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Requirements f52622s = new Requirements(1);

    /* JADX INFO: compiled from: DownloadManager.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.offline.c f52646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f52647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<androidx.media3.exoplayer.offline.c> f52648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final Exception f52649d;

        public b(androidx.media3.exoplayer.offline.c cVar, boolean z10, List<androidx.media3.exoplayer.offline.c> list, @q0 Exception exc) {
            this.f52646a = cVar;
            this.f52647b = z10;
            this.f52648c = list;
            this.f52649d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DownloadManager.java */
    static final class c extends Handler {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f52650n = 5000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f52651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f52652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d0 f52653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v f52654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f52655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ArrayList<androidx.media3.exoplayer.offline.c> f52656f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final HashMap<String, e> f52657g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f52658h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f52659i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f52660j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f52661k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f52662l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f52663m;

        public c(HandlerThread handlerThread, d0 d0Var, v vVar, Handler handler, int i10, int i11, boolean z10) {
            super(handlerThread.getLooper());
            this.f52652b = handlerThread;
            this.f52653c = d0Var;
            this.f52654d = vVar;
            this.f52655e = handler;
            this.f52660j = i10;
            this.f52661k = i11;
            this.f52659i = z10;
            this.f52656f = new ArrayList<>();
            this.f52657g = new HashMap<>();
        }

        private void A(@q0 e eVar) {
            if (eVar != null) {
                j0.g0(!eVar.f52667d);
                eVar.f(false);
            }
        }

        private void B() {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f52656f.size(); i11++) {
                androidx.media3.exoplayer.offline.c cVar = this.f52656f.get(i11);
                e eVarY = this.f52657g.get(cVar.f52602a.f52462a);
                int i12 = cVar.f52603b;
                if (i12 == 0) {
                    eVarY = y(eVarY, cVar);
                } else if (i12 == 1) {
                    A(eVarY);
                } else if (i12 == 2) {
                    eVarY.getClass();
                    x(eVarY, cVar, i10);
                } else {
                    if (i12 != 5 && i12 != 7) {
                        throw new IllegalStateException();
                    }
                    z(eVarY, cVar);
                }
                if (eVarY != null && !eVarY.f52667d) {
                    i10++;
                }
            }
        }

        private void C() {
            for (int i10 = 0; i10 < this.f52656f.size(); i10++) {
                androidx.media3.exoplayer.offline.c cVar = this.f52656f.get(i10);
                if (cVar.f52603b == 2) {
                    try {
                        this.f52653c.b(cVar);
                    } catch (IOException e10) {
                        androidx.media3.common.util.c0.e("DownloadManager", "Failed to update index.", e10);
                    }
                }
            }
            sendEmptyMessageDelayed(12, 5000L);
        }

        private void b(DownloadRequest downloadRequest, int i10) {
            androidx.media3.exoplayer.offline.c cVarF = f(downloadRequest.f52462a, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (cVarF != null) {
                m(n.r(cVarF, downloadRequest, i10, jCurrentTimeMillis));
            } else {
                m(new androidx.media3.exoplayer.offline.c(downloadRequest, i10 == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i10, 0));
            }
            B();
        }

        private boolean c() {
            return !this.f52659i && this.f52658h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int d(androidx.media3.exoplayer.offline.c cVar, androidx.media3.exoplayer.offline.c cVar2) {
            return Long.compare(cVar.f52604c, cVar2.f52604c);
        }

        private static androidx.media3.exoplayer.offline.c e(androidx.media3.exoplayer.offline.c cVar, int i10, int i11) {
            return new androidx.media3.exoplayer.offline.c(cVar.f52602a, i10, cVar.f52604c, System.currentTimeMillis(), cVar.f52606e, i11, 0, cVar.f52609h);
        }

        @q0
        private androidx.media3.exoplayer.offline.c f(String str, boolean z10) {
            int iG = g(str);
            if (iG != -1) {
                return this.f52656f.get(iG);
            }
            if (!z10) {
                return null;
            }
            try {
                return this.f52653c.e(str);
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("DownloadManager", "Failed to load download: " + str, e10);
                return null;
            }
        }

        private int g(String str) {
            for (int i10 = 0; i10 < this.f52656f.size(); i10++) {
                if (this.f52656f.get(i10).f52602a.f52462a.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        private void h(int i10) {
            this.f52658h = i10;
            androidx.media3.exoplayer.offline.d dVarD = null;
            try {
                try {
                    this.f52653c.h();
                    dVarD = this.f52653c.d(0, 1, 2, 5, 7);
                    while (dVarD.moveToNext()) {
                        this.f52656f.add(((a.b) dVarD).k1());
                    }
                } catch (IOException e10) {
                    androidx.media3.common.util.c0.e("DownloadManager", "Failed to load index.", e10);
                    this.f52656f.clear();
                }
                this.f52655e.obtainMessage(1, new ArrayList(this.f52656f)).sendToTarget();
                B();
            } finally {
                r1.t(dVarD);
            }
        }

        private void i(e eVar, long j10) {
            androidx.media3.exoplayer.offline.c cVarF = f(eVar.f52664a.f52462a, false);
            cVarF.getClass();
            if (j10 == cVarF.f52606e || j10 == -1) {
                return;
            }
            m(new androidx.media3.exoplayer.offline.c(cVarF.f52602a, cVarF.f52603b, cVarF.f52604c, System.currentTimeMillis(), j10, cVarF.f52607f, cVarF.f52608g, cVarF.f52609h));
        }

        private void j(androidx.media3.exoplayer.offline.c cVar, @q0 Exception exc) {
            androidx.media3.exoplayer.offline.c cVar2 = new androidx.media3.exoplayer.offline.c(cVar.f52602a, exc == null ? 3 : 4, cVar.f52604c, System.currentTimeMillis(), cVar.f52606e, cVar.f52607f, exc == null ? 0 : 1, cVar.f52609h);
            this.f52656f.remove(g(cVar2.f52602a.f52462a));
            try {
                this.f52653c.b(cVar2);
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f52655e.obtainMessage(3, new b(cVar2, false, new ArrayList(this.f52656f), exc)).sendToTarget();
        }

        private void k(androidx.media3.exoplayer.offline.c cVar) {
            if (cVar.f52603b == 7) {
                int i10 = cVar.f52607f;
                n(cVar, i10 == 0 ? 0 : 1, i10);
                B();
            } else {
                this.f52656f.remove(g(cVar.f52602a.f52462a));
                try {
                    this.f52653c.c(cVar.f52602a.f52462a);
                } catch (IOException unused) {
                    androidx.media3.common.util.c0.d("DownloadManager", "Failed to remove from database");
                }
                this.f52655e.obtainMessage(3, new b(cVar, true, new ArrayList(this.f52656f), null)).sendToTarget();
            }
        }

        private void l(e eVar) {
            String str = eVar.f52664a.f52462a;
            this.f52657g.remove(str);
            boolean z10 = eVar.f52667d;
            if (z10) {
                this.f52663m = false;
            } else {
                int i10 = this.f52662l - 1;
                this.f52662l = i10;
                if (i10 == 0) {
                    removeMessages(12);
                }
            }
            if (eVar.f52670g) {
                B();
                return;
            }
            Exception exc = eVar.f52671h;
            if (exc != null) {
                androidx.media3.common.util.c0.e("DownloadManager", "Task failed: " + eVar.f52664a + ", " + z10, exc);
            }
            androidx.media3.exoplayer.offline.c cVarF = f(str, false);
            cVarF.getClass();
            int i11 = cVarF.f52603b;
            if (i11 == 2) {
                j0.g0(!z10);
                j(cVarF, exc);
            } else {
                if (i11 != 5 && i11 != 7) {
                    throw new IllegalStateException();
                }
                j0.g0(z10);
                k(cVarF);
            }
            B();
        }

        private androidx.media3.exoplayer.offline.c m(androidx.media3.exoplayer.offline.c cVar) {
            int i10 = cVar.f52603b;
            j0.g0((i10 == 3 || i10 == 4) ? false : true);
            int iG = g(cVar.f52602a.f52462a);
            if (iG == -1) {
                this.f52656f.add(cVar);
                Collections.sort(this.f52656f, new o());
            } else {
                boolean z10 = cVar.f52604c != this.f52656f.get(iG).f52604c;
                this.f52656f.set(iG, cVar);
                if (z10) {
                    Collections.sort(this.f52656f, new o());
                }
            }
            try {
                this.f52653c.b(cVar);
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f52655e.obtainMessage(3, new b(cVar, false, new ArrayList(this.f52656f), null)).sendToTarget();
            return cVar;
        }

        private androidx.media3.exoplayer.offline.c n(androidx.media3.exoplayer.offline.c cVar, int i10, int i11) {
            j0.g0((i10 == 3 || i10 == 4) ? false : true);
            androidx.media3.exoplayer.offline.c cVarE = e(cVar, i10, i11);
            m(cVarE);
            return cVarE;
        }

        private void o() {
            Iterator<e> it = this.f52657g.values().iterator();
            while (it.hasNext()) {
                it.next().f(true);
            }
            try {
                this.f52653c.h();
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f52656f.clear();
            this.f52652b.quit();
            synchronized (this) {
                this.f52651a = true;
                notifyAll();
            }
        }

        private void p() {
            ArrayList arrayList = new ArrayList();
            try {
                androidx.media3.exoplayer.offline.d dVarD = this.f52653c.d(3, 4);
                while (dVarD.moveToNext()) {
                    try {
                        arrayList.add(((a.b) dVarD).k1());
                    } finally {
                    }
                }
                ((a.b) dVarD).close();
            } catch (IOException unused) {
                androidx.media3.common.util.c0.d("DownloadManager", "Failed to load downloads.");
            }
            for (int i10 = 0; i10 < this.f52656f.size(); i10++) {
                ArrayList<androidx.media3.exoplayer.offline.c> arrayList2 = this.f52656f;
                arrayList2.set(i10, e(arrayList2.get(i10), 5, 0));
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f52656f.add(e((androidx.media3.exoplayer.offline.c) arrayList.get(i11), 5, 0));
            }
            Collections.sort(this.f52656f, new o());
            try {
                this.f52653c.g();
            } catch (IOException e10) {
                androidx.media3.common.util.c0.e("DownloadManager", "Failed to update index.", e10);
            }
            ArrayList arrayList3 = new ArrayList(this.f52656f);
            for (int i12 = 0; i12 < this.f52656f.size(); i12++) {
                this.f52655e.obtainMessage(3, new b(this.f52656f.get(i12), false, arrayList3, null)).sendToTarget();
            }
            B();
        }

        private void q(String str) {
            androidx.media3.exoplayer.offline.c cVarF = f(str, true);
            if (cVarF != null) {
                n(cVarF, 5, 0);
                B();
            } else {
                androidx.media3.common.util.c0.d("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        private void r(boolean z10) {
            this.f52659i = z10;
            B();
        }

        private void s(int i10) {
            this.f52660j = i10;
            B();
        }

        private void t(int i10) {
            this.f52661k = i10;
        }

        private void u(int i10) {
            this.f52658h = i10;
            B();
        }

        private void v(androidx.media3.exoplayer.offline.c cVar, int i10) {
            if (i10 == 0) {
                if (cVar.f52603b == 1) {
                    n(cVar, 0, 0);
                }
            } else if (i10 != cVar.f52607f) {
                int i11 = cVar.f52603b;
                if (i11 == 0 || i11 == 2) {
                    i11 = 1;
                }
                m(new androidx.media3.exoplayer.offline.c(cVar.f52602a, i11, cVar.f52604c, System.currentTimeMillis(), cVar.f52606e, i10, 0, cVar.f52609h));
            }
        }

        private void w(@q0 String str, int i10) {
            if (str == null) {
                for (int i11 = 0; i11 < this.f52656f.size(); i11++) {
                    v(this.f52656f.get(i11), i10);
                }
                try {
                    this.f52653c.f(i10);
                } catch (IOException e10) {
                    androidx.media3.common.util.c0.e("DownloadManager", "Failed to set manual stop reason", e10);
                }
            } else {
                androidx.media3.exoplayer.offline.c cVarF = f(str, false);
                if (cVarF != null) {
                    v(cVarF, i10);
                } else {
                    try {
                        this.f52653c.a(str, i10);
                    } catch (IOException e11) {
                        androidx.media3.common.util.c0.e("DownloadManager", "Failed to set manual stop reason: ".concat(str), e11);
                    }
                }
            }
            B();
        }

        private void x(e eVar, androidx.media3.exoplayer.offline.c cVar, int i10) {
            j0.g0(!eVar.f52667d);
            if (!c() || i10 >= this.f52660j) {
                n(cVar, 0, 0);
                eVar.f(false);
            }
        }

        @q0
        @androidx.annotation.j
        private e y(@q0 e eVar, androidx.media3.exoplayer.offline.c cVar) {
            if (eVar != null) {
                j0.g0(!eVar.f52667d);
                eVar.f(false);
                return eVar;
            }
            if (!c() || this.f52662l >= this.f52660j) {
                return null;
            }
            androidx.media3.exoplayer.offline.c cVarN = n(cVar, 2, 0);
            e eVar2 = new e(cVarN.f52602a, this.f52654d.a(cVarN.f52602a), cVarN.f52609h, false, this.f52661k, this);
            this.f52657g.put(cVarN.f52602a.f52462a, eVar2);
            int i10 = this.f52662l;
            this.f52662l = i10 + 1;
            if (i10 == 0) {
                sendEmptyMessageDelayed(12, 5000L);
            }
            eVar2.start();
            return eVar2;
        }

        private void z(@q0 e eVar, androidx.media3.exoplayer.offline.c cVar) {
            if (eVar != null) {
                if (eVar.f52667d) {
                    return;
                }
                eVar.f(false);
            } else {
                if (this.f52663m) {
                    return;
                }
                e eVar2 = new e(cVar.f52602a, this.f52654d.a(cVar.f52602a), cVar.f52609h, true, this.f52661k, this);
                this.f52657g.put(cVar.f52602a.f52462a, eVar2);
                this.f52663m = true;
                eVar2.start();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = 0;
            switch (message.what) {
                case 1:
                    h(message.arg1);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 2:
                    r(message.arg1 != 0);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 3:
                    u(message.arg1);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 4:
                    w((String) message.obj, message.arg1);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 5:
                    s(message.arg1);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 6:
                    this.f52661k = message.arg1;
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 7:
                    b((DownloadRequest) message.obj, message.arg1);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 8:
                    q((String) message.obj);
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 9:
                    p();
                    i10 = 1;
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 10:
                    l((e) message.obj);
                    this.f52655e.obtainMessage(2, i10, this.f52657g.size()).sendToTarget();
                    return;
                case 11:
                    i((e) message.obj, r1.M2(message.arg1, message.arg2));
                    return;
                case 12:
                    C();
                    return;
                case 13:
                    o();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: compiled from: DownloadManager.java */
    public interface d {
        default void a(n nVar, boolean z10) {
        }

        default void b(n nVar, androidx.media3.exoplayer.offline.c cVar) {
        }

        default void c(n nVar, boolean z10) {
        }

        default void d(n nVar, Requirements requirements, int i10) {
        }

        default void e(n nVar, androidx.media3.exoplayer.offline.c cVar, @q0 Exception exc) {
        }

        default void f(n nVar) {
        }

        default void g(n nVar) {
        }
    }

    /* JADX INFO: compiled from: DownloadManager.java */
    private static class e extends Thread implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DownloadRequest f52664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f52665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final r f52666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f52667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f52668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private volatile c f52669f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile boolean f52670g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        private Exception f52671h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f52672i;

        private static int g(int i10) {
            return Math.min((i10 - 1) * 1000, 5000);
        }

        @Override // androidx.media3.exoplayer.offline.u.a
        public void a(long j10, long j11, float f10) {
            this.f52666c.f52675a = j11;
            this.f52666c.f52676b = f10;
            if (j10 != this.f52672i) {
                this.f52672i = j10;
                c cVar = this.f52669f;
                if (cVar != null) {
                    cVar.obtainMessage(11, (int) (j10 >> 32), (int) j10, this).sendToTarget();
                }
            }
        }

        public void f(boolean z10) {
            if (z10) {
                this.f52669f = null;
            }
            if (this.f52670g) {
                return;
            }
            this.f52670g = true;
            this.f52665b.cancel();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f52667d) {
                    this.f52665b.remove();
                } else {
                    long j10 = -1;
                    int i10 = 0;
                    while (!this.f52670g) {
                        try {
                            this.f52665b.a(this);
                            break;
                        } catch (IOException e10) {
                            if (!this.f52670g) {
                                long j11 = this.f52666c.f52675a;
                                if (j11 != j10) {
                                    i10 = 0;
                                    j10 = j11;
                                }
                                i10++;
                                if (i10 > this.f52668e) {
                                    throw e10;
                                }
                                Thread.sleep(g(i10));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e11) {
                this.f52671h = e11;
            }
            c cVar = this.f52669f;
            if (cVar != null) {
                cVar.obtainMessage(10, this).sendToTarget();
            }
        }

        private e(DownloadRequest downloadRequest, u uVar, r rVar, boolean z10, int i10, c cVar) {
            this.f52664a = downloadRequest;
            this.f52665b = uVar;
            this.f52666c = rVar;
            this.f52667d = z10;
            this.f52668e = i10;
            this.f52669f = cVar;
            this.f52672i = -1L;
        }
    }

    public n(Context context, androidx.media3.database.a aVar, Cache cache, o.a aVar2, Executor executor) {
        androidx.media3.exoplayer.offline.a aVar3 = new androidx.media3.exoplayer.offline.a(aVar);
        a.d dVar = new a.d();
        dVar.j(cache);
        dVar.p(aVar2);
        this(context, aVar3, new androidx.media3.exoplayer.offline.b(dVar, executor));
    }

    private void D(boolean z10) {
        if (this.f52639j == z10) {
            return;
        }
        this.f52639j = z10;
        this.f52636g++;
        this.f52633d.obtainMessage(2, z10 ? 1 : 0, 0).sendToTarget();
        boolean zI = I();
        Iterator<d> it = this.f52635f.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        if (zI) {
            s();
        }
    }

    private boolean I() {
        boolean z10;
        if (this.f52639j || this.f52642m == 0) {
            z10 = false;
        } else {
            for (int i10 = 0; i10 < this.f52644o.size(); i10++) {
                if (this.f52644o.get(i10).f52603b == 0) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        }
        boolean z11 = this.f52643n != z10;
        this.f52643n = z10;
        return z11;
    }

    public static /* synthetic */ boolean b(n nVar, Message message) {
        nVar.n(message);
        return true;
    }

    private boolean n(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            u((List) message.obj);
        } else if (i10 == 2) {
            v(message.arg1, message.arg2);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            t((b) message.obj);
        }
        return true;
    }

    static androidx.media3.exoplayer.offline.c r(androidx.media3.exoplayer.offline.c cVar, DownloadRequest downloadRequest, int i10, long j10) {
        int i11 = cVar.f52603b;
        long j11 = (i11 == 5 || cVar.c()) ? j10 : cVar.f52604c;
        int i12 = 7;
        if (i11 != 5 && i11 != 7) {
            i12 = i10 != 0 ? 1 : 0;
        }
        return new androidx.media3.exoplayer.offline.c(cVar.f52602a.c(downloadRequest), i12, j11, j10, -1L, i10, 0);
    }

    private void s() {
        Iterator<d> it = this.f52635f.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f52643n);
        }
    }

    private void t(b bVar) {
        this.f52644o = Collections.unmodifiableList(bVar.f52648c);
        androidx.media3.exoplayer.offline.c cVar = bVar.f52646a;
        boolean zI = I();
        if (bVar.f52647b) {
            Iterator<d> it = this.f52635f.iterator();
            while (it.hasNext()) {
                it.next().b(this, cVar);
            }
        } else {
            Iterator<d> it2 = this.f52635f.iterator();
            while (it2.hasNext()) {
                it2.next().e(this, cVar, bVar.f52649d);
            }
        }
        if (zI) {
            s();
        }
    }

    private void u(List<androidx.media3.exoplayer.offline.c> list) {
        this.f52638i = true;
        this.f52644o = Collections.unmodifiableList(list);
        boolean zI = I();
        Iterator<d> it = this.f52635f.iterator();
        while (it.hasNext()) {
            it.next().g(this);
        }
        if (zI) {
            s();
        }
    }

    private void v(int i10, int i11) {
        this.f52636g -= i10;
        this.f52637h = i11;
        if (o()) {
            Iterator<d> it = this.f52635f.iterator();
            while (it.hasNext()) {
                it.next().f(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(androidx.media3.exoplayer.scheduler.a aVar, int i10) {
        Requirements requirementsF = aVar.f();
        if (this.f52642m != i10) {
            this.f52642m = i10;
            this.f52636g++;
            this.f52633d.obtainMessage(3, i10, 0).sendToTarget();
        }
        boolean zI = I();
        Iterator<d> it = this.f52635f.iterator();
        while (it.hasNext()) {
            it.next().d(this, requirementsF, i10);
        }
        if (zI) {
            s();
        }
    }

    public void A(String str) {
        this.f52636g++;
        this.f52633d.obtainMessage(8, str).sendToTarget();
    }

    public void B(d dVar) {
        this.f52635f.remove(dVar);
    }

    public void C() {
        D(false);
    }

    public void E(@g0(from = 1) int i10) {
        j0.d(i10 > 0);
        if (this.f52640k == i10) {
            return;
        }
        this.f52640k = i10;
        this.f52636g++;
        this.f52633d.obtainMessage(5, i10, 0).sendToTarget();
    }

    public void F(int i10) {
        j0.d(i10 >= 0);
        if (this.f52641l == i10) {
            return;
        }
        this.f52641l = i10;
        this.f52636g++;
        this.f52633d.obtainMessage(6, i10, 0).sendToTarget();
    }

    public void G(Requirements requirements) {
        if (requirements.equals(this.f52645p.f())) {
            return;
        }
        this.f52645p.j();
        androidx.media3.exoplayer.scheduler.a aVar = new androidx.media3.exoplayer.scheduler.a(this.f52630a, this.f52634e, requirements);
        this.f52645p = aVar;
        w(this.f52645p, aVar.i());
    }

    public void H(@q0 String str, int i10) {
        this.f52636g++;
        this.f52633d.obtainMessage(4, i10, 0, str).sendToTarget();
    }

    public void c(DownloadRequest downloadRequest) {
        d(downloadRequest, 0);
    }

    public void d(DownloadRequest downloadRequest, int i10) {
        this.f52636g++;
        this.f52633d.obtainMessage(7, i10, 0, downloadRequest).sendToTarget();
    }

    public void e(d dVar) {
        dVar.getClass();
        this.f52635f.add(dVar);
    }

    public Looper f() {
        return this.f52632c.getLooper();
    }

    public List<androidx.media3.exoplayer.offline.c> g() {
        return this.f52644o;
    }

    public k h() {
        return this.f52631b;
    }

    public boolean i() {
        return this.f52639j;
    }

    public int j() {
        return this.f52640k;
    }

    public int k() {
        return this.f52641l;
    }

    public int l() {
        return this.f52642m;
    }

    public Requirements m() {
        return this.f52645p.f();
    }

    public boolean o() {
        return this.f52637h == 0 && this.f52636g == 0;
    }

    public boolean p() {
        return this.f52638i;
    }

    public boolean q() {
        return this.f52643n;
    }

    public void x() {
        D(true);
    }

    public void y() {
        synchronized (this.f52633d) {
            try {
                c cVar = this.f52633d;
                if (cVar.f52651a) {
                    return;
                }
                cVar.sendEmptyMessage(13);
                boolean z10 = false;
                while (true) {
                    c cVar2 = this.f52633d;
                    if (cVar2.f52651a) {
                        break;
                    }
                    try {
                        cVar2.wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                this.f52632c.removeCallbacksAndMessages(null);
                this.f52645p.j();
                this.f52644o = Collections.EMPTY_LIST;
                this.f52636g = 0;
                this.f52637h = 0;
                this.f52638i = false;
                this.f52642m = 0;
                this.f52643n = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z() {
        this.f52636g++;
        this.f52633d.obtainMessage(9).sendToTarget();
    }

    public n(Context context, d0 d0Var, v vVar) {
        this.f52630a = context.getApplicationContext();
        this.f52631b = d0Var;
        this.f52640k = 3;
        this.f52641l = 5;
        this.f52639j = true;
        this.f52644o = Collections.EMPTY_LIST;
        this.f52635f = new CopyOnWriteArraySet<>();
        Handler handlerM = r1.M(new Handler.Callback() { // from class: androidx.media3.exoplayer.offline.l
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                n.b(this.f52618a, message);
                return true;
            }
        });
        this.f52632c = handlerM;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        c cVar = new c(handlerThread, d0Var, vVar, handlerM, this.f52640k, this.f52641l, this.f52639j);
        this.f52633d = cVar;
        a.c cVar2 = new a.c() { // from class: androidx.media3.exoplayer.offline.m
            @Override // androidx.media3.exoplayer.scheduler.a.c
            public final void a(androidx.media3.exoplayer.scheduler.a aVar, int i10) {
                this.f52619a.w(aVar, i10);
            }
        };
        this.f52634e = cVar2;
        androidx.media3.exoplayer.scheduler.a aVar = new androidx.media3.exoplayer.scheduler.a(context, cVar2, f52622s);
        this.f52645p = aVar;
        int i10 = aVar.i();
        this.f52642m = i10;
        this.f52636g = 1;
        cVar.obtainMessage(1, i10, 0).sendToTarget();
    }
}