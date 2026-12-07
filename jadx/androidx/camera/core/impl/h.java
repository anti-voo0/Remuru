package androidx.camera.core.impl;

import androidx.camera.core.impl.k1;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_EncoderProfilesProxy_ImmutableEncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends k1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<k1.a> f4527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<k1.c> f4528e;

    h(int i10, int i11, List<k1.a> list, List<k1.c> list2) {
        this.f4525b = i10;
        this.f4526c = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f4527d = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f4528e = list2;
    }

    @Override // androidx.camera.core.impl.k1
    public int b() {
        return this.f4526c;
    }

    @Override // androidx.camera.core.impl.k1
    @androidx.annotation.o0
    public List<k1.a> c() {
        return this.f4527d;
    }

    @Override // androidx.camera.core.impl.k1
    public int d() {
        return this.f4525b;
    }

    @Override // androidx.camera.core.impl.k1
    @androidx.annotation.o0
    public List<k1.c> e() {
        return this.f4528e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k1.b)) {
            return false;
        }
        k1.b bVar = (k1.b) obj;
        return this.f4525b == bVar.d() && this.f4526c == bVar.b() && this.f4527d.equals(bVar.c()) && this.f4528e.equals(bVar.e());
    }

    public int hashCode() {
        return ((((((this.f4525b ^ 1000003) * 1000003) ^ this.f4526c) * 1000003) ^ this.f4527d.hashCode()) * 1000003) ^ this.f4528e.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImmutableEncoderProfilesProxy{defaultDurationSeconds=");
        sb2.append(this.f4525b);
        sb2.append(", recommendedFileFormat=");
        sb2.append(this.f4526c);
        sb2.append(", audioProfiles=");
        sb2.append(this.f4527d);
        sb2.append(", videoProfiles=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f4528e, "}");
    }
}