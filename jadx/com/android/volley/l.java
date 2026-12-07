package com.android.volley;

import androidx.annotation.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: NetworkResponse.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f72574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final Map<String, String> f72575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final List<i> f72576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f72578f;

    @Deprecated
    public l(int i10, byte[] bArr, @q0 Map<String, String> map, boolean z10, long j10) {
        this(i10, bArr, map, a(map), z10, j10);
    }

    @q0
    private static List<i> a(@q0 Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new i(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @q0
    private static Map<String, String> b(@q0 List<i> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (i iVar : list) {
            treeMap.put(iVar.a(), iVar.b());
        }
        return treeMap;
    }

    public l(int i10, byte[] bArr, boolean z10, long j10, @q0 List<i> list) {
        this(i10, bArr, b(list), list, z10, j10);
    }

    @Deprecated
    public l(int i10, byte[] bArr, @q0 Map<String, String> map, boolean z10) {
        this(i10, bArr, map, z10, 0L);
    }

    public l(byte[] bArr) {
        this(200, bArr, false, 0L, (List<i>) Collections.EMPTY_LIST);
    }

    @Deprecated
    public l(byte[] bArr, @q0 Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    private l(int i10, byte[] bArr, @q0 Map<String, String> map, @q0 List<i> list, boolean z10, long j10) {
        this.f72573a = i10;
        this.f72574b = bArr;
        this.f72575c = map;
        if (list == null) {
            this.f72576d = null;
        } else {
            this.f72576d = Collections.unmodifiableList(list);
        }
        this.f72577e = z10;
        this.f72578f = j10;
    }
}