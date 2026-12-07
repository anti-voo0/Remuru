package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f75528j = "@#&=*+-_.,:!?()/~'%;$";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f75529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final URL f75530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final String f75531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private String f75532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private URL f75533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private volatile byte[] f75534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f75535i;

    public g(URL url) {
        this(url, h.f75537b);
    }

    private byte[] b() {
        if (this.f75534h == null) {
            this.f75534h = a().getBytes(com.bumptech.glide.load.f.f75491b);
        }
        return this.f75534h;
    }

    private String d() {
        if (TextUtils.isEmpty(this.f75532f)) {
            String string = this.f75531e;
            if (TextUtils.isEmpty(string)) {
                URL url = this.f75530d;
                com.bumptech.glide.util.k.e(url, "Argument must not be null");
                string = url.toString();
            }
            this.f75532f = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f75532f;
    }

    private URL e() throws MalformedURLException {
        if (this.f75533g == null) {
            this.f75533g = new URL(d());
        }
        return this.f75533g;
    }

    public String a() {
        String str = this.f75531e;
        if (str != null) {
            return str;
        }
        URL url = this.f75530d;
        com.bumptech.glide.util.k.e(url, "Argument must not be null");
        return url.toString();
    }

    public Map<String, String> c() {
        return this.f75529c.a();
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (a().equals(gVar.a()) && this.f75529c.equals(gVar.f75529c)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return d();
    }

    public URL g() throws MalformedURLException {
        return e();
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        if (this.f75535i == 0) {
            int iHashCode = a().hashCode();
            this.f75535i = iHashCode;
            this.f75535i = this.f75529c.hashCode() + (iHashCode * 31);
        }
        return this.f75535i;
    }

    public String toString() {
        return a();
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        messageDigest.update(b());
    }

    public g(String str) {
        this(str, h.f75537b);
    }

    public g(URL url, h hVar) {
        com.bumptech.glide.util.k.e(url, "Argument must not be null");
        this.f75530d = url;
        this.f75531e = null;
        com.bumptech.glide.util.k.e(hVar, "Argument must not be null");
        this.f75529c = hVar;
    }

    public g(String str, h hVar) {
        this.f75530d = null;
        com.bumptech.glide.util.k.b(str);
        this.f75531e = str;
        com.bumptech.glide.util.k.e(hVar, "Argument must not be null");
        this.f75529c = hVar;
    }
}