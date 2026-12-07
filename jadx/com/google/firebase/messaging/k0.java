package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.c;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ImageDownload.java */
/* JADX INFO: loaded from: classes5.dex */
public class k0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f89942d = 1048576;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f89943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private volatile Future<?> f89944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private Task<Bitmap> f89945c;

    private k0(URL url) {
        this.f89943a = url;
    }

    public static /* synthetic */ void a(k0 k0Var, TaskCompletionSource taskCompletionSource) {
        k0Var.getClass();
        try {
            taskCompletionSource.setResult(k0Var.b());
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    private byte[] c() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f89943a.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrE = c.e(new c.a(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                int length = bArrE.length;
                Objects.toString(this.f89943a);
            }
            if (bArrE.length <= 1048576) {
                return bArrE;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @androidx.annotation.q0
    public static k0 d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new k0(new URL(str));
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public Bitmap b() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Objects.toString(this.f89943a);
        }
        byte[] bArrC = c();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrC, 0, bArrC.length);
        if (bitmapDecodeByteArray != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(this.f89943a);
            }
            return bitmapDecodeByteArray;
        }
        throw new IOException("Failed to decode image: " + this.f89943a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f89944b.cancel(true);
    }

    public Task<Bitmap> e() {
        return (Task) Preconditions.checkNotNull(this.f89945c);
    }

    public void f(ExecutorService executorService) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f89944b = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.j0
            @Override // java.lang.Runnable
            public final void run() {
                k0.a(this.f89924a, taskCompletionSource);
            }
        });
        this.f89945c = taskCompletionSource.getTask();
    }
}