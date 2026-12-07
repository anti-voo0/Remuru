package androidx.camera.core.impl.utils;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteOrderedDataInputStream.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends InputStream implements DataInput {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ByteOrder f4714e = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ByteOrder f4715f = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataInputStream f4716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteOrder f4717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f4718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4719d;

    c(InputStream inputStream) throws IOException {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public int a() {
        return this.f4718c;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f4716a.available();
    }

    public int b() {
        return this.f4719d;
    }

    public long c() throws IOException {
        return ((long) readInt()) & 4294967295L;
    }

    public void d(long j10) throws IOException {
        int i10 = this.f4719d;
        if (i10 > j10) {
            this.f4719d = 0;
            this.f4716a.reset();
            this.f4716a.mark(this.f4718c);
        } else {
            j10 -= (long) i10;
        }
        int i11 = (int) j10;
        if (skipBytes(i11) != i11) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public void e(ByteOrder byteOrder) {
        this.f4717b = byteOrder;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        synchronized (this.f4716a) {
            this.f4716a.mark(i10);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.f4719d++;
        return this.f4716a.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        this.f4719d++;
        return this.f4716a.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i10 = this.f4719d + 1;
        this.f4719d = i10;
        if (i10 > this.f4718c) {
            throw new EOFException();
        }
        int i11 = this.f4716a.read();
        if (i11 >= 0) {
            return (byte) i11;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        this.f4719d += 2;
        return this.f4716a.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f4719d + i11;
        this.f4719d = i12;
        if (i12 > this.f4718c) {
            throw new EOFException();
        }
        if (this.f4716a.read(bArr, i10, i11) != i11) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i10 = this.f4719d + 4;
        this.f4719d = i10;
        if (i10 > this.f4718c) {
            throw new EOFException();
        }
        int i11 = this.f4716a.read();
        int i12 = this.f4716a.read();
        int i13 = this.f4716a.read();
        int i14 = this.f4716a.read();
        if ((i11 | i12 | i13 | i14) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4717b;
        if (byteOrder == f4714e) {
            return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
        }
        if (byteOrder == f4715f) {
            return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
        }
        throw new IOException("Invalid byte order: " + this.f4717b);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException("readLine() not implemented.");
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        int i10 = this.f4719d + 8;
        this.f4719d = i10;
        if (i10 > this.f4718c) {
            throw new EOFException();
        }
        int i11 = this.f4716a.read();
        int i12 = this.f4716a.read();
        int i13 = this.f4716a.read();
        int i14 = this.f4716a.read();
        int i15 = this.f4716a.read();
        int i16 = this.f4716a.read();
        int i17 = this.f4716a.read();
        int i18 = this.f4716a.read();
        if ((i11 | i12 | i13 | i14 | i15 | i16 | i17 | i18) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4717b;
        if (byteOrder == f4714e) {
            return (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + (((long) i13) << 16) + (((long) i12) << 8) + ((long) i11);
        }
        if (byteOrder == f4715f) {
            return (((long) i11) << 56) + (((long) i12) << 48) + (((long) i13) << 40) + (((long) i14) << 32) + (((long) i15) << 24) + (((long) i16) << 16) + (((long) i17) << 8) + ((long) i18);
        }
        throw new IOException("Invalid byte order: " + this.f4717b);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i10 = this.f4719d + 2;
        this.f4719d = i10;
        if (i10 > this.f4718c) {
            throw new EOFException();
        }
        int i11 = this.f4716a.read();
        int i12 = this.f4716a.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4717b;
        if (byteOrder == f4714e) {
            return (short) ((i12 << 8) + i11);
        }
        if (byteOrder == f4715f) {
            return (short) ((i11 << 8) + i12);
        }
        throw new IOException("Invalid byte order: " + this.f4717b);
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        this.f4719d += 2;
        return this.f4716a.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        this.f4719d++;
        return this.f4716a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i10 = this.f4719d + 2;
        this.f4719d = i10;
        if (i10 > this.f4718c) {
            throw new EOFException();
        }
        int i11 = this.f4716a.read();
        int i12 = this.f4716a.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4717b;
        if (byteOrder == f4714e) {
            return (i12 << 8) + i11;
        }
        if (byteOrder == f4715f) {
            return (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.f4717b);
    }

    @Override // java.io.DataInput
    public int skipBytes(int i10) throws IOException {
        int iMin = Math.min(i10, this.f4718c - this.f4719d);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.f4716a.skipBytes(iMin - iSkipBytes);
        }
        this.f4719d += iSkipBytes;
        return iSkipBytes;
    }

    c(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.f4717b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f4716a = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.f4718c = iAvailable;
        this.f4719d = 0;
        dataInputStream.mark(iAvailable);
        this.f4717b = byteOrder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f4716a.read(bArr, i10, i11);
        this.f4719d += i12;
        return i12;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        int length = this.f4719d + bArr.length;
        this.f4719d = length;
        if (length <= this.f4718c) {
            if (this.f4716a.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    c(byte[] bArr) throws IOException {
        this(new ByteArrayInputStream(bArr));
    }
}