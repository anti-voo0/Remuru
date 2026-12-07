package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lokio/f0;", "Lokio/c1;", "Ljava/io/InputStream;", "input", "Lokio/f1;", "timeout", "<init>", "(Ljava/io/InputStream;Lokio/f1;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "", "close", "()V", "I", "()Lokio/f1;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/io/InputStream;", "b", "Lokio/f1;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,236:1\n1#2:237\n86#3:238\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n*L\n92#1:238\n*E\n"})
class f0 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final InputStream f115744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f1 f115745b;

    public f0(@qd.l InputStream input, @qd.l f1 timeout) {
        Intrinsics.p(input, "input");
        Intrinsics.p(timeout, "timeout");
        this.f115744a = input;
        this.f115745b = timeout;
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        try {
            this.f115745b.j();
            x0 x0VarG0 = sink.g0(1);
            int i10 = this.f115744a.read(x0VarG0.f115987a, x0VarG0.f115989c, (int) Math.min(j10, 8192 - x0VarG0.f115989c));
            if (i10 != -1) {
                x0VarG0.f115989c += i10;
                long j11 = i10;
                sink.a0(sink.size() + j11);
                return j11;
            }
            if (x0VarG0.f115988b != x0VarG0.f115989c) {
                return -1L;
            }
            sink.f115892a = x0VarG0.b();
            y0.d(x0VarG0);
            return -1L;
        } catch (AssertionError e10) {
            if (n0.j(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115745b;
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115744a.close();
    }

    @qd.l
    public String toString() {
        return "source(" + this.f115744a + ')';
    }
}