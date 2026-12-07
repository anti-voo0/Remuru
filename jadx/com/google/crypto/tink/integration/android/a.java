package com.google.crypto.tink.integration.android;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.k;
import androidx.annotation.q0;
import com.google.crypto.tink.a2;
import com.google.crypto.tink.b1;
import com.google.crypto.tink.f1;
import com.google.crypto.tink.g1;
import com.google.crypto.tink.i1;
import com.google.crypto.tink.l1;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.subtle.x;
import com.google.crypto.tink.u0;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import y5.l;

/* JADX INFO: compiled from: AndroidKeysetManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f85863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.crypto.tink.b f85864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ub.a("this")
    private g1 f85865c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f85862e = "a";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f85861d = new Object();

    /* JADX INFO: compiled from: AndroidKeysetManager.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f85866a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f85867b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f85868c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f85869d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.crypto.tink.b f85870e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f85871f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b1 f85872g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private m5 f85873h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @ub.a("this")
        private g1 f85874i;

        private g1 h() throws GeneralSecurityException, IOException {
            b1 b1Var = this.f85872g;
            if (b1Var == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            f1 f1VarS = f1.s(b1Var);
            a.q(f1VarS, new f(this.f85866a, this.f85867b, this.f85868c), this.f85870e);
            return g1.s(f1VarS);
        }

        @q0
        private static byte[] i(Context context, String keysetName, String prefFileName) throws IOException {
            if (keysetName == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (prefFileName == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(prefFileName, 0)).getString(keysetName, null);
                if (string == null) {
                    return null;
                }
                return x.a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", keysetName));
            }
        }

        private g1 j(byte[] serializedKeyset) throws GeneralSecurityException, IOException {
            return g1.s(l1.c(com.google.crypto.tink.c.b(serializedKeyset), u0.a()));
        }

        private g1 k(byte[] serializedKeyset) throws GeneralSecurityException, IOException {
            try {
                this.f85870e = new d().c(this.f85869d);
                try {
                    return g1.s(f1.O(com.google.crypto.tink.c.b(serializedKeyset), this.f85870e, new byte[0]));
                } catch (IOException | GeneralSecurityException e10) {
                    try {
                        return j(serializedKeyset);
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                try {
                    return j(serializedKeyset);
                } catch (IOException unused2) {
                    throw e11;
                }
            }
        }

        @q0
        private com.google.crypto.tink.b l() throws GeneralSecurityException {
            d dVar = new d();
            try {
                boolean zG = d.g(this.f85869d);
                try {
                    return dVar.c(this.f85869d);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (zG) {
                        return null;
                    }
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f85869d), e10);
                }
            } catch (GeneralSecurityException | ProviderException unused) {
                return null;
            }
        }

        public synchronized a f() throws GeneralSecurityException, IOException {
            a aVar;
            try {
                if (this.f85867b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                m5 m5Var = this.f85873h;
                if (m5Var != null && this.f85872g == null) {
                    this.f85872g = b1.b(a2.a(m5Var.o0()));
                }
                synchronized (a.f85861d) {
                    try {
                        byte[] bArrI = i(this.f85866a, this.f85867b, this.f85868c);
                        if (bArrI == null) {
                            if (this.f85869d != null) {
                                this.f85870e = l();
                            }
                            this.f85874i = h();
                        } else if (this.f85869d != null) {
                            this.f85874i = k(bArrI);
                        } else {
                            this.f85874i = j(bArrI);
                        }
                        aVar = new a(this);
                    } finally {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
            return aVar;
        }

        @Deprecated
        @y5.a
        public b g() {
            this.f85869d = null;
            this.f85871f = false;
            return this;
        }

        @y5.a
        public b m(b1 val) {
            this.f85872g = val;
            return this;
        }

        @y5.a
        public b n(m5 val) {
            this.f85873h = val;
            return this;
        }

        @y5.a
        public b o(String val) {
            if (!val.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f85871f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f85869d = val;
            return this;
        }

        @y5.a
        public b p(Context context, String keysetName, String prefFileName) throws IOException {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (keysetName == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f85866a = context;
            this.f85867b = keysetName;
            this.f85868c = prefFileName;
            return this;
        }
    }

    static /* synthetic */ boolean b() {
        return true;
    }

    @k(api = 23)
    private static boolean l() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(f1 handle, i1 writer, com.google.crypto.tink.b masterAead) throws GeneralSecurityException {
        try {
            if (masterAead != null) {
                handle.V(writer, masterAead, new byte[0]);
            } else {
                l1.f(handle, writer, u0.a());
            }
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    @ub.a("this")
    @y5.a
    public synchronized a e(b1 keyTemplate) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.a(keyTemplate);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    @ub.a("this")
    @y5.a
    public synchronized a f(m5 keyTemplate) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.b(keyTemplate);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    @y5.a
    public synchronized a g(int keyId) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.g(keyId);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    @y5.a
    public synchronized a h(int keyId) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.h(keyId);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    @y5.a
    public synchronized a i(int keyId) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.i(keyId);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    @y5.a
    public synchronized a j(int keyId) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.j(keyId);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    public synchronized f1 k() throws GeneralSecurityException {
        return this.f85865c.k();
    }

    public synchronized boolean m() {
        return this.f85864b != null;
    }

    @Deprecated
    @y5.a
    @l(replacement = "this.setPrimary(keyId)")
    public synchronized a n(int keyId) throws GeneralSecurityException {
        p(keyId);
        return this;
    }

    @Deprecated
    @y5.a
    public synchronized a o(m5 keyTemplate) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.p(keyTemplate);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    @y5.a
    public synchronized a p(int keyId) throws GeneralSecurityException {
        g1 g1Var = this.f85865c;
        g1Var.q(keyId);
        this.f85865c = g1Var;
        q(g1Var.k(), this.f85863a, this.f85864b);
        return this;
    }

    private a(b builder) {
        this.f85863a = new f(builder.f85866a, builder.f85867b, builder.f85868c);
        this.f85864b = builder.f85870e;
        this.f85865c = builder.f85874i;
    }
}