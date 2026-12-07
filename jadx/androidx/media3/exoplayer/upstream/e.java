package androidx.media3.exoplayer.upstream;

import androidx.annotation.q0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.cache.Cache;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: compiled from: CachedRegionTracker.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e implements Cache.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f54153f = "CachedRegionTracker";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f54154g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f54155h = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f54156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f54157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.extractor.g f54158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TreeSet<a> f54159d = new TreeSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f54160e = new a(0, 0);

    /* JADX INFO: compiled from: CachedRegionTracker.java */
    private static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f54161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f54162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f54163c;

        public a(long j10, long j11) {
            this.f54161a = j10;
            this.f54162b = j11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f54161a, aVar.f54161a);
        }
    }

    public e(Cache cache, String str, androidx.media3.extractor.g gVar) {
        this.f54156a = cache;
        this.f54157b = str;
        this.f54158c = gVar;
        synchronized (this) {
            try {
                Iterator itDescendingIterator = cache.d(str, this).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    h((androidx.media3.datasource.cache.g) itDescendingIterator.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h(androidx.media3.datasource.cache.g gVar) {
        long j10 = gVar.f49961b;
        a aVar = new a(j10, gVar.f49962c + j10);
        a aVarFloor = this.f54159d.floor(aVar);
        a aVarCeiling = this.f54159d.ceiling(aVar);
        boolean zI = i(aVarFloor, aVar);
        if (i(aVar, aVarCeiling)) {
            if (zI) {
                aVarFloor.f54162b = aVarCeiling.f54162b;
                aVarFloor.f54163c = aVarCeiling.f54163c;
            } else {
                aVar.f54162b = aVarCeiling.f54162b;
                aVar.f54163c = aVarCeiling.f54163c;
                this.f54159d.add(aVar);
            }
            this.f54159d.remove(aVarCeiling);
            return;
        }
        if (!zI) {
            int iBinarySearch = Arrays.binarySearch(this.f54158c.f55470c, aVar.f54162b);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            aVar.f54163c = iBinarySearch;
            this.f54159d.add(aVar);
            return;
        }
        aVarFloor.f54162b = aVar.f54162b;
        int i10 = aVarFloor.f54163c;
        while (true) {
            androidx.media3.extractor.g gVar2 = this.f54158c;
            if (i10 >= gVar2.f55468a - 1) {
                break;
            }
            int i11 = i10 + 1;
            if (gVar2.f55470c[i11] > aVarFloor.f54162b) {
                break;
            } else {
                i10 = i11;
            }
        }
        aVarFloor.f54163c = i10;
    }

    private boolean i(@q0 a aVar, @q0 a aVar2) {
        return (aVar == null || aVar2 == null || aVar.f54162b != aVar2.f54161a) ? false : true;
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void d(Cache cache, androidx.media3.datasource.cache.g gVar, androidx.media3.datasource.cache.g gVar2) {
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public synchronized void e(Cache cache, androidx.media3.datasource.cache.g gVar) {
        h(gVar);
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public synchronized void f(Cache cache, androidx.media3.datasource.cache.g gVar) {
        long j10 = gVar.f49961b;
        a aVar = new a(j10, gVar.f49962c + j10);
        a aVarFloor = this.f54159d.floor(aVar);
        if (aVarFloor == null) {
            c0.d("CachedRegionTracker", "Removed a span we were not aware of");
            return;
        }
        this.f54159d.remove(aVarFloor);
        long j11 = aVarFloor.f54161a;
        long j12 = aVar.f54161a;
        if (j11 < j12) {
            a aVar2 = new a(j11, j12);
            int iBinarySearch = Arrays.binarySearch(this.f54158c.f55470c, j12);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            aVar2.f54163c = iBinarySearch;
            this.f54159d.add(aVar2);
        }
        long j13 = aVarFloor.f54162b;
        long j14 = aVar.f54162b;
        if (j13 > j14) {
            a aVar3 = new a(j14 + 1, j13);
            aVar3.f54163c = aVarFloor.f54163c;
            this.f54159d.add(aVar3);
        }
    }

    public synchronized int g(long j10) {
        int i10;
        a aVar = this.f54160e;
        aVar.f54161a = j10;
        a aVarFloor = this.f54159d.floor(aVar);
        if (aVarFloor != null) {
            long j11 = aVarFloor.f54162b;
            if (j10 <= j11 && (i10 = aVarFloor.f54163c) != -1) {
                androidx.media3.extractor.g gVar = this.f54158c;
                if (i10 == gVar.f55468a - 1) {
                    if (j11 == gVar.f55470c[i10] + ((long) gVar.f55469b[i10])) {
                        return -2;
                    }
                }
                return (int) ((gVar.f55472e[i10] + ((gVar.f55471d[i10] * (j11 - gVar.f55470c[i10])) / ((long) gVar.f55469b[i10]))) / 1000);
            }
        }
        return -1;
    }

    public void j() {
        this.f54156a.k(this.f54157b, this);
    }
}