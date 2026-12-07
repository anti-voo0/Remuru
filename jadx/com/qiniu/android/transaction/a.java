package com.qiniu.android.transaction;

import com.qiniu.android.utils.z;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: TransactionManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f94345d = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f94347b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ConcurrentLinkedQueue<b> f94346a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f94348c = 0;

    /* JADX INFO: renamed from: com.qiniu.android.transaction.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TransactionManager.java */
    class C1025a extends TimerTask {
        C1025a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.l();
        }
    }

    private a() {
    }

    private synchronized void c() {
        if (this.f94347b != null) {
            return;
        }
        Timer timer = new Timer();
        this.f94347b = timer;
        timer.schedule(new C1025a(), 0L, 1000L);
    }

    public static a f() {
        return f94345d;
    }

    private void g() {
        for (b bVar : this.f94346a) {
            h(bVar);
            if (bVar.d()) {
                k(bVar);
            }
        }
    }

    private void h(b bVar) {
        bVar.b();
    }

    private void i() {
        this.f94347b.cancel();
        this.f94347b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.f94348c++;
        g();
    }

    public void b(b bVar) {
        if (bVar == null) {
            return;
        }
        this.f94346a.add(bVar);
        c();
    }

    public synchronized void d() {
        i();
        this.f94346a.clear();
    }

    public boolean e(String str) {
        for (b bVar : this.f94346a) {
            if (str == null && bVar.f94352a == null) {
                return true;
            }
            String str2 = bVar.f94352a;
            if (str2 != null && str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public synchronized void j(b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            if (!this.f94346a.contains(bVar)) {
                this.f94346a.add(bVar);
            }
            bVar.f94358g = z.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void k(b bVar) {
        if (bVar == null) {
            return;
        }
        this.f94346a.remove(bVar);
    }

    public ArrayList<b> m(String str) {
        String str2;
        ArrayList<b> arrayList = new ArrayList<>();
        for (b bVar : this.f94346a) {
            if ((str == null && bVar.f94352a == null) || ((str2 = bVar.f94352a) != null && str2.equals(str))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: TransactionManager.java */
    public static class b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f94350j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f94351k = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f94352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f94353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f94354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f94355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f94356e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f94357f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected long f94358g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected long f94359h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f94360i;

        public b(String str, int i10, Runnable runnable) {
            this.f94359h = 0L;
            this.f94360i = false;
            this.f94355d = 0;
            this.f94352a = str;
            this.f94353b = i10;
            this.f94356e = 0;
            this.f94354c = runnable;
            long jB = z.b();
            this.f94357f = jB;
            this.f94358g = jB + ((long) i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void b() {
            if (e()) {
                Runnable runnable = this.f94354c;
                if (runnable != null) {
                    this.f94360i = true;
                    this.f94359h++;
                    try {
                        runnable.run();
                    } catch (Exception unused) {
                    }
                    this.f94358g = z.b() + ((long) this.f94356e);
                    this.f94360i = false;
                }
            }
        }

        public boolean c() {
            return this.f94360i;
        }

        protected boolean d() {
            return this.f94355d == 0 && this.f94359h > 0;
        }

        protected boolean e() {
            long jB = z.b();
            int i10 = this.f94355d;
            return i10 == 0 ? this.f94359h < 1 && jB >= this.f94358g : i10 == 1 && jB >= this.f94358g;
        }

        public b(String str, int i10, int i11, Runnable runnable) {
            this.f94359h = 0L;
            this.f94360i = false;
            this.f94355d = 1;
            this.f94352a = str;
            this.f94353b = i10;
            this.f94356e = i11;
            this.f94354c = runnable;
            long jB = z.b();
            this.f94357f = jB;
            this.f94358g = jB + ((long) i10);
        }
    }
}