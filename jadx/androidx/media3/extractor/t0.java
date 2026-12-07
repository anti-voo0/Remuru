package androidx.media3.extractor;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: SeekPoint.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0 f56490c = new t0(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f56491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56492b;

    public t0(long j10, long j11) {
        this.f56491a = j10;
        this.f56492b = j11;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t0.class == obj.getClass()) {
            t0 t0Var = (t0) obj;
            if (this.f56491a == t0Var.f56491a && this.f56492b == t0Var.f56492b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f56491a) * 31) + ((int) this.f56492b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.f56491a);
        sb2.append(", position=");
        return android.support.v4.media.session.b.a(sb2, this.f56492b, "]");
    }
}