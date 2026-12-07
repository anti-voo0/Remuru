package coil3.fetch;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import okio.c1;
import okio.f1;

/* JADX INFO: compiled from: ByteBufferFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljava/nio/ByteBuffer;", "Lokio/c1;", "a", "(Ljava/nio/ByteBuffer;)Lokio/c1;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: ByteBufferFetcher.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"coil3/fetch/e$a", "Lokio/c1;", "", "close", "()V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "a", "Ljava/nio/ByteBuffer;", "buffer", "", "b", "len", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f69027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f69028b;

        a(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            this.f69027a = byteBufferSlice;
            this.f69028b = byteBufferSlice.capacity();
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) {
            if (this.f69027a.position() == this.f69028b) {
                return -1L;
            }
            int iPosition = (int) (((long) this.f69027a.position()) + j10);
            int i10 = this.f69028b;
            if (iPosition > i10) {
                iPosition = i10;
            }
            this.f69027a.limit(iPosition);
            return lVar.write(this.f69027a);
        }

        @Override // okio.c1
        public f1 I() {
            return f1.f115747f;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @qd.l
    public static final c1 a(@qd.l ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }
}