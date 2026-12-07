package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.c1;

/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class d3 extends z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f4161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y1 f4162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private Rect f4163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4165h;

    d3(c2 c2Var, y1 y1Var) {
        this(c2Var, null, y1Var);
    }

    @Override // androidx.camera.core.z0, androidx.camera.core.c2
    @androidx.annotation.o0
    public Rect b4() {
        synchronized (this.f4161d) {
            try {
                if (this.f4163f == null) {
                    return new Rect(0, 0, this.f4164g, this.f4165h);
                }
                return new Rect(this.f4163f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.z0, androidx.camera.core.c2
    public int getHeight() {
        return this.f4165h;
    }

    @Override // androidx.camera.core.z0, androidx.camera.core.c2
    public int getWidth() {
        return this.f4164g;
    }

    @Override // androidx.camera.core.z0, androidx.camera.core.c2
    @androidx.annotation.o0
    public y1 l2() {
        return this.f4162e;
    }

    @Override // androidx.camera.core.z0, androidx.camera.core.c2
    public void r3(@androidx.annotation.q0 Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.f4164g, this.f4165h)) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f4161d) {
            this.f4163f = rect;
        }
    }

    public d3(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.q0 Size size, @androidx.annotation.o0 y1 y1Var) {
        super(c2Var);
        this.f4161d = new Object();
        if (size == null) {
            this.f4164g = this.f5782b.getWidth();
            this.f4165h = this.f5782b.getHeight();
        } else {
            this.f4164g = size.getWidth();
            this.f4165h = size.getHeight();
        }
        this.f4162e = y1Var;
    }
}