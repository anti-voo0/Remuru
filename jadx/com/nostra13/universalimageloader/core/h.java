package com.nostra13.universalimageloader.core;

import android.graphics.Bitmap;
import android.os.Handler;
import com.nostra13.universalimageloader.core.assist.b;
import com.nostra13.universalimageloader.core.c;
import com.nostra13.universalimageloader.core.download.b;
import com.nostra13.universalimageloader.utils.c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: LoadAndDisplayImageTask.java */
/* JADX INFO: loaded from: classes5.dex */
final class h implements Runnable, c.a {
    private static final String A = "PreProcess image before caching in memory [%s]";
    private static final String B = "PostProcess image before displaying [%s]";
    private static final String C = "Cache image in memory [%s]";
    private static final String D = "Cache image on disk [%s]";
    private static final String E = "Process image before cache on disk [%s]";
    private static final String F = "ImageAware is reused for another image. Task is cancelled. [%s]";
    private static final String G = "ImageAware was collected by GC. Task is cancelled. [%s]";
    private static final String H = "Task was interrupted [%s]";
    private static final String I = "No stream for image [%s]";
    private static final String L = "Pre-processor returned null [%s]";
    private static final String M = "Post-processor returned null [%s]";
    private static final String Q = "Bitmap processor for disk cache returned null [%s]";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f93324r = "ImageLoader is paused. Waiting...  [%s]";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f93325s = ".. Resume loading [%s]";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f93326t = "Delay %d ms before loading...  [%s]";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f93327u = "Start display image task [%s]";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f93328v = "Image already is loading. Waiting... [%s]";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f93329w = "...Get cached bitmap from memory after waiting. [%s]";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f93330x = "Load image from network [%s]";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f93331y = "Load image from disk cache [%s]";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f93332z = "Resize image in disk cache [%s]";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f93333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f93334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f93335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f93336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.download.b f93337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.download.b f93338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.download.b f93339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.decode.b f93340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f93341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f93342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.imageaware.a f93343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.assist.e f93344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final com.nostra13.universalimageloader.core.c f93345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final e8.a f93346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final e8.b f93347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f93348p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.nostra13.universalimageloader.core.assist.f f93349q = com.nostra13.universalimageloader.core.assist.f.NETWORK;

    /* JADX INFO: compiled from: LoadAndDisplayImageTask.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f93350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f93351b;

        a(int i10, int i11) {
            this.f93350a = i10;
            this.f93351b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f93347o.a(hVar.f93341i, hVar.f93343k.c(), this.f93350a, this.f93351b);
        }
    }

    /* JADX INFO: compiled from: LoadAndDisplayImageTask.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.a f93353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f93354b;

        b(b.a aVar, Throwable th) {
            this.f93353a = aVar;
            this.f93354b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f93345m.O()) {
                h hVar = h.this;
                hVar.f93343k.d(hVar.f93345m.A(hVar.f93336d.f93255a));
            }
            h hVar2 = h.this;
            e8.a aVar = hVar2.f93346n;
            hVar2.f93343k.c();
            aVar.getClass();
        }
    }

    /* JADX INFO: compiled from: LoadAndDisplayImageTask.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            e8.a aVar = hVar.f93346n;
            hVar.f93343k.c();
            aVar.getClass();
        }
    }

    /* JADX INFO: compiled from: LoadAndDisplayImageTask.java */
    class d extends Exception {
        d() {
        }
    }

    public h(f fVar, g gVar, Handler handler) {
        this.f93333a = fVar;
        this.f93334b = gVar;
        this.f93335c = handler;
        e eVar = fVar.f93304a;
        this.f93336d = eVar;
        this.f93337e = eVar.f93270p;
        this.f93338f = eVar.f93273s;
        this.f93339g = eVar.f93274t;
        this.f93340h = eVar.f93271q;
        this.f93341i = gVar.f93316a;
        this.f93342j = gVar.f93317b;
        this.f93343k = gVar.f93318c;
        this.f93344l = gVar.f93319d;
        com.nostra13.universalimageloader.core.c cVar = gVar.f93320e;
        this.f93345m = cVar;
        this.f93346n = gVar.f93321f;
        this.f93347o = gVar.f93322g;
        this.f93348p = cVar.J();
    }

    private void c() throws d {
        if (o()) {
            throw new d();
        }
    }

    private void d() throws d {
        e();
        f();
    }

    private void e() throws d {
        if (q()) {
            throw new d();
        }
    }

    private void f() throws d {
        if (r()) {
            throw new d();
        }
    }

    private Bitmap g(String str) throws IOException {
        return this.f93340h.a(new com.nostra13.universalimageloader.core.decode.c(this.f93342j, str, this.f93341i, this.f93344l, this.f93343k.a(), m(), this.f93345m));
    }

    private boolean h() {
        if (!this.f93345m.K()) {
            return false;
        }
        com.nostra13.universalimageloader.utils.d.a("Delay %d ms before loading...  [%s]", Integer.valueOf(this.f93345m.v()), this.f93342j);
        try {
            Thread.sleep(this.f93345m.v());
            return p();
        } catch (InterruptedException unused) {
            com.nostra13.universalimageloader.utils.d.c("Task was interrupted [%s]", this.f93342j);
            return true;
        }
    }

    private boolean i() throws IOException {
        InputStream inputStreamA = m().a(this.f93341i, this.f93345m.x());
        if (inputStreamA == null) {
            com.nostra13.universalimageloader.utils.d.c("No stream for image [%s]", this.f93342j);
            return false;
        }
        try {
            return this.f93336d.f93269o.d(this.f93341i, inputStreamA, this);
        } finally {
            com.nostra13.universalimageloader.utils.c.a(inputStreamA);
        }
    }

    private void j() {
        if (this.f93348p || o()) {
            return;
        }
        t(new c(), false, this.f93335c, this.f93333a);
    }

    private void k(b.a aVar, Throwable th) {
        if (this.f93348p || o() || p()) {
            return;
        }
        t(new b(aVar, th), false, this.f93335c, this.f93333a);
    }

    private boolean l(int i10, int i11) {
        if (o() || p()) {
            return false;
        }
        if (this.f93347o == null) {
            return true;
        }
        t(new a(i10, i11), false, this.f93335c, this.f93333a);
        return true;
    }

    private com.nostra13.universalimageloader.core.download.b m() {
        return this.f93333a.n() ? this.f93338f : this.f93333a.o() ? this.f93339g : this.f93337e;
    }

    private boolean o() {
        if (!Thread.interrupted()) {
            return false;
        }
        com.nostra13.universalimageloader.utils.d.a("Task was interrupted [%s]", this.f93342j);
        return true;
    }

    private boolean p() {
        return q() || r();
    }

    private boolean q() {
        if (!this.f93343k.e()) {
            return false;
        }
        com.nostra13.universalimageloader.utils.d.a("ImageAware was collected by GC. Task is cancelled. [%s]", this.f93342j);
        return true;
    }

    private boolean r() {
        if (this.f93342j.equals(this.f93333a.h(this.f93343k))) {
            return false;
        }
        com.nostra13.universalimageloader.utils.d.a("ImageAware is reused for another image. Task is cancelled. [%s]", this.f93342j);
        return true;
    }

    private boolean s(int i10, int i11) throws IOException {
        File file = this.f93336d.f93269o.get(this.f93341i);
        if (file == null || !file.exists()) {
            return false;
        }
        com.nostra13.universalimageloader.core.assist.e eVar = new com.nostra13.universalimageloader.core.assist.e(i10, i11);
        c.b bVar = new c.b();
        bVar.A(this.f93345m);
        bVar.H(com.nostra13.universalimageloader.core.assist.d.IN_SAMPLE_INT);
        Bitmap bitmapA = this.f93340h.a(new com.nostra13.universalimageloader.core.decode.c(this.f93342j, b.a.FILE.d(file.getAbsolutePath()), this.f93341i, eVar, com.nostra13.universalimageloader.core.assist.h.FIT_INSIDE, m(), bVar.u()));
        if (bitmapA != null && this.f93336d.f93260f != null) {
            com.nostra13.universalimageloader.utils.d.a("Process image before cache on disk [%s]", this.f93342j);
            bitmapA = this.f93336d.f93260f.a(bitmapA);
            if (bitmapA == null) {
                com.nostra13.universalimageloader.utils.d.c("Bitmap processor for disk cache returned null [%s]", this.f93342j);
            }
        }
        if (bitmapA == null) {
            return false;
        }
        boolean zC = this.f93336d.f93269o.c(this.f93341i, bitmapA);
        bitmapA.recycle();
        return zC;
    }

    static void t(Runnable runnable, boolean z10, Handler handler, f fVar) {
        if (z10) {
            runnable.run();
        } else if (handler == null) {
            fVar.g(runnable);
        } else {
            handler.post(runnable);
        }
    }

    private boolean u() throws d {
        com.nostra13.universalimageloader.utils.d.a("Cache image on disk [%s]", this.f93342j);
        try {
            boolean zI = i();
            if (zI) {
                e eVar = this.f93336d;
                int i10 = eVar.f93258d;
                int i11 = eVar.f93259e;
                if (i10 > 0 || i11 > 0) {
                    com.nostra13.universalimageloader.utils.d.a("Resize image in disk cache [%s]", this.f93342j);
                    s(i10, i11);
                    return zI;
                }
            }
            return zI;
        } catch (IOException e10) {
            com.nostra13.universalimageloader.utils.d.d(e10);
            return false;
        }
    }

    private Bitmap w() throws d {
        Bitmap bitmapG;
        File file;
        Bitmap bitmap = null;
        try {
            try {
                File file2 = this.f93336d.f93269o.get(this.f93341i);
                if (file2 == null || !file2.exists() || file2.length() <= 0) {
                    bitmapG = null;
                } else {
                    com.nostra13.universalimageloader.utils.d.a("Load image from disk cache [%s]", this.f93342j);
                    this.f93349q = com.nostra13.universalimageloader.core.assist.f.DISC_CACHE;
                    d();
                    bitmapG = g(b.a.FILE.d(file2.getAbsolutePath()));
                }
                if (bitmapG != null) {
                    try {
                        if (bitmapG.getWidth() > 0 && bitmapG.getHeight() > 0) {
                            return bitmapG;
                        }
                    } catch (IOException e10) {
                        Bitmap bitmap2 = bitmapG;
                        e = e10;
                        bitmap = bitmap2;
                        com.nostra13.universalimageloader.utils.d.d(e);
                        k(b.a.IO_ERROR, e);
                        return bitmap;
                    } catch (IllegalStateException unused) {
                        k(b.a.NETWORK_DENIED, null);
                        return bitmapG;
                    } catch (OutOfMemoryError e11) {
                        Bitmap bitmap3 = bitmapG;
                        e = e11;
                        bitmap = bitmap3;
                        com.nostra13.universalimageloader.utils.d.d(e);
                        k(b.a.OUT_OF_MEMORY, e);
                        return bitmap;
                    } catch (Throwable th) {
                        Bitmap bitmap4 = bitmapG;
                        th = th;
                        bitmap = bitmap4;
                        com.nostra13.universalimageloader.utils.d.d(th);
                        k(b.a.UNKNOWN, th);
                        return bitmap;
                    }
                }
                com.nostra13.universalimageloader.utils.d.a("Load image from network [%s]", this.f93342j);
                this.f93349q = com.nostra13.universalimageloader.core.assist.f.NETWORK;
                String strD = this.f93341i;
                if (this.f93345m.G() && u() && (file = this.f93336d.f93269o.get(this.f93341i)) != null) {
                    strD = b.a.FILE.d(file.getAbsolutePath());
                }
                d();
                bitmapG = g(strD);
                if (bitmapG != null && bitmapG.getWidth() > 0 && bitmapG.getHeight() > 0) {
                    return bitmapG;
                }
                k(b.a.DECODING_ERROR, null);
                return bitmapG;
            } catch (d e12) {
                throw e12;
            }
        } catch (IOException e13) {
            e = e13;
        } catch (IllegalStateException unused2) {
            bitmapG = null;
        } catch (OutOfMemoryError e14) {
            e = e14;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean x() {
        AtomicBoolean atomicBooleanJ = this.f93333a.j();
        if (atomicBooleanJ.get()) {
            synchronized (this.f93333a.k()) {
                try {
                    if (atomicBooleanJ.get()) {
                        com.nostra13.universalimageloader.utils.d.a("ImageLoader is paused. Waiting...  [%s]", this.f93342j);
                        try {
                            this.f93333a.k().wait();
                            com.nostra13.universalimageloader.utils.d.a(".. Resume loading [%s]", this.f93342j);
                        } catch (InterruptedException unused) {
                            com.nostra13.universalimageloader.utils.d.c("Task was interrupted [%s]", this.f93342j);
                            return true;
                        }
                    }
                } finally {
                }
            }
        }
        return p();
    }

    @Override // com.nostra13.universalimageloader.utils.c.a
    public boolean a(int i10, int i11) {
        return this.f93348p || l(i10, i11);
    }

    String n() {
        return this.f93341i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (x() || h()) {
            return;
        }
        ReentrantLock reentrantLock = this.f93334b.f93323h;
        com.nostra13.universalimageloader.utils.d.a("Start display image task [%s]", this.f93342j);
        if (reentrantLock.isLocked()) {
            com.nostra13.universalimageloader.utils.d.a("Image already is loading. Waiting... [%s]", this.f93342j);
        }
        reentrantLock.lock();
        try {
            try {
                d();
                Bitmap bitmapW = this.f93336d.f93268n.get(this.f93342j);
                if (bitmapW == null || bitmapW.isRecycled()) {
                    bitmapW = w();
                    if (bitmapW == null) {
                        reentrantLock.unlock();
                        return;
                    }
                    d();
                    c();
                    if (this.f93345m.M()) {
                        com.nostra13.universalimageloader.utils.d.a("PreProcess image before caching in memory [%s]", this.f93342j);
                        bitmapW = this.f93345m.E().a(bitmapW);
                        if (bitmapW == null) {
                            com.nostra13.universalimageloader.utils.d.c("Pre-processor returned null [%s]", this.f93342j);
                        }
                    }
                    if (bitmapW != null && this.f93345m.F()) {
                        com.nostra13.universalimageloader.utils.d.a("Cache image in memory [%s]", this.f93342j);
                        this.f93336d.f93268n.a(this.f93342j, bitmapW);
                    }
                } else {
                    this.f93349q = com.nostra13.universalimageloader.core.assist.f.MEMORY_CACHE;
                    com.nostra13.universalimageloader.utils.d.a("...Get cached bitmap from memory after waiting. [%s]", this.f93342j);
                }
                if (bitmapW != null && this.f93345m.L()) {
                    com.nostra13.universalimageloader.utils.d.a("PostProcess image before displaying [%s]", this.f93342j);
                    bitmapW = this.f93345m.D().a(bitmapW);
                    if (bitmapW == null) {
                        com.nostra13.universalimageloader.utils.d.c("Post-processor returned null [%s]", this.f93342j);
                    }
                }
                d();
                c();
                reentrantLock.unlock();
                t(new com.nostra13.universalimageloader.core.b(bitmapW, this.f93334b, this.f93333a, this.f93349q), this.f93348p, this.f93335c, this.f93333a);
            } catch (d unused) {
                j();
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}