package com.google.crypto.tink.daead;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f1;
import com.google.crypto.tink.proto.m5;

/* JADX INFO: compiled from: DeterministicAeadKeyTemplates.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f85615a = a(64);

    private n() {
    }

    public static m5 a(int keySize) {
        f1.b bVarX9 = f1.X9();
        bVarX9.s9(keySize);
        f1 f1VarBuild = bVarX9.build();
        m5.b bVarCa = m5.ca();
        bVarCa.x9(f1VarBuild.z1());
        g.g();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesSivKey");
        bVarCa.t9(e6.TINK);
        return bVarCa.build();
    }
}