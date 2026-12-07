package com.nostra13.universalimageloader.utils;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: IoUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f93373a = 32768;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f93374b = 512000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f93375c = 75;

    /* JADX INFO: compiled from: IoUtils.java */
    public interface a {
        boolean a(int i10, int i11);
    }

    private c() {
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean b(InputStream inputStream, OutputStream outputStream, a aVar) throws IOException {
        return c(inputStream, outputStream, aVar, 32768);
    }

    public static boolean c(InputStream inputStream, OutputStream outputStream, a aVar, int i10) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable <= 0) {
            iAvailable = f93374b;
        }
        byte[] bArr = new byte[i10];
        if (e(aVar, 0, iAvailable)) {
            return false;
        }
        int i11 = 0;
        do {
            int i12 = inputStream.read(bArr, 0, i10);
            if (i12 == -1) {
                outputStream.flush();
                return true;
            }
            outputStream.write(bArr, 0, i12);
            i11 += i12;
        } while (!e(aVar, i11, iAvailable));
        return false;
    }

    public static void d(InputStream inputStream) {
        do {
            try {
            } catch (IOException unused) {
                return;
            } finally {
                a(inputStream);
            }
        } while (inputStream.read(new byte[32768], 0, 32768) != -1);
    }

    private static boolean e(a aVar, int i10, int i11) {
        return (aVar == null || aVar.a(i10, i11) || (i10 * 100) / i11 >= 75) ? false : true;
    }
}