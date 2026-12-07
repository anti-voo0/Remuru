package org.apache.tools.zip;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: JarMarker.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f116350a = new k(51966);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static k f116351b = new k(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte[] f116352c = new byte[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f116353d = new c();

    public static c g() {
        return f116353d;
    }

    @Override // org.apache.tools.zip.g
    public byte[] a() {
        return f116352c;
    }

    @Override // org.apache.tools.zip.g
    public k b() {
        return f116351b;
    }

    @Override // org.apache.tools.zip.g
    public k c() {
        return f116350a;
    }

    @Override // org.apache.tools.zip.g
    public byte[] d() {
        return f116352c;
    }

    @Override // org.apache.tools.zip.g
    public k e() {
        return f116351b;
    }

    @Override // org.apache.tools.zip.g
    public void f(byte[] bArr, int i10, int i11) throws ZipException {
        if (i11 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }
}