package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.h1;
import androidx.media3.datasource.v;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MediaChunkIterator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f53113a = new a();

    /* JADX INFO: compiled from: MediaChunkIterator.java */
    class a implements o {
        a() {
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public boolean b() {
            return true;
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public long c() {
            throw new NoSuchElementException();
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public v d() {
            throw new NoSuchElementException();
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public boolean next() {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public void reset() {
        }
    }

    long a();

    boolean b();

    long c();

    v d();

    boolean next();

    void reset();
}