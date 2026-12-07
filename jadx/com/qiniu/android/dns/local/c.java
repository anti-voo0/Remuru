package com.qiniu.android.dns.local;

import com.qiniu.android.dns.e;
import com.qiniu.android.dns.f;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Hosts.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, LinkedList<a>> f93663a = new ConcurrentHashMap();

    private LinkedList<a> a(LinkedList<a> linkedList, e eVar) {
        if (linkedList == null) {
            return null;
        }
        LinkedList<a> linkedList2 = new LinkedList<>();
        LinkedList<a> linkedList3 = new LinkedList<>();
        for (a aVar : linkedList) {
            int i10 = aVar.f93665b;
            if (i10 == 0) {
                linkedList2.add(aVar);
            } else if (i10 == eVar.f93638a) {
                linkedList3.add(aVar);
            }
        }
        return linkedList3.size() != 0 ? linkedList3 : linkedList2;
    }

    private f[] e(LinkedList<a> linkedList) {
        f fVar;
        if (linkedList == null) {
            return null;
        }
        int size = linkedList.size();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = linkedList.get(i10);
            if (aVar != null && (fVar = aVar.f93664a) != null && fVar.f93646a != null) {
                arrayList.add(fVar);
            }
        }
        return (f[]) arrayList.toArray(new f[arrayList.size()]);
    }

    public c b(String str, f fVar) {
        c(str, new a(fVar, 0));
        return this;
    }

    public synchronized c c(String str, a aVar) {
        try {
            LinkedList<a> linkedList = this.f93663a.get(str);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
            linkedList.add(aVar);
            this.f93663a.put(str, linkedList);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized f[] d(com.qiniu.android.dns.b bVar, e eVar) {
        try {
            LinkedList<a> linkedList = this.f93663a.get(bVar.f93570a);
            if (linkedList != null && !linkedList.isEmpty()) {
                if (linkedList.size() > 1) {
                    a aVar = linkedList.get(0);
                    linkedList.remove(0);
                    linkedList.add(aVar);
                }
                return e(a(linkedList, eVar));
            }
            return null;
        } finally {
        }
    }

    /* JADX INFO: compiled from: Hosts.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f93664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f93665b;

        public a(f fVar, int i10) {
            this.f93664a = fVar;
            this.f93665b = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            f fVar = this.f93664a;
            f fVar2 = aVar.f93664a;
            if (fVar == fVar2) {
                return true;
            }
            return fVar != null && fVar2 != null && fVar.f93646a.equals(fVar2.f93646a) && this.f93665b == aVar.f93665b;
        }

        public a(f fVar) {
            this(fVar, 0);
        }
    }
}