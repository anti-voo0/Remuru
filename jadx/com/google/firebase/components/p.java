package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CycleDetector.java */
/* JADX INFO: loaded from: classes5.dex */
class p {

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.components.c<?> f88267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<b> f88268b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<b> f88269c = new HashSet();

        b(com.google.firebase.components.c<?> cVar) {
            this.f88267a = cVar;
        }

        void a(b bVar) {
            this.f88268b.add(bVar);
        }

        void b(b bVar) {
            this.f88269c.add(bVar);
        }

        com.google.firebase.components.c<?> c() {
            return this.f88267a;
        }

        Set<b> d() {
            return this.f88268b;
        }

        boolean e() {
            return this.f88268b.isEmpty();
        }

        boolean f() {
            return this.f88269c.isEmpty();
        }

        void g(b bVar) {
            this.f88269c.remove(bVar);
        }
    }

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0<?> f88270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f88271b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f88270a.equals(this.f88270a) && cVar.f88271b == this.f88271b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f88270a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f88271b).hashCode();
        }

        private c(a0<?> a0Var, boolean z10) {
            this.f88270a = a0Var;
            this.f88271b = z10;
        }
    }

    p() {
    }

    static void a(List<com.google.firebase.components.c<?>> list) {
        Set<b> setC = c(list);
        Set<b> setB = b(setC);
        int i10 = 0;
        while (true) {
            HashSet hashSet = (HashSet) setB;
            if (hashSet.isEmpty()) {
                break;
            }
            b bVar = (b) hashSet.iterator().next();
            hashSet.remove(bVar);
            i10++;
            for (b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    hashSet.add(bVar2);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : (HashSet) setC) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    private static Set<b> b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> c(List<com.google.firebase.components.c<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<com.google.firebase.components.c<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (q qVar : bVar.c().j()) {
                            if (qVar.f() && (set = (Set) map.get(new c(qVar.d(), qVar.h()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            com.google.firebase.components.c<?> next = it.next();
            b bVar3 = new b(next);
            for (a0 a0Var : next.m()) {
                c cVar = new c(a0Var, !next.v());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f88271b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", a0Var));
                }
                set2.add(bVar3);
            }
        }
    }
}