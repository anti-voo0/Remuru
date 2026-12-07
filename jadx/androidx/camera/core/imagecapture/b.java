package androidx.camera.core.imagecapture;

import android.util.Size;
import androidx.camera.core.f2;
import androidx.camera.core.imagecapture.v;
import androidx.camera.core.imagecapture.z0;

/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends v.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f4252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f2 f4256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Size f4257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f4258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.camera.core.processing.t<q0> f4259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.camera.core.processing.t<z0.b> f4260l;

    b(Size size, int i10, int i11, boolean z10, @androidx.annotation.q0 f2 f2Var, @androidx.annotation.q0 Size size2, int i12, androidx.camera.core.processing.t<q0> tVar, androidx.camera.core.processing.t<z0.b> tVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f4252d = size;
        this.f4253e = i10;
        this.f4254f = i11;
        this.f4255g = z10;
        this.f4256h = f2Var;
        this.f4257i = size2;
        this.f4258j = i12;
        if (tVar == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f4259k = tVar;
        if (tVar2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f4260l = tVar2;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    @androidx.annotation.o0
    androidx.camera.core.processing.t<z0.b> b() {
        return this.f4260l;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    @androidx.annotation.q0
    f2 c() {
        return this.f4256h;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    int d() {
        return this.f4253e;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    int e() {
        return this.f4254f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.c)) {
            return false;
        }
        v.c cVar = (v.c) obj;
        if (!this.f4252d.equals(cVar.j()) || this.f4253e != cVar.d() || this.f4254f != cVar.e() || this.f4255g != cVar.l()) {
            return false;
        }
        f2 f2Var = this.f4256h;
        if (f2Var == null) {
            if (cVar.c() != null) {
                return false;
            }
        } else if (!f2Var.equals(cVar.c())) {
            return false;
        }
        Size size = this.f4257i;
        if (size == null) {
            if (cVar.g() != null) {
                return false;
            }
        } else if (!size.equals(cVar.g())) {
            return false;
        }
        return this.f4258j == cVar.f() && this.f4259k.equals(cVar.i()) && this.f4260l.equals(cVar.b());
    }

    @Override // androidx.camera.core.imagecapture.v.c
    int f() {
        return this.f4258j;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    @androidx.annotation.q0
    Size g() {
        return this.f4257i;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f4252d.hashCode() ^ 1000003) * 1000003) ^ this.f4253e) * 1000003) ^ this.f4254f) * 1000003) ^ (this.f4255g ? 1231 : 1237)) * 1000003;
        f2 f2Var = this.f4256h;
        int iHashCode2 = (iHashCode ^ (f2Var == null ? 0 : f2Var.hashCode())) * 1000003;
        Size size = this.f4257i;
        return ((((((iHashCode2 ^ (size != null ? size.hashCode() : 0)) * 1000003) ^ this.f4258j) * 1000003) ^ this.f4259k.hashCode()) * 1000003) ^ this.f4260l.hashCode();
    }

    @Override // androidx.camera.core.imagecapture.v.c
    @androidx.annotation.o0
    androidx.camera.core.processing.t<q0> i() {
        return this.f4259k;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    Size j() {
        return this.f4252d;
    }

    @Override // androidx.camera.core.imagecapture.v.c
    boolean l() {
        return this.f4255g;
    }

    public String toString() {
        return "In{size=" + this.f4252d + ", inputFormat=" + this.f4253e + ", outputFormat=" + this.f4254f + ", virtualCamera=" + this.f4255g + ", imageReaderProxyProvider=" + this.f4256h + ", postviewSize=" + this.f4257i + ", postviewImageFormat=" + this.f4258j + ", requestEdge=" + this.f4259k + ", errorEdge=" + this.f4260l + "}";
    }
}