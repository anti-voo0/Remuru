package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AllocatedBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d {

    /* JADX INFO: compiled from: AllocatedBuffer.java */
    static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f44841a;

        a(ByteBuffer byteBuffer) {
            this.f44841a = byteBuffer;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public byte[] a() {
            return this.f44841a.array();
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int b() {
            return this.f44841a.arrayOffset();
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public boolean c() {
            return this.f44841a.hasArray();
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public boolean d() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int e() {
            return this.f44841a.limit();
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public ByteBuffer f() {
            return this.f44841a;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int g() {
            return this.f44841a.position();
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public d h(int i10) {
            this.f44841a.position(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int i() {
            return this.f44841a.remaining();
        }
    }

    /* JADX INFO: compiled from: AllocatedBuffer.java */
    static class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f44843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f44844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f44845d;

        b(byte[] bArr, int i10, int i11) {
            this.f44843b = bArr;
            this.f44844c = i10;
            this.f44845d = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public byte[] a() {
            return this.f44843b;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int b() {
            return this.f44844c;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public boolean c() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public boolean d() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int e() {
            return this.f44845d;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public ByteBuffer f() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int g() {
            return this.f44842a;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public d h(int i10) {
            if (i10 < 0 || i10 > this.f44845d) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid position: ", i10));
            }
            this.f44842a = i10;
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.d
        public int i() {
            return this.f44845d - this.f44842a;
        }
    }

    d() {
    }

    public static d j(ByteBuffer byteBuffer) {
        p1.e(byteBuffer, "buffer");
        return new a(byteBuffer);
    }

    public static d k(byte[] bArr) {
        return new b(bArr, 0, bArr.length);
    }

    public static d l(byte[] bArr, int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 + i11 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        return new b(bArr, i10, i11);
    }

    private static d m(byte[] bArr, int i10, int i11) {
        return new b(bArr, i10, i11);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract int e();

    public abstract ByteBuffer f();

    public abstract int g();

    public abstract d h(int i10);

    public abstract int i();
}