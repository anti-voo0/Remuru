package com.loc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Hashtable<String, ArrayList<a>> f92349a = new Hashtable<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f92357i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f92358j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f92359k = "2.0.201501131131".replace(".", "");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f92360l = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f92350b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f92351c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f92352d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    fc f92353e = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f92361m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f92362n = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f92354f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f92355g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f92356h = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);

    /* JADX INFO: compiled from: Cache.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ey f92363a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f92364b = null;

        protected a() {
        }

        public final ey a() {
            return this.f92363a;
        }

        public final String b() {
            return this.f92364b;
        }

        public final void a(ey eyVar) {
            this.f92363a = eyVar;
        }

        public final void a(String str) {
            this.f92364b = TextUtils.isEmpty(str) ? null : str.replace("##", "#");
        }
    }

    private void c() {
        this.f92357i = 0L;
        if (!this.f92349a.isEmpty()) {
            this.f92349a.clear();
        }
        this.f92358j = false;
    }

    public final ey a(Context context, String str, StringBuilder sb2, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str) || !fu.e()) {
            return null;
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, "&");
        sbA.append(this.f92354f);
        sbA.append("&");
        sbA.append(this.f92355g);
        sbA.append("&");
        sbA.append(this.f92356h);
        String string = sbA.toString();
        if (string.contains("gps") || !fu.e() || sb2 == null) {
            return null;
        }
        if (b()) {
            c();
            return null;
        }
        if (z10 && !this.f92358j) {
            try {
                String strA = a(string, sb2, context);
                c();
                a(context, strA, z11);
            } catch (Throwable unused) {
            }
        }
        if (this.f92349a.isEmpty()) {
            return null;
        }
        return a(string, sb2, z11);
    }

    public final void b(Context context) {
        try {
            c();
            c(context);
            this.f92358j = false;
            this.f92352d = null;
            this.f92362n = 0L;
        } catch (Throwable th) {
            fv.a(th, "Cache", "destroy part");
        }
    }

    private boolean b() {
        long jB = gd.b();
        long j10 = this.f92357i;
        long j11 = jB - j10;
        if (j10 == 0) {
            return false;
        }
        return this.f92349a.size() > 360 || j11 > 172800000;
    }

    /* JADX WARN: Finally extract failed */
    private void c(Context context) throws Exception {
        if (context == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            if (!gd.a(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
                return;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.delete("hist" + this.f92359k, "time<?", new String[]{String.valueOf(gd.a() - 172800000)});
            } catch (Throwable th) {
                fv.a(th, "DB", "clearHist");
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    message.contains("no such table");
                }
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                return;
            }
        } catch (Throwable th2) {
            try {
                fv.a(th2, "DB", "clearHist p2");
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
            } catch (Throwable th3) {
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th3;
            }
        }
        sQLiteDatabaseOpenOrCreateDatabase.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ey a(fd fdVar, boolean z10, ey eyVar, fj fjVar, StringBuilder sb2, String str, Context context, boolean z11) {
        fc fcVar;
        boolean z12;
        boolean zA;
        long jA;
        String str2;
        String str3 = str;
        if (!a(eyVar, z11)) {
            return null;
        }
        try {
            fc fcVarE = fdVar.e();
            boolean z13 = true;
            boolean z14 = !(fcVarE == null && this.f92353e == null) && ((fcVar = this.f92353e) == null || !fcVar.equals(fcVarE));
            if (eyVar != null) {
                z12 = eyVar.getAccuracy() > 299.0f && fjVar.e().size() > 5;
            } else {
                z12 = false;
            }
            if (eyVar == null || (str2 = this.f92352d) == null || z12 || z14) {
                zA = false;
            } else {
                zA = gd.a(str2, sb2.toString());
                boolean z15 = this.f92351c != 0 && gd.b() - this.f92351c < androidx.media3.common.z.f49266n2;
                if ((zA || z15) && gd.a(eyVar)) {
                    eyVar.e("mem");
                    eyVar.setLocationType(2);
                    return eyVar;
                }
            }
            if (!zA) {
                this.f92351c = gd.b();
            } else {
                this.f92351c = 0L;
            }
            String str4 = this.f92361m;
            if (str4 == null || str3.equals(str4)) {
                if (this.f92361m == null) {
                    jA = gd.a();
                    this.f92362n = jA;
                    this.f92361m = str3;
                    ey eyVarA = (!z12 || z10) ? null : a(context, str3, sb2, false, false);
                    if (!z10 || gd.a(eyVarA)) {
                        z13 = false;
                    }
                    if (!z13 || z12 || z10) {
                        return null;
                    }
                    this.f92351c = 0L;
                    eyVarA.setLocationType(4);
                    return eyVarA;
                }
                this.f92362n = gd.a();
                if (z12) {
                    if (!z10) {
                        z13 = false;
                        if (z13) {
                        }
                    }
                }
            } else if (gd.a() - this.f92362n < androidx.media3.common.z.f49266n2) {
                str3 = this.f92361m;
                if (z12) {
                }
            } else {
                jA = gd.a();
                this.f92362n = jA;
                this.f92361m = str3;
                if (z12) {
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private ey a(String str, StringBuilder sb2, boolean z10) {
        a aVarA;
        try {
            if (str.contains("cgiwifi") || str.contains("wifi")) {
                aVarA = a(sb2, str);
            } else {
                aVarA = (str.contains("cgi") && this.f92349a.containsKey(str) && this.f92349a.get(str).size() > 0) ? this.f92349a.get(str).get(0) : null;
            }
            if (aVarA != null && gd.a(aVarA.a())) {
                ey eyVarA = aVarA.a();
                eyVarA.e("mem");
                eyVarA.h(aVarA.b());
                if (!z10 && !fu.a(eyVarA.getTime())) {
                    Hashtable<String, ArrayList<a>> hashtable = this.f92349a;
                    if (hashtable != null && hashtable.containsKey(str)) {
                        this.f92349a.get(str).remove(aVarA);
                    }
                }
                if (gd.a(eyVarA)) {
                    this.f92351c = 0L;
                }
                eyVarA.setLocationType(4);
                return eyVarA;
            }
        } catch (Throwable th) {
            fv.a(th, "Cache", "get1");
        }
        return null;
    }

    private a a(StringBuilder sb2, String str) {
        a aVar;
        char c10;
        a aVar2;
        a aVar3 = null;
        if (this.f92349a.isEmpty() || TextUtils.isEmpty(sb2)) {
            return null;
        }
        if (!this.f92349a.containsKey(str)) {
            return null;
        }
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        ArrayList<a> arrayList = this.f92349a.get(str);
        char c11 = 1;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            a aVar4 = arrayList.get(size);
            if (!TextUtils.isEmpty(aVar4.b())) {
                if (!a(aVar4.b(), sb2)) {
                    c10 = 0;
                } else {
                    if (gd.a(aVar4.b(), sb2.toString())) {
                        aVar2 = aVar4;
                        aVar3 = aVar2;
                        break;
                    }
                    c10 = c11;
                }
                a(aVar4.b(), (Hashtable<String, String>) hashtable);
                a(sb2.toString(), (Hashtable<String, String>) hashtable2);
                hashtable3.clear();
                Iterator it = hashtable.keySet().iterator();
                while (it.hasNext()) {
                    hashtable3.put((String) it.next(), "");
                }
                Iterator it2 = hashtable2.keySet().iterator();
                while (it2.hasNext()) {
                    hashtable3.put((String) it2.next(), "");
                }
                Set setKeySet = hashtable3.keySet();
                double[] dArr = new double[setKeySet.size()];
                double[] dArr2 = new double[setKeySet.size()];
                Iterator it3 = setKeySet.iterator();
                int i10 = 0;
                while (it3 != null && it3.hasNext()) {
                    a aVar5 = aVar3;
                    String str2 = (String) it3.next();
                    double d10 = 0.0d;
                    dArr[i10] = hashtable.containsKey(str2) ? 1.0d : 0.0d;
                    if (hashtable2.containsKey(str2)) {
                        d10 = 1.0d;
                    }
                    dArr2[i10] = d10;
                    i10++;
                    aVar3 = aVar5;
                }
                aVar = aVar3;
                setKeySet.clear();
                double[] dArrA = a(dArr, dArr2);
                if (dArrA[0] < 0.800000011920929d) {
                    aVar2 = aVar4;
                    if (dArrA[c11] >= Math.min(fu.g(), 0.618d) || (c10 != 0 && dArrA[0] >= Math.min(fu.g(), 0.618d))) {
                        aVar3 = aVar2;
                        break;
                    }
                } else {
                    aVar2 = aVar4;
                    aVar3 = aVar2;
                    break;
                }
            } else {
                aVar = aVar3;
            }
            size--;
            aVar3 = aVar;
            c11 = 1;
        }
        hashtable.clear();
        hashtable2.clear();
        hashtable3.clear();
        return aVar3;
    }

    private String a(String str, StringBuilder sb2, Context context) {
        String strSubstring;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.f92360l = gd.l(context);
            if (str.contains("&")) {
                str = str.substring(0, str.indexOf("&"));
            }
            String strSubstring2 = str.substring(str.lastIndexOf("#") + 1);
            if (strSubstring2.equals("cgi")) {
                jSONObject.put("cgi", str.substring(0, str.length() - 12));
            } else if (!TextUtils.isEmpty(sb2) && sb2.indexOf(",access") != -1) {
                jSONObject.put("cgi", str.substring(0, str.length() - (strSubstring2.length() + 9)));
                String[] strArrSplit = sb2.toString().split(",access");
                if (strArrSplit[0].contains("#")) {
                    String str2 = strArrSplit[0];
                    strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
                } else {
                    strSubstring = strArrSplit[0];
                }
                jSONObject.put("mmac", strSubstring);
            }
            return q.b(fk.a(jSONObject.toString().getBytes("UTF-8"), this.f92360l));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a() {
        this.f92351c = 0L;
        this.f92352d = null;
    }

    public final void a(Context context) {
        if (this.f92358j) {
            return;
        }
        try {
            c();
            a(context, (String) null, false);
        } catch (Throwable th) {
            fv.a(th, "Cache", "loadDB");
        }
        this.f92358j = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x024a A[EDGE_INSN: B:115:0x024a->B:81:0x024a BREAK  A[LOOP:0: B:38:0x00b8->B:83:0x025a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7 A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:30:0x009e, B:32:0x00a7, B:36:0x00b2, B:38:0x00b8, B:41:0x00cf, B:43:0x00e9, B:47:0x0104, B:49:0x0114, B:62:0x0195, B:65:0x01a9, B:67:0x01af, B:69:0x01db, B:70:0x01e8, B:77:0x0239, B:79:0x0244, B:81:0x024a, B:71:0x01ed, B:72:0x01fb, B:74:0x0201, B:76:0x022d, B:44:0x00f1, B:46:0x00f7, B:51:0x011a, B:53:0x0145, B:58:0x0171, B:60:0x018f, B:55:0x015d, B:57:0x0163), top: B:113:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf A[Catch: all -> 0x00ae, TRY_ENTER, TryCatch #3 {all -> 0x00ae, blocks: (B:30:0x009e, B:32:0x00a7, B:36:0x00b2, B:38:0x00b8, B:41:0x00cf, B:43:0x00e9, B:47:0x0104, B:49:0x0114, B:62:0x0195, B:65:0x01a9, B:67:0x01af, B:69:0x01db, B:70:0x01e8, B:77:0x0239, B:79:0x0244, B:81:0x024a, B:71:0x01ed, B:72:0x01fb, B:74:0x0201, B:76:0x022d, B:44:0x00f1, B:46:0x00f7, B:51:0x011a, B:53:0x0145, B:58:0x0171, B:60:0x018f, B:55:0x015d, B:57:0x0163), top: B:113:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:30:0x009e, B:32:0x00a7, B:36:0x00b2, B:38:0x00b8, B:41:0x00cf, B:43:0x00e9, B:47:0x0104, B:49:0x0114, B:62:0x0195, B:65:0x01a9, B:67:0x01af, B:69:0x01db, B:70:0x01e8, B:77:0x0239, B:79:0x0244, B:81:0x024a, B:71:0x01ed, B:72:0x01fb, B:74:0x0201, B:76:0x022d, B:44:0x00f1, B:46:0x00f7, B:51:0x011a, B:53:0x0145, B:58:0x0171, B:60:0x018f, B:55:0x015d, B:57:0x0163), top: B:113:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fb A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:30:0x009e, B:32:0x00a7, B:36:0x00b2, B:38:0x00b8, B:41:0x00cf, B:43:0x00e9, B:47:0x0104, B:49:0x0114, B:62:0x0195, B:65:0x01a9, B:67:0x01af, B:69:0x01db, B:70:0x01e8, B:77:0x0239, B:79:0x0244, B:81:0x024a, B:71:0x01ed, B:72:0x01fb, B:74:0x0201, B:76:0x022d, B:44:0x00f1, B:46:0x00f7, B:51:0x011a, B:53:0x0145, B:58:0x0171, B:60:0x018f, B:55:0x015d, B:57:0x0163), top: B:113:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0201 A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:30:0x009e, B:32:0x00a7, B:36:0x00b2, B:38:0x00b8, B:41:0x00cf, B:43:0x00e9, B:47:0x0104, B:49:0x0114, B:62:0x0195, B:65:0x01a9, B:67:0x01af, B:69:0x01db, B:70:0x01e8, B:77:0x0239, B:79:0x0244, B:81:0x024a, B:71:0x01ed, B:72:0x01fb, B:74:0x0201, B:76:0x022d, B:44:0x00f1, B:46:0x00f7, B:51:0x011a, B:53:0x0145, B:58:0x0171, B:60:0x018f, B:55:0x015d, B:57:0x0163), top: B:113:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025a A[LOOP:0: B:38:0x00b8->B:83:0x025a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0281 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context, String str, boolean z10) throws Exception {
        Cursor cursorQuery;
        int i10;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        String strConcat;
        StringBuilder sb2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        StringBuilder sb3;
        StringBuilder sb4;
        StringBuilder sb5;
        fl flVar = this;
        Context context2 = context;
        if (fu.e() && context2 != null) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                i10 = 0;
                sQLiteDatabaseOpenOrCreateDatabase = context2.openOrCreateDatabase("hmdb", 0, null);
                try {
                } catch (Throwable th) {
                    th = th;
                    cursorQuery = null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
            if (!gd.a(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            if (z10) {
                long jA = gd.a() - 172800000;
                sb6.append("time >");
                sb6.append(jA);
                if (str != null) {
                    sb6.append(" and feature = '");
                    strConcat = str.concat("'");
                    sb6.append(strConcat);
                }
                cursorQuery = sQLiteDatabaseOpenOrCreateDatabase.query("hist" + flVar.f92359k, new String[]{"feature", " nb", "loc"}, sb6.toString(), null, null, null, "time ASC", null);
                sb2 = new StringBuilder();
                if (flVar.f92360l == null) {
                }
                if (cursorQuery != null) {
                    while (true) {
                        if (cursorQuery.getString(i10).startsWith("{")) {
                        }
                        sb3 = sb6;
                        ey eyVar = new ey("");
                        eyVar.b(jSONObject2);
                        if (gd.a(jSONObject, "mmac")) {
                            if (gd.a(jSONObject, "cgi")) {
                            }
                            sb4 = sb3;
                            if (!cursorQuery.moveToNext()) {
                            }
                        }
                        flVar = this;
                        context2 = context;
                        sb6 = sb4;
                        i10 = 0;
                    }
                    sb2.delete(0, sb2.length());
                    sb4.delete(0, sb4.length());
                }
                if (cursorQuery != null) {
                }
                if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                }
            } else {
                long jA2 = gd.a() - fu.d();
                sb6.append("time >");
                sb6.append(jA2);
                if (str != null) {
                    sb6.append(" and feature = '");
                    strConcat = str.concat("'");
                    sb6.append(strConcat);
                }
                cursorQuery = sQLiteDatabaseOpenOrCreateDatabase.query("hist" + flVar.f92359k, new String[]{"feature", " nb", "loc"}, sb6.toString(), null, null, null, "time ASC", null);
                try {
                    sb2 = new StringBuilder();
                    if (flVar.f92360l == null) {
                        flVar.f92360l = gd.l(context2);
                    }
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        while (true) {
                            if (cursorQuery.getString(i10).startsWith("{")) {
                                JSONObject jSONObject3 = new JSONObject(new String(fk.b(q.b(cursorQuery.getString(i10)), flVar.f92360l), "UTF-8"));
                                sb2.delete(0, sb2.length());
                                if (!TextUtils.isEmpty(cursorQuery.getString(1))) {
                                    sb2.append(new String(fk.b(q.b(cursorQuery.getString(1)), flVar.f92360l), "UTF-8"));
                                } else if (gd.a(jSONObject3, "mmac")) {
                                    sb2.append("#");
                                    sb2.append(jSONObject3.getString("mmac"));
                                    sb2.append(",access");
                                }
                                JSONObject jSONObject4 = new JSONObject(new String(fk.b(q.b(cursorQuery.getString(2)), flVar.f92360l), "UTF-8"));
                                if (gd.a(jSONObject4, "type")) {
                                    jSONObject4.put("type", "new");
                                }
                                jSONObject = jSONObject3;
                                jSONObject2 = jSONObject4;
                            } else {
                                jSONObject = new JSONObject(cursorQuery.getString(i10));
                                sb2.delete(i10, sb2.length());
                                if (!TextUtils.isEmpty(cursorQuery.getString(1))) {
                                    sb2.append(cursorQuery.getString(1));
                                } else if (gd.a(jSONObject, "mmac")) {
                                    sb2.append("#");
                                    sb2.append(jSONObject.getString("mmac"));
                                    sb2.append(",access");
                                }
                                jSONObject2 = new JSONObject(cursorQuery.getString(2));
                                if (gd.a(jSONObject2, "type")) {
                                    jSONObject2.put("type", "new");
                                }
                            }
                            sb3 = sb6;
                            ey eyVar2 = new ey("");
                            eyVar2.b(jSONObject2);
                            if (gd.a(jSONObject, "mmac") || !gd.a(jSONObject, "cgi")) {
                                if (gd.a(jSONObject, "cgi")) {
                                    String str2 = (jSONObject.getString("cgi") + "#") + "network#";
                                    if (jSONObject.getString("cgi").contains("#")) {
                                        sb5 = new StringBuilder();
                                        sb5.append(str2);
                                        sb5.append("cgi");
                                    }
                                }
                                sb4 = sb3;
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                flVar = this;
                                context2 = context;
                                sb6 = sb4;
                                i10 = 0;
                            } else {
                                String str3 = (jSONObject.getString("cgi") + "#") + "network#";
                                if (jSONObject.getString("cgi").contains("#")) {
                                    sb5 = new StringBuilder();
                                    sb5.append(str3);
                                    sb5.append("cgiwifi");
                                } else {
                                    sb5 = new StringBuilder();
                                    sb5.append(str3);
                                    sb5.append("wifi");
                                }
                            }
                            String string = sb5.toString();
                            sb4 = sb3;
                            flVar.a(string, sb2, eyVar2, context2, false);
                            if (!cursorQuery.moveToNext()) {
                            }
                        }
                        sb2.delete(0, sb2.length());
                        sb4.delete(0, sb4.length());
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                        return;
                    }
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                    fv.a(th, "DB", "fetchHist p2");
                }
            }
            try {
                fv.a(th, "DB", "fetchHist p2");
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
            }
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.f92355g = aMapLocationClientOption.isNeedAddress();
        this.f92354f = aMapLocationClientOption.isOffset();
        this.f92350b = aMapLocationClientOption.isLocationCacheEnable();
        this.f92356h = String.valueOf(aMapLocationClientOption.getGeoLanguage());
    }

    public final void a(fc fcVar) {
        this.f92353e = fcVar;
    }

    public final void a(String str) {
        this.f92352d = str;
    }

    /* JADX WARN: Finally extract failed */
    private void a(String str, AMapLocation aMapLocation, StringBuilder sb2, Context context) throws Exception {
        if (context == null) {
            return;
        }
        if (this.f92360l == null) {
            this.f92360l = gd.l(context);
        }
        String strA = a(str, sb2, context);
        StringBuilder sb3 = new StringBuilder();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            sb3.append("CREATE TABLE IF NOT EXISTS hist");
            sb3.append(this.f92359k);
            sb3.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb3.toString());
            sb3.delete(0, sb3.length());
            sb3.append("REPLACE INTO ");
            sb3.append("hist");
            sb3.append(this.f92359k);
            sb3.append(" VALUES (?, ?, ?, ?)");
            Object[] objArr = new Object[4];
            objArr[0] = strA;
            byte[] bArrA = fk.a(sb2.toString().getBytes("UTF-8"), this.f92360l);
            objArr[1] = bArrA;
            objArr[2] = fk.a(aMapLocation.toStr().getBytes("UTF-8"), this.f92360l);
            objArr[3] = Long.valueOf(aMapLocation.getTime());
            for (int i10 = 1; i10 < 3; i10++) {
                objArr[i10] = q.b((byte[]) objArr[i10]);
            }
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb3.toString(), objArr);
            sb3.delete(0, sb3.length());
            sb3.delete(0, sb3.length());
            if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
        } catch (Throwable th) {
            try {
                fv.a(th, "DB", "updateHist");
                sb3.delete(0, sb3.length());
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Throwable th2) {
                sb3.delete(0, sb3.length());
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th2;
            }
        }
    }

    public final void a(String str, StringBuilder sb2, ey eyVar, Context context, boolean z10) {
        try {
            if (gd.a(eyVar)) {
                String str2 = str + "&" + eyVar.isOffset() + "&" + eyVar.i() + "&" + eyVar.j();
                if (a(str2, eyVar) && !eyVar.e().equals("mem") && !eyVar.e().equals("file") && !eyVar.e().equals("wifioff") && !"-3".equals(eyVar.d())) {
                    if (b()) {
                        c();
                    }
                    JSONObject jSONObjectF = eyVar.f();
                    if (gd.a(jSONObjectF, "offpct")) {
                        jSONObjectF.remove("offpct");
                        eyVar.a(jSONObjectF);
                    }
                    if (str2.contains("wifi")) {
                        if (TextUtils.isEmpty(sb2)) {
                            return;
                        }
                        if (eyVar.getAccuracy() >= 300.0f) {
                            int i10 = 0;
                            for (String str3 : sb2.toString().split("#")) {
                                if (str3.contains(",")) {
                                    i10++;
                                }
                            }
                            if (i10 >= 8) {
                                return;
                            }
                        } else if (eyVar.getAccuracy() <= 3.0f) {
                            return;
                        }
                        if (str2.contains("cgiwifi") && !TextUtils.isEmpty(eyVar.g())) {
                            String strReplace = str2.replace("cgiwifi", "cgi");
                            ey eyVarH = eyVar.h();
                            if (gd.a(eyVarH)) {
                                a(strReplace, new StringBuilder(), eyVarH, context, true);
                            }
                        }
                    } else if (str2.contains("cgi")) {
                        if (sb2 != null) {
                            if (sb2.indexOf(",") != -1) {
                                return;
                            }
                        }
                        if ("4".equals(eyVar.d())) {
                            return;
                        }
                    }
                    ey eyVarA = a(str2, sb2, false);
                    if (gd.a(eyVarA) && eyVarA.toStr().equals(eyVar.toStr(3))) {
                        return;
                    }
                    this.f92357i = gd.b();
                    a aVar = new a();
                    aVar.a(eyVar);
                    aVar.a(TextUtils.isEmpty(sb2) ? null : sb2.toString());
                    if (this.f92349a.containsKey(str2)) {
                        this.f92349a.get(str2).add(aVar);
                    } else {
                        ArrayList<a> arrayList = new ArrayList<>();
                        arrayList.add(aVar);
                        this.f92349a.put(str2, arrayList);
                    }
                    if (z10) {
                        try {
                            a(str2, eyVar, sb2, context);
                        } catch (Throwable th) {
                            fv.a(th, "Cache", "add");
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "Cache", "add");
        }
    }

    private static void a(String str, Hashtable<String, String> hashtable) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashtable.clear();
        for (String str2 : str.split("#")) {
            if (!TextUtils.isEmpty(str2) && !str2.contains("|")) {
                hashtable.put(str2, "");
            }
        }
    }

    private boolean a(ey eyVar, boolean z10) {
        if (a(z10)) {
            return eyVar == null || fu.a(eyVar.getTime()) || z10;
        }
        return false;
    }

    private static boolean a(String str, ey eyVar) {
        if (TextUtils.isEmpty(str) || !gd.a(eyVar) || str.startsWith("#")) {
            return false;
        }
        return str.contains("network");
    }

    private static boolean a(String str, StringBuilder sb2) {
        String strSubstring;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(sb2) || !str.contains(",access") || sb2.indexOf(",access") == -1) {
            return false;
        }
        String[] strArrSplit = str.split(",access");
        if (strArrSplit[0].contains("#")) {
            String str2 = strArrSplit[0];
            strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
        } else {
            strSubstring = strArrSplit[0];
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return false;
        }
        return sb2.toString().contains(strSubstring + ",access");
    }

    private boolean a(boolean z10) {
        if (fu.e() || z10) {
            return this.f92350b || fu.f() || z10;
        }
        return false;
    }

    private static double[] a(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d10 = 0.0d;
        double d11 = 0.0d;
        double d12 = 0.0d;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < dArr.length; i12++) {
            double d13 = dArr[i12];
            d11 = (d13 * d13) + d11;
            double d14 = dArr2[i12];
            d12 = (d14 * d14) + d12;
            d10 = (d13 * d14) + d10;
            if (d14 == 1.0d) {
                i11++;
                if (d13 == 1.0d) {
                    i10++;
                }
            }
        }
        dArr3[0] = d10 / (Math.sqrt(d12) * Math.sqrt(d11));
        double d15 = i10;
        dArr3[1] = (d15 * 1.0d) / ((double) i11);
        dArr3[2] = d15;
        for (int i13 = 0; i13 < 2; i13++) {
            if (dArr3[i13] > 1.0d) {
                dArr3[i13] = 1.0d;
            }
        }
        return dArr3;
    }
}