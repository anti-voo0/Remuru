package com.androidquery.util;

import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: PredefinedBAOS.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends ByteArrayOutputStream {
    public e(int i10) {
        super(i10);
    }

    @Override // java.io.ByteArrayOutputStream
    public byte[] toByteArray() {
        int i10 = ((ByteArrayOutputStream) this).count;
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        return i10 == bArr.length ? bArr : super.toByteArray();
    }
}