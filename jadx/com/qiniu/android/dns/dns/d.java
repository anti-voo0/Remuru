package com.qiniu.android.dns.dns;

import java.io.IOException;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: DnsResponse.java */
/* JADX INFO: loaded from: classes5.dex */
class d extends com.qiniu.android.dns.dns.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f93605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f93606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f93607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.qiniu.android.dns.dns.b f93608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f93609m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f93610n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f93611o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<com.qiniu.android.dns.f> f93612p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<com.qiniu.android.dns.f> f93613q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<com.qiniu.android.dns.f> f93614r;

    /* JADX INFO: compiled from: DnsResponse.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f93615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f93616b;

        private b() {
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: DnsResponse.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f93617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f93618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f93619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f93620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<com.qiniu.android.dns.f> f93621e;

        /* JADX INFO: Access modifiers changed from: private */
        public void h(com.qiniu.android.dns.f fVar) {
            if (fVar != null) {
                this.f93621e.add(fVar);
            }
        }

        private c(String str, int i10, int i11) {
            this.f93617a = str;
            this.f93618b = i10;
            this.f93619c = i11;
            this.f93620d = 0;
            this.f93621e = new ArrayList();
        }
    }

    d(String str, int i10, com.qiniu.android.dns.dns.b bVar, byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            throw new IOException("response data is empty");
        }
        this.f93607k = str;
        this.f93606j = i10;
        this.f93608l = bVar;
        this.f93609m = bArr;
        this.f93605i = new Date().getTime() / 1000;
        k();
    }

    private b i(int i10) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        b bVar = new b();
        int i11 = 128;
        int iR = i10;
        do {
            int iR2 = r(iR);
            int i12 = iR2 & 192;
            if (i12 == 192) {
                if (bVar.f93615a < 1) {
                    bVar.f93615a = (iR + 2) - i10;
                }
                iR = r(iR + 1) | ((iR2 & 63) << 8);
            } else {
                if (i12 > 0) {
                    return null;
                }
                iR++;
                if (iR2 > 0) {
                    if (sb2.length() > 0) {
                        sb2.append(".");
                    }
                    int i13 = iR + iR2;
                    sb2.append(IDN.toUnicode(new String(Arrays.copyOfRange(this.f93609m, iR, i13))));
                    iR = i13;
                }
            }
            if (iR2 <= 0) {
                break;
            }
            i11--;
        } while (i11 > 0);
        bVar.f93616b = sb2.toString();
        if (bVar.f93615a < 1) {
            bVar.f93615a = iR - i10;
        }
        return bVar;
    }

    private void k() throws IOException {
        if (this.f93609m.length < 12) {
            throw new IOException("response data too small");
        }
        l();
        int iM = m();
        c cVar = new c("answer", p(6), iM);
        n(cVar);
        this.f93612p = cVar.f93621e;
        int i10 = iM + cVar.f93620d;
        c cVar2 = new c("authority", p(8), i10);
        n(cVar2);
        this.f93613q = cVar2.f93621e;
        String str = "additional";
        c cVar3 = new c(str, p(10), i10 + cVar2.f93620d);
        n(cVar3);
        this.f93614r = cVar3.f93621e;
    }

    private void l() throws IOException {
        short sP = p(0);
        this.f93580a = sP;
        if (sP != this.f93608l.f93580a) {
            throw new IOException("question id error");
        }
        int iR = r(2);
        if ((r(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.f93581b = (iR >> 3) & 7;
        this.f93610n = (iR >> 2) & 1;
        this.f93582c = iR & 1;
        int iR2 = r(3);
        this.f93583d = (iR2 >> 7) & 1;
        this.f93611o = iR2 & 15;
    }

    private int m() throws IOException {
        int i10 = 12;
        for (int iP = p(4); iP > 0; iP--) {
            b bVarI = i(i10);
            if (bVarI == null) {
                throw new IOException("read Question error");
            }
            i10 += bVarI.f93615a + 4;
        }
        return i10;
    }

    private void n(c cVar) throws IOException {
        int i10 = cVar.f93619c;
        for (int i11 = cVar.f93618b; i11 > 0; i11--) {
            b bVarI = i(i10);
            if (bVarI == null) {
                throw new IOException(android.support.v4.media.c.a(new StringBuilder("read "), cVar.f93617a, " error"));
            }
            int i12 = i10 + bVarI.f93615a;
            short sP = p(i12);
            short sP2 = p(i12 + 2);
            int iQ = q(i12 + 4);
            short sP3 = p(i12 + 8);
            int i13 = i12 + 10;
            String strO = o(sP, i13, sP3);
            if (sP2 == 1 && (sP == 5 || sP == this.f93608l.f())) {
                cVar.h(new com.qiniu.android.dns.f(strO, sP, iQ, this.f93605i, this.f93606j, this.f93607k));
            }
            i10 = i13 + sP3;
        }
        cVar.f93620d = i10 - cVar.f93619c;
    }

    private String o(int i10, int i11, int i12) throws IOException {
        if (i10 == 1) {
            if (i12 != 4) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(r(i11));
            for (int i13 = 1; i13 < 4; i13++) {
                sb2.append(".");
                sb2.append(r(i11 + i13));
            }
            return sb2.toString();
        }
        if (i10 == 5) {
            if (i12 > 1) {
                return i(i11).f93616b;
            }
            return null;
        }
        if (i10 == 16) {
            if (i12 <= 0) {
                return null;
            }
            int i14 = i12 + i11;
            byte[] bArr = this.f93609m;
            if (i14 < bArr.length) {
                return IDN.toUnicode(new String(Arrays.copyOfRange(bArr, i11, i14)));
            }
            return null;
        }
        if (i10 != 28 || i12 != 16) {
            return null;
        }
        StringBuilder sb3 = new StringBuilder();
        int i15 = 0;
        while (i15 < 16) {
            sb3.append(i15 > 0 ? ":" : "");
            int i16 = i11 + i15;
            sb3.append(r(i16));
            sb3.append(r(i16 + 1));
            i15 += 2;
        }
        return sb3.toString();
    }

    private short p(int i10) throws IOException {
        int i11 = i10 + 1;
        byte[] bArr = this.f93609m;
        if (i11 < bArr.length) {
            return (short) (((bArr[i10] & 255) << 8) + (bArr[i11] & 255));
        }
        throw new IOException("read response data out of range");
    }

    private int q(int i10) throws IOException {
        int i11 = i10 + 3;
        byte[] bArr = this.f93609m;
        if (i11 >= bArr.length) {
            throw new IOException("read response data out of range");
        }
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = (bArr[i10 + 1] & 255) << 16;
        return i12 + i13 + ((bArr[i10 + 2] & 255) << 8) + (bArr[i11] & 255);
    }

    private int r(int i10) throws IOException {
        byte[] bArr = this.f93609m;
        if (i10 < bArr.length) {
            return bArr[i10] & 255;
        }
        throw new IOException("read response data out of range");
    }

    int e() {
        return this.f93610n;
    }

    List<com.qiniu.android.dns.f> f() {
        return this.f93614r;
    }

    List<com.qiniu.android.dns.f> g() {
        return this.f93612p;
    }

    List<com.qiniu.android.dns.f> h() {
        return this.f93613q;
    }

    int j() {
        return this.f93611o;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "{messageId:%d, rd:%d, ra:%d, aa:%d, rCode:%d, server:%s, request:%s, answerArray:%s, authorityArray:%s, additionalArray:%s}", Short.valueOf(this.f93580a), Integer.valueOf(this.f93582c), Integer.valueOf(this.f93583d), Integer.valueOf(this.f93610n), Integer.valueOf(this.f93611o), this.f93607k, this.f93608l, this.f93612p, this.f93613q, this.f93614r);
    }
}