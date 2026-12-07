package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.u;
import androidx.media3.datasource.v;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DataChunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class l extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f53104l = 16384;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f53105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f53106k;

    public l(androidx.media3.datasource.o oVar, v vVar, int i10, m0 m0Var, int i11, @q0 Object obj, @q0 byte[] bArr) {
        super(oVar, vVar, i10, m0Var, i11, obj, -9223372036854775807L, -9223372036854775807L);
        this.f53105j = bArr == null ? r1.f48988f : bArr;
    }

    private void i(int i10) {
        byte[] bArr = this.f53105j;
        if (bArr.length < i10 + 16384) {
            this.f53105j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void a() throws IOException {
        try {
            this.f53064i.a(this.f53057b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f53106k) {
                i(i11);
                i10 = this.f53064i.read(this.f53105j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f53106k) {
                g(this.f53105j, i11);
            }
            u.a(this.f53064i);
        } catch (Throwable th) {
            u.a(this.f53064i);
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void c() {
        this.f53106k = true;
    }

    protected abstract void g(byte[] bArr, int i10) throws IOException;

    public byte[] h() {
        return this.f53105j;
    }
}