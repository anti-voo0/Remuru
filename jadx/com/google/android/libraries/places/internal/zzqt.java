package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.compose.foundation.text.u4;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzqt implements zzrr {
    private final UUID zza;
    private final String zzb;
    private final String zzc;
    private Thread zzd;

    zzqt(String str, String str2, String str3, int i10, UUID uuid, String str4, zzrp zzrpVar) {
        str.getClass();
        this.zzc = str;
        this.zza = uuid;
        this.zzb = str4;
        zzsa zzsaVar = zzrpVar.zzc;
        this.zzd = Thread.currentThread();
    }

    public static String zzf(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = zzrd.zzb;
        zzrp zzrpVarZzd = zzrd.zzd();
        zzrr zzrrVar = zzrpVarZzd.zzb;
        if (zzrrVar == null) {
            String strZze = zze();
            throw new zzra(v0.a(new StringBuilder(String.valueOf(strZze).length() + 101), "Tried to end [", strZze, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == zzrrVar) {
            zzrd.zzc(zzrpVarZzd, null);
            this.zzd = null;
            return;
        }
        String strZze2 = zze();
        String strZze3 = zzrrVar.zze();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZze2).length() + 79 + String.valueOf(strZze3).length() + 1);
        p.a(sb2, "Tried to end span ", strZze2, ", but that span is not the current span. The current span is ", strZze3);
        sb2.append(".");
        throw new zzrb(sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        zzrn zzrnVarZzd;
        String str;
        int i10 = zzrd.zzb;
        int i11 = 0;
        int length = 0;
        for (zzqt zzqtVar = this; zzqtVar != null; zzqtVar = null) {
            length += zzqtVar.zze().length();
            i11++;
        }
        if (i11 > 250) {
            int i12 = i11 - 1;
            String[] strArr = new String[i11];
            zzqt zzqtVar2 = this;
            while (i12 >= 0) {
                strArr[i12] = zzqtVar2.zze();
                zzqtVar2.zzb();
                i12--;
                zzqtVar2 = null;
            }
            m6.b bVar = new m6.b();
            mb it = y6.F(strArr).iterator();
            int i13 = 0;
            while (it.hasNext()) {
                bVar.i(it.next(), Integer.valueOf(i13));
                i13++;
            }
            m6 m6VarD = bVar.d();
            int i14 = i11 >> 2;
            if (m6VarD.size() > i14) {
                zzrnVarZzd = null;
                str = "";
                if (zzrnVarZzd != null) {
                    int i15 = zzrnVarZzd.zza;
                    String strConcat = i15 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i15))).concat(" -> ") : "";
                    int i16 = zzrnVarZzd.zzb;
                    int i17 = zzrnVarZzd.zzc;
                    int iA = u4.a(i16, i15, i17, i15);
                    str = String.format(Locale.US, "%s{%s}x%d%s", strConcat, TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i15, i16)), Integer.valueOf(i17), iA < i11 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, iA, i11)))) : "");
                }
                if (!str.isEmpty()) {
                    return str;
                }
            } else {
                int[] iArr = new int[i11 + 1];
                for (int i18 = 0; i18 < i11; i18++) {
                    iArr[i18] = ((Integer) m6VarD.get(strArr[i18])).intValue();
                }
                iArr[i11] = m6VarD.size();
                zzrnVarZzd = zzro.zza(iArr).zzd();
                if ((zzrnVarZzd.zzb - zzrnVarZzd.zza) * zzrnVarZzd.zzc < i14) {
                }
                str = "";
                if (zzrnVarZzd != null) {
                }
                if (!str.isEmpty()) {
                }
            }
        }
        char[] cArr = new char[length];
        for (zzqt zzqtVar3 = this; zzqtVar3 != null; zzqtVar3 = null) {
            String strZze = zzqtVar3.zze();
            length -= strZze.length();
            strZze.getChars(0, strZze.length(), cArr, length);
        }
        return new String(cArr);
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final Thread zza() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final zzrr zzb() {
        return null;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final UUID zzc() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final String zzd() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final String zze() {
        return this.zzc;
    }
}