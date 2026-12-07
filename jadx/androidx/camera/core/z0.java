package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.c1;
import androidx.camera.core.c2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public abstract class z0 implements c2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final c2 f5782b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5781a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final Set<a> f5783c = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void d(@androidx.annotation.o0 c2 c2Var);
    }

    protected z0(@androidx.annotation.o0 c2 c2Var) {
        this.f5782b = c2Var;
    }

    public void a(@androidx.annotation.o0 a aVar) {
        synchronized (this.f5781a) {
            this.f5783c.add(aVar);
        }
    }

    protected void b() {
        HashSet hashSet;
        synchronized (this.f5781a) {
            hashSet = new HashSet(this.f5783c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).d(this);
        }
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public Rect b4() {
        return this.f5782b.b4();
    }

    @Override // androidx.camera.core.c2, java.lang.AutoCloseable
    public void close() {
        this.f5782b.close();
        b();
    }

    @Override // androidx.camera.core.c2
    public int getFormat() {
        return this.f5782b.getFormat();
    }

    @Override // androidx.camera.core.c2
    public int getHeight() {
        return this.f5782b.getHeight();
    }

    @Override // androidx.camera.core.c2
    public int getWidth() {
        return this.f5782b.getWidth();
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.q0
    @o0
    public Image i0() {
        return this.f5782b.i0();
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public y1 l2() {
        return this.f5782b.l2();
    }

    @Override // androidx.camera.core.c2
    public void r3(@androidx.annotation.q0 Rect rect) {
        this.f5782b.r3(rect);
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public c2.a[] w1() {
        return this.f5782b.w1();
    }
}