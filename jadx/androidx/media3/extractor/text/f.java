package androidx.media3.extractor.text;

import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.o7;
import com.google.common.collect.z8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: CuesWithTimingSubtitle.java */
/* JADX INFO: loaded from: classes3.dex */
final class f implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f56705c = "CuesWithTimingSubtitle";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z8<d> f56706d = z8.c0().k0(new e());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k6<k6<androidx.media3.common.text.a>> f56707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f56708b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(List<d> list) {
        if (list.size() == 1) {
            d dVar = (d) o7.J(list.iterator());
            long jG = g(dVar.f56630b);
            if (dVar.f56631c == -9223372036854775807L) {
                this.f56707a = k6.J(dVar.f56629a);
                this.f56708b = new long[]{jG};
                return;
            } else {
                this.f56707a = k6.M(dVar.f56629a, k6.I());
                this.f56708b = new long[]{jG, dVar.f56631c + jG};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f56708b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        k6 k6VarI0 = k6.i0(f56706d, list);
        int i10 = 0;
        for (int i11 = 0; i11 < k6VarI0.size(); i11++) {
            d dVar2 = (d) k6VarI0.get(i11);
            long jG2 = g(dVar2.f56630b);
            long j10 = dVar2.f56631c + jG2;
            if (i10 != 0) {
                int i12 = i10 - 1;
                long j11 = this.f56708b[i12];
                if (j11 < jG2) {
                    this.f56708b[i10] = jG2;
                    arrayList.add(dVar2.f56629a);
                    i10++;
                } else if (j11 == jG2 && ((k6) arrayList.get(i12)).isEmpty()) {
                    arrayList.set(i12, dVar2.f56629a);
                } else {
                    c0.n("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f56708b[i12] = jG2;
                    arrayList.set(i12, dVar2.f56629a);
                }
            }
            if (dVar2.f56631c != -9223372036854775807L) {
                this.f56708b[i10] = j10;
                arrayList.add(k6.I());
                i10++;
            }
        }
        this.f56707a = k6.z(arrayList);
    }

    private static long g(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // androidx.media3.extractor.text.j
    public long a(int i10) {
        j0.d(i10 < this.f56707a.size());
        return this.f56708b[i10];
    }

    @Override // androidx.media3.extractor.text.j
    public int b() {
        return this.f56707a.size();
    }

    @Override // androidx.media3.extractor.text.j
    public int c(long j10) {
        int iJ = r1.j(this.f56708b, j10, false, false);
        if (iJ < this.f56707a.size()) {
            return iJ;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public k6<androidx.media3.common.text.a> d(long j10) {
        int iN = r1.n(this.f56708b, j10, true, false);
        return iN == -1 ? k6.I() : this.f56707a.get(iN);
    }
}