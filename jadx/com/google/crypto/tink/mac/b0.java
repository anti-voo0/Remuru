package com.google.crypto.tink.mac;

import com.google.crypto.tink.proto.c;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f;
import com.google.crypto.tink.proto.h3;
import com.google.crypto.tink.proto.k3;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.x2;

/* JADX INFO: compiled from: MacKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f86370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m5 f86371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m5 f86372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f86373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m5 f86374e;

    static {
        x2 x2Var = x2.SHA256;
        f86370a = a(32, 16, x2Var);
        f86371b = a(32, 32, x2Var);
        x2 x2Var2 = x2.SHA512;
        f86372c = a(64, 32, x2Var2);
        f86373d = a(64, 64, x2Var2);
        m5.b bVarCa = m5.ca();
        c.b bVarZ9 = com.google.crypto.tink.proto.c.Z9();
        bVarZ9.t9(32);
        f.b bVarU9 = com.google.crypto.tink.proto.f.U9();
        bVarU9.r9(16);
        bVarZ9.v9(bVarU9.build());
        bVarCa.x9(bVarZ9.build().z1());
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesCmacKey");
        bVarCa.t9(e6.TINK);
        f86374e = bVarCa.build();
    }

    private b0() {
    }

    public static m5 a(int keySize, int tagSize, x2 hashType) {
        k3.b bVarY9 = k3.Y9();
        bVarY9.s9(hashType);
        bVarY9.u9(tagSize);
        k3 k3VarBuild = bVarY9.build();
        h3.b bVarCa = h3.ca();
        bVarCa.w9(k3VarBuild);
        bVarCa.u9(keySize);
        h3 h3VarBuild = bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.x9(h3VarBuild.z1());
        t.g();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.HmacKey");
        bVarCa2.t9(e6.TINK);
        return bVarCa2.build();
    }
}