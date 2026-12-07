package com.amap.api.col.s;

import com.amap.api.col.s.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: RequestCacheWorker.java */
/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f71032a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f71033b = 86400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71034c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f71035d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashMap<e.b, Object> f71036e = new LinkedHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f71037f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final LinkedHashMap<e.b, Object> f71038g = new LinkedHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f71039h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<String> f71040i = new ArrayList<>();

    public f(String... strArr) {
        e(strArr);
    }

    private void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.f71035d) / 1000 > this.f71033b) {
            this.f71036e.clear();
            this.f71035d = jCurrentTimeMillis;
        }
    }

    private void e(String... strArr) {
        this.f71035d = System.currentTimeMillis();
        this.f71036e.clear();
        this.f71040i.clear();
        for (String str : strArr) {
            if (str != null) {
                this.f71040i.add(str);
            }
        }
    }

    public final e.c a(e.b bVar) {
        if (!this.f71032a || bVar == null || !h(bVar)) {
            return null;
        }
        b();
        synchronized (this.f71037f) {
            try {
                if (f(this.f71036e, bVar)) {
                    return new e.c(g(this.f71036e, bVar), true);
                }
                synchronized (this.f71039h) {
                    if (f(this.f71038g, bVar)) {
                        while (!f(this.f71036e, bVar) && f(this.f71038g, bVar)) {
                            try {
                                this.f71039h.wait(1000L);
                            } catch (InterruptedException e10) {
                                e10.printStackTrace();
                            }
                        }
                    } else {
                        this.f71038g.put(bVar, null);
                    }
                }
                return new e.c(g(this.f71036e, bVar), false);
            } finally {
            }
        }
    }

    public void c(e.a aVar) {
        if (aVar != null) {
            this.f71032a = aVar.e();
            this.f71033b = aVar.f();
            this.f71034c = aVar.g();
        }
    }

    public final void d(e.b bVar, Object obj) {
        e.b next;
        if (this.f71032a && bVar != null && h(bVar)) {
            synchronized (this.f71037f) {
                try {
                    int size = this.f71036e.size();
                    if (size > 0 && size >= this.f71034c) {
                        Iterator<e.b> it = this.f71036e.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (next != null) {
                                    break;
                                }
                            }
                        }
                        i(this.f71036e, next);
                    }
                    b();
                    this.f71036e.put(bVar, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this.f71039h) {
                i(this.f71038g, bVar);
                this.f71039h.notify();
            }
        }
    }

    protected boolean f(LinkedHashMap<e.b, Object> linkedHashMap, e.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return false;
        }
        return linkedHashMap.containsKey(bVar);
    }

    protected Object g(LinkedHashMap<e.b, Object> linkedHashMap, e.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.get(bVar);
    }

    public final boolean h(e.b bVar) {
        if (bVar != null && bVar.f70986a != null) {
            ArrayList<String> arrayList = this.f71040i;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                String str = arrayList.get(i10);
                i10++;
                String str2 = str;
                if (str2 != null && bVar.f70986a.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected Object i(LinkedHashMap<e.b, Object> linkedHashMap, e.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.remove(bVar);
    }
}