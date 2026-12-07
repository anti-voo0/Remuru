package com.google.android.libraries.places.internal;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import javax.security.auth.x500.X500Principal;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbx {
    private final String zza;
    private final int zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private char[] zzg;

    public zzcbx(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.zza = name;
        this.zzb = name.length();
    }

    private final String zzb() {
        int i10;
        int i11;
        int i12;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        while (true) {
            i10 = this.zzc;
            i11 = this.zzb;
            if (i10 >= i11 || this.zzg[i10] != ' ') {
                break;
            }
            this.zzc = i10 + 1;
        }
        if (i10 == i11) {
            return null;
        }
        this.zzd = i10;
        this.zzc = i10 + 1;
        while (true) {
            i12 = this.zzc;
            if (i12 >= i11 || (c14 = this.zzg[i12]) == '=' || c14 == ' ') {
                break;
            }
            this.zzc = i12 + 1;
        }
        if (i12 >= i11) {
            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
        }
        this.zze = i12;
        if (this.zzg[i12] == ' ') {
            while (true) {
                i12 = this.zzc;
                if (i12 >= i11 || (c13 = this.zzg[i12]) == '=' || c13 != ' ') {
                    break;
                }
                this.zzc = i12 + 1;
            }
            if (this.zzg[i12] != '=' || i12 == i11) {
                throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
            }
        }
        this.zzc = i12 + 1;
        while (true) {
            int i13 = this.zzc;
            if (i13 >= i11 || this.zzg[i13] != ' ') {
                break;
            }
            this.zzc = i13 + 1;
        }
        int i14 = this.zze;
        int i15 = this.zzd;
        if (i14 - i15 > 4) {
            char[] cArr = this.zzg;
            if (cArr[i15 + 3] == '.' && (((c10 = cArr[i15]) == 'O' || c10 == 'o') && (((c11 = cArr[i15 + 1]) == 'I' || c11 == 'i') && ((c12 = cArr[i15 + 2]) == 'D' || c12 == 'd')))) {
                i15 += 4;
                this.zzd = i15;
            }
        }
        return new String(this.zzg, i15, i14 - i15);
    }

    private final char zzc() {
        int i10;
        int i11;
        int i12 = this.zzc + 1;
        this.zzc = i12;
        int i13 = this.zzb;
        if (i12 == i13) {
            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
        }
        char c10 = this.zzg[i12];
        if (c10 != ' ' && c10 != '%' && c10 != '\\' && c10 != '_' && c10 != '\"' && c10 != '#') {
            switch (c10) {
                default:
                    switch (c10) {
                        case w.f117752x /* 59 */:
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int iZzd = zzd(i12);
                            this.zzc++;
                            if (iZzd >= 128) {
                                if (iZzd < 192 || iZzd > 247) {
                                    iZzd = 63;
                                } else {
                                    if (iZzd <= 223) {
                                        i10 = iZzd & 31;
                                        i11 = 1;
                                    } else if (iZzd <= 239) {
                                        i10 = iZzd & 15;
                                        i11 = 2;
                                    } else {
                                        i10 = iZzd & 7;
                                        i11 = 3;
                                    }
                                    for (int i14 = 0; i14 < i11; i14++) {
                                        int i15 = this.zzc;
                                        int i16 = i15 + 1;
                                        this.zzc = i16;
                                        if (i16 != i13 && this.zzg[i16] == '\\') {
                                            int i17 = i15 + 2;
                                            this.zzc = i17;
                                            int iZzd2 = zzd(i17);
                                            this.zzc++;
                                            if ((iZzd2 & 192) == 128) {
                                                i10 = (i10 << 6) + (iZzd2 & 63);
                                            }
                                        }
                                        iZzd = 63;
                                    }
                                    iZzd = (char) i10;
                                }
                            }
                            return (char) iZzd;
                    }
                case '*':
                case '+':
                case ',':
                    return c10;
            }
        }
        return c10;
    }

    private final int zzd(int i10) {
        int i11;
        int i12;
        int i13 = i10 + 1;
        if (i13 >= this.zzb) {
            throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
        }
        char[] cArr = this.zzg;
        char c10 = cArr[i10];
        if (c10 >= '0' && c10 <= '9') {
            i11 = c10 - '0';
        } else if (c10 >= 'a' && c10 <= 'f') {
            i11 = c10 - 'W';
        } else {
            if (c10 < 'A' || c10 > 'F') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            i11 = c10 - '7';
        }
        char c11 = cArr[i13];
        if (c11 >= '0' && c11 <= '9') {
            i12 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i12 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            i12 = c11 - '7';
        }
        return (i11 << 4) + i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        r6 = r14.zzd;
        r3 = new java.lang.String(r5, r6, r14.zze - r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0110, code lost:
    
        r14.zze = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zza(String str) {
        String str2;
        char[] cArr;
        char c10;
        int i10;
        char c11;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        String str3 = this.zza;
        this.zzg = str3.toCharArray();
        String strZzb = zzb();
        if (strZzb == null) {
            return null;
        }
        do {
            int i11 = this.zzc;
            int i12 = this.zzb;
            if (i11 == i12) {
                return null;
            }
            char c12 = this.zzg[i11];
            if (c12 == '\"') {
                int i13 = i11 + 1;
                this.zzc = i13;
                this.zzd = i13;
                this.zze = i13;
                while (true) {
                    int i14 = this.zzc;
                    if (i14 == i12) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                    }
                    char[] cArr2 = this.zzg;
                    char c13 = cArr2[i14];
                    if (c13 == '\"') {
                        this.zzc = i14 + 1;
                        while (true) {
                            int i15 = this.zzc;
                            if (i15 >= i12 || this.zzg[i15] != ' ') {
                                break;
                            }
                            this.zzc = i15 + 1;
                        }
                        char[] cArr3 = this.zzg;
                        int i16 = this.zzd;
                        str2 = new String(cArr3, i16, this.zze - i16);
                    } else {
                        if (c13 == '\\') {
                            cArr2[this.zze] = zzc();
                        } else {
                            cArr2[this.zze] = c13;
                        }
                        this.zzc++;
                        this.zze++;
                    }
                }
            } else if (c12 != '#') {
                if (c12 == '+' || c12 == ',' || c12 == ';') {
                    str2 = "";
                } else {
                    this.zzd = i11;
                    this.zze = i11;
                    while (true) {
                        int i17 = this.zzc;
                        if (i17 >= i12) {
                            char[] cArr4 = this.zzg;
                            int i18 = this.zzd;
                            str2 = new String(cArr4, i18, this.zze - i18);
                            break;
                        }
                        char[] cArr5 = this.zzg;
                        char c14 = cArr5[i17];
                        if (c14 == ' ') {
                            int i19 = this.zze;
                            this.zzf = i19;
                            this.zzc = i17 + 1;
                            this.zze = i19 + 1;
                            cArr5[i19] = StringUtil.SPACE;
                            while (true) {
                                i10 = this.zzc;
                                if (i10 >= i12) {
                                    break;
                                }
                                char[] cArr6 = this.zzg;
                                if (cArr6[i10] != ' ') {
                                    break;
                                }
                                int i20 = this.zze;
                                this.zze = i20 + 1;
                                cArr6[i20] = StringUtil.SPACE;
                                this.zzc = i10 + 1;
                            }
                            if (i10 == i12 || (c11 = this.zzg[i10]) == ',' || c11 == '+' || c11 == ';') {
                                break;
                            }
                        } else {
                            if (c14 == ';') {
                                break;
                            }
                            if (c14 == '\\') {
                                int i21 = this.zze;
                                this.zze = i21 + 1;
                                cArr5[i21] = zzc();
                                this.zzc++;
                            } else {
                                if (c14 == '+' || c14 == ',') {
                                    break;
                                }
                                int i22 = this.zze;
                                this.zze = i22 + 1;
                                cArr5[i22] = c14;
                                this.zzc = i17 + 1;
                            }
                        }
                    }
                    char[] cArr7 = this.zzg;
                    int i23 = this.zzd;
                    str2 = new String(cArr7, i23, this.zzf - i23);
                }
            } else {
                if (i11 + 4 >= i12) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                this.zzd = i11;
                this.zzc = i11 + 1;
                while (true) {
                    int i24 = this.zzc;
                    if (i24 == i12 || (c10 = (cArr = this.zzg)[i24]) == '+' || c10 == ',' || c10 == ';') {
                        break;
                    }
                    int i25 = i24 + 1;
                    if (c10 == ' ') {
                        this.zze = i24;
                        this.zzc = i25;
                        while (true) {
                            int i26 = this.zzc;
                            if (i26 >= i12 || this.zzg[i26] != ' ') {
                                break;
                            }
                            this.zzc = i26 + 1;
                        }
                    } else {
                        if (c10 >= 'A' && c10 <= 'F') {
                            cArr[i24] = (char) (c10 + StringUtil.SPACE);
                        }
                        this.zzc = i25;
                    }
                }
                int i27 = this.zze;
                int i28 = this.zzd;
                int i29 = i27 - i28;
                if (i29 < 5 || (i29 & 1) == 0) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                int i30 = i29 >> 1;
                int i31 = i28 + 1;
                byte[] bArr = new byte[i30];
                int i32 = 0;
                while (i32 < i30) {
                    bArr[i32] = (byte) zzd(i31);
                    i32++;
                    i31 += 2;
                }
                str2 = new String(this.zzg, this.zzd, i29);
            }
            if ("cn".equalsIgnoreCase(strZzb)) {
                return str2;
            }
            int i33 = this.zzc;
            if (i33 >= i12) {
                return null;
            }
            char c15 = this.zzg[i33];
            if (c15 != ',' && c15 != ';' && c15 != '+') {
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
            this.zzc = i33 + 1;
            strZzb = zzb();
        } while (strZzb != null);
        throw new IllegalStateException("Malformed DN: ".concat(str3));
    }
}