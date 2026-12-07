package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: NativeSessionFileGzipper.java */
/* JADX INFO: loaded from: classes5.dex */
class j0 {
    j0() {
    }

    private static void a(@androidx.annotation.q0 InputStream inputStream, @androidx.annotation.o0 File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        gZIPOutputStream2.finish();
                        k.g(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i10);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    k.g(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static void b(File file, List<i0> list) {
        for (i0 i0Var : list) {
            InputStream inputStreamG = null;
            try {
                inputStreamG = i0Var.g();
                if (inputStreamG != null) {
                    a(inputStreamG, new File(file, i0Var.a()));
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                k.g(null);
                throw th;
            }
            k.g(inputStreamG);
        }
    }
}