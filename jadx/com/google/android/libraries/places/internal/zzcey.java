package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzcey implements Serializable, Comparable {

    @l
    @JvmField
    public static final zzcey zza = new zzcey(new byte[0]);

    @l
    private final byte[] zzb;
    private transient int zzc;

    @m
    private transient String zzd;

    public zzcey(@l byte[] data) {
        Intrinsics.p(data, "data");
        this.zzb = data;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzcey other = (zzcey) obj;
        Intrinsics.p(other, "other");
        int iZzj = zzj();
        int iZzj2 = other.zzj();
        int iMin = Math.min(iZzj, iZzj2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iZzi = zzi(i10) & 255;
            int iZzi2 = other.zzi(i10) & 255;
            if (iZzi != iZzi2) {
                return iZzi >= iZzi2 ? 1 : -1;
            }
        }
        if (iZzj == iZzj2) {
            return 0;
        }
        return iZzj >= iZzj2 ? 1 : -1;
    }

    public boolean equals(@m Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcey) {
            zzcey zzceyVar = (zzcey) obj;
            int iZzj = zzceyVar.zzj();
            byte[] bArr = this.zzb;
            int length = bArr.length;
            return iZzj == length && zzceyVar.zzo(0, bArr, 0, length);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.zzc;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.zzb);
        this.zzc = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        r6 = -1;
     */
    @l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i10;
        byte[] bArr = this.zzb;
        int length = bArr.length;
        if (length == 0) {
            return "[size=0]";
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        loop0: while (true) {
            if (i11 >= length) {
                break;
            }
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                i10 = i12 + 1;
                if (i12 == 64) {
                    break;
                }
                if (b10 != 10 && b10 != 13 && (b10 < 32 || b10 >= 127)) {
                    break;
                }
                i13++;
                i11++;
                while (i11 < length) {
                    byte b11 = bArr[i11];
                    if (b11 < 0) {
                        break;
                    }
                    i11++;
                    int i14 = i10 + 1;
                    if (i10 != 64) {
                        if (b11 != 10 && b11 != 13 && (b11 < 32 || b11 >= 127)) {
                            break loop0;
                        }
                        i13++;
                        i10 = i14;
                    } else {
                        break loop0;
                    }
                }
                Unit unit = Unit.f107790a;
                i12 = i10;
            } else if ((b10 >> 5) == -2) {
                int i15 = i11 + 1;
                if (length > i15) {
                    byte b12 = bArr[i15];
                    if ((b12 & 192) == 128) {
                        int i16 = (b10 << 6) ^ (b12 ^ 3968);
                        if (i16 >= 128) {
                            i10 = i12 + 1;
                            if (i12 != 64) {
                                if (i16 < 160 || i16 == 65533) {
                                    break;
                                }
                                i11 += 2;
                                i13 += i16 < 65536 ? 1 : 2;
                                Unit unit2 = Unit.f107790a;
                                i12 = i10;
                            } else {
                                break;
                            }
                        } else if (i12 != 64) {
                            break;
                        }
                    } else if (i12 != 64) {
                        break;
                    }
                } else if (i12 != 64) {
                    break;
                }
            } else if ((b10 >> 4) == -2) {
                int i17 = i11 + 2;
                if (length > i17) {
                    byte b13 = bArr[i11 + 1];
                    if ((b13 & 192) == 128) {
                        byte b14 = bArr[i17];
                        if ((b14 & 192) == 128) {
                            int i18 = ((b14 ^ (-123008)) ^ (b13 << 6)) ^ (b10 << com.google.common.base.c.f81823n);
                            if (i18 < 2048) {
                                if (i12 != 64) {
                                    break;
                                }
                            } else if (i18 < 55296 || i18 >= 57344) {
                                i10 = i12 + 1;
                                if (i12 == 64) {
                                    break;
                                }
                                if (i18 == 65533) {
                                    break;
                                }
                                i11 += 3;
                                i13 += i18 < 65536 ? 1 : 2;
                                Unit unit3 = Unit.f107790a;
                                i12 = i10;
                            } else if (i12 != 64) {
                                break;
                            }
                        } else if (i12 != 64) {
                            break;
                        }
                    } else if (i12 != 64) {
                        break;
                    }
                } else if (i12 != 64) {
                    break;
                }
            } else if ((b10 >> 3) == -2) {
                int i19 = i11 + 3;
                if (length > i19) {
                    byte b15 = bArr[i11 + 1];
                    if ((b15 & 192) == 128) {
                        byte b16 = bArr[i11 + 2];
                        if ((b16 & 192) == 128) {
                            byte b17 = bArr[i19];
                            if ((b17 & 192) == 128) {
                                int i20 = (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << com.google.common.base.c.f81823n)) ^ (b10 << com.google.common.base.c.f81830u);
                                if (i20 > 1114111) {
                                    if (i12 != 64) {
                                        break;
                                    }
                                } else if (i20 < 55296 || i20 >= 57344) {
                                    if (i20 >= 65536) {
                                        i10 = i12 + 1;
                                        if (i12 == 64) {
                                            break;
                                        }
                                        i13 += 2;
                                        Unit unit4 = Unit.f107790a;
                                        i11 += 4;
                                        i12 = i10;
                                    } else if (i12 != 64) {
                                        break;
                                    }
                                } else if (i12 != 64) {
                                    break;
                                }
                            } else if (i12 != 64) {
                                break;
                            }
                        } else if (i12 != 64) {
                            break;
                        }
                    } else if (i12 != 64) {
                        break;
                    }
                } else if (i12 != 64) {
                    break;
                }
            } else if (i12 != 64) {
                break;
            }
        }
        if (i13 != -1) {
            String strZze = zze();
            String strSubstring = strZze.substring(0, i13);
            Intrinsics.o(strSubstring, "substring(...)");
            String strZ2 = StringsKt.z2(StringsKt.z2(StringsKt.z2(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (i13 >= strZze.length()) {
                return v0.a(new StringBuilder(strZ2.length() + 7), "[text=", strZ2, "]");
            }
            int length2 = bArr.length;
            StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(strZ2, String.valueOf(length2).length() + 12, 2));
            sb2.append("[size=");
            sb2.append(length2);
            sb2.append(" text=");
            sb2.append(strZ2);
            sb2.append("…]");
            return sb2.toString();
        }
        int length3 = bArr.length;
        if (length3 <= 64) {
            String strZzg = zzg();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strZzg).length() + 6);
            sb3.append("[hex=");
            sb3.append(strZzg);
            sb3.append("]");
            return sb3.toString();
        }
        String strZzg2 = new zzcey(ArraysKt.f1(bArr, 0, 64)).zzg();
        StringBuilder sb4 = new StringBuilder(androidx.media3.ui.a.a(String.valueOf(strZzg2), String.valueOf(length3).length() + 11, 2));
        sb4.append("[size=");
        sb4.append(length3);
        sb4.append(" hex=");
        sb4.append(strZzg2);
        sb4.append("…]");
        return sb4.toString();
    }

    @l
    public final byte[] zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzc;
    }

    public final void zzc(int i10) {
        this.zzc = i10;
    }

    public final void zzd(@m String str) {
        this.zzd = str;
    }

    @l
    public final String zze() {
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        String strZza = zzcfn.zza(zzl());
        this.zzd = strZza;
        return strZza;
    }

    @l
    public final String zzf() {
        return zzcep.zza(this.zzb, null, 1, null);
    }

    @l
    public String zzg() {
        byte[] bArr = this.zzb;
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i10 = 0;
        for (byte b10 : bArr) {
            cArr[i10] = zzcfp.zza()[(b10 >> 4) & 15];
            cArr[i10 + 1] = zzcfp.zza()[b10 & com.google.common.base.c.f81826q];
            i10 += 2;
        }
        return StringsKt.L1(cArr);
    }

    @l
    public zzcey zzh() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.zzb;
            int length = bArr.length;
            if (i10 >= length) {
                return this;
            }
            int i11 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, length);
                Intrinsics.o(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                while (i11 < bArrCopyOf.length) {
                    int i12 = i11 + 1;
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                    i11 = i12;
                }
                return new zzcey(bArrCopyOf);
            }
            i10 = i11;
        }
    }

    public byte zzi(int i10) {
        return this.zzb[i10];
    }

    public int zzj() {
        return this.zzb.length;
    }

    @l
    public byte[] zzk() {
        byte[] bArr = this.zzb;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @l
    public byte[] zzl() {
        return this.zzb;
    }

    public void zzm(@l zzceu buffer, int i10, int i11) {
        Intrinsics.p(buffer, "buffer");
        buffer.zzz(this.zzb, 0, i11);
    }

    public boolean zzn(int i10, @l zzcey other, int i11, int i12) {
        Intrinsics.p(other, "other");
        return other.zzo(0, this.zzb, 0, i12);
    }

    public boolean zzo(int i10, @l byte[] other, int i11, int i12) {
        Intrinsics.p(other, "other");
        if (i10 < 0) {
            return false;
        }
        byte[] bArr = this.zzb;
        return i10 <= bArr.length - i12 && i11 >= 0 && i11 <= other.length - i12 && zzceq.zzb(bArr, i10, other, i11, i12);
    }

    public final boolean zzp(@l zzcey prefix) {
        Intrinsics.p(prefix, "prefix");
        return zzn(0, prefix, 0, prefix.zzb.length);
    }
}