package com.loc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: WifiCollector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private eh f91989b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ei> f91988a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<ei> f91990c = new ArrayList<>();

    private List<ei> b(List<ei> list) {
        Collections.sort(list, new Comparator<ei>() { // from class: com.loc.dd.1
            private static int a(ei eiVar, ei eiVar2) {
                return eiVar2.f92083c - eiVar.f92083c;
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(ei eiVar, ei eiVar2) {
                return a(eiVar, eiVar2);
            }
        });
        return list;
    }

    final List<ei> a(eh ehVar, List<ei> list, boolean z10, long j10, long j11) {
        if (!b(ehVar, list, z10, j10, j11)) {
            return null;
        }
        b(this.f91990c, list);
        this.f91988a.clear();
        this.f91988a.addAll(list);
        this.f91989b = ehVar;
        return this.f91990c;
    }

    private static List<ei> a(List<ei> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ei eiVar = list.get(i10);
            map.put(Integer.valueOf(eiVar.f92083c), eiVar);
        }
        arrayList.addAll(map.values());
        return arrayList;
    }

    private void b(List<ei> list, List<ei> list2) {
        list.clear();
        if (list2 != null) {
            List<ei> listB = b(a(list2));
            int size = listB.size();
            if (size > 40) {
                size = 40;
            }
            for (int i10 = 0; i10 < size; i10++) {
                list.add(listB.get(i10));
            }
        }
    }

    private boolean a(eh ehVar) {
        float f10 = ehVar.f92075g;
        float f11 = 10.0f;
        if (f10 > 10.0f) {
            f11 = 200.0f;
        } else if (f10 > 2.0f) {
            f11 = 50.0f;
        }
        return ehVar.a(this.f91989b) > ((double) f11);
    }

    private boolean b(eh ehVar, List<ei> list, boolean z10, long j10, long j11) {
        if (!z10 || !a(ehVar, j10, j11) || list == null || list.size() <= 0) {
            return false;
        }
        if (this.f91989b == null) {
            return true;
        }
        boolean zA = a(ehVar);
        return !zA ? !a(list, this.f91988a) : zA;
    }

    private static boolean a(eh ehVar, long j10, long j11) {
        return j10 > 0 && j11 - j10 < ((long) ((ehVar.f92075g > 10.0f ? 1 : (ehVar.f92075g == 10.0f ? 0 : -1)) >= 0 ? 2000 : 3500));
    }

    private static boolean a(List<ei> list, List<ei> list2) {
        if (list != null && list2 != null) {
            int size = list.size();
            int size2 = list2.size();
            int i10 = size + size2;
            if (size <= size2) {
                list2 = list;
                list = list2;
            }
            HashMap map = new HashMap(list.size());
            Iterator<ei> it = list.iterator();
            while (it.hasNext()) {
                map.put(Long.valueOf(it.next().f92081a), 1);
            }
            Iterator<ei> it2 = list2.iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                if (((Integer) map.get(Long.valueOf(it2.next().f92081a))) != null) {
                    i11++;
                }
            }
            if (((double) i11) * 2.0d >= ((double) i10) * 0.5d) {
                return true;
            }
        }
        return false;
    }
}