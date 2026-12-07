package com.qiniu.android.common;

import com.qiniu.android.utils.o;
import com.qiniu.android.utils.w;
import com.qiniu.android.utils.z;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ZoneInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class g implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f93540k = "sdkDefaultIOHost";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f93541l = "unknown";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f93542m = 600;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f93543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f93544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f93545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<String> f93546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f93547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<String> f93548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f93549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<String> f93550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public JSONObject f93551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Date f93552j;

    /* JADX INFO: compiled from: ZoneInfo.java */
    @Deprecated
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f93553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<String> f93554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<String> f93555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList<String> f93556d;

        public a(String str, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
            this.f93553a = str;
            this.f93554b = arrayList;
            this.f93555c = arrayList2;
            this.f93556d = arrayList3;
        }

        public static a a(JSONObject jSONObject) {
            String string = null;
            if (jSONObject == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            try {
                string = jSONObject.getString("info");
            } catch (JSONException unused) {
            }
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("main");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    String string2 = jSONArray.getString(i10);
                    arrayList.add(string2);
                    arrayList3.add(string2);
                }
            } catch (JSONException unused2) {
            }
            try {
                JSONArray jSONArray2 = jSONObject.getJSONArray("backup");
                for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                    String string3 = jSONArray2.getString(i11);
                    arrayList.add(string3);
                    arrayList3.add(string3);
                }
            } catch (JSONException unused3) {
            }
            return new a(string, arrayList, arrayList2, arrayList3);
        }
    }

    private g(int i10, boolean z10, boolean z11, String str, List<String> list, List<String> list2, List<String> list3, Date date) {
        this.f93543a = i10;
        this.f93544b = z10;
        this.f93545c = z11;
        this.f93549g = str;
        this.f93546d = list2;
        this.f93547e = list;
        this.f93548f = list3;
        this.f93552j = date == null ? new Date() : date;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        if (list3 != null) {
            arrayList.addAll(list3);
        }
        this.f93550h = arrayList;
    }

    public static g a(JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("ttl");
        long jOptInt = jSONObject.optInt("timestamp");
        if (jOptInt < 100) {
            jOptInt = z.b();
            jSONObject.put("timestamp", jOptInt);
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("features");
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("http3");
            zOptBoolean = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("enabled") : false;
            try {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("ipv6");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            zOptBoolean = false;
        }
        boolean zOptBoolean2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("enabled") : false;
        String strOptString = jSONObject.optString("region", "unknown");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("up");
        if (jSONObjectOptJSONObject3 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("domains");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                String strOptString2 = jSONArrayOptJSONArray.optString(i10);
                if (!w.d(strOptString2)) {
                    arrayList.add(strOptString2);
                }
            }
        }
        long j10 = jOptInt;
        boolean z10 = zOptBoolean;
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("acc_domains");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                String strOptString3 = jSONArrayOptJSONArray2.optString(i11);
                if (!w.d(strOptString3)) {
                    arrayList2.add(strOptString3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("old");
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
            for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                String strOptString4 = jSONArrayOptJSONArray3.optString(i12);
                if (!w.d(strOptString4)) {
                    arrayList3.add(strOptString4);
                }
            }
        }
        if (o.a(arrayList2) && o.a(arrayList)) {
            return null;
        }
        g gVar = new g(iOptInt, z10, zOptBoolean2, strOptString, arrayList2, arrayList, arrayList3, new Date(j10 * 1000));
        gVar.f93551i = jSONObject;
        return gVar;
    }

    public static g b(List<String> list, String str) {
        return d(null, list, null, str);
    }

    public static g c(List<String> list, List<String> list2, String str) {
        return d(null, list, list2, str);
    }

    public static g d(List<String> list, List<String> list2, List<String> list3, String str) {
        if (list == null && list2 == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (list != null) {
            map.put("acc_domains", new JSONArray((Collection) list));
        }
        if (list2 != null) {
            map.put("domains", new JSONArray((Collection) list2));
        }
        if (list3 != null) {
            map.put("old", new JSONArray((Collection) list3));
        }
        JSONObject jSONObject = new JSONObject(map);
        if (str == null) {
            str = "unknown";
        }
        HashMap map2 = new HashMap();
        map2.put("ttl", Integer.valueOf(MMKV.f95338p));
        map2.put("region", str);
        map2.put("up", jSONObject);
        try {
            return a(new JSONObject(map2));
        } catch (JSONException unused) {
            return null;
        }
    }

    protected Object clone() throws CloneNotSupportedException {
        g gVar = new g(this.f93543a, this.f93544b, this.f93545c, this.f93549g, this.f93547e, this.f93546d, this.f93548f, this.f93552j);
        gVar.f93551i = this.f93551i;
        return gVar;
    }

    public String e() {
        return this.f93549g;
    }

    public boolean f() {
        if (this.f93552j == null) {
            return false;
        }
        return this.f93543a > ((int) z.b()) - ((int) (((double) this.f93552j.getTime()) * 0.001d));
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("ttl", Integer.valueOf(this.f93543a));
        map.put("allHost", this.f93550h);
        return new JSONObject(map).toString();
    }
}