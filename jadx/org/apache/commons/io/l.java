package org.apache.commons.io;

import androidx.camera.camera2.internal.q2;
import java.io.Serializable;

/* JADX INFO: compiled from: IOCase.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f116251c = new l("Sensitive", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f116252d = new l("Insensitive", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f116253e = new l("System", !j.z());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f116254f = -6343169151696340687L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f116255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient boolean f116256b;

    private l(String str, boolean z10) {
        this.f116255a = str;
        this.f116256b = z10;
    }

    public static l g(String str) {
        l lVar = f116251c;
        if (lVar.f116255a.equals(str)) {
            return lVar;
        }
        l lVar2 = f116252d;
        if (lVar2.f116255a.equals(str)) {
            return lVar2;
        }
        l lVar3 = f116253e;
        if (lVar3.f116255a.equals(str)) {
            return lVar3;
        }
        throw new IllegalArgumentException(q2.a("Invalid IOCase name: ", str));
    }

    private Object j() {
        return g(this.f116255a);
    }

    public int a(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("The strings must not be null");
        }
        return this.f116256b ? str.compareTo(str2) : str.compareToIgnoreCase(str2);
    }

    public boolean b(String str, String str2) {
        int length = str2.length();
        return str.regionMatches(!this.f116256b, str.length() - length, str2, 0, length);
    }

    public boolean c(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("The strings must not be null");
        }
        return this.f116256b ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public int d(String str, int i10, String str2) {
        int length = str.length() - str2.length();
        if (length < i10) {
            return -1;
        }
        while (i10 <= length) {
            if (e(str, i10, str2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public boolean e(String str, int i10, String str2) {
        return str.regionMatches(!this.f116256b, i10, str2, 0, str2.length());
    }

    public boolean f(String str, String str2) {
        return str.regionMatches(!this.f116256b, 0, str2, 0, str2.length());
    }

    public String h() {
        return this.f116255a;
    }

    public boolean i() {
        return this.f116256b;
    }

    public String toString() {
        return this.f116255a;
    }
}