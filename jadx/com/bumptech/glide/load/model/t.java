package com.bumptech.glide.load.model;

import android.util.Log;
import androidx.annotation.o0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class t implements com.bumptech.glide.load.d<InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75620b = "StreamEncoder";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f75621a;

    public t(com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f75621a = bVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:31|3)|(5:38|4|(1:6)(1:40)|30|19)|10|28|11|12|30|19|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // com.bumptech.glide.load.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(@o0 InputStream inputStream, @o0 File file, @o0 com.bumptech.glide.load.i iVar) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = (byte[]) this.f75621a.d(65536, byte[].class);
        boolean z10 = false;
        ?? r12 = 0;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused) {
        }
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                r12 = -1;
                if (i10 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i10);
            } catch (IOException unused2) {
                fileOutputStream2 = fileOutputStream;
                Log.isLoggable("StreamEncoder", 3);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                this.f75621a.put(bArr);
                r12 = fileOutputStream2;
            } catch (Throwable th2) {
                th = th2;
                r12 = fileOutputStream;
                if (r12 != 0) {
                    try {
                        r12.close();
                    } catch (IOException unused4) {
                    }
                }
                this.f75621a.put(bArr);
                throw th;
            }
            return z10;
        }
        fileOutputStream.close();
        fileOutputStream.close();
        this.f75621a.put(bArr);
        z10 = true;
        return z10;
    }
}