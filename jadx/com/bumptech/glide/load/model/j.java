package com.bumptech.glide.load.model;

import android.text.TextUtils;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<i>> f75538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f75539d;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f75540d = "User-Agent";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f75541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Map<String, List<i>> f75542f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f75543a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<i>> f75544b = f75542f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f75545c = true;

        static {
            String strG = g();
            f75541e = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put("User-Agent", Collections.singletonList(new b(strG)));
            }
            f75542f = Collections.unmodifiableMap(map);
        }

        private Map<String, List<i>> d() {
            HashMap map = new HashMap(this.f75544b.size());
            for (Map.Entry<String, List<i>> entry : this.f75544b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f75543a) {
                this.f75543a = false;
                this.f75544b = d();
            }
        }

        private List<i> f(String str) {
            List<i> list = this.f75544b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f75544b.put(str, arrayList);
            return arrayList;
        }

        @m1
        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public a a(@o0 String str, @o0 i iVar) {
            if (this.f75545c && "User-Agent".equalsIgnoreCase(str)) {
                h(str, iVar);
                return this;
            }
            e();
            f(str).add(iVar);
            return this;
        }

        public a b(@o0 String str, @o0 String str2) {
            a(str, new b(str2));
            return this;
        }

        public j c() {
            this.f75543a = true;
            return new j(this.f75544b);
        }

        public a h(@o0 String str, @q0 i iVar) {
            e();
            if (iVar == null) {
                this.f75544b.remove(str);
            } else {
                List<i> listF = f(str);
                listF.clear();
                listF.add(iVar);
            }
            if (this.f75545c && "User-Agent".equalsIgnoreCase(str)) {
                this.f75545c = false;
            }
            return this;
        }

        public a i(@o0 String str, @q0 String str2) {
            h(str, str2 == null ? null : new b(str2));
            return this;
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final String f75546a;

        b(@o0 String str) {
            this.f75546a = str;
        }

        @Override // com.bumptech.glide.load.model.i
        public String a() {
            return this.f75546a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f75546a.equals(((b) obj).f75546a);
            }
            return false;
        }

        public int hashCode() {
            return this.f75546a.hashCode();
        }

        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("StringHeaderFactory{value='"), this.f75546a, "'}");
        }
    }

    j(Map<String, List<i>> map) {
        this.f75538c = Collections.unmodifiableMap(map);
    }

    @o0
    private String b(@o0 List<i> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strA = list.get(i10).a();
            if (!TextUtils.isEmpty(strA)) {
                sb2.append(strA);
                if (i10 != list.size() - 1) {
                    sb2.append(StringUtil.COMMA);
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f75538c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // com.bumptech.glide.load.model.h
    public Map<String, String> a() {
        if (this.f75539d == null) {
            synchronized (this) {
                try {
                    if (this.f75539d == null) {
                        this.f75539d = Collections.unmodifiableMap(c());
                    }
                } finally {
                }
            }
        }
        return this.f75539d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f75538c.equals(((j) obj).f75538c);
        }
        return false;
    }

    public int hashCode() {
        return this.f75538c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f75538c + '}';
    }
}