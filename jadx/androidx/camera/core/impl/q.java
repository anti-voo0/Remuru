package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: classes.dex */
final class q extends i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f4613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Size> f4614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f4615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size> f4616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f4617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, Size> f4618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Size> f4619g;

    q(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f4613a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f4614b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f4615c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f4616d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f4617e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f4618f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f4619g = map4;
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Size b() {
        return this.f4613a;
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Map<Integer, Size> d() {
        return this.f4618f;
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Size e() {
        return this.f4615c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return this.f4613a.equals(i3Var.b()) && this.f4614b.equals(i3Var.j()) && this.f4615c.equals(i3Var.e()) && this.f4616d.equals(i3Var.h()) && this.f4617e.equals(i3Var.f()) && this.f4618f.equals(i3Var.d()) && this.f4619g.equals(i3Var.l());
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Size f() {
        return this.f4617e;
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Map<Integer, Size> h() {
        return this.f4616d;
    }

    public int hashCode() {
        return ((((((((((((this.f4613a.hashCode() ^ 1000003) * 1000003) ^ this.f4614b.hashCode()) * 1000003) ^ this.f4615c.hashCode()) * 1000003) ^ this.f4616d.hashCode()) * 1000003) ^ this.f4617e.hashCode()) * 1000003) ^ this.f4618f.hashCode()) * 1000003) ^ this.f4619g.hashCode();
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Map<Integer, Size> j() {
        return this.f4614b;
    }

    @Override // androidx.camera.core.impl.i3
    @androidx.annotation.o0
    public Map<Integer, Size> l() {
        return this.f4619g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f4613a + ", s720pSizeMap=" + this.f4614b + ", previewSize=" + this.f4615c + ", s1440pSizeMap=" + this.f4616d + ", recordSize=" + this.f4617e + ", maximumSizeMap=" + this.f4618f + ", ultraMaximumSizeMap=" + this.f4619g + "}";
    }
}