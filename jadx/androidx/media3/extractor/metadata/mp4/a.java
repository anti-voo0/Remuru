package androidx.media3.extractor.metadata.mp4;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.primitives.n;

/* JADX INFO: compiled from: MotionPhotoMetadata.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@Deprecated
public class a implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f55696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f55697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f55698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f55699e;

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f55695a = j10;
        this.f55696b = j11;
        this.f55697c = j12;
        this.f55698d = j13;
        this.f55699e = j14;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f55695a == aVar.f55695a && this.f55696b == aVar.f55696b && this.f55697c == aVar.f55697c && this.f55698d == aVar.f55698d && this.f55699e == aVar.f55699e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return n.l(this.f55699e) + ((n.l(this.f55698d) + ((n.l(this.f55697c) + ((n.l(this.f55696b) + ((n.l(this.f55695a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f55695a + ", photoSize=" + this.f55696b + ", photoPresentationTimestampUs=" + this.f55697c + ", videoStartPosition=" + this.f55698d + ", videoSize=" + this.f55699e;
    }
}