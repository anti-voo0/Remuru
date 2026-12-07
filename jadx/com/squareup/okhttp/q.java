package com.squareup.okhttp;

import androidx.compose.foundation.text.modifiers.k0;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: Handshake.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Certificate> f95218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Certificate> f95219c;

    private q(String str, List<Certificate> list, List<Certificate> list2) {
        this.f95217a = str;
        this.f95218b = list;
        this.f95219c = list2;
    }

    public static q b(String str, List<Certificate> list, List<Certificate> list2) {
        if (str != null) {
            return new q(str, com.squareup.okhttp.internal.j.k(list), com.squareup.okhttp.internal.j.k(list2));
        }
        throw new IllegalArgumentException("cipherSuite == null");
    }

    public static q c(SSLSession sSLSession) {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listL = peerCertificates != null ? com.squareup.okhttp.internal.j.l(peerCertificates) : Collections.EMPTY_LIST;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new q(cipherSuite, listL, localCertificates != null ? com.squareup.okhttp.internal.j.l(localCertificates) : Collections.EMPTY_LIST);
    }

    public String a() {
        return this.f95217a;
    }

    public List<Certificate> d() {
        return this.f95219c;
    }

    public Principal e() {
        if (this.f95219c.isEmpty()) {
            return null;
        }
        return ((X509Certificate) this.f95219c.get(0)).getSubjectX500Principal();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f95217a.equals(qVar.f95217a) && this.f95218b.equals(qVar.f95218b) && this.f95219c.equals(qVar.f95219c);
    }

    public List<Certificate> f() {
        return this.f95218b;
    }

    public Principal g() {
        if (this.f95218b.isEmpty()) {
            return null;
        }
        return ((X509Certificate) this.f95218b.get(0)).getSubjectX500Principal();
    }

    public int hashCode() {
        return this.f95219c.hashCode() + ((this.f95218b.hashCode() + k0.a(this.f95217a, 527, 31)) * 31);
    }
}