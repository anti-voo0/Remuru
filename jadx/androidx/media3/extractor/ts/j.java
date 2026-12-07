package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.ts.m0;
import com.google.common.collect.k6;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class j implements m0.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f57329c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f57330d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f57331e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f57332f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f57333g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f57334h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f57335i = 64;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f57336j = 134;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<androidx.media3.common.m0> f57338b;

    /* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public j() {
        this(0);
    }

    private g0 c(m0.b bVar) {
        return new g0(e(bVar), "video/mp2t");
    }

    private p0 d(m0.b bVar) {
        return new p0(e(bVar), "video/mp2t");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    private List<androidx.media3.common.m0> e(m0.b bVar) {
        String str;
        int i10;
        if (f(32)) {
            return this.f57338b;
        }
        s0 s0Var = new s0(bVar.f57437e);
        ArrayList arrayList = this.f57338b;
        while (s0Var.a() > 0) {
            int iU = s0Var.U();
            int iG = s0Var.g() + s0Var.U();
            if (iU == 134) {
                arrayList = new ArrayList();
                int iU2 = s0Var.U() & 31;
                for (int i11 = 0; i11 < iU2; i11++) {
                    String strS = s0Var.S(3, StandardCharsets.UTF_8);
                    int iU3 = s0Var.U();
                    boolean z10 = (iU3 & 128) != 0;
                    if (z10) {
                        i10 = iU3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bU = (byte) s0Var.U();
                    s0Var.l0(1);
                    List listH = z10 ? androidx.media3.common.util.m.h((bU & com.google.common.primitives.t.f84657a) != 0) : null;
                    m0.b bVar2 = new m0.b();
                    bVar2.A0(str);
                    bVar2.o0(strS);
                    bVar2.R(i10);
                    bVar2.l0(listH);
                    arrayList.add(bVar2.Q());
                }
            }
            s0Var.j0(iG);
            arrayList = arrayList;
        }
        return arrayList;
    }

    private boolean f(int i10) {
        return (i10 & this.f57337a) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
    @Override // androidx.media3.extractor.ts.m0.c
    @androidx.annotation.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0 a(int i10, m0.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new y(new t(bVar.f57434b, bVar.a(), "video/mp2t"));
            }
            if (i10 == 21) {
                return new y(new r("video/mp2t"));
            }
            if (i10 == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8), "video/mp2t"));
            }
            if (i10 == 36) {
                return new y(new q(c(bVar), "video/mp2t"));
            }
            if (i10 == 45) {
                return new y(new u("video/mp2t"));
            }
            if (i10 == 89) {
                return new y(new l(bVar.f57436d, "video/mp2t"));
            }
            if (i10 == 172) {
                return new y(new f(bVar.f57434b, bVar.a(), "video/mp2t"));
            }
            if (i10 == 257) {
                return new e0(new x("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new y(new k(bVar.f57434b, bVar.a(), 5408, "video/mp2t"));
                }
                switch (i10) {
                    case 15:
                        if (!f(2)) {
                            break;
                        }
                        break;
                    case 16:
                        break;
                    case 17:
                        if (!f(2)) {
                            break;
                        }
                        break;
                    default:
                        switch (i10) {
                            case 128:
                                break;
                            case 129:
                                break;
                            case 130:
                                if (!f(64)) {
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (!f(16)) {
                                            break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                return null;
            }
            return new y(new k(bVar.f57434b, bVar.a(), 4096, "video/mp2t"));
        }
        return new y(new n(d(bVar), "video/mp2t"));
    }

    @Override // androidx.media3.extractor.ts.m0.c
    public SparseArray<m0> b() {
        return new SparseArray<>();
    }

    public j(int i10) {
        this(i10, k6.I());
    }

    public j(int i10, List<androidx.media3.common.m0> list) {
        this.f57337a = i10;
        this.f57338b = list;
    }
}