package com.google.crypto.tink.shaded.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes5.dex */
@y
public abstract class u implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f87121b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f87122c = 128;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f87123d = 256;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f87124e = 8192;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f87125f = new j(r1.f87002e);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f87126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f87127h = 255;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<u> f87128i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f87129a = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f87130a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87131b;

        a() {
            this.f87131b = u.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f87130a < this.f87131b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.g
        public byte x() {
            int i10 = this.f87130a;
            if (i10 >= this.f87131b) {
                throw new NoSuchElementException();
            }
            this.f87130a = i10 + 1;
            return u.this.T(i10);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    class b implements Comparator<u> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(u former, u latter) {
            g it = former.iterator();
            g it2 = latter.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(it.x() & 255).compareTo(Integer.valueOf(it2.x() & 255));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(former.size()).compareTo(Integer.valueOf(latter.size()));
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

        @Override // com.google.crypto.tink.shaded.protobuf.u.f
        public byte[] a(byte[] bytes, int offset, int size) {
            return Arrays.copyOfRange(bytes, offset, size + offset);
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class e extends j {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f87133o = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f87134m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final int f87135n;

        e(byte[] bytes, int offset, int length) {
            super(bytes);
            u.l(offset, offset + length, bytes.length);
            this.f87134m = offset;
            this.f87135n = length;
        }

        private void P0(ObjectInputStream in) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.j, com.google.crypto.tink.shaded.protobuf.u
        protected void G(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            System.arraycopy(this.f87140k, this.f87134m + sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.j
        protected int O0() {
            return this.f87134m;
        }

        Object Q0() {
            return new j(v0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.j, com.google.crypto.tink.shaded.protobuf.u
        byte T(int index) {
            return this.f87140k[this.f87134m + index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.j, com.google.crypto.tink.shaded.protobuf.u
        public byte i(int index) {
            u.j(index, this.f87135n);
            return this.f87140k[this.f87134m + index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.j, com.google.crypto.tink.shaded.protobuf.u
        public int size() {
            return this.f87135n;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private interface f {
        byte[] a(byte[] bytes, int offset, int size);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public interface g extends Iterator<Byte> {
        byte x();
    }

    /* JADX INFO: compiled from: ByteString.java */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f87136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f87137b;

        /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        public u a() {
            this.f87136a.Z();
            return new j(this.f87137b);
        }

        public CodedOutputStream b() {
            return this.f87136a;
        }

        private h(int size) {
            byte[] bArr = new byte[size];
            this.f87137b = bArr;
            this.f87136a = CodedOutputStream.n1(bArr);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class i extends u {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f87138j = 1;

        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        void L0(t byteOutput) throws IOException {
            H0(byteOutput);
        }

        abstract boolean N0(u other, int offset, int length);

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected final int Q() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected final boolean U() {
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u, java.lang.Iterable
        public Iterator<Byte> iterator() {
            return new a();
        }

        private i() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ByteString.java */
    static class j extends i {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f87139l = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected final byte[] f87140k;

        j(byte[] bytes) {
            super(null);
            bytes.getClass();
            this.f87140k = bytes;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected final String A0(Charset charset) {
            return new String(this.f87140k, O0(), size(), charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final void B(ByteBuffer target) {
            target.put(this.f87140k, O0(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected void G(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            System.arraycopy(this.f87140k, sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        final void H0(t output) throws IOException {
            output.X(this.f87140k, O0(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final void I0(OutputStream outputStream) throws IOException {
            outputStream.write(v0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        final void K0(OutputStream outputStream, int sourceOffset, int numberToWrite) throws IOException {
            outputStream.write(this.f87140k, O0() + sourceOffset, numberToWrite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.i
        final boolean N0(u other, int offset, int length) {
            if (length > other.size()) {
                throw new IllegalArgumentException("Length too large: " + length + size());
            }
            int i10 = offset + length;
            if (i10 > other.size()) {
                StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Ran off end of other: ", offset, ", ", length, ", ");
                sbA.append(other.size());
                throw new IllegalArgumentException(sbA.toString());
            }
            if (!(other instanceof j)) {
                return other.u0(offset, i10).equals(u0(0, length));
            }
            j jVar = (j) other;
            byte[] bArr = this.f87140k;
            byte[] bArr2 = jVar.f87140k;
            int iO0 = O0() + length;
            int iO02 = O0();
            int iO03 = jVar.O0() + offset;
            while (iO02 < iO0) {
                if (bArr[iO02] != bArr2[iO03]) {
                    return false;
                }
                iO02++;
                iO03++;
            }
            return true;
        }

        protected int O0() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        byte T(int index) {
            return this.f87140k[index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final boolean X() {
            int iO0 = O0();
            return t4.u(this.f87140k, iO0, size() + iO0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final ByteBuffer c() {
            return ByteBuffer.wrap(this.f87140k, O0(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final z c0() {
            return z.s(this.f87140k, O0(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final List<ByteBuffer> e() {
            return Collections.singletonList(c());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final InputStream e0() {
            return new ByteArrayInputStream(this.f87140k, O0(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof u) || size() != ((u) other).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(other instanceof j)) {
                return other.equals(this);
            }
            j jVar = (j) other;
            int iM0 = m0();
            int iM02 = jVar.m0();
            if (iM0 == 0 || iM02 == 0 || iM0 == iM02) {
                return N0(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public byte i(int index) {
            return this.f87140k[index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected final int j0(int h10, int offset, int length) {
            return r1.w(h10, this.f87140k, O0() + offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected final int l0(int state, int offset, int length) {
            int iO0 = O0() + offset;
            return t4.w(state, this.f87140k, iO0, length + iO0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public int size() {
            return this.f87140k.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public final u u0(int beginIndex, int endIndex) {
            int iL = u.l(beginIndex, endIndex, size());
            return iL == 0 ? u.f87125f : new e(this.f87140k, O0() + beginIndex, iL);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class k extends i {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final ByteBuffer f87141k;

        k(ByteBuffer buffer) {
            super(null);
            r1.e(buffer, "buffer");
            this.f87141k = buffer.slice().order(ByteOrder.nativeOrder());
        }

        private void P0(ObjectInputStream in) throws IOException {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        private ByteBuffer Q0(int beginIndex, int endIndex) {
            if (beginIndex < this.f87141k.position() || endIndex > this.f87141k.limit() || beginIndex > endIndex) {
                throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(beginIndex), Integer.valueOf(endIndex)));
            }
            ByteBuffer byteBufferSlice = this.f87141k.slice();
            byteBufferSlice.position(beginIndex - this.f87141k.position());
            byteBufferSlice.limit(endIndex - this.f87141k.position());
            return byteBufferSlice;
        }

        private Object R0() {
            return u.s(this.f87141k.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected String A0(Charset charset) {
            byte[] bArrV0;
            int length;
            int iPosition;
            if (this.f87141k.hasArray()) {
                bArrV0 = this.f87141k.array();
                iPosition = this.f87141k.position() + this.f87141k.arrayOffset();
                length = this.f87141k.remaining();
            } else {
                bArrV0 = v0();
                length = bArrV0.length;
                iPosition = 0;
            }
            return new String(bArrV0, iPosition, length, charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public void B(ByteBuffer target) {
            target.put(this.f87141k.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected void G(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            ByteBuffer byteBufferSlice = this.f87141k.slice();
            byteBufferSlice.position(sourceOffset);
            byteBufferSlice.get(target, targetOffset, numberToCopy);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        void H0(t output) throws IOException {
            output.W(this.f87141k.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public void I0(OutputStream out) throws IOException {
            out.write(v0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        void K0(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
            if (!this.f87141k.hasArray()) {
                s.h(Q0(sourceOffset, numberToWrite + sourceOffset), out);
                return;
            }
            out.write(this.f87141k.array(), this.f87141k.position() + this.f87141k.arrayOffset() + sourceOffset, numberToWrite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.i
        boolean N0(u other, int offset, int length) {
            return u0(0, length).equals(other.u0(offset, length + offset));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public byte T(int index) {
            return i(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public boolean X() {
            return t4.s(this.f87141k);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public ByteBuffer c() {
            return this.f87141k.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public z c0() {
            return z.p(this.f87141k, true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public List<ByteBuffer> e() {
            return Collections.singletonList(this.f87141k.asReadOnlyBuffer());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public InputStream e0() {
            return new a();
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
            if (this.f87141k.remaining() != uVar.size()) {
                return false;
            }
            if (this.f87141k.remaining() == 0) {
                return true;
            }
            return other instanceof k ? this.f87141k.equals(((k) other).f87141k) : other instanceof n3 ? other.equals(this) : this.f87141k.equals(uVar.c());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public byte i(int index) {
            try {
                return this.f87141k.get(index);
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw e10;
            } catch (IndexOutOfBoundsException e11) {
                throw new ArrayIndexOutOfBoundsException(e11.getMessage());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected int j0(int h10, int offset, int length) {
            for (int i10 = offset; i10 < offset + length; i10++) {
                h10 = (h10 * 31) + this.f87141k.get(i10);
            }
            return h10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        protected int l0(int state, int offset, int length) {
            return t4.v(state, this.f87141k, offset, length + offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public int size() {
            return this.f87141k.remaining();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u
        public u u0(int beginIndex, int endIndex) {
            try {
                return new k(Q0(beginIndex, endIndex));
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw e10;
            } catch (IndexOutOfBoundsException e11) {
                throw new ArrayIndexOutOfBoundsException(e11.getMessage());
            }
        }

        /* JADX INFO: compiled from: ByteString.java */
        class a extends InputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ByteBuffer f87142a;

            a() {
                this.f87142a = k.this.f87141k.slice();
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                return this.f87142a.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int readlimit) {
                this.f87142a.mark();
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                if (this.f87142a.hasRemaining()) {
                    return this.f87142a.get() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public void reset() throws IOException {
                try {
                    this.f87142a.reset();
                } catch (InvalidMarkException e10) {
                    throw new IOException(e10);
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] bytes, int off, int len) throws IOException {
                if (!this.f87142a.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(len, this.f87142a.remaining());
                this.f87142a.get(bytes, off, iMin);
                return iMin;
            }
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class m implements f {
        private m() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.f
        public byte[] a(byte[] bytes, int offset, int size) {
            byte[] bArr = new byte[size];
            System.arraycopy(bytes, offset, bArr, 0, size);
            return bArr;
        }

        m(a aVar) {
        }
    }

    static {
        f87126g = com.google.crypto.tink.shaded.protobuf.e.c() ? new m() : new d();
        f87128i = new b();
    }

    u() {
    }

    private String C0() {
        return size() <= 50 ? c4.a(this) : android.support.v4.media.c.a(new StringBuilder(), c4.a(u0(0, 47)), "...");
    }

    public static Comparator<u> D0() {
        return f87128i;
    }

    static u E0(ByteBuffer buffer) {
        if (!buffer.hasArray()) {
            return new k(buffer);
        }
        return new e(buffer.array(), buffer.position() + buffer.arrayOffset(), buffer.remaining());
    }

    static u F0(byte[] bytes) {
        return new j(bytes);
    }

    static u G0(byte[] bytes, int offset, int length) {
        return new e(bytes, offset, length);
    }

    public static final u I() {
        return f87125f;
    }

    private static int M(String hexString, int index) {
        int iS = S(hexString.charAt(index));
        if (iS != -1) {
            return iS;
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("Invalid hexString ", hexString, " must only contain [0-9a-fA-F] but contained ");
        sbA.append(hexString.charAt(index));
        sbA.append(" at index ");
        sbA.append(index);
        throw new NumberFormatException(sbA.toString());
    }

    public static u O(@c0 String hexString) {
        if (hexString.length() % 2 != 0) {
            StringBuilder sbA = androidx.appcompat.view.g.a("Invalid hexString ", hexString, " of length ");
            sbA.append(hexString.length());
            sbA.append(" must be even.");
            throw new NumberFormatException(sbA.toString());
        }
        int length = hexString.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (M(hexString, i11 + 1) | (M(hexString, i11) << 4));
        }
        return new j(bArr);
    }

    private static int S(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'A' && c10 <= 'F') {
            return c10 - '7';
        }
        if (c10 < 'a' || c10 > 'f') {
            return -1;
        }
        return c10 - 'W';
    }

    static h a0(int size) {
        return new h(size, null);
    }

    static int b(byte b10) {
        return b10 & 255;
    }

    private static u f(Iterator<u> iterator, int length) {
        if (length < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(length)));
        }
        if (length == 1) {
            return iterator.next();
        }
        int i10 = length >>> 1;
        return f(iterator, i10).m(f(iterator, length - i10));
    }

    public static l f0() {
        return new l(128);
    }

    public static l h0(int initialCapacity) {
        return new l(initialCapacity);
    }

    static u i0(ByteBuffer buffer) {
        return new k(buffer);
    }

    static void j(int index, int size) {
        if (((size - (index + 1)) | index) < 0) {
            if (index >= 0) {
                throw new ArrayIndexOutOfBoundsException(androidx.compose.foundation.text.input.j.a("Index > length: ", index, ", ", size));
            }
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.a.a("Index < 0: ", index));
        }
    }

    @x
    static int l(int startIndex, int endIndex, int size) {
        int i10 = endIndex - startIndex;
        if ((startIndex | endIndex | i10 | (size - endIndex)) >= 0) {
            return i10;
        }
        if (startIndex < 0) {
            throw new IndexOutOfBoundsException(androidx.camera.camera2.internal.y4.a("Beginning index: ", startIndex, " < 0"));
        }
        if (endIndex < startIndex) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.text.input.j.a("Beginning index larger than ending index: ", startIndex, ", ", endIndex));
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.text.input.j.a("End index: ", endIndex, " >= ", size));
    }

    public static u n(Iterable<u> byteStrings) {
        int size;
        if (byteStrings instanceof Collection) {
            size = ((Collection) byteStrings).size();
        } else {
            Iterator<u> it = byteStrings.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f87125f : f(byteStrings.iterator(), size);
    }

    private static u n0(InputStream in, final int chunkSize) throws IOException {
        byte[] bArr = new byte[chunkSize];
        int i10 = 0;
        while (i10 < chunkSize) {
            int i11 = in.read(bArr, i10, chunkSize - i10);
            if (i11 == -1) {
                break;
            }
            i10 += i11;
        }
        if (i10 == 0) {
            return null;
        }
        return x(bArr, 0, i10);
    }

    public static u o(String text, String charsetName) throws UnsupportedEncodingException {
        return new j(text.getBytes(charsetName));
    }

    public static u o0(InputStream streamToDrain) throws IOException {
        return q0(streamToDrain, 256, 8192);
    }

    public static u p0(InputStream streamToDrain, int chunkSize) throws IOException {
        return q0(streamToDrain, chunkSize, chunkSize);
    }

    public static u q(String text, Charset charset) {
        return new j(text.getBytes(charset));
    }

    public static u q0(InputStream streamToDrain, int minChunkSize, int maxChunkSize) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            u uVarN0 = n0(streamToDrain, minChunkSize);
            if (uVarN0 == null) {
                return n(arrayList);
            }
            arrayList.add(uVarN0);
            minChunkSize = Math.min(minChunkSize * 2, maxChunkSize);
        }
    }

    public static u s(ByteBuffer bytes) {
        return t(bytes, bytes.remaining());
    }

    public static u t(ByteBuffer bytes, int size) {
        l(0, size, bytes.remaining());
        byte[] bArr = new byte[size];
        bytes.get(bArr);
        return new j(bArr);
    }

    public static u w(byte[] bytes) {
        return x(bytes, 0, bytes.length);
    }

    public static u x(byte[] bytes, int offset, int size) {
        l(offset, offset + size, bytes.length);
        return new j(f87126g.a(bytes, offset, size));
    }

    private static int x0(byte value) {
        return value & 255;
    }

    public static u z(String text) {
        return new j(text.getBytes(r1.f86999b));
    }

    protected abstract String A0(Charset charset);

    public abstract void B(ByteBuffer target);

    public final String B0() {
        return z0(r1.f86999b);
    }

    public void E(byte[] target, int offset) {
        F(target, 0, offset, size());
    }

    @Deprecated
    public final void F(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        l(sourceOffset, sourceOffset + numberToCopy, size());
        l(targetOffset, targetOffset + numberToCopy, target.length);
        if (numberToCopy > 0) {
            G(target, sourceOffset, targetOffset, numberToCopy);
        }
    }

    protected abstract void G(byte[] target, int sourceOffset, int targetOffset, int numberToCopy);

    abstract void H0(t byteOutput) throws IOException;

    public abstract void I0(OutputStream out) throws IOException;

    public final boolean J(u suffix) {
        return size() >= suffix.size() && s0(size() - suffix.size()).equals(suffix);
    }

    final void J0(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        l(sourceOffset, sourceOffset + numberToWrite, size());
        if (numberToWrite > 0) {
            K0(out, sourceOffset, numberToWrite);
        }
    }

    abstract void K0(OutputStream out, int sourceOffset, int numberToWrite) throws IOException;

    abstract void L0(t byteOutput) throws IOException;

    protected abstract int Q();

    abstract byte T(int index);

    protected abstract boolean U();

    public abstract boolean X();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract ByteBuffer c();

    public abstract z c0();

    public abstract List<ByteBuffer> e();

    public abstract InputStream e0();

    public abstract boolean equals(Object o10);

    public final int hashCode() {
        int iJ0 = this.f87129a;
        if (iJ0 == 0) {
            int size = size();
            iJ0 = j0(size, 0, size);
            if (iJ0 == 0) {
                iJ0 = 1;
            }
            this.f87129a = iJ0;
        }
        return iJ0;
    }

    public abstract byte i(int index);

    public final boolean isEmpty() {
        return size() == 0;
    }

    protected abstract int j0(int h10, int offset, int length);

    protected abstract int l0(int state, int offset, int length);

    public final u m(u other) {
        if (Integer.MAX_VALUE - size() >= other.size()) {
            return n3.P0(this, other);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + other.size());
    }

    protected final int m0() {
        return this.f87129a;
    }

    public final boolean r0(u prefix) {
        return size() >= prefix.size() && u0(0, prefix.size()).equals(prefix);
    }

    public final u s0(int beginIndex) {
        return u0(beginIndex, size());
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), C0());
    }

    public abstract u u0(int beginIndex, int endIndex);

    public final byte[] v0() {
        int size = size();
        if (size == 0) {
            return r1.f87002e;
        }
        byte[] bArr = new byte[size];
        G(bArr, 0, 0, size);
        return bArr;
    }

    public final String y0(String charsetName) throws UnsupportedEncodingException {
        try {
            return z0(Charset.forName(charsetName));
        } catch (UnsupportedCharsetException e10) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(charsetName);
            unsupportedEncodingException.initCause(e10);
            throw unsupportedEncodingException;
        }
    }

    public final String z0(Charset charset) {
        return size() == 0 ? "" : A0(charset);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public static final class l extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f87144f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f87145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<u> f87146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f87147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f87148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87149e;

        l(int initialCapacity) {
            if (initialCapacity < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f87145a = initialCapacity;
            this.f87146b = new ArrayList<>();
            this.f87148d = new byte[initialCapacity];
        }

        private void a(int minSize) {
            this.f87146b.add(new j(this.f87148d));
            int length = this.f87147c + this.f87148d.length;
            this.f87147c = length;
            this.f87148d = new byte[Math.max(this.f87145a, Math.max(minSize, length >>> 1))];
            this.f87149e = 0;
        }

        private void b() {
            int i10 = this.f87149e;
            byte[] bArr = this.f87148d;
            if (i10 >= bArr.length) {
                this.f87146b.add(new j(this.f87148d));
                this.f87148d = f87144f;
            } else if (i10 > 0) {
                this.f87146b.add(new j(Arrays.copyOf(bArr, i10)));
            }
            this.f87147c += this.f87149e;
            this.f87149e = 0;
        }

        public synchronized int c() {
            return this.f87147c + this.f87149e;
        }

        public synchronized u d() {
            b();
            return u.n(this.f87146b);
        }

        public void e(OutputStream out) throws IOException {
            int i10;
            u[] uVarArr;
            byte[] bArr;
            int i11;
            synchronized (this) {
                uVarArr = (u[]) this.f87146b.toArray(new u[0]);
                bArr = this.f87148d;
                i11 = this.f87149e;
            }
            for (u uVar : uVarArr) {
                uVar.I0(out);
            }
            out.write(Arrays.copyOf(bArr, i11));
        }

        public synchronized void reset() {
            this.f87146b.clear();
            this.f87147c = 0;
            this.f87149e = 0;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(c()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int b10) {
            try {
                if (this.f87149e == this.f87148d.length) {
                    a(1);
                }
                byte[] bArr = this.f87148d;
                int i10 = this.f87149e;
                this.f87149e = i10 + 1;
                bArr[i10] = (byte) b10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] b10, int offset, int length) {
            try {
                byte[] bArr = this.f87148d;
                int length2 = bArr.length;
                int i10 = this.f87149e;
                if (length <= length2 - i10) {
                    System.arraycopy(b10, offset, bArr, i10, length);
                    this.f87149e += length;
                } else {
                    int length3 = bArr.length - i10;
                    System.arraycopy(b10, offset, bArr, i10, length3);
                    int i11 = length - length3;
                    a(i11);
                    System.arraycopy(b10, offset + length3, this.f87148d, 0, i11);
                    this.f87149e = i11;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}