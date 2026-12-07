package com.qiniu.android.common;

import com.qiniu.android.utils.d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ZonesInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class h implements Cloneable, d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f93557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<g> f93558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f93559c;

    public h(JSONObject jSONObject) {
        this.f93558b = new ArrayList<>();
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("hosts");
            if (jSONArray.length() == 0) {
                return;
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                g gVarA = g.a(jSONArray.getJSONObject(i10));
                if (gVarA != null && gVarA.f()) {
                    this.f93558b.add(gVarA);
                }
            }
            this.f93559c = jSONObject;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static JSONObject b(List<g> list) {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        for (g gVar : list) {
            if (gVar != null && (jSONObject = gVar.f93551i) != null) {
                jSONArray.put(jSONObject);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("hosts", jSONArray);
            return jSONObject2;
        } catch (Exception e10) {
            e10.printStackTrace();
            return jSONObject2;
        }
    }

    public static h c(JSONObject jSONObject) {
        return new h(jSONObject);
    }

    @Override // com.qiniu.android.utils.d.c
    public JSONObject a() {
        return this.f93559c;
    }

    protected Object clone() throws CloneNotSupportedException {
        ArrayList arrayList = new ArrayList();
        ArrayList<g> arrayList2 = this.f93558b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList<g> arrayList3 = this.f93558b;
            int size = arrayList3.size();
            int i10 = 0;
            while (i10 < size) {
                g gVar = arrayList3.get(i10);
                i10++;
                arrayList.add((g) gVar.clone());
            }
        }
        h hVar = new h(arrayList, false);
        hVar.f93557a = this.f93557a;
        return hVar;
    }

    @Deprecated
    public boolean d() {
        return this.f93557a;
    }

    public boolean e() {
        ArrayList<g> arrayList = this.f93558b;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        ArrayList<g> arrayList2 = this.f93558b;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            g gVar = arrayList2.get(i10);
            i10++;
            if (!gVar.f()) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public void f() {
        this.f93557a = true;
    }

    public h(List<g> list) {
        this(list, false);
    }

    public h(List<g> list, boolean z10) {
        this(b(list));
        this.f93557a = z10;
    }
}