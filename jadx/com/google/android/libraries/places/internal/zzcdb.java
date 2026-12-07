package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcdb {
    String zza;
    String zzb;
    int zzc = -1;

    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
    
        if ((r12 - r10) == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        r3[r7] = (byte) r14;
        r11 = r17;
        r7 = r7 + 1;
        r10 = r12;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00dd, code lost:
    
        if (r8 == 16) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00df, code lost:
    
        if (r9 != (-1)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e1, code lost:
    
        return r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e2, code lost:
    
        r0 = r8 - r9;
        java.lang.System.arraycopy(r3, r9, r3, 16 - r0, r0);
        java.util.Arrays.fill(r3, r9, (16 - r8) + r9, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f3, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f9, code lost:
    
        throw new java.lang.AssertionError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InetAddress zzf(String str, int i10, int i11) {
        InetAddress inetAddress;
        InetAddress inetAddress2;
        byte[] bArr = new byte[16];
        int i12 = 0;
        int i13 = 1;
        int i14 = -1;
        int i15 = -1;
        int i16 = 0;
        while (true) {
            InetAddress inetAddress3 = null;
            if (i13 >= i11) {
                break;
            }
            if (i16 == 16) {
                return null;
            }
            int i17 = i13 + 2;
            if (i17 > i11 || !str.regionMatches(i13, "::", i12, 2)) {
                if (i16 == 0) {
                    inetAddress = null;
                    i15 = i13;
                } else if (str.regionMatches(i13, ":", i12, 1)) {
                    i15 = i13 + 1;
                    inetAddress = null;
                } else {
                    if (!str.regionMatches(i13, ".", i12, 1)) {
                        return null;
                    }
                    int i18 = i16 - 2;
                    int i19 = i18;
                    while (i15 < i11) {
                        if (i19 != 16) {
                            if (i19 != i18) {
                                if (str.charAt(i15) == '.') {
                                    i15++;
                                }
                            }
                            int iA = i12;
                            int i20 = i15;
                            while (true) {
                                if (i20 >= i11) {
                                    inetAddress2 = inetAddress3;
                                    break;
                                }
                                char cCharAt = str.charAt(i20);
                                inetAddress2 = inetAddress3;
                                if (cCharAt < '0' || cCharAt > '9') {
                                    break;
                                }
                                if (iA == 0) {
                                    if (i15 != i20) {
                                        return inetAddress2;
                                    }
                                    iA = i12;
                                }
                                iA = androidx.compose.runtime.composer.gapbuffer.b.a(iA, 10, cCharAt, -48);
                                if (iA > 255) {
                                    return inetAddress2;
                                }
                                i20++;
                                inetAddress3 = inetAddress2;
                                i12 = 0;
                            }
                        }
                        return inetAddress3;
                    }
                    InetAddress inetAddress4 = inetAddress3;
                    if (i19 != i16 + 2) {
                        return inetAddress4;
                    }
                    i16 += 2;
                }
            } else {
                if (i14 != -1) {
                    return null;
                }
                i16 += 2;
                if (i17 == i11) {
                    i14 = i16;
                    break;
                }
                i14 = i16;
                inetAddress = null;
                i15 = i17;
            }
            i13 = i15;
            int i21 = 0;
            while (i13 < i11) {
                int iZzd = zzcdc.zzd(str.charAt(i13));
                if (iZzd == -1) {
                    break;
                }
                i13++;
                i21 = (i21 << 4) + iZzd;
            }
            int i22 = i13 - i15;
            if (i22 == 0 || i22 > 4) {
                break;
            }
            int i23 = i16 + 1;
            bArr[i16] = (byte) ((i21 >>> 8) & 255);
            i16 += 2;
            bArr[i23] = (byte) (i21 & 255);
            i12 = 0;
        }
        return inetAddress;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.zza);
        sb2.append("://");
        if (this.zzb.indexOf(58) != -1) {
            sb2.append('[');
            sb2.append(this.zzb);
            sb2.append(']');
        } else {
            sb2.append(this.zzb);
        }
        int iZzd = zzd();
        if (iZzd != zzcdc.zzc(this.zza)) {
            sb2.append(':');
            sb2.append(iZzd);
        }
        return sb2.toString();
    }

    public final zzcdb zza(String str) {
        this.zza = "https";
        return this;
    }

    public final zzcdb zzb(String str) {
        int i10;
        String strSubstring;
        if (str == null) {
            throw new IllegalArgumentException("host == null");
        }
        int i11 = 0;
        int iCharCount = 0;
        while (true) {
            int length = str.length();
            i10 = -1;
            if (iCharCount >= length) {
                strSubstring = str.substring(0, length);
                break;
            }
            if (str.charAt(iCharCount) != '%') {
                iCharCount++;
            } else {
                zzceu zzceuVar = new zzceu();
                zzceuVar.zzw(str, 0, iCharCount);
                while (iCharCount < length) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt != 37) {
                        zzceuVar.zzx(iCodePointAt);
                    } else {
                        int i12 = iCharCount + 2;
                        if (i12 < length) {
                            int iZzd = zzcdc.zzd(str.charAt(iCharCount + 1));
                            int iZzd2 = zzcdc.zzd(str.charAt(i12));
                            if (iZzd != -1 && iZzd2 != -1) {
                                zzceuVar.zzA((iZzd << 4) + iZzd2);
                                iCharCount = i12;
                                iCodePointAt = 37;
                            }
                        }
                        iCodePointAt = 37;
                        zzceuVar.zzx(iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = zzceuVar.zzo();
            }
        }
        String strZzo = null;
        if (strSubstring.startsWith("[") && strSubstring.endsWith("]")) {
            InetAddress inetAddressZzf = zzf(strSubstring, 1, strSubstring.length() - 1);
            if (inetAddressZzf != null) {
                byte[] address = inetAddressZzf.getAddress();
                if (address.length != 16) {
                    throw new AssertionError();
                }
                int i13 = 0;
                int i14 = 0;
                while (i13 < address.length) {
                    int i15 = i13;
                    while (i15 < 16 && address[i15] == 0 && address[i15 + 1] == 0) {
                        i15 += 2;
                    }
                    int i16 = i15 - i13;
                    int i17 = i16 > i14 ? i16 : i14;
                    if (i16 > i14) {
                        i10 = i13;
                    }
                    i13 = i15 + 2;
                    i14 = i17;
                }
                zzceu zzceuVar2 = new zzceu();
                while (i11 < address.length) {
                    if (i11 == i10) {
                        zzceuVar2.zzA(58);
                        i11 += i14;
                        if (i11 == 16) {
                            zzceuVar2.zzA(58);
                        }
                    } else {
                        if (i11 > 0) {
                            zzceuVar2.zzA(58);
                        }
                        zzceuVar2.zzD(((address[i11] & 255) << 8) | (address[i11 + 1] & 255));
                        i11 += 2;
                    }
                }
                strZzo = zzceuVar2.zzo();
            }
        } else {
            try {
                String lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (true) {
                        if (i11 >= lowerCase.length()) {
                            strZzo = lowerCase;
                            break;
                        }
                        char cCharAt = lowerCase.charAt(i11);
                        if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                            break;
                        }
                        i11++;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (strZzo == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        this.zzb = strZzo;
        return this;
    }

    public final zzcdb zzc(int i10) {
        if (i10 <= 0 || i10 > 65535) {
            throw new IllegalArgumentException(q1.a(new StringBuilder(String.valueOf(i10).length() + 17), "unexpected port: ", i10));
        }
        this.zzc = i10;
        return this;
    }

    final int zzd() {
        int i10 = this.zzc;
        return i10 != -1 ? i10 : zzcdc.zzc(this.zza);
    }

    public final zzcdc zze() {
        if (this.zza == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (this.zzb != null) {
            return new zzcdc(this, null);
        }
        throw new IllegalStateException("host == null");
    }
}