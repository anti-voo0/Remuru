package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.w;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NioByteString.java */
/* JADX INFO: loaded from: classes2.dex */
final class y2 extends w.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ByteBuffer f45234i;

    y2(ByteBuffer byteBuffer) {
        p1.e(byteBuffer, "buffer");
        this.f45234i = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void I0(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private ByteBuffer J0(int i10, int i11) {
        if (i10 < this.f45234i.position() || i11 > this.f45234i.limit() || i10 > i11) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        ByteBuffer byteBufferSlice = this.f45234i.slice();
        byteBufferSlice.position(i10 - this.f45234i.position());
        byteBufferSlice.limit(i11 - this.f45234i.position());
        return byteBufferSlice;
    }

    private Object K0() {
        return w.s(this.f45234i.slice());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public void B(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f45234i.slice());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    void B0(v vVar) throws IOException {
        vVar.W(this.f45234i.slice());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public void C0(OutputStream outputStream) throws IOException {
        outputStream.write(p0());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    void E0(OutputStream outputStream, int i10, int i11) throws IOException {
        if (!this.f45234i.hasArray()) {
            u.h(J0(i10, i11 + i10), outputStream);
            return;
        }
        outputStream.write(this.f45234i.array(), this.f45234i.position() + this.f45234i.arrayOffset() + i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected void G(byte[] bArr, int i10, int i11, int i12) {
        ByteBuffer byteBufferSlice = this.f45234i.slice();
        byteBufferSlice.position(i10);
        byteBufferSlice.get(bArr, i11, i12);
    }

    @Override // androidx.datastore.preferences.protobuf.w.i
    boolean G0(w wVar, int i10, int i11) {
        return o0(0, i11).equals(wVar.o0(i10, i11 + i10));
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public byte M(int i10) {
        return i(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public boolean Q() {
        return r4.s(this.f45234i);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public z U() {
        return z.o(this.f45234i, true);
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public InputStream X() {
        return new a();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public ByteBuffer c() {
        return this.f45234i.asReadOnlyBuffer();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected int c0(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.f45234i.get(i13);
        }
        return i10;
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public List<ByteBuffer> e() {
        return Collections.singletonList(this.f45234i.asReadOnlyBuffer());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected int e0(int i10, int i11, int i12) {
        return r4.v(i10, this.f45234i, i11, i12 + i11);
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
        if (this.f45234i.remaining() != wVar.size()) {
            return false;
        }
        if (this.f45234i.remaining() == 0) {
            return true;
        }
        return obj instanceof y2 ? this.f45234i.equals(((y2) obj).f45234i) : obj instanceof m3 ? obj.equals(this) : this.f45234i.equals(wVar.c());
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public byte i(int i10) {
        try {
            return this.f45234i.get(i10);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public w o0(int i10, int i11) {
        try {
            return new y2(J0(i10, i11));
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new ArrayIndexOutOfBoundsException(e11.getMessage());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public int size() {
        return this.f45234i.remaining();
    }

    @Override // androidx.datastore.preferences.protobuf.w
    protected String u0(Charset charset) {
        byte[] bArrP0;
        int length;
        int iPosition;
        if (this.f45234i.hasArray()) {
            bArrP0 = this.f45234i.array();
            iPosition = this.f45234i.position() + this.f45234i.arrayOffset();
            length = this.f45234i.remaining();
        } else {
            bArrP0 = p0();
            length = bArrP0.length;
            iPosition = 0;
        }
        return new String(bArrP0, iPosition, length, charset);
    }

    /* JADX INFO: compiled from: NioByteString.java */
    class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f45235a;

        a() {
            this.f45235a = y2.this.f45234i.slice();
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f45235a.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f45235a.mark();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f45235a.hasRemaining()) {
                return this.f45235a.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            try {
                this.f45235a.reset();
            } catch (InvalidMarkException e10) {
                throw new IOException(e10);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            if (!this.f45235a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i11, this.f45235a.remaining());
            this.f45235a.get(bArr, i10, iMin);
            return iMin;
        }
    }
}