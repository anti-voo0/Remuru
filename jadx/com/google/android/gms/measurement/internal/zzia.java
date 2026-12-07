package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.g;
import androidx.annotation.m1;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzpi;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzia extends zzga {
    private final zznv zza;
    private Boolean zzb;
    private String zzc;

    public zzia(zznv zznvVar) {
        this(zznvVar, null);
    }

    @m1
    final zzbh zzb(zzbh zzbhVar, zzp zzpVar) {
        zzbc zzbcVar;
        if (!"_cmp".equals(zzbhVar.zza) || (zzbcVar = zzbhVar.zzb) == null || zzbcVar.zza() == 0) {
            return zzbhVar;
        }
        String strZzd = zzbhVar.zzb.zzd("_cis");
        if (!"referrer broadcast".equals(strZzd) && !"referrer API".equals(strZzd)) {
            return zzbhVar;
        }
        this.zza.zzj().zzn().zza("Event has been filtered ", zzbhVar.toString());
        return new zzbh("_cmpx", zzbhVar.zzb, zzbhVar.zzc, zzbhVar.zzd);
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzc(zzp zzpVar) {
        zzb(zzpVar, false);
        zzb(new zzif(this, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzd(zzp zzpVar) {
        zzb(zzpVar, false);
        zzb(new zzig(this, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zze(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        zza(zzpVar.zza, false);
        zzb(new zzin(this, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzf(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzt);
        zza(new zziq(this, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzg(final zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzt);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzib
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzj(zzpVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzh(zzp zzpVar) {
        zzb(zzpVar, false);
        zzb(new zzid(this, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzi(final zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzt);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzhz
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzk(zzpVar);
            }
        });
    }

    final /* synthetic */ void zzj(zzp zzpVar) {
        this.zza.zzr();
        this.zza.zzf(zzpVar);
    }

    final /* synthetic */ void zzk(zzp zzpVar) {
        this.zza.zzr();
        this.zza.zzg(zzpVar);
    }

    private zzia(zznv zznvVar, String str) {
        Preconditions.checkNotNull(zznvVar);
        this.zza = zznvVar;
        this.zzc = null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final zzak zza(zzp zzpVar) {
        zzb(zzpVar, false);
        Preconditions.checkNotEmpty(zzpVar.zza);
        try {
            return (zzak) this.zza.zzl().zzb(new zzip(this, zzpVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            this.zza.zzj().zzg().zza("Failed to get consent. appId", zzgi.zza(zzpVar.zza), e10);
            return new zzak(null);
        }
    }

    private final void zzd(zzbh zzbhVar, zzp zzpVar) {
        this.zza.zzr();
        this.zza.zza(zzbhVar, zzpVar);
    }

    final void zzc(zzbh zzbhVar, zzp zzpVar) {
        boolean zZza;
        if (!this.zza.zzi().zzl(zzpVar.zza)) {
            zzd(zzbhVar, zzpVar);
            return;
        }
        this.zza.zzj().zzp().zza("EES config found for", zzpVar.zza);
        zzhg zzhgVarZzi = this.zza.zzi();
        String str = zzpVar.zza;
        com.google.android.gms.internal.measurement.zzb zzbVar = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.zzb) zzhgVarZzi.zza.get(str);
        if (zzbVar == null) {
            this.zza.zzj().zzp().zza("EES not loaded for", zzpVar.zza);
            zzd(zzbhVar, zzpVar);
            return;
        }
        try {
            Map<String, Object> mapZza = this.zza.zzp().zza(zzbhVar.zzb.zzb(), true);
            String strZza = zzjf.zza(zzbhVar.zza);
            if (strZza == null) {
                strZza = zzbhVar.zza;
            }
            zZza = zzbVar.zza(new com.google.android.gms.internal.measurement.zzad(strZza, zzbhVar.zzd, mapZza));
        } catch (com.google.android.gms.internal.measurement.zzc unused) {
            this.zza.zzj().zzg().zza("EES error. appId, eventName", zzpVar.zzb, zzbhVar.zza);
            zZza = false;
        }
        if (!zZza) {
            this.zza.zzj().zzp().zza("EES was not applied to event", zzbhVar.zza);
            zzd(zzbhVar, zzpVar);
            return;
        }
        if (zzbVar.zzd()) {
            this.zza.zzj().zzp().zza("EES edited event", zzbhVar.zza);
            zzd(this.zza.zzp().zza(zzbVar.zza().zzb()), zzpVar);
        } else {
            zzd(zzbhVar, zzpVar);
        }
        if (zzbVar.zzc()) {
            for (com.google.android.gms.internal.measurement.zzad zzadVar : zzbVar.zza().zzc()) {
                this.zza.zzj().zzp().zza("EES logging created event", zzadVar.zzb());
                zzd(this.zza.zzp().zza(zzadVar), zzpVar);
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final String zzb(zzp zzpVar) {
        zzb(zzpVar, false);
        return this.zza.zzb(zzpVar);
    }

    @g
    private final void zzb(zzp zzpVar, boolean z10) {
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        zza(zzpVar.zza, false);
        this.zza.zzq().zza(zzpVar.zzb, zzpVar.zzp);
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final List<zznk> zza(zzp zzpVar, Bundle bundle) {
        zzb(zzpVar, false);
        Preconditions.checkNotNull(zzpVar.zza);
        try {
            return (List) this.zza.zzl().zza(new zziw(this, zzpVar, bundle)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.zza.zzj().zzg().zza("Failed to get trigger URIs. appId", zzgi.zza(zzpVar.zza), e10);
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final /* synthetic */ void zzb(Bundle bundle, String str) {
        long j10;
        int size;
        int i10;
        zzgn.zzf.zza zzaVar;
        String str2 = str;
        if (bundle.isEmpty()) {
            this.zza.zzf().zzp(str2);
            return;
        }
        this.zza.zzf().zza(str2, bundle);
        zzam zzamVarZzf = this.zza.zzf();
        Preconditions.checkNotNull(bundle);
        zzamVarZzf.zzt();
        zzamVarZzf.zzal();
        long j11 = -1;
        while (true) {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = zzamVarZzf.e_().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str2, String.valueOf(j11)}, null, null, "rowid", "1000");
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                e = e10;
                j10 = j11;
            }
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return;
            }
            while (true) {
                long j12 = cursorQuery.getLong(i11);
                long j13 = cursorQuery.getLong(3);
                boolean z10 = cursorQuery.getLong(5) == 1 ? 1 : i11;
                try {
                    zzgn.zzf.zza zzaVar2 = (zzgn.zzf.zza) zzol.zza(zzgn.zzf.zze(), cursorQuery.getBlob(4));
                    String string = cursorQuery.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    zzaVar2.zza(string).zzb(cursorQuery.getLong(2));
                    zzol zzolVarG_ = zzamVarZzf.g_();
                    zzgn.zzf zzfVar = (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar2.zzai());
                    Bundle bundle2 = new Bundle();
                    for (zzgn.zzh zzhVar : zzfVar.zzh()) {
                        if (zzhVar.zzj()) {
                            zzaVar = zzaVar2;
                            j10 = j11;
                            try {
                                bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                            } catch (SQLiteException e11) {
                                e = e11;
                                zzamVarZzf.zzj().zzg().zza("Data loss. Error querying raw events. appId", zzgi.zza(str2), e);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                size = arrayList.size();
                                i10 = 0;
                                while (i10 < size) {
                                }
                                str2 = str;
                                j11 = j10;
                            }
                        } else {
                            zzaVar = zzaVar2;
                            j10 = j11;
                            if (zzhVar.zzk()) {
                                bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                            } else if (zzhVar.zzl()) {
                                bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                            } else if (zzhVar.zzn()) {
                                bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                            } else if (!zzhVar.zzi().isEmpty()) {
                                bundle2.putParcelableArray(zzhVar.zzg(), zzol.zzb((List<zzgn.zzh>) zzhVar.zzi()));
                            } else {
                                zzolVarG_.zzj().zzg().zza("Unexpected parameter type for parameter", zzhVar);
                            }
                        }
                        zzaVar2 = zzaVar;
                        j11 = j10;
                    }
                    zzgn.zzf.zza zzaVar3 = zzaVar2;
                    j10 = j11;
                    String string2 = bundle2.getString("_o");
                    bundle2.remove("_o");
                    zzgm zzgmVar = new zzgm(zzfVar.zzg(), string2 == null ? "" : string2, bundle2, zzfVar.zzd());
                    zzamVarZzf.zzq().zza(zzgmVar.zzd, bundle);
                    zzamVarZzf.zzq().zza(zzgmVar, zzamVarZzf.zze().zzb(str2));
                    arrayList.add(new zzaq(j12, j13, z10, zzaVar3.zzb(), zzgmVar));
                } catch (IOException e12) {
                    j10 = j11;
                    zzamVarZzf.zzj().zzg().zza("Data loss. Failed to merge raw event. appId", zzgi.zza(str2), e12);
                }
                if (!cursorQuery.moveToNext()) {
                    break;
                }
                j11 = j10;
                i11 = 0;
            }
            cursorQuery.close();
            size = arrayList.size();
            i10 = 0;
            while (i10 < size) {
                int i12 = i10 + 1;
                zzaq zzaqVar = (zzaq) arrayList.get(i10);
                zzhw zzhwVar = zzamVarZzf.zzu;
                zzgm zzgmVar2 = zzaqVar.zze;
                int i13 = size;
                zzba zzbaVar = new zzba(zzhwVar, zzgmVar2.zzb, str2, zzgmVar2.zza, zzgmVar2.zzc, zzaqVar.zzd, zzgmVar2.zzd);
                long j14 = zzaqVar.zza;
                long j15 = zzaqVar.zzb;
                boolean z11 = zzaqVar.zzc;
                zzam zzamVar = zzamVarZzf;
                zzamVar.zza(j14, zzbaVar, j15, z11);
                long j16 = zzaqVar.zza;
                if (j16 > j10) {
                    j10 = j16;
                }
                str2 = str;
                zzamVarZzf = zzamVar;
                i10 = i12;
                size = i13;
            }
            str2 = str;
            j11 = j10;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final List<zzok> zza(zzp zzpVar, boolean z10) {
        zzb(zzpVar, false);
        String str = zzpVar.zza;
        Preconditions.checkNotNull(str);
        try {
            List<zzom> list = (List) this.zza.zzl().zza(new zziv(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzom zzomVar : list) {
                if (z10 || !zzop.zzg(zzomVar.zzc)) {
                    arrayList.add(new zzok(zzomVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.zza.zzj().zzg().zza("Failed to get user properties. appId", zzgi.zza(zzpVar.zza), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            this.zza.zzj().zzg().zza("Failed to get user properties. appId", zzgi.zza(zzpVar.zza), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final List<zzaf> zza(String str, String str2, zzp zzpVar) {
        zzb(zzpVar, false);
        String str3 = zzpVar.zza;
        Preconditions.checkNotNull(str3);
        try {
            return (List) this.zza.zzl().zza(new zzil(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.zza.zzj().zzg().zza("Failed to get conditional user properties", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final List<zzaf> zza(String str, String str2, String str3) {
        zza(str, true);
        try {
            return (List) this.zza.zzl().zza(new zzio(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.zza.zzj().zzg().zza("Failed to get conditional user properties as", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final List<zzok> zza(String str, String str2, boolean z10, zzp zzpVar) {
        zzb(zzpVar, false);
        String str3 = zzpVar.zza;
        Preconditions.checkNotNull(str3);
        try {
            List<zzom> list = (List) this.zza.zzl().zza(new zzij(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzom zzomVar : list) {
                if (z10 || !zzop.zzg(zzomVar.zzc)) {
                    arrayList.add(new zzok(zzomVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.zza.zzj().zzg().zza("Failed to query user properties. appId", zzgi.zza(zzpVar.zza), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            this.zza.zzj().zzg().zza("Failed to query user properties. appId", zzgi.zza(zzpVar.zza), e);
            return Collections.EMPTY_LIST;
        }
    }

    @m1
    private final void zzb(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        if (this.zza.zzl().zzg()) {
            runnable.run();
        } else {
            this.zza.zzl().zzb(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final List<zzok> zza(String str, String str2, String str3, boolean z10) {
        zza(str, true);
        try {
            List<zzom> list = (List) this.zza.zzl().zza(new zzim(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzom zzomVar : list) {
                if (z10 || !zzop.zzg(zzomVar.zzc)) {
                    arrayList.add(new zzok(zzomVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.zza.zzj().zzg().zza("Failed to get user properties as. appId", zzgi.zza(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            this.zza.zzj().zzg().zza("Failed to get user properties as. appId", zzgi.zza(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zzb(final Bundle bundle, zzp zzpVar) {
        if (zzpi.zza() && this.zza.zze().zza(zzbj.zzdk)) {
            zzb(zzpVar, false);
            final String str = zzpVar.zza;
            Preconditions.checkNotNull(str);
            zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzic
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzb(bundle, str);
                }
            });
        }
    }

    @g
    private final void zza(String str, boolean z10) {
        if (!TextUtils.isEmpty(str)) {
            if (z10) {
                try {
                    if (this.zzb == null) {
                        this.zzb = Boolean.valueOf("com.google.android.gms".equals(this.zzc) || UidVerifier.isGooglePlayServicesUid(this.zza.zza(), Binder.getCallingUid()) || GoogleSignatureVerifier.getInstance(this.zza.zza()).isUidGoogleSigned(Binder.getCallingUid()));
                    }
                    if (this.zzb.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e10) {
                    this.zza.zzj().zzg().zza("Measurement Service called with invalid calling package. appId", zzgi.zza(str));
                    throw e10;
                }
            }
            if (this.zzc == null && GooglePlayServicesUtilLight.uidHasPackageName(this.zza.zza(), Binder.getCallingUid(), str)) {
                this.zzc = str;
            }
            if (str.equals(this.zzc)) {
                return;
            } else {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
        }
        this.zza.zzj().zzg().zza("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    final /* synthetic */ void zza(Bundle bundle, String str) {
        boolean zZza = this.zza.zze().zza(zzbj.zzdi);
        boolean zZza2 = this.zza.zze().zza(zzbj.zzdk);
        if (bundle.isEmpty() && zZza && zZza2) {
            this.zza.zzf().zzp(str);
        } else {
            this.zza.zzf().zza(str, bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(zzbh zzbhVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzbhVar);
        zzb(zzpVar, false);
        zzb(new zzis(this, zzbhVar, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(zzbh zzbhVar, String str, String str2) {
        Preconditions.checkNotNull(zzbhVar);
        Preconditions.checkNotEmpty(str);
        zza(str, true);
        zzb(new zzir(this, zzbhVar, str));
    }

    @m1
    private final void zza(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        if (this.zza.zzl().zzg()) {
            runnable.run();
        } else {
            this.zza.zzl().zzc(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(zzaf zzafVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzafVar);
        Preconditions.checkNotNull(zzafVar.zzc);
        zzb(zzpVar, false);
        zzaf zzafVar2 = new zzaf(zzafVar);
        zzafVar2.zza = zzpVar.zza;
        zzb(new zzih(this, zzafVar2, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(zzaf zzafVar) {
        Preconditions.checkNotNull(zzafVar);
        Preconditions.checkNotNull(zzafVar.zzc);
        Preconditions.checkNotEmpty(zzafVar.zza);
        zza(zzafVar.zza, true);
        zzb(new zzik(this, new zzaf(zzafVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(long j10, String str, String str2, String str3) {
        zzb(new zzii(this, str2, str3, str, j10));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(final Bundle bundle, zzp zzpVar) {
        zzb(zzpVar, false);
        final String str = zzpVar.zza;
        Preconditions.checkNotNull(str);
        zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzie
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(bundle, str);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final void zza(zzok zzokVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzokVar);
        zzb(zzpVar, false);
        zzb(new zzit(this, zzokVar, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgb
    @g
    public final byte[] zza(zzbh zzbhVar, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbhVar);
        zza(str, true);
        this.zza.zzj().zzc().zza("Log and bundle. event", this.zza.zzg().zza(zzbhVar.zza));
        long jNanoTime = this.zza.zzb().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.zza.zzl().zzb(new zziu(this, zzbhVar, str)).get();
            if (bArr == null) {
                this.zza.zzj().zzg().zza("Log and bundle returned null. appId", zzgi.zza(str));
                bArr = new byte[0];
            }
            this.zza.zzj().zzc().zza("Log and bundle processed. event, size, time_ms", this.zza.zzg().zza(zzbhVar.zza), Integer.valueOf(bArr.length), Long.valueOf((this.zza.zzb().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e10) {
            e = e10;
            this.zza.zzj().zzg().zza("Failed to log and bundle. appId, event, error", zzgi.zza(str), this.zza.zzg().zza(zzbhVar.zza), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            this.zza.zzj().zzg().zza("Failed to log and bundle. appId, event, error", zzgi.zza(str), this.zza.zzg().zza(zzbhVar.zza), e);
            return null;
        }
    }
}