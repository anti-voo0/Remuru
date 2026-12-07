package com.qiniu.android.utils;

import java.util.ArrayList;

/* JADX INFO: compiled from: GroupTaskThread.java */
/* JADX INFO: loaded from: classes5.dex */
public class l extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f94418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<a> f94419b = new ArrayList<>();

    /* JADX INFO: compiled from: GroupTaskThread.java */
    public interface b {
        void b();
    }

    public l(b bVar) {
        this.f94418a = bVar;
    }

    private void b() {
        b bVar = this.f94418a;
        if (bVar != null) {
            bVar.b();
        }
    }

    private a c() {
        for (int i10 = 0; i10 < this.f94419b.size(); i10++) {
            a aVar = this.f94419b.get(i10);
            if (aVar.f94420a == a.EnumC1028a.Waiting) {
                return aVar;
            }
        }
        return null;
    }

    private boolean d() {
        if (this.f94419b.size() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f94419b.size(); i10++) {
            if (this.f94419b.get(i10).f94420a != a.EnumC1028a.Complete) {
                return false;
            }
        }
        return true;
    }

    public void a(a aVar) {
        synchronized (this) {
            try {
                if (!d()) {
                    this.f94419b.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean zD;
        super.run();
        while (!isInterrupted()) {
            synchronized (this) {
                zD = d();
            }
            if (zD) {
                b();
                return;
            }
            a aVarC = c();
            if (aVarC != null) {
                aVarC.f94420a = a.EnumC1028a.Running;
                aVarC.a(aVarC);
            } else {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: GroupTaskThread.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected EnumC1028a f94420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f94421b;

        /* JADX INFO: renamed from: com.qiniu.android.utils.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GroupTaskThread.java */
        protected enum EnumC1028a {
            Waiting,
            Running,
            Complete
        }

        public a() {
            this.f94420a = EnumC1028a.Waiting;
            this.f94421b = null;
        }

        public abstract void a(a aVar);

        public void b() {
            this.f94420a = EnumC1028a.Complete;
        }

        public a(String str) {
            this.f94420a = EnumC1028a.Waiting;
            this.f94421b = str;
        }
    }
}