package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.a1;
import java.io.IOException;

/* JADX INFO: compiled from: TrueHdSampleRechunker.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55235a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f55238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55241g;

    public void a(a1 a1Var, @androidx.annotation.q0 a1.a aVar) {
        if (this.f55237c > 0) {
            a1Var.g(this.f55238d, this.f55239e, this.f55240f, this.f55241g, aVar);
            this.f55237c = 0;
        }
    }

    public void b() {
        this.f55236b = false;
        this.f55237c = 0;
    }

    public void c(a1 a1Var, long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
        com.google.common.base.j0.h0(this.f55241g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f55236b) {
            int i13 = this.f55237c;
            int i14 = i13 + 1;
            this.f55237c = i14;
            if (i13 == 0) {
                this.f55238d = j10;
                this.f55239e = i10;
                this.f55240f = 0;
            }
            this.f55240f += i11;
            this.f55241g = i12;
            if (i14 >= 16) {
                a(a1Var, aVar);
            }
        }
    }

    public void d(t tVar) throws IOException {
        if (this.f55236b) {
            return;
        }
        tVar.j(this.f55235a, 0, 10);
        tVar.o();
        if (b.j(this.f55235a) == 0) {
            return;
        }
        this.f55236b = true;
    }
}