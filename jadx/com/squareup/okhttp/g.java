package com.squareup.okhttp;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: CertificatePinner.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f94722b = new b().c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Set<okio.o>> f94723a;

    /* JADX INFO: compiled from: CertificatePinner.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Set<okio.o>> f94724a = new LinkedHashMap();

        public b b(String str, String... strArr) {
            if (str == null) {
                throw new IllegalArgumentException("hostname == null");
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Set<okio.o> setPut = this.f94724a.put(str, Collections.unmodifiableSet(linkedHashSet));
            if (setPut != null) {
                linkedHashSet.addAll(setPut);
            }
            for (String str2 : strArr) {
                if (!str2.startsWith("sha1/")) {
                    throw new IllegalArgumentException("pins must start with 'sha1/': ".concat(str2));
                }
                okio.o oVarI = okio.o.i(str2.substring(5));
                if (oVarI == null) {
                    throw new IllegalArgumentException("pins must be base64: ".concat(str2));
                }
                linkedHashSet.add(oVarI);
            }
            return this;
        }

        public g c() {
            return new g(this);
        }
    }

    public static String d(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha1/" + e((X509Certificate) certificate).d();
    }

    private static okio.o e(X509Certificate x509Certificate) {
        return com.squareup.okhttp.internal.j.r(okio.o.P(x509Certificate.getPublicKey().getEncoded()));
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        Set<okio.o> setC = c(str);
        if (setC == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (setC.contains(e((X509Certificate) list.get(i10)))) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i11);
            sb2.append("\n    ");
            sb2.append(d(x509Certificate));
            sb2.append(": ");
            sb2.append(x509Certificate.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(str);
        sb2.append(":");
        for (okio.o oVar : setC) {
            sb2.append("\n    sha1/");
            sb2.append(oVar.d());
        }
        throw new SSLPeerUnverifiedException(sb2.toString());
    }

    public void b(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        a(str, Arrays.asList(certificateArr));
    }

    Set<okio.o> c(String str) {
        Set<okio.o> set;
        Set<okio.o> set2 = this.f94723a.get(str);
        int iIndexOf = str.indexOf(46);
        if (iIndexOf != str.lastIndexOf(46)) {
            set = this.f94723a.get("*." + str.substring(iIndexOf + 1));
        } else {
            set = null;
        }
        if (set2 == null && set == null) {
            return null;
        }
        if (set2 == null || set == null) {
            return set2 != null ? set2 : set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(set2);
        linkedHashSet.addAll(set);
        return linkedHashSet;
    }

    private g(b bVar) {
        this.f94723a = com.squareup.okhttp.internal.j.m(bVar.f94724a);
    }
}