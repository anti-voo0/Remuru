package com.qiniu.android.http.serverRegion;

import com.qiniu.android.utils.z;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: UploadServerFreezeManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f94012b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f94013a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: UploadServerFreezeManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f94014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f94015b;

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void c(int i10) {
            this.f94015b = new Date(z.c() + ((long) (i10 * 1000)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean d(Date date) {
            boolean z10;
            Date date2 = this.f94015b;
            if (date2 != null) {
                z10 = date2.getTime() >= date.getTime();
            }
            return z10;
        }

        private a(String str) {
            this.f94014a = str;
        }
    }

    public static d b() {
        return f94012b;
    }

    public void a(String str, int i10) {
        if (str == null || str.length() == 0) {
            return;
        }
        a aVar = this.f94013a.get(str);
        if (aVar == null) {
            aVar = new a(str);
            this.f94013a.put(str, aVar);
        }
        aVar.c(i10);
    }

    public boolean c(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        a aVar = this.f94013a.get(str);
        return aVar != null && aVar.d(new Date());
    }

    public void d(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f94013a.remove(str);
    }
}