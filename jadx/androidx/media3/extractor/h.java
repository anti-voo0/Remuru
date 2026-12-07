package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: ChunkIndexMerger.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Long, g> f55475a = new LinkedHashMap();

    public void a(g gVar) {
        long[] jArr = gVar.f55472e;
        if (jArr.length <= 0 || this.f55475a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.f55475a.put(Long.valueOf(gVar.f55472e[0]), gVar);
    }

    public void b() {
        this.f55475a.clear();
    }

    public g c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (g gVar : this.f55475a.values()) {
            arrayList.add(gVar.f55469b);
            arrayList2.add(gVar.f55470c);
            arrayList3.add(gVar.f55471d);
            arrayList4.add(gVar.f55472e);
        }
        return new g(com.google.common.primitives.l.g((int[][]) arrayList.toArray(new int[arrayList.size()][])), com.google.common.primitives.n.f((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), com.google.common.primitives.n.f((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), com.google.common.primitives.n.f((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public int d() {
        return this.f55475a.size();
    }
}