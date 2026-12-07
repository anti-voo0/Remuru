package com.google.crypto.tink.prf;

import com.google.crypto.tink.proto.a3;
import com.google.crypto.tink.proto.d3;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.o3;
import com.google.crypto.tink.proto.r3;
import com.google.crypto.tink.proto.x2;

/* JADX INFO: compiled from: PrfKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f86501a = b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m5 f86502b = c(32, x2.SHA256);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m5 f86503c = c(64, x2.SHA512);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m5 f86504d = a();

    private f0() {
    }

    private static m5 a() {
        j.b bVarX9 = com.google.crypto.tink.proto.j.X9();
        bVarX9.s9(32);
        com.google.crypto.tink.proto.j jVarBuild = bVarX9.build();
        m5.b bVarCa = m5.ca();
        e.f();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesCmacPrfKey");
        bVarCa.x9(jVarBuild.z1());
        bVarCa.t9(e6.RAW);
        return bVarCa.build();
    }

    private static m5 b() {
        a3.b bVarCa = a3.ca();
        bVarCa.u9(32);
        d3.b bVarY9 = d3.Y9();
        bVarY9.s9(x2.SHA256);
        bVarCa.v9(bVarY9);
        a3 a3VarBuild = bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        bVarCa2.x9(a3VarBuild.z1());
        l.l();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.HkdfPrfKey");
        bVarCa2.t9(e6.RAW);
        return bVarCa2.build();
    }

    private static m5 c(int keySize, x2 hashType) {
        r3.b bVarV9 = r3.V9();
        bVarV9.r9(hashType);
        r3 r3VarBuild = bVarV9.build();
        o3.b bVarCa = o3.ca();
        bVarCa.w9(r3VarBuild);
        bVarCa.u9(keySize);
        o3 o3VarBuild = bVarCa.build();
        m5.b bVarCa2 = m5.ca();
        s.e();
        bVarCa2.v9("type.googleapis.com/google.crypto.tink.HmacPrfKey");
        bVarCa2.x9(o3VarBuild.z1());
        bVarCa2.t9(e6.RAW);
        return bVarCa2.build();
    }
}