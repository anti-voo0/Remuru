package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.g0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: FileBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes5.dex */
class d0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final File f88455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f88456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f88457c;

    d0(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.o0 File file) {
        this.f88456b = str;
        this.f88457c = str2;
        this.f88455a = file;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] c() {
        InputStream inputStreamG;
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        byte[] bArr = new byte[8192];
        try {
            inputStreamG = g();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
        }
        if (inputStreamG == null) {
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            if (inputStreamG != null) {
                inputStreamG.close();
                return null;
            }
            return null;
        }
        while (true) {
            try {
                int i10 = inputStreamG.read(bArr);
                if (i10 <= 0) {
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    inputStreamG.close();
                    return byteArray;
                }
                gZIPOutputStream.write(bArr, 0, i10);
            } finally {
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.i0
    @androidx.annotation.o0
    public String a() {
        return this.f88457c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.i0
    @androidx.annotation.q0
    public g0.e.b b() {
        byte[] bArrC = c();
        if (bArrC == null) {
            return null;
        }
        g0.e.b.a aVarA = g0.e.b.a();
        aVarA.b(bArrC);
        aVarA.c(this.f88456b);
        return aVarA.a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.i0
    @androidx.annotation.q0
    public InputStream g() {
        if (this.f88455a.exists() && this.f88455a.isFile()) {
            try {
                return new FileInputStream(this.f88455a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}