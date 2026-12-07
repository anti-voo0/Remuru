package com.qiniu.android.storage;

import androidx.compose.material3.ob;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: UpToken.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f94255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f94256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f94257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f94258d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f94259e;

    private t(String str, String str2, String str3, String str4) {
        this.f94259e = str;
        this.f94255a = str2;
        this.f94256b = str3;
        this.f94257c = str4;
    }

    public static t b() {
        t tVar = new t("", "", "", "");
        tVar.f94258d = -1L;
        return tVar;
    }

    public static boolean e(t tVar) {
        return tVar == null || !tVar.f();
    }

    private boolean h(long j10) {
        long j11 = this.f94258d;
        return j11 >= 0 && j10 < j11;
    }

    public static t j(String str) {
        if (str == null) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length != 3) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(new String(com.qiniu.android.utils.x.a(strArrSplit[2])));
            String strOptString = jSONObject.optString("scope");
            if (strOptString.equals("")) {
                return null;
            }
            String[] strArrSplit2 = new String[2];
            try {
                strArrSplit2 = strOptString.split(":");
            } catch (Exception unused) {
            }
            String str2 = strArrSplit2.length > 0 ? strArrSplit2[0] : "";
            long jOptInt = jSONObject.optInt("deadline");
            if (jOptInt == 0) {
                return null;
            }
            t tVar = new t(jSONObject.optString("returnUrl"), str, strArrSplit[0], str2);
            tVar.f94258d = jOptInt;
            return tVar;
        } catch (Exception unused2) {
            return null;
        }
    }

    public long a() {
        return this.f94258d;
    }

    public boolean c() {
        return !this.f94259e.equals("");
    }

    public String d() {
        String str = "";
        if (this.f94256b != null) {
            str = "" + this.f94256b;
        }
        if (this.f94257c == null) {
            return str;
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(this.f94257c);
        return sbA.toString();
    }

    public boolean f() {
        String str;
        String str2 = this.f94256b;
        return (str2 == null || str2.isEmpty() || (str = this.f94257c) == null || str.isEmpty()) ? false : true;
    }

    public boolean g(Date date) {
        if (date == null) {
            return false;
        }
        return h(date.getTime() / 1000);
    }

    public boolean i(long j10) {
        return h((new Date().getTime() / 1000) + j10);
    }

    public String toString() {
        return this.f94255a;
    }
}