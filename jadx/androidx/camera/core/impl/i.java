package androidx.camera.core.impl;

import androidx.camera.core.impl.k1;

/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_VideoProfileProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends k1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f4536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f4539m;

    i(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f4530d = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f4531e = str;
        this.f4532f = i11;
        this.f4533g = i12;
        this.f4534h = i13;
        this.f4535i = i14;
        this.f4536j = i15;
        this.f4537k = i16;
        this.f4538l = i17;
        this.f4539m = i18;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int b() {
        return this.f4537k;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int c() {
        return this.f4532f;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int d() {
        return this.f4538l;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int e() {
        return this.f4530d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k1.c)) {
            return false;
        }
        k1.c cVar = (k1.c) obj;
        return this.f4530d == cVar.e() && this.f4531e.equals(cVar.i()) && this.f4532f == cVar.c() && this.f4533g == cVar.f() && this.f4534h == cVar.k() && this.f4535i == cVar.h() && this.f4536j == cVar.j() && this.f4537k == cVar.b() && this.f4538l == cVar.d() && this.f4539m == cVar.g();
    }

    @Override // androidx.camera.core.impl.k1.c
    public int f() {
        return this.f4533g;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int g() {
        return this.f4539m;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int h() {
        return this.f4535i;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f4530d ^ 1000003) * 1000003) ^ this.f4531e.hashCode()) * 1000003) ^ this.f4532f) * 1000003) ^ this.f4533g) * 1000003) ^ this.f4534h) * 1000003) ^ this.f4535i) * 1000003) ^ this.f4536j) * 1000003) ^ this.f4537k) * 1000003) ^ this.f4538l) * 1000003) ^ this.f4539m;
    }

    @Override // androidx.camera.core.impl.k1.c
    @androidx.annotation.o0
    public String i() {
        return this.f4531e;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int j() {
        return this.f4536j;
    }

    @Override // androidx.camera.core.impl.k1.c
    public int k() {
        return this.f4534h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VideoProfileProxy{codec=");
        sb2.append(this.f4530d);
        sb2.append(", mediaType=");
        sb2.append(this.f4531e);
        sb2.append(", bitrate=");
        sb2.append(this.f4532f);
        sb2.append(", frameRate=");
        sb2.append(this.f4533g);
        sb2.append(", width=");
        sb2.append(this.f4534h);
        sb2.append(", height=");
        sb2.append(this.f4535i);
        sb2.append(", profile=");
        sb2.append(this.f4536j);
        sb2.append(", bitDepth=");
        sb2.append(this.f4537k);
        sb2.append(", chromaSubsampling=");
        sb2.append(this.f4538l);
        sb2.append(", hdrFormat=");
        return android.support.v4.media.b.a(sb2, this.f4539m, "}");
    }
}