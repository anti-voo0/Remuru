package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.h2;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class a0 implements m3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f86744g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f86745h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f86746i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z f86747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f86749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f86750f = 0;

    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86751a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86751a = iArr;
            try {
                iArr[w4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86751a[w4.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86751a[w4.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86751a[w4.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86751a[w4.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86751a[w4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86751a[w4.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86751a[w4.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86751a[w4.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86751a[w4.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86751a[w4.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86751a[w4.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f86751a[w4.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f86751a[w4.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f86751a[w4.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f86751a[w4.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f86751a[w4.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private a0(z input) {
        r1.e(input, "input");
        this.f86747c = input;
        input.f87214d = this;
    }

    public static a0 U(z input) {
        a0 a0Var = input.f87214d;
        return a0Var != null ? a0Var : new a0(input);
    }

    private <T> void V(T target, o3<T> schema, u0 extensionRegistry) throws IOException {
        int i10 = this.f86749e;
        this.f86749e = ((this.f86748d >>> 3) << 3) | 4;
        try {
            schema.g(target, this, extensionRegistry);
            if (this.f86748d == this.f86749e) {
            } else {
                throw InvalidProtocolBufferException.i();
            }
        } finally {
            this.f86749e = i10;
        }
    }

    private <T> void W(T target, o3<T> schema, u0 extensionRegistry) throws IOException {
        int iA0 = this.f86747c.a0();
        z zVar = this.f86747c;
        if (zVar.f87211a >= zVar.f87212b) {
            throw InvalidProtocolBufferException.j();
        }
        int iU = zVar.u(iA0);
        this.f86747c.f87211a++;
        schema.g(target, this, extensionRegistry);
        this.f86747c.a(0);
        r5.f87211a--;
        this.f86747c.t(iU);
    }

    private Object X(w4.b fieldType, Class<?> messageType, u0 extensionRegistry) throws IOException {
        switch (a.f86751a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(w());
            case 2:
                return g();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(d());
            case 5:
                return Integer.valueOf(E());
            case 6:
                return Long.valueOf(u());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(B());
            case 9:
                return Long.valueOf(t());
            case 10:
                return R(messageType, extensionRegistry);
            case 11:
                return Integer.valueOf(H());
            case 12:
                return Long.valueOf(b());
            case 13:
                return Integer.valueOf(e());
            case 14:
                return Long.valueOf(F());
            case 15:
                return I();
            case 16:
                return Integer.valueOf(c());
            case 17:
                return Long.valueOf(i());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private <T> T Y(o3<T> schema, u0 extensionRegistry) throws IOException {
        T tE = schema.e();
        V(tE, schema, extensionRegistry);
        schema.c(tE);
        return tE;
    }

    private <T> T Z(o3<T> schema, u0 extensionRegistry) throws IOException {
        T tE = schema.e();
        W(tE, schema, extensionRegistry);
        schema.c(tE);
        return tE;
    }

    private void b0(int expectedPosition) throws IOException {
        if (this.f86747c.i() != expectedPosition) {
            throw InvalidProtocolBufferException.n();
        }
    }

    private void c0(int requiredWireType) throws IOException {
        if ((this.f86748d & 7) != requiredWireType) {
            throw InvalidProtocolBufferException.f();
        }
    }

    private void d0(int bytes) throws IOException {
        if ((bytes & 3) != 0) {
            throw InvalidProtocolBufferException.i();
        }
    }

    private void e0(int bytes) throws IOException {
        if ((bytes & 7) != 0) {
            throw InvalidProtocolBufferException.i();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void A(List<String> target) throws IOException {
        a0(target, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int B() throws IOException {
        c0(0);
        return this.f86747c.G();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void C(List<Long> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof f2)) {
            int i10 = this.f86748d & 7;
            if (i10 == 1) {
                do {
                    target.add(Long.valueOf(this.f86747c.C()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iA0 = this.f86747c.a0();
            e0(iA0);
            int i11 = this.f86747c.i() + iA0;
            do {
                target.add(Long.valueOf(this.f86747c.C()));
            } while (this.f86747c.i() < i11);
            return;
        }
        f2 f2Var = (f2) target;
        int i12 = this.f86748d & 7;
        if (i12 == 1) {
            do {
                f2Var.H(this.f86747c.C());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int iA02 = this.f86747c.a0();
        e0(iA02);
        int i13 = this.f86747c.i() + iA02;
        do {
            f2Var.H(this.f86747c.C());
        } while (this.f86747c.i() < i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void D(List<Integer> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Integer.valueOf(this.f86747c.a0()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Integer.valueOf(this.f86747c.a0()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        q1 q1Var = (q1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                q1Var.d0(this.f86747c.a0());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            q1Var.d0(this.f86747c.a0());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int E() throws IOException {
        c0(5);
        return this.f86747c.B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public long F() throws IOException {
        c0(0);
        return this.f86747c.W();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public String G() throws IOException {
        c0(2);
        return this.f86747c.X();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int H() throws IOException {
        c0(5);
        return this.f86747c.T();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public String I() throws IOException {
        c0(2);
        return this.f86747c.Y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public <T> void J(T target, o3<T> schema, u0 extensionRegistry) throws IOException {
        c0(3);
        V(target, schema, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    @Deprecated
    public <T> T K(o3<T> o3Var, u0 u0Var) throws IOException {
        c0(3);
        return (T) Y(o3Var, u0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    @Deprecated
    public <T> T L(Class<T> clazz, u0 extensionRegistry) throws IOException {
        c0(3);
        o3<T> o3VarI = i3.a().i(clazz);
        T tE = o3VarI.e();
        V(tE, o3VarI, extensionRegistry);
        o3VarI.c(tE);
        return tE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f86747c.t(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.m3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <K, V> void M(Map<K, V> target, h2.b<K, V> metadata, u0 extensionRegistry) throws IOException {
        c0(2);
        int iU = this.f86747c.u(this.f86747c.a0());
        Object objX = metadata.f86847b;
        Object objX2 = metadata.f86849d;
        while (true) {
            try {
                int iM = m();
                if (iM == Integer.MAX_VALUE || this.f86747c.j()) {
                    break;
                }
                if (iM == 1) {
                    objX = X(metadata.f86846a, null, null);
                } else if (iM != 2) {
                    try {
                        if (!q()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!q()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objX2 = X(metadata.f86848c, metadata.f86849d.getClass(), extensionRegistry);
                }
            } catch (Throwable th) {
                this.f86747c.t(iU);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public <T> void N(List<T> target, o3<T> schema, u0 extensionRegistry) throws IOException {
        int iZ;
        int i10 = this.f86748d;
        if ((i10 & 7) != 2) {
            throw InvalidProtocolBufferException.f();
        }
        do {
            target.add(Z(schema, extensionRegistry));
            if (this.f86747c.j() || this.f86750f != 0) {
                return;
            } else {
                iZ = this.f86747c.Z();
            }
        } while (iZ == i10);
        this.f86750f = iZ;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public <T> T O(o3<T> o3Var, u0 u0Var) throws IOException {
        c0(2);
        return (T) Z(o3Var, u0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public <T> void P(List<T> target, Class<T> targetType, u0 extensionRegistry) throws IOException {
        N(target, i3.a().i(targetType), extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public <T> void Q(T target, o3<T> schema, u0 extensionRegistry) throws IOException {
        c0(2);
        W(target, schema, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public <T> T R(Class<T> clazz, u0 extensionRegistry) throws IOException {
        c0(2);
        o3<T> o3VarI = i3.a().i(clazz);
        T tE = o3VarI.e();
        W(tE, o3VarI, extensionRegistry);
        o3VarI.c(tE);
        return tE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    @Deprecated
    public <T> void S(List<T> target, Class<T> targetType, u0 extensionRegistry) throws IOException {
        T(target, i3.a().i(targetType), extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.m3
    @Deprecated
    public <T> void T(List<T> target, o3<T> schema, u0 extensionRegistry) throws IOException {
        int iZ;
        int i10 = this.f86748d;
        if ((i10 & 7) != 3) {
            throw InvalidProtocolBufferException.f();
        }
        do {
            target.add(Y(schema, extensionRegistry));
            if (this.f86747c.j() || this.f86750f != 0) {
                return;
            } else {
                iZ = this.f86747c.Z();
            }
        } while (iZ == i10);
        this.f86750f = iZ;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void a(List<Long> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof f2)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Long.valueOf(this.f86747c.W()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Long.valueOf(this.f86747c.W()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        f2 f2Var = (f2) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                f2Var.H(this.f86747c.W());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            f2Var.H(this.f86747c.W());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    public void a0(List<String> target, boolean requireUtf8) throws IOException {
        int iZ;
        int iZ2;
        if ((this.f86748d & 7) != 2) {
            throw InvalidProtocolBufferException.f();
        }
        if (!(target instanceof z1) || requireUtf8) {
            do {
                target.add(requireUtf8 ? I() : G());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ = this.f86747c.Z();
                }
            } while (iZ == this.f86748d);
            this.f86750f = iZ;
            return;
        }
        z1 z1Var = (z1) target;
        do {
            z1Var.p2(g());
            if (this.f86747c.j()) {
                return;
            } else {
                iZ2 = this.f86747c.Z();
            }
        } while (iZ2 == this.f86748d);
        this.f86750f = iZ2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public long b() throws IOException {
        c0(1);
        return this.f86747c.U();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int c() throws IOException {
        c0(0);
        return this.f86747c.a0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int d() throws IOException {
        c0(0);
        return this.f86747c.A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int e() throws IOException {
        c0(0);
        return this.f86747c.V();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void f(List<Boolean> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Boolean.valueOf(this.f86747c.v()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Boolean.valueOf(this.f86747c.v()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        q qVar = (q) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                qVar.C(this.f86747c.v());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            qVar.C(this.f86747c.v());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public u g() throws IOException {
        c0(2);
        return this.f86747c.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int getTag() {
        return this.f86748d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void h(List<Integer> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Integer.valueOf(this.f86747c.V()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Integer.valueOf(this.f86747c.V()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        q1 q1Var = (q1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                q1Var.d0(this.f86747c.V());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            q1Var.d0(this.f86747c.V());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public long i() throws IOException {
        c0(0);
        return this.f86747c.b0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void j(List<Long> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof f2)) {
            int i10 = this.f86748d & 7;
            if (i10 == 1) {
                do {
                    target.add(Long.valueOf(this.f86747c.U()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iA0 = this.f86747c.a0();
            e0(iA0);
            int i11 = this.f86747c.i() + iA0;
            do {
                target.add(Long.valueOf(this.f86747c.U()));
            } while (this.f86747c.i() < i11);
            return;
        }
        f2 f2Var = (f2) target;
        int i12 = this.f86748d & 7;
        if (i12 == 1) {
            do {
                f2Var.H(this.f86747c.U());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int iA02 = this.f86747c.a0();
        e0(iA02);
        int i13 = this.f86747c.i() + iA02;
        do {
            f2Var.H(this.f86747c.U());
        } while (this.f86747c.i() < i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void k(List<Integer> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Integer.valueOf(this.f86747c.G()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Integer.valueOf(this.f86747c.G()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        q1 q1Var = (q1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                q1Var.d0(this.f86747c.G());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            q1Var.d0(this.f86747c.G());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void l(List<Integer> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 2) {
                int iA0 = this.f86747c.a0();
                d0(iA0);
                int i11 = this.f86747c.i() + iA0;
                do {
                    target.add(Integer.valueOf(this.f86747c.B()));
                } while (this.f86747c.i() < i11);
                return;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                target.add(Integer.valueOf(this.f86747c.B()));
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ = this.f86747c.Z();
                }
            } while (iZ == this.f86748d);
            this.f86750f = iZ;
            return;
        }
        q1 q1Var = (q1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 2) {
            int iA02 = this.f86747c.a0();
            d0(iA02);
            int i13 = this.f86747c.i() + iA02;
            do {
                q1Var.d0(this.f86747c.B());
            } while (this.f86747c.i() < i13);
            return;
        }
        if (i12 != 5) {
            throw InvalidProtocolBufferException.f();
        }
        do {
            q1Var.d0(this.f86747c.B());
            if (this.f86747c.j()) {
                return;
            } else {
                iZ2 = this.f86747c.Z();
            }
        } while (iZ2 == this.f86748d);
        this.f86750f = iZ2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public int m() throws IOException {
        int i10 = this.f86750f;
        if (i10 != 0) {
            this.f86748d = i10;
            this.f86750f = 0;
        } else {
            this.f86748d = this.f86747c.Z();
        }
        int i11 = this.f86748d;
        if (i11 == 0 || i11 == this.f86749e) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void n(List<String> target) throws IOException {
        a0(target, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void o(List<Float> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof g1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 2) {
                int iA0 = this.f86747c.a0();
                d0(iA0);
                int i11 = this.f86747c.i() + iA0;
                do {
                    target.add(Float.valueOf(this.f86747c.D()));
                } while (this.f86747c.i() < i11);
                return;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                target.add(Float.valueOf(this.f86747c.D()));
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ = this.f86747c.Z();
                }
            } while (iZ == this.f86748d);
            this.f86750f = iZ;
            return;
        }
        g1 g1Var = (g1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 2) {
            int iA02 = this.f86747c.a0();
            d0(iA02);
            int i13 = this.f86747c.i() + iA02;
            do {
                g1Var.P(this.f86747c.D());
            } while (this.f86747c.i() < i13);
            return;
        }
        if (i12 != 5) {
            throw InvalidProtocolBufferException.f();
        }
        do {
            g1Var.P(this.f86747c.D());
            if (this.f86747c.j()) {
                return;
            } else {
                iZ2 = this.f86747c.Z();
            }
        } while (iZ2 == this.f86748d);
        this.f86750f = iZ2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public boolean p() {
        return this.f86747c.g0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public boolean q() throws IOException {
        int i10;
        if (this.f86747c.j() || (i10 = this.f86748d) == this.f86749e) {
            return false;
        }
        return this.f86747c.h0(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void r(List<u> target) throws IOException {
        int iZ;
        if ((this.f86748d & 7) != 2) {
            throw InvalidProtocolBufferException.f();
        }
        do {
            target.add(g());
            if (this.f86747c.j()) {
                return;
            } else {
                iZ = this.f86747c.Z();
            }
        } while (iZ == this.f86748d);
        this.f86750f = iZ;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public double readDouble() throws IOException {
        c0(1);
        return this.f86747c.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public float readFloat() throws IOException {
        c0(5);
        return this.f86747c.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void s(List<Double> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof e0)) {
            int i10 = this.f86748d & 7;
            if (i10 == 1) {
                do {
                    target.add(Double.valueOf(this.f86747c.z()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iA0 = this.f86747c.a0();
            e0(iA0);
            int i11 = this.f86747c.i() + iA0;
            do {
                target.add(Double.valueOf(this.f86747c.z()));
            } while (this.f86747c.i() < i11);
            return;
        }
        e0 e0Var = (e0) target;
        int i12 = this.f86748d & 7;
        if (i12 == 1) {
            do {
                e0Var.L(this.f86747c.z());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int iA02 = this.f86747c.a0();
        e0(iA02);
        int i13 = this.f86747c.i() + iA02;
        do {
            e0Var.L(this.f86747c.z());
        } while (this.f86747c.i() < i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public long t() throws IOException {
        c0(0);
        return this.f86747c.H();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public long u() throws IOException {
        c0(1);
        return this.f86747c.C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void v(List<Integer> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 2) {
                int iA0 = this.f86747c.a0();
                d0(iA0);
                int i11 = this.f86747c.i() + iA0;
                do {
                    target.add(Integer.valueOf(this.f86747c.T()));
                } while (this.f86747c.i() < i11);
                return;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                target.add(Integer.valueOf(this.f86747c.T()));
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ = this.f86747c.Z();
                }
            } while (iZ == this.f86748d);
            this.f86750f = iZ;
            return;
        }
        q1 q1Var = (q1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 2) {
            int iA02 = this.f86747c.a0();
            d0(iA02);
            int i13 = this.f86747c.i() + iA02;
            do {
                q1Var.d0(this.f86747c.T());
            } while (this.f86747c.i() < i13);
            return;
        }
        if (i12 != 5) {
            throw InvalidProtocolBufferException.f();
        }
        do {
            q1Var.d0(this.f86747c.T());
            if (this.f86747c.j()) {
                return;
            } else {
                iZ2 = this.f86747c.Z();
            }
        } while (iZ2 == this.f86748d);
        this.f86750f = iZ2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public boolean w() throws IOException {
        c0(0);
        return this.f86747c.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void x(List<Long> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof f2)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Long.valueOf(this.f86747c.b0()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Long.valueOf(this.f86747c.b0()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        f2 f2Var = (f2) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                f2Var.H(this.f86747c.b0());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            f2Var.H(this.f86747c.b0());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void y(List<Long> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof f2)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Long.valueOf(this.f86747c.H()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Long.valueOf(this.f86747c.H()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        f2 f2Var = (f2) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                f2Var.H(this.f86747c.H());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            f2Var.H(this.f86747c.H());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public void z(List<Integer> target) throws IOException {
        int iZ;
        int iZ2;
        if (!(target instanceof q1)) {
            int i10 = this.f86748d & 7;
            if (i10 == 0) {
                do {
                    target.add(Integer.valueOf(this.f86747c.A()));
                    if (this.f86747c.j()) {
                        return;
                    } else {
                        iZ = this.f86747c.Z();
                    }
                } while (iZ == this.f86748d);
                this.f86750f = iZ;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int i11 = this.f86747c.i() + this.f86747c.a0();
            do {
                target.add(Integer.valueOf(this.f86747c.A()));
            } while (this.f86747c.i() < i11);
            b0(i11);
            return;
        }
        q1 q1Var = (q1) target;
        int i12 = this.f86748d & 7;
        if (i12 == 0) {
            do {
                q1Var.d0(this.f86747c.A());
                if (this.f86747c.j()) {
                    return;
                } else {
                    iZ2 = this.f86747c.Z();
                }
            } while (iZ2 == this.f86748d);
            this.f86750f = iZ2;
            return;
        }
        if (i12 != 2) {
            throw InvalidProtocolBufferException.f();
        }
        int i13 = this.f86747c.i() + this.f86747c.a0();
        do {
            q1Var.d0(this.f86747c.A());
        } while (this.f86747c.i() < i13);
        b0(i13);
    }
}