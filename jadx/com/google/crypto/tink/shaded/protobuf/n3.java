package com.google.crypto.tink.shaded.protobuf;

import androidx.constraintlayout.core.motion.utils.v;
import com.google.crypto.tink.shaded.protobuf.u;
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
/* JADX INFO: loaded from: classes5.dex */
final class n3 extends u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int[] f86944o = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, v.e.f39447z, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f86945p = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f86946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u f86947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final u f86948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f86949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f86950n;

    /* JADX INFO: compiled from: RopeByteString.java */
    class a extends u.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f86951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        u.g f86952b = b();

        a() {
            this.f86951a = new c(n3.this, null);
        }

        private u.g b() {
            if (this.f86951a.hasNext()) {
                return this.f86951a.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86952b != null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.g
        public byte x() {
            u.g gVar = this.f86952b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            byte bX = gVar.x();
            if (!this.f86952b.hasNext()) {
                this.f86952b = b();
            }
            return bX;
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static final class c implements Iterator<u.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<n3> f86955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u.i f86956b;

        /* synthetic */ c(u uVar, a aVar) {
            this(uVar);
        }

        private u.i a(u root) {
            while (root instanceof n3) {
                n3 n3Var = (n3) root;
                this.f86955a.push(n3Var);
                root = n3Var.f86947k;
            }
            return (u.i) root;
        }

        private u.i b() {
            u.i iVarA;
            do {
                ArrayDeque<n3> arrayDeque = this.f86955a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                iVarA = a(this.f86955a.pop().f86948l);
            } while (iVarA.isEmpty());
            return iVarA;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public u.i next() {
            u.i iVar = this.f86956b;
            if (iVar == null) {
                throw new NoSuchElementException();
            }
            this.f86956b = b();
            return iVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86956b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(u root) {
            if (!(root instanceof n3)) {
                this.f86955a = null;
                this.f86956b = (u.i) root;
                return;
            }
            n3 n3Var = (n3) root;
            ArrayDeque<n3> arrayDeque = new ArrayDeque<>(n3Var.Q());
            this.f86955a = arrayDeque;
            arrayDeque.push(n3Var);
            this.f86956b = a(n3Var.f86947k);
        }
    }

    /* synthetic */ n3(u uVar, u uVar2, a aVar) {
        this(uVar, uVar2);
    }

    static u P0(u left, u right) {
        if (right.size() == 0) {
            return left;
        }
        if (left.size() == 0) {
            return right;
        }
        int size = right.size() + left.size();
        if (size < 128) {
            return Q0(left, right);
        }
        if (left instanceof n3) {
            n3 n3Var = (n3) left;
            if (right.size() + n3Var.f86948l.size() < 128) {
                return new n3(n3Var.f86947k, Q0(n3Var.f86948l, right));
            }
            if (n3Var.f86947k.Q() > n3Var.f86948l.Q() && n3Var.f86950n > right.Q()) {
                return new n3(n3Var.f86947k, new n3(n3Var.f86948l, right));
            }
        }
        return size >= S0(Math.max(left.Q(), right.Q()) + 1) ? new n3(left, right) : new b(null).b(left, right);
    }

    private static u Q0(u left, u right) {
        int size = left.size();
        int size2 = right.size();
        byte[] bArr = new byte[size + size2];
        left.F(bArr, 0, 0, size);
        right.F(bArr, 0, size, size2);
        return new u.j(bArr);
    }

    private boolean R0(u uVar) {
        a aVar = null;
        c cVar = new c(this, aVar);
        u.i next = cVar.next();
        c cVar2 = new c(uVar, aVar);
        u.i next2 = cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = next.size() - i10;
            int size2 = next2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? next.N0(next2, i11, iMin) : next2.N0(next, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f86946j;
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

    static int S0(int depth) {
        int[] iArr = f86944o;
        if (depth >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[depth];
    }

    static n3 T0(u left, u right) {
        return new n3(left, right);
    }

    private void U0(ObjectInputStream in) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    protected String A0(Charset charset) {
        return new String(v0(), charset);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public void B(ByteBuffer target) {
        this.f86947k.B(target);
        this.f86948l.B(target);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    protected void G(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        int i10 = sourceOffset + numberToCopy;
        int i11 = this.f86949m;
        if (i10 <= i11) {
            this.f86947k.G(target, sourceOffset, targetOffset, numberToCopy);
        } else {
            if (sourceOffset >= i11) {
                this.f86948l.G(target, sourceOffset - i11, targetOffset, numberToCopy);
                return;
            }
            int i12 = i11 - sourceOffset;
            this.f86947k.G(target, sourceOffset, targetOffset, i12);
            this.f86948l.G(target, 0, targetOffset + i12, numberToCopy - i12);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    void H0(t output) throws IOException {
        this.f86947k.H0(output);
        this.f86948l.H0(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public void I0(OutputStream outputStream) throws IOException {
        this.f86947k.I0(outputStream);
        this.f86948l.I0(outputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    void K0(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        int i10 = sourceOffset + numberToWrite;
        int i11 = this.f86949m;
        if (i10 <= i11) {
            this.f86947k.K0(out, sourceOffset, numberToWrite);
        } else {
            if (sourceOffset >= i11) {
                this.f86948l.K0(out, sourceOffset - i11, numberToWrite);
                return;
            }
            int i12 = i11 - sourceOffset;
            this.f86947k.K0(out, sourceOffset, i12);
            this.f86948l.K0(out, 0, numberToWrite - i12);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    void L0(t output) throws IOException {
        this.f86948l.L0(output);
        this.f86947k.L0(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    protected int Q() {
        return this.f86950n;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    byte T(int index) {
        int i10 = this.f86949m;
        return index < i10 ? this.f86947k.T(index) : this.f86948l.T(index - i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    protected boolean U() {
        return this.f86946j >= S0(this.f86950n);
    }

    Object V0() {
        return new u.j(v0());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public boolean X() {
        int iL0 = this.f86947k.l0(0, 0, this.f86949m);
        u uVar = this.f86948l;
        return uVar.l0(iL0, 0, uVar.size()) == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    /* JADX INFO: renamed from: Y */
    public u.g iterator() {
        return new a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public ByteBuffer c() {
        return ByteBuffer.wrap(v0()).asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public z c0() {
        return z.n(e(), true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public List<ByteBuffer> e() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().c());
        }
        return arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public InputStream e0() {
        return new d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof u)) {
            return false;
        }
        u uVar = (u) other;
        if (this.f86946j != uVar.size()) {
            return false;
        }
        if (this.f86946j == 0) {
            return true;
        }
        int iM0 = m0();
        int iM02 = uVar.m0();
        if (iM0 == 0 || iM02 == 0 || iM0 == iM02) {
            return R0(uVar);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public byte i(int index) {
        u.j(index, this.f86946j);
        return T(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    protected int j0(int h10, int offset, int length) {
        int i10 = offset + length;
        int i11 = this.f86949m;
        if (i10 <= i11) {
            return this.f86947k.j0(h10, offset, length);
        }
        if (offset >= i11) {
            return this.f86948l.j0(h10, offset - i11, length);
        }
        int i12 = i11 - offset;
        return this.f86948l.j0(this.f86947k.j0(h10, offset, i12), 0, length - i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    protected int l0(int state, int offset, int length) {
        int i10 = offset + length;
        int i11 = this.f86949m;
        if (i10 <= i11) {
            return this.f86947k.l0(state, offset, length);
        }
        if (offset >= i11) {
            return this.f86948l.l0(state, offset - i11, length);
        }
        int i12 = i11 - offset;
        return this.f86948l.l0(this.f86947k.l0(state, offset, i12), 0, length - i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public int size() {
        return this.f86946j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u
    public u u0(int beginIndex, int endIndex) {
        int iL = u.l(beginIndex, endIndex, this.f86946j);
        if (iL == 0) {
            return u.f87125f;
        }
        if (iL == this.f86946j) {
            return this;
        }
        int i10 = this.f86949m;
        return endIndex <= i10 ? this.f86947k.u0(beginIndex, endIndex) : beginIndex >= i10 ? this.f86948l.u0(beginIndex - i10, endIndex - i10) : new n3(this.f86947k.s0(beginIndex), this.f86948l.u0(0, endIndex - this.f86949m));
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<u> f86954a;

        private b() {
            this.f86954a = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public u b(u left, u right) {
            c(left);
            c(right);
            u uVarPop = this.f86954a.pop();
            while (!this.f86954a.isEmpty()) {
                uVarPop = new n3(this.f86954a.pop(), uVarPop, null);
            }
            return uVarPop;
        }

        private void c(u root) {
            if (root.U()) {
                e(root);
                return;
            }
            if (!(root instanceof n3)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + root.getClass());
            }
            n3 n3Var = (n3) root;
            c(n3Var.f86947k);
            c(n3Var.f86948l);
        }

        private int d(int length) {
            int iBinarySearch = Arrays.binarySearch(n3.f86944o, length);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(u byteString) {
            a aVar;
            int iD = d(byteString.size());
            int iS0 = n3.S0(iD + 1);
            if (this.f86954a.isEmpty() || this.f86954a.peek().size() >= iS0) {
                this.f86954a.push(byteString);
                return;
            }
            int iS02 = n3.S0(iD);
            u uVarPop = this.f86954a.pop();
            while (true) {
                aVar = null;
                if (this.f86954a.isEmpty() || this.f86954a.peek().size() >= iS02) {
                    break;
                } else {
                    uVarPop = new n3(this.f86954a.pop(), uVarPop, aVar);
                }
            }
            n3 n3Var = new n3(uVarPop, byteString, aVar);
            while (!this.f86954a.isEmpty()) {
                if (this.f86954a.peek().size() >= n3.S0(d(n3Var.size()) + 1)) {
                    break;
                } else {
                    n3Var = new n3(this.f86954a.pop(), n3Var, aVar);
                }
            }
            this.f86954a.push(n3Var);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private n3(u left, u right) {
        this.f86947k = left;
        this.f86948l = right;
        int size = left.size();
        this.f86949m = size;
        this.f86946j = right.size() + size;
        this.f86950n = Math.max(left.Q(), right.Q()) + 1;
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private class d extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f86957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u.i f86958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f86959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f86960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f86961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f86962f;

        public d() {
            c();
        }

        private void a() {
            if (this.f86958b != null) {
                int i10 = this.f86960d;
                int i11 = this.f86959c;
                if (i10 == i11) {
                    this.f86961e += i11;
                    this.f86960d = 0;
                    if (!this.f86957a.hasNext()) {
                        this.f86958b = null;
                        this.f86959c = 0;
                    } else {
                        u.i next = this.f86957a.next();
                        this.f86958b = next;
                        this.f86959c = next.size();
                    }
                }
            }
        }

        private int b() {
            return n3.this.size() - (this.f86961e + this.f86960d);
        }

        private void c() {
            c cVar = new c(n3.this, null);
            this.f86957a = cVar;
            u.i next = cVar.next();
            this.f86958b = next;
            this.f86959c = next.size();
            this.f86960d = 0;
            this.f86961e = 0;
        }

        private int d(byte[] b10, int offset, int length) {
            int i10 = length;
            while (i10 > 0) {
                a();
                if (this.f86958b == null) {
                    break;
                }
                int iMin = Math.min(this.f86959c - this.f86960d, i10);
                if (b10 != null) {
                    this.f86958b.F(b10, this.f86960d, offset, iMin);
                    offset += iMin;
                }
                this.f86960d += iMin;
                i10 -= iMin;
            }
            return length - i10;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return b();
        }

        @Override // java.io.InputStream
        public void mark(int readAheadLimit) {
            this.f86962f = this.f86961e + this.f86960d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] b10, int offset, int length) {
            b10.getClass();
            if (offset < 0 || length < 0 || length > b10.length - offset) {
                throw new IndexOutOfBoundsException();
            }
            int iD = d(b10, offset, length);
            if (iD != 0) {
                return iD;
            }
            if (length > 0 || b() == 0) {
                return -1;
            }
            return iD;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            c();
            d(null, 0, this.f86962f);
        }

        @Override // java.io.InputStream
        public long skip(long length) {
            if (length < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (length > androidx.collection.n3.f6103c) {
                length = 2147483647L;
            }
            return d(null, 0, (int) length);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            a();
            u.i iVar = this.f86958b;
            if (iVar == null) {
                return -1;
            }
            int i10 = this.f86960d;
            this.f86960d = i10 + 1;
            return iVar.i(i10) & 255;
        }
    }
}