package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.base.q0;
import com.google.common.base.s0;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import tb.h;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
final class zzbtr implements zzbkp, zzbzx {
    private final zzbkq zza;
    private final String zzb;
    private final String zzc;
    private final zzbtk zzd;
    private final zzbph zze;
    private final ScheduledExecutorService zzf;
    private final zzbkj zzg;
    private final zzbos zzh;
    private final zzbir zzi;
    private final boolean zzj;
    private final List zzk;
    private final zzbno zzl;
    private final zzbtl zzm;
    private volatile List zzn;
    private final q0 zzo;

    @h
    private zzbnn zzp;

    @h
    private zzbnn zzq;

    @h
    private zzbvu zzr;

    @h
    private zzbpr zzu;

    @h
    private volatile zzbvu zzv;
    private zzbng zzx;
    private volatile zzbik zzy;
    private zzbry zzz;
    private final Collection zzs = new ArrayList();
    private final zzbsv zzt = new zzbsy(this);
    private volatile zzbjk zzw = zzbjk.zza(zzbjj.IDLE);

    zzbtr(zzbkz zzbkzVar, String str, String str2, zzbrx zzbrxVar, zzbph zzbphVar, ScheduledExecutorService scheduledExecutorService, s0 s0Var, zzbno zzbnoVar, zzbtk zzbtkVar, zzbkj zzbkjVar, zzbos zzbosVar, zzbou zzbouVar, zzbkq zzbkqVar, zzbir zzbirVar, List list) {
        List listZza = zzbkzVar.zza();
        j0.F(listZza, "addressGroups");
        j0.e(!listZza.isEmpty(), "addressGroups is empty");
        zzL(listZza, "addressGroups contains null entry");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listZza));
        this.zzn = listUnmodifiableList;
        this.zzm = new zzbtl(listUnmodifiableList);
        this.zzb = str;
        this.zzc = str2;
        this.zze = zzbphVar;
        this.zzf = scheduledExecutorService;
        this.zzo = (q0) s0Var.get();
        this.zzl = zzbnoVar;
        this.zzd = zzbtkVar;
        this.zzg = zzbkjVar;
        this.zzh = zzbosVar;
        j0.F(zzbouVar, "channelTracer");
        j0.F(zzbkqVar, "logId");
        this.zza = zzbkqVar;
        j0.F(zzbirVar, "channelLogger");
        this.zzi = zzbirVar;
        this.zzk = list;
        this.zzj = ((Boolean) zzbkzVar.zzc(zzbll.zzc)).booleanValue();
    }

    private final void zzK(zzbjk zzbjkVar) {
        this.zzl.zzc();
        if (this.zzw.zzc() != zzbjkVar.zzc()) {
            j0.x0(this.zzw.zzc() != zzbjj.SHUTDOWN, "Cannot transition out of SHUTDOWN to %s", zzbjkVar.zzc());
            if (this.zzj && zzbjkVar.zzc() == zzbjj.TRANSIENT_FAILURE) {
                this.zzw = zzbjk.zza(zzbjj.IDLE);
            } else {
                this.zzw = zzbjkVar;
            }
            ((zzbve) this.zzd).zza.zza(zzbjkVar);
        }
    }

    private static void zzL(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j0.F(it.next(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzM(zzbng zzbngVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(zzbngVar.zzg());
        if (zzbngVar.zzh() != null) {
            sb2.append("(");
            sb2.append(zzbngVar.zzh());
            sb2.append(")");
        }
        if (zzbngVar.zzi() != null) {
            sb2.append("[");
            sb2.append(zzbngVar.zzi());
            sb2.append("]");
        }
        return sb2.toString();
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.e("logId", this.zza.zzc());
        bVarC.f("addressGroups", this.zzn);
        return bVarC.toString();
    }

    final /* synthetic */ zzbpr zzA() {
        return this.zzu;
    }

    final /* synthetic */ void zzB(zzbpr zzbprVar) {
        this.zzu = null;
    }

    final /* synthetic */ zzbvu zzC() {
        return this.zzv;
    }

    final /* synthetic */ void zzD(zzbvu zzbvuVar) {
        this.zzv = zzbvuVar;
    }

    final /* synthetic */ zzbjk zzE() {
        return this.zzw;
    }

    final /* synthetic */ zzbng zzF() {
        return this.zzx;
    }

    final /* synthetic */ void zzG(zzbng zzbngVar) {
        this.zzx = zzbngVar;
    }

    final /* synthetic */ void zzH(zzbik zzbikVar) {
        this.zzy = zzbikVar;
    }

    final /* synthetic */ void zzI(zzbry zzbryVar) {
        this.zzz = null;
    }

    @Override // com.google.android.libraries.places.internal.zzbzx
    public final zzbpf zza() {
        zzbvu zzbvuVar = this.zzv;
        if (zzbvuVar != null) {
            return zzbvuVar;
        }
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzb(new zzbta(this));
        zzbnoVar.zza();
        return null;
    }

    public final void zzb(List list) {
        j0.F(list, "newAddressGroups");
        zzL(list, "newAddressGroups contains null entry");
        j0.e(!list.isEmpty(), "newAddressGroups is empty");
        zzbtc zzbtcVar = new zzbtc(this, Collections.unmodifiableList(new ArrayList(list)));
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzb(zzbtcVar);
        zzbnoVar.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbkv
    public final zzbkq zzc() {
        return this.zza;
    }

    public final void zzd(zzbng zzbngVar) {
        zzbtd zzbtdVar = new zzbtd(this, zzbngVar);
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzb(zzbtdVar);
        zzbnoVar.zza();
    }

    final void zze(zzbng zzbngVar) {
        zzd(zzbngVar);
        zzbtg zzbtgVar = new zzbtg(this, zzbngVar);
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzb(zzbtgVar);
        zzbnoVar.zza();
    }

    final /* synthetic */ void zzf() {
        zzbke zzbkeVar;
        this.zzl.zzc();
        j0.h0(this.zzp == null, "Should have no reconnectTask scheduled");
        zzbtl zzbtlVar = this.zzm;
        if (zzbtlVar.zzb()) {
            q0 q0Var = this.zzo;
            q0Var.j();
            q0Var.k();
        }
        SocketAddress socketAddressZze = zzbtlVar.zze();
        byte[] bArr = null;
        if (socketAddressZze instanceof zzbke) {
            zzbke zzbkeVar2 = (zzbke) socketAddressZze;
            zzbkeVar = zzbkeVar2;
            socketAddressZze = zzbkeVar2.zzd();
        } else {
            zzbkeVar = null;
        }
        zzbik zzbikVarZzf = zzbtlVar.zzf();
        String str = (String) zzbikVarZzf.zza(zzbjw.zza);
        zzbpg zzbpgVar = new zzbpg();
        if (str == null) {
            str = this.zzb;
        }
        zzbpgVar.zzb(str);
        zzbpgVar.zzd(zzbikVarZzf);
        zzbpgVar.zzf(this.zzc);
        zzbpgVar.zzh(zzbkeVar);
        zzbtq zzbtqVar = new zzbtq();
        zzbtqVar.zza = this.zza;
        zzbtj zzbtjVar = new zzbtj(this.zze.zza(socketAddressZze, zzbpgVar, zzbtqVar), this.zzh, bArr);
        zzbtqVar.zza = zzbtjVar.zzc();
        this.zzg.zzd(zzbtjVar);
        this.zzu = zzbtjVar;
        this.zzs.add(zzbtjVar);
        zzbtjVar.zzao(new zzbtp(this, zzbtjVar));
        this.zzi.zzb(2, "Started transport {0}", zzbtqVar.zza);
    }

    final /* synthetic */ void zzg(zzbng zzbngVar) {
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzc();
        zzK(zzbjk.zzb(zzbngVar));
        if (this.zzj) {
            return;
        }
        if (this.zzz == null) {
            this.zzz = new zzbry();
        }
        long jZza = this.zzz.zza();
        q0 q0Var = this.zzo;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jG = jZza - q0Var.g(timeUnit);
        this.zzi.zzb(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", zzM(zzbngVar), Long.valueOf(jG));
        j0.h0(this.zzp == null, "previous reconnectTask is not done");
        this.zzp = zzbnoVar.zzd(new zzbsz(this), jG, timeUnit, this.zzf);
    }

    final /* synthetic */ void zzh(zzbjj zzbjjVar) {
        this.zzl.zzc();
        zzK(zzbjk.zza(zzbjjVar));
    }

    final /* synthetic */ void zzi() {
        zzbte zzbteVar = new zzbte(this);
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzb(zzbteVar);
        zzbnoVar.zza();
    }

    final /* synthetic */ void zzj(zzbpr zzbprVar, boolean z10) {
        zzbtf zzbtfVar = new zzbtf(this, zzbprVar, z10);
        zzbno zzbnoVar = this.zzl;
        zzbnoVar.zzb(zzbtfVar);
        zzbnoVar.zza();
    }

    final /* synthetic */ void zzk() {
        this.zzl.zzc();
        zzbnn zzbnnVar = this.zzp;
        if (zzbnnVar != null) {
            zzbnnVar.zza();
            this.zzp = null;
            this.zzz = null;
        }
    }

    final /* synthetic */ zzbtk zzl() {
        return this.zzd;
    }

    final /* synthetic */ ScheduledExecutorService zzm() {
        return this.zzf;
    }

    final /* synthetic */ zzbkj zzn() {
        return this.zzg;
    }

    final /* synthetic */ zzbir zzo() {
        return this.zzi;
    }

    final /* synthetic */ List zzp() {
        return this.zzk;
    }

    final /* synthetic */ zzbno zzq() {
        return this.zzl;
    }

    final /* synthetic */ zzbtl zzr() {
        return this.zzm;
    }

    final /* synthetic */ void zzs(List list) {
        this.zzn = list;
    }

    final /* synthetic */ void zzt(zzbnn zzbnnVar) {
        this.zzp = null;
    }

    final /* synthetic */ zzbnn zzu() {
        return this.zzq;
    }

    final /* synthetic */ void zzv(zzbnn zzbnnVar) {
        this.zzq = zzbnnVar;
    }

    final /* synthetic */ zzbvu zzw() {
        return this.zzr;
    }

    final /* synthetic */ void zzx(zzbvu zzbvuVar) {
        this.zzr = zzbvuVar;
    }

    final /* synthetic */ Collection zzy() {
        return this.zzs;
    }

    final /* synthetic */ zzbsv zzz() {
        return this.zzt;
    }
}