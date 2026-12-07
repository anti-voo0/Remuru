package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.h1;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BaseMediaChunkIterator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class b implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f53026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f53027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f53028d;

    public b(long j10, long j11) {
        this.f53026b = j10;
        this.f53027c = j11;
        reset();
    }

    @Override // androidx.media3.exoplayer.source.chunk.o
    public boolean b() {
        return this.f53028d > this.f53027c;
    }

    protected final void e() {
        long j10 = this.f53028d;
        if (j10 < this.f53026b || j10 > this.f53027c) {
            throw new NoSuchElementException();
        }
    }

    protected final long f() {
        return this.f53028d;
    }

    @Override // androidx.media3.exoplayer.source.chunk.o
    public boolean next() {
        this.f53028d++;
        return !b();
    }

    @Override // androidx.media3.exoplayer.source.chunk.o
    public void reset() {
        this.f53028d = this.f53026b - 1;
    }
}