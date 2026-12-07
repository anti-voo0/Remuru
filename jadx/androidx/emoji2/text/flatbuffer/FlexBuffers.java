package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class FlexBuffers {
    public static final int A = 26;
    public static final int B = 36;
    private static final p C = new androidx.emoji2.text.flatbuffer.a(new byte[]{0}, 1);
    static final /* synthetic */ boolean D = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f45463a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f45464b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f45465c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f45466d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f45467e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f45468f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f45469g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f45470h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f45471i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f45472j = 9;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f45473k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f45474l = 11;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f45475m = 12;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f45476n = 13;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f45477o = 14;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f45478p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f45479q = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f45480r = 17;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f45481s = 18;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f45482t = 19;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f45483u = 20;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f45484v = 21;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f45485w = 22;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f45486x = 23;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f45487y = 24;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f45488z = 25;

    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String str) {
            super(str);
        }
    }

    public static class a extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final a f45489e = new a(FlexBuffers.C, 1, 1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ boolean f45490f = false;

        a(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        public static a d() {
            return f45489e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb2) {
            sb2.append('\"');
            sb2.append(this.f45494a.m(this.f45495b, b()));
            sb2.append('\"');
            return sb2;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.g
        public int b() {
            return this.f45503d;
        }

        public ByteBuffer c() {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f45494a.o());
            byteBufferWrap.position(this.f45495b);
            byteBufferWrap.limit(b() + this.f45495b);
            return byteBufferWrap.asReadOnlyBuffer().slice();
        }

        public byte e(int i10) {
            return this.f45494a.get(this.f45495b + i10);
        }

        public byte[] f() {
            int iB = b();
            byte[] bArr = new byte[iB];
            for (int i10 = 0; i10 < iB; i10++) {
                bArr[i10] = this.f45494a.get(this.f45495b + i10);
            }
            return bArr;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public String toString() {
            return this.f45494a.m(this.f45495b, b());
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final b f45491d = new b(FlexBuffers.C, 0, 0);

        b(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        public static b d() {
            return f45491d;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb2) {
            sb2.append(toString());
            return sb2;
        }

        int c(byte[] bArr) {
            byte b10;
            byte b11;
            int i10 = this.f45495b;
            int i11 = 0;
            do {
                b10 = this.f45494a.get(i10);
                b11 = bArr[i11];
                if (b10 == 0) {
                    return b10 - b11;
                }
                i10++;
                i11++;
                if (i11 == bArr.length) {
                    return b10 - b11;
                }
            } while (b10 == b11);
            return b10 - b11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f45495b == this.f45495b && bVar.f45496c == this.f45496c;
        }

        public int hashCode() {
            return this.f45495b ^ this.f45496c;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public String toString() {
            int i10 = this.f45495b;
            while (this.f45494a.get(i10) != 0) {
                i10++;
            }
            int i11 = this.f45495b;
            return this.f45494a.m(i11, i10 - i11);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f45492a;

        c(h hVar) {
            this.f45492a = hVar;
        }

        public b a(int i10) {
            if (i10 >= b()) {
                return b.f45491d;
            }
            h hVar = this.f45492a;
            int i11 = (i10 * hVar.f45496c) + hVar.f45495b;
            h hVar2 = this.f45492a;
            p pVar = hVar2.f45494a;
            return new b(pVar, FlexBuffers.i(pVar, i11, hVar2.f45496c), 1);
        }

        public int b() {
            return this.f45492a.b();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (int i10 = 0; i10 < this.f45492a.b(); i10++) {
                this.f45492a.d(i10).z(sb2);
                if (i10 != this.f45492a.b() - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("]");
            return sb2.toString();
        }
    }

    public static class d extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final d f45493f = new d(FlexBuffers.C, 1, 1);

        d(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        private int f(c cVar, byte[] bArr) {
            int iB = cVar.b() - 1;
            int i10 = 0;
            while (i10 <= iB) {
                int i11 = (i10 + iB) >>> 1;
                int iC = cVar.a(i11).c(bArr);
                if (iC < 0) {
                    i10 = i11 + 1;
                } else {
                    if (iC <= 0) {
                        return i11;
                    }
                    iB = i11 - 1;
                }
            }
            return -(i10 + 1);
        }

        public static d g() {
            return f45493f;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.j, androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb2) {
            sb2.append("{ ");
            c cVarJ = j();
            int iB = b();
            j jVarK = k();
            for (int i10 = 0; i10 < iB; i10++) {
                sb2.append('\"');
                sb2.append(cVarJ.a(i10).toString());
                sb2.append("\" : ");
                sb2.append(jVarK.d(i10).toString());
                if (i10 != iB - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(" }");
            return sb2;
        }

        public f h(String str) {
            return i(str.getBytes(StandardCharsets.UTF_8));
        }

        public f i(byte[] bArr) {
            c cVarJ = j();
            int iB = cVarJ.b();
            int iF = f(cVarJ, bArr);
            return (iF < 0 || iF >= iB) ? f.f45497f : d(iF);
        }

        public c j() {
            int i10 = this.f45495b - (this.f45496c * 3);
            p pVar = this.f45494a;
            int i11 = FlexBuffers.i(pVar, i10, this.f45496c);
            p pVar2 = this.f45494a;
            int i12 = this.f45496c;
            return new c(new h(pVar, i11, FlexBuffers.b(pVar2, i10 + i12, i12), 4));
        }

        public j k() {
            return new j(this.f45494a, this.f45495b, this.f45496c);
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        p f45494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f45495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f45496c;

        e(p pVar, int i10, int i11) {
            this.f45494a = pVar;
            this.f45495b = i10;
            this.f45496c = i11;
        }

        public abstract StringBuilder a(StringBuilder sb2);

        public String toString() {
            return a(new StringBuilder(128)).toString();
        }
    }

    public static class f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final f f45497f = new f(FlexBuffers.C, 0, 1, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f45498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f45499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f45501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45502e;

        f(p pVar, int i10, int i11, int i12) {
            this(pVar, i10, i11, 1 << (i12 & 3), i12 >> 2);
        }

        public a b() {
            if (!m() && !v()) {
                return a.d();
            }
            p pVar = this.f45498a;
            return new a(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
        }

        public boolean c() {
            return n() ? this.f45498a.get(this.f45499b) != 0 : j() != 0;
        }

        public double d() {
            int i10 = this.f45502e;
            if (i10 == 3) {
                return FlexBuffers.m(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 1) {
                return FlexBuffers.b(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 != 2) {
                if (i10 == 5) {
                    return Double.parseDouble(i());
                }
                if (i10 == 6) {
                    p pVar = this.f45498a;
                    return FlexBuffers.b(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
                }
                if (i10 == 7) {
                    p pVar2 = this.f45498a;
                    return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f45499b, this.f45500c), this.f45501d);
                }
                if (i10 == 8) {
                    p pVar3 = this.f45498a;
                    return FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f45499b, this.f45500c), this.f45501d);
                }
                if (i10 == 10) {
                    return k().b();
                }
                if (i10 != 26) {
                    return 0.0d;
                }
            }
            return FlexBuffers.p(this.f45498a, this.f45499b, this.f45500c);
        }

        public int e() {
            int i10 = this.f45502e;
            if (i10 == 1) {
                return FlexBuffers.b(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 2) {
                return (int) FlexBuffers.p(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 3) {
                return (int) FlexBuffers.m(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 5) {
                return Integer.parseInt(i());
            }
            if (i10 == 6) {
                p pVar = this.f45498a;
                return FlexBuffers.b(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
            }
            if (i10 == 7) {
                p pVar2 = this.f45498a;
                return (int) FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f45499b, this.f45500c), this.f45500c);
            }
            if (i10 == 8) {
                p pVar3 = this.f45498a;
                return (int) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f45499b, this.f45500c), this.f45501d);
            }
            if (i10 == 10) {
                return k().b();
            }
            if (i10 != 26) {
                return 0;
            }
            return FlexBuffers.b(this.f45498a, this.f45499b, this.f45500c);
        }

        public b f() {
            if (!r()) {
                return b.d();
            }
            p pVar = this.f45498a;
            return new b(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
        }

        public long g() {
            int i10 = this.f45502e;
            if (i10 == 1) {
                return FlexBuffers.o(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 2) {
                return FlexBuffers.p(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 3) {
                return (long) FlexBuffers.m(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 5) {
                try {
                    return Long.parseLong(i());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i10 == 6) {
                p pVar = this.f45498a;
                return FlexBuffers.o(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
            }
            if (i10 == 7) {
                p pVar2 = this.f45498a;
                return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f45499b, this.f45500c), this.f45500c);
            }
            if (i10 == 8) {
                p pVar3 = this.f45498a;
                return (long) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f45499b, this.f45500c), this.f45501d);
            }
            if (i10 == 10) {
                return k().b();
            }
            if (i10 != 26) {
                return 0L;
            }
            return FlexBuffers.b(this.f45498a, this.f45499b, this.f45500c);
        }

        public d h() {
            if (!s()) {
                return d.g();
            }
            p pVar = this.f45498a;
            return new d(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
        }

        public String i() {
            if (v()) {
                int i10 = FlexBuffers.i(this.f45498a, this.f45499b, this.f45500c);
                p pVar = this.f45498a;
                int i11 = this.f45501d;
                return this.f45498a.m(i10, (int) FlexBuffers.p(pVar, i10 - i11, i11));
            }
            if (!r()) {
                return "";
            }
            int i12 = FlexBuffers.i(this.f45498a, this.f45499b, this.f45501d);
            int i13 = i12;
            while (this.f45498a.get(i13) != 0) {
                i13++;
            }
            return this.f45498a.m(i12, i13 - i12);
        }

        public long j() {
            int i10 = this.f45502e;
            if (i10 == 2) {
                return FlexBuffers.p(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 1) {
                return FlexBuffers.o(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 3) {
                return (long) FlexBuffers.m(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 10) {
                return k().b();
            }
            if (i10 == 26) {
                return FlexBuffers.b(this.f45498a, this.f45499b, this.f45500c);
            }
            if (i10 == 5) {
                return Long.parseLong(i());
            }
            if (i10 == 6) {
                p pVar = this.f45498a;
                return FlexBuffers.o(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
            }
            if (i10 == 7) {
                p pVar2 = this.f45498a;
                return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f45499b, this.f45500c), this.f45501d);
            }
            if (i10 != 8) {
                return 0L;
            }
            p pVar3 = this.f45498a;
            return (long) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f45499b, this.f45500c), this.f45500c);
        }

        public j k() {
            if (y()) {
                p pVar = this.f45498a;
                return new j(pVar, FlexBuffers.i(pVar, this.f45499b, this.f45500c), this.f45501d);
            }
            int i10 = this.f45502e;
            if (i10 == 15) {
                p pVar2 = this.f45498a;
                return new h(pVar2, FlexBuffers.i(pVar2, this.f45499b, this.f45500c), this.f45501d, 4);
            }
            if (!FlexBuffers.k(i10)) {
                return j.c();
            }
            p pVar3 = this.f45498a;
            return new h(pVar3, FlexBuffers.i(pVar3, this.f45499b, this.f45500c), this.f45501d, this.f45502e - 10);
        }

        public int l() {
            return this.f45502e;
        }

        public boolean m() {
            return this.f45502e == 25;
        }

        public boolean n() {
            return this.f45502e == 26;
        }

        public boolean o() {
            int i10 = this.f45502e;
            return i10 == 3 || i10 == 8;
        }

        public boolean p() {
            int i10 = this.f45502e;
            return i10 == 1 || i10 == 6;
        }

        public boolean q() {
            return p() || x();
        }

        public boolean r() {
            return this.f45502e == 4;
        }

        public boolean s() {
            return this.f45502e == 9;
        }

        public boolean t() {
            return this.f45502e == 0;
        }

        public String toString() {
            return z(new StringBuilder(128)).toString();
        }

        public boolean u() {
            return q() || o();
        }

        public boolean v() {
            return this.f45502e == 5;
        }

        public boolean w() {
            return FlexBuffers.k(this.f45502e);
        }

        public boolean x() {
            int i10 = this.f45502e;
            return i10 == 2 || i10 == 7;
        }

        public boolean y() {
            int i10 = this.f45502e;
            return i10 == 10 || i10 == 9;
        }

        StringBuilder z(StringBuilder sb2) {
            int i10 = this.f45502e;
            if (i10 != 36) {
                switch (i10) {
                    case 0:
                        sb2.append("null");
                        return sb2;
                    case 1:
                    case 6:
                        sb2.append(g());
                        return sb2;
                    case 2:
                    case 7:
                        sb2.append(j());
                        return sb2;
                    case 3:
                    case 8:
                        sb2.append(d());
                        return sb2;
                    case 4:
                        b bVarF = f();
                        sb2.append('\"');
                        StringBuilder sbA = bVarF.a(sb2);
                        sbA.append('\"');
                        return sbA;
                    case 5:
                        sb2.append('\"');
                        sb2.append(i());
                        sb2.append('\"');
                        return sb2;
                    case 9:
                        return h().a(sb2);
                    case 10:
                        return k().a(sb2);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException("not_implemented:" + this.f45502e);
                    case 25:
                        return b().a(sb2);
                    case 26:
                        sb2.append(c());
                        return sb2;
                    default:
                        return sb2;
                }
            }
            sb2.append(k());
            return sb2;
        }

        f(p pVar, int i10, int i11, int i12, int i13) {
            this.f45498a = pVar;
            this.f45499b = i10;
            this.f45500c = i11;
            this.f45501d = i12;
            this.f45502e = i13;
        }
    }

    private static abstract class g extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final int f45503d;

        g(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
            this.f45503d = FlexBuffers.b(pVar, i10 - i11, i11);
        }

        public int b() {
            return this.f45503d;
        }
    }

    public static class h extends j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final h f45504g = new h(FlexBuffers.C, 1, 1, 1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f45505f;

        h(p pVar, int i10, int i11, int i12) {
            super(pVar, i10, i11);
            this.f45505f = i12;
        }

        public static h f() {
            return f45504g;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.j
        public f d(int i10) {
            if (i10 >= b()) {
                return f.f45497f;
            }
            return new f(this.f45494a, (i10 * this.f45496c) + this.f45495b, this.f45496c, 1, this.f45505f);
        }

        public int g() {
            return this.f45505f;
        }

        public boolean h() {
            return this == f45504g;
        }
    }

    static class i {
        i() {
        }

        static int a(byte b10) {
            return b10 & 255;
        }

        static long b(int i10) {
            return ((long) i10) & 4294967295L;
        }

        static int c(short s10) {
            return s10 & UShort.f107783d;
        }
    }

    public static class j extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final j f45506e = new j(FlexBuffers.C, 1, 1);

        j(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        public static j c() {
            return f45506e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public StringBuilder a(StringBuilder sb2) {
            sb2.append("[ ");
            int iB = b();
            for (int i10 = 0; i10 < iB; i10++) {
                d(i10).z(sb2);
                if (i10 != iB - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(" ]");
            return sb2;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.g
        public int b() {
            return this.f45503d;
        }

        public f d(int i10) {
            long jB = b();
            long j10 = i10;
            if (j10 >= jB) {
                return f.f45497f;
            }
            return new f(this.f45494a, (i10 * this.f45496c) + this.f45495b, this.f45496c, this.f45494a.get((int) ((jB * ((long) this.f45496c)) + ((long) this.f45495b) + j10)) & 255);
        }

        public boolean e() {
            return this == f45506e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.e
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    static int b(p pVar, int i10, int i11) {
        return (int) o(pVar, i10, i11);
    }

    public static f g(p pVar) {
        int iLimit = pVar.limit();
        byte b10 = pVar.get(iLimit - 1);
        int i10 = iLimit - 2;
        return new f(pVar, i10 - b10, b10, pVar.get(i10) & 255);
    }

    @Deprecated
    public static f h(ByteBuffer byteBuffer) {
        return g(byteBuffer.hasArray() ? new androidx.emoji2.text.flatbuffer.a(byteBuffer.array(), byteBuffer.limit()) : new androidx.emoji2.text.flatbuffer.d(byteBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(p pVar, int i10, int i11) {
        return (int) (((long) i10) - p(pVar, i10, i11));
    }

    static boolean j(int i10) {
        return i10 <= 3 || i10 == 26;
    }

    static boolean k(int i10) {
        return (i10 >= 11 && i10 <= 15) || i10 == 36;
    }

    static boolean l(int i10) {
        return (i10 >= 1 && i10 <= 4) || i10 == 26;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double m(p pVar, int i10, int i11) {
        if (i11 == 4) {
            return pVar.getFloat(i10);
        }
        if (i11 != 8) {
            return -1.0d;
        }
        return pVar.getDouble(i10);
    }

    private static int n(p pVar, int i10, int i11) {
        return (int) o(pVar, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long o(p pVar, int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = pVar.get(i10);
        } else if (i11 == 2) {
            i12 = pVar.getShort(i10);
        } else {
            if (i11 != 4) {
                if (i11 != 8) {
                    return -1L;
                }
                return pVar.getLong(i10);
            }
            i12 = pVar.getInt(i10);
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long p(p pVar, int i10, int i11) {
        if (i11 == 1) {
            return pVar.get(i10) & 255;
        }
        if (i11 == 2) {
            return pVar.getShort(i10) & UShort.f107783d;
        }
        if (i11 == 4) {
            return ((long) pVar.getInt(i10)) & 4294967295L;
        }
        if (i11 != 8) {
            return -1L;
        }
        return pVar.getLong(i10);
    }

    static int q(int i10, int i11) {
        if (i11 == 0) {
            return i10 + 10;
        }
        if (i11 == 2) {
            return i10 + 15;
        }
        if (i11 == 3) {
            return i10 + 18;
        }
        if (i11 != 4) {
            return 0;
        }
        return i10 + 21;
    }

    static int r(int i10) {
        return i10 - 10;
    }
}