package com.google.android.libraries.places.internal;

import androidx.compose.foundation.layout.bc;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzue extends zzws implements zzwo {
    protected final Object[] zza;
    protected final StringBuilder zzb;
    private int zzc;

    protected zzue(zzvl zzvlVar, Object[] objArr, StringBuilder sb2) {
        super(zzvlVar);
        this.zzc = 0;
        this.zza = objArr;
        this.zzb = sb2;
    }

    public static StringBuilder zza(zzuj zzujVar, StringBuilder sb2) {
        if (zzujVar.zzh() == null) {
            sb2.append(zzun.zza(zzujVar.zzj()));
            return sb2;
        }
        zzue zzueVar = new zzue(zzujVar.zzh(), zzujVar.zzi(), sb2);
        StringBuilder sb3 = (StringBuilder) zzueVar.zzl();
        zzujVar.zzi();
        if (zzueVar.zzj() <= 0) {
            sb3.append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
        return sb3;
    }

    private static void zzm(StringBuilder sb2, Object obj, String str) {
        sb2.append("[INVALID: format=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(obj.getClass().getCanonicalName());
        sb2.append(", value=");
        sb2.append(zzun.zza(obj));
        sb2.append("]");
    }

    @Override // com.google.android.libraries.places.internal.zzws
    public final void zzb(int i10, int i11, zzwn zzwnVar) {
        zzh().zzd(this.zzb, zzi(), this.zzc, i10);
        zzwnVar.zze(this, this.zza);
        this.zzc = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    @Override // com.google.android.libraries.places.internal.zzwo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzc(Object obj, zzuf zzufVar, zzug zzugVar) {
        boolean zIsValidCodePoint;
        int iOrdinal = zzufVar.zzc().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    zIsValidCodePoint = (obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal);
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                }
            } else if (!(obj instanceof Character)) {
                if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                    zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
                }
            }
            if (!zIsValidCodePoint) {
                zzm(this.zzb, obj, zzufVar.zze());
                return;
            }
        }
        StringBuilder sb2 = this.zzb;
        int iOrdinal2 = zzufVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (zzugVar.zze()) {
                    sb2.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5 && zzugVar.zzd(128, false, false).equals(zzugVar)) {
                        zzun.zzc(sb2, (Number) obj, zzugVar);
                        return;
                    }
                }
            } else if (zzugVar.zze()) {
                if (obj instanceof Character) {
                    sb2.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb2.append((char) iIntValue);
                    return;
                } else {
                    sb2.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else if (obj instanceof Formattable) {
            zzun.zzb((Formattable) obj, sb2, zzugVar);
            return;
        } else if (zzugVar.zze()) {
            sb2.append(zzun.zza(obj));
            return;
        }
        String strZze = zzufVar.zze();
        if (!zzugVar.zze()) {
            int iZzb = zzufVar.zzb();
            if (zzugVar.zzk()) {
                iZzb &= 65503;
            }
            StringBuilder sb3 = new StringBuilder("%");
            zzugVar.zzl(sb3);
            sb3.append((char) iZzb);
            strZze = sb3.toString();
        }
        sb2.append(String.format(zzun.zza, strZze, obj));
    }

    @Override // com.google.android.libraries.places.internal.zzwo
    public final void zzd(Object obj, zzwl zzwlVar, zzug zzugVar) {
        if (!(obj instanceof Date) && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            StringBuilder sb2 = this.zzb;
            char cZzb = zzwlVar.zzb();
            zzm(sb2, obj, bc.a(new StringBuilder(String.valueOf(cZzb).length() + 2), "%t", cZzb));
        } else {
            StringBuilder sb3 = new StringBuilder("%");
            zzugVar.zzl(sb3);
            sb3.append(true != zzugVar.zzk() ? 't' : 'T');
            sb3.append(zzwlVar.zzb());
            this.zzb.append(String.format(zzun.zza, sb3.toString(), obj));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzwo
    public final void zze() {
        this.zzb.append("[ERROR: MISSING LOG ARGUMENT]");
    }

    @Override // com.google.android.libraries.places.internal.zzwo
    public final void zzf() {
        this.zzb.append("null");
    }

    @Override // com.google.android.libraries.places.internal.zzws
    public final /* bridge */ /* synthetic */ Object zzg() {
        zzwt zzwtVarZzh = zzh();
        String strZzi = zzi();
        int i10 = this.zzc;
        int length = zzi().length();
        StringBuilder sb2 = this.zzb;
        zzwtVarZzh.zzd(sb2, strZzi, i10, length);
        return sb2;
    }
}