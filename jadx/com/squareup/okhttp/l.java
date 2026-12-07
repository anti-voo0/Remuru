package com.squareup.okhttp;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: ConnectionSpec.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i[] f95196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f95197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f95198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f95199h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f95200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f95201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f95202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f95203d;

    static {
        i[] iVarArr = {i.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, i.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, i.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, i.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, i.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, i.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, i.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, i.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, i.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, i.TLS_RSA_WITH_AES_128_GCM_SHA256, i.TLS_RSA_WITH_AES_128_CBC_SHA, i.TLS_RSA_WITH_AES_256_CBC_SHA, i.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        f95196e = iVarArr;
        b bVar = new b(true);
        bVar.h(iVarArr);
        d0 d0Var = d0.TLS_1_2;
        d0 d0Var2 = d0.TLS_1_1;
        d0 d0Var3 = d0.TLS_1_0;
        bVar.k(d0Var, d0Var2, d0Var3);
        bVar.j(true);
        l lVarG = bVar.g();
        f95197f = lVarG;
        b bVar2 = new b(lVarG);
        bVar2.k(d0Var3);
        bVar2.j(true);
        f95198g = bVar2.g();
        f95199h = new b(false).g();
    }

    private static boolean i(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                if (com.squareup.okhttp.internal.j.g(strArr2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private l j(SSLSocket sSLSocket, boolean z10) {
        String[] strArr = this.f95202c;
        String[] enabledCipherSuites = strArr != null ? (String[]) com.squareup.okhttp.internal.j.o(String.class, strArr, sSLSocket.getEnabledCipherSuites()) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = this.f95203d;
        String[] enabledProtocols = strArr2 != null ? (String[]) com.squareup.okhttp.internal.j.o(String.class, strArr2, sSLSocket.getEnabledProtocols()) : sSLSocket.getEnabledProtocols();
        if (z10 && com.squareup.okhttp.internal.j.g(sSLSocket.getSupportedCipherSuites(), "TLS_FALLBACK_SCSV")) {
            enabledCipherSuites = com.squareup.okhttp.internal.j.f(enabledCipherSuites, "TLS_FALLBACK_SCSV");
        }
        b bVar = new b(this);
        bVar.i(enabledCipherSuites);
        bVar.l(enabledProtocols);
        return bVar.g();
    }

    void e(SSLSocket sSLSocket, boolean z10) {
        l lVarJ = j(sSLSocket, z10);
        String[] strArr = lVarJ.f95203d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = lVarJ.f95202c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        l lVar = (l) obj;
        boolean z10 = this.f95200a;
        if (z10 != lVar.f95200a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f95202c, lVar.f95202c) && Arrays.equals(this.f95203d, lVar.f95203d) && this.f95201b == lVar.f95201b);
    }

    public List<i> f() {
        String[] strArr = this.f95202c;
        if (strArr == null) {
            return null;
        }
        i[] iVarArr = new i[strArr.length];
        int i10 = 0;
        while (true) {
            String[] strArr2 = this.f95202c;
            if (i10 >= strArr2.length) {
                return com.squareup.okhttp.internal.j.l(iVarArr);
            }
            iVarArr[i10] = i.a(strArr2[i10]);
            i10++;
        }
    }

    public boolean g(SSLSocket sSLSocket) {
        if (!this.f95200a) {
            return false;
        }
        String[] strArr = this.f95203d;
        if (strArr != null && !i(strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f95202c;
        return strArr2 == null || i(strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean h() {
        return this.f95200a;
    }

    public int hashCode() {
        if (this.f95200a) {
            return ((((527 + Arrays.hashCode(this.f95202c)) * 31) + Arrays.hashCode(this.f95203d)) * 31) + (!this.f95201b ? 1 : 0);
        }
        return 17;
    }

    public boolean k() {
        return this.f95201b;
    }

    public List<d0> l() {
        String[] strArr = this.f95203d;
        if (strArr == null) {
            return null;
        }
        d0[] d0VarArr = new d0[strArr.length];
        int i10 = 0;
        while (true) {
            String[] strArr2 = this.f95203d;
            if (i10 >= strArr2.length) {
                return com.squareup.okhttp.internal.j.l(d0VarArr);
            }
            d0VarArr[i10] = d0.a(strArr2[i10]);
            i10++;
        }
    }

    public String toString() {
        if (this.f95200a) {
            return androidx.appcompat.app.h.a(androidx.constraintlayout.core.parser.b.a("ConnectionSpec(cipherSuites=", this.f95202c != null ? f().toString() : "[all enabled]", ", tlsVersions=", this.f95203d != null ? l().toString() : "[all enabled]", ", supportsTlsExtensions="), this.f95201b, ")");
        }
        return "ConnectionSpec()";
    }

    /* JADX INFO: compiled from: ConnectionSpec.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f95204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f95205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f95206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f95207d;

        b(boolean z10) {
            this.f95204a = z10;
        }

        public b e() {
            if (!this.f95204a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            this.f95205b = null;
            return this;
        }

        public b f() {
            if (!this.f95204a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            this.f95206c = null;
            return this;
        }

        public l g() {
            return new l(this);
        }

        public b h(i... iVarArr) {
            if (!this.f95204a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[iVarArr.length];
            for (int i10 = 0; i10 < iVarArr.length; i10++) {
                strArr[i10] = iVarArr[i10].javaName;
            }
            i(strArr);
            return this;
        }

        public b i(String... strArr) {
            if (!this.f95204a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f95205b = (String[]) strArr.clone();
            return this;
        }

        public b j(boolean z10) {
            if (!this.f95204a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f95207d = z10;
            return this;
        }

        public b k(d0... d0VarArr) {
            if (!this.f95204a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[d0VarArr.length];
            for (int i10 = 0; i10 < d0VarArr.length; i10++) {
                strArr[i10] = d0VarArr[i10].javaName;
            }
            l(strArr);
            return this;
        }

        public b l(String... strArr) {
            if (!this.f95204a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f95206c = (String[]) strArr.clone();
            return this;
        }

        public b(l lVar) {
            this.f95204a = lVar.f95200a;
            this.f95205b = lVar.f95202c;
            this.f95206c = lVar.f95203d;
            this.f95207d = lVar.f95201b;
        }
    }

    private l(b bVar) {
        this.f95200a = bVar.f95204a;
        this.f95202c = bVar.f95205b;
        this.f95203d = bVar.f95206c;
        this.f95201b = bVar.f95207d;
    }
}