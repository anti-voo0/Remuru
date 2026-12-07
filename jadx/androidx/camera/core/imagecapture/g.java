package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.imagecapture.z0;

/* JADX INFO: compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageCaptureException f4291b;

    g(int i10, ImageCaptureException imageCaptureException) {
        this.f4290a = i10;
        if (imageCaptureException == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f4291b = imageCaptureException;
    }

    @Override // androidx.camera.core.imagecapture.z0.b
    @androidx.annotation.o0
    ImageCaptureException a() {
        return this.f4291b;
    }

    @Override // androidx.camera.core.imagecapture.z0.b
    int b() {
        return this.f4290a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z0.b)) {
            return false;
        }
        z0.b bVar = (z0.b) obj;
        return this.f4290a == bVar.b() && this.f4291b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.f4290a ^ 1000003) * 1000003) ^ this.f4291b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f4290a + ", imageCaptureException=" + this.f4291b + "}";
    }
}