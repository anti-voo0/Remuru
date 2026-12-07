package com.qiniu.android.http.serverRegion;

import com.qiniu.android.utils.z;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: HttpServerManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f93982b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, Long> f93983a = new ConcurrentHashMap<>();

    private a() {
    }

    public static a b() {
        return f93982b;
    }

    private String c(String str, String str2) {
        return String.format(Locale.ENGLISH, "%s:%s", str, str2);
    }

    public boolean a(String str, String str2, int i10) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || i10 < 0) {
            return false;
        }
        this.f93983a.put(c(str, str2), Long.valueOf(z.b() + ((long) i10)));
        return true;
    }

    public boolean d(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            Long l10 = this.f93983a.get(c(str, str2));
            if (l10 != null && l10.longValue() > z.b()) {
                return true;
            }
        }
        return false;
    }
}