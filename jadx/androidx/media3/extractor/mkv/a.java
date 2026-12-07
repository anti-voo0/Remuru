package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.extractor.t;
import java.io.IOException;
import java.util.ArrayDeque;
import xc.m;

/* JADX INFO: compiled from: DefaultEbmlReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class a implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55752h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f55753i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55754j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55755k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f55756l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f55757m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f55758n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55759o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55760a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f55761b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f55762c = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.media3.extractor.mkv.b f55763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f55766g;

    /* JADX INFO: compiled from: DefaultEbmlReader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f55767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f55768b;

        private b(int i10, long j10) {
            this.f55767a = i10;
            this.f55768b = j10;
        }
    }

    @m({"processor"})
    private long c(t tVar) throws IOException {
        tVar.o();
        while (true) {
            tVar.j(this.f55760a, 0, 4);
            int iC = h.c(this.f55760a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) h.a(this.f55760a, iC, false);
                if (this.f55763d.h(iA)) {
                    tVar.r(iC);
                    return iA;
                }
            }
            tVar.r(1);
        }
    }

    private double d(t tVar, int i10) throws IOException {
        return i10 == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(e(tVar, i10));
    }

    private long e(t tVar, int i10) throws IOException {
        tVar.readFully(this.f55760a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f55760a[i11] & 255));
        }
        return j10;
    }

    private static String f(t tVar, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        tVar.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // androidx.media3.extractor.mkv.c
    public boolean a(t tVar) throws IOException {
        this.f55763d.getClass();
        while (true) {
            b bVarPeek = this.f55761b.peek();
            if (bVarPeek != null && tVar.getPosition() >= bVarPeek.f55768b) {
                this.f55763d.a(this.f55761b.pop().f55767a);
                return true;
            }
            if (this.f55764e == 0) {
                long jD = this.f55762c.d(tVar, true, false, 4);
                if (jD == -2) {
                    jD = c(tVar);
                }
                if (jD == -1) {
                    return false;
                }
                this.f55765f = (int) jD;
                this.f55764e = 1;
            }
            if (this.f55764e == 1) {
                this.f55766g = this.f55762c.d(tVar, false, true, 8);
                this.f55764e = 2;
            }
            int iG = this.f55763d.g(this.f55765f);
            if (iG != 0) {
                if (iG == 1) {
                    long position = tVar.getPosition();
                    this.f55761b.push(new b(this.f55765f, this.f55766g + position));
                    this.f55763d.f(this.f55765f, position, this.f55766g);
                    this.f55764e = 0;
                    return true;
                }
                if (iG == 2) {
                    long j10 = this.f55766g;
                    if (j10 <= 8) {
                        this.f55763d.d(this.f55765f, e(tVar, (int) j10));
                        this.f55764e = 0;
                        return true;
                    }
                    throw ParserException.a("Invalid integer size: " + this.f55766g, null);
                }
                if (iG == 3) {
                    long j11 = this.f55766g;
                    if (j11 <= 2147483647L) {
                        this.f55763d.e(this.f55765f, f(tVar, (int) j11));
                        this.f55764e = 0;
                        return true;
                    }
                    throw ParserException.a("String element size: " + this.f55766g, null);
                }
                if (iG == 4) {
                    this.f55763d.c(this.f55765f, (int) this.f55766g, tVar);
                    this.f55764e = 0;
                    return true;
                }
                if (iG != 5) {
                    throw ParserException.a("Invalid element type " + iG, null);
                }
                long j12 = this.f55766g;
                if (j12 == 4 || j12 == 8) {
                    this.f55763d.b(this.f55765f, d(tVar, (int) j12));
                    this.f55764e = 0;
                    return true;
                }
                throw ParserException.a("Invalid float size: " + this.f55766g, null);
            }
            tVar.r((int) this.f55766g);
            this.f55764e = 0;
        }
    }

    @Override // androidx.media3.extractor.mkv.c
    public void b(androidx.media3.extractor.mkv.b bVar) {
        this.f55763d = bVar;
    }

    @Override // androidx.media3.extractor.mkv.c
    public void reset() {
        this.f55764e = 0;
        this.f55761b.clear();
        this.f55762c.e();
    }
}