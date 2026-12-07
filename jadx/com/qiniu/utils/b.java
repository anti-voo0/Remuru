package com.qiniu.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: Crc32.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static long a(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[65536];
        CRC32 crc32 = new CRC32();
        while (true) {
            int i10 = fileInputStream.read(bArr, 0, 65536);
            if (i10 <= 0) {
                return crc32.getValue();
            }
            crc32.update(bArr, 0, i10);
        }
    }

    public static long b(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public static long c(byte[] bArr, int i10, int i11) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, i10, i11);
        return crc32.getValue();
    }
}