package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgn;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzz {
    private zzgn.zzf zza;
    private Long zzb;
    private long zzc;
    private final /* synthetic */ zzv zzd;

    final zzgn.zzf zza(String str, zzgn.zzf zzfVar) {
        Object obj;
        String strZzg = zzfVar.zzg();
        List listZzh = zzfVar.zzh();
        this.zzd.g_();
        Long l10 = (Long) zzol.zzb(zzfVar, "_eid");
        boolean z10 = l10 != null;
        if (z10 && strZzg.equals("_ep")) {
            Preconditions.checkNotNull(l10);
            this.zzd.g_();
            strZzg = (String) zzol.zzb(zzfVar, "_en");
            if (TextUtils.isEmpty(strZzg)) {
                this.zzd.zzj().zzm().zza("Extra parameter without an event name. eventId", l10);
                return null;
            }
            if (this.zza == null || this.zzb == null || l10.longValue() != this.zzb.longValue()) {
                Pair pairZza = this.zzd.zzh().zza(str, l10);
                if (pairZza == null || (obj = pairZza.first) == null) {
                    this.zzd.zzj().zzm().zza("Extra parameter without existing main event. eventName, eventId", strZzg, l10);
                    return null;
                }
                this.zza = (zzgn.zzf) obj;
                this.zzc = ((Long) pairZza.second).longValue();
                this.zzd.g_();
                this.zzb = (Long) zzol.zzb(this.zza, "_eid");
            }
            long j10 = this.zzc - 1;
            this.zzc = j10;
            if (j10 <= 0) {
                zzam zzamVarZzh = this.zzd.zzh();
                zzamVarZzh.zzt();
                zzamVarZzh.zzj().zzp().zza("Clearing complex main event info. appId", str);
                try {
                    zzamVarZzh.e_().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e10) {
                    zzamVarZzh.zzj().zzg().zza("Error clearing complex main event", e10);
                }
            } else {
                this.zzd.zzh().zza(str, l10, this.zzc, this.zza);
            }
            ArrayList arrayList = new ArrayList();
            for (zzgn.zzh zzhVar : this.zza.zzh()) {
                this.zzd.g_();
                if (zzol.zza(zzfVar, zzhVar.zzg()) == null) {
                    arrayList.add(zzhVar);
                }
            }
            if (arrayList.isEmpty()) {
                this.zzd.zzj().zzm().zza("No unique parameters in main event. eventName", strZzg);
            } else {
                arrayList.addAll(listZzh);
                listZzh = arrayList;
            }
        } else if (z10) {
            this.zzb = l10;
            this.zza = zzfVar;
            this.zzd.g_();
            long jLongValue = ((Long) zzol.zza(zzfVar, "_epc", (Object) 0L)).longValue();
            this.zzc = jLongValue;
            if (jLongValue <= 0) {
                this.zzd.zzj().zzm().zza("Complex event with zero extra param count. eventName", strZzg);
            } else {
                this.zzd.zzh().zza(str, (Long) Preconditions.checkNotNull(l10), this.zzc, zzfVar);
            }
        }
        return (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) ((zzgn.zzf.zza) zzfVar.zzcd()).zza(strZzg).zzd().zza(listZzh).zzai());
    }

    private zzz(zzv zzvVar) {
        this.zzd = zzvVar;
    }
}