package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.d0;
import org.objectweb.asm.w;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbew<T> implements zzbfh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzbgb.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzbet zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzbfu zzm;
    private final zzbcy zzn;

    private zzbew(int[] iArr, Object[] objArr, int i10, int i11, zzbet zzbetVar, boolean z10, int[] iArr2, int i12, int i13, zzbez zzbezVar, zzbeg zzbegVar, zzbfu zzbfuVar, zzbcy zzbcyVar, zzbeo zzbeoVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzbetVar instanceof zzbdm;
        boolean z11 = false;
        if (zzbcyVar != null && (zzbetVar instanceof zzbdj)) {
            z11 = true;
        }
        this.zzh = z11;
        this.zzj = iArr2;
        this.zzk = i12;
        this.zzl = i13;
        this.zzm = zzbfuVar;
        this.zzn = zzbcyVar;
        this.zzg = zzbetVar;
    }

    private static boolean zzA(int i10) {
        return (i10 & 536870912) != 0;
    }

    private static boolean zzB(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzbdm) {
            return ((zzbdm) obj).zzbn();
        }
        return true;
    }

    private static void zzC(Object obj) {
        if (!zzB(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double zzD(Object obj, long j10) {
        return ((Double) zzbgb.zzn(obj, j10)).doubleValue();
    }

    private static float zzE(Object obj, long j10) {
        return ((Float) zzbgb.zzn(obj, j10)).floatValue();
    }

    private static int zzF(Object obj, long j10) {
        return ((Integer) zzbgb.zzn(obj, j10)).intValue();
    }

    private static long zzG(Object obj, long j10) {
        return ((Long) zzbgb.zzn(obj, j10)).longValue();
    }

    private static boolean zzH(Object obj, long j10) {
        return ((Boolean) zzbgb.zzn(obj, j10)).booleanValue();
    }

    private final boolean zzI(Object obj, Object obj2, int i10) {
        return zzK(obj, i10) == zzK(obj2, i10);
    }

    private final boolean zzJ(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzK(obj, i10) : (i12 & i13) != 0;
    }

    private final boolean zzK(Object obj, int i10) {
        int iZzy = zzy(i10);
        long j10 = iZzy & 1048575;
        if (j10 != 1048575) {
            return (zzbgb.zzd(obj, j10) & (1 << (iZzy >>> 20))) != 0;
        }
        int iZzx = zzx(i10);
        long j11 = iZzx & 1048575;
        switch (zzz(iZzx)) {
            case 0:
                return Double.doubleToRawLongBits(zzbgb.zzl(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzbgb.zzj(obj, j11)) != 0;
            case 2:
                return zzbgb.zzf(obj, j11) != 0;
            case 3:
                return zzbgb.zzf(obj, j11) != 0;
            case 4:
                return zzbgb.zzd(obj, j11) != 0;
            case 5:
                return zzbgb.zzf(obj, j11) != 0;
            case 6:
                return zzbgb.zzd(obj, j11) != 0;
            case 7:
                return zzbgb.zzh(obj, j11);
            case 8:
                Object objZzn = zzbgb.zzn(obj, j11);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzbch) {
                    return !zzbch.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzbgb.zzn(obj, j11) != null;
            case 10:
                return !zzbch.zzb.equals(zzbgb.zzn(obj, j11));
            case 11:
                return zzbgb.zzd(obj, j11) != 0;
            case 12:
                return zzbgb.zzd(obj, j11) != 0;
            case 13:
                return zzbgb.zzd(obj, j11) != 0;
            case 14:
                return zzbgb.zzf(obj, j11) != 0;
            case 15:
                return zzbgb.zzd(obj, j11) != 0;
            case 16:
                return zzbgb.zzf(obj, j11) != 0;
            case 17:
                return zzbgb.zzn(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzL(Object obj, int i10) {
        int iZzy = zzy(i10);
        long j10 = 1048575 & iZzy;
        if (j10 == 1048575) {
            return;
        }
        zzbgb.zze(obj, j10, (1 << (iZzy >>> 20)) | zzbgb.zzd(obj, j10));
    }

    private final boolean zzM(Object obj, int i10, int i11) {
        return zzbgb.zzd(obj, (long) (zzy(i11) & 1048575)) == i10;
    }

    private final void zzN(Object obj, int i10, int i11) {
        zzbgb.zze(obj, zzy(i11) & 1048575, i10);
    }

    private static final void zzO(int i10, Object obj, zzbgh zzbghVar) throws IOException {
        if (obj instanceof String) {
            zzbghVar.zzm(i10, (String) obj);
        } else {
            zzbghVar.zzn(i10, (zzbch) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzbew zzj(Class cls, zzbeq zzbeqVar, zzbez zzbezVar, zzbeg zzbegVar, zzbfu zzbfuVar, zzbcy zzbcyVar, zzbeo zzbeoVar) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str;
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i30;
        int i31;
        int i32;
        Field fieldZzk;
        char cCharAt9;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field fieldZzk2;
        Object obj2;
        Field fieldZzk3;
        int i38;
        char cCharAt10;
        int i39;
        char cCharAt11;
        int i40;
        char cCharAt12;
        int i41;
        char cCharAt13;
        if (!(zzbeqVar instanceof zzbff)) {
            throw null;
        }
        zzbff zzbffVar = (zzbff) zzbeqVar;
        String strZzd = zzbffVar.zzd();
        int length = strZzd.length();
        char c11 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i42 = 1;
            while (true) {
                i10 = i42 + 1;
                if (strZzd.charAt(i42) < 55296) {
                    break;
                }
                i42 = i10;
            }
        } else {
            i10 = 1;
        }
        int i43 = i10 + 1;
        int iCharAt2 = strZzd.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i44 = iCharAt2 & 8191;
            int i45 = 13;
            while (true) {
                i41 = i43 + 1;
                cCharAt13 = strZzd.charAt(i43);
                if (cCharAt13 < 55296) {
                    break;
                }
                i44 |= (cCharAt13 & 8191) << i45;
                i45 += 13;
                i43 = i41;
            }
            iCharAt2 = i44 | (cCharAt13 << i45);
            i43 = i41;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i14 = 0;
            iArr = zza;
            i16 = 0;
        } else {
            int i46 = i43 + 1;
            int iCharAt3 = strZzd.charAt(i43);
            if (iCharAt3 >= 55296) {
                int i47 = iCharAt3 & 8191;
                int i48 = 13;
                while (true) {
                    i24 = i46 + 1;
                    cCharAt8 = strZzd.charAt(i46);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i24;
                }
                iCharAt3 = i47 | (cCharAt8 << i48);
                i46 = i24;
            }
            int i49 = i46 + 1;
            int iCharAt4 = strZzd.charAt(i46);
            if (iCharAt4 >= 55296) {
                int i50 = iCharAt4 & 8191;
                int i51 = 13;
                while (true) {
                    i23 = i49 + 1;
                    cCharAt7 = strZzd.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i23;
                }
                iCharAt4 = i50 | (cCharAt7 << i51);
                i49 = i23;
            }
            int i52 = i49 + 1;
            int iCharAt5 = strZzd.charAt(i49);
            if (iCharAt5 >= 55296) {
                int i53 = iCharAt5 & 8191;
                int i54 = 13;
                while (true) {
                    i22 = i52 + 1;
                    cCharAt6 = strZzd.charAt(i52);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i22;
                }
                iCharAt5 = i53 | (cCharAt6 << i54);
                i52 = i22;
            }
            int i55 = i52 + 1;
            int iCharAt6 = strZzd.charAt(i52);
            if (iCharAt6 >= 55296) {
                int i56 = iCharAt6 & 8191;
                int i57 = 13;
                while (true) {
                    i21 = i55 + 1;
                    cCharAt5 = strZzd.charAt(i55);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i21;
                }
                iCharAt6 = i56 | (cCharAt5 << i57);
                i55 = i21;
            }
            int i58 = i55 + 1;
            iCharAt = strZzd.charAt(i55);
            if (iCharAt >= 55296) {
                int i59 = iCharAt & 8191;
                int i60 = 13;
                while (true) {
                    i20 = i58 + 1;
                    cCharAt4 = strZzd.charAt(i58);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i20;
                }
                iCharAt = i59 | (cCharAt4 << i60);
                i58 = i20;
            }
            int i61 = i58 + 1;
            int iCharAt7 = strZzd.charAt(i58);
            if (iCharAt7 >= 55296) {
                int i62 = iCharAt7 & 8191;
                int i63 = 13;
                while (true) {
                    i19 = i61 + 1;
                    cCharAt3 = strZzd.charAt(i61);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i19;
                }
                iCharAt7 = i62 | (cCharAt3 << i63);
                i61 = i19;
            }
            int i64 = i61 + 1;
            int iCharAt8 = strZzd.charAt(i61);
            if (iCharAt8 >= 55296) {
                int i65 = iCharAt8 & 8191;
                int i66 = 13;
                while (true) {
                    i18 = i64 + 1;
                    cCharAt2 = strZzd.charAt(i64);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i18;
                }
                iCharAt8 = i65 | (cCharAt2 << i66);
                i64 = i18;
            }
            int i67 = i64 + 1;
            int iCharAt9 = strZzd.charAt(i64);
            if (iCharAt9 >= 55296) {
                int i68 = iCharAt9 & 8191;
                int i69 = 13;
                while (true) {
                    i17 = i67 + 1;
                    cCharAt = strZzd.charAt(i67);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i68 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i67 = i17;
                }
                iCharAt9 = i68 | (cCharAt << i69);
                i67 = i17;
            }
            int i70 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i71 = iCharAt7;
            i11 = iCharAt5;
            i12 = i71;
            i13 = iCharAt6;
            i14 = iCharAt9;
            i15 = i70;
            iArr = iArr2;
            i16 = iCharAt3;
            i43 = i67;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzbffVar.zze();
        Class<?> cls2 = zzbffVar.zzb().getClass();
        int i72 = i14 + i12;
        int i73 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i73];
        int i74 = i14;
        int i75 = i72;
        int i76 = 0;
        int i77 = 0;
        while (i43 < length) {
            int i78 = i43 + 1;
            int iCharAt10 = strZzd.charAt(i43);
            if (iCharAt10 >= c11) {
                int i79 = iCharAt10 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i40 = i80 + 1;
                    cCharAt12 = strZzd.charAt(i80);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i79 |= (cCharAt12 & 8191) << i81;
                    i81 += 13;
                    i80 = i40;
                }
                iCharAt10 = i79 | (cCharAt12 << i81);
                i25 = i40;
            } else {
                i25 = i78;
            }
            int i82 = i25 + 1;
            int iCharAt11 = strZzd.charAt(i25);
            if (iCharAt11 >= c11) {
                int i83 = iCharAt11 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i39 = i84 + 1;
                    cCharAt11 = strZzd.charAt(i84);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i83 |= (cCharAt11 & 8191) << i85;
                    i85 += 13;
                    i84 = i39;
                }
                iCharAt11 = i83 | (cCharAt11 << i85);
                i26 = i39;
            } else {
                i26 = i82;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i76] = i77;
                i76++;
            }
            int i86 = iCharAt11 & 255;
            zzbff zzbffVar2 = zzbffVar;
            int i87 = iCharAt11 & 2048;
            if (i86 >= 51) {
                int i88 = i26 + 1;
                int iCharAt12 = strZzd.charAt(i26);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i89 = iCharAt12 & 8191;
                    int i90 = i88;
                    int i91 = 13;
                    while (true) {
                        i38 = i90 + 1;
                        cCharAt10 = strZzd.charAt(i90);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i89 |= (cCharAt10 & 8191) << i91;
                        i91 += 13;
                        i90 = i38;
                        c12 = 55296;
                    }
                    iCharAt12 = i89 | (cCharAt10 << i91);
                    i35 = i38;
                } else {
                    i35 = i88;
                }
                int i92 = i35;
                int i93 = i86 - 51;
                i27 = length;
                if (i93 == 9 || i93 == 17) {
                    i36 = i15 + 1;
                    int i94 = i77 / 3;
                    objArr[i94 + i94 + 1] = objArrZze[i15];
                } else {
                    if (i93 != 12) {
                        i37 = i87;
                    } else if (zzbffVar2.zzc() == 1 || i87 != 0) {
                        i36 = i15 + 1;
                        int i95 = i77 / 3;
                        objArr[i95 + i95 + 1] = objArrZze[i15];
                    } else {
                        i37 = 0;
                    }
                    int i96 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i96];
                    int i97 = i37;
                    if (obj instanceof Field) {
                        fieldZzk2 = zzk(cls2, (String) obj);
                        objArrZze[i96] = fieldZzk2;
                    } else {
                        fieldZzk2 = (Field) obj;
                    }
                    int i98 = i16;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk2);
                    int i99 = i96 + 1;
                    obj2 = objArrZze[i99];
                    i28 = i98;
                    if (obj2 instanceof Field) {
                        fieldZzk3 = zzk(cls2, (String) obj2);
                        objArrZze[i99] = fieldZzk3;
                    } else {
                        fieldZzk3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzk3);
                    str = strZzd;
                    i31 = i97;
                    i26 = i92;
                    i30 = 0;
                    c10 = 55296;
                }
                i15 = i36;
                i37 = i87;
                int i962 = iCharAt12 + iCharAt12;
                obj = objArrZze[i962];
                int i972 = i37;
                if (obj instanceof Field) {
                }
                int i982 = i16;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk2);
                int i992 = i962 + 1;
                obj2 = objArrZze[i992];
                i28 = i982;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzk3);
                str = strZzd;
                i31 = i972;
                i26 = i92;
                i30 = 0;
                c10 = 55296;
            } else {
                i27 = length;
                i28 = i16;
                int i100 = i15 + 1;
                Field fieldZzk4 = zzk(cls2, (String) objArrZze[i15]);
                if (i86 == 9 || i86 == 17) {
                    i29 = i100;
                    int i101 = i77 / 3;
                    objArr[i101 + i101 + 1] = fieldZzk4.getType();
                } else {
                    if (i86 == 27) {
                        i33 = i100;
                        i34 = 1;
                        i15 += 2;
                    } else if (i86 == 49) {
                        i15 += 2;
                        i33 = i100;
                        i34 = 1;
                    } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                        if (zzbffVar2.zzc() == 1 || i87 != 0) {
                            i15 += 2;
                            int i102 = i77 / 3;
                            objArr[i102 + i102 + 1] = objArrZze[i100];
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk4);
                            if ((iCharAt11 & 4096) != 0 || i86 > 17) {
                                c10 = 55296;
                                iObjectFieldOffset2 = 1048575;
                                i30 = 0;
                            } else {
                                int i103 = i26 + 1;
                                int iCharAt13 = str.charAt(i26);
                                if (iCharAt13 >= 55296) {
                                    int i104 = iCharAt13 & 8191;
                                    int i105 = 13;
                                    while (true) {
                                        i32 = i103 + 1;
                                        cCharAt9 = str.charAt(i103);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i104 |= (cCharAt9 & 8191) << i105;
                                        i105 += 13;
                                        i103 = i32;
                                    }
                                    iCharAt13 = i104 | (cCharAt9 << i105);
                                } else {
                                    i32 = i103;
                                }
                                int i106 = (iCharAt13 / 32) + i28 + i28;
                                Object obj3 = objArrZze[i106];
                                if (obj3 instanceof Field) {
                                    fieldZzk = (Field) obj3;
                                } else {
                                    fieldZzk = zzk(cls2, (String) obj3);
                                    objArrZze[i106] = fieldZzk;
                                }
                                i30 = iCharAt13 % 32;
                                i26 = i32;
                                c10 = 55296;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzk);
                            }
                            if (i86 >= 18 && i86 <= 49) {
                                iArr[i75] = iObjectFieldOffset;
                                i75++;
                            }
                            i31 = i87;
                        } else {
                            str = strZzd;
                            i15 = i100;
                            i87 = 0;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk4);
                            if ((iCharAt11 & 4096) != 0) {
                                c10 = 55296;
                                iObjectFieldOffset2 = 1048575;
                                i30 = 0;
                                if (i86 >= 18) {
                                    iArr[i75] = iObjectFieldOffset;
                                    i75++;
                                }
                                i31 = i87;
                            }
                        }
                    } else if (i86 == 50) {
                        int i107 = i15 + 2;
                        int i108 = i74 + 1;
                        iArr[i74] = i77;
                        int i109 = i77 / 3;
                        int i110 = i109 + i109;
                        objArr[i110] = objArrZze[i100];
                        if (i87 != 0) {
                            objArr[i110 + 1] = objArrZze[i107];
                            i15 += 3;
                            str = strZzd;
                            i74 = i108;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        } else {
                            i15 = i107;
                            i74 = i108;
                            i87 = 0;
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        }
                    } else {
                        i29 = i100;
                    }
                    int i111 = i77 / 3;
                    objArr[i111 + i111 + i34] = objArrZze[i33];
                    str = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk4);
                    if ((iCharAt11 & 4096) != 0) {
                    }
                }
                str = strZzd;
                i15 = i29;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzk4);
                if ((iCharAt11 & 4096) != 0) {
                }
            }
            int i112 = i77 + 1;
            iArr3[i77] = iCharAt10;
            int i113 = i77 + 2;
            iArr3[i112] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i31 != 0 ? Integer.MIN_VALUE : 0) | (i86 << 20) | iObjectFieldOffset;
            i77 += 3;
            iArr3[i113] = (i30 << 20) | iObjectFieldOffset2;
            i43 = i26;
            strZzd = str;
            c11 = c10;
            zzbffVar = zzbffVar2;
            length = i27;
            i16 = i28;
        }
        return new zzbew(iArr3, objArr, i11, i13, zzbffVar.zzb(), false, iArr, i14, i72, zzbezVar, zzbegVar, zzbfuVar, zzbcyVar, zzbeoVar);
    }

    private static Field zzk(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            p.a(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(android.support.v4.media.c.a(sb2, " not found. Known fields are ", string), e10);
        }
    }

    private final void zzl(Object obj, Object obj2, int i10) {
        if (zzK(obj2, i10)) {
            int iZzx = zzx(i10) & 1048575;
            Unsafe unsafe = zzb;
            long j10 = iZzx;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.zzc[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            zzbfh zzbfhVarZzn = zzn(i10);
            if (!zzK(obj, i10)) {
                if (zzB(object)) {
                    Object objZza = zzbfhVarZzn.zza();
                    zzbfhVarZzn.zzd(objZza, object);
                    unsafe.putObject(obj, j10, objZza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                zzL(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzB(object2)) {
                Object objZza2 = zzbfhVarZzn.zza();
                zzbfhVarZzn.zzd(objZza2, object2);
                unsafe.putObject(obj, j10, objZza2);
                object2 = objZza2;
            }
            zzbfhVarZzn.zzd(object2, object);
        }
    }

    private final void zzm(Object obj, Object obj2, int i10) {
        int[] iArr = this.zzc;
        int i11 = iArr[i10];
        if (zzM(obj2, i11, i10)) {
            int iZzx = zzx(i10) & 1048575;
            Unsafe unsafe = zzb;
            long j10 = iZzx;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i12 = iArr[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            zzbfh zzbfhVarZzn = zzn(i10);
            if (!zzM(obj, i11, i10)) {
                if (zzB(object)) {
                    Object objZza = zzbfhVarZzn.zza();
                    zzbfhVarZzn.zzd(objZza, object);
                    unsafe.putObject(obj, j10, objZza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                zzN(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzB(object2)) {
                Object objZza2 = zzbfhVarZzn.zza();
                zzbfhVarZzn.zzd(objZza2, object2);
                unsafe.putObject(obj, j10, objZza2);
                object2 = objZza2;
            }
            zzbfhVarZzn.zzd(object2, object);
        }
    }

    private final zzbfh zzn(int i10) {
        Object[] objArr = this.zzd;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzbfh zzbfhVar = (zzbfh) objArr[i12];
        if (zzbfhVar != null) {
            return zzbfhVar;
        }
        zzbfh zzbfhVarZzb = zzbfd.zza().zzb((Class) objArr[i12 + 1]);
        objArr[i12] = zzbfhVarZzb;
        return zzbfhVarZzb;
    }

    private final Object zzo(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final zzbds zzp(int i10) {
        int i11 = i10 / 3;
        return (zzbds) this.zzd[i11 + i11 + 1];
    }

    private final Object zzq(Object obj, int i10) {
        zzbfh zzbfhVarZzn = zzn(i10);
        int iZzx = zzx(i10) & 1048575;
        if (!zzK(obj, i10)) {
            return zzbfhVarZzn.zza();
        }
        Object object = zzb.getObject(obj, iZzx);
        if (zzB(object)) {
            return object;
        }
        Object objZza = zzbfhVarZzn.zza();
        if (object != null) {
            zzbfhVarZzn.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzr(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, zzx(i10) & 1048575, obj2);
        zzL(obj, i10);
    }

    private final Object zzs(Object obj, int i10, int i11) {
        zzbfh zzbfhVarZzn = zzn(i11);
        if (!zzM(obj, i10, i11)) {
            return zzbfhVarZzn.zza();
        }
        Object object = zzb.getObject(obj, zzx(i11) & 1048575);
        if (zzB(object)) {
            return object;
        }
        Object objZza = zzbfhVarZzn.zza();
        if (object != null) {
            zzbfhVarZzn.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzt(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, zzx(i11) & 1048575, obj2);
        zzN(obj, i10, i11);
    }

    private final Object zzu(Object obj, int i10, Object obj2, zzbfu zzbfuVar, Object obj3) {
        int i11 = this.zzc[i10];
        Object objZzn = zzbgb.zzn(obj, zzx(i10) & 1048575);
        if (objZzn == null || zzp(i10) == null) {
            return obj2;
        }
        throw null;
    }

    private static boolean zzv(Object obj, int i10, zzbfh zzbfhVar) {
        return zzbfhVar.zzi(zzbgb.zzn(obj, i10 & 1048575));
    }

    private final void zzw(Object obj, int i10, zzbfg zzbfgVar) throws IOException {
        long j10 = i10 & 1048575;
        if (zzA(i10)) {
            zzbgb.zzo(obj, j10, zzbfgVar.zzn());
        } else if (this.zzi) {
            zzbgb.zzo(obj, j10, zzbfgVar.zzm());
        } else {
            zzbgb.zzo(obj, j10, zzbfgVar.zzs());
        }
    }

    private final int zzx(int i10) {
        return this.zzc[i10 + 1];
    }

    private final int zzy(int i10) {
        return this.zzc[i10 + 2];
    }

    private static int zzz(int i10) {
        return (i10 >>> 20) & 255;
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final Object zza() {
        return ((zzbdm) this.zzg).zzbq();
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzC;
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int iZzx = zzx(i10);
            long j10 = iZzx & 1048575;
            switch (zzz(iZzx)) {
                case 0:
                    if (!zzI(obj, obj2, i10) || Double.doubleToLongBits(zzbgb.zzl(obj, j10)) != Double.doubleToLongBits(zzbgb.zzl(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzI(obj, obj2, i10) || Float.floatToIntBits(zzbgb.zzj(obj, j10)) != Float.floatToIntBits(zzbgb.zzj(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzf(obj, j10) != zzbgb.zzf(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzf(obj, j10) != zzbgb.zzf(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzd(obj, j10) != zzbgb.zzd(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzf(obj, j10) != zzbgb.zzf(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzd(obj, j10) != zzbgb.zzd(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzh(obj, j10) != zzbgb.zzh(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzI(obj, obj2, i10) || !zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzI(obj, obj2, i10) || !zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzI(obj, obj2, i10) || !zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzd(obj, j10) != zzbgb.zzd(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzd(obj, j10) != zzbgb.zzd(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzd(obj, j10) != zzbgb.zzd(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzf(obj, j10) != zzbgb.zzf(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzd(obj, j10) != zzbgb.zzd(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzI(obj, obj2, i10) || zzbgb.zzf(obj, j10) != zzbgb.zzf(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzI(obj, obj2, i10) || !zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzC = zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10));
                    break;
                case 50:
                    zZzC = zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case w.f117752x /* 59 */:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case d0.f117360p /* 68 */:
                    long jZzy = zzy(i10) & 1048575;
                    if (zzbgb.zzd(obj, jZzy) != zzbgb.zzd(obj2, jZzy) || !zzbfj.zzC(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzC) {
                return false;
            }
        }
        if (!((zzbdm) obj).zzc.equals(((zzbdm) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzbdj) obj).zzb.equals(((zzbdj) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final int zzc(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int iZzd;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i13 >= iArr.length) {
                int iHashCode = ((zzbdm) obj).zzc.hashCode() + (i14 * 53);
                return this.zzh ? (iHashCode * 53) + ((zzbdj) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzx = zzx(i13);
            int i15 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i16 = iArr[i13];
            long j10 = i15;
            int iHashCode2 = 37;
            switch (iZzz) {
                case 0:
                    i10 = i14 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzbgb.zzl(obj, j10));
                    byte[] bArr = zzbdx.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i14 = i10 + iZzd;
                    break;
                case 1:
                    i11 = i14 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzbgb.zzj(obj, j10));
                    i14 = iFloatToIntBits + i11;
                    break;
                case 2:
                    i10 = i14 * 53;
                    jDoubleToLongBits = zzbgb.zzf(obj, j10);
                    byte[] bArr2 = zzbdx.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i14 = i10 + iZzd;
                    break;
                case 3:
                    i10 = i14 * 53;
                    jDoubleToLongBits = zzbgb.zzf(obj, j10);
                    byte[] bArr3 = zzbdx.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i14 = i10 + iZzd;
                    break;
                case 4:
                    i10 = i14 * 53;
                    iZzd = zzbgb.zzd(obj, j10);
                    i14 = i10 + iZzd;
                    break;
                case 5:
                    i10 = i14 * 53;
                    jDoubleToLongBits = zzbgb.zzf(obj, j10);
                    byte[] bArr4 = zzbdx.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i14 = i10 + iZzd;
                    break;
                case 6:
                    i10 = i14 * 53;
                    iZzd = zzbgb.zzd(obj, j10);
                    i14 = i10 + iZzd;
                    break;
                case 7:
                    i11 = i14 * 53;
                    iFloatToIntBits = zzbdx.zzb(zzbgb.zzh(obj, j10));
                    i14 = iFloatToIntBits + i11;
                    break;
                case 8:
                    i11 = i14 * 53;
                    iFloatToIntBits = ((String) zzbgb.zzn(obj, j10)).hashCode();
                    i14 = iFloatToIntBits + i11;
                    break;
                case 9:
                    i12 = i14 * 53;
                    Object objZzn = zzbgb.zzn(obj, j10);
                    if (objZzn != null) {
                        iHashCode2 = objZzn.hashCode();
                    }
                    i14 = i12 + iHashCode2;
                    break;
                case 10:
                    i11 = i14 * 53;
                    iFloatToIntBits = zzbgb.zzn(obj, j10).hashCode();
                    i14 = iFloatToIntBits + i11;
                    break;
                case 11:
                    i10 = i14 * 53;
                    iZzd = zzbgb.zzd(obj, j10);
                    i14 = i10 + iZzd;
                    break;
                case 12:
                    i10 = i14 * 53;
                    iZzd = zzbgb.zzd(obj, j10);
                    i14 = i10 + iZzd;
                    break;
                case 13:
                    i10 = i14 * 53;
                    iZzd = zzbgb.zzd(obj, j10);
                    i14 = i10 + iZzd;
                    break;
                case 14:
                    i10 = i14 * 53;
                    jDoubleToLongBits = zzbgb.zzf(obj, j10);
                    byte[] bArr5 = zzbdx.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i14 = i10 + iZzd;
                    break;
                case 15:
                    i10 = i14 * 53;
                    iZzd = zzbgb.zzd(obj, j10);
                    i14 = i10 + iZzd;
                    break;
                case 16:
                    i10 = i14 * 53;
                    jDoubleToLongBits = zzbgb.zzf(obj, j10);
                    byte[] bArr6 = zzbdx.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i14 = i10 + iZzd;
                    break;
                case 17:
                    i12 = i14 * 53;
                    Object objZzn2 = zzbgb.zzn(obj, j10);
                    if (objZzn2 != null) {
                        iHashCode2 = objZzn2.hashCode();
                    }
                    i14 = i12 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i11 = i14 * 53;
                    iFloatToIntBits = zzbgb.zzn(obj, j10).hashCode();
                    i14 = iFloatToIntBits + i11;
                    break;
                case 50:
                    i11 = i14 * 53;
                    iFloatToIntBits = zzbgb.zzn(obj, j10).hashCode();
                    i14 = iFloatToIntBits + i11;
                    break;
                case 51:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzD(obj, j10));
                        byte[] bArr7 = zzbdx.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i14 = i10 + iZzd;
                    }
                    break;
                case 52:
                    if (zzM(obj, i16, i13)) {
                        i11 = i14 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzE(obj, j10));
                        i14 = iFloatToIntBits + i11;
                    }
                    break;
                case 53:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        jDoubleToLongBits = zzG(obj, j10);
                        byte[] bArr8 = zzbdx.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i14 = i10 + iZzd;
                    }
                    break;
                case 54:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        jDoubleToLongBits = zzG(obj, j10);
                        byte[] bArr9 = zzbdx.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i14 = i10 + iZzd;
                    }
                    break;
                case 55:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        iZzd = zzF(obj, j10);
                        i14 = i10 + iZzd;
                    }
                    break;
                case 56:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        jDoubleToLongBits = zzG(obj, j10);
                        byte[] bArr10 = zzbdx.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i14 = i10 + iZzd;
                    }
                    break;
                case 57:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        iZzd = zzF(obj, j10);
                        i14 = i10 + iZzd;
                    }
                    break;
                case 58:
                    if (zzM(obj, i16, i13)) {
                        i11 = i14 * 53;
                        iFloatToIntBits = zzbdx.zzb(zzH(obj, j10));
                        i14 = iFloatToIntBits + i11;
                    }
                    break;
                case w.f117752x /* 59 */:
                    if (zzM(obj, i16, i13)) {
                        i11 = i14 * 53;
                        iFloatToIntBits = ((String) zzbgb.zzn(obj, j10)).hashCode();
                        i14 = iFloatToIntBits + i11;
                    }
                    break;
                case 60:
                    if (zzM(obj, i16, i13)) {
                        i11 = i14 * 53;
                        iFloatToIntBits = zzbgb.zzn(obj, j10).hashCode();
                        i14 = iFloatToIntBits + i11;
                    }
                    break;
                case 61:
                    if (zzM(obj, i16, i13)) {
                        i11 = i14 * 53;
                        iFloatToIntBits = zzbgb.zzn(obj, j10).hashCode();
                        i14 = iFloatToIntBits + i11;
                    }
                    break;
                case 62:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        iZzd = zzF(obj, j10);
                        i14 = i10 + iZzd;
                    }
                    break;
                case 63:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        iZzd = zzF(obj, j10);
                        i14 = i10 + iZzd;
                    }
                    break;
                case 64:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        iZzd = zzF(obj, j10);
                        i14 = i10 + iZzd;
                    }
                    break;
                case 65:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        jDoubleToLongBits = zzG(obj, j10);
                        byte[] bArr11 = zzbdx.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i14 = i10 + iZzd;
                    }
                    break;
                case 66:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        iZzd = zzF(obj, j10);
                        i14 = i10 + iZzd;
                    }
                    break;
                case 67:
                    if (zzM(obj, i16, i13)) {
                        i10 = i14 * 53;
                        jDoubleToLongBits = zzG(obj, j10);
                        byte[] bArr12 = zzbdx.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i14 = i10 + iZzd;
                    }
                    break;
                case d0.f117360p /* 68 */:
                    if (zzM(obj, i16, i13)) {
                        i11 = i14 * 53;
                        iFloatToIntBits = zzbgb.zzn(obj, j10).hashCode();
                        i14 = iFloatToIntBits + i11;
                    }
                    break;
            }
            i13 += 3;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final void zzd(Object obj, Object obj2) {
        zzC(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i10 >= iArr.length) {
                zzbfj.zzE(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzbfj.zzD(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzx = zzx(i10);
            int i11 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iZzz) {
                case 0:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzm(obj, j10, zzbgb.zzl(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 1:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzk(obj, j10, zzbgb.zzj(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 2:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzg(obj, j10, zzbgb.zzf(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 3:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzg(obj, j10, zzbgb.zzf(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 4:
                    if (zzK(obj2, i10)) {
                        zzbgb.zze(obj, j10, zzbgb.zzd(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 5:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzg(obj, j10, zzbgb.zzf(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 6:
                    if (zzK(obj2, i10)) {
                        zzbgb.zze(obj, j10, zzbgb.zzd(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 7:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzi(obj, j10, zzbgb.zzh(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 8:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzo(obj, j10, zzbgb.zzn(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 9:
                    zzl(obj, obj2, i10);
                    break;
                case 10:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzo(obj, j10, zzbgb.zzn(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 11:
                    if (zzK(obj2, i10)) {
                        zzbgb.zze(obj, j10, zzbgb.zzd(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 12:
                    if (zzK(obj2, i10)) {
                        zzbgb.zze(obj, j10, zzbgb.zzd(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 13:
                    if (zzK(obj2, i10)) {
                        zzbgb.zze(obj, j10, zzbgb.zzd(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 14:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzg(obj, j10, zzbgb.zzf(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 15:
                    if (zzK(obj2, i10)) {
                        zzbgb.zze(obj, j10, zzbgb.zzd(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 16:
                    if (zzK(obj2, i10)) {
                        zzbgb.zzg(obj, j10, zzbgb.zzf(obj2, j10));
                        zzL(obj, i10);
                    }
                    break;
                case 17:
                    zzl(obj, obj2, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzbdw zzbdwVarZzg = (zzbdw) zzbgb.zzn(obj, j10);
                    zzbdw zzbdwVar = (zzbdw) zzbgb.zzn(obj2, j10);
                    int size = zzbdwVarZzg.size();
                    int size2 = zzbdwVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzbdwVarZzg.zza()) {
                            zzbdwVarZzg = zzbdwVarZzg.zzg(size2 + size);
                        }
                        zzbdwVarZzg.addAll(zzbdwVar);
                    }
                    if (size > 0) {
                        zzbdwVar = zzbdwVarZzg;
                    }
                    zzbgb.zzo(obj, j10, zzbdwVar);
                    break;
                case 50:
                    int i13 = zzbfj.zza;
                    zzbgb.zzo(obj, j10, zzbeo.zza(zzbgb.zzn(obj, j10), zzbgb.zzn(obj2, j10)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case w.f117752x /* 59 */:
                    if (zzM(obj2, i12, i10)) {
                        zzbgb.zzo(obj, j10, zzbgb.zzn(obj2, j10));
                        zzN(obj, i12, i10);
                    }
                    break;
                case 60:
                    zzm(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i12, i10)) {
                        zzbgb.zzo(obj, j10, zzbgb.zzn(obj2, j10));
                        zzN(obj, i12, i10);
                    }
                    break;
                case d0.f117360p /* 68 */:
                    zzm(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04df  */
    @Override // com.google.android.libraries.places.internal.zzbfh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zze(Object obj) {
        int i10;
        int iZzy;
        int iZzz;
        int iZzy2;
        int iZzc;
        int iZzy3;
        int iZzz2;
        int size;
        int iZzp;
        int iZzy4;
        int iZzy5;
        int iZzy6;
        int iZzy7;
        int iZzx;
        int iZzy8;
        int iZzy9;
        int iZzA;
        int iZzy10;
        int iZzz3;
        zzbew<T> zzbewVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int iA = 0;
        int i14 = 1048575;
        while (true) {
            int[] iArr = zzbewVar.zzc;
            if (i12 >= iArr.length) {
                int iZzi = ((zzbdm) obj).zzc.zzi() + iA;
                if (!zzbewVar.zzh) {
                    return iZzi;
                }
                zzbfo zzbfoVar = ((zzbdj) obj).zzb.zza;
                int iZzc2 = zzbfoVar.zzc();
                int iZzj = 0;
                for (int i15 = 0; i15 < iZzc2; i15++) {
                    Map.Entry entryZzd = zzbfoVar.zzd(i15);
                    iZzj += zzbdc.zzj((zzbdb) ((zzbfl) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zzbfoVar.zze()) {
                    iZzj += zzbdc.zzj((zzbdb) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzj;
            }
            int iZzx2 = zzbewVar.zzx(i12);
            int iZzz4 = zzz(iZzx2);
            int i16 = iArr[i12];
            int i17 = iArr[i12 + 2];
            int i18 = i17 & i11;
            if (iZzz4 <= 17) {
                if (i18 != i14) {
                    i13 = i18 == i11 ? 0 : unsafe.getInt(obj2, i18);
                    i14 = i18;
                }
                i10 = 1 << (i17 >>> 20);
            } else {
                i10 = 0;
            }
            int i19 = iZzx2 & i11;
            if (iZzz4 >= zzbdd.zzJ.zza()) {
                zzbdd.zzW.zza();
            }
            long j10 = i19;
            switch (iZzz4) {
                case 0:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 8, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 1:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 4, iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 2:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        long j11 = unsafe.getLong(obj2, j10);
                        iZzy = zzbcq.zzy(i16 << 3);
                        iZzz = zzbcq.zzz(j11);
                        iA += iZzz + iZzy;
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 3:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        long j12 = unsafe.getLong(obj2, j10);
                        iZzy = zzbcq.zzy(i16 << 3);
                        iZzz = zzbcq.zzz(j12);
                        iA += iZzz + iZzy;
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 4:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        long j13 = unsafe.getInt(obj2, j10);
                        iZzy = zzbcq.zzy(i16 << 3);
                        iZzz = zzbcq.zzz(j13);
                        iA += iZzz + iZzy;
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 5:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 8, iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 6:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 4, iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 7:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 1, iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 8:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        int i20 = i16 << 3;
                        Object object = unsafe.getObject(obj2, j10);
                        if (object instanceof zzbch) {
                            iZzy2 = zzbcq.zzy(i20);
                            iZzc = ((zzbch) object).zzc();
                            iZzy3 = zzbcq.zzy(iZzc);
                            iA += iZzy3 + iZzc + iZzy2;
                        } else {
                            iZzy = zzbcq.zzy(i20);
                            iZzz = zzbcq.zzA((String) object);
                            iA += iZzz + iZzy;
                        }
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 9:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iZzz2 = zzbfj.zzz(i16, unsafe.getObject(obj2, j10), zzbewVar.zzn(i12));
                        iA += iZzz2;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 10:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        zzbch zzbchVar = (zzbch) unsafe.getObject(obj2, j10);
                        iZzy2 = zzbcq.zzy(i16 << 3);
                        iZzc = zzbchVar.zzc();
                        iZzy3 = zzbcq.zzy(iZzc);
                        iA += iZzy3 + iZzc + iZzy2;
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 11:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(unsafe.getInt(obj2, j10), zzbcq.zzy(i16 << 3), iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 12:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        long j14 = unsafe.getInt(obj2, j10);
                        iZzy = zzbcq.zzy(i16 << 3);
                        iZzz = zzbcq.zzz(j14);
                        iA += iZzz + iZzy;
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 13:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 4, iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 14:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iA = a.a(i16 << 3, 8, iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 15:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        int i21 = unsafe.getInt(obj2, j10);
                        iA = a.a((i21 >> 31) ^ (i21 + i21), zzbcq.zzy(i16 << 3), iA);
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 16:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        long j15 = unsafe.getLong(obj2, j10);
                        iZzy = zzbcq.zzy(i16 << 3);
                        iZzz = zzbcq.zzz((j15 >> 63) ^ (j15 + j15));
                        iA += iZzz + iZzy;
                    }
                    zzbewVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 17:
                    if (zzbewVar.zzJ(obj2, i12, i14, i13, i10)) {
                        iZzz2 = zzbfj.zzA(i16, (zzbet) unsafe.getObject(obj2, j10), zzbewVar.zzn(i12));
                        iA += iZzz2;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 18:
                    iZzz2 = zzbfj.zzy(i16, (List) unsafe.getObject(obj2, j10), false);
                    iA += iZzz2;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 19:
                    iZzz2 = zzbfj.zzw(i16, (List) unsafe.getObject(obj2, j10), false);
                    iA += iZzz2;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j10);
                    int i22 = zzbfj.zza;
                    iZzy5 = list.size() == 0 ? 0 : (zzbcq.zzy(i16 << 3) * list.size()) + zzbfj.zzo(list);
                    iA += iZzy5;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j10);
                    int i23 = zzbfj.zza;
                    size = list2.size();
                    if (size != 0) {
                        iZzp = zzbfj.zzp(list2);
                        iZzy4 = zzbcq.zzy(i16 << 3);
                        iZzy6 = (iZzy4 * size) + iZzp;
                        iA += iZzy6;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    iZzy6 = 0;
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j10);
                    int i24 = zzbfj.zza;
                    size = list3.size();
                    if (size != 0) {
                        iZzp = zzbfj.zzs(list3);
                        iZzy4 = zzbcq.zzy(i16 << 3);
                        iZzy6 = (iZzy4 * size) + iZzp;
                        iA += iZzy6;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    iZzy6 = 0;
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 23:
                    iZzz2 = zzbfj.zzy(i16, (List) unsafe.getObject(obj2, j10), false);
                    iA += iZzz2;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 24:
                    iZzz2 = zzbfj.zzw(i16, (List) unsafe.getObject(obj2, j10), false);
                    iA += iZzz2;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j10);
                    int i25 = zzbfj.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        iZzy5 = (zzbcq.zzy(i16 << 3) + 1) * size2;
                    }
                    iA += iZzy5;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j10);
                    int i26 = zzbfj.zza;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iZzy6 = 0;
                    } else {
                        iZzy6 = zzbcq.zzy(i16 << 3) * size3;
                        if (list5 instanceof zzbef) {
                            zzbef zzbefVar = (zzbef) list5;
                            for (int i27 = 0; i27 < size3; i27++) {
                                Object objZzc = zzbefVar.zzc();
                                if (objZzc instanceof zzbch) {
                                    int iZzc3 = ((zzbch) objZzc).zzc();
                                    iZzy6 = a.a(iZzc3, iZzc3, iZzy6);
                                } else {
                                    iZzy6 = zzbcq.zzA((String) objZzc) + iZzy6;
                                }
                            }
                        } else {
                            for (int i28 = 0; i28 < size3; i28++) {
                                Object obj3 = list5.get(i28);
                                if (obj3 instanceof zzbch) {
                                    int iZzc4 = ((zzbch) obj3).zzc();
                                    iZzy6 = a.a(iZzc4, iZzc4, iZzy6);
                                } else {
                                    iZzy6 = zzbcq.zzA((String) obj3) + iZzy6;
                                }
                            }
                        }
                    }
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j10);
                    zzbfh zzbfhVarZzn = zzbewVar.zzn(i12);
                    int i29 = zzbfj.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzy7 = 0;
                    } else {
                        iZzy7 = zzbcq.zzy(i16 << 3) * size4;
                        for (int i30 = 0; i30 < size4; i30++) {
                            Object obj4 = list6.get(i30);
                            if (obj4 instanceof zzbee) {
                                int iZzb = ((zzbee) obj4).zzb();
                                iZzy7 = a.a(iZzb, iZzb, iZzy7);
                            } else {
                                int iZzbl = ((zzbbu) obj4).zzbl(zzbfhVarZzn);
                                iZzy7 = a.a(iZzbl, iZzbl, iZzy7);
                            }
                        }
                    }
                    iA += iZzy7;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j10);
                    int i31 = zzbfj.zza;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        iZzy6 = zzbcq.zzy(i16 << 3) * size5;
                        for (int i32 = 0; i32 < list7.size(); i32++) {
                            int iZzc5 = ((zzbch) list7.get(i32)).zzc();
                            iZzy6 = a.a(iZzc5, iZzc5, iZzy6);
                        }
                    }
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j10);
                    int i33 = zzbfj.zza;
                    size = list8.size();
                    if (size != 0) {
                        iZzp = zzbfj.zzt(list8);
                        iZzy4 = zzbcq.zzy(i16 << 3);
                        iZzy6 = (iZzy4 * size) + iZzp;
                        iA += iZzy6;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    iZzy6 = 0;
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j10);
                    int i34 = zzbfj.zza;
                    size = list9.size();
                    if (size != 0) {
                        iZzp = zzbfj.zzr(list9);
                        iZzy4 = zzbcq.zzy(i16 << 3);
                        iZzy6 = (iZzy4 * size) + iZzp;
                        iA += iZzy6;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    iZzy6 = 0;
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 31:
                    iZzz2 = zzbfj.zzw(i16, (List) unsafe.getObject(obj2, j10), false);
                    iA += iZzz2;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 32:
                    iZzz2 = zzbfj.zzy(i16, (List) unsafe.getObject(obj2, j10), false);
                    iA += iZzz2;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j10);
                    int i35 = zzbfj.zza;
                    size = list10.size();
                    if (size != 0) {
                        iZzp = zzbfj.zzu(list10);
                        iZzy4 = zzbcq.zzy(i16 << 3);
                        iZzy6 = (iZzy4 * size) + iZzp;
                        iA += iZzy6;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    iZzy6 = 0;
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j10);
                    int i36 = zzbfj.zza;
                    size = list11.size();
                    if (size != 0) {
                        iZzp = zzbfj.zzq(list11);
                        iZzy4 = zzbcq.zzy(i16 << 3);
                        iZzy6 = (iZzy4 * size) + iZzp;
                        iA += iZzy6;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    iZzy6 = 0;
                    iA += iZzy6;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 35:
                    iZzx = zzbfj.zzx((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 36:
                    iZzx = zzbfj.zzv((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 37:
                    iZzx = zzbfj.zzo((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 38:
                    iZzx = zzbfj.zzp((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 39:
                    iZzx = zzbfj.zzs((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 40:
                    iZzx = zzbfj.zzx((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 41:
                    iZzx = zzbfj.zzv((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j10);
                    int i37 = zzbfj.zza;
                    iZzx = list12.size();
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 43:
                    iZzx = zzbfj.zzt((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 44:
                    iZzx = zzbfj.zzr((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 45:
                    iZzx = zzbfj.zzv((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 46:
                    iZzx = zzbfj.zzx((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 47:
                    iZzx = zzbfj.zzu((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 48:
                    iZzx = zzbfj.zzq((List) unsafe.getObject(obj2, j10));
                    if (iZzx > 0) {
                        iZzy8 = zzbcq.zzy(i16 << 3);
                        iZzy9 = zzbcq.zzy(iZzx);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j10);
                    zzbfh zzbfhVarZzn2 = zzbewVar.zzn(i12);
                    int i38 = zzbfj.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzA = 0;
                    } else {
                        iZzA = 0;
                        for (int i39 = 0; i39 < size6; i39++) {
                            iZzA += zzbfj.zzA(i16, (zzbet) list13.get(i39), zzbfhVarZzn2);
                        }
                    }
                    iA += iZzA;
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 50:
                    zzben zzbenVar = (zzben) unsafe.getObject(obj2, j10);
                    if (zzbenVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzbenVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                case 51:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 8, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 52:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 4, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 53:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        long jZzG = zzG(obj2, j10);
                        iZzy10 = zzbcq.zzy(i16 << 3);
                        iZzz3 = zzbcq.zzz(jZzG);
                        iA += iZzz3 + iZzy10;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 54:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        long jZzG2 = zzG(obj2, j10);
                        iZzy10 = zzbcq.zzy(i16 << 3);
                        iZzz3 = zzbcq.zzz(jZzG2);
                        iA += iZzz3 + iZzy10;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 55:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        long jZzF = zzF(obj2, j10);
                        iZzy10 = zzbcq.zzy(i16 << 3);
                        iZzz3 = zzbcq.zzz(jZzF);
                        iA += iZzz3 + iZzy10;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 56:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 8, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 57:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 4, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 58:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 1, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case w.f117752x /* 59 */:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        int i40 = i16 << 3;
                        Object object2 = unsafe.getObject(obj2, j10);
                        if (object2 instanceof zzbch) {
                            iZzx = zzbcq.zzy(i40);
                            iZzy8 = ((zzbch) object2).zzc();
                            iZzy9 = zzbcq.zzy(iZzy8);
                            iA += iZzy9 + iZzy8 + iZzx;
                            i12 += 3;
                            obj2 = obj;
                            i11 = 1048575;
                        } else {
                            iZzy10 = zzbcq.zzy(i40);
                            iZzz3 = zzbcq.zzA((String) object2);
                            iA += iZzz3 + iZzy10;
                            i12 += 3;
                            obj2 = obj;
                            i11 = 1048575;
                        }
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 60:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iZzz2 = zzbfj.zzz(i16, unsafe.getObject(obj2, j10), zzbewVar.zzn(i12));
                        iA += iZzz2;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 61:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        zzbch zzbchVar2 = (zzbch) unsafe.getObject(obj2, j10);
                        iZzx = zzbcq.zzy(i16 << 3);
                        iZzy8 = zzbchVar2.zzc();
                        iZzy9 = zzbcq.zzy(iZzy8);
                        iA += iZzy9 + iZzy8 + iZzx;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 62:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(zzF(obj2, j10), zzbcq.zzy(i16 << 3), iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 63:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        long jZzF2 = zzF(obj2, j10);
                        iZzy10 = zzbcq.zzy(i16 << 3);
                        iZzz3 = zzbcq.zzz(jZzF2);
                        iA += iZzz3 + iZzy10;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case 64:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 4, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 65:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iA = a.a(i16 << 3, 8, iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 66:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        int iZzF = zzF(obj2, j10);
                        iA = a.a((iZzF >> 31) ^ (iZzF + iZzF), zzbcq.zzy(i16 << 3), iA);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
                case 67:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        long jZzG3 = zzG(obj2, j10);
                        iZzy10 = zzbcq.zzy(i16 << 3);
                        iZzz3 = zzbcq.zzz((jZzG3 >> 63) ^ (jZzG3 + jZzG3));
                        iA += iZzz3 + iZzy10;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                case d0.f117360p /* 68 */:
                    if (zzbewVar.zzM(obj2, i16, i12)) {
                        iZzz2 = zzbfj.zzA(i16, (zzbet) unsafe.getObject(obj2, j10), zzbewVar.zzn(i12));
                        iA += iZzz2;
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i11 = 1048575;
                    }
                    break;
                default:
                    i12 += 3;
                    obj2 = obj;
                    i11 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.libraries.places.internal.zzbfh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(Object obj, zzbgh zzbghVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        boolean z10;
        Map.Entry entry2;
        int i10;
        int i11;
        int i12;
        int i13;
        zzbew<T> zzbewVar = this;
        if (zzbewVar.zzh) {
            zzbdc zzbdcVar = ((zzbdj) obj).zzb;
            if (zzbdcVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzbdcVar.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        }
        int[] iArr = zzbewVar.zzc;
        Unsafe unsafe = zzb;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        while (i16 < iArr.length) {
            int iZzx = zzbewVar.zzx(i16);
            int iZzz = zzz(iZzx);
            int i18 = iArr[i16];
            if (iZzz <= 17) {
                int i19 = iArr[i16 + 2];
                z10 = true;
                int i20 = i19 & i14;
                if (i20 != i15) {
                    i17 = i20 == i14 ? 0 : unsafe.getInt(obj, i20);
                    i15 = i20;
                }
                int i21 = 1 << (i19 >>> 20);
                entry2 = entry;
                i10 = i15;
                i11 = i17;
                i12 = i21;
            } else {
                z10 = true;
                entry2 = entry;
                i10 = i15;
                i11 = i17;
                i12 = 0;
            }
            while (true) {
                if (entry2 != null) {
                    zzbcy zzbcyVar = zzbewVar.zzn;
                    i13 = i14;
                    if (i18 >= 525004180) {
                        zzbcyVar.zzc(zzbghVar, entry2);
                        entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                        i14 = i13;
                    }
                } else {
                    i13 = i14;
                }
            }
            long j10 = iZzx & i13;
            switch (iZzz) {
                case 0:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzf(i18, zzbgb.zzl(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 1:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zze(i18, zzbgb.zzj(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 2:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzc(i18, unsafe.getLong(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 3:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzh(i18, unsafe.getLong(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 4:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzi(i18, unsafe.getInt(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 5:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzj(i18, unsafe.getLong(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 6:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzk(i18, unsafe.getInt(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 7:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzl(i18, zzbgb.zzh(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 8:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzO(i18, unsafe.getObject(obj, j10), zzbghVar);
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 9:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzr(i18, unsafe.getObject(obj, j10), zzbewVar.zzn(i16));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 10:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzn(i18, (zzbch) unsafe.getObject(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 11:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzo(i18, unsafe.getInt(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 12:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzg(i18, unsafe.getInt(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 13:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzb(i18, unsafe.getInt(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 14:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzd(i18, unsafe.getLong(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 15:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzp(i18, unsafe.getInt(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 16:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzq(i18, unsafe.getLong(obj, j10));
                    }
                    zzbewVar = this;
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 17:
                    if (zzbewVar.zzJ(obj, i16, i10, i11, i12)) {
                        zzbghVar.zzs(i18, unsafe.getObject(obj, j10), zzbewVar.zzn(i16));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 18:
                    zzbfj.zza(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 19:
                    zzbfj.zzb(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 20:
                    zzbfj.zzc(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 21:
                    zzbfj.zzd(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 22:
                    zzbfj.zzh(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 23:
                    zzbfj.zzf(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 24:
                    zzbfj.zzk(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 25:
                    zzbfj.zzn(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 26:
                    int i22 = iArr[i16];
                    List list = (List) unsafe.getObject(obj, j10);
                    int i23 = zzbfj.zza;
                    if (list != null && !list.isEmpty()) {
                        zzbghVar.zzF(i22, list);
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 27:
                    int i24 = iArr[i16];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    zzbfh zzbfhVarZzn = zzbewVar.zzn(i16);
                    int i25 = zzbfj.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i26 = 0; i26 < list2.size(); i26++) {
                            ((zzbcr) zzbghVar).zzr(i24, list2.get(i26), zzbfhVarZzn);
                        }
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 28:
                    int i27 = iArr[i16];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i28 = zzbfj.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzbghVar.zzG(i27, list3);
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 29:
                    zzbfj.zzi(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 30:
                    zzbfj.zzm(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 31:
                    zzbfj.zzl(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 32:
                    zzbfj.zzg(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 33:
                    zzbfj.zzj(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 34:
                    zzbfj.zze(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, false);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 35:
                    zzbfj.zza(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 36:
                    zzbfj.zzb(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 37:
                    zzbfj.zzc(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 38:
                    zzbfj.zzd(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 39:
                    zzbfj.zzh(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 40:
                    zzbfj.zzf(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 41:
                    zzbfj.zzk(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 42:
                    zzbfj.zzn(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 43:
                    zzbfj.zzi(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 44:
                    zzbfj.zzm(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 45:
                    zzbfj.zzl(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 46:
                    zzbfj.zzg(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 47:
                    zzbfj.zzj(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 48:
                    zzbfj.zze(iArr[i16], (List) unsafe.getObject(obj, j10), zzbghVar, z10);
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 49:
                    int i29 = iArr[i16];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    zzbfh zzbfhVarZzn2 = zzbewVar.zzn(i16);
                    int i30 = zzbfj.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i31 = 0; i31 < list4.size(); i31++) {
                            ((zzbcr) zzbghVar).zzs(i29, list4.get(i31), zzbfhVarZzn2);
                        }
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        throw null;
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 51:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzf(i18, zzD(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 52:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zze(i18, zzE(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 53:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzc(i18, zzG(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 54:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzh(i18, zzG(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 55:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzi(i18, zzF(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 56:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzj(i18, zzG(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 57:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzk(i18, zzF(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 58:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzl(i18, zzH(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case w.f117752x /* 59 */:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzO(i18, unsafe.getObject(obj, j10), zzbghVar);
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 60:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzr(i18, unsafe.getObject(obj, j10), zzbewVar.zzn(i16));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 61:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzn(i18, (zzbch) unsafe.getObject(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 62:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzo(i18, zzF(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 63:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzg(i18, zzF(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 64:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzb(i18, zzF(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 65:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzd(i18, zzG(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 66:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzp(i18, zzF(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case 67:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzq(i18, zzG(obj, j10));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                case d0.f117360p /* 68 */:
                    if (zzbewVar.zzM(obj, i18, i16)) {
                        zzbghVar.zzs(i18, unsafe.getObject(obj, j10), zzbewVar.zzn(i16));
                    }
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
                default:
                    i16 += 3;
                    i17 = i11;
                    i14 = i13;
                    i15 = i10;
                    entry = entry2;
                    break;
            }
        }
        while (entry != null) {
            zzbewVar.zzn.zzc(zzbghVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((zzbdm) obj).zzc.zzg(zzbghVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x08af A[LOOP:4: B:264:0x08ab->B:266:0x08af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0881 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x088e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ac A[Catch: all -> 0x0089, TryCatch #9 {all -> 0x0089, blocks: (B:35:0x0083, B:39:0x0090, B:41:0x0098, B:42:0x009c, B:75:0x019f, B:83:0x01c4, B:80:0x01ac, B:82:0x01b2, B:44:0x00a2, B:45:0x00ac, B:46:0x00b6, B:47:0x00c0, B:48:0x00ca, B:49:0x00d1, B:50:0x00d2, B:51:0x00dc, B:52:0x00e2, B:54:0x00ea, B:56:0x00ff, B:57:0x010a, B:58:0x010f, B:59:0x011b, B:61:0x0123, B:63:0x0138, B:64:0x0143, B:65:0x0148, B:66:0x0153, B:67:0x0158, B:68:0x0161, B:69:0x016a, B:70:0x0173, B:71:0x017c, B:72:0x0185, B:73:0x018e, B:74:0x0197, B:86:0x01cb, B:87:0x01ce, B:89:0x01d1), top: B:279:0x0083 }] */
    @Override // com.google.android.libraries.places.internal.zzbfh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzg(Object obj, zzbfg zzbfgVar, zzbcx zzbcxVar) throws Throwable {
        Object obj2;
        zzbew<T> zzbewVar;
        Object obj3;
        int i10;
        int iZzb;
        int i11;
        zzbfu zzbfuVar;
        Object obj4;
        Object obj5;
        zzbfu zzbfuVar2;
        Object objValueOf;
        int iOrdinal;
        Object objZze;
        Object obj6;
        zzbfu zzbfuVar3;
        zzbew<T> zzbewVar2 = this;
        zzbcxVar.getClass();
        zzC(obj);
        zzbfu zzbfuVar4 = zzbewVar2.zzm;
        zzbcy zzbcyVar = zzbewVar2.zzn;
        Object objZzh = null;
        zzbdc zzbdcVarZza = null;
        while (true) {
            try {
                iZzb = zzbfgVar.zzb();
            } catch (Throwable th) {
                th = th;
                obj2 = obj;
                zzbewVar = zzbewVar2;
                obj3 = objZzh;
            }
            if (iZzb < zzbewVar2.zze || iZzb > zzbewVar2.zzf) {
                i11 = -1;
                if (i11 >= 0) {
                    obj4 = obj;
                    zzbfuVar2 = zzbfuVar4;
                    obj5 = objZzh;
                    try {
                        int iZzx = zzbewVar2.zzx(i11);
                        try {
                        } catch (zzbdy unused) {
                            zzbewVar = zzbewVar2;
                            obj3 = obj5;
                            zzbfuVar4 = zzbfuVar2;
                            obj2 = obj4;
                        }
                        switch (zzz(iZzx)) {
                            case 0:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzm(obj4, iZzx & 1048575, zzbfgVar.zze());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 1:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzk(obj4, iZzx & 1048575, zzbfgVar.zzf());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 2:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzg(obj4, iZzx & 1048575, zzbfgVar.zzh());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 3:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzg(obj4, iZzx & 1048575, zzbfgVar.zzg());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 4:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zze(obj4, iZzx & 1048575, zzbfgVar.zzi());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 5:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzg(obj4, iZzx & 1048575, zzbfgVar.zzj());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 6:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zze(obj4, iZzx & 1048575, zzbfgVar.zzk());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 7:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzi(obj4, iZzx & 1048575, zzbfgVar.zzl());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 8:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbewVar.zzw(obj4, iZzx, zzbfgVar);
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 9:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbet zzbetVar = (zzbet) zzbewVar.zzq(obj4, i11);
                                zzbfgVar.zzq(zzbetVar, zzbewVar.zzn(i11), zzbcxVar);
                                zzbewVar.zzr(obj4, i11, zzbetVar);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 10:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzo(obj4, iZzx & 1048575, zzbfgVar.zzs());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 11:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zze(obj4, iZzx & 1048575, zzbfgVar.zzt());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 12:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                int iZzu = zzbfgVar.zzu();
                                zzbds zzbdsVarZzp = zzbewVar.zzp(i11);
                                if (zzbdsVarZzp != null && !zzbdsVarZzp.zza(iZzu)) {
                                    objZzh = zzbfj.zzG(obj4, iZzb, iZzu, obj3, zzbfuVar4);
                                    zzbewVar2 = zzbewVar;
                                }
                                zzbgb.zze(obj4, iZzx & 1048575, iZzu);
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 13:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zze(obj4, iZzx & 1048575, zzbfgVar.zzv());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 14:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzg(obj4, iZzx & 1048575, zzbfgVar.zzw());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 15:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zze(obj4, iZzx & 1048575, zzbfgVar.zzx());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 16:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbgb.zzg(obj4, iZzx & 1048575, zzbfgVar.zzy());
                                zzbewVar.zzL(obj4, i11);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 17:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbet zzbetVar2 = (zzbet) zzbewVar.zzq(obj4, i11);
                                zzbfgVar.zzr(zzbetVar2, zzbewVar.zzn(i11), zzbcxVar);
                                zzbewVar.zzr(obj4, i11, zzbetVar2);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 18:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzz(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 19:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzA(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 20:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzC(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 21:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzB(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 22:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzD(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 23:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzE(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 24:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzF(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 25:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzG(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 26:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                if (zzA(iZzx)) {
                                    ((zzbcl) zzbfgVar).zzH(zzbeg.zza(obj4, iZzx & 1048575), true);
                                } else {
                                    ((zzbcl) zzbfgVar).zzH(zzbeg.zza(obj4, iZzx & 1048575), false);
                                }
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 27:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzI(zzbeg.zza(obj4, iZzx & 1048575), zzbewVar.zzn(i11), zzbcxVar);
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 28:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzK(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 29:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzL(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 30:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                List listZza = zzbeg.zza(obj4, iZzx & 1048575);
                                zzbfgVar.zzM(listZza);
                                try {
                                    objZzh = zzbfj.zzF(obj, iZzb, listZza, zzbewVar.zzp(i11), obj3, zzbfuVar4);
                                    zzbfuVar4 = zzbfuVar4;
                                } catch (zzbdy unused2) {
                                    obj2 = obj;
                                    objZzh = obj3;
                                    if (objZzh == null) {
                                    }
                                    if (!zzbfuVar4.zzk(objZzh, zzbfgVar, 0)) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = obj;
                                    break;
                                }
                                zzbewVar2 = zzbewVar;
                                break;
                            case 31:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzN(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 32:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzO(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 33:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzP(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 34:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzQ(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 35:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzz(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 36:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzA(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 37:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzC(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 38:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzB(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 39:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzD(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 40:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzE(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 41:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzF(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 42:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                zzbfgVar.zzG(zzbeg.zza(obj4, iZzx & 1048575));
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 43:
                                zzbewVar = zzbewVar2;
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar2;
                                obj2 = obj4;
                                try {
                                    zzbfgVar.zzL(zzbeg.zza(obj2, iZzx & 1048575));
                                    objZzh = obj3;
                                } catch (zzbdy unused3) {
                                    objZzh = obj3;
                                    if (objZzh == null) {
                                    }
                                    if (!zzbfuVar4.zzk(objZzh, zzbfgVar, 0)) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    break;
                                }
                                zzbewVar2 = zzbewVar;
                                break;
                            case 44:
                                zzbewVar = zzbewVar2;
                                List listZza2 = zzbeg.zza(obj4, iZzx & 1048575);
                                zzbfgVar.zzM(listZza2);
                                try {
                                    zzbds zzbdsVarZzp2 = zzbewVar.zzp(i11);
                                    zzbfuVar = zzbfuVar2;
                                    try {
                                        objZzh = zzbfj.zzF(obj4, iZzb, listZza2, zzbdsVarZzp2, obj5, zzbfuVar);
                                        zzbfuVar4 = zzbfuVar;
                                    } catch (zzbdy unused4) {
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        zzbfuVar4 = zzbfuVar;
                                        objZzh = obj3;
                                        if (objZzh == null) {
                                            try {
                                                objZzh = zzbfuVar4.zzh(obj2);
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        }
                                        if (!zzbfuVar4.zzk(objZzh, zzbfgVar, 0)) {
                                            for (int i12 = zzbewVar.zzk; i12 < zzbewVar.zzl; i12++) {
                                                zzbewVar.zzu(obj2, zzbewVar.zzj[i12], objZzh, zzbfuVar4, obj);
                                            }
                                            if (objZzh == null) {
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        zzbfuVar4 = zzbfuVar;
                                        objZzh = obj3;
                                        i10 = zzbewVar.zzk;
                                        while (i10 < zzbewVar.zzl) {
                                        }
                                        if (objZzh != null) {
                                        }
                                        throw th;
                                    }
                                } catch (zzbdy unused5) {
                                    obj2 = obj4;
                                    obj3 = obj5;
                                    zzbfuVar4 = zzbfuVar2;
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj2 = obj4;
                                    obj3 = obj5;
                                    zzbfuVar4 = zzbfuVar2;
                                }
                                zzbewVar2 = zzbewVar;
                                break;
                            case 45:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbfgVar.zzN(zzbeg.zza(obj6, iZzx & 1048575));
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 46:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbfgVar.zzO(zzbeg.zza(obj6, iZzx & 1048575));
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 47:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbfgVar.zzP(zzbeg.zza(obj6, iZzx & 1048575));
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 48:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbfgVar.zzQ(zzbeg.zza(obj6, iZzx & 1048575));
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 49:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbfgVar.zzJ(zzbeg.zza(obj6, iZzx & 1048575), zzbewVar.zzn(i11), zzbcxVar);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 50:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                Object objZzo = zzbewVar.zzo(i11);
                                long jZzx = zzbewVar.zzx(i11) & 1048575;
                                Object objZzn = zzbgb.zzn(obj6, jZzx);
                                if (objZzn == null) {
                                    objZzn = zzben.zza().zzc();
                                    zzbgb.zzo(obj6, jZzx, objZzn);
                                } else if (!((zzben) objZzn).zze()) {
                                    Object objZzc = zzben.zza().zzc();
                                    zzbeo.zza(objZzc, objZzn);
                                    zzbgb.zzo(obj6, jZzx, objZzc);
                                    objZzn = objZzc;
                                }
                                throw null;
                            case 51:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Double.valueOf(zzbfgVar.zze()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 52:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Float.valueOf(zzbfgVar.zzf()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 53:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Long.valueOf(zzbfgVar.zzh()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 54:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Long.valueOf(zzbfgVar.zzg()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 55:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Integer.valueOf(zzbfgVar.zzi()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 56:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Long.valueOf(zzbfgVar.zzj()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 57:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Integer.valueOf(zzbfgVar.zzk()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 58:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Boolean.valueOf(zzbfgVar.zzl()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case w.f117752x /* 59 */:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbewVar.zzw(obj6, iZzx, zzbfgVar);
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 60:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbet zzbetVar3 = (zzbet) zzbewVar.zzs(obj6, iZzb, i11);
                                zzbfgVar.zzq(zzbetVar3, zzbewVar.zzn(i11), zzbcxVar);
                                zzbewVar.zzt(obj6, iZzb, i11, zzbetVar3);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 61:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, zzbfgVar.zzs());
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 62:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Integer.valueOf(zzbfgVar.zzt()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 63:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                int iZzu2 = zzbfgVar.zzu();
                                zzbds zzbdsVarZzp3 = zzbewVar.zzp(i11);
                                if (zzbdsVarZzp3 != null && !zzbdsVarZzp3.zza(iZzu2)) {
                                    objZzh = zzbfj.zzG(obj6, iZzb, iZzu2, obj5, zzbfuVar3);
                                    zzbfuVar4 = zzbfuVar3;
                                    zzbewVar2 = zzbewVar;
                                }
                                zzbgb.zzo(obj6, iZzx & 1048575, Integer.valueOf(iZzu2));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 64:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Integer.valueOf(zzbfgVar.zzv()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 65:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Long.valueOf(zzbfgVar.zzw()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 66:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Integer.valueOf(zzbfgVar.zzx()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case 67:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                zzbgb.zzo(obj6, iZzx & 1048575, Long.valueOf(zzbfgVar.zzy()));
                                zzbewVar.zzN(obj6, iZzb, i11);
                                obj3 = obj5;
                                zzbfuVar4 = zzbfuVar3;
                                objZzh = obj3;
                                zzbewVar2 = zzbewVar;
                                break;
                            case d0.f117360p /* 68 */:
                                zzbewVar = zzbewVar2;
                                obj6 = obj4;
                                zzbfuVar3 = zzbfuVar2;
                                try {
                                    zzbet zzbetVar4 = (zzbet) zzbewVar.zzs(obj6, iZzb, i11);
                                    zzbfgVar.zzr(zzbetVar4, zzbewVar.zzn(i11), zzbcxVar);
                                    zzbewVar.zzt(obj6, iZzb, i11, zzbetVar4);
                                    obj3 = obj5;
                                    zzbfuVar4 = zzbfuVar3;
                                    objZzh = obj3;
                                } catch (zzbdy unused6) {
                                    obj2 = obj6;
                                    obj3 = obj5;
                                    zzbfuVar4 = zzbfuVar3;
                                    objZzh = obj3;
                                    if (objZzh == null) {
                                    }
                                    if (!zzbfuVar4.zzk(objZzh, zzbfgVar, 0)) {
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    obj2 = obj6;
                                    obj3 = obj5;
                                    zzbfuVar4 = zzbfuVar3;
                                    break;
                                }
                                zzbewVar2 = zzbewVar;
                                break;
                            default:
                                objZzh = obj5 == null ? zzbfuVar2.zzh(obj4) : obj5;
                                try {
                                    break;
                                } catch (zzbdy unused7) {
                                    zzbewVar = zzbewVar2;
                                    obj2 = obj4;
                                    zzbfuVar4 = zzbfuVar2;
                                    if (objZzh == null) {
                                    }
                                    if (!zzbfuVar4.zzk(objZzh, zzbfgVar, 0)) {
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    zzbewVar = zzbewVar2;
                                    obj2 = obj4;
                                    zzbfuVar4 = zzbfuVar2;
                                    break;
                                }
                                if (zzbfuVar2.zzk(objZzh, zzbfgVar, 0)) {
                                    zzbewVar = zzbewVar2;
                                    zzbfuVar3 = zzbfuVar2;
                                    zzbfuVar4 = zzbfuVar3;
                                    zzbewVar2 = zzbewVar;
                                } else {
                                    int i13 = zzbewVar2.zzk;
                                    while (i13 < zzbewVar2.zzl) {
                                        Object obj7 = obj4;
                                        zzbfu zzbfuVar5 = zzbfuVar2;
                                        zzbewVar2.zzu(obj7, zzbewVar2.zzj[i13], objZzh, zzbfuVar5, obj);
                                        i13++;
                                        obj4 = obj7;
                                        zzbewVar2 = zzbewVar2;
                                        zzbfuVar2 = zzbfuVar5;
                                    }
                                    obj2 = obj4;
                                    zzbfuVar4 = zzbfuVar2;
                                }
                                break;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        zzbfu zzbfuVar6 = zzbfuVar2;
                        zzbewVar = zzbewVar2;
                        obj3 = obj5;
                        zzbfuVar4 = zzbfuVar6;
                        obj2 = obj4;
                    }
                } else if (iZzb == Integer.MAX_VALUE) {
                    int i14 = zzbewVar2.zzk;
                    while (i14 < zzbewVar2.zzl) {
                        zzbewVar2.zzu(obj, zzbewVar2.zzj[i14], objZzh, zzbfuVar4, obj);
                        i14++;
                        zzbfuVar4 = zzbfuVar4;
                    }
                    zzbfuVar = zzbfuVar4;
                    obj2 = obj;
                } else {
                    obj4 = obj;
                    zzbfuVar = zzbfuVar4;
                    obj5 = objZzh;
                    try {
                        zzbdl zzbdlVarZzb = !zzbewVar2.zzh ? null : zzbcxVar.zzb(zzbewVar2.zzg, iZzb);
                        if (zzbdlVarZzb != null) {
                            if (zzbdcVarZza == null) {
                                try {
                                    zzbdcVarZza = zzbcyVar.zza(obj4);
                                } catch (Throwable th10) {
                                    th = th10;
                                    zzbewVar = zzbewVar2;
                                    obj2 = obj4;
                                    obj3 = obj5;
                                    zzbfuVar4 = zzbfuVar;
                                    objZzh = obj3;
                                    i10 = zzbewVar.zzk;
                                    while (i10 < zzbewVar.zzl) {
                                    }
                                    if (objZzh != null) {
                                    }
                                    throw th;
                                }
                            }
                            zzbdk zzbdkVar = zzbdlVarZzb.zzb;
                            zzbgf zzbgfVar = zzbgf.zzn;
                            zzbgf zzbgfVar2 = zzbdkVar.zzb;
                            if (zzbgfVar2 == zzbgfVar) {
                                zzbfgVar.zzi();
                                throw null;
                            }
                            switch (zzbgfVar2.ordinal()) {
                                case 0:
                                    objValueOf = Double.valueOf(zzbfgVar.zze());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if ((iOrdinal != 9 || iOrdinal == 10) && (objZze = zzbdcVarZza.zze(zzbdkVar)) != null) {
                                        byte[] bArr = zzbdx.zzb;
                                        objValueOf = ((zzbet) objZze).zzbH().zzw((zzbet) objValueOf).zzF();
                                    }
                                    zzbdcVarZza.zzf(zzbdkVar, objValueOf);
                                    objZzh = obj5;
                                    break;
                                case 1:
                                    objValueOf = Float.valueOf(zzbfgVar.zzf());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr2 = zzbdx.zzb;
                                        objValueOf = ((zzbet) objZze).zzbH().zzw((zzbet) objValueOf).zzF();
                                        zzbdcVarZza.zzf(zzbdkVar, objValueOf);
                                        objZzh = obj5;
                                    } else {
                                        byte[] bArr22 = zzbdx.zzb;
                                        objValueOf = ((zzbet) objZze).zzbH().zzw((zzbet) objValueOf).zzF();
                                        zzbdcVarZza.zzf(zzbdkVar, objValueOf);
                                        objZzh = obj5;
                                    }
                                    break;
                                case 2:
                                    objValueOf = Long.valueOf(zzbfgVar.zzh());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 3:
                                    objValueOf = Long.valueOf(zzbfgVar.zzg());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 4:
                                    objValueOf = Integer.valueOf(zzbfgVar.zzi());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 5:
                                    objValueOf = Long.valueOf(zzbfgVar.zzj());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 6:
                                    objValueOf = Integer.valueOf(zzbfgVar.zzk());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 7:
                                    objValueOf = Boolean.valueOf(zzbfgVar.zzl());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 8:
                                    objValueOf = zzbfgVar.zzm();
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 9:
                                    Object objZze2 = zzbdcVarZza.zze(zzbdkVar);
                                    if (objZze2 instanceof zzbdm) {
                                        zzbfh zzbfhVarZzb = zzbfd.zza().zzb(objZze2.getClass());
                                        if (!((zzbdm) objZze2).zzbn()) {
                                            Object objZza = zzbfhVarZzb.zza();
                                            zzbfhVarZzb.zzd(objZza, objZze2);
                                            zzbdcVarZza.zzf(zzbdkVar, objZza);
                                            objZze2 = objZza;
                                        }
                                        zzbfgVar.zzr(objZze2, zzbfhVarZzb, zzbcxVar);
                                        objZzh = obj5;
                                    } else {
                                        objValueOf = zzbfgVar.zzp(zzbdlVarZzb.zza.getClass(), zzbcxVar);
                                        iOrdinal = zzbgfVar2.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                    }
                                    break;
                                case 10:
                                    Object objZze3 = zzbdcVarZza.zze(zzbdkVar);
                                    if (objZze3 instanceof zzbdm) {
                                        zzbfh zzbfhVarZzb2 = zzbfd.zza().zzb(objZze3.getClass());
                                        if (!((zzbdm) objZze3).zzbn()) {
                                            Object objZza2 = zzbfhVarZzb2.zza();
                                            zzbfhVarZzb2.zzd(objZza2, objZze3);
                                            zzbdcVarZza.zzf(zzbdkVar, objZza2);
                                            objZze3 = objZza2;
                                        }
                                        zzbfgVar.zzq(objZze3, zzbfhVarZzb2, zzbcxVar);
                                        objZzh = obj5;
                                    } else {
                                        objValueOf = zzbfgVar.zzo(zzbdlVarZzb.zza.getClass(), zzbcxVar);
                                        iOrdinal = zzbgfVar2.ordinal();
                                        if (iOrdinal != 9) {
                                        }
                                    }
                                    break;
                                case 11:
                                    objValueOf = zzbfgVar.zzs();
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 12:
                                    objValueOf = Integer.valueOf(zzbfgVar.zzt());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 13:
                                    throw new IllegalStateException("Shouldn't reach here.");
                                case 14:
                                    objValueOf = Integer.valueOf(zzbfgVar.zzv());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 15:
                                    objValueOf = Long.valueOf(zzbfgVar.zzw());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 16:
                                    objValueOf = Integer.valueOf(zzbfgVar.zzx());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                case 17:
                                    objValueOf = Long.valueOf(zzbfgVar.zzy());
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                                default:
                                    objValueOf = null;
                                    iOrdinal = zzbgfVar2.ordinal();
                                    if (iOrdinal != 9) {
                                    }
                                    break;
                            }
                        } else {
                            objZzh = obj5 == null ? zzbfuVar.zzh(obj4) : obj5;
                            try {
                                if (!zzbfuVar.zzk(objZzh, zzbfgVar, 0)) {
                                    int i15 = zzbewVar2.zzk;
                                    while (i15 < zzbewVar2.zzl) {
                                        zzbfu zzbfuVar7 = zzbfuVar;
                                        Object obj8 = obj4;
                                        zzbewVar2.zzu(obj8, zzbewVar2.zzj[i15], objZzh, zzbfuVar7, obj);
                                        obj4 = obj8;
                                        i15++;
                                        zzbfuVar = zzbfuVar7;
                                    }
                                    obj2 = obj4;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                obj2 = obj4;
                                zzbfuVar4 = zzbfuVar;
                                zzbewVar = zzbewVar2;
                            }
                        }
                        zzbfuVar4 = zzbfuVar;
                    } catch (Throwable th12) {
                        th = th12;
                        zzbfuVar2 = zzbfuVar;
                        zzbfu zzbfuVar62 = zzbfuVar2;
                        zzbewVar = zzbewVar2;
                        obj3 = obj5;
                        zzbfuVar4 = zzbfuVar62;
                        obj2 = obj4;
                        objZzh = obj3;
                    }
                }
                objZzh = obj3;
            } else {
                int[] iArr = zzbewVar2.zzc;
                int length = (iArr.length / 3) - 1;
                int i16 = 0;
                while (i16 <= length) {
                    int i17 = (length + i16) >>> 1;
                    int i18 = i17 * 3;
                    int i19 = iArr[i18];
                    if (iZzb == i19) {
                        i11 = i18;
                        if (i11 >= 0) {
                        }
                        objZzh = obj3;
                    } else if (iZzb < i19) {
                        length = i17 - 1;
                    } else {
                        i16 = i17 + 1;
                    }
                }
                i11 = -1;
                if (i11 >= 0) {
                }
                objZzh = obj3;
            }
            i10 = zzbewVar.zzk;
            while (i10 < zzbewVar.zzl) {
                zzbewVar.zzu(obj2, zzbewVar.zzj[i10], objZzh, zzbfuVar4, obj);
                i10++;
                zzbewVar = this;
            }
            if (objZzh != null) {
                zzbfuVar4.zzi(obj2, objZzh);
            }
            throw th;
        }
        if (objZzh == null) {
            zzbfuVar4.zzi(obj2, objZzh);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.libraries.places.internal.zzbfh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh(Object obj) {
        if (zzB(obj)) {
            if (obj instanceof zzbdm) {
                zzbdm zzbdmVar = (zzbdm) obj;
                zzbdmVar.zzbu(Integer.MAX_VALUE);
                zzbdmVar.zza = 0;
                zzbdmVar.zzbo();
            }
            int[] iArr = this.zzc;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iZzx = zzx(i10);
                int i11 = 1048575 & iZzx;
                int iZzz = zzz(iZzx);
                long j10 = i11;
                if (iZzz != 9) {
                    if (iZzz != 60 && iZzz != 68) {
                        switch (iZzz) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzbdw) zzbgb.zzn(obj, j10)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((zzben) object).zzd();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, iArr[i10], i10)) {
                        zzn(i10).zzh(zzb.getObject(obj, j10));
                    }
                } else if (zzK(obj, i10)) {
                    zzn(i10).zzh(zzb.getObject(obj, j10));
                }
            }
            this.zzm.zzj(obj);
            if (this.zzh) {
                this.zzn.zzb(obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.google.android.libraries.places.internal.zzbfh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzi(Object obj) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i14 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i16 = iArr[i14];
            int i17 = iArr2[i16];
            int iZzx = zzx(i16);
            int i18 = iArr2[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i13 = zzb.getInt(obj, i19);
                }
                i11 = i16;
                i12 = i13;
                i10 = i19;
            } else {
                int i21 = i13;
                i10 = i15;
                i11 = i16;
                i12 = i21;
            }
            if ((268435456 & iZzx) != 0 && !zzJ(obj, i11, i10, i12, i20)) {
                return false;
            }
            int iZzz = zzz(iZzx);
            if (iZzz == 9 || iZzz == 17) {
                if (zzJ(obj, i11, i10, i12, i20) && !zzv(obj, iZzx, zzn(i11))) {
                    return false;
                }
            } else if (iZzz == 27) {
                List list = (List) zzbgb.zzn(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzbfh zzbfhVarZzn = zzn(i11);
                    for (int i22 = 0; i22 < list.size(); i22++) {
                        if (!zzbfhVarZzn.zzi(list.get(i22))) {
                            return false;
                        }
                    }
                }
            } else if (iZzz == 60 || iZzz == 68) {
                if (zzM(obj, i17, i11) && !zzv(obj, iZzx, zzn(i11))) {
                    return false;
                }
            } else if (iZzz != 49) {
                if (iZzz == 50 && !((zzben) zzbgb.zzn(obj, iZzx & 1048575)).isEmpty()) {
                    throw null;
                }
            }
            i14++;
            i15 = i10;
            i13 = i12;
        }
        return !this.zzh || ((zzbdj) obj).zzb.zzg();
    }
}