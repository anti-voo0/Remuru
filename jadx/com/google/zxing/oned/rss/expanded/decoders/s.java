package com.google.zxing.oned.rss.expanded.decoders;

import androidx.media3.extractor.ts.c0;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.text.Typography;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: GeneralAppIdDecoder.java */
/* JADX INFO: loaded from: classes5.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.a f90988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f90989b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f90990c = new StringBuilder();

    s(com.google.zxing.common.a aVar) {
        this.f90988a = aVar;
    }

    private n b(int i10) {
        char c10;
        int iG = g(this.f90988a, i10, 5);
        if (iG == 15) {
            return new n(i10 + 5, Typography.f108788c);
        }
        if (iG >= 5 && iG < 15) {
            return new n(i10 + 5, (char) (iG + 43));
        }
        int iG2 = g(this.f90988a, i10, 6);
        if (iG2 >= 32 && iG2 < 58) {
            return new n(i10 + 6, (char) (iG2 + 33));
        }
        switch (iG2) {
            case 58:
                c10 = '*';
                break;
            case w.f117752x /* 59 */:
                c10 = StringUtil.COMMA;
                break;
            case 60:
                c10 = org.objectweb.asm.signature.b.f117578c;
                break;
            case 61:
                c10 = org.apache.commons.io.j.f116242a;
                break;
            case 62:
                c10 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(iG2)));
        }
        return new n(i10 + 6, c10);
    }

    private n d(int i10) throws FormatException {
        int iG = g(this.f90988a, i10, 5);
        if (iG == 15) {
            return new n(i10 + 5, Typography.f108788c);
        }
        char c10 = '+';
        if (iG >= 5 && iG < 15) {
            return new n(i10 + 5, (char) (iG + 43));
        }
        int iG2 = g(this.f90988a, i10, 7);
        if (iG2 >= 64 && iG2 < 90) {
            return new n(i10 + 7, (char) (iG2 + 1));
        }
        if (iG2 >= 90 && iG2 < 116) {
            return new n(i10 + 7, (char) (iG2 + 7));
        }
        switch (g(this.f90988a, i10, 8)) {
            case 232:
                c10 = '!';
                break;
            case 233:
                c10 = '\"';
                break;
            case 234:
                c10 = '%';
                break;
            case 235:
                c10 = Typography.f108789d;
                break;
            case 236:
                c10 = '\'';
                break;
            case 237:
                c10 = '(';
                break;
            case 238:
                c10 = ')';
                break;
            case 239:
                c10 = '*';
                break;
            case c0.A /* 240 */:
                break;
            case 241:
                c10 = StringUtil.COMMA;
                break;
            case 242:
                c10 = org.objectweb.asm.signature.b.f117578c;
                break;
            case 243:
                c10 = org.apache.commons.io.j.f116242a;
                break;
            case 244:
                c10 = '/';
                break;
            case 245:
                c10 = ':';
                break;
            case 246:
                c10 = ';';
                break;
            case 247:
                c10 = Typography.f108790e;
                break;
            case 248:
                c10 = org.objectweb.asm.signature.b.f117579d;
                break;
            case 249:
                c10 = Typography.f108791f;
                break;
            case 250:
                c10 = '?';
                break;
            case 251:
                c10 = '_';
                break;
            case 252:
                c10 = StringUtil.SPACE;
                break;
            default:
                throw FormatException.a();
        }
        return new n(i10 + 8, c10);
    }

    private p e(int i10) throws FormatException {
        int i11 = i10 + 7;
        if (i11 > this.f90988a.l()) {
            int iG = g(this.f90988a, i10, 4);
            return iG == 0 ? new p(this.f90988a.l(), 10, 10) : new p(this.f90988a.l(), iG - 1, 10);
        }
        int iG2 = g(this.f90988a, i10, 7) - 8;
        return new p(i11, iG2 / 11, iG2 % 11);
    }

    static int g(com.google.zxing.common.a aVar, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (aVar.h(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    private boolean h(int i10) {
        int i11 = i10 + 3;
        if (i11 > this.f90988a.l()) {
            return false;
        }
        while (i10 < i11) {
            if (this.f90988a.h(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private boolean i(int i10) {
        int i11;
        if (i10 + 1 > this.f90988a.l()) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i11 = i12 + i10) < this.f90988a.l(); i12++) {
            if (i12 == 2) {
                if (!this.f90988a.h(i10 + 2)) {
                    return false;
                }
            } else if (this.f90988a.h(i11)) {
                return false;
            }
        }
        return true;
    }

    private boolean j(int i10) {
        int i11;
        if (i10 + 1 > this.f90988a.l()) {
            return false;
        }
        for (int i12 = 0; i12 < 4 && (i11 = i12 + i10) < this.f90988a.l(); i12++) {
            if (this.f90988a.h(i11)) {
                return false;
            }
        }
        return true;
    }

    private boolean k(int i10) {
        int iG;
        if (i10 + 5 > this.f90988a.l()) {
            return false;
        }
        int iG2 = g(this.f90988a, i10, 5);
        if (iG2 < 5 || iG2 >= 16) {
            return i10 + 6 <= this.f90988a.l() && (iG = g(this.f90988a, i10, 6)) >= 16 && iG < 63;
        }
        return true;
    }

    private boolean l(int i10) {
        int iG;
        if (i10 + 5 > this.f90988a.l()) {
            return false;
        }
        int iG2 = g(this.f90988a, i10, 5);
        if (iG2 >= 5 && iG2 < 16) {
            return true;
        }
        if (i10 + 7 > this.f90988a.l()) {
            return false;
        }
        int iG3 = g(this.f90988a, i10, 7);
        if (iG3 < 64 || iG3 >= 116) {
            return i10 + 8 <= this.f90988a.l() && (iG = g(this.f90988a, i10, 8)) >= 232 && iG < 253;
        }
        return true;
    }

    private boolean m(int i10) {
        if (i10 + 7 > this.f90988a.l()) {
            return i10 + 4 <= this.f90988a.l();
        }
        int i11 = i10;
        while (true) {
            int i12 = i10 + 3;
            if (i11 >= i12) {
                return this.f90988a.h(i12);
            }
            if (this.f90988a.h(i11)) {
                return true;
            }
            i11++;
        }
    }

    private l n() {
        while (k(this.f90989b.a())) {
            n nVarB = b(this.f90989b.a());
            this.f90989b.i(nVarB.a());
            if (nVarB.c()) {
                return new l(new o(this.f90989b.a(), this.f90990c.toString()), true);
            }
            this.f90990c.append(nVarB.b());
        }
        if (h(this.f90989b.a())) {
            this.f90989b.b(3);
            this.f90989b.h();
        } else if (i(this.f90989b.a())) {
            if (this.f90989b.a() + 5 < this.f90988a.l()) {
                this.f90989b.b(5);
            } else {
                this.f90989b.i(this.f90988a.l());
            }
            this.f90989b.g();
        }
        return new l(null, false);
    }

    private o o() throws FormatException {
        l lVarQ;
        boolean zB;
        do {
            int iA = this.f90989b.a();
            if (this.f90989b.c()) {
                lVarQ = n();
                zB = lVarQ.b();
            } else if (this.f90989b.d()) {
                lVarQ = p();
                zB = lVarQ.b();
            } else {
                lVarQ = q();
                zB = lVarQ.b();
            }
            if (iA == this.f90989b.a() && !zB) {
                break;
            }
        } while (!zB);
        return lVarQ.a();
    }

    private l p() throws FormatException {
        while (l(this.f90989b.a())) {
            n nVarD = d(this.f90989b.a());
            this.f90989b.i(nVarD.a());
            if (nVarD.c()) {
                return new l(new o(this.f90989b.a(), this.f90990c.toString()), true);
            }
            this.f90990c.append(nVarD.b());
        }
        if (h(this.f90989b.a())) {
            this.f90989b.b(3);
            this.f90989b.h();
        } else if (i(this.f90989b.a())) {
            if (this.f90989b.a() + 5 < this.f90988a.l()) {
                this.f90989b.b(5);
            } else {
                this.f90989b.i(this.f90988a.l());
            }
            this.f90989b.f();
        }
        return new l(null, false);
    }

    private l q() throws FormatException {
        while (m(this.f90989b.a())) {
            p pVarE = e(this.f90989b.a());
            this.f90989b.i(pVarE.a());
            if (pVarE.e()) {
                return new l(pVarE.f() ? new o(this.f90989b.a(), this.f90990c.toString()) : new o(this.f90989b.a(), this.f90990c.toString(), pVarE.c()), true);
            }
            this.f90990c.append(pVarE.b());
            if (pVarE.f()) {
                return new l(new o(this.f90989b.a(), this.f90990c.toString()), true);
            }
            this.f90990c.append(pVarE.c());
        }
        if (j(this.f90989b.a())) {
            this.f90989b.f();
            this.f90989b.b(4);
        }
        return new l(null, false);
    }

    String a(StringBuilder sb2, int i10) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            o oVarC = c(i10, str);
            String strA = r.a(oVarC.b());
            if (strA != null) {
                sb2.append(strA);
            }
            String strValueOf = oVarC.d() ? String.valueOf(oVarC.c()) : null;
            if (i10 == oVarC.a()) {
                return sb2.toString();
            }
            i10 = oVarC.a();
            str = strValueOf;
        }
    }

    o c(int i10, String str) throws FormatException {
        this.f90990c.setLength(0);
        if (str != null) {
            this.f90990c.append(str);
        }
        this.f90989b.i(i10);
        o oVarO = o();
        return (oVarO == null || !oVarO.d()) ? new o(this.f90989b.a(), this.f90990c.toString()) : new o(this.f90989b.a(), this.f90990c.toString(), oVarO.c());
    }

    int f(int i10, int i11) {
        return g(this.f90988a, i10, i11);
    }
}