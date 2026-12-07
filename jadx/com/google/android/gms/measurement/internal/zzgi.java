package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.camera.core.impl.utils.i;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzqh;
import xc.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgi extends zzix {
    private char zza;
    private long zzb;

    @b0("this")
    private String zzc;
    private final zzgk zzd;
    private final zzgk zze;
    private final zzgk zzf;
    private final zzgk zzg;
    private final zzgk zzh;
    private final zzgk zzi;
    private final zzgk zzj;
    private final zzgk zzk;
    private final zzgk zzl;

    zzgi(zzhw zzhwVar) {
        super(zzhwVar);
        this.zza = (char) 0;
        this.zzb = -1L;
        this.zzd = new zzgk(this, 6, false, false);
        this.zze = new zzgk(this, 6, true, false);
        this.zzf = new zzgk(this, 6, false, true);
        this.zzg = new zzgk(this, 5, false, false);
        this.zzh = new zzgk(this, 5, true, false);
        this.zzi = new zzgk(this, 5, false, true);
        this.zzj = new zzgk(this, 4, false, false);
        this.zzk = new zzgk(this, 3, false, false);
        this.zzl = new zzgk(this, 2, false, false);
    }

    @d({"logTagDoNotUseDirectly"})
    @m1
    private final String zzy() {
        String str;
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    this.zzc = this.zzu.zzw() != null ? this.zzu.zzw() : "FA";
                }
                Preconditions.checkNotNull(this.zzc);
                str = this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final zzgk zzc() {
        return this.zzk;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @md.d
    public final /* bridge */ /* synthetic */ zzac zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @md.d
    public final /* bridge */ /* synthetic */ zzah zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @md.d
    public final /* bridge */ /* synthetic */ zzbb zzf() {
        return super.zzf();
    }

    public final zzgk zzg() {
        return this.zzd;
    }

    public final zzgk zzh() {
        return this.zzf;
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @md.d
    public final /* bridge */ /* synthetic */ zzgh zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @md.d
    public final /* bridge */ /* synthetic */ zzgi zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @md.d
    public final /* bridge */ /* synthetic */ zzgu zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @md.d
    public final /* bridge */ /* synthetic */ zzhp zzl() {
        return super.zzl();
    }

    public final zzgk zzm() {
        return this.zze;
    }

    public final zzgk zzn() {
        return this.zzj;
    }

    @Override // com.google.android.gms.measurement.internal.zzix
    protected final boolean zzo() {
        return false;
    }

    public final zzgk zzp() {
        return this.zzl;
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @md.d
    public final /* bridge */ /* synthetic */ zzop zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    public final zzgk zzu() {
        return this.zzg;
    }

    public final zzgk zzv() {
        return this.zzi;
    }

    public final zzgk zzw() {
        return this.zzh;
    }

    public final String zzx() {
        Pair<String, Long> pairZza;
        if (zzk().zzb == null || (pairZza = zzk().zzb.zza()) == null || pairZza == zzgu.zza) {
            return null;
        }
        return i.a(String.valueOf(pairZza.second), ":", (String) pairZza.first);
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @md.d
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @m1
    private static String zzb(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return (zzqh.zza() && zzbj.zzcd.zza(null).booleanValue()) ? "" : str;
        }
        return str.substring(0, iLastIndexOf);
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @md.d
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    protected static Object zza(String str) {
        if (str == null) {
            return null;
        }
        return new zzgn(str);
    }

    static String zza(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strZza = zza(z10, obj);
        String strZza2 = zza(z10, obj2);
        String strZza3 = zza(z10, obj3);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strZza)) {
            sb2.append(str2);
            sb2.append(strZza);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strZza2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strZza2);
        }
        if (!TextUtils.isEmpty(strZza3)) {
            sb2.append(str3);
            sb2.append(strZza3);
        }
        return sb2.toString();
    }

    @m1
    private static String zza(boolean z10, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i10 = 0;
        if (obj instanceof Long) {
            if (!z10) {
                return String.valueOf(obj);
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) >= 100) {
                String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
                String strValueOf = String.valueOf(Math.abs(l10.longValue()));
                return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            }
            return String.valueOf(obj);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            StringBuilder sb2 = new StringBuilder(z10 ? th.getClass().getName() : th.toString());
            String strZzb = zzb(zzhw.class.getCanonicalName());
            StackTraceElement[] stackTrace = th.getStackTrace();
            int length = stackTrace.length;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i10];
                if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && zzb(className).equals(strZzb)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
                i10++;
            }
            return sb2.toString();
        }
        if (obj instanceof zzgn) {
            return ((zzgn) obj).zza;
        }
        return z10 ? "-" : String.valueOf(obj);
    }

    protected final void zza(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && zza(i10)) {
            zza(i10, zza(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        zzhp zzhpVarZzo = this.zzu.zzo();
        if (zzhpVarZzo == null) {
            zza(6, "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!zzhpVarZzo.zzaf()) {
            zza(6, "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 >= 9) {
            i10 = 8;
        }
        zzhpVarZzo.zzb(new zzgl(this, i10, str, obj, obj2, obj3));
    }

    @m1
    protected final void zza(int i10, String str) {
        Log.println(i10, zzy(), str);
    }

    @m1
    protected final boolean zza(int i10) {
        return Log.isLoggable(zzy(), i10);
    }
}