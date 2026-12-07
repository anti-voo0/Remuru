package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.g0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: BytesBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes5.dex */
class h implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final byte[] f88482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f88483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f88484c;

    h(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.q0 byte[] bArr) {
        this.f88483b = str;
        this.f88484c = str2;
        this.f88482a = bArr;
    }

    @androidx.annotation.q0
    private byte[] c() {
        if (d()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f88482a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private boolean d() {
        byte[] bArr = this.f88482a;
        return bArr == null || bArr.length == 0;
    }

    @Override // com.google.firebase.crashlytics.internal.common.i0
    @androidx.annotation.o0
    public String a() {
        return this.f88484c;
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
        aVarA.c(this.f88483b);
        return aVarA.a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.i0
    @androidx.annotation.q0
    public InputStream g() {
        if (d()) {
            return null;
        }
        return new ByteArrayInputStream(this.f88482a);
    }
}