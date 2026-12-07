package androidx.camera.core;

import java.util.Objects;

/* JADX INFO: compiled from: ImageCaptureLatencyEstimate.java */
/* JADX INFO: loaded from: classes.dex */
public class x1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f5764d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f5765e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public static final x1 f5766f = new x1(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f5767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5769c;

    public x1(long j10, long j11) {
        this.f5767a = j10;
        this.f5768b = j11;
        this.f5769c = a(j10, j11);
    }

    private long a(long j10, long j11) {
        if (j10 == -1 || j11 == -1) {
            return -1L;
        }
        return j10 + j11;
    }

    public long b() {
        return this.f5767a;
    }

    public long c() {
        return this.f5768b;
    }

    public long d() {
        return this.f5769c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.f5767a == x1Var.b() && this.f5768b == x1Var.c() && this.f5769c == x1Var.d();
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f5767a), Long.valueOf(this.f5768b), Long.valueOf(this.f5769c));
    }

    @androidx.annotation.o0
    public String toString() {
        return "captureLatencyMillis=" + this.f5767a + ", processingLatencyMillis=" + this.f5768b + ", totalCaptureLatencyMillis=" + this.f5769c;
    }
}