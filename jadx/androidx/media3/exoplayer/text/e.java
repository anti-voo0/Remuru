package androidx.media3.exoplayer.text;

import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.z8;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MergingCuesResolver.java */
/* JADX INFO: loaded from: classes3.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z8<androidx.media3.extractor.text.d> f53869b = z8.c0().k0(new c()).k(z8.c0().l0().k0(new d()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.media3.extractor.text.d> f53870a = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.text.a
    public k6<androidx.media3.common.text.a> a(long j10) {
        if (!this.f53870a.isEmpty()) {
            if (j10 >= this.f53870a.get(0).f56630b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f53870a.size(); i10++) {
                    androidx.media3.extractor.text.d dVar = this.f53870a.get(i10);
                    if (j10 >= dVar.f56630b && j10 < dVar.f56632d) {
                        arrayList.add(dVar);
                    }
                    if (j10 < dVar.f56630b) {
                        break;
                    }
                }
                k6 k6VarI0 = k6.i0(f53869b, arrayList);
                k6.a aVar = new k6.a();
                for (int i11 = 0; i11 < k6VarI0.size(); i11++) {
                    aVar.l(((androidx.media3.extractor.text.d) k6VarI0.get(i11)).f56629a);
                }
                return aVar.e();
            }
        }
        return k6.I();
    }

    @Override // androidx.media3.exoplayer.text.a
    public long b(long j10) {
        int i10 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            if (i10 >= this.f53870a.size()) {
                break;
            }
            long j11 = this.f53870a.get(i10).f56630b;
            long j12 = this.f53870a.get(i10).f56632d;
            if (j10 < j11) {
                jMin = jMin == -9223372036854775807L ? j11 : Math.min(jMin, j11);
            } else {
                if (j10 < j12) {
                    jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
                }
                i10++;
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.text.a
    public void c(long j10) {
        int i10 = 0;
        while (i10 < this.f53870a.size()) {
            long j11 = this.f53870a.get(i10).f56630b;
            if (j10 > j11 && j10 > this.f53870a.get(i10).f56632d) {
                this.f53870a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }

    @Override // androidx.media3.exoplayer.text.a
    public void clear() {
        this.f53870a.clear();
    }

    @Override // androidx.media3.exoplayer.text.a
    public boolean d(androidx.media3.extractor.text.d dVar, long j10) {
        j0.d(dVar.f56630b != -9223372036854775807L);
        j0.d(dVar.f56631c != -9223372036854775807L);
        boolean z10 = dVar.f56630b <= j10 && j10 < dVar.f56632d;
        for (int size = this.f53870a.size() - 1; size >= 0; size--) {
            if (dVar.f56630b >= this.f53870a.get(size).f56630b) {
                this.f53870a.add(size + 1, dVar);
                return z10;
            }
        }
        this.f53870a.add(0, dVar);
        return z10;
    }

    @Override // androidx.media3.exoplayer.text.a
    public long e(long j10) {
        if (this.f53870a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < this.f53870a.get(0).f56630b) {
            return -9223372036854775807L;
        }
        long jMax = this.f53870a.get(0).f56630b;
        for (int i10 = 0; i10 < this.f53870a.size(); i10++) {
            long j11 = this.f53870a.get(i10).f56630b;
            long j12 = this.f53870a.get(i10).f56632d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }
}