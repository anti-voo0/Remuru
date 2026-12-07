package org.apache.commons.io;

import java.io.File;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: FileCleaningTracker.java */
/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ReferenceQueue<Object> f116063a = new ReferenceQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Collection<b> f116064b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<String> f116065c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f116066d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Thread f116067e;

    /* JADX INFO: compiled from: FileCleaningTracker.java */
    private final class a extends Thread {
        a() {
            super("File Reaper");
            setPriority(10);
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                if (f.this.f116066d && f.this.f116064b.size() <= 0) {
                    return;
                }
                try {
                    b bVar = (b) f.this.f116063a.remove();
                    f.this.f116064b.remove(bVar);
                    if (!bVar.a()) {
                        f.this.f116065c.add(bVar.b());
                    }
                    bVar.clear();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: FileCleaningTracker.java */
    private static final class b extends PhantomReference<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f116069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f116070b;

        b(String str, g gVar, Object obj, ReferenceQueue<? super Object> referenceQueue) {
            super(obj, referenceQueue);
            this.f116069a = str;
            this.f116070b = gVar == null ? g.f116111b : gVar;
        }

        public boolean a() {
            return this.f116070b.b(new File(this.f116069a));
        }

        public String b() {
            return this.f116069a;
        }
    }

    private synchronized void a(String str, Object obj, g gVar) {
        try {
            if (this.f116066d) {
                throw new IllegalStateException("No new trackers can be added once exitWhenFinished() is called");
            }
            if (this.f116067e == null) {
                a aVar = new a();
                this.f116067e = aVar;
                aVar.start();
            }
            this.f116064b.add(new b(str, gVar, obj, this.f116063a));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        this.f116066d = true;
        Thread thread = this.f116067e;
        if (thread != null) {
            synchronized (thread) {
                this.f116067e.interrupt();
            }
        }
    }

    public List<String> c() {
        return this.f116065c;
    }

    public int d() {
        return this.f116064b.size();
    }

    public void e(File file, Object obj) {
        f(file, obj, null);
    }

    public void f(File file, Object obj, g gVar) {
        if (file == null) {
            throw new NullPointerException("The file must not be null");
        }
        a(file.getPath(), obj, gVar);
    }

    public void g(String str, Object obj) {
        h(str, obj, null);
    }

    public void h(String str, Object obj, g gVar) {
        if (str == null) {
            throw new NullPointerException("The path must not be null");
        }
        a(str, obj, gVar);
    }
}