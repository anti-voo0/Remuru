package com.qiniu.android.http.metrics;

import com.qiniu.android.utils.z;
import java.util.Date;

/* JADX INFO: compiled from: UploadMetrics.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Date f93772a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Date f93773b = null;

    protected a() {
    }

    public void a() {
        this.f93773b = new Date();
    }

    public Date b() {
        return this.f93772a;
    }

    public void c() {
        this.f93772a = new Date();
    }

    public long d() {
        Date date;
        Date date2 = this.f93772a;
        if (date2 == null || (date = this.f93773b) == null) {
            return 0L;
        }
        return z.d(date2, date);
    }
}