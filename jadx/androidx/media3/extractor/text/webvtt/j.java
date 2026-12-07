package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.a;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WebvttSubtitle.java */
/* JADX INFO: loaded from: classes3.dex */
final class j implements androidx.media3.extractor.text.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f57160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f57161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f57162c;

    public j(List<d> list) {
        this.f57160a = Collections.unmodifiableList(new ArrayList(list));
        this.f57161b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f57161b;
            jArr[i11] = dVar.f57100b;
            jArr[i11 + 1] = dVar.f57101c;
        }
        long[] jArr2 = this.f57161b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f57162c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // androidx.media3.extractor.text.j
    public long a(int i10) {
        j0.d(i10 >= 0);
        j0.d(i10 < this.f57162c.length);
        return this.f57162c[i10];
    }

    @Override // androidx.media3.extractor.text.j
    public int b() {
        return this.f57162c.length;
    }

    @Override // androidx.media3.extractor.text.j
    public int c(long j10) {
        int iJ = r1.j(this.f57162c, j10, false, false);
        if (iJ < this.f57162c.length) {
            return iJ;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.j
    public List<androidx.media3.common.text.a> d(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f57160a.size(); i10++) {
            long[] jArr = this.f57161b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = this.f57160a.get(i10);
                androidx.media3.common.text.a aVar = dVar.f57099a;
                if (aVar.f48701e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new i());
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            a.c cVarA = ((d) arrayList2.get(i12)).f57099a.a();
            cVarA.u((-1) - i12, 1);
            arrayList.add(cVarA.a());
        }
        return arrayList;
    }
}