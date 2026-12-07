package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.y4;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f86968f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final o4 f86969g = new o4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f86971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f86972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f86974e;

    private o4() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int minCapacity) {
        int[] iArr = this.f86971b;
        if (minCapacity > iArr.length) {
            int i10 = this.f86970a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= minCapacity) {
                minCapacity = i11;
            }
            if (minCapacity < 8) {
                minCapacity = 8;
            }
            this.f86971b = Arrays.copyOf(iArr, minCapacity);
            this.f86972c = Arrays.copyOf(this.f86972c, minCapacity);
        }
    }

    public static o4 c() {
        return f86969g;
    }

    private static int f(int[] tags, int count) {
        int i10 = 17;
        for (int i11 = 0; i11 < count; i11++) {
            i10 = (i10 * 31) + tags[i11];
        }
        return i10;
    }

    private static int g(Object[] objects, int count) {
        int iHashCode = 17;
        for (int i10 = 0; i10 < count; i10++) {
            iHashCode = (iHashCode * 31) + objects[i10].hashCode();
        }
        return iHashCode;
    }

    private o4 j(final z input) throws IOException {
        int iZ;
        do {
            iZ = input.Z();
            if (iZ == 0) {
                break;
            }
        } while (i(iZ, input));
        return this;
    }

    static o4 n(o4 first, o4 second) {
        int i10 = first.f86970a + second.f86970a;
        int[] iArrCopyOf = Arrays.copyOf(first.f86971b, i10);
        System.arraycopy(second.f86971b, 0, iArrCopyOf, first.f86970a, second.f86970a);
        Object[] objArrCopyOf = Arrays.copyOf(first.f86972c, i10);
        System.arraycopy(second.f86972c, 0, objArrCopyOf, first.f86970a, second.f86970a);
        return new o4(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static o4 o() {
        return new o4();
    }

    private static boolean p(Object[] objects1, Object[] objects2, int count) {
        for (int i10 = 0; i10 < count; i10++) {
            if (!objects1[i10].equals(objects2[i10])) {
                return false;
            }
        }
        return true;
    }

    private static boolean s(int[] tags1, int[] tags2, int count) {
        for (int i10 = 0; i10 < count; i10++) {
            if (tags1[i10] != tags2[i10]) {
                return false;
            }
        }
        return true;
    }

    private static void v(int tag, Object object, y4 writer) throws IOException {
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            writer.F(i10, ((Long) object).longValue());
            return;
        }
        if (i11 == 1) {
            writer.n(i10, ((Long) object).longValue());
            return;
        }
        if (i11 == 2) {
            writer.S(i10, (u) object);
            return;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.f());
            }
            writer.c(i10, ((Integer) object).intValue());
        } else if (writer.D() == y4.a.ASCENDING) {
            writer.r(i10);
            ((o4) object).x(writer);
            writer.t(i10);
        } else {
            writer.t(i10);
            ((o4) object).x(writer);
            writer.r(i10);
        }
    }

    void a() {
        if (!this.f86974e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iA1;
        int i10 = this.f86973d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f86970a; i11++) {
            int i12 = this.f86971b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iA1 = CodedOutputStream.a1(i13, ((Long) this.f86972c[i11]).longValue());
            } else if (i14 == 1) {
                iA1 = CodedOutputStream.o0(i13, ((Long) this.f86972c[i11]).longValue());
            } else if (i14 == 2) {
                iA1 = CodedOutputStream.g0(i13, (u) this.f86972c[i11]);
            } else if (i14 == 3) {
                iD = ((o4) this.f86972c[i11]).d() + (CodedOutputStream.X0(i13) * 2) + iD;
            } else {
                if (i14 != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.f());
                }
                iA1 = CodedOutputStream.m0(i13, ((Integer) this.f86972c[i11]).intValue());
            }
            iD = iA1 + iD;
        }
        this.f86973d = iD;
        return iD;
    }

    public int e() {
        int i10 = this.f86973d;
        if (i10 != -1) {
            return i10;
        }
        int iK0 = 0;
        for (int i11 = 0; i11 < this.f86970a; i11++) {
            iK0 += CodedOutputStream.K0(this.f86971b[i11] >>> 3, (u) this.f86972c[i11]);
        }
        this.f86973d = iK0;
        return iK0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        int i10 = this.f86970a;
        return i10 == o4Var.f86970a && s(this.f86971b, o4Var.f86971b, i10) && p(this.f86972c, o4Var.f86972c, this.f86970a);
    }

    public void h() {
        if (this.f86974e) {
            this.f86974e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f86970a;
        return ((((527 + i10) * 31) + f(this.f86971b, i10)) * 31) + g(this.f86972c, this.f86970a);
    }

    boolean i(final int tag, final z input) throws IOException {
        a();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            r(tag, Long.valueOf(input.H()));
            return true;
        }
        if (i11 == 1) {
            r(tag, Long.valueOf(input.C()));
            return true;
        }
        if (i11 == 2) {
            r(tag, input.y());
            return true;
        }
        if (i11 == 3) {
            o4 o4Var = new o4();
            o4Var.j(input);
            input.a((i10 << 3) | 4);
            r(tag, o4Var);
            return true;
        }
        if (i11 == 4) {
            return false;
        }
        if (i11 != 5) {
            throw InvalidProtocolBufferException.f();
        }
        r(tag, Integer.valueOf(input.B()));
        return true;
    }

    @x
    o4 k(o4 other) {
        if (other.equals(f86969g)) {
            return this;
        }
        a();
        int i10 = this.f86970a + other.f86970a;
        b(i10);
        System.arraycopy(other.f86971b, 0, this.f86971b, this.f86970a, other.f86970a);
        System.arraycopy(other.f86972c, 0, this.f86972c, this.f86970a, other.f86970a);
        this.f86970a = i10;
        return this;
    }

    o4 l(final int fieldNumber, final u value) {
        a();
        if (fieldNumber == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        r((fieldNumber << 3) | 2, value);
        return this;
    }

    o4 m(int fieldNumber, int value) {
        a();
        if (fieldNumber == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        r(fieldNumber << 3, Long.valueOf(value));
        return this;
    }

    final void q(StringBuilder buffer, int indent) {
        for (int i10 = 0; i10 < this.f86970a; i10++) {
            q2.d(buffer, indent, String.valueOf(this.f86971b[i10] >>> 3), this.f86972c[i10]);
        }
    }

    void r(int tag, Object value) {
        a();
        b(this.f86970a + 1);
        int[] iArr = this.f86971b;
        int i10 = this.f86970a;
        iArr[i10] = tag;
        this.f86972c[i10] = value;
        this.f86970a = i10 + 1;
    }

    public void t(CodedOutputStream output) throws IOException {
        for (int i10 = 0; i10 < this.f86970a; i10++) {
            output.Y1(this.f86971b[i10] >>> 3, (u) this.f86972c[i10]);
        }
    }

    void u(y4 writer) throws IOException {
        if (writer.D() == y4.a.DESCENDING) {
            for (int i10 = this.f86970a - 1; i10 >= 0; i10--) {
                writer.b(this.f86971b[i10] >>> 3, this.f86972c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f86970a; i11++) {
            writer.b(this.f86971b[i11] >>> 3, this.f86972c[i11]);
        }
    }

    public void w(CodedOutputStream output) throws IOException {
        for (int i10 = 0; i10 < this.f86970a; i10++) {
            int i11 = this.f86971b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                output.f(i12, ((Long) this.f86972c[i10]).longValue());
            } else if (i13 == 1) {
                output.n(i12, ((Long) this.f86972c[i10]).longValue());
            } else if (i13 == 2) {
                output.S(i12, (u) this.f86972c[i10]);
            } else if (i13 == 3) {
                output.g2(i12, 3);
                ((o4) this.f86972c[i10]).w(output);
                output.g2(i12, 4);
            } else {
                if (i13 != 5) {
                    throw InvalidProtocolBufferException.f();
                }
                output.c(i12, ((Integer) this.f86972c[i10]).intValue());
            }
        }
    }

    public void x(y4 writer) throws IOException {
        if (this.f86970a == 0) {
            return;
        }
        if (writer.D() == y4.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f86970a; i10++) {
                v(this.f86971b[i10], this.f86972c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f86970a - 1; i11 >= 0; i11--) {
            v(this.f86971b[i11], this.f86972c[i11], writer);
        }
    }

    private o4(int count, int[] tags, Object[] objects, boolean isMutable) {
        this.f86973d = -1;
        this.f86970a = count;
        this.f86971b = tags;
        this.f86972c = objects;
        this.f86974e = isMutable;
    }
}