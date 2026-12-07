package com.androidquery.service;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.support.v4.media.d;
import android.text.Editable;
import android.text.Html;
import androidx.appcompat.view.g;
import androidx.camera.camera2.internal.q2;
import androidx.camera.core.k;
import androidx.constraintlayout.core.dsl.p;
import com.androidquery.callback.c;
import java.util.Locale;
import org.json.JSONObject;
import org.xml.sax.XMLReader;

/* JADX INFO: compiled from: MarketService.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f72843n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f72844o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f72845p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static ApplicationInfo f72846q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static PackageInfo f72847r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f72848s = "aqs.skip";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f72849t = "•";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f72850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.androidquery.a f72851b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f72856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f72857h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f72860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f72861l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f72858i = 720000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f72862m = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f72852c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72853d = Locale.getDefault().toString();

    /* JADX INFO: compiled from: MarketService.java */
    private class b implements DialogInterface.OnClickListener, Html.TagHandler {
        private b() {
        }

        private void a(String str, JSONObject jSONObject, c cVar) {
            if (a.this.f72861l) {
                return;
            }
            a.this.f72861l = true;
            a.this.f72857h = 0;
            a.this.o(str, jSONObject, cVar);
        }

        public void b(String str, String str2, c cVar) {
            if (str2 == null || str2.length() <= 1000) {
                return;
            }
            String strY = a.this.y();
            com.androidquery.callback.b bVar = new com.androidquery.callback.b();
            bVar.d1(strY);
            bVar.b1(JSONObject.class);
            bVar.d0(this, "marketCb");
            bVar.A0("html", str2);
            ((com.androidquery.a) a.this.f72851b.e1(a.this.f72857h)).c(bVar);
        }

        public void c(String str, JSONObject jSONObject, c cVar) {
            if (a.this.f72850a.isFinishing()) {
                return;
            }
            if (jSONObject == null) {
                a(str, jSONObject, cVar);
                return;
            }
            String strOptString = jSONObject.optString("status");
            if (!"1".equals(strOptString)) {
                if ("0".equals(strOptString)) {
                    cVar.C();
                    return;
                } else {
                    a(str, jSONObject, cVar);
                    return;
                }
            }
            if (jSONObject.has("dialog")) {
                a(str, jSONObject, cVar);
            }
            if (!a.this.f72860k && jSONObject.optBoolean("fetch", false) && cVar.z() == 1) {
                a.this.f72860k = true;
                String strOptString2 = jSONObject.optString("marketUrl", null);
                com.androidquery.callback.b bVar = new com.androidquery.callback.b();
                bVar.d1(strOptString2);
                bVar.b1(String.class);
                bVar.d0(this, "detailCb");
                ((com.androidquery.a) a.this.f72851b.e1(a.this.f72857h)).c(bVar);
            }
        }

        @Override // android.text.Html.TagHandler
        public void handleTag(boolean z10, String str, Editable editable, XMLReader xMLReader) {
            if ("li".equals(str)) {
                if (!z10) {
                    editable.append("\n");
                    return;
                }
                editable.append("  ");
                editable.append("•");
                editable.append("  ");
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (i10 == -3) {
                a.L(a.this.f72850a, a.this.f72859j);
            } else if (i10 == -2) {
                a.F(a.this.f72850a, a.this.f72855f);
            } else {
                if (i10 != -1) {
                    return;
                }
                a.F(a.this.f72850a, a.this.f72854e);
            }
        }
    }

    public a(Activity activity) {
        this.f72850a = activity;
        this.f72851b = new com.androidquery.a(activity);
        String strW = w();
        this.f72854e = strW;
        this.f72855f = strW;
    }

    private String A() {
        return x().versionName;
    }

    private int B() {
        return x().versionCode;
    }

    private boolean C() {
        return !this.f72850a.isFinishing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean F(Activity activity, String str) {
        if (str == null) {
            return false;
        }
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean G(String str, int i10) {
        if (str.equals(z(this.f72850a))) {
            return false;
        }
        String str2 = x().versionName;
        int i11 = x().versionCode;
        if (str2.equals(str) || i11 > i10) {
            return false;
        }
        return K(str2, str, this.f72862m);
    }

    private static String H(String str) {
        return d.a("<small>", str, "</small>");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean K(String str, String str2, int i10) {
        if (str.equals(str2)) {
            return false;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            if (strArrSplit.length >= 3 && strArrSplit2.length >= 3) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            return true;
                        }
                    }
                    return strArrSplit[strArrSplit.length - 3].equals(strArrSplit2[strArrSplit2.length - 3]);
                }
                if (!strArrSplit[strArrSplit.length - 1].equals(strArrSplit2[strArrSplit2.length - 1])) {
                    return true;
                }
                if (!strArrSplit[strArrSplit.length - 2].equals(strArrSplit2[strArrSplit2.length - 2])) {
                    return true;
                }
                if (strArrSplit[strArrSplit.length - 3].equals(strArrSplit2[strArrSplit2.length - 3])) {
                }
            }
            return true;
        } catch (Exception e10) {
            com.androidquery.util.a.R(e10);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(Context context, String str) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString("aqs.skip", str).commit();
    }

    private Drawable s() {
        return u().loadIcon(this.f72850a.getPackageManager());
    }

    private String t() {
        return u().packageName;
    }

    private ApplicationInfo u() {
        if (f72846q == null) {
            f72846q = this.f72850a.getApplicationInfo();
        }
        return f72846q;
    }

    private String v() {
        return "https://androidquery.appspot.com";
    }

    private String w() {
        return q2.a("market://details?id=", u().packageName);
    }

    private PackageInfo x() {
        if (f72847r == null) {
            try {
                f72847r = this.f72850a.getPackageManager().getPackageInfo(u().packageName, 0);
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
            }
        }
        return f72847r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String y() {
        StringBuilder sbA = g.a("https://androidquery.appspot.com/api/market?app=", u().packageName, "&locale=");
        sbA.append(this.f72853d);
        sbA.append("&version=");
        sbA.append(x().versionName);
        sbA.append("&code=");
        String strA = android.support.v4.media.b.a(sbA, x().versionCode, "&aq=0.25.9");
        return this.f72856g ? k.a(strA, "&force=true") : strA;
    }

    private static String z(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString("aqs.skip", null);
    }

    public a D(int i10) {
        this.f72862m = i10;
        return this;
    }

    public a E(String str) {
        this.f72853d = str;
        return this;
    }

    public a I(int i10) {
        this.f72857h = i10;
        return this;
    }

    public a J(String str) {
        this.f72854e = str;
        return this;
    }

    protected void M(JSONObject jSONObject) {
        if (jSONObject != null && this.f72859j == null && C()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dialog");
            String strOptString = jSONObjectOptJSONObject.optString("update", "Update");
            String strOptString2 = jSONObjectOptJSONObject.optString("skip", "Skip");
            String strOptString3 = jSONObjectOptJSONObject.optString("rate", "Rate");
            String strOptString4 = jSONObjectOptJSONObject.optString("wbody", "");
            String strOptString5 = jSONObjectOptJSONObject.optString("title", "Update Available");
            com.androidquery.util.a.j("wbody", strOptString4);
            this.f72859j = jSONObject.optString("version", null);
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this.f72850a).setIcon(s()).setTitle(strOptString5).setPositiveButton(strOptString3, this.f72852c).setNeutralButton(strOptString2, this.f72852c).setNegativeButton(strOptString, this.f72852c).create();
            alertDialogCreate.setMessage(Html.fromHtml(H(strOptString4), null, this.f72852c));
            this.f72851b.y1(alertDialogCreate);
        }
    }

    public a N(String str) {
        this.f72855f = str;
        return this;
    }

    protected void o(String str, JSONObject jSONObject, c cVar) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("version", "0");
        int iOptInt = jSONObject.optInt("code", 0);
        StringBuilder sb2 = new StringBuilder();
        p.a(sb2, x().versionName, "->", strOptString, ":");
        sb2.append(x().versionCode);
        sb2.append("->");
        sb2.append(iOptInt);
        com.androidquery.util.a.j("version", sb2.toString());
        com.androidquery.util.a.j("outdated", Boolean.valueOf(G(strOptString, iOptInt)));
        if (this.f72856g || G(strOptString, iOptInt)) {
            M(jSONObject);
        }
    }

    public void p() {
        String strY = y();
        com.androidquery.callback.b bVar = new com.androidquery.callback.b();
        bVar.d1(strY);
        bVar.b1(JSONObject.class);
        bVar.d0(this.f72852c, "marketCb");
        bVar.D(!this.f72856g);
        bVar.z(this.f72858i);
        ((com.androidquery.a) this.f72851b.e1(this.f72857h)).c(bVar);
    }

    public a q(long j10) {
        this.f72858i = j10;
        return this;
    }

    public a r(boolean z10) {
        this.f72856g = z10;
        return this;
    }
}