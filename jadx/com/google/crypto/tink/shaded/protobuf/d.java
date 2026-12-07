package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AllocatedBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
@y
abstract class d {

    /* JADX INFO: compiled from: AllocatedBuffer.java */
    class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f86780a;

        a(final ByteBuffer val$buffer) {
            this.f86780a = val$buffer;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public byte[] a() {
            return this.f86780a.array();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int b() {
            return this.f86780a.arrayOffset();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public boolean c() {
            return this.f86780a.hasArray();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public boolean d() {
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int e() {
            return this.f86780a.limit();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public ByteBuffer f() {
            return this.f86780a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int g() {
            return this.f86780a.position();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public d h(int position) {
            this.f86780a.position(position);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int i() {
            return this.f86780a.remaining();
        }
    }

    /* JADX INFO: compiled from: AllocatedBuffer.java */
    class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f86781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f86782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f86783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f86784d;

        b(final byte[] val$bytes, final int val$offset, final int val$length) {
            this.f86782b = val$bytes;
            this.f86783c = val$offset;
            this.f86784d = val$length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public byte[] a() {
            return this.f86782b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int b() {
            return this.f86783c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public boolean c() {
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public boolean d() {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int e() {
            return this.f86784d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public ByteBuffer f() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int g() {
            return this.f86781a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public d h(int position) {
            if (position < 0 || position > this.f86784d) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid position: ", position));
            }
            this.f86781a = position;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d
        public int i() {
            return this.f86784d - this.f86781a;
        }
    }

    d() {
    }

    public static d j(final ByteBuffer buffer) {
        r1.e(buffer, "buffer");
        return new a(buffer);
    }

    public static d k(byte[] bytes) {
        return new b(bytes, 0, bytes.length);
    }

    public static d l(final byte[] bytes, final int offset, final int length) {
        if (offset < 0 || length < 0 || offset + length > bytes.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bytes.length), Integer.valueOf(offset), Integer.valueOf(length)));
        }
        return new b(bytes, offset, length);
    }

    private static d m(final byte[] bytes, final int offset, final int length) {
        return new b(bytes, offset, length);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract int e();

    public abstract ByteBuffer f();

    public abstract int g();

    @x
    public abstract d h(int position);

    public abstract int i();
}