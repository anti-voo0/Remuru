package okio.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.c1;
import okio.y;

/* JADX INFO: compiled from: FixedLengthSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Lokio/internal/j;", "Lokio/y;", "Lokio/c1;", "delegate", "", "size", "", "truncate", "<init>", "(Lokio/c1;JZ)V", "Lokio/l;", "newSize", "", "c", "(Lokio/l;J)V", "sink", "byteCount", "D4", "(Lokio/l;J)J", "b", "J", "Z", "d", "bytesReceived", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class j extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f115813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f115814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f115815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@qd.l c1 delegate, long j10, boolean z10) {
        super(delegate);
        Intrinsics.p(delegate, "delegate");
        this.f115813b = j10;
        this.f115814c = z10;
    }

    private final void c(okio.l lVar, long j10) throws IOException {
        okio.l lVar2 = new okio.l();
        lVar2.o3(lVar);
        lVar.m3(lVar2, j10);
        lVar2.c();
    }

    @Override // okio.y, okio.c1
    public long D4(@qd.l okio.l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        long j11 = this.f115815d;
        long j12 = this.f115813b;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f115814c) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long jD4 = super.D4(sink, j10);
        if (jD4 != -1) {
            this.f115815d += jD4;
        }
        long j14 = this.f115815d;
        long j15 = this.f115813b;
        if ((j14 >= j15 || jD4 != -1) && j14 <= j15) {
            return jD4;
        }
        if (jD4 > 0 && j14 > j15) {
            c(sink, sink.size() - (this.f115815d - this.f115813b));
        }
        throw new IOException("expected " + this.f115813b + " bytes but got " + this.f115815d);
    }
}