package com.google.crypto.tink.signature;

import com.google.crypto.tink.p1;
import com.google.crypto.tink.proto.a7;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.e7;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.r6;
import com.google.crypto.tink.proto.t1;
import com.google.crypto.tink.proto.u2;
import com.google.crypto.tink.proto.v2;
import com.google.crypto.tink.proto.v6;
import com.google.crypto.tink.proto.x1;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.z1;
import com.google.crypto.tink.subtle.w;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.security.Key;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SignaturePemKeysetReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 implements com.google.crypto.tink.h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<c> f87522a;

    /* JADX INFO: compiled from: SignaturePemKeysetReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87523a;

        static {
            int[] iArr = new int[w.a.values().length];
            f87523a = iArr;
            try {
                iArr[w.a.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87523a[w.a.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87523a[w.a.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: SignaturePemKeysetReader.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<c> f87524a = new ArrayList();

        b() {
        }

        @y5.a
        public b a(String pem, p1 keyType) {
            c cVar = new c(null);
            cVar.f87525a = new BufferedReader(new StringReader(pem));
            cVar.f87526b = keyType;
            this.f87524a.add(cVar);
            return this;
        }

        public com.google.crypto.tink.h1 b() {
            return new m1(this.f87524a);
        }
    }

    /* JADX INFO: compiled from: SignaturePemKeysetReader.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        BufferedReader f87525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p1 f87526b;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    m1(List<c> pemKeys) {
        this.f87522a = pemKeys;
    }

    private static j5 b(p1 pemKeyType, ECPublicKey key) throws IOException {
        if (!pemKeyType.algorithm.equals("ECDSA")) {
            throw new IOException("unsupported EC signature algorithm: " + pemKeyType.algorithm);
        }
        t1.b bVarDa = t1.da();
        bVarDa.x9(f(pemKeyType));
        bVarDa.t9(d(pemKeyType));
        bVarDa.v9(z1.DER);
        t1 t1Var = (t1) bVarDa.build();
        x1.b bVarFa = x1.fa();
        bVarFa.x9(0);
        bVarFa.w9(t1Var);
        bVarFa.y9(com.google.crypto.tink.signature.internal.l0.d(key.getW().getAffineX()));
        bVarFa.z9(com.google.crypto.tink.signature.internal.l0.d(key.getW().getAffineY()));
        x1 x1Var = (x1) bVarFa.build();
        j5.b bVarCa = j5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
        bVarCa.x9(x1Var.z1());
        bVarCa.t9(j5.c.ASYMMETRIC_PUBLIC);
        return (j5) bVarCa.build();
    }

    private static j5 c(p1 pemKeyType, RSAPublicKey key) throws IOException {
        if (pemKeyType.algorithm.equals("RSASSA-PKCS1-v1_5")) {
            r6.b bVarV9 = r6.V9();
            bVarV9.r9(f(pemKeyType));
            r6 r6Var = (r6) bVarV9.build();
            v6.b bVarFa = v6.fa();
            bVarFa.z9(0);
            bVarFa.y9(r6Var);
            bVarFa.v9(com.google.crypto.tink.signature.internal.l0.d(key.getPublicExponent()));
            bVarFa.w9(com.google.crypto.tink.signature.internal.l0.d(key.getModulus()));
            v6 v6Var = (v6) bVarFa.build();
            j5.b bVarCa = j5.ca();
            bVarCa.v9("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
            bVarCa.x9(v6Var.z1());
            bVarCa.t9(j5.c.ASYMMETRIC_PUBLIC);
            return (j5) bVarCa.build();
        }
        if (!pemKeyType.algorithm.equals("RSASSA-PSS")) {
            throw new IOException("unsupported RSA signature algorithm: " + pemKeyType.algorithm);
        }
        a7.b bVarCa2 = a7.ca();
        bVarCa2.w9(f(pemKeyType));
        bVarCa2.t9(f(pemKeyType));
        bVarCa2.v9(e(pemKeyType));
        a7 a7Var = (a7) bVarCa2.build();
        e7.b bVarFa2 = e7.fa();
        bVarFa2.z9(0);
        bVarFa2.y9(a7Var);
        bVarFa2.v9(com.google.crypto.tink.signature.internal.l0.d(key.getPublicExponent()));
        bVarFa2.w9(com.google.crypto.tink.signature.internal.l0.d(key.getModulus()));
        e7 e7Var = (e7) bVarFa2.build();
        j5.b bVarCa3 = j5.ca();
        bVarCa3.v9("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
        bVarCa3.x9(e7Var.z1());
        bVarCa3.t9(j5.c.ASYMMETRIC_PUBLIC);
        return (j5) bVarCa3.build();
    }

    private static u2 d(p1 pemKeyType) {
        int i10 = pemKeyType.keySizeInBits;
        if (i10 == 256) {
            return u2.NIST_P256;
        }
        if (i10 == 384) {
            return u2.NIST_P384;
        }
        if (i10 == 521) {
            return u2.NIST_P521;
        }
        throw new IllegalArgumentException("unsupported curve for key size: " + pemKeyType.keySizeInBits);
    }

    private static int e(p1 pemKeyType) {
        int i10 = a.f87523a[pemKeyType.hash.ordinal()];
        if (i10 == 1) {
            return 32;
        }
        if (i10 == 2) {
            return 48;
        }
        if (i10 == 3) {
            return 64;
        }
        throw new IllegalArgumentException("unsupported hash type: " + pemKeyType.hash.name());
    }

    private static x2 f(p1 pemKeyType) {
        int i10 = a.f87523a[pemKeyType.hash.ordinal()];
        if (i10 == 1) {
            return x2.SHA256;
        }
        if (i10 == 2) {
            return x2.SHA384;
        }
        if (i10 == 3) {
            return x2.SHA512;
        }
        throw new IllegalArgumentException("unsupported hash type: " + pemKeyType.hash.name());
    }

    public static b g() {
        return new b();
    }

    @tb.h
    private static q5.c h(BufferedReader reader, p1 pemKeyType) throws IOException {
        j5 j5VarB;
        Key keyC = pemKeyType.c(reader);
        if (keyC == null) {
            return null;
        }
        if (keyC instanceof RSAPublicKey) {
            j5VarB = c(pemKeyType, (RSAPublicKey) keyC);
        } else {
            if (!(keyC instanceof ECPublicKey)) {
                return null;
            }
            j5VarB = b(pemKeyType, (ECPublicKey) keyC);
        }
        q5.c.a aVarHa = q5.c.ha();
        aVarHa.w9(j5VarB);
        aVarHa.A9(l5.ENABLED);
        aVarHa.y9(e6.RAW);
        aVarHa.x9(com.google.crypto.tink.internal.s0.e());
        return (q5.c) aVarHa.build();
    }

    @Override // com.google.crypto.tink.h1
    public v2 a() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.h1
    public q5 read() throws IOException {
        q5.b bVarHa = q5.ha();
        for (c cVar : this.f87522a) {
            for (q5.c cVarH = h(cVar.f87525a, cVar.f87526b); cVarH != null; cVarH = h(cVar.f87525a, cVar.f87526b)) {
                bVarHa.u9(cVarH);
            }
        }
        if (bVarHa.u4() == 0) {
            throw new IOException("cannot find any key");
        }
        bVarHa.A9(bVarHa.g0(0).E1());
        return (q5) bVarHa.build();
    }
}