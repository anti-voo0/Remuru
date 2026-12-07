package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwt extends zzbll {
    private static final Logger zzf = Logger.getLogger(zzbwt.class.getName());
    private final boolean zzg;
    private final zzblc zzh;
    private final Map zzi;
    private final zzbwm zzj;
    private int zzk;
    private boolean zzl;

    @h
    private zzbnn zzm;
    private zzbjj zzn;
    private zzbjj zzo;
    private boolean zzp;

    @h
    private zzbnn zzq;
    private final boolean zzr;
    private zzbry zzs;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    zzbwt(zzblc zzblcVar) {
        boolean z10;
        if (!zze()) {
            int i10 = zzbxa.zzb;
            z10 = zzbsq.zzj("GRPC_PF_USE_HAPPY_EYEBALLS", false);
        }
        this.zzg = z10;
        this.zzi = new HashMap();
        this.zzj = new zzbwm(k6.I(), z10);
        this.zzk = 0;
        this.zzl = true;
        this.zzm = null;
        zzbjj zzbjjVar = zzbjj.IDLE;
        this.zzn = zzbjjVar;
        this.zzo = zzbjjVar;
        this.zzp = true;
        this.zzq = null;
        this.zzr = zze();
        j0.F(zzblcVar, "helper");
        this.zzh = zzblcVar;
    }

    static boolean zze() {
        return zzbsq.zzj("GRPC_SERIALIZE_RETRIES", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zzo(k6 k6Var) {
        Map map = this.zzi;
        HashSet<SocketAddress> hashSet = new HashSet(map.keySet());
        HashSet hashSet2 = new HashSet();
        int size = k6Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            hashSet2.addAll(((zzbjw) k6Var.get(i10)).zza());
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                ((zzbws) map.remove(socketAddress)).zza().zzb();
            }
        }
        return hashSet.isEmpty();
    }

    private final void zzp() {
        if (this.zzr && this.zzq == null) {
            if (this.zzs == null) {
                this.zzs = new zzbry();
            }
            long jZza = this.zzs.zza();
            zzblc zzblcVar = this.zzh;
            this.zzq = zzblcVar.zzd().zzd(new zzbwi(this), jZza, TimeUnit.NANOSECONDS, zzblcVar.zze());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public final void zzg(zzbws zzbwsVar) {
        zzbjj zzbjjVarZzg = zzbwsVar.zzg();
        zzbjj zzbjjVar = zzbjj.READY;
        if (zzbjjVarZzg != zzbjjVar) {
            return;
        }
        if (this.zzp || zzbwsVar.zze() == zzbjjVar) {
            zzr(zzbjjVar, new zzblb(zzble.zza(zzbwsVar.zzf(), null)));
            return;
        }
        zzbjj zzbjjVarZze = zzbwsVar.zze();
        zzbjj zzbjjVar2 = zzbjj.TRANSIENT_FAILURE;
        if (zzbjjVarZze == zzbjjVar2) {
            zzr(zzbjjVar2, new zzbwp(zzble.zzb(zzbwsVar.zzh().zzd())));
        } else if (this.zzo != zzbjjVar2) {
            zzr(zzbwsVar.zze(), new zzbwp(zzble.zzd()));
        }
    }

    private final void zzr(zzbjj zzbjjVar, zzblj zzbljVar) {
        if (zzbjjVar == this.zzo && (zzbjjVar == zzbjj.IDLE || zzbjjVar == zzbjj.CONNECTING)) {
            return;
        }
        this.zzo = zzbjjVar;
        this.zzh.zzb(zzbjjVar, zzbljVar);
    }

    private final void zzs() {
        if (this.zzg) {
            zzbnn zzbnnVar = this.zzm;
            if (zzbnnVar == null || !zzbnnVar.zzb()) {
                zzblc zzblcVar = this.zzh;
                this.zzm = zzblcVar.zzd().zzd(new zzbwj(this), 250L, TimeUnit.MILLISECONDS, zzblcVar.zze());
            }
        }
    }

    private final void zzt() {
        zzbnn zzbnnVar = this.zzm;
        if (zzbnnVar != null) {
            zzbnnVar.zza();
            this.zzm = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final SocketAddress zzu(zzbli zzbliVar) {
        boolean z10;
        zzbvg zzbvgVar = (zzbvg) zzbliVar;
        zzbvgVar.zzj.zze.zzc();
        j0.h0(zzbvgVar.zzg, "not started");
        List list = zzbvgVar.zze;
        if (list != null) {
            z10 = list.size() == 1;
        }
        j0.x0(z10, "%s does not have exactly one group", list);
        return (SocketAddress) ((zzbjw) list.get(0)).zza().get(0);
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final zzbng zza(zzblh zzblhVar) {
        Boolean bool;
        if (this.zzn == zzbjj.SHUTDOWN) {
            return zzbng.zzg.zze("Already shut down");
        }
        Boolean bool2 = (Boolean) zzblhVar.zzd().zza(zzbll.zze);
        this.zzp = bool2 == null || !bool2.booleanValue();
        List<zzbjw> listZzc = zzblhVar.zzc();
        if (listZzc.isEmpty()) {
            zzbng zzbngVar = zzbng.zzi;
            String strValueOf = String.valueOf(zzblhVar.zzc());
            String strValueOf2 = String.valueOf(zzblhVar.zzd());
            zzbng zzbngVarZze = zzbngVar.zze(androidx.fragment.app.c.a(new StringBuilder(strValueOf.length() + 55 + strValueOf2.length()), "NameResolver returned no usable address. addrs=", strValueOf, ", attrs=", strValueOf2));
            zzb(zzbngVarZze);
            return zzbngVarZze;
        }
        Iterator it = listZzc.iterator();
        while (it.hasNext()) {
            if (((zzbjw) it.next()) == null) {
                zzbng zzbngVar2 = zzbng.zzi;
                String strValueOf3 = String.valueOf(zzblhVar.zzc());
                String strValueOf4 = String.valueOf(zzblhVar.zzd());
                zzbng zzbngVarZze2 = zzbngVar2.zze(androidx.fragment.app.c.a(new StringBuilder(strValueOf3.length() + 69 + strValueOf4.length()), "NameResolver returned address list with null endpoint. addrs=", strValueOf3, ", attrs=", strValueOf4));
                zzb(zzbngVarZze2);
                return zzbngVarZze2;
            }
        }
        this.zzl = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (zzbjw zzbjwVar : listZzc) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : zzbjwVar.zza()) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new zzbjw(arrayList2, zzbjwVar.zzb()));
            }
        }
        if ((zzblhVar.zze() instanceof zzbwo) && (bool = ((zzbwo) zzblhVar.zze()).zza) != null && bool.booleanValue()) {
            Collections.shuffle(arrayList, new Random());
        }
        k6.a aVarS = k6.s();
        aVarS.l(arrayList);
        k6 k6VarE = aVarS.e();
        zzbjj zzbjjVar = this.zzn;
        zzbjj zzbjjVar2 = zzbjj.READY;
        if (zzbjjVar == zzbjjVar2 || zzbjjVar == zzbjj.CONNECTING) {
            zzbwm zzbwmVar = this.zzj;
            SocketAddress socketAddressZzd = zzbwmVar.zzd();
            zzbwmVar.zzg(k6VarE);
            if (zzbwmVar.zzh(socketAddressZzd)) {
                ((zzbws) this.zzi.get(socketAddressZzd)).zza().zzd(zzbwmVar.zzf());
                zzo(k6VarE);
                return zzbng.zza;
            }
        } else {
            this.zzj.zzg(k6VarE);
        }
        if (zzo(k6VarE)) {
            zzbjj zzbjjVar3 = zzbjj.CONNECTING;
            this.zzn = zzbjjVar3;
            zzr(zzbjjVar3, new zzbwp(zzble.zzd()));
        }
        zzbjj zzbjjVar4 = this.zzn;
        if (zzbjjVar4 == zzbjjVar2) {
            zzbjj zzbjjVar5 = zzbjj.IDLE;
            this.zzn = zzbjjVar5;
            zzr(zzbjjVar5, new zzbwr(this, this));
        } else if (zzbjjVar4 == zzbjj.CONNECTING || zzbjjVar4 == zzbjj.TRANSIENT_FAILURE) {
            zzt();
            zzd();
        }
        return zzbng.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzb(zzbng zzbngVar) {
        if (this.zzn == zzbjj.SHUTDOWN) {
            return;
        }
        Map map = this.zzi;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((zzbws) it.next()).zza().zzb();
        }
        map.clear();
        this.zzj.zzg(k6.I());
        zzbjj zzbjjVar = zzbjj.TRANSIENT_FAILURE;
        this.zzn = zzbjjVar;
        zzr(zzbjjVar, new zzbwp(zzble.zzb(zzbngVar)));
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzc() {
        Map map = this.zzi;
        zzf.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer", "shutdown", "Shutting down, currently have {} subchannels created", Integer.valueOf(map.size()));
        zzbjj zzbjjVar = zzbjj.SHUTDOWN;
        this.zzn = zzbjjVar;
        this.zzo = zzbjjVar;
        zzt();
        zzbnn zzbnnVar = this.zzq;
        if (zzbnnVar != null) {
            zzbnnVar.zza();
            this.zzq = null;
        }
        this.zzs = null;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((zzbws) it.next()).zza().zzb();
        }
        map.clear();
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzd() {
        zzbwm zzbwmVar = this.zzj;
        if (!zzbwmVar.zza() || this.zzn == zzbjj.SHUTDOWN) {
            return;
        }
        Map map = this.zzi;
        SocketAddress socketAddressZzd = zzbwmVar.zzd();
        zzbws zzbwsVar = (zzbws) map.get(socketAddressZzd);
        if (zzbwsVar == null) {
            zzbik zzbikVarZze = zzbwmVar.zze();
            zzbwk zzbwkVar = new zzbwk(this, null);
            zzblc zzblcVar = this.zzh;
            zzbkx zzbkxVarZzd = zzbkz.zzd();
            zzbkxVarZzd.zzb(w7.t(new zzbjw(Collections.singletonList(socketAddressZzd), zzbikVarZze)));
            zzbkxVarZzd.zza(zzbll.zzb, zzbwkVar);
            zzbkxVarZzd.zza(zzbll.zzc, Boolean.valueOf(this.zzr));
            zzbli zzbliVarZza = zzblcVar.zza(zzbkxVarZzd.zzc());
            final zzbws zzbwsVar2 = new zzbws(zzbliVarZza, zzbjj.IDLE);
            zzbwkVar.zzb(zzbwsVar2);
            map.put(socketAddressZzd, zzbwsVar2);
            zzbik zzbikVarZzb = ((zzbvg) zzbliVarZza).zza.zzb();
            if (this.zzp || zzbikVarZzb.zza(zzbll.zzd) == null) {
                zzbwsVar2.zzi(zzbjk.zza(zzbjj.READY));
            }
            zzbliVarZza.zza(new zzblk() { // from class: com.google.android.libraries.places.internal.zzbwn
                @Override // com.google.android.libraries.places.internal.zzblk
                public final /* synthetic */ void zza(zzbjk zzbjkVar) {
                    this.zza.zzf(zzbwsVar2, zzbjkVar);
                }
            });
            zzbwsVar = zzbwsVar2;
        }
        int iOrdinal = zzbwsVar.zzb().ordinal();
        if (iOrdinal == 0) {
            zzs();
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return;
            }
            zzbwsVar.zzf().zzc();
            zzbwsVar.zzd(zzbjj.CONNECTING);
            zzs();
            return;
        }
        if (!this.zzr) {
            zzbwmVar.zzb();
            zzd();
        } else if (!zzbwmVar.zza()) {
            zzp();
        } else {
            zzbwsVar.zzf().zzc();
            zzbwsVar.zzd(zzbjj.CONNECTING);
        }
    }

    final /* synthetic */ void zzf(zzbws zzbwsVar, zzbjk zzbjkVar) {
        zzbli zzbliVarZzf = zzbwsVar.zzf();
        zzbjj zzbjjVarZzc = zzbjkVar.zzc();
        Map map = this.zzi;
        if (zzbwsVar == map.get(zzu(zzbliVarZzf)) && zzbjjVarZzc != zzbjj.SHUTDOWN) {
            zzbjj zzbjjVar = zzbjj.IDLE;
            if (zzbjjVarZzc == zzbjjVar && zzbwsVar.zzg() == zzbjj.READY) {
                this.zzh.zzc();
            }
            zzbwsVar.zzd(zzbjjVarZzc);
            zzbjj zzbjjVar2 = this.zzn;
            zzbjj zzbjjVar3 = zzbjj.TRANSIENT_FAILURE;
            if (zzbjjVar2 == zzbjjVar3 || this.zzo == zzbjjVar3) {
                if (zzbjjVarZzc == zzbjj.CONNECTING) {
                    return;
                }
                if (zzbjjVarZzc == zzbjjVar) {
                    zzd();
                    return;
                }
            }
            int iOrdinal = zzbjjVarZzc.ordinal();
            if (iOrdinal == 0) {
                zzbjj zzbjjVar4 = zzbjj.CONNECTING;
                this.zzn = zzbjjVar4;
                zzr(zzbjjVar4, new zzbwp(zzble.zzd()));
                return;
            }
            if (iOrdinal == 1) {
                zzbnn zzbnnVar = this.zzq;
                if (zzbnnVar != null) {
                    zzbnnVar.zza();
                    this.zzq = null;
                }
                this.zzs = null;
                zzt();
                for (zzbws zzbwsVar2 : map.values()) {
                    if (!zzbwsVar2.zza().equals(zzbwsVar.zzf())) {
                        zzbwsVar2.zza().zzb();
                    }
                }
                map.clear();
                zzbjj zzbjjVar5 = zzbjj.READY;
                zzbwsVar.zzd(zzbjjVar5);
                map.put(zzu(zzbwsVar.zzf()), zzbwsVar);
                this.zzj.zzh(zzu(zzbwsVar.zzf()));
                this.zzn = zzbjjVar5;
                zzg(zzbwsVar);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(zzbjjVarZzc)));
                }
                this.zzj.zzc();
                this.zzn = zzbjjVar;
                zzr(zzbjjVar, new zzbwr(this, this));
                return;
            }
            zzbwm zzbwmVar = this.zzj;
            if (zzbwmVar.zza() && map.get(zzbwmVar.zzd()) == zzbwsVar) {
                if (zzbwmVar.zzb()) {
                    zzt();
                    zzd();
                } else if (map.size() >= zzbwmVar.zzi()) {
                    zzp();
                } else {
                    zzbwmVar.zzc();
                    zzd();
                }
            }
            if (map.size() >= zzbwmVar.zzi()) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    if (!((zzbws) it.next()).zzc()) {
                        return;
                    }
                }
                this.zzn = zzbjjVar3;
                zzr(zzbjjVar3, new zzbwp(zzble.zzb(zzbjkVar.zzd())));
                int i10 = this.zzk + 1;
                this.zzk = i10;
                if (i10 >= zzbwmVar.zzi() || this.zzl) {
                    this.zzl = false;
                    this.zzk = 0;
                    this.zzh.zzc();
                }
            }
        }
    }

    final /* synthetic */ zzblc zzi() {
        return this.zzh;
    }

    final /* synthetic */ Map zzj() {
        return this.zzi;
    }

    final /* synthetic */ zzbwm zzk() {
        return this.zzj;
    }

    final /* synthetic */ void zzl(zzbnn zzbnnVar) {
        this.zzm = null;
    }

    final /* synthetic */ boolean zzm() {
        return this.zzp;
    }

    final /* synthetic */ void zzn(zzbnn zzbnnVar) {
        this.zzq = null;
    }
}