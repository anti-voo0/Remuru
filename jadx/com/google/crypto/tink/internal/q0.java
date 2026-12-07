package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ProtoKeySerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class q0 implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f86017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f86018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.u f86019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j5.c f86020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e6 f86021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.h
    private final Integer f86022f;

    private q0(String typeUrl, x5.a objectIdentifier, com.google.crypto.tink.shaded.protobuf.u value, j5.c keyMaterialType, e6 outputPrefixType, @tb.h Integer idRequirement) {
        this.f86017a = typeUrl;
        this.f86018b = objectIdentifier;
        this.f86019c = value;
        this.f86020d = keyMaterialType;
        this.f86021e = outputPrefixType;
        this.f86022f = idRequirement;
    }

    public static q0 b(String typeUrl, com.google.crypto.tink.shaded.protobuf.u value, j5.c keyMaterialType, e6 outputPrefixType, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (outputPrefixType == e6.RAW) {
            if (idRequirement != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (idRequirement == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new q0(typeUrl, w0.b(typeUrl), value, keyMaterialType, outputPrefixType, idRequirement);
    }

    @Override // com.google.crypto.tink.internal.u0
    public x5.a a() {
        return this.f86018b;
    }

    @tb.h
    public Integer c() {
        return this.f86022f;
    }

    public j5.c d() {
        return this.f86020d;
    }

    public e6 e() {
        return this.f86021e;
    }

    public String f() {
        return this.f86017a;
    }

    public com.google.crypto.tink.shaded.protobuf.u g() {
        return this.f86019c;
    }
}