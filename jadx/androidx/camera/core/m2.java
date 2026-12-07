package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.z0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class m2 implements androidx.camera.core.impl.w1, z0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f5165n = "MetadataImageReader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.camera.core.impl.r f5167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f5168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w1.a f5169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f5170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final androidx.camera.core.impl.w1 f5171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    w1.a f5172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private Executor f5173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final LongSparseArray<y1> f5174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final LongSparseArray<c2> f5175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f5176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final List<c2> f5177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final List<c2> f5178m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    class a extends androidx.camera.core.impl.r {
        a() {
        }

        @Override // androidx.camera.core.impl.r
        public void b(int i10, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
            m2.this.q(vVar);
        }
    }

    public m2(int i10, int i11, int i12, int i13) {
        this(j(i10, i11, i12, i13));
    }

    public static /* synthetic */ void h(m2 m2Var, w1.a aVar) {
        m2Var.getClass();
        aVar.a(m2Var);
    }

    public static /* synthetic */ void i(m2 m2Var, androidx.camera.core.impl.w1 w1Var) {
        synchronized (m2Var.f5166a) {
            m2Var.f5168c++;
        }
        m2Var.n(w1Var);
    }

    private static androidx.camera.core.impl.w1 j(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void k(c2 c2Var) {
        synchronized (this.f5166a) {
            try {
                int iIndexOf = this.f5177l.indexOf(c2Var);
                if (iIndexOf >= 0) {
                    this.f5177l.remove(iIndexOf);
                    int i10 = this.f5176k;
                    if (iIndexOf <= i10) {
                        this.f5176k = i10 - 1;
                    }
                }
                this.f5178m.remove(c2Var);
                if (this.f5168c > 0) {
                    n(this.f5171f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l(d3 d3Var) {
        final w1.a aVar;
        Executor executor;
        synchronized (this.f5166a) {
            try {
                if (this.f5177l.size() < b()) {
                    d3Var.a(this);
                    this.f5177l.add(d3Var);
                    aVar = this.f5172g;
                    executor = this.f5173h;
                } else {
                    j2.a("TAG", "Maximum image number reached.");
                    d3Var.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.l2
                    @Override // java.lang.Runnable
                    public final void run() {
                        m2.h(this.f5132a, aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    private void o() {
        synchronized (this.f5166a) {
            try {
                for (int size = this.f5174i.size() - 1; size >= 0; size--) {
                    y1 y1VarValueAt = this.f5174i.valueAt(size);
                    long jD = y1VarValueAt.d();
                    c2 c2Var = this.f5175j.get(jD);
                    if (c2Var != null) {
                        this.f5175j.remove(jD);
                        this.f5174i.removeAt(size);
                        l(new d3(c2Var, null, y1VarValueAt));
                    }
                }
                p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        synchronized (this.f5166a) {
            try {
                if (this.f5175j.size() != 0 && this.f5174i.size() != 0) {
                    long jKeyAt = this.f5175j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f5174i.keyAt(0);
                    androidx.core.util.t.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f5175j.size() - 1; size >= 0; size--) {
                            if (this.f5175j.keyAt(size) < jKeyAt2) {
                                this.f5175j.valueAt(size).close();
                                this.f5175j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f5174i.size() - 1; size2 >= 0; size2--) {
                            if (this.f5174i.keyAt(size2) < jKeyAt) {
                                this.f5174i.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.w1
    public int a() {
        int iA;
        synchronized (this.f5166a) {
            iA = this.f5171f.a();
        }
        return iA;
    }

    @Override // androidx.camera.core.impl.w1
    public int b() {
        int iB;
        synchronized (this.f5166a) {
            iB = this.f5171f.b();
        }
        return iB;
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 c() {
        synchronized (this.f5166a) {
            try {
                if (this.f5177l.isEmpty()) {
                    return null;
                }
                if (this.f5176k >= this.f5177l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<c2> list = this.f5177l;
                int i10 = this.f5176k;
                this.f5176k = i10 + 1;
                c2 c2Var = list.get(i10);
                this.f5178m.add(c2Var);
                return c2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void close() {
        synchronized (this.f5166a) {
            try {
                if (this.f5170e) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f5177l);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((c2) obj).close();
                }
                this.f5177l.clear();
                this.f5171f.close();
                this.f5170e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.z0.a
    public void d(@androidx.annotation.o0 c2 c2Var) {
        synchronized (this.f5166a) {
            k(c2Var);
        }
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 e() {
        synchronized (this.f5166a) {
            try {
                if (this.f5177l.isEmpty()) {
                    return null;
                }
                if (this.f5176k >= this.f5177l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                for (int i11 = 0; i11 < this.f5177l.size() - 1; i11++) {
                    if (!this.f5178m.contains(this.f5177l.get(i11))) {
                        arrayList.add(this.f5177l.get(i11));
                    }
                }
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((c2) obj).close();
                }
                int size2 = this.f5177l.size();
                List<c2> list = this.f5177l;
                this.f5176k = size2;
                c2 c2Var = list.get(size2 - 1);
                this.f5178m.add(c2Var);
                return c2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void f() {
        synchronized (this.f5166a) {
            this.f5171f.f();
            this.f5172g = null;
            this.f5173h = null;
            this.f5168c = 0;
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void g(@androidx.annotation.o0 w1.a aVar, @androidx.annotation.o0 Executor executor) {
        synchronized (this.f5166a) {
            aVar.getClass();
            this.f5172g = aVar;
            executor.getClass();
            this.f5173h = executor;
            this.f5171f.g(this.f5169d, executor);
        }
    }

    @Override // androidx.camera.core.impl.w1
    public int getHeight() {
        int height;
        synchronized (this.f5166a) {
            height = this.f5171f.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f5166a) {
            surface = this.f5171f.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.w1
    public int getWidth() {
        int width;
        synchronized (this.f5166a) {
            width = this.f5171f.getWidth();
        }
        return width;
    }

    @androidx.annotation.o0
    public androidx.camera.core.impl.r m() {
        return this.f5167b;
    }

    void n(androidx.camera.core.impl.w1 w1Var) {
        c2 c2VarC;
        synchronized (this.f5166a) {
            try {
                if (this.f5170e) {
                    return;
                }
                int size = this.f5175j.size() + this.f5177l.size();
                if (size >= w1Var.b()) {
                    j2.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        c2VarC = w1Var.c();
                        if (c2VarC != null) {
                            this.f5168c--;
                            size++;
                            this.f5175j.put(c2VarC.l2().d(), c2VarC);
                            o();
                        }
                    } catch (IllegalStateException e10) {
                        j2.b("MetadataImageReader", "Failed to acquire next image.", e10);
                        c2VarC = null;
                    }
                    if (c2VarC == null || this.f5168c <= 0) {
                        break;
                    }
                } while (size < w1Var.b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void q(androidx.camera.core.impl.v vVar) {
        synchronized (this.f5166a) {
            try {
                if (this.f5170e) {
                    return;
                }
                this.f5174i.put(vVar.d(), new androidx.camera.core.internal.d(vVar));
                o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    m2(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var) {
        this.f5166a = new Object();
        this.f5167b = new a();
        this.f5168c = 0;
        this.f5169d = new w1.a() { // from class: androidx.camera.core.k2
            @Override // androidx.camera.core.impl.w1.a
            public final void a(androidx.camera.core.impl.w1 w1Var2) {
                m2.i(this.f5118a, w1Var2);
            }
        };
        this.f5170e = false;
        this.f5174i = new LongSparseArray<>();
        this.f5175j = new LongSparseArray<>();
        this.f5178m = new ArrayList();
        this.f5171f = w1Var;
        this.f5176k = 0;
        this.f5177l = new ArrayList(b());
    }
}