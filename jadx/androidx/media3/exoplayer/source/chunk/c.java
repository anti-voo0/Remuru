package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.source.chunk.g;
import androidx.media3.exoplayer.source.p1;
import androidx.media3.extractor.a1;

/* JADX INFO: compiled from: BaseMediaChunkOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c implements g.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f53029c = "BaseMediaChunkOutput";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f53030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p1[] f53031b;

    public c(int[] iArr, p1[] p1VarArr) {
        this.f53030a = iArr;
        this.f53031b = p1VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f53031b.length];
        int i10 = 0;
        while (true) {
            p1[] p1VarArr = this.f53031b;
            if (i10 >= p1VarArr.length) {
                return iArr;
            }
            iArr[i10] = p1VarArr[i10].L();
            i10++;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.g.b
    public a1 b(int i10, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.f53030a;
            if (i12 >= iArr.length) {
                c0.d("BaseMediaChunkOutput", "Unmatched track of type: " + i11);
                return new androidx.media3.extractor.o();
            }
            if (i11 == iArr[i12]) {
                return this.f53031b[i12];
            }
            i12++;
        }
    }

    public void c(long j10) {
        for (p1 p1Var : this.f53031b) {
            p1Var.g0(j10);
        }
    }
}