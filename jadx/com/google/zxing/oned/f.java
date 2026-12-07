package com.google.zxing.oned;

import androidx.camera.camera2.internal.y4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Collection;
import java.util.Collections;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Code39Writer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends s {
    private static void i(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) != 0) {
                i12 = 2;
            }
            iArr[i11] = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String j(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == 0) {
                sb2.append("%U");
            } else if (cCharAt == ' ') {
                sb2.append(cCharAt);
            } else if (cCharAt == '@') {
                sb2.append("%V");
            } else if (cCharAt == '`') {
                sb2.append("%W");
            } else if (cCharAt != '-' && cCharAt != '.') {
                if (cCharAt <= 26) {
                    sb2.append(Typography.f108788c);
                    sb2.append((char) (cCharAt + '@'));
                } else if (cCharAt < ' ') {
                    sb2.append('%');
                    sb2.append((char) (cCharAt + Typography.f108789d));
                } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                    sb2.append('/');
                    sb2.append((char) (cCharAt + StringUtil.SPACE));
                } else if (cCharAt <= '9') {
                    sb2.append(cCharAt);
                } else if (cCharAt <= '?') {
                    sb2.append('%');
                    sb2.append((char) (cCharAt + 11));
                } else if (cCharAt <= 'Z') {
                    sb2.append(cCharAt);
                } else if (cCharAt <= '_') {
                    sb2.append('%');
                    sb2.append((char) (cCharAt - 16));
                } else if (cCharAt <= 'z') {
                    sb2.append('+');
                    sb2.append((char) (cCharAt - ' '));
                } else {
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i10) + "'");
                    }
                    sb2.append('%');
                    sb2.append((char) (cCharAt - '+'));
                }
            }
        }
        return sb2.toString();
    }

    @Override // com.google.zxing.oned.s
    public boolean[] e(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10)) < 0) {
                str = j(str);
                length = str.length();
                if (length > 80) {
                    throw new IllegalArgumentException(y4.a("Requested contents should be less than 80 digits long, but got ", length, " (extended full ASCII mode)"));
                }
            } else {
                i10++;
            }
        }
        int[] iArr = new int[9];
        boolean[] zArr = new boolean[(length * 13) + 25];
        i(org.objectweb.asm.w.I2, iArr);
        int iC = s.c(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iC2 = iC + s.c(zArr, iC, iArr2, false);
        for (int i11 = 0; i11 < length; i11++) {
            i(e.f90867f["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i11))], iArr);
            int iC3 = iC2 + s.c(zArr, iC2, iArr, true);
            iC2 = iC3 + s.c(zArr, iC3, iArr2, false);
        }
        i(org.objectweb.asm.w.I2, iArr);
        s.c(zArr, iC2, iArr, true);
        return zArr;
    }

    @Override // com.google.zxing.oned.s
    protected Collection<com.google.zxing.a> g() {
        return Collections.singleton(com.google.zxing.a.CODE_39);
    }
}