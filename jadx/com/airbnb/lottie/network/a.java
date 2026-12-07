package com.airbnb.lottie.network;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final HttpURLConnection f70604a;

    public a(@o0 HttpURLConnection httpURLConnection) {
        this.f70604a = httpURLConnection;
    }

    private String a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f70604a.disconnect();
    }

    @Override // com.airbnb.lottie.network.d
    @q0
    public String n() {
        try {
            if (z3()) {
                return null;
            }
            return "Unable to fetch " + this.f70604a.getURL() + ". Failed with " + this.f70604a.getResponseCode() + "\n" + a(this.f70604a);
        } catch (IOException e10) {
            com.airbnb.lottie.utils.d.f("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // com.airbnb.lottie.network.d
    @o0
    public InputStream n3() throws IOException {
        return this.f70604a.getInputStream();
    }

    @Override // com.airbnb.lottie.network.d
    @q0
    public String s() {
        return this.f70604a.getContentType();
    }

    @Override // com.airbnb.lottie.network.d
    public boolean z3() {
        try {
            return this.f70604a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}