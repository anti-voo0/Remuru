package com.google.crypto.tink.signature;

import com.google.crypto.tink.proto.a7;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.p6;
import com.google.crypto.tink.proto.r1;
import com.google.crypto.tink.proto.r6;
import com.google.crypto.tink.proto.t1;
import com.google.crypto.tink.proto.u2;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.y6;
import com.google.crypto.tink.proto.z1;
import java.math.BigInteger;
import java.security.spec.RSAKeyGenParameterSpec;

/* JADX INFO: compiled from: SignatureKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f87508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m5 f87509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m5 f87510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f87511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m5 f87512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m5 f87513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m5 f87514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m5 f87515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m5 f87516i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m5 f87517j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m5 f87518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m5 f87519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m5 f87520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final m5 f87521n;

    static {
        x2 x2Var = x2.SHA256;
        u2 u2Var = u2.NIST_P256;
        z1 z1Var = z1.DER;
        e6 e6Var = e6.TINK;
        f87508a = a(x2Var, u2Var, z1Var, e6Var);
        x2 x2Var2 = x2.SHA512;
        u2 u2Var2 = u2.NIST_P384;
        f87509b = a(x2Var2, u2Var2, z1Var, e6Var);
        u2 u2Var3 = u2.NIST_P521;
        f87510c = a(x2Var2, u2Var3, z1Var, e6Var);
        z1 z1Var2 = z1.IEEE_P1363;
        f87511d = a(x2Var, u2Var, z1Var2, e6Var);
        f87512e = a(x2Var2, u2Var2, z1Var2, e6Var);
        e6 e6Var2 = e6.RAW;
        f87513f = a(x2Var, u2Var, z1Var2, e6Var2);
        f87514g = a(x2Var2, u2Var3, z1Var2, e6Var);
        m5.b bVarCa = m5.ca();
        o.f();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        bVarCa.t9(e6Var);
        f87515h = (m5) bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        bVarCa2.t9(e6Var2);
        f87516i = (m5) bVarCa2.build();
        BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
        f87517j = b(x2Var, 3072, bigInteger, e6Var);
        f87518k = b(x2Var, 3072, bigInteger, e6Var2);
        f87519l = b(x2Var2, 4096, bigInteger, e6Var);
        f87520m = c(x2Var, x2Var, 32, 3072, bigInteger);
        f87521n = c(x2Var2, x2Var2, 64, 4096, bigInteger);
    }

    private k1() {
    }

    @Deprecated
    public static m5 a(x2 hashType, u2 curve, z1 encoding, e6 prefixType) {
        t1.b bVarDa = t1.da();
        bVarDa.x9(hashType);
        bVarDa.t9(curve);
        bVarDa.v9(encoding);
        t1 t1Var = (t1) bVarDa.build();
        r1.b bVarZ9 = r1.Z9();
        bVarZ9.u9(t1Var);
        r1 r1Var = (r1) bVarZ9.build();
        m5.b bVarCa = m5.ca();
        bVarCa.x9(r1Var.z1());
        g.f();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        bVarCa.t9(prefixType);
        return (m5) bVarCa.build();
    }

    @Deprecated
    public static m5 b(x2 hashType, int modulusSize, BigInteger publicExponent, e6 prefixType) {
        r6.b bVarV9 = r6.V9();
        bVarV9.r9(hashType);
        r6 r6Var = (r6) bVarV9.build();
        p6.b bVarCa = p6.ca();
        bVarCa.w9(r6Var);
        bVarCa.u9(modulusSize);
        bVarCa.x9(com.google.crypto.tink.shaded.protobuf.u.w(publicExponent.toByteArray()));
        p6 p6Var = (p6) bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.x9(p6Var.z1());
        w0.g();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        bVarCa2.t9(prefixType);
        return (m5) bVarCa2.build();
    }

    @Deprecated
    public static m5 c(x2 sigHash, x2 mgf1Hash, int saltLength, int modulusSize, BigInteger publicExponent) {
        a7.b bVarCa = a7.ca();
        bVarCa.w9(sigHash);
        bVarCa.t9(mgf1Hash);
        bVarCa.v9(saltLength);
        a7 a7Var = (a7) bVarCa.build();
        y6.b bVarCa2 = y6.ca();
        bVarCa2.w9(a7Var);
        bVarCa2.u9(modulusSize);
        bVarCa2.x9(com.google.crypto.tink.shaded.protobuf.u.w(publicExponent.toByteArray()));
        y6 y6Var = (y6) bVarCa2.build();
        m5.b bVarCa3 = m5.ca();
        bVarCa3.x9(y6Var.z1());
        g1.g();
        bVarCa3.v9("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        bVarCa3.t9(e6.TINK);
        return (m5) bVarCa3.build();
    }
}