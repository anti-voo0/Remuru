package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.d;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BufferAllocator.java */
/* JADX INFO: loaded from: classes5.dex */
@y
abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f86997a = new a();

    /* JADX INFO: compiled from: BufferAllocator.java */
    class a extends r {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r
        public d a(int capacity) {
            return d.j(ByteBuffer.allocateDirect(capacity));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r
        public d b(int capacity) {
            return new d.b(new byte[capacity], 0, capacity);
        }
    }

    r() {
    }

    public static r c() {
        return f86997a;
    }

    public abstract d a(int capacity);

    public abstract d b(int capacity);
}