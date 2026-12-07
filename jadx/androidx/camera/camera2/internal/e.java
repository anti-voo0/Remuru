package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.camera2.internal.x0;
import androidx.camera.core.impl.t3;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends x0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f3478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.core.impl.z2 f3479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.core.impl.s3<?> f3480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f3481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.camera.core.impl.f3 f3482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<t3.b> f3483g;

    e(String str, Class<?> cls, androidx.camera.core.impl.z2 z2Var, androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.q0 Size size, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f3477a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f3478b = cls;
        if (z2Var == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f3479c = z2Var;
        if (s3Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f3480d = s3Var;
        this.f3481e = size;
        this.f3482f = f3Var;
        this.f3483g = list;
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.q0
    List<t3.b> c() {
        return this.f3483g;
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.o0
    androidx.camera.core.impl.z2 d() {
        return this.f3479c;
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.q0
    androidx.camera.core.impl.f3 e() {
        return this.f3482f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0.k)) {
            return false;
        }
        x0.k kVar = (x0.k) obj;
        if (!this.f3477a.equals(kVar.h()) || !this.f3478b.equals(kVar.i()) || !this.f3479c.equals(kVar.d()) || !this.f3480d.equals(kVar.g())) {
            return false;
        }
        Size size = this.f3481e;
        if (size == null) {
            if (kVar.f() != null) {
                return false;
            }
        } else if (!size.equals(kVar.f())) {
            return false;
        }
        androidx.camera.core.impl.f3 f3Var = this.f3482f;
        if (f3Var == null) {
            if (kVar.e() != null) {
                return false;
            }
        } else if (!f3Var.equals(kVar.e())) {
            return false;
        }
        List<t3.b> list = this.f3483g;
        return list == null ? kVar.c() == null : list.equals(kVar.c());
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.q0
    Size f() {
        return this.f3481e;
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.o0
    androidx.camera.core.impl.s3<?> g() {
        return this.f3480d;
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.o0
    String h() {
        return this.f3477a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f3477a.hashCode() ^ 1000003) * 1000003) ^ this.f3478b.hashCode()) * 1000003) ^ this.f3479c.hashCode()) * 1000003) ^ this.f3480d.hashCode()) * 1000003;
        Size size = this.f3481e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        androidx.camera.core.impl.f3 f3Var = this.f3482f;
        int iHashCode3 = (iHashCode2 ^ (f3Var == null ? 0 : f3Var.hashCode())) * 1000003;
        List<t3.b> list = this.f3483g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // androidx.camera.camera2.internal.x0.k
    @androidx.annotation.o0
    Class<?> i() {
        return this.f3478b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UseCaseInfo{useCaseId=");
        sb2.append(this.f3477a);
        sb2.append(", useCaseType=");
        sb2.append(this.f3478b);
        sb2.append(", sessionConfig=");
        sb2.append(this.f3479c);
        sb2.append(", useCaseConfig=");
        sb2.append(this.f3480d);
        sb2.append(", surfaceResolution=");
        sb2.append(this.f3481e);
        sb2.append(", streamSpec=");
        sb2.append(this.f3482f);
        sb2.append(", captureTypes=");
        return d.a(sb2, this.f3483g, "}");
    }
}