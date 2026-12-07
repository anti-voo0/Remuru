package com.nostra13.universalimageloader.utils;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: MemoryCacheUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f93379a = "_";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f93380b = "x";

    /* JADX INFO: compiled from: MemoryCacheUtils.java */
    static class a implements Comparator<String> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.substring(0, str.lastIndexOf("_")).compareTo(str2.substring(0, str2.lastIndexOf("_")));
        }
    }

    private e() {
    }

    public static Comparator<String> a() {
        return new a();
    }

    public static List<String> b(String str, com.nostra13.universalimageloader.cache.memory.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : cVar.z()) {
            if (str2.startsWith(str)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static List<Bitmap> c(String str, com.nostra13.universalimageloader.cache.memory.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : cVar.z()) {
            if (str2.startsWith(str)) {
                arrayList.add(cVar.get(str2));
            }
        }
        return arrayList;
    }

    public static String d(String str, com.nostra13.universalimageloader.core.assist.e eVar) {
        return str + "_" + eVar.b() + "x" + eVar.a();
    }

    public static void e(String str, com.nostra13.universalimageloader.cache.memory.c cVar) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : cVar.z()) {
            if (str2.startsWith(str)) {
                arrayList.add(str2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            cVar.remove((String) obj);
        }
    }
}