package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes2.dex */
final class m3 extends w {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int[] f44922n = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f44923o = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f44925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f44926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f44927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f44928m;

    /* JADX INFO: compiled from: RopeByteString.java */
    class a extends w.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f44929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w.g f44930b = b();

        a() {
            this.f44929a = new c(m3.this, null);
        }

        private w.g b() {
            if (this.f44929a.hasNext()) {
                return this.f44929a.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f44930b != null;
        }

        @Override // androidx.datastore.preferences.protobuf.w.g
        public byte x() {
            w.g gVar = this.f44930b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            byte bX = gVar.x();
            if (!this.f44930b.hasNext()) {
                this.f44930b = b();
            }
            return bX;
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static final class c implements Iterator<w.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<m3> f44933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w.i f44934b;

        /* synthetic */ c(w wVar, a aVar) {
            this(wVar);
        }

        private w.i a(w wVar) {
            while (wVar instanceof m3) {
                m3 m3Var = (m3) wVar;
                this.f44933a.push(m3Var);
                wVar = m3Var.f44925j;
            }
            return (w.i) wVar;
        }

        private w.i b() {
            w.i iVarA;
            do {
                ArrayDeque<m3> arrayDeque = this.f44933a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                iVarA = a(this.f44933a.pop().f44926k);
            } while (iVarA.isEmpty());
            return iVarA;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public w.i next() {
            w.i iVar = this.f44934b;
            if (iVar == null) {
                throw new NoSuchElementException();
            }
            this.f44934b = b();
            return iVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f44934b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(w wVar) {
            if (!(wVar instanceof m3)) {
                this.f44933a = null;
                this.f44934b = (w.i) wVar;
                return;
            }
            m3 m3Var = (m3) wVar;
            ArrayDeque<m3> arrayDeque = new ArrayDeque<>(m3Var.J());
            this.f44933a = arrayDeque;
            arrayDeque.push(m3Var);
            this.f44934b = a(m3Var.f44925j);
        }
    }

    /* synthetic */ m3(w wVar, w wVar2, a aVar) {
        this(wVar, wVar2);
    }

    static w I0(w wVar, w wVar2) {
        if (wVar2.size() == 0) {
            return wVar;
        }
        if (wVar.size() == 0) {
            return wVar2;
        }
        int size = wVar2.size() + wVar.size();
        if (size < 128) {
            return J0(wVar, wVar2);
        }
        if (wVar instanceof m3) {
            m3 m3Var = (m3) wVar;
            if (wVar2.size() + m3Var.f44926k.size() < 128) {
                return new m3(m3Var.f44925j, J0(m3Var.f44926k, wVar2));
            }
            if (m3Var.f44925j.J() > m3Var.f44926k.J() && m3Var.f44928m > wVar2.J()) {
                return new m3(m3Var.f44925j, new m3(m3Var.f44926k, wVar2));
            }
        }
        return size >= f44922n[Math.max(wVar.J(), wVar2.J()) + 1] ? new m3(wVar, wVar2) : new b(null).b(wVar, wVar2);
    }

    private static w J0(w wVar, w wVar2) {
        int size = wVar.size();
        int size2 = wVar2.size();
        byte[] bArr = new byte[size + size2];
        wVar.F(bArr, 0, 0, size);
        wVar2.F(bArr, 0, size, size2);
        return new w.j(bArr);
    }

    private boolean K0(w wVar) {
        a aVar = null;
        c cVar = new c(this, aVar);
        w.i next = cVar.next();
        c cVar2 = new c(wVar, aVar);
        w.i next2 = cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = next.size() - i10;
            int size2 = next2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? next.G0(next2, i11, iMin) : next2.G0(next, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f44924i;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i10 = 0;
                next = cVar.next();
            } else {
                i10 += iMin;
                next = next;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    static m3 L0(w wVar, w wVar2) {
        return new m3(wVar, wVar2);
    }

    private void N0(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public void B(ByteBuffer byteBuffer) {
        this.f44925j.B(byteBuffer);
        this.f44926k.B(byteBuffer);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    void B0(v vVar) throws IOException {
        this.f44925j.B0(vVar);
        this.f44926k.B0(vVar);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public void C0(OutputStream outputStream) throws IOException {
        this.f44925j.C0(outputStream);
        this.f44926k.C0(outputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    void E0(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        int i13 = this.f44927l;
        if (i12 <= i13) {
            this.f44925j.E0(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f44926k.E0(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f44925j.E0(outputStream, i10, i14);
            this.f44926k.E0(outputStream, 0, i11 - i14);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w
    void F0(v vVar) throws IOException {
        this.f44926k.F0(vVar);
        this.f44925j.F0(vVar);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected void G(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f44927l;
        if (i13 <= i14) {
            this.f44925j.G(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f44926k.G(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f44925j.G(bArr, i10, i11, i15);
            this.f44926k.G(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected int J() {
        return this.f44928m;
    }

    @Override // androidx.datastore.preferences.protobuf.w
    byte M(int i10) {
        int i11 = this.f44927l;
        return i10 < i11 ? this.f44925j.M(i10) : this.f44926k.M(i10 - i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected boolean O() {
        return this.f44924i >= f44922n[this.f44928m];
    }

    Object O0() {
        return new w.j(p0());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public boolean Q() {
        int iE0 = this.f44925j.e0(0, 0, this.f44927l);
        w wVar = this.f44926k;
        return wVar.e0(iE0, 0, wVar.size()) == 0;
    }

    @Override // androidx.datastore.preferences.protobuf.w
    /* JADX INFO: renamed from: S */
    public w.g iterator() {
        return new a();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public z U() {
        return z.k(new d(), 4096);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public InputStream X() {
        return new d();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public ByteBuffer c() {
        return ByteBuffer.wrap(p0()).asReadOnlyBuffer();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected int c0(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f44927l;
        if (i13 <= i14) {
            return this.f44925j.c0(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f44926k.c0(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f44926k.c0(this.f44925j.c0(i10, i11, i15), 0, i12 - i15);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public List<ByteBuffer> e() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().c());
        }
        return arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected int e0(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f44927l;
        if (i13 <= i14) {
            return this.f44925j.e0(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f44926k.e0(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f44926k.e0(this.f44925j.e0(i10, i11, i15), 0, i12 - i15);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f44924i != wVar.size()) {
            return false;
        }
        if (this.f44924i == 0) {
            return true;
        }
        int iF0 = f0();
        int iF02 = wVar.f0();
        if (iF0 == 0 || iF02 == 0 || iF0 == iF02) {
            return K0(wVar);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public byte i(int i10) {
        w.j(i10, this.f44924i);
        return M(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.w, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public w o0(int i10, int i11) {
        int iL = w.l(i10, i11, this.f44924i);
        if (iL == 0) {
            return w.f45174e;
        }
        if (iL == this.f44924i) {
            return this;
        }
        int i12 = this.f44927l;
        return i11 <= i12 ? this.f44925j.o0(i10, i11) : i10 >= i12 ? this.f44926k.o0(i10 - i12, i11 - i12) : new m3(this.f44925j.n0(i10), this.f44926k.o0(0, i11 - this.f44927l));
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public int size() {
        return this.f44924i;
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected String u0(Charset charset) {
        return new String(p0(), charset);
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<w> f44932a;

        private b() {
            this.f44932a = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public w b(w wVar, w wVar2) {
            c(wVar);
            c(wVar2);
            w wVarPop = this.f44932a.pop();
            while (!this.f44932a.isEmpty()) {
                wVarPop = new m3(this.f44932a.pop(), wVarPop, null);
            }
            return wVarPop;
        }

        private void c(w wVar) {
            if (wVar.O()) {
                e(wVar);
                return;
            }
            if (!(wVar instanceof m3)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + wVar.getClass());
            }
            m3 m3Var = (m3) wVar;
            c(m3Var.f44925j);
            c(m3Var.f44926k);
        }

        private int d(int i10) {
            int iBinarySearch = Arrays.binarySearch(m3.f44922n, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(w wVar) {
            a aVar;
            int iD = d(wVar.size());
            int[] iArr = m3.f44922n;
            int i10 = iArr[iD + 1];
            if (this.f44932a.isEmpty() || this.f44932a.peek().size() >= i10) {
                this.f44932a.push(wVar);
                return;
            }
            int i11 = iArr[iD];
            w wVarPop = this.f44932a.pop();
            while (true) {
                aVar = null;
                if (this.f44932a.isEmpty() || this.f44932a.peek().size() >= i11) {
                    break;
                } else {
                    wVarPop = new m3(this.f44932a.pop(), wVarPop, aVar);
                }
            }
            m3 m3Var = new m3(wVarPop, wVar, aVar);
            while (!this.f44932a.isEmpty()) {
                if (this.f44932a.peek().size() >= m3.f44922n[d(m3Var.size()) + 1]) {
                    break;
                } else {
                    m3Var = new m3(this.f44932a.pop(), m3Var, aVar);
                }
            }
            this.f44932a.push(m3Var);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private m3(w wVar, w wVar2) {
        this.f44925j = wVar;
        this.f44926k = wVar2;
        int size = wVar.size();
        this.f44927l = size;
        this.f44924i = wVar2.size() + size;
        this.f44928m = Math.max(wVar.J(), wVar2.J()) + 1;
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private class d extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f44935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w.i f44936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f44937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f44938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f44939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f44940f;

        public d() {
            b();
        }

        private void a() {
            if (this.f44936b != null) {
                int i10 = this.f44938d;
                int i11 = this.f44937c;
                if (i10 == i11) {
                    this.f44939e += i11;
                    this.f44938d = 0;
                    if (!this.f44935a.hasNext()) {
                        this.f44936b = null;
                        this.f44937c = 0;
                    } else {
                        w.i next = this.f44935a.next();
                        this.f44936b = next;
                        this.f44937c = next.size();
                    }
                }
            }
        }

        private void b() {
            c cVar = new c(m3.this, null);
            this.f44935a = cVar;
            w.i next = cVar.next();
            this.f44936b = next;
            this.f44937c = next.size();
            this.f44938d = 0;
            this.f44939e = 0;
        }

        private int c(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (true) {
                if (i12 <= 0) {
                    break;
                }
                a();
                if (this.f44936b != null) {
                    int iMin = Math.min(this.f44937c - this.f44938d, i12);
                    if (bArr != null) {
                        this.f44936b.F(bArr, this.f44938d, i10, iMin);
                        i10 += iMin;
                    }
                    this.f44938d += iMin;
                    i12 -= iMin;
                } else if (i12 == i11) {
                    return -1;
                }
            }
            return i11 - i12;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return m3.this.size() - (this.f44939e + this.f44938d);
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f44940f = this.f44939e + this.f44938d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            return c(bArr, i10, i11);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            b();
            c(null, 0, this.f44940f);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return c(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            a();
            w.i iVar = this.f44936b;
            if (iVar == null) {
                return -1;
            }
            int i10 = this.f44938d;
            this.f44938d = i10 + 1;
            return iVar.i(i10) & 255;
        }
    }
}