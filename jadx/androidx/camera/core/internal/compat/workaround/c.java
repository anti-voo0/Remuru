package androidx.camera.core.internal.compat.workaround;

import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;

/* JADX INFO: compiled from: InvalidJpegDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LargeJpegImageQuirk f5034a = (LargeJpegImageQuirk) androidx.camera.core.internal.compat.quirk.b.b(LargeJpegImageQuirk.class);

    @m1
    public static int a(@o0 byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            int i11 = i10 + 2;
            int i12 = ((bArr[i11] & 255) << 8) | (bArr[i10 + 3] & 255);
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                while (true) {
                    int i13 = i11 + 2;
                    if (i13 > bArr.length) {
                        return -1;
                    }
                    if (bArr[i11] == -1 && bArr[i11 + 1] == -39) {
                        return i13;
                    }
                    i11++;
                }
            } else {
                i10 += i12 + 2;
            }
        }
        return -1;
    }

    public int b(@o0 byte[] bArr) {
        LargeJpegImageQuirk largeJpegImageQuirk = this.f5034a;
        if (largeJpegImageQuirk == null || !largeJpegImageQuirk.i(bArr)) {
            return bArr.length;
        }
        int iA = a(bArr);
        return iA != -1 ? iA : bArr.length;
    }
}