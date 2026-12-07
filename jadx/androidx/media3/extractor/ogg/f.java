package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.v;
import com.google.common.base.j0;
import java.io.IOException;

/* JADX INFO: compiled from: OggPageHeader.java */
/* JADX INFO: loaded from: classes3.dex */
final class f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f56397l = 27;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f56398m = 255;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f56399n = 65025;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f56400o = 65307;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56401p = 1332176723;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56402q = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f56405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f56406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f56407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f56408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f56410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f56411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f56412j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s0 f56413k = new s0(255);

    f() {
    }

    public boolean a(t tVar, boolean z10) throws IOException {
        b();
        this.f56413k.f0(27);
        if (!v.c(tVar, this.f56413k.f(), 0, 27, z10) || this.f56413k.W() != 1332176723) {
            return false;
        }
        int iU = this.f56413k.U();
        this.f56403a = iU;
        if (iU != 0) {
            if (z10) {
                return false;
            }
            throw ParserException.f("unsupported bit stream revision");
        }
        this.f56404b = this.f56413k.U();
        this.f56405c = this.f56413k.H();
        this.f56406d = this.f56413k.J();
        this.f56407e = this.f56413k.J();
        this.f56408f = this.f56413k.J();
        int iU2 = this.f56413k.U();
        this.f56409g = iU2;
        this.f56410h = iU2 + 27;
        this.f56413k.f0(iU2);
        if (!v.c(tVar, this.f56413k.f(), 0, this.f56409g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f56409g; i10++) {
            this.f56412j[i10] = this.f56413k.U();
            this.f56411i += this.f56412j[i10];
        }
        return true;
    }

    public void b() {
        this.f56403a = 0;
        this.f56404b = 0;
        this.f56405c = 0L;
        this.f56406d = 0L;
        this.f56407e = 0L;
        this.f56408f = 0L;
        this.f56409g = 0;
        this.f56410h = 0;
        this.f56411i = 0;
    }

    public boolean c(t tVar) throws IOException {
        return d(tVar, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.c(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(t tVar, long j10) throws IOException {
        j0.d(tVar.getPosition() == tVar.p());
        this.f56413k.f0(4);
        while (true) {
            if ((j10 != -1 && tVar.getPosition() + 4 >= j10) || !v.c(tVar, this.f56413k.f(), 0, 4, true)) {
                break;
            }
            this.f56413k.j0(0);
            if (this.f56413k.W() == 1332176723) {
                tVar.o();
                return true;
            }
            tVar.r(1);
        }
    }
}