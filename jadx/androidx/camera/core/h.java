package androidx.camera.core;

import androidx.camera.core.e2;

/* JADX INFO: compiled from: AutoValue_ImageReaderFormatRecommender_FormatCombo.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends e2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4200b;

    h(int i10, int i11) {
        this.f4199a = i10;
        this.f4200b = i11;
    }

    @Override // androidx.camera.core.e2.a
    int b() {
        return this.f4200b;
    }

    @Override // androidx.camera.core.e2.a
    int c() {
        return this.f4199a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e2.a)) {
            return false;
        }
        e2.a aVar = (e2.a) obj;
        return this.f4199a == aVar.c() && this.f4200b == aVar.b();
    }

    public int hashCode() {
        return ((this.f4199a ^ 1000003) * 1000003) ^ this.f4200b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FormatCombo{imageCaptureFormat=");
        sb2.append(this.f4199a);
        sb2.append(", imageAnalysisFormat=");
        return android.support.v4.media.b.a(sb2, this.f4200b, "}");
    }
}