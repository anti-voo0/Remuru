package com.qiniu.android.dns;

import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Record.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f93640g = 600;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f93641h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f93642i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f93643j = 28;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f93644k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f93645l = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f93646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f93647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f93648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f93649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f93650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f93651f;

    /* JADX INFO: compiled from: Record.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f93652a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f93653b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f93654c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f93655d = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f93656e = 4;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f93657f = 5;
    }

    public f(String str, int i10, int i11) {
        this.f93646a = str;
        this.f93647b = i10;
        this.f93648c = i11;
        this.f93649d = new Date().getTime() / 1000;
        this.f93650e = 0;
        this.f93651f = null;
    }

    public boolean a() {
        return this.f93647b == 1;
    }

    public boolean b() {
        return this.f93647b == 28;
    }

    public boolean c() {
        return this.f93647b == 5;
    }

    public boolean d() {
        return e(System.currentTimeMillis() / 1000);
    }

    public boolean e(long j10) {
        int i10 = this.f93648c;
        return i10 != -1 && this.f93649d + ((long) i10) < j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof f)) {
            f fVar = (f) obj;
            if (this.f93646a.equals(fVar.f93646a) && this.f93647b == fVar.f93647b && this.f93648c == fVar.f93648c && this.f93649d == fVar.f93649d) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "{type:%s, value:%s, source:%s, server:%s, timestamp:%d, ttl:%d}", Integer.valueOf(this.f93647b), this.f93646a, Integer.valueOf(this.f93650e), this.f93651f, Long.valueOf(this.f93649d), Integer.valueOf(this.f93648c));
    }

    public f(String str, int i10, int i11, long j10, int i12) {
        this.f93646a = str;
        this.f93647b = i10;
        this.f93648c = Math.max(i11, 600);
        this.f93649d = j10;
        this.f93650e = i12;
        this.f93651f = null;
    }

    public f(String str, int i10, int i11, long j10, int i12, String str2) {
        this.f93646a = str;
        this.f93647b = i10;
        this.f93648c = i11 < 600 ? 600 : i11;
        this.f93649d = j10;
        this.f93650e = i12;
        this.f93651f = str2;
    }
}