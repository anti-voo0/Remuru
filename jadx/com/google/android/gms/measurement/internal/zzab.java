package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzqb;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzab extends zzaa {
    private zzfn.zzb zzg;
    private final /* synthetic */ zzv zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzab(zzv zzvVar, String str, int i10, zzfn.zzb zzbVar) {
        super(str, i10);
        this.zzh = zzvVar;
        this.zzg = zzbVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    final int zza() {
        return this.zzg.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    final boolean zzb() {
        return this.zzg.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    final boolean zzc() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean zza(Long l10, Long l11, zzgn.zzf zzfVar, long j10, zzbd zzbdVar, boolean z10) {
        Boolean boolZza;
        Object[] objArr = zzqb.zza() && this.zzh.zze().zzf(this.zza, zzbj.zzbo);
        long j11 = this.zzg.zzj() ? zzbdVar.zze : j10;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (this.zzh.zzj().zza(2)) {
            this.zzh.zzj().zzp().zza("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzb), this.zzg.zzl() ? Integer.valueOf(this.zzg.zzb()) : null, this.zzh.zzi().zza(this.zzg.zzf()));
            this.zzh.zzj().zzp().zza("Filter definition", this.zzh.g_().zza(this.zzg));
        }
        if (!this.zzg.zzl() || this.zzg.zzb() > 256) {
            this.zzh.zzj().zzu().zza("Invalid event filter ID. appId, id", zzgi.zza(this.zza), String.valueOf(this.zzg.zzl() ? Integer.valueOf(this.zzg.zzb()) : null));
            return false;
        }
        Object[] objArr2 = this.zzg.zzh() || this.zzg.zzi() || this.zzg.zzj();
        if (z10 && objArr2 != true) {
            this.zzh.zzj().zzp().zza("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zzl() ? Integer.valueOf(this.zzg.zzb()) : null);
            return true;
        }
        zzfn.zzb zzbVar = this.zzg;
        String strZzg = zzfVar.zzg();
        if (!zzbVar.zzk()) {
            HashSet hashSet = new HashSet();
            Iterator it = zzbVar.zzg().iterator();
            while (true) {
                if (!it.hasNext()) {
                    androidx.collection.a aVar = new androidx.collection.a();
                    Iterator it2 = zzfVar.zzh().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            Iterator it3 = zzbVar.zzg().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                zzfn.zzc zzcVar = (zzfn.zzc) it3.next();
                                boolean z11 = zzcVar.zzg() && zzcVar.zzf();
                                String strZze = zzcVar.zze();
                                if (strZze.isEmpty()) {
                                    this.zzh.zzj().zzu().zza("Event has empty param name. event", this.zzh.zzi().zza(strZzg));
                                    break;
                                }
                                Object obj = aVar.get(strZze);
                                if (obj instanceof Long) {
                                    if (!zzcVar.zzh()) {
                                        this.zzh.zzj().zzu().zza("No number filter for long param. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(strZze));
                                        break;
                                    }
                                    Boolean boolZza2 = zzaa.zza(((Long) obj).longValue(), zzcVar.zzc());
                                    if (boolZza2 == null) {
                                        break;
                                    }
                                    if (boolZza2.booleanValue() == z11) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof Double) {
                                    if (!zzcVar.zzh()) {
                                        this.zzh.zzj().zzu().zza("No number filter for double param. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(strZze));
                                        break;
                                    }
                                    Boolean boolZza3 = zzaa.zza(((Double) obj).doubleValue(), zzcVar.zzc());
                                    if (boolZza3 == null) {
                                        break;
                                    }
                                    if (boolZza3.booleanValue() == z11) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof String) {
                                    if (!zzcVar.zzj()) {
                                        if (!zzcVar.zzh()) {
                                            this.zzh.zzj().zzu().zza("No filter for String param. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(strZze));
                                            break;
                                        }
                                        String str = (String) obj;
                                        if (!zzol.zzb(str)) {
                                            this.zzh.zzj().zzu().zza("Invalid param value for number filter. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(strZze));
                                            break;
                                        }
                                        boolZza = zzaa.zza(str, zzcVar.zzc());
                                    } else {
                                        boolZza = zzaa.zza((String) obj, zzcVar.zzd(), this.zzh.zzj());
                                    }
                                    if (boolZza == null) {
                                        break;
                                    }
                                    if (boolZza.booleanValue() == z11) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj == null) {
                                    this.zzh.zzj().zzp().zza("Missing param for filter. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(strZze));
                                    bool = Boolean.FALSE;
                                } else {
                                    this.zzh.zzj().zzu().zza("Unknown param type. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(strZze));
                                }
                            }
                        } else {
                            zzgn.zzh zzhVar = (zzgn.zzh) it2.next();
                            if (hashSet.contains(zzhVar.zzg())) {
                                if (!zzhVar.zzl()) {
                                    if (!zzhVar.zzj()) {
                                        if (!zzhVar.zzn()) {
                                            this.zzh.zzj().zzu().zza("Unknown value for param. event, param", this.zzh.zzi().zza(strZzg), this.zzh.zzi().zzb(zzhVar.zzg()));
                                            break;
                                        }
                                        aVar.put(zzhVar.zzg(), zzhVar.zzh());
                                    } else {
                                        aVar.put(zzhVar.zzg(), zzhVar.zzj() ? Double.valueOf(zzhVar.zza()) : null);
                                    }
                                } else {
                                    aVar.put(zzhVar.zzg(), zzhVar.zzl() ? Long.valueOf(zzhVar.zzd()) : null);
                                }
                            }
                        }
                    }
                } else {
                    zzfn.zzc zzcVar2 = (zzfn.zzc) it.next();
                    if (zzcVar2.zze().isEmpty()) {
                        this.zzh.zzj().zzu().zza("null or empty param name in filter. event", this.zzh.zzi().zza(strZzg));
                        break;
                    }
                    hashSet.add(zzcVar2.zze());
                }
            }
        } else {
            Boolean boolZza4 = zzaa.zza(j11, zzbVar.zze());
            if (boolZza4 != null) {
                if (!boolZza4.booleanValue()) {
                    bool = Boolean.FALSE;
                }
            }
        }
        this.zzh.zzj().zzp().zza("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.zzc = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.zzd = bool2;
        if (objArr2 != false && zzfVar.zzk()) {
            Long lValueOf = Long.valueOf(zzfVar.zzd());
            if (this.zzg.zzi()) {
                if (objArr == false || !this.zzg.zzk()) {
                    l10 = lValueOf;
                }
                this.zzf = l10;
            } else {
                if (objArr != false && this.zzg.zzk()) {
                    lValueOf = l11;
                }
                this.zze = lValueOf;
            }
        }
        return true;
    }
}