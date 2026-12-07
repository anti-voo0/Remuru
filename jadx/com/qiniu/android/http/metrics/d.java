package com.qiniu.android.http.metrics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: UploadTaskMetrics.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<com.qiniu.android.http.request.d> f93800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f93802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f93803f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, b> f93804g = new ConcurrentHashMap();

    public d(String str) {
        this.f93801d = str;
    }

    public void e(b bVar) {
        com.qiniu.android.http.request.d dVar;
        if (bVar == null || (dVar = bVar.f93774c) == null || dVar.a() == null || bVar.f93774c.a().f93549g == null) {
            return;
        }
        String str = bVar.f93774c.a().f93549g;
        b bVar2 = this.f93804g.get(str);
        if (bVar2 != null) {
            bVar2.e(bVar);
        } else {
            this.f93803f.add(str);
            this.f93804g.put(str, bVar);
        }
    }

    public Long f() {
        Iterator<String> it = this.f93804g.keySet().iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            b bVar = this.f93804g.get(it.next());
            if (bVar != null) {
                jLongValue = bVar.g().longValue() + jLongValue;
            }
        }
        return Long.valueOf(jLongValue);
    }

    public b g() {
        return this.f93802e;
    }

    public String h() {
        return this.f93801d;
    }

    public b i() {
        int size = this.f93803f.size();
        if (size < 1) {
            return null;
        }
        return this.f93804g.get(this.f93803f.get(size - 1));
    }

    public Long j() {
        com.qiniu.android.http.request.d dVar;
        Iterator<String> it = this.f93804g.keySet().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            b bVar = this.f93804g.get(it.next());
            if (bVar != null && (dVar = bVar.f93774c) != null && dVar.a() != null && !bVar.f93774c.a().f93549g.equals("unknown")) {
                j10++;
            }
        }
        return Long.valueOf(j10);
    }

    public Long k() {
        Iterator<String> it = this.f93804g.keySet().iterator();
        long jIntValue = 0;
        while (it.hasNext()) {
            b bVar = this.f93804g.get(it.next());
            if (bVar != null) {
                jIntValue += (long) bVar.i().intValue();
            }
        }
        return Long.valueOf(jIntValue);
    }

    public void l(b bVar) {
        this.f93802e = bVar;
        e(bVar);
    }
}