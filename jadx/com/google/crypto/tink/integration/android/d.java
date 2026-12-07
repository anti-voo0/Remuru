package com.google.crypto.tink.integration.android;

import androidx.annotation.k;
import androidx.annotation.x0;
import com.google.crypto.tink.internal.s0;
import com.google.crypto.tink.j1;
import com.google.crypto.tink.subtle.v0;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements j1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85883d = 40;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f85885a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f85882c = "d";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f85884e = "android-keystore://";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f85881b = new Object();

    /* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f85886a = null;

        @x0(23)
        public b() {
        }

        public d a() {
            return new d(this);
        }

        @x0(23)
        @y5.a
        public b b(String val) {
            if (val == null || !val.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                throw new IllegalArgumentException("val must start with android-keystore://");
            }
            this.f85886a = val;
            return this;
        }
    }

    static /* synthetic */ boolean e() {
        return true;
    }

    @x0(23)
    static boolean g(String keyUri) throws GeneralSecurityException {
        synchronized (f85881b) {
            try {
                String strD = v0.d("android-keystore://", keyUri);
                if (com.google.crypto.tink.integration.android.b.f(strD)) {
                    return false;
                }
                com.google.crypto.tink.integration.android.b.b(strD);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @x0(23)
    public static void h(String keyUri) throws GeneralSecurityException {
        synchronized (f85881b) {
            try {
                String strD = v0.d("android-keystore://", keyUri);
                if (com.google.crypto.tink.integration.android.b.f(strD)) {
                    throw new IllegalArgumentException(String.format("cannot generate a new key %s because it already exists; please delete it with deleteKey() and try again", keyUri));
                }
                com.google.crypto.tink.integration.android.b.b(strD);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @x0(23)
    public static com.google.crypto.tink.b i(String keyUri) throws GeneralSecurityException, IOException {
        c cVar;
        String strD = v0.d("android-keystore://", keyUri);
        synchronized (f85881b) {
            try {
                if (!com.google.crypto.tink.integration.android.b.f(strD)) {
                    com.google.crypto.tink.integration.android.b.b(strD);
                }
                cVar = new c(strD);
                m(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @k(api = 23)
    private static boolean k() {
        return true;
    }

    private static void l() {
        try {
            Thread.sleep((int) (Math.random() * 40.0d));
        } catch (InterruptedException unused) {
        }
    }

    @y5.a
    private static com.google.crypto.tink.b m(com.google.crypto.tink.b aead) throws GeneralSecurityException {
        byte[] bArrD = s0.d(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrD, aead.b(aead.a(bArrD, bArr), bArr))) {
            return aead;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // com.google.crypto.tink.j1
    @x0(23)
    public boolean a(String uri) {
        String str = this.f85885a;
        if (str == null || !str.equals(uri)) {
            return this.f85885a == null && uri.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // com.google.crypto.tink.j1
    @x0(23)
    public j1 b() throws GeneralSecurityException {
        return new d();
    }

    @Override // com.google.crypto.tink.j1
    public com.google.crypto.tink.b c(String uri) throws GeneralSecurityException {
        c cVar;
        String str = this.f85885a;
        if (str != null && !str.equals(uri)) {
            throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f85885a, uri));
        }
        try {
            synchronized (f85881b) {
                cVar = new c(v0.d("android-keystore://", uri));
                m(cVar);
            }
            return cVar;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    @Override // com.google.crypto.tink.j1
    @x0(23)
    public j1 d(String unused) throws GeneralSecurityException {
        return new d();
    }

    public void f(String keyUri) throws GeneralSecurityException {
        String strD = v0.d("android-keystore://", keyUri);
        synchronized (f85881b) {
            com.google.crypto.tink.integration.android.b.a(strD);
        }
    }

    boolean j(String keyUri) throws GeneralSecurityException {
        boolean zF;
        String strD = v0.d("android-keystore://", keyUri);
        try {
            synchronized (f85881b) {
                zF = com.google.crypto.tink.integration.android.b.f(strD);
            }
            return zF;
        } catch (NullPointerException unused) {
            l();
            synchronized (f85881b) {
                return com.google.crypto.tink.integration.android.b.f(strD);
            }
        }
    }

    @x0(23)
    public d() throws GeneralSecurityException {
        this.f85885a = new b().f85886a;
    }

    @x0(23)
    @Deprecated
    public d(String uri) {
        b bVar = new b();
        bVar.b(uri);
        this.f85885a = bVar.f85886a;
    }

    private d(b builder) {
        this.f85885a = builder.f85886a;
    }
}