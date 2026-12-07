package androidx.datastore.preferences.protobuf;

import androidx.camera.camera2.internal.y4;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f45171b = 128;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f45172c = 256;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f45173d = 8192;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f45174e = new j(p1.f45013d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f45175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f45176g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<w> f45177h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45178a = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45179a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45180b;

        a() {
            this.f45180b = w.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45179a < this.f45180b;
        }

        @Override // androidx.datastore.preferences.protobuf.w.g
        public byte x() {
            int i10 = this.f45179a;
            if (i10 >= this.f45180b) {
                throw new NoSuchElementException();
            }
            this.f45179a = i10 + 1;
            return w.this.M(i10);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static class b implements Comparator<w> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(w wVar, w wVar2) {
            g it = wVar.iterator();
            g it2 = wVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompare = Integer.compare(it.x() & 255, it2.x() & 255);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return Integer.compare(wVar.size(), wVar2.size());
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(x());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class d implements f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.w.f
        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class e extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f45182m = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f45183k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f45184l;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            w.l(i10, i10 + i11, bArr.length);
            this.f45183k = i10;
            this.f45184l = i11;
        }

        private void I0(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.w.j, androidx.datastore.preferences.protobuf.w
        protected void G(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f45188i, this.f45183k + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.w.j
        protected int H0() {
            return this.f45183k;
        }

        Object J0() {
            return new j(p0());
        }

        @Override // androidx.datastore.preferences.protobuf.w.j, androidx.datastore.preferences.protobuf.w
        byte M(int i10) {
            return this.f45188i[this.f45183k + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.w.j, androidx.datastore.preferences.protobuf.w
        public byte i(int i10) {
            w.j(i10, this.f45184l);
            return this.f45188i[this.f45183k + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.w.j, androidx.datastore.preferences.protobuf.w
        public int size() {
            return this.f45184l;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private interface f {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public interface g extends Iterator<Byte> {
        byte x();
    }

    /* JADX INFO: compiled from: ByteString.java */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f45185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f45186b;

        /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        public w a() {
            this.f45185a.Z();
            return new j(this.f45186b);
        }

        public CodedOutputStream b() {
            return this.f45185a;
        }

        private h(int i10) {
            byte[] bArr = new byte[i10];
            this.f45186b = bArr;
            this.f45185a = CodedOutputStream.n1(bArr);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class i extends w {
        i() {
        }

        @Override // androidx.datastore.preferences.protobuf.w
        void F0(v vVar) throws IOException {
            B0(vVar);
        }

        abstract boolean G0(w wVar, int i10, int i11);

        @Override // androidx.datastore.preferences.protobuf.w
        protected final int J() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.w
        protected final boolean O() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.w, java.lang.Iterable
        public Iterator<Byte> iterator() {
            return new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ByteString.java */
    static class j extends i {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f45187j = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected final byte[] f45188i;

        j(byte[] bArr) {
            bArr.getClass();
            this.f45188i = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final void B(ByteBuffer byteBuffer) {
            byteBuffer.put(this.f45188i, H0(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.w
        final void B0(v vVar) throws IOException {
            vVar.X(this.f45188i, H0(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final void C0(OutputStream outputStream) throws IOException {
            outputStream.write(p0());
        }

        @Override // androidx.datastore.preferences.protobuf.w
        final void E0(OutputStream outputStream, int i10, int i11) throws IOException {
            outputStream.write(this.f45188i, H0() + i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.w
        protected void G(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f45188i, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.w.i
        final boolean G0(w wVar, int i10, int i11) {
            if (i11 > wVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > wVar.size()) {
                StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Ran off end of other: ", i10, ", ", i11, ", ");
                sbA.append(wVar.size());
                throw new IllegalArgumentException(sbA.toString());
            }
            if (!(wVar instanceof j)) {
                return wVar.o0(i10, i12).equals(o0(0, i11));
            }
            j jVar = (j) wVar;
            byte[] bArr = this.f45188i;
            byte[] bArr2 = jVar.f45188i;
            int iH0 = H0() + i11;
            int iH02 = H0();
            int iH03 = jVar.H0() + i10;
            while (iH02 < iH0) {
                if (bArr[iH02] != bArr2[iH03]) {
                    return false;
                }
                iH02++;
                iH03++;
            }
            return true;
        }

        protected int H0() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.w
        byte M(int i10) {
            return this.f45188i[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final boolean Q() {
            int iH0 = H0();
            return r4.u(this.f45188i, iH0, size() + iH0);
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final z U() {
            return z.r(this.f45188i, H0(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final InputStream X() {
            return new ByteArrayInputStream(this.f45188i, H0(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final ByteBuffer c() {
            return ByteBuffer.wrap(this.f45188i, H0(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.w
        protected final int c0(int i10, int i11, int i12) {
            return p1.w(i10, this.f45188i, H0() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final List<ByteBuffer> e() {
            return Collections.singletonList(c());
        }

        @Override // androidx.datastore.preferences.protobuf.w
        protected final int e0(int i10, int i11, int i12) {
            int iH0 = H0() + i11;
            return r4.w(i10, this.f45188i, iH0, i12 + iH0);
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof w) || size() != ((w) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iF0 = f0();
            int iF02 = jVar.f0();
            if (iF0 == 0 || iF02 == 0 || iF0 == iF02) {
                return G0(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public byte i(int i10) {
            return this.f45188i[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public final w o0(int i10, int i11) {
            int iL = w.l(i10, i11, size());
            return iL == 0 ? w.f45174e : new e(this.f45188i, H0() + i10, iL);
        }

        @Override // androidx.datastore.preferences.protobuf.w
        public int size() {
            return this.f45188i.length;
        }

        @Override // androidx.datastore.preferences.protobuf.w
        protected final String u0(Charset charset) {
            return new String(this.f45188i, H0(), size(), charset);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class l implements f {
        private l() {
        }

        @Override // androidx.datastore.preferences.protobuf.w.f
        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        l(a aVar) {
        }
    }

    static {
        f45175f = androidx.datastore.preferences.protobuf.e.c() ? new l() : new d();
        f45177h = new b();
    }

    w() {
    }

    static w A0(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    static h T(int i10) {
        return new h(i10, null);
    }

    public static k Y() {
        return new k(128);
    }

    public static k a0(int i10) {
        return new k(i10);
    }

    static int b(byte b10) {
        return b10 & 255;
    }

    private static w f(Iterator<w> it, int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
        }
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return f(it, i11).m(f(it, i10 - i11));
    }

    private static w h0(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                break;
            }
            i11 += i12;
        }
        if (i11 == 0) {
            return null;
        }
        return x(bArr, 0, i11);
    }

    public static w i0(InputStream inputStream) throws IOException {
        return l0(inputStream, 256, 8192);
    }

    static void j(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 >= 0) {
                throw new ArrayIndexOutOfBoundsException(androidx.compose.foundation.text.input.j.a("Index > length: ", i10, ", ", i11));
            }
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.a.a("Index < 0: ", i10));
        }
    }

    public static w j0(InputStream inputStream, int i10) throws IOException {
        return l0(inputStream, i10, i10);
    }

    static int l(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(y4.a("Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.text.input.j.a("Beginning index larger than ending index: ", i10, ", ", i11));
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.text.input.j.a("End index: ", i11, " >= ", i12));
    }

    public static w l0(InputStream inputStream, int i10, int i11) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            w wVarH0 = h0(inputStream, i10);
            if (wVarH0 == null) {
                return n(arrayList);
            }
            arrayList.add(wVarH0);
            i10 = Math.min(i10 * 2, i11);
        }
    }

    public static w n(Iterable<w> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<w> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f45174e : f(iterable.iterator(), size);
    }

    public static w o(String str, String str2) throws UnsupportedEncodingException {
        return new j(str.getBytes(str2));
    }

    public static w q(String str, Charset charset) {
        return new j(str.getBytes(charset));
    }

    private static int q0(byte b10) {
        return b10 & 255;
    }

    public static w s(ByteBuffer byteBuffer) {
        return t(byteBuffer, byteBuffer.remaining());
    }

    public static w t(ByteBuffer byteBuffer, int i10) {
        l(0, i10, byteBuffer.remaining());
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        return new j(bArr);
    }

    public static w w(byte[] bArr) {
        return x(bArr, 0, bArr.length);
    }

    public static w x(byte[] bArr, int i10, int i11) {
        l(i10, i10 + i11, bArr.length);
        return new j(f45175f.a(bArr, i10, i11));
    }

    public static Comparator<w> x0() {
        return f45177h;
    }

    static w y0(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new y2(byteBuffer);
        }
        return new e(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }

    public static w z(String str) {
        return new j(str.getBytes(p1.f45010a));
    }

    static w z0(byte[] bArr) {
        return new j(bArr);
    }

    public abstract void B(ByteBuffer byteBuffer);

    abstract void B0(v vVar) throws IOException;

    public abstract void C0(OutputStream outputStream) throws IOException;

    final void D0(OutputStream outputStream, int i10, int i11) throws IOException {
        l(i10, i10 + i11, size());
        if (i11 > 0) {
            E0(outputStream, i10, i11);
        }
    }

    public void E(byte[] bArr, int i10) {
        F(bArr, 0, i10, size());
    }

    abstract void E0(OutputStream outputStream, int i10, int i11) throws IOException;

    @Deprecated
    public final void F(byte[] bArr, int i10, int i11, int i12) {
        l(i10, i10 + i12, size());
        l(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            G(bArr, i10, i11, i12);
        }
    }

    abstract void F0(v vVar) throws IOException;

    protected abstract void G(byte[] bArr, int i10, int i11, int i12);

    public final boolean I(w wVar) {
        return size() >= wVar.size() && n0(size() - wVar.size()).equals(wVar);
    }

    protected abstract int J();

    abstract byte M(int i10);

    protected abstract boolean O();

    public abstract boolean Q();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract z U();

    public abstract InputStream X();

    public abstract ByteBuffer c();

    protected abstract int c0(int i10, int i11, int i12);

    public abstract List<ByteBuffer> e();

    protected abstract int e0(int i10, int i11, int i12);

    public abstract boolean equals(Object obj);

    protected final int f0() {
        return this.f45178a;
    }

    public final int hashCode() {
        int iC0 = this.f45178a;
        if (iC0 == 0) {
            int size = size();
            iC0 = c0(size, 0, size);
            if (iC0 == 0) {
                iC0 = 1;
            }
            this.f45178a = iC0;
        }
        return iC0;
    }

    public abstract byte i(int i10);

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final w m(w wVar) {
        if (Integer.MAX_VALUE - size() >= wVar.size()) {
            return m3.I0(this, wVar);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + wVar.size());
    }

    public final boolean m0(w wVar) {
        return size() >= wVar.size() && o0(0, wVar.size()).equals(wVar);
    }

    public final w n0(int i10) {
        return o0(i10, size());
    }

    public abstract w o0(int i10, int i11);

    public final byte[] p0() {
        int size = size();
        if (size == 0) {
            return p1.f45013d;
        }
        byte[] bArr = new byte[size];
        G(bArr, 0, 0, size);
        return bArr;
    }

    public final String r0(String str) throws UnsupportedEncodingException {
        try {
            return s0(Charset.forName(str));
        } catch (UnsupportedCharsetException e10) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e10);
            throw unsupportedEncodingException;
        }
    }

    public final String s0(Charset charset) {
        return size() == 0 ? "" : u0(charset);
    }

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    protected abstract String u0(Charset charset);

    public final String v0() {
        return s0(p1.f45010a);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public static final class k extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f45189f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<w> f45191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f45193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45194e;

        k(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f45190a = i10;
            this.f45191b = new ArrayList<>();
            this.f45193d = new byte[i10];
        }

        private byte[] a(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        private void b(int i10) {
            this.f45191b.add(new j(this.f45193d));
            int length = this.f45192c + this.f45193d.length;
            this.f45192c = length;
            this.f45193d = new byte[Math.max(this.f45190a, Math.max(i10, length >>> 1))];
            this.f45194e = 0;
        }

        private void c() {
            int i10 = this.f45194e;
            byte[] bArr = this.f45193d;
            if (i10 >= bArr.length) {
                this.f45191b.add(new j(this.f45193d));
                this.f45193d = f45189f;
            } else if (i10 > 0) {
                this.f45191b.add(new j(a(bArr, i10)));
            }
            this.f45192c += this.f45194e;
            this.f45194e = 0;
        }

        public synchronized int d() {
            return this.f45192c + this.f45194e;
        }

        public synchronized w e() {
            c();
            return w.n(this.f45191b);
        }

        public void f(OutputStream outputStream) throws IOException {
            w[] wVarArr;
            byte[] bArr;
            int i10;
            synchronized (this) {
                ArrayList<w> arrayList = this.f45191b;
                wVarArr = (w[]) arrayList.toArray(new w[arrayList.size()]);
                bArr = this.f45193d;
                i10 = this.f45194e;
            }
            for (w wVar : wVarArr) {
                wVar.C0(outputStream);
            }
            outputStream.write(a(bArr, i10));
        }

        public synchronized void reset() {
            this.f45191b.clear();
            this.f45192c = 0;
            this.f45194e = 0;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(d()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.f45194e == this.f45193d.length) {
                    b(1);
                }
                byte[] bArr = this.f45193d;
                int i11 = this.f45194e;
                this.f45194e = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f45193d;
                int length = bArr2.length;
                int i12 = this.f45194e;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f45194e += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    b(i13);
                    System.arraycopy(bArr, i10 + length2, this.f45193d, 0, i13);
                    this.f45194e = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}