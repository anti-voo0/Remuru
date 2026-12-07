package androidx.camera.core.imagecapture;

import androidx.camera.core.imagecapture.p0;

/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends p0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.processing.t<p0.b> f4277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.core.processing.t<p0.b> f4278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4280d;

    e(androidx.camera.core.processing.t<p0.b> tVar, androidx.camera.core.processing.t<p0.b> tVar2, int i10, int i11) {
        if (tVar == null) {
            throw new NullPointerException("Null edge");
        }
        this.f4277a = tVar;
        if (tVar2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f4278b = tVar2;
        this.f4279c = i10;
        this.f4280d = i11;
    }

    @Override // androidx.camera.core.imagecapture.p0.a
    androidx.camera.core.processing.t<p0.b> a() {
        return this.f4277a;
    }

    @Override // androidx.camera.core.imagecapture.p0.a
    int b() {
        return this.f4279c;
    }

    @Override // androidx.camera.core.imagecapture.p0.a
    int c() {
        return this.f4280d;
    }

    @Override // androidx.camera.core.imagecapture.p0.a
    androidx.camera.core.processing.t<p0.b> d() {
        return this.f4278b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0.a)) {
            return false;
        }
        p0.a aVar = (p0.a) obj;
        return this.f4277a.equals(aVar.a()) && this.f4278b.equals(aVar.d()) && this.f4279c == aVar.b() && this.f4280d == aVar.c();
    }

    public int hashCode() {
        return ((((((this.f4277a.hashCode() ^ 1000003) * 1000003) ^ this.f4278b.hashCode()) * 1000003) ^ this.f4279c) * 1000003) ^ this.f4280d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("In{edge=");
        sb2.append(this.f4277a);
        sb2.append(", postviewEdge=");
        sb2.append(this.f4278b);
        sb2.append(", inputFormat=");
        sb2.append(this.f4279c);
        sb2.append(", outputFormat=");
        return android.support.v4.media.b.a(sb2, this.f4280d, "}");
    }
}