package com.qiniu.android.http.dns;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DnsCacheInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f93703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f93704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, List<k>> f93705c;

    public d() {
    }

    public static d b(byte[] bArr) {
        String string;
        String string2;
        JSONObject jSONObject;
        if (bArr == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(new String(bArr));
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            try {
                string = jSONObject2.getString("currentTime");
            } catch (Exception unused) {
                string = null;
            }
            try {
                string2 = jSONObject2.getString("localIp");
            } catch (Exception unused2) {
                string2 = null;
            }
            try {
                jSONObject = jSONObject2.getJSONObject("info");
            } catch (Exception unused3) {
                jSONObject = null;
            }
            if (string == null || string2 == null || jSONObject == null) {
                return null;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        arrayList.add(e.f(jSONArray.getJSONObject(i10)));
                    }
                    if (arrayList.size() > 0) {
                        concurrentHashMap.put(next, arrayList);
                    }
                } catch (Exception unused4) {
                }
            }
            return new d(string, string2, concurrentHashMap);
        } catch (Exception unused5) {
            return null;
        }
    }

    public String a() {
        return this.f93704b;
    }

    String c() {
        return this.f93703a;
    }

    public ConcurrentHashMap<String, List<k>> d() {
        return this.f93705c;
    }

    String e() {
        return this.f93704b;
    }

    void f(String str) {
        this.f93703a = str;
    }

    public void g(ConcurrentHashMap<String, List<k>> concurrentHashMap) {
        this.f93705c = concurrentHashMap;
    }

    void h(String str) {
        this.f93704b = str;
    }

    public byte[] i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("currentTime", this.f93703a);
        } catch (JSONException unused) {
        }
        try {
            jSONObject.putOpt("localIp", this.f93704b);
        } catch (JSONException unused2) {
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.f93705c.keySet()) {
            List<k> list = this.f93705c.get(str);
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                for (k kVar : list) {
                    if (kVar instanceof e) {
                        try {
                            jSONArray.put(((e) kVar).i());
                        } catch (Exception unused3) {
                        }
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    jSONObject2.put(str, jSONArray);
                } catch (JSONException unused4) {
                }
            }
        }
        try {
            jSONObject.putOpt("info", jSONObject2);
        } catch (JSONException unused5) {
        }
        return jSONObject.toString().getBytes();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{\"currentTime\":\"");
        sb2.append(this.f93703a);
        sb2.append("\", \"localIp\":\"");
        return android.support.v4.media.c.a(sb2, this.f93704b, "\"}");
    }

    public d(String str, String str2, ConcurrentHashMap<String, List<k>> concurrentHashMap) {
        this.f93703a = str;
        this.f93704b = str2;
        this.f93705c = concurrentHashMap;
    }
}