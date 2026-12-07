package com.google.crypto.tink.tinkkey;

import com.google.crypto.tink.a2;
import com.google.crypto.tink.b1;
import com.google.crypto.tink.internal.l;
import com.google.crypto.tink.internal.p;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import y5.j;

/* JADX INFO: compiled from: KeyHandle.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f88048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f88049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88050c;

    /* JADX INFO: compiled from: KeyHandle.java */
    public enum a {
        ENABLED,
        DISABLED,
        DESTROYED
    }

    private b(d key) {
        this.f88048a = key;
        this.f88049b = a.ENABLED;
        this.f88050c = w0.f();
    }

    private void a(com.google.crypto.tink.tinkkey.a access) throws GeneralSecurityException {
        if (i() && !access.a()) {
            throw new GeneralSecurityException("No access");
        }
    }

    public static b b(j5 keyData, b1.b opt) {
        return new b(new w5.b(keyData, opt));
    }

    public static b c(d key, com.google.crypto.tink.tinkkey.a access) throws GeneralSecurityException {
        b bVar = new b(key);
        bVar.a(access);
        return bVar;
    }

    public static b d(b1 keyTemplate) throws GeneralSecurityException {
        return new b(new w5.b(j(keyTemplate), p.b(p.d(keyTemplate).e0())));
    }

    private static j5 j(b1 keyTemplate) throws GeneralSecurityException {
        try {
            m5 m5VarPa = m5.pa(a2.b(keyTemplate.i()), u0.d());
            z0<?> z0VarC = l.d().c(m5VarPa.r());
            if (l.d().g(m5VarPa.r())) {
                return z0VarC.e(m5VarPa.getValue());
            }
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + m5VarPa.r());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Failed to parse serialized parameters", e10);
        }
    }

    public int e() {
        return this.f88050c;
    }

    public d f(com.google.crypto.tink.tinkkey.a access) throws GeneralSecurityException {
        a(access);
        return this.f88048a;
    }

    public b1 g() {
        this.f88048a.b();
        throw null;
    }

    public a h() {
        return this.f88049b;
    }

    public boolean i() {
        return this.f88048a.a();
    }

    protected b(d key, a status, int keyId) {
        this.f88048a = key;
        this.f88049b = status;
        this.f88050c = keyId;
    }
}