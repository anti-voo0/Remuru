package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.core.c2;
import androidx.camera.core.impl.q2;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f5026a = new HashSet(Arrays.asList("A24"));

    private boolean e(@o0 byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255)) + 2;
        }
        return false;
    }

    private int f(@o0 byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    private static boolean g() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f5026a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    static boolean i() {
        return g();
    }

    @o0
    public byte[] h(@o0 c2 c2Var) {
        int iF = 0;
        ByteBuffer buffer = c2Var.w1()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return (e(bArr) || (iF = f(bArr)) != -1) ? Arrays.copyOfRange(bArr, iF, buffer.limit()) : bArr;
    }
}