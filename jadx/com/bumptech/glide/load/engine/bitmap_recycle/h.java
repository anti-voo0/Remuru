package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.q0;
import com.bumptech.glide.load.engine.bitmap_recycle.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: classes3.dex */
class h<K extends m, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f75121a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f75122b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f75123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f75124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f75125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f75126d;

        a() {
            this(null);
        }

        public void a(V v10) {
            if (this.f75124b == null) {
                this.f75124b = new ArrayList();
            }
            this.f75124b.add(v10);
        }

        @q0
        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f75124b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f75124b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k10) {
            this.f75126d = this;
            this.f75125c = this;
            this.f75123a = k10;
        }
    }

    h() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f75121a;
        aVar.f75126d = aVar2;
        a<K, V> aVar3 = aVar2.f75125c;
        aVar.f75125c = aVar3;
        aVar3.f75126d = aVar;
        aVar.f75126d.f75125c = aVar;
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f75121a;
        aVar.f75126d = aVar2.f75126d;
        aVar.f75125c = aVar2;
        aVar2.f75126d = aVar;
        aVar.f75126d.f75125c = aVar;
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f75126d;
        aVar2.f75125c = aVar.f75125c;
        aVar.f75125c.f75126d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f75125c.f75126d = aVar;
        aVar.f75126d.f75125c = aVar;
    }

    @q0
    public V a(K k10) {
        a<K, V> aVar = this.f75122b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            this.f75122b.put(k10, aVar);
        } else {
            k10.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k10, V v10) {
        a<K, V> aVar = this.f75122b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            c(aVar);
            this.f75122b.put(k10, aVar);
        } else {
            k10.a();
        }
        aVar.a(v10);
    }

    @q0
    public V f() {
        for (a aVar = this.f75121a.f75126d; !aVar.equals(this.f75121a); aVar = aVar.f75126d) {
            V v10 = (V) aVar.b();
            if (v10 != null) {
                return v10;
            }
            e(aVar);
            this.f75122b.remove(aVar.f75123a);
            ((m) aVar.f75123a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f75121a.f75125c;
        boolean z10 = false;
        while (!aVar.equals(this.f75121a)) {
            sb2.append('{');
            sb2.append(aVar.f75123a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f75125c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}