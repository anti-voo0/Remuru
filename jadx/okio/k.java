package okio;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Lokio/k;", "Lokio/a1;", "<init>", "()V", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "Lokio/f1;", "I", "()Lokio/f1;", "close", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class k implements a1 {
    @Override // okio.a1
    @qd.l
    public f1 I() {
        return f1.f115747f;
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() {
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws EOFException {
        Intrinsics.p(source, "source");
        source.skip(j10);
    }
}