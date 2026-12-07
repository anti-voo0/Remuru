package com.google.crypto.tink.aead;

import com.google.crypto.tink.proto.a0;
import com.google.crypto.tink.proto.b6;
import com.google.crypto.tink.proto.d0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.h0;
import com.google.crypto.tink.proto.h3;
import com.google.crypto.tink.proto.k0;
import com.google.crypto.tink.proto.k3;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.p;
import com.google.crypto.tink.proto.v0;
import com.google.crypto.tink.proto.x2;

/* JADX INFO: compiled from: AeadKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f85263a = c(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m5 f85264b = c(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m5 f85265c = b(16, 16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f85266d = b(32, 16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m5 f85267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m5 f85268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m5 f85269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m5 f85270h;

    static {
        x2 x2Var = x2.SHA256;
        f85267e = a(16, 16, 32, 16, x2Var);
        f85268f = a(32, 16, 32, 32, x2Var);
        m5.b bVarCa = m5.ca();
        x0.g();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        e6 e6Var = e6.TINK;
        bVarCa.t9(e6Var);
        f85269g = bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        q2.g();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        bVarCa2.t9(e6Var);
        f85270h = bVarCa2.build();
    }

    private h() {
    }

    public static m5 a(int aesKeySize, int ivSize, int hmacKeySize, int tagSize, x2 hashType) {
        a0.b bVarZ9 = com.google.crypto.tink.proto.a0.Z9();
        d0.b bVarU9 = com.google.crypto.tink.proto.d0.U9();
        bVarU9.r9(ivSize);
        bVarZ9.v9(bVarU9.build());
        bVarZ9.t9(aesKeySize);
        com.google.crypto.tink.proto.a0 a0VarBuild = bVarZ9.build();
        h3.b bVarCa = h3.ca();
        k3.b bVarY9 = k3.Y9();
        bVarY9.s9(hashType);
        bVarY9.u9(tagSize);
        bVarCa.w9(bVarY9.build());
        bVarCa.u9(hmacKeySize);
        h3 h3VarBuild = bVarCa.build();
        p.b bVarBa = com.google.crypto.tink.proto.p.ba();
        bVarBa.v9(a0VarBuild);
        bVarBa.x9(h3VarBuild);
        com.google.crypto.tink.proto.p pVarBuild = bVarBa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.x9(pVarBuild.z1());
        q.g();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        bVarCa2.t9(e6.TINK);
        return bVarCa2.build();
    }

    public static m5 b(int keySize, int ivSize) {
        h0.b bVarZ9 = com.google.crypto.tink.proto.h0.Z9();
        bVarZ9.t9(keySize);
        k0.b bVarU9 = com.google.crypto.tink.proto.k0.U9();
        bVarU9.r9(ivSize);
        bVarZ9.v9(bVarU9.build());
        com.google.crypto.tink.proto.h0 h0VarBuild = bVarZ9.build();
        m5.b bVarCa = m5.ca();
        bVarCa.x9(h0VarBuild.z1());
        y.i();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesEaxKey");
        bVarCa.t9(e6.TINK);
        return bVarCa.build();
    }

    public static m5 c(int keySize) {
        v0.b bVarX9 = com.google.crypto.tink.proto.v0.X9();
        bVarX9.s9(keySize);
        com.google.crypto.tink.proto.v0 v0VarBuild = bVarX9.build();
        m5.b bVarCa = m5.ca();
        bVarCa.x9(v0VarBuild.z1());
        h0.j();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesGcmKey");
        bVarCa.t9(e6.TINK);
        return bVarCa.build();
    }

    public static m5 d(String kekUri, m5 dekTemplate) {
        b6.b bVarAa = b6.aa();
        bVarAa.u9(dekTemplate);
        bVarAa.v9(kekUri);
        b6 b6VarBuild = bVarAa.build();
        m5.b bVarCa = m5.ca();
        bVarCa.x9(b6VarBuild.z1());
        f1.e();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        bVarCa.t9(e6.RAW);
        return bVarCa.build();
    }
}