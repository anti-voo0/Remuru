package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ProtoParametersSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class r0 implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f86027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m5 f86028b;

    private r0(m5 keyTemplate, x5.a objectIdentifier) {
        this.f86028b = keyTemplate;
        this.f86027a = objectIdentifier;
    }

    public static r0 b(m5 keyTemplate) throws GeneralSecurityException {
        return new r0(keyTemplate, w0.b(keyTemplate.r()));
    }

    public static r0 c(m5 keyTemplate) {
        return new r0(keyTemplate, w0.i(keyTemplate.r()));
    }

    public static r0 d(String typeUrl, e6 outputPrefixType, o2 value) {
        m5.b bVarCa = m5.ca();
        bVarCa.v9(typeUrl);
        bVarCa.t9(outputPrefixType);
        bVarCa.x9(value.z1());
        return c(bVarCa.build());
    }

    @Override // com.google.crypto.tink.internal.u0
    public x5.a a() {
        return this.f86027a;
    }

    public m5 e() {
        return this.f86028b;
    }
}