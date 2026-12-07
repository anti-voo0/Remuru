package androidx.camera.core.impl;

import androidx.camera.core.impl.k1;

/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_AudioProfileProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends k1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4520g;

    g(int i10, String str, int i11, int i12, int i13, int i14) {
        this.f4515b = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f4516c = str;
        this.f4517d = i11;
        this.f4518e = i12;
        this.f4519f = i13;
        this.f4520g = i14;
    }

    @Override // androidx.camera.core.impl.k1.a
    public int b() {
        return this.f4517d;
    }

    @Override // androidx.camera.core.impl.k1.a
    public int c() {
        return this.f4519f;
    }

    @Override // androidx.camera.core.impl.k1.a
    public int d() {
        return this.f4515b;
    }

    @Override // androidx.camera.core.impl.k1.a
    @androidx.annotation.o0
    public String e() {
        return this.f4516c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k1.a)) {
            return false;
        }
        k1.a aVar = (k1.a) obj;
        return this.f4515b == aVar.d() && this.f4516c.equals(aVar.e()) && this.f4517d == aVar.b() && this.f4518e == aVar.g() && this.f4519f == aVar.c() && this.f4520g == aVar.f();
    }

    @Override // androidx.camera.core.impl.k1.a
    public int f() {
        return this.f4520g;
    }

    @Override // androidx.camera.core.impl.k1.a
    public int g() {
        return this.f4518e;
    }

    public int hashCode() {
        return ((((((((((this.f4515b ^ 1000003) * 1000003) ^ this.f4516c.hashCode()) * 1000003) ^ this.f4517d) * 1000003) ^ this.f4518e) * 1000003) ^ this.f4519f) * 1000003) ^ this.f4520g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioProfileProxy{codec=");
        sb2.append(this.f4515b);
        sb2.append(", mediaType=");
        sb2.append(this.f4516c);
        sb2.append(", bitrate=");
        sb2.append(this.f4517d);
        sb2.append(", sampleRate=");
        sb2.append(this.f4518e);
        sb2.append(", channels=");
        sb2.append(this.f4519f);
        sb2.append(", profile=");
        return android.support.v4.media.b.a(sb2, this.f4520g, "}");
    }
}