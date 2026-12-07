package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.c1;
import androidx.annotation.m1;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: HeartBeatInfoStorage.java */
/* JADX INFO: loaded from: classes5.dex */
class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l f89417b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89418c = "fire-global";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89419d = "FirebaseAppHeartBeat";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89420e = "FirebaseHeartBeat";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89421f = "fire-count";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f89422g = "last-used-date";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f89423h = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f89424a;

    public l(Context context, String str) {
        this.f89424a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    private synchronized void a() {
        try {
            long j10 = this.f89424a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f89424a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f89424a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f89424a.edit().putStringSet(key, hashSet).putLong("fire-count", j10 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized String d(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private synchronized String g(String str) {
        for (Map.Entry<String, ?> entry : this.f89424a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    private synchronized void j(String str) {
        try {
            String strG = g(str);
            if (strG == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f89424a.getStringSet(strG, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f89424a.edit().remove(strG).commit();
            } else {
                this.f89424a.edit().putStringSet(strG, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void o(String str, String str2) {
        j(str2);
        HashSet hashSet = new HashSet(this.f89424a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f89424a.edit().putStringSet(str, hashSet).commit();
    }

    synchronized void b() {
        try {
            SharedPreferences.Editor editorEdit = this.f89424a.edit();
            int i10 = 0;
            for (Map.Entry<String, ?> entry : this.f89424a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strD = d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strD)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strD);
                        i10++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i10 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i10);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized List<m> c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f89424a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            n(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @c1({c1.a.TESTS})
    @m1
    int e() {
        return (int) this.f89424a.getLong("fire-count", 0L);
    }

    synchronized long f() {
        return this.f89424a.getLong("fire-global", -1L);
    }

    synchronized boolean h(long j10, long j11) {
        return d(j10).equals(d(j11));
    }

    synchronized void i() {
        String strD = d(System.currentTimeMillis());
        this.f89424a.edit().putString("last-used-date", strD).commit();
        j(strD);
    }

    synchronized boolean k(long j10) {
        return l("fire-global", j10);
    }

    synchronized boolean l(String str, long j10) {
        if (!this.f89424a.contains(str)) {
            this.f89424a.edit().putLong(str, j10).commit();
            return true;
        }
        if (h(this.f89424a.getLong(str, -1L), j10)) {
            return false;
        }
        this.f89424a.edit().putLong(str, j10).commit();
        return true;
    }

    synchronized void m(long j10, String str) {
        String strD = d(j10);
        if (this.f89424a.getString("last-used-date", "").equals(strD)) {
            String strG = g(strD);
            if (strG == null) {
                return;
            }
            if (strG.equals(str)) {
                return;
            }
            o(str, strD);
            return;
        }
        long j11 = this.f89424a.getLong("fire-count", 0L);
        if (j11 + 1 == 30) {
            a();
            j11 = this.f89424a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f89424a.getStringSet(str, new HashSet()));
        hashSet.add(strD);
        this.f89424a.edit().putStringSet(str, hashSet).putLong("fire-count", j11 + 1).putString("last-used-date", strD).commit();
    }

    synchronized void n(long j10) {
        this.f89424a.edit().putLong("fire-global", j10).commit();
    }

    @c1({c1.a.TESTS})
    @m1
    l(SharedPreferences sharedPreferences) {
        this.f89424a = sharedPreferences;
    }
}