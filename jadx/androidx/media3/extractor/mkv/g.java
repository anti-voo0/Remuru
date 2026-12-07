package androidx.media3.extractor.mkv;

import androidx.media3.common.util.s0;
import androidx.media3.extractor.t;
import java.io.IOException;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: classes3.dex */
final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f55944c = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55945d = 440786851;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f55946a = new s0(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55947b;

    private long a(t tVar) throws IOException {
        int i10 = 0;
        tVar.j(this.f55946a.f(), 0, 1);
        int i11 = this.f55946a.f()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        tVar.j(this.f55946a.f(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f55946a.f()[i10] & 255) + (i14 << 8);
        }
        this.f55947b = i13 + 1 + this.f55947b;
        return i14;
    }

    public boolean b(t tVar) throws IOException {
        long length = tVar.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        tVar.j(this.f55946a.f(), 0, 4);
        long jW = this.f55946a.W();
        this.f55947b = 4;
        while (jW != 440786851) {
            int i11 = this.f55947b + 1;
            this.f55947b = i11;
            if (i11 == i10) {
                return false;
            }
            tVar.j(this.f55946a.f(), 0, 1);
            jW = ((jW << 8) & (-256)) | ((long) (this.f55946a.f()[0] & 255));
        }
        long jA = a(tVar);
        long j11 = this.f55947b;
        if (jA != Long.MIN_VALUE && (length == -1 || j11 + jA < length)) {
            while (true) {
                int i12 = this.f55947b;
                long j12 = j11 + jA;
                if (i12 < j12) {
                    if (a(tVar) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(tVar);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        break;
                    }
                    if (jA2 != 0) {
                        int i13 = (int) jA2;
                        tVar.q(i13);
                        this.f55947b += i13;
                    }
                } else if (i12 == j12) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}