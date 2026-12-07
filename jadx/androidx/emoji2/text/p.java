package androidx.emoji2.text;

import android.content.res.AssetManager;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.x0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.UShort;

/* JADX INFO: compiled from: MetadataListReader.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.d
@c1({c1.a.LIBRARY})
@x0(19)
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f45676a = 1164798569;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f45677b = 1701669481;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f45678c = 1835365473;

    /* JADX INFO: compiled from: MetadataListReader.java */
    private static class a implements d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private final ByteBuffer f45679c;

        a(@o0 ByteBuffer byteBuffer) {
            this.f45679c = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.p.d
        public void c(int i10) throws IOException {
            ByteBuffer byteBuffer = this.f45679c;
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // androidx.emoji2.text.p.d
        public int d() throws IOException {
            return this.f45679c.getInt();
        }

        @Override // androidx.emoji2.text.p.d
        public long e() throws IOException {
            return ((long) this.f45679c.getInt()) & 4294967295L;
        }

        @Override // androidx.emoji2.text.p.d
        public long getPosition() {
            return this.f45679c.position();
        }

        @Override // androidx.emoji2.text.p.d
        public int readUnsignedShort() throws IOException {
            return this.f45679c.getShort() & UShort.f107783d;
        }
    }

    /* JADX INFO: compiled from: MetadataListReader.java */
    private static class b implements d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private final byte[] f45680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private final ByteBuffer f45681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @o0
        private final InputStream f45682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f45683f = 0;

        b(@o0 InputStream inputStream) {
            this.f45682e = inputStream;
            byte[] bArr = new byte[4];
            this.f45680c = bArr;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.f45681d = byteBufferWrap;
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        }

        private void a(@g0(from = 0, to = 4) int i10) throws IOException {
            if (this.f45682e.read(this.f45680c, 0, i10) != i10) {
                throw new IOException("read failed");
            }
            this.f45683f += (long) i10;
        }

        @Override // androidx.emoji2.text.p.d
        public void c(int i10) throws IOException {
            while (i10 > 0) {
                int iSkip = (int) this.f45682e.skip(i10);
                if (iSkip < 1) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i10 -= iSkip;
                this.f45683f += (long) iSkip;
            }
        }

        @Override // androidx.emoji2.text.p.d
        public int d() throws IOException {
            this.f45681d.position(0);
            a(4);
            return this.f45681d.getInt();
        }

        @Override // androidx.emoji2.text.p.d
        public long e() throws IOException {
            this.f45681d.position(0);
            a(4);
            return ((long) this.f45681d.getInt()) & 4294967295L;
        }

        @Override // androidx.emoji2.text.p.d
        public long getPosition() {
            return this.f45683f;
        }

        @Override // androidx.emoji2.text.p.d
        public int readUnsignedShort() throws IOException {
            this.f45681d.position(0);
            a(2);
            return this.f45681d.getShort() & UShort.f107783d;
        }
    }

    /* JADX INFO: compiled from: MetadataListReader.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f45684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f45685b;

        c(long j10, long j11) {
            this.f45684a = j10;
            this.f45685b = j11;
        }

        long a() {
            return this.f45685b;
        }

        long b() {
            return this.f45684a;
        }
    }

    /* JADX INFO: compiled from: MetadataListReader.java */
    private interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f45686a = 2;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f45687b = 4;

        void c(int i10) throws IOException;

        int d() throws IOException;

        long e() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;
    }

    private p() {
    }

    private static c a(d dVar) throws IOException {
        long jE;
        dVar.c(4);
        int unsignedShort = dVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        dVar.c(6);
        int i10 = 0;
        while (true) {
            if (i10 >= unsignedShort) {
                jE = -1;
                break;
            }
            int iD = dVar.d();
            dVar.c(4);
            jE = dVar.e();
            dVar.c(4);
            if (1835365473 == iD) {
                break;
            }
            i10++;
        }
        if (jE != -1) {
            dVar.c((int) (jE - dVar.getPosition()));
            dVar.c(12);
            long jE2 = dVar.e();
            for (int i11 = 0; i11 < jE2; i11++) {
                int iD2 = dVar.d();
                long jE3 = dVar.e();
                long jE4 = dVar.e();
                if (f45676a == iD2 || f45677b == iD2) {
                    return new c(jE3 + jE, jE4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    static androidx.emoji2.text.flatbuffer.o b(AssetManager assetManager, String str) throws IOException {
        InputStream inputStreamOpen = assetManager.open(str);
        try {
            androidx.emoji2.text.flatbuffer.o oVarC = c(inputStreamOpen);
            inputStreamOpen.close();
            return oVarC;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static androidx.emoji2.text.flatbuffer.o c(InputStream inputStream) throws IOException {
        b bVar = new b(inputStream);
        c cVarA = a(bVar);
        bVar.c((int) (cVarA.b() - bVar.getPosition()));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) cVarA.a());
        int i10 = inputStream.read(byteBufferAllocate.array());
        if (i10 == cVarA.a()) {
            return androidx.emoji2.text.flatbuffer.o.G(byteBufferAllocate);
        }
        throw new IOException("Needed " + cVarA.a() + " bytes, got " + i10);
    }

    static androidx.emoji2.text.flatbuffer.o d(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) a(new a(byteBufferDuplicate)).b());
        return androidx.emoji2.text.flatbuffer.o.G(byteBufferDuplicate);
    }

    static long e(int i10) {
        return ((long) i10) & 4294967295L;
    }

    static int f(short s10) {
        return s10 & UShort.f107783d;
    }
}