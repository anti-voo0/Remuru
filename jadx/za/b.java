package za;

import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import qd.m;

/* JADX INFO: compiled from: StringExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "", "a", "(Ljava/lang/String;)[B", "NetworkModule_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    @m
    public static final byte[] a(@m String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        int i10 = 0;
        int iC = ProgressionUtilKt.c(0, str.length() - 1, 2);
        if (iC >= 0) {
            while (true) {
                bArr[i10 / 2] = (byte) ((Character.digit(str.charAt(i10), 16) << 4) + Character.digit(str.charAt(i10 + 1), 16));
                if (i10 == iC) {
                    break;
                }
                i10 += 2;
            }
        }
        return bArr;
    }
}