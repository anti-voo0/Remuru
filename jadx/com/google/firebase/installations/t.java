package com.google.firebase.installations;

import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static t f89567e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v6.a f89568a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89565c = ":";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f89564b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f89566d = Pattern.compile("\\AA[\\w-]{38}\\z");

    private t(v6.a aVar) {
        this.f89568a = aVar;
    }

    public static t c() {
        return d(v6.b.a());
    }

    public static t d(v6.a aVar) {
        if (f89567e == null) {
            f89567e = new t(aVar);
        }
        return f89567e;
    }

    static boolean g(@q0 String str) {
        return f89566d.matcher(str).matches();
    }

    static boolean h(@q0 String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f89568a.currentTimeMillis();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(this.f89568a.currentTimeMillis());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(@o0 com.google.firebase.installations.local.d dVar) {
        if (TextUtils.isEmpty(dVar.b())) {
            return true;
        }
        return dVar.c() + dVar.h() < b() + f89564b;
    }
}