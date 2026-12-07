package okio;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForwardingSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lokio/x;", "Lokio/a1;", "delegate", "<init>", "(Lokio/a1;)V", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "Lokio/f1;", "I", "()Lokio/f1;", "close", "", "toString", "()Ljava/lang/String;", "a", "()Lokio/a1;", "Lokio/a1;", "b", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class x implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a1 f115983a;

    public x(@qd.l a1 delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f115983a = delegate;
    }

    @Override // okio.a1
    @qd.l
    public f1 I() {
        return this.f115983a.I();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "delegate", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_delegate")
    public final a1 a() {
        return this.f115983a;
    }

    @qd.l
    @JvmName(name = "delegate")
    public final a1 b() {
        return this.f115983a;
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115983a.close();
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() throws IOException {
        this.f115983a.flush();
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        this.f115983a.m3(source, j10);
    }

    @qd.l
    public String toString() {
        return getClass().getSimpleName() + '(' + this.f115983a + ')';
    }
}