package com.google.crypto.tink;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.q5;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: KeysetManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ub.a("this")
    private final q5.b f85647a;

    private g1(q5.b val) {
        this.f85647a = val;
    }

    private synchronized q5.c f(j5 keyData, e6 outputPrefixType) throws GeneralSecurityException {
        q5.c.a aVarHa;
        int iN = n();
        if (outputPrefixType == e6.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        aVarHa = q5.c.ha();
        aVarHa.w9(keyData);
        aVarHa.x9(iN);
        aVarHa.A9(l5.ENABLED);
        aVarHa.y9(outputPrefixType);
        return aVarHa.build();
    }

    private synchronized boolean l(int keyId) {
        Iterator<q5.c> it = this.f85647a.b7().iterator();
        while (it.hasNext()) {
            if (it.next().E1() == keyId) {
                return true;
            }
        }
        return false;
    }

    private synchronized q5.c m(m5 keyTemplate) throws GeneralSecurityException {
        return f(u1.q(keyTemplate), keyTemplate.e0());
    }

    private synchronized int n() {
        int iF;
        iF = com.google.crypto.tink.internal.w0.f();
        while (l(iF)) {
            iF = com.google.crypto.tink.internal.w0.f();
        }
        return iF;
    }

    public static g1 r() {
        return new g1(q5.ha());
    }

    public static g1 s(f1 val) {
        return new g1(val.y().u1());
    }

    @y5.a
    public synchronized g1 a(b1 keyTemplate) throws GeneralSecurityException {
        e(keyTemplate.f(), false);
        return this;
    }

    @y5.a
    public synchronized g1 b(m5 keyTemplate) throws GeneralSecurityException {
        e(keyTemplate, false);
        return this;
    }

    @Deprecated
    @y5.a
    public synchronized g1 c(com.google.crypto.tink.tinkkey.b keyHandle) throws GeneralSecurityException {
        try {
            w5.b bVar = (w5.b) keyHandle.f(com.google.crypto.tink.tinkkey.c.a());
            if (l(keyHandle.e())) {
                throw new GeneralSecurityException("Trying to add a key with an ID already contained in the keyset.");
            }
            q5.b bVar2 = this.f85647a;
            q5.c.a aVarHa = q5.c.ha();
            aVarHa.w9(bVar.d());
            aVarHa.x9(keyHandle.e());
            aVarHa.A9(com.google.crypto.tink.internal.o.b(keyHandle.h()));
            aVarHa.y9(b1.j(bVar.c()));
            bVar2.u9(aVarHa.build());
        } catch (ClassCastException e10) {
            throw new UnsupportedOperationException("KeyHandles which contain TinkKeys that are not ProtoKeys are not yet supported.", e10);
        }
        return this;
    }

    @Deprecated
    @y5.a
    public synchronized g1 d(com.google.crypto.tink.tinkkey.b keyHandle, com.google.crypto.tink.tinkkey.a access) throws GeneralSecurityException {
        c(keyHandle);
        return this;
    }

    @y5.a
    public synchronized int e(m5 keyTemplate, boolean asPrimary) throws GeneralSecurityException {
        q5.c cVarM;
        try {
            cVarM = m(keyTemplate);
            this.f85647a.u9(cVarM);
            if (asPrimary) {
                this.f85647a.A9(cVarM.E1());
            }
        } catch (Throwable th) {
            throw th;
        }
        return cVarM.E1();
    }

    @y5.a
    public synchronized g1 g(int keyId) throws GeneralSecurityException {
        if (keyId == this.f85647a.h2()) {
            throw new GeneralSecurityException("cannot delete the primary key");
        }
        for (int i10 = 0; i10 < this.f85647a.u4(); i10++) {
            if (this.f85647a.g0(i10).E1() == keyId) {
                this.f85647a.x9(i10);
            }
        }
        throw new GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    @y5.a
    public synchronized g1 h(int keyId) throws GeneralSecurityException {
        try {
            if (keyId == this.f85647a.h2()) {
                throw new GeneralSecurityException("cannot destroy the primary key");
            }
            for (int i10 = 0; i10 < this.f85647a.u4(); i10++) {
                q5.c cVarG0 = this.f85647a.g0(i10);
                if (cVarG0.E1() == keyId) {
                    if (cVarG0.getStatus() != l5.ENABLED && cVarG0.getStatus() != l5.DISABLED && cVarG0.getStatus() != l5.DESTROYED) {
                        throw new GeneralSecurityException("cannot destroy key with id " + keyId);
                    }
                    q5.b bVar = this.f85647a;
                    q5.c.a aVarU1 = cVarG0.u1();
                    aVarU1.A9(l5.DESTROYED);
                    aVarU1.q9();
                    bVar.z9(i10, aVarU1.build());
                }
            }
            throw new GeneralSecurityException("key not found: " + keyId);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @y5.a
    public synchronized g1 i(int keyId) throws GeneralSecurityException {
        try {
            if (keyId == this.f85647a.h2()) {
                throw new GeneralSecurityException("cannot disable the primary key");
            }
            for (int i10 = 0; i10 < this.f85647a.u4(); i10++) {
                q5.c cVarG0 = this.f85647a.g0(i10);
                if (cVarG0.E1() == keyId) {
                    if (cVarG0.getStatus() != l5.ENABLED && cVarG0.getStatus() != l5.DISABLED) {
                        throw new GeneralSecurityException("cannot disable key with id " + keyId);
                    }
                    q5.b bVar = this.f85647a;
                    q5.c.a aVarU1 = cVarG0.u1();
                    aVarU1.A9(l5.DISABLED);
                    bVar.z9(i10, aVarU1.build());
                }
            }
            throw new GeneralSecurityException("key not found: " + keyId);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @y5.a
    public synchronized g1 j(int keyId) throws GeneralSecurityException {
        for (int i10 = 0; i10 < this.f85647a.u4(); i10++) {
            try {
                q5.c cVarG0 = this.f85647a.g0(i10);
                if (cVarG0.E1() == keyId) {
                    l5 status = cVarG0.getStatus();
                    l5 l5Var = l5.ENABLED;
                    if (status != l5Var && cVarG0.getStatus() != l5.DISABLED) {
                        throw new GeneralSecurityException("cannot enable key with id " + keyId);
                    }
                    q5.b bVar = this.f85647a;
                    q5.c.a aVarU1 = cVarG0.u1();
                    aVarU1.A9(l5Var);
                    bVar.z9(i10, aVarU1.build());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        throw new GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    public synchronized f1 k() throws GeneralSecurityException {
        return f1.o(this.f85647a.build());
    }

    @y5.l(replacement = "this.setPrimary(keyId)")
    @y5.a
    public synchronized g1 o(int keyId) throws GeneralSecurityException {
        q(keyId);
        return this;
    }

    @y5.a
    public synchronized g1 p(m5 keyTemplate) throws GeneralSecurityException {
        e(keyTemplate, true);
        return this;
    }

    @y5.a
    public synchronized g1 q(int keyId) throws GeneralSecurityException {
        for (int i10 = 0; i10 < this.f85647a.u4(); i10++) {
            q5.c cVarG0 = this.f85647a.g0(i10);
            if (cVarG0.E1() == keyId) {
                if (!cVarG0.getStatus().equals(l5.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + keyId);
                }
                this.f85647a.A9(keyId);
            }
        }
        throw new GeneralSecurityException("key not found: " + keyId);
        return this;
    }
}