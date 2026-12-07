package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.proto.a2;
import com.google.crypto.tink.proto.d2;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f2;
import com.google.crypto.tink.proto.l2;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.p1;
import com.google.crypto.tink.proto.u2;
import com.google.crypto.tink.proto.x2;

/* JADX INFO: compiled from: HybridKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f85665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m5 f85666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m5 f85667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f85668d;

    static {
        byte[] bArr = new byte[0];
        f85665a = bArr;
        u2 u2Var = u2.NIST_P256;
        x2 x2Var = x2.SHA256;
        p1 p1Var = p1.UNCOMPRESSED;
        m5 m5Var = com.google.crypto.tink.aead.h.f85263a;
        e6 e6Var = e6.TINK;
        f85666b = a(u2Var, x2Var, p1Var, m5Var, e6Var, bArr);
        f85667c = a(u2Var, x2Var, p1.COMPRESSED, m5Var, e6.RAW, bArr);
        f85668d = a(u2Var, x2Var, p1Var, com.google.crypto.tink.aead.h.f85267e, e6Var, bArr);
    }

    private f0() {
    }

    @Deprecated
    public static m5 a(u2 curve, x2 hashType, p1 ecPointFormat, m5 demKeyTemplate, e6 outputPrefixType, byte[] salt) {
        d2.b bVarW9 = d2.W9();
        bVarW9.t9(b(curve, hashType, ecPointFormat, demKeyTemplate, salt));
        d2 d2VarBuild = bVarW9.build();
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        bVarCa.t9(outputPrefixType);
        bVarCa.x9(d2VarBuild.z1());
        return bVarCa.build();
    }

    @Deprecated
    public static f2 b(u2 curve, x2 hashType, p1 ecPointFormat, m5 demKeyTemplate, byte[] salt) {
        l2.b bVarCa = l2.ca();
        bVarCa.t9(curve);
        bVarCa.v9(hashType);
        bVarCa.x9(com.google.crypto.tink.shaded.protobuf.u.w(salt));
        l2 l2VarBuild = bVarCa.build();
        a2.b bVarW9 = a2.W9();
        bVarW9.t9(demKeyTemplate);
        a2 a2VarBuild = bVarW9.build();
        f2.b bVarFa = f2.fa();
        bVarFa.A9(l2VarBuild);
        bVarFa.w9(a2VarBuild);
        bVarFa.x9(ecPointFormat);
        return bVarFa.build();
    }
}