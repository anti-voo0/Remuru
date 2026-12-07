package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.k3;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.p0;
import com.google.crypto.tink.proto.s0;
import com.google.crypto.tink.proto.u;
import com.google.crypto.tink.proto.x;
import com.google.crypto.tink.proto.x2;

/* JADX INFO: compiled from: StreamingAeadKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f87681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m5 f87682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m5 f87683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f87684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m5 f87685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m5 f87686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m5 f87687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m5 f87688h;

    static {
        x2 x2Var = x2.SHA256;
        f87681a = a(16, x2Var, 16, x2Var, 32, 4096);
        f87682b = a(16, x2Var, 16, x2Var, 32, 1048576);
        f87683c = a(32, x2Var, 32, x2Var, 32, 4096);
        f87684d = a(32, x2Var, 32, x2Var, 32, 1048576);
        f87685e = b(16, x2Var, 16, 4096);
        f87686f = b(16, x2Var, 16, 1048576);
        f87687g = b(32, x2Var, 32, 4096);
        f87688h = b(32, x2Var, 32, 1048576);
    }

    private i0() {
    }

    public static m5 a(int mainKeySize, x2 hkdfHashType, int derivedKeySize, x2 macHashType, int tagSize, int ciphertextSegmentSize) {
        k3.b bVarY9 = k3.Y9();
        bVarY9.s9(macHashType);
        bVarY9.u9(tagSize);
        k3 k3Var = (k3) bVarY9.build();
        x.b bVarGa = com.google.crypto.tink.proto.x.ga();
        bVarGa.v9(ciphertextSegmentSize);
        bVarGa.w9(derivedKeySize);
        bVarGa.x9(hkdfHashType);
        bVarGa.A9(k3Var);
        com.google.crypto.tink.proto.x xVar = (com.google.crypto.tink.proto.x) bVarGa.build();
        u.b bVarCa = com.google.crypto.tink.proto.u.ca();
        bVarCa.w9(xVar);
        bVarCa.u9(mainKeySize);
        com.google.crypto.tink.proto.u uVar = (com.google.crypto.tink.proto.u) bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.x9(uVar.z1());
        g.k();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        bVarCa2.t9(e6.RAW);
        return (m5) bVarCa2.build();
    }

    public static m5 b(int mainKeySize, x2 hkdfHashType, int derivedKeySize, int ciphertextSegmentSize) {
        s0.b bVarBa = s0.ba();
        bVarBa.t9(ciphertextSegmentSize);
        bVarBa.u9(derivedKeySize);
        bVarBa.v9(hkdfHashType);
        s0 s0Var = (s0) bVarBa.build();
        p0.b bVarCa = p0.ca();
        bVarCa.u9(mainKeySize);
        bVarCa.w9(s0Var);
        p0 p0Var = (p0) bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.x9(p0Var.z1());
        p.l();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
        bVarCa2.t9(e6.RAW);
        return (m5) bVarCa2.build();
    }
}