package com.qiniu.android.utils;

import java.util.Collection;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Json.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private n() {
    }

    public static String a(Collection collection) {
        return new JSONArray(collection).toString();
    }

    public static String b(Map map) {
        return new JSONObject(map).toString();
    }
}