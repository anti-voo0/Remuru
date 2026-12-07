package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes5.dex */
public class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f87193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u0 f87194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile o2 f87195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile u f87196d;

    public x1(u0 extensionRegistry, u bytes) {
        a(extensionRegistry, bytes);
        this.f87194b = extensionRegistry;
        this.f87193a = bytes;
    }

    private static void a(u0 extensionRegistry, u bytes) {
        if (extensionRegistry == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (bytes == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static x1 e(o2 value) {
        x1 x1Var = new x1();
        x1Var.m(value);
        return x1Var;
    }

    private static o2 j(o2 value, u otherBytes, u0 extensionRegistry) {
        try {
            return value.u1().v5(otherBytes, extensionRegistry).build();
        } catch (InvalidProtocolBufferException unused) {
            return value;
        }
    }

    public void b() {
        this.f87193a = null;
        this.f87195c = null;
        this.f87196d = null;
    }

    public boolean c() {
        u uVar = this.f87196d;
        u uVar2 = u.f87125f;
        if (uVar == uVar2) {
            return true;
        }
        if (this.f87195c != null) {
            return false;
        }
        u uVar3 = this.f87193a;
        return uVar3 == null || uVar3 == uVar2;
    }

    protected void d(o2 defaultInstance) {
        if (this.f87195c != null) {
            return;
        }
        synchronized (this) {
            if (this.f87195c != null) {
                return;
            }
            try {
                if (this.f87193a != null) {
                    this.f87195c = defaultInstance.p2().n(this.f87193a, this.f87194b);
                    this.f87196d = this.f87193a;
                } else {
                    this.f87195c = defaultInstance;
                    this.f87196d = u.f87125f;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f87195c = defaultInstance;
                this.f87196d = u.f87125f;
            }
        }
    }

    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) o10;
        o2 o2Var = this.f87195c;
        o2 o2Var2 = x1Var.f87195c;
        return (o2Var == null && o2Var2 == null) ? n().equals(x1Var.n()) : (o2Var == null || o2Var2 == null) ? o2Var != null ? o2Var.equals(x1Var.g(o2Var.U0())) : g(o2Var2.U0()).equals(o2Var2) : o2Var.equals(o2Var2);
    }

    public int f() {
        if (this.f87196d != null) {
            return this.f87196d.size();
        }
        u uVar = this.f87193a;
        if (uVar != null) {
            return uVar.size();
        }
        if (this.f87195c != null) {
            return this.f87195c.F1();
        }
        return 0;
    }

    public o2 g(o2 defaultInstance) {
        d(defaultInstance);
        return this.f87195c;
    }

    public void h(x1 other) {
        u uVar;
        if (other.c()) {
            return;
        }
        if (c()) {
            k(other);
            return;
        }
        if (this.f87194b == null) {
            this.f87194b = other.f87194b;
        }
        u uVar2 = this.f87193a;
        if (uVar2 != null && (uVar = other.f87193a) != null) {
            this.f87193a = uVar2.m(uVar);
            return;
        }
        if (this.f87195c == null && other.f87195c != null) {
            m(j(other.f87195c, this.f87193a, this.f87194b));
        } else if (this.f87195c == null || other.f87195c != null) {
            m(this.f87195c.u1().Z7(other.f87195c).build());
        } else {
            m(j(this.f87195c, other.f87193a, other.f87194b));
        }
    }

    public int hashCode() {
        return 1;
    }

    public void i(z input, u0 extensionRegistry) throws IOException {
        if (c()) {
            l(input.y(), extensionRegistry);
            return;
        }
        if (this.f87194b == null) {
            this.f87194b = extensionRegistry;
        }
        u uVar = this.f87193a;
        if (uVar != null) {
            l(uVar.m(input.y()), this.f87194b);
        } else {
            try {
                m(this.f87195c.u1().r7(input, extensionRegistry).build());
            } catch (InvalidProtocolBufferException unused) {
            }
        }
    }

    public void k(x1 other) {
        this.f87193a = other.f87193a;
        this.f87195c = other.f87195c;
        this.f87196d = other.f87196d;
        u0 u0Var = other.f87194b;
        if (u0Var != null) {
            this.f87194b = u0Var;
        }
    }

    public void l(u bytes, u0 extensionRegistry) {
        a(extensionRegistry, bytes);
        this.f87193a = bytes;
        this.f87194b = extensionRegistry;
        this.f87195c = null;
        this.f87196d = null;
    }

    public o2 m(o2 value) {
        o2 o2Var = this.f87195c;
        this.f87193a = null;
        this.f87196d = null;
        this.f87195c = value;
        return o2Var;
    }

    public u n() {
        if (this.f87196d != null) {
            return this.f87196d;
        }
        u uVar = this.f87193a;
        if (uVar != null) {
            return uVar;
        }
        synchronized (this) {
            try {
                if (this.f87196d != null) {
                    return this.f87196d;
                }
                if (this.f87195c == null) {
                    this.f87196d = u.f87125f;
                } else {
                    this.f87196d = this.f87195c.z1();
                }
                return this.f87196d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o(y4 writer, int fieldNumber) throws IOException {
        if (this.f87196d != null) {
            writer.S(fieldNumber, this.f87196d);
            return;
        }
        u uVar = this.f87193a;
        if (uVar != null) {
            writer.S(fieldNumber, uVar);
        } else if (this.f87195c != null) {
            writer.E(fieldNumber, this.f87195c);
        } else {
            writer.S(fieldNumber, u.f87125f);
        }
    }

    public x1() {
    }
}