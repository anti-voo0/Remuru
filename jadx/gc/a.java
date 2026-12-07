package gc;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.l;
import qd.m;

/* JADX INFO: compiled from: hostnames.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "e", "(Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Ljava/lang/String;)Z", "input", "", "pos", "limit", "Ljava/net/InetAddress;", "c", "(Ljava/lang/String;II)Ljava/net/InetAddress;", "", "address", "addressOffset", "b", "(Ljava/lang/String;II[BI)Z", "d", "([B)Ljava/lang/String;", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a {
    private static final boolean a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Intrinsics.t(cCharAt, 31) <= 0 || Intrinsics.t(cCharAt, 127) >= 0 || StringsKt.I3(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean b(String str, int i10, int i11, byte[] bArr, int i12) {
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == bArr.length) {
                return false;
            }
            if (i13 != i12) {
                if (str.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char cCharAt = str.charAt(i14);
                if (Intrinsics.t(cCharAt, 48) < 0 || Intrinsics.t(cCharAt, 57) > 0) {
                    break;
                }
                if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i14++;
            }
            if (i14 - i10 == 0) {
                return false;
            }
            bArr[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r11 == 16) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        if (r12 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        r0 = r11 - r12;
        java.lang.System.arraycopy(r8, r12, r8, 16 - r0, r0);
        java.util.Arrays.fill(r8, r12, (16 - r11) + r12, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        return java.net.InetAddress.getByAddress(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final InetAddress c(String str, int i10, int i11) {
        String str2;
        int i12;
        byte[] bArr = new byte[16];
        int i13 = i10;
        int i14 = 0;
        int i15 = -1;
        int i16 = -1;
        while (true) {
            if (i13 < i11) {
                if (i14 != 16) {
                    int i17 = i13 + 2;
                    if (i17 <= i11 && StringsKt.I2(str, "::", i13, false, 4, null)) {
                        if (i15 == -1) {
                            i14 += 2;
                            if (i17 != i11) {
                                str2 = str;
                                i15 = i14;
                                i16 = i17;
                                int i18 = 0;
                                i13 = i16;
                                while (i13 < i11) {
                                }
                                i12 = i13 - i16;
                                if (i12 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i15 = i14;
                            break;
                        }
                        return null;
                    }
                    if (i14 != 0) {
                        if (StringsKt.I2(str, ":", i13, false, 4, null)) {
                            i13++;
                        } else {
                            if (!StringsKt.I2(str, ".", i13, false, 4, null) || !b(str, i16, i11, bArr, i14 - 2)) {
                                return null;
                            }
                            i14 += 2;
                        }
                    }
                    str2 = str;
                    i16 = i13;
                    int i182 = 0;
                    i13 = i16;
                    while (i13 < i11) {
                        int iR = f.R(str2.charAt(i13));
                        if (iR == -1) {
                            break;
                        }
                        i182 = (i182 << 4) + iR;
                        i13++;
                    }
                    i12 = i13 - i16;
                    if (i12 == 0 || i12 > 4) {
                        break;
                    }
                    int i19 = i14 + 1;
                    bArr[i14] = (byte) ((i182 >>> 8) & 255);
                    i14 += 2;
                    bArr[i19] = (byte) (i182 & 255);
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        return null;
    }

    private static final String d(byte[] bArr) {
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < bArr.length) {
            int i14 = i12;
            while (i14 < 16 && bArr[i14] == 0 && bArr[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        l lVar = new l();
        while (i11 < bArr.length) {
            if (i11 == i10) {
                lVar.p0(58);
                i11 += i13;
                if (i11 == 16) {
                    lVar.p0(58);
                }
            } else {
                if (i11 > 0) {
                    lVar.p0(58);
                }
                lVar.t0((f.d(bArr[i11], 255) << 8) | (255 & bArr[i11 + 1]));
                i11 += 2;
            }
        }
        return lVar.r2();
    }

    @m
    public static final String e(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        if (StringsKt.n3(str, ":", false, 2, null)) {
            InetAddress inetAddressC = (StringsKt.J2(str, "[", false, 2, null) && StringsKt.b2(str, "]", false, 2, null)) ? c(str, 1, str.length() - 1) : c(str, 0, str.length());
            if (inetAddressC == null) {
                return null;
            }
            byte[] address = inetAddressC.getAddress();
            if (address.length == 16) {
                return d(address);
            }
            if (address.length == 4) {
                return inetAddressC.getHostAddress();
            }
            throw new AssertionError(a0.c.a("Invalid IPv6 address: '", str, '\''));
        }
        try {
            String ascii = IDN.toASCII(str);
            Intrinsics.o(ascii, "toASCII(host)");
            Locale US = Locale.US;
            Intrinsics.o(US, "US");
            String lowerCase = ascii.toLowerCase(US);
            Intrinsics.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase.length() == 0) {
                return null;
            }
            if (a(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}