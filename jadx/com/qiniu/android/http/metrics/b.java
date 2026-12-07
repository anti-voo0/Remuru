package com.qiniu.android.http.metrics;

import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: UploadRegionRequestMetrics.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.qiniu.android.http.request.d f93774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<c> f93775d = new CopyOnWriteArrayList();

    public b(com.qiniu.android.http.request.d dVar) {
        this.f93774c = dVar;
    }

    public void e(b bVar) {
        com.qiniu.android.http.request.d dVar;
        com.qiniu.android.http.request.d dVar2;
        List<c> list;
        if (bVar == null || (dVar = bVar.f93774c) == null || dVar.a() == null || bVar.f93774c.a().f93549g == null || (dVar2 = this.f93774c) == null || dVar2.a() == null || this.f93774c.a().f93549g == null || (list = bVar.f93775d) == null || list.size() == 0 || !bVar.f93774c.a().e().equals(bVar.f93774c.a().e())) {
            return;
        }
        Date date = this.f93772a;
        if (date != null && bVar.f93772a != null && date.getTime() > bVar.f93772a.getTime()) {
            this.f93772a = bVar.f93772a;
        }
        Date date2 = this.f93773b;
        if (date2 != null && bVar.f93773b != null && date2.getTime() < bVar.f93773b.getTime()) {
            this.f93773b = bVar.f93773b;
        }
        f(bVar.f93775d);
    }

    public void f(List<c> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (c cVar : list) {
            if (cVar != null) {
                this.f93775d.add(cVar);
            }
        }
    }

    public Long g() {
        long jLongValue = 0;
        if (this.f93775d.isEmpty()) {
            return 0L;
        }
        for (c cVar : this.f93775d) {
            if (cVar != null) {
                jLongValue = cVar.f().longValue() + jLongValue;
            }
        }
        return Long.valueOf(jLongValue);
    }

    public c h() {
        int size = this.f93775d.size();
        if (size < 1) {
            return null;
        }
        return this.f93775d.get(size - 1);
    }

    public Integer i() {
        return Integer.valueOf(this.f93775d.size());
    }
}