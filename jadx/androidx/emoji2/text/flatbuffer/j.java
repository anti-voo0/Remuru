package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: compiled from: FlexBuffersBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f45539h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f45540i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f45541j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f45542k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f45543l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f45544m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f45545n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f45546o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f45547p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f45548q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final /* synthetic */ boolean f45549r = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f45550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f45551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Integer> f45552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, Integer> f45553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Comparator<b> f45556g;

    /* JADX INFO: compiled from: FlexBuffersBuilder.java */
    class a implements Comparator<b> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            byte b10;
            byte b11;
            int i10 = bVar.f45563e;
            int i11 = bVar2.f45563e;
            do {
                b10 = j.this.f45550a.get(i10);
                b11 = j.this.f45550a.get(i11);
                if (b10 == 0) {
                    return b10 - b11;
                }
                i10++;
                i11++;
            } while (b10 == b11);
            return b10 - b11;
        }
    }

    public j(int i10) {
        this(new androidx.emoji2.text.flatbuffer.a(i10), 1);
    }

    private void A(String str, long j10) {
        this.f45551b.add(b.w(u(str), j10));
    }

    static int E(long j10) {
        if (j10 <= 255) {
            return 0;
        }
        if (j10 <= 65535) {
            return 1;
        }
        return j10 <= (((long) (-1)) & 4294967295L) ? 2 : 3;
    }

    private void F(b bVar, int i10) {
        int i11 = bVar.f45559a;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                H(bVar.f45561c, i10);
                return;
            } else if (i11 != 26) {
                J(bVar.f45562d, i10);
                return;
            }
        }
        I(bVar.f45562d, i10);
    }

    private b G(int i10, byte[] bArr, int i11, boolean z10) {
        int iE = E(bArr.length);
        I(bArr.length, b(iE));
        int iJ = this.f45550a.j();
        this.f45550a.q(bArr, 0, bArr.length);
        if (z10) {
            this.f45550a.k((byte) 0);
        }
        return b.f(i10, iJ, i11, iE);
    }

    private void H(double d10, int i10) {
        if (i10 == 4) {
            this.f45550a.a((float) d10);
        } else if (i10 == 8) {
            this.f45550a.d(d10);
        }
    }

    private void I(long j10, int i10) {
        if (i10 == 1) {
            this.f45550a.k((byte) j10);
            return;
        }
        if (i10 == 2) {
            this.f45550a.e((short) j10);
        } else if (i10 == 4) {
            this.f45550a.b((int) j10);
        } else {
            if (i10 != 8) {
                return;
            }
            this.f45550a.c(j10);
        }
    }

    private void J(long j10, int i10) {
        I((int) (((long) this.f45550a.j()) - j10), i10);
    }

    private b K(int i10, String str) {
        return G(i10, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    private int b(int i10) {
        int i11 = 1 << i10;
        int iQ = b.q(this.f45550a.j(), i11);
        while (true) {
            int i12 = iQ - 1;
            if (iQ == 0) {
                return i11;
            }
            this.f45550a.k((byte) 0);
            iQ = i12;
        }
    }

    private b c(int i10, int i11) {
        long j10 = i11;
        int iMax = Math.max(0, E(j10));
        int i12 = i10;
        while (i12 < this.f45551b.size()) {
            int i13 = i12 + 1;
            iMax = Math.max(iMax, b.i(4, 0, this.f45551b.get(i12).f45563e, this.f45550a.j(), i13));
            i12 = i13;
        }
        int iB = b(iMax);
        I(j10, iB);
        int iJ = this.f45550a.j();
        while (i10 < this.f45551b.size()) {
            int i14 = this.f45551b.get(i10).f45563e;
            J(this.f45551b.get(i10).f45563e, iB);
            i10++;
        }
        return new b(-1, FlexBuffers.q(4, 0), iMax, iJ);
    }

    private b d(int i10, int i11, int i12, boolean z10, boolean z11, b bVar) {
        int i13;
        int iQ;
        int i14 = i12;
        long j10 = i14;
        int iMax = Math.max(0, E(j10));
        if (bVar != null) {
            iMax = Math.max(iMax, bVar.h(this.f45550a.j(), 0));
            i13 = 3;
        } else {
            i13 = 1;
        }
        int i15 = 4;
        int iMax2 = iMax;
        for (int i16 = i11; i16 < this.f45551b.size(); i16++) {
            iMax2 = Math.max(iMax2, this.f45551b.get(i16).h(this.f45550a.j(), i16 + i13));
            if (z10 && i16 == i11) {
                i15 = this.f45551b.get(i16).f45559a;
                if (!FlexBuffers.l(i15)) {
                    throw new FlexBuffers.FlexBufferException("TypedVector does not support this element type");
                }
            }
        }
        int i17 = i11;
        int iB = b(iMax2);
        if (bVar != null) {
            J(bVar.f45562d, iB);
            I(1 << bVar.f45560b, iB);
        }
        if (!z11) {
            I(j10, iB);
        }
        int iJ = this.f45550a.j();
        for (int i18 = i17; i18 < this.f45551b.size(); i18++) {
            F(this.f45551b.get(i18), iB);
        }
        if (!z10) {
            while (i17 < this.f45551b.size()) {
                this.f45550a.k(this.f45551b.get(i17).s(iMax2));
                i17++;
            }
        }
        if (bVar != null) {
            iQ = 9;
        } else if (z10) {
            if (!z11) {
                i14 = 0;
            }
            iQ = FlexBuffers.q(i15, i14);
        } else {
            iQ = 10;
        }
        return new b(i10, iQ, iMax2, iJ);
    }

    private int u(String str) {
        if (str == null) {
            return -1;
        }
        int iJ = this.f45550a.j();
        if ((this.f45554e & 1) == 0) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.f45550a.q(bytes, 0, bytes.length);
            this.f45550a.k((byte) 0);
            this.f45552c.put(str, Integer.valueOf(iJ));
            return iJ;
        }
        Integer num = this.f45552c.get(str);
        if (num != null) {
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        this.f45550a.q(bytes2, 0, bytes2.length);
        this.f45550a.k((byte) 0);
        this.f45552c.put(str, Integer.valueOf(iJ));
        return iJ;
    }

    private void z(String str, long j10) {
        int iU = u(str);
        int iE = E(j10);
        this.f45551b.add(iE == 0 ? b.x(iU, (int) j10) : iE == 1 ? b.u(iU, (int) j10) : iE == 2 ? b.v(iU, (int) j10) : b.w(iU, j10));
    }

    public void B(BigInteger bigInteger) {
        A(null, bigInteger.longValue());
    }

    public int C() {
        return this.f45551b.size();
    }

    public int D() {
        return this.f45551b.size();
    }

    public int e(String str, int i10) {
        int iU = u(str);
        ArrayList<b> arrayList = this.f45551b;
        Collections.sort(arrayList.subList(i10, arrayList.size()), this.f45556g);
        b bVarD = d(iU, i10, this.f45551b.size() - i10, false, false, c(i10, this.f45551b.size() - i10));
        while (this.f45551b.size() > i10) {
            this.f45551b.remove(r9.size() - 1);
        }
        this.f45551b.add(bVarD);
        return (int) bVarD.f45562d;
    }

    public int f(String str, int i10, boolean z10, boolean z11) {
        b bVarD = d(u(str), i10, this.f45551b.size() - i10, z10, z11, null);
        while (this.f45551b.size() > i10) {
            this.f45551b.remove(r9.size() - 1);
        }
        this.f45551b.add(bVarD);
        return (int) bVarD.f45562d;
    }

    public ByteBuffer g() {
        int iB = b(this.f45551b.get(0).h(this.f45550a.j(), 0));
        F(this.f45551b.get(0), iB);
        this.f45550a.k(b.c(this.f45551b.get(0)));
        this.f45550a.k((byte) iB);
        this.f45555f = true;
        return ByteBuffer.wrap(this.f45550a.o(), 0, this.f45550a.j());
    }

    public q h() {
        return this.f45550a;
    }

    public int i(String str, byte[] bArr) {
        b bVarG = G(u(str), bArr, 25, false);
        this.f45551b.add(bVarG);
        return (int) bVarG.f45562d;
    }

    public int j(byte[] bArr) {
        return i(null, bArr);
    }

    public void k(String str, boolean z10) {
        this.f45551b.add(b.g(u(str), z10));
    }

    public void l(boolean z10) {
        k(null, z10);
    }

    public void m(double d10) {
        o(null, d10);
    }

    public void n(float f10) {
        p(null, f10);
    }

    public void o(String str, double d10) {
        this.f45551b.add(b.k(u(str), d10));
    }

    public void p(String str, float f10) {
        this.f45551b.add(b.j(u(str), f10));
    }

    public void q(int i10) {
        s(null, i10);
    }

    public void r(long j10) {
        t(null, j10);
    }

    public void s(String str, int i10) {
        t(str, i10);
    }

    public void t(String str, long j10) {
        int iU = u(str);
        if (-128 <= j10 && j10 <= 127) {
            this.f45551b.add(b.o(iU, (int) j10));
            return;
        }
        if (-32768 <= j10 && j10 <= 32767) {
            this.f45551b.add(b.l(iU, (int) j10));
        } else if (-2147483648L > j10 || j10 > 2147483647L) {
            this.f45551b.add(b.n(iU, j10));
        } else {
            this.f45551b.add(b.m(iU, (int) j10));
        }
    }

    public int v(String str) {
        return w(null, str);
    }

    public int w(String str, String str2) {
        int iU = u(str);
        if ((this.f45554e & 2) == 0) {
            b bVarK = K(iU, str2);
            this.f45551b.add(bVarK);
            return (int) bVarK.f45562d;
        }
        Integer num = this.f45553d.get(str2);
        if (num != null) {
            this.f45551b.add(b.f(iU, num.intValue(), 5, E(str2.length())));
            return num.intValue();
        }
        b bVarK2 = K(iU, str2);
        this.f45553d.put(str2, Integer.valueOf((int) bVarK2.f45562d));
        this.f45551b.add(bVarK2);
        return (int) bVarK2.f45562d;
    }

    public void x(int i10) {
        z(null, i10);
    }

    public void y(long j10) {
        z(null, j10);
    }

    public j() {
        this(256);
    }

    @Deprecated
    public j(ByteBuffer byteBuffer, int i10) {
        this(new androidx.emoji2.text.flatbuffer.a(byteBuffer.array()), i10);
    }

    public j(q qVar, int i10) {
        this.f45551b = new ArrayList<>();
        this.f45552c = new HashMap<>();
        this.f45553d = new HashMap<>();
        this.f45555f = false;
        this.f45556g = new a();
        this.f45550a = qVar;
        this.f45554e = i10;
    }

    /* JADX INFO: compiled from: FlexBuffersBuilder.java */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ boolean f45558f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f45559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f45560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final double f45561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f45562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f45563e;

        b(int i10, int i11, int i12, long j10) {
            this.f45563e = i10;
            this.f45559a = i11;
            this.f45560b = i12;
            this.f45562d = j10;
            this.f45561c = Double.MIN_VALUE;
        }

        static byte c(b bVar) {
            return bVar.s(0);
        }

        static b f(int i10, int i11, int i12, int i13) {
            return new b(i10, i12, i13, i11);
        }

        static b g(int i10, boolean z10) {
            return new b(i10, 26, 0, z10 ? 1L : 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h(int i10, int i11) {
            return i(this.f45559a, this.f45560b, this.f45562d, i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int i(int i10, int i11, long j10, int i12, int i13) {
            if (FlexBuffers.j(i10)) {
                return i11;
            }
            for (int i14 = 1; i14 <= 32; i14 *= 2) {
                int iE = j.E((int) (((long) ((i13 * i14) + (q(i12, i14) + i12))) - j10));
                if ((1 << iE) == i14) {
                    return iE;
                }
            }
            return 3;
        }

        static b j(int i10, float f10) {
            return new b(i10, 3, 2, f10);
        }

        static b k(int i10, double d10) {
            return new b(i10, 3, 3, d10);
        }

        static b l(int i10, int i11) {
            return new b(i10, 1, 1, i11);
        }

        static b m(int i10, int i11) {
            return new b(i10, 1, 2, i11);
        }

        static b n(int i10, long j10) {
            return new b(i10, 1, 3, j10);
        }

        static b o(int i10, int i11) {
            return new b(i10, 1, 0, i11);
        }

        private static byte p(int i10, int i11) {
            return (byte) (i10 | (i11 << 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int q(int i10, int i11) {
            return ((~i10) + 1) & (i11 - 1);
        }

        private byte r() {
            return s(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte s(int i10) {
            return p(t(i10), this.f45559a);
        }

        private int t(int i10) {
            return FlexBuffers.j(this.f45559a) ? Math.max(this.f45560b, i10) : this.f45560b;
        }

        static b u(int i10, int i11) {
            return new b(i10, 2, 1, i11);
        }

        static b v(int i10, int i11) {
            return new b(i10, 2, 2, i11);
        }

        static b w(int i10, long j10) {
            return new b(i10, 2, 3, j10);
        }

        static b x(int i10, int i11) {
            return new b(i10, 2, 0, i11);
        }

        b(int i10, int i11, int i12, double d10) {
            this.f45563e = i10;
            this.f45559a = i11;
            this.f45560b = i12;
            this.f45561c = d10;
            this.f45562d = Long.MIN_VALUE;
        }
    }

    public j(ByteBuffer byteBuffer) {
        this(byteBuffer, 1);
    }
}