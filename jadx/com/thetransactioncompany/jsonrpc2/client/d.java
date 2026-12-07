package com.thetransactioncompany.jsonrpc2.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: compiled from: RawResponse.java */
/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, List<String>> f95416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f95417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f95418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f95419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f95420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f95421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f95422g;

    private d() {
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static d i(HttpURLConnection httpURLConnection) throws IOException {
        InputStream errorStream;
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding != null) {
            try {
                errorStream = contentEncoding.equalsIgnoreCase("gzip") ? new GZIPInputStream(httpURLConnection.getInputStream()) : (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? httpURLConnection.getInputStream() : new InflaterInputStream(httpURLConnection.getInputStream(), new Inflater(true));
            } catch (IOException e10) {
                if (httpURLConnection.getErrorStream() == null) {
                    throw e10;
                }
                errorStream = httpURLConnection.getErrorStream();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, "UTF-8"));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                d dVar = new d();
                dVar.f95422g = sb2.toString();
                dVar.f95417b = httpURLConnection.getResponseCode();
                dVar.f95418c = httpURLConnection.getResponseMessage();
                dVar.f95416a = httpURLConnection.getHeaderFields();
                dVar.f95419d = httpURLConnection.getContentLength();
                dVar.f95420e = httpURLConnection.getContentType();
                dVar.f95421f = contentEncoding;
                return dVar;
            }
            sb2.append(line);
            sb2.append(System.getProperty("line.separator"));
        }
    }

    public String a() {
        return this.f95422g;
    }

    public String b() {
        return this.f95421f;
    }

    public int c() {
        return this.f95419d;
    }

    public String d() {
        return this.f95420e;
    }

    public String e(String str) {
        List<String> list = this.f95416a.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public Map<String, List<String>> f() {
        return this.f95416a;
    }

    public int g() {
        return this.f95417b;
    }

    public String h() {
        return this.f95418c;
    }
}