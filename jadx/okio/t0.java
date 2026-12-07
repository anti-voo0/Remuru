package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PeekSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lokio/t0;", "Lokio/c1;", "Lokio/n;", "upstream", "<init>", "(Lokio/n;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "", "close", "()V", "a", "Lokio/n;", "b", "Lokio/l;", "buffer", "Lokio/x0;", "c", "Lokio/x0;", "expectedSegment", "", "d", "expectedPos", "", "e", "Z", "closed", "f", "J", "pos", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekSource.kt\nokio/PeekSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class t0 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f115941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final l f115942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private x0 f115943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f115944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f115945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f115946f;

    public t0(@qd.l n upstream) {
        Intrinsics.p(upstream, "upstream");
        this.f115941a = upstream;
        l buffer = upstream.getBuffer();
        this.f115942b = buffer;
        x0 x0Var = buffer.f115892a;
        this.f115943c = x0Var;
        this.f115944d = x0Var != null ? x0Var.f115988b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f115988b) goto L15;
     */
    @Override // okio.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long D4(@qd.l l sink, long j10) {
        x0 x0Var;
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (this.f115945e) {
            throw new IllegalStateException("closed");
        }
        x0 x0Var2 = this.f115943c;
        if (x0Var2 != null) {
            x0 x0Var3 = this.f115942b.f115892a;
            if (x0Var2 == x0Var3) {
                int i10 = this.f115944d;
                Intrinsics.m(x0Var3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.f115941a.request(this.f115946f + 1)) {
            return -1L;
        }
        if (this.f115943c == null && (x0Var = this.f115942b.f115892a) != null) {
            this.f115943c = x0Var;
            Intrinsics.m(x0Var);
            this.f115944d = x0Var.f115988b;
        }
        long jMin = Math.min(j10, this.f115942b.size() - this.f115946f);
        this.f115942b.o(sink, this.f115946f, jMin);
        this.f115946f += jMin;
        return jMin;
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115941a.I();
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f115945e = true;
    }
}