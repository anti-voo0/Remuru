package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.collect.n7;
import com.google.common.collect.o7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: BaseUrlExclusionList.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f51379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Long> f51380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<List<Pair<String, Integer>>, androidx.media3.exoplayer.dash.manifest.b> f51381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Random f51382d;

    public b() {
        this(new Random());
    }

    private static <T> void b(T t10, long j10, Map<T, Long> map) {
        if (map.containsKey(t10)) {
            Long l10 = map.get(t10);
            r1.o(l10);
            j10 = Math.max(j10, l10.longValue());
        }
        map.put(t10, Long.valueOf(j10));
    }

    private List<androidx.media3.exoplayer.dash.manifest.b> c(List<androidx.media3.exoplayer.dash.manifest.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.f51379a);
        h(jElapsedRealtime, this.f51380b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            androidx.media3.exoplayer.dash.manifest.b bVar = list.get(i10);
            if (!this.f51379a.containsKey(bVar.f51489b) && !this.f51380b.containsKey(Integer.valueOf(bVar.f51490c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(androidx.media3.exoplayer.dash.manifest.b bVar, androidx.media3.exoplayer.dash.manifest.b bVar2) {
        int iCompare = Integer.compare(bVar.f51490c, bVar2.f51490c);
        return iCompare != 0 ? iCompare : bVar.f51489b.compareTo(bVar2.f51489b);
    }

    public static int f(List<androidx.media3.exoplayer.dash.manifest.b> list) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashSet.add(Integer.valueOf(list.get(i10).f51490c));
        }
        return hashSet.size();
    }

    private static <T> void h(long j10, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            map.remove(arrayList.get(i10));
        }
    }

    private androidx.media3.exoplayer.dash.manifest.b k(List<androidx.media3.exoplayer.dash.manifest.b> list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += list.get(i11).f51491d;
        }
        int iNextInt = this.f51382d.nextInt(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            androidx.media3.exoplayer.dash.manifest.b bVar = list.get(i13);
            i12 += bVar.f51491d;
            if (iNextInt < i12) {
                return bVar;
            }
        }
        return (androidx.media3.exoplayer.dash.manifest.b) n7.w(list);
    }

    public void e(androidx.media3.exoplayer.dash.manifest.b bVar, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j10;
        b(bVar.f51489b, jElapsedRealtime, this.f51379a);
        int i10 = bVar.f51490c;
        if (i10 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i10), jElapsedRealtime, this.f51380b);
        }
    }

    public int g(List<androidx.media3.exoplayer.dash.manifest.b> list) {
        HashSet hashSet = new HashSet();
        List<androidx.media3.exoplayer.dash.manifest.b> listC = c(list);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listC;
            if (i10 >= arrayList.size()) {
                return hashSet.size();
            }
            hashSet.add(Integer.valueOf(((androidx.media3.exoplayer.dash.manifest.b) arrayList.get(i10)).f51490c));
            i10++;
        }
    }

    public void i() {
        this.f51379a.clear();
        this.f51380b.clear();
        this.f51381c.clear();
    }

    @q0
    public androidx.media3.exoplayer.dash.manifest.b j(List<androidx.media3.exoplayer.dash.manifest.b> list) {
        List<androidx.media3.exoplayer.dash.manifest.b> listC = c(list);
        ArrayList arrayList = (ArrayList) listC;
        if (arrayList.size() < 2) {
            return (androidx.media3.exoplayer.dash.manifest.b) o7.I(arrayList.iterator(), null);
        }
        Collections.sort(listC, new a());
        ArrayList arrayList2 = new ArrayList();
        int i10 = ((androidx.media3.exoplayer.dash.manifest.b) arrayList.get(0)).f51490c;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList.size()) {
                break;
            }
            androidx.media3.exoplayer.dash.manifest.b bVar = (androidx.media3.exoplayer.dash.manifest.b) arrayList.get(i11);
            if (i10 == bVar.f51490c) {
                arrayList2.add(new Pair(bVar.f51489b, Integer.valueOf(bVar.f51491d)));
                i11++;
            } else if (arrayList2.size() == 1) {
                return (androidx.media3.exoplayer.dash.manifest.b) arrayList.get(0);
            }
        }
        androidx.media3.exoplayer.dash.manifest.b bVar2 = this.f51381c.get(arrayList2);
        if (bVar2 != null) {
            return bVar2;
        }
        androidx.media3.exoplayer.dash.manifest.b bVarK = k(arrayList.subList(0, arrayList2.size()));
        this.f51381c.put(arrayList2, bVarK);
        return bVarK;
    }

    @m1
    b(Random random) {
        this.f51381c = new HashMap();
        this.f51382d = random;
        this.f51379a = new HashMap();
        this.f51380b = new HashMap();
    }
}