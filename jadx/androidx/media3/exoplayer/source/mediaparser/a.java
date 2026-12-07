package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaParser$SeekableInputReader;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.b0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.io.IOException;

/* JADX INFO: compiled from: InputReaderAdapterV30.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@x0(30)
public final class a implements MediaParser$SeekableInputReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private b0 f53369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f53371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f53372d;

    public long a() {
        long j10 = this.f53372d;
        this.f53372d = -1L;
        return j10;
    }

    public void b(long j10) {
        this.f53371c = j10;
    }

    public void c(b0 b0Var, long j10) {
        this.f53369a = b0Var;
        this.f53370b = j10;
        this.f53372d = -1L;
    }

    public long getLength() {
        return this.f53370b;
    }

    public long getPosition() {
        return this.f53371c;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        b0 b0Var = this.f53369a;
        r1.o(b0Var);
        int i12 = b0Var.read(bArr, i10, i11);
        this.f53371c += (long) i12;
        return i12;
    }

    public void seekToPosition(long j10) {
        this.f53372d = j10;
    }
}