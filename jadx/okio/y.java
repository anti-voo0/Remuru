package okio;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForwardingSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lokio/y;", "Lokio/c1;", "delegate", "<init>", "(Lokio/c1;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "a", "()Lokio/c1;", "Lokio/c1;", "b", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class y implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c1 f115994a;

    public y(@qd.l c1 delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f115994a = delegate;
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        return this.f115994a.D4(sink, j10);
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115994a.I();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "delegate", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_delegate")
    public final c1 a() {
        return this.f115994a;
    }

    @qd.l
    @JvmName(name = "delegate")
    public final c1 b() {
        return this.f115994a;
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115994a.close();
    }

    @qd.l
    public String toString() {
        return getClass().getSimpleName() + '(' + this.f115994a + ')';
    }
}