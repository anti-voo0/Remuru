package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.e1;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.l;
import com.google.crypto.tink.shaded.protobuf.w1;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class s2<T> implements o3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f87080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n4<?, ?> f87081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f87082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v0<?> f87083d;

    private s2(n4<?, ?> unknownFieldSchema, v0<?> extensionSchema, o2 defaultInstance) {
        this.f87081b = unknownFieldSchema;
        this.f87082c = extensionSchema.e(defaultInstance);
        this.f87083d = extensionSchema;
        this.f87080a = defaultInstance;
    }

    private <UT, UB> int i(n4<UT, UB> schema, T message) {
        return schema.i(schema.g(message));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends e1.c<ET>> void j(n4<UT, UB> unknownFieldSchema, v0<ET> extensionSchema, T message, m3 reader, u0 extensionRegistry) throws Throwable {
        n4<UT, UB> n4Var;
        UB ubF = unknownFieldSchema.f(message);
        Object objD = extensionSchema.d(message);
        while (reader.m() != Integer.MAX_VALUE) {
            try {
                n4Var = unknownFieldSchema;
                v0<ET> v0Var = extensionSchema;
                m3 m3Var = reader;
                u0 u0Var = extensionRegistry;
                try {
                    if (!l(m3Var, u0Var, v0Var, objD, n4Var, ubF)) {
                        n4Var.o(message, ubF);
                        return;
                    }
                    reader = m3Var;
                    extensionRegistry = u0Var;
                    extensionSchema = v0Var;
                    unknownFieldSchema = n4Var;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    n4Var.o(message, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                n4Var = unknownFieldSchema;
            }
        }
        unknownFieldSchema.o(message, ubF);
    }

    static <T> s2<T> k(n4<?, ?> unknownFieldSchema, v0<?> extensionSchema, o2 defaultInstance) {
        return new s2<>(unknownFieldSchema, extensionSchema, defaultInstance);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends e1.c<ET>> boolean l(m3 reader, u0 extensionRegistry, v0<ET> extensionSchema, e1<ET> extensions, n4<UT, UB> unknownFieldSchema, UB unknownFields) throws IOException {
        int tag = reader.getTag();
        int iC = 0;
        if (tag != w4.f87186q) {
            if ((tag & 7) != 2) {
                return reader.q();
            }
            Object objB = extensionSchema.b(extensionRegistry, this.f87080a, tag >>> 3);
            if (objB == null) {
                return unknownFieldSchema.m(unknownFields, reader, 0);
            }
            extensionSchema.h(reader, objB, extensionRegistry, extensions);
            return true;
        }
        Object objB2 = null;
        u uVarG = null;
        while (reader.m() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == w4.f87188s) {
                iC = reader.c();
                objB2 = extensionSchema.b(extensionRegistry, this.f87080a, iC);
            } else if (tag2 == w4.f87189t) {
                if (objB2 != null) {
                    extensionSchema.h(reader, objB2, extensionRegistry, extensions);
                } else {
                    uVarG = reader.g();
                }
            } else if (!reader.q()) {
                break;
            }
        }
        if (reader.getTag() != w4.f87187r) {
            throw InvalidProtocolBufferException.c();
        }
        if (uVarG != null) {
            if (objB2 != null) {
                extensionSchema.i(uVarG, objB2, extensionRegistry, extensions);
                return true;
            }
            unknownFieldSchema.d(unknownFields, iC, uVarG);
        }
        return true;
    }

    private <UT, UB> void m(n4<UT, UB> unknownFieldSchema, T message, y4 writer) throws IOException {
        unknownFieldSchema.t(unknownFieldSchema.g(message), writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void a(T message, T other) {
        q3.J(this.f87081b, message, other);
        if (this.f87082c) {
            q3.H(this.f87083d, message, other);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public final boolean b(T message) {
        return this.f87083d.c(message).E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void c(T message) {
        this.f87081b.j(message);
        this.f87083d.f(message);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public int d(T message) {
        int i10 = i(this.f87081b, message);
        return this.f87082c ? i10 + this.f87083d.c(message).v() : i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public T e() {
        o2 o2Var = this.f87080a;
        return o2Var instanceof k1 ? (T) ((k1) o2Var).r9() : (T) o2Var.N1().J1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public boolean equals(T message, T other) {
        if (!this.f87081b.g(message).equals(this.f87081b.g(other))) {
            return false;
        }
        if (this.f87082c) {
            return this.f87083d.c(message).equals(this.f87083d.c(other));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7 A[EDGE_INSN: B:62:0x00c7->B:34:0x00c7 BREAK  A[LOOP:1: B:17:0x006b->B:65:0x006b], SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(T message, byte[] data, int position, int limit, l.b registers) throws IOException {
        int iJ;
        k1 k1Var = (k1) message;
        o4 o4VarO = k1Var.unknownFields;
        if (o4VarO == o4.c()) {
            o4VarO = o4.o();
            k1Var.unknownFields = o4VarO;
        }
        o4 o4Var = o4VarO;
        e1<k1.g> e1VarQ9 = ((k1.e) message).Q9();
        k1.h hVar = null;
        while (position < limit) {
            int iJ2 = l.J(data, position, registers);
            int i10 = registers.f86887a;
            if (i10 == w4.f87186q) {
                int i11 = limit;
                l.b bVar = registers;
                int i12 = 0;
                u uVar = null;
                while (true) {
                    if (iJ2 >= i11) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = l.J(data, iJ2, bVar);
                    int i13 = bVar.f86887a;
                    int i14 = i13 >>> 3;
                    int i15 = i13 & 7;
                    if (i14 != 2) {
                        if (i14 == 3) {
                            if (hVar != null) {
                                iJ2 = l.q(i3.a().i(hVar.c().getClass()), data, iJ, i11, bVar);
                                e1VarQ9.P(hVar.f86879d, bVar.f86889c);
                            } else if (i15 == 2) {
                                iJ2 = l.c(data, iJ, bVar);
                                uVar = (u) bVar.f86889c;
                            }
                        }
                        if (i13 != w4.f87187r) {
                            break;
                        } else {
                            iJ2 = l.R(i13, data, iJ, i11, bVar);
                        }
                    } else if (i15 == 0) {
                        iJ2 = l.J(data, iJ, bVar);
                        i12 = bVar.f86887a;
                        hVar = (k1.h) this.f87083d.b(bVar.f86890d, this.f87080a, i12);
                    } else if (i13 != w4.f87187r) {
                    }
                }
                if (uVar != null) {
                    o4Var.r((i12 << 3) | 2, uVar);
                }
                position = iJ;
                limit = i11;
                registers = bVar;
            } else if ((i10 & 7) == 2) {
                hVar = (k1.h) this.f87083d.b(registers.f86890d, this.f87080a, i10 >>> 3);
                if (hVar != null) {
                    position = l.q(i3.a().i(hVar.c().getClass()), data, iJ2, limit, registers);
                    e1VarQ9.P(hVar.f86879d, registers.f86889c);
                } else {
                    position = l.H(i10, data, iJ2, limit, o4Var, registers);
                }
            } else {
                position = l.R(i10, data, iJ2, limit, registers);
            }
        }
        if (position != limit) {
            throw InvalidProtocolBufferException.i();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void g(T message, m3 reader, u0 extensionRegistry) throws Throwable {
        j(this.f87081b, this.f87083d, message, reader, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void h(T message, y4 writer) throws IOException {
        Iterator itI = this.f87083d.c(message).I();
        while (itI.hasNext()) {
            Map.Entry entry = (Map.Entry) itI.next();
            e1.c cVar = (e1.c) entry.getKey();
            if (cVar.n0() != w4.c.MESSAGE || cVar.o0() || cVar.p0()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof w1.b) {
                writer.b(cVar.getNumber(), ((w1.b) entry).a().n());
            } else {
                writer.b(cVar.getNumber(), entry.getValue());
            }
        }
        m(this.f87081b, message, writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public int hashCode(T message) {
        int iHashCode = this.f87081b.g(message).hashCode();
        return this.f87082c ? (iHashCode * 53) + this.f87083d.c(message).hashCode() : iHashCode;
    }
}