package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f74780a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f74781b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f74782c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f74783d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f74784e = 0;

    /* JADX INFO: renamed from: com.bumptech.glide.gifdecoder.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifDecoder.java */
    public interface InterfaceC0782a {
        @o0
        byte[] a(int i10);

        @o0
        Bitmap b(int i10, int i11, @o0 Bitmap.Config config);

        void c(@o0 Bitmap bitmap);

        @o0
        int[] d(int i10);

        void e(@o0 byte[] bArr);

        void f(@o0 int[] iArr);
    }

    /* JADX INFO: compiled from: GifDecoder.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    int a(@q0 InputStream inputStream, int i10);

    void b(@o0 Bitmap.Config config);

    @Deprecated
    int c();

    void clear();

    void d(@o0 c cVar, @o0 byte[] bArr);

    void e();

    int f();

    int g();

    @o0
    ByteBuffer getData();

    int getHeight();

    @q0
    Bitmap getNextFrame();

    int getStatus();

    int getWidth();

    void h();

    int i();

    int j(int i10);

    int k();

    int l();

    void m(@o0 c cVar, @o0 ByteBuffer byteBuffer);

    void n(@o0 c cVar, @o0 ByteBuffer byteBuffer, int i10);

    int o();

    int read(@q0 byte[] bArr);
}