package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: HttpUrlFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements d<InputStream> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f75033h = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f75035j = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.model.g f75036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f75038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HttpURLConnection f75039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f75040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f75041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75032g = "HttpUrlFetcher";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m1
    static final b f75034i = new a();

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(com.bumptech.glide.load.model.g gVar, int i10) {
        this(gVar, i10, f75034i);
    }

    private InputStream e(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f75040e = com.bumptech.glide.util.c.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                httpURLConnection.getContentEncoding();
            }
            this.f75040e = httpURLConnection.getInputStream();
        }
        return this.f75040e;
    }

    private static boolean f(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean g(int i10) {
        return i10 / 100 == 3;
    }

    private InputStream h(URL url, int i10, URL url2, Map<String, String> map) throws IOException {
        if (i10 >= 5) {
            throw new HttpException("Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        this.f75039d = this.f75038c.a(url);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f75039d.addRequestProperty(entry.getKey(), entry.getValue());
        }
        this.f75039d.setConnectTimeout(this.f75037b);
        this.f75039d.setReadTimeout(this.f75037b);
        this.f75039d.setUseCaches(false);
        this.f75039d.setDoInput(true);
        this.f75039d.setInstanceFollowRedirects(false);
        this.f75039d.connect();
        this.f75040e = this.f75039d.getInputStream();
        if (this.f75041f) {
            return null;
        }
        int responseCode = this.f75039d.getResponseCode();
        if (f(responseCode)) {
            return e(this.f75039d);
        }
        if (!g(responseCode)) {
            if (responseCode == -1) {
                throw new HttpException(responseCode);
            }
            throw new HttpException(this.f75039d.getResponseMessage(), responseCode, null);
        }
        String headerField = this.f75039d.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            throw new HttpException("Received empty or null redirect url");
        }
        URL url3 = new URL(url, headerField);
        b();
        return h(url3, i10 + 1, url, map);
    }

    @Override // com.bumptech.glide.load.data.d
    @o0
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f75040e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f75039d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f75039d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    @o0
    public com.bumptech.glide.load.a c() {
        return com.bumptech.glide.load.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f75041f = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super InputStream> aVar) {
        long jB = com.bumptech.glide.util.g.b();
        try {
            try {
                aVar.e(h(this.f75036a.g(), 0, null, this.f75036a.c()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    com.bumptech.glide.util.g.a(jB);
                }
            } catch (IOException e10) {
                Log.isLoggable("HttpUrlFetcher", 3);
                aVar.f(e10);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    com.bumptech.glide.util.g.a(jB);
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                com.bumptech.glide.util.g.a(jB);
            }
            throw th;
        }
    }

    @m1
    j(com.bumptech.glide.load.model.g gVar, int i10, b bVar) {
        this.f75036a = gVar;
        this.f75037b = i10;
        this.f75038c = bVar;
    }
}