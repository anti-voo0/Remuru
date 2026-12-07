package androidx.media3.extractor.metadata;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.primitives.n;

/* JADX INFO: compiled from: ThumbnailMetadata.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55582a;

    public e(long j10) {
        this.f55582a = j10;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && this.f55582a == ((e) obj).f55582a;
    }

    public int hashCode() {
        return n.l(this.f55582a) + 527;
    }

    public String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.f55582a;
    }
}