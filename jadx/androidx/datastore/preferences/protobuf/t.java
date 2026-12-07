package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.d;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BufferAllocator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t f45128a = new a();

    /* JADX INFO: compiled from: BufferAllocator.java */
    static class a extends t {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.t
        public d a(int i10) {
            return d.j(ByteBuffer.allocateDirect(i10));
        }

        @Override // androidx.datastore.preferences.protobuf.t
        public d b(int i10) {
            return new d.b(new byte[i10], 0, i10);
        }
    }

    t() {
    }

    public static t c() {
        return f45128a;
    }

    public abstract d a(int i10);

    public abstract d b(int i10);
}