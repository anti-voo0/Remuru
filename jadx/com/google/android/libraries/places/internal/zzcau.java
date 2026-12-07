package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcau extends zzbst implements zzcbo {
    final /* synthetic */ zzcav zza;
    private final int zzb;
    private final Object zzc;
    private List zzd;
    private final zzceu zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private final zzcak zzk;
    private final zzcbs zzl;
    private final zzcbe zzm;
    private boolean zzn;
    private final zzcem zzo;
    private zzcbp zzp;
    private int zzq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcau(zzcav zzcavVar, int i10, zzbzr zzbzrVar, Object obj, zzcak zzcakVar, zzcbs zzcbsVar, zzcbe zzcbeVar, int i11, String str, zzbio zzbioVar) {
        super(i10, zzbzrVar, zzcavVar.zzo(), zzbioVar);
        Objects.requireNonNull(zzcavVar);
        this.zza = zzcavVar;
        this.zze = new zzceu();
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzn = true;
        this.zzq = -1;
        j0.F(obj, "lock");
        this.zzc = obj;
        this.zzk = zzcakVar;
        this.zzl = zzcbsVar;
        this.zzm = zzcbeVar;
        this.zzi = i11;
        this.zzj = i11;
        this.zzb = i11;
        this.zzo = zzcel.zza(str);
    }

    private final void zzP(zzbng zzbngVar, boolean z10, zzbma zzbmaVar) throws EOFException {
        if (this.zzh) {
            return;
        }
        this.zzh = true;
        if (!this.zzn) {
            this.zzm.zzn(this.zzq, zzbngVar, zzbpd.PROCESSED, z10, zzcck.CANCEL, zzbmaVar);
            return;
        }
        this.zzm.zzj(this.zza);
        this.zzd = null;
        zzceu zzceuVar = this.zze;
        zzceuVar.zzt(zzceuVar.zzb());
        this.zzn = false;
        if (zzbmaVar == null) {
            zzbmaVar = new zzbma();
        }
        zzg(zzbngVar, zzbpd.PROCESSED, true, zzbmaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbvv
    public final void zzD(int i10) {
        int i11 = this.zzj - i10;
        this.zzj = i11;
        int i12 = this.zzb;
        if (i11 <= i12 * 0.5f) {
            int i13 = i12 - i11;
            this.zzi += i13;
            this.zzj = i11 + i13;
            this.zzk.zzk(this.zzq, i13);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbvv
    public final void zzE(Throwable th) throws EOFException {
        zzP(zzbng.zzb(th), true, new zzbma());
    }

    public final void zzF(int i10) {
        j0.n0(this.zzq == -1, "the stream has been started with id %s", i10);
        this.zzq = i10;
        zzcbs zzcbsVar = this.zzl;
        this.zzp = zzcbsVar.zze(this, i10);
        zzcav zzcavVar = this.zza;
        zzcau zzcauVarZzJ = zzcavVar.zzJ();
        zzcauVarZzJ.zzr();
        zzcauVarZzJ.zzu().zza();
        if (this.zzn) {
            this.zzk.zzf(false, false, this.zzq, 0, this.zzd);
            zzcavVar.zzH().zzb();
            this.zzd = null;
            zzceu zzceuVar = this.zze;
            if (zzceuVar.zzb() > 0) {
                zzcbsVar.zzc(this.zzf, this.zzp, zzceuVar, this.zzg);
            }
            this.zzn = false;
        }
    }

    public final void zzG(List list, boolean z10) {
        if (z10) {
            zzC(zzcbt.zzb(list));
        } else {
            zzA(zzcbt.zza(list));
        }
    }

    public final void zzH(zzceu zzceuVar, boolean z10, int i10) {
        int iZzb = this.zzi - (((int) zzceuVar.zzb()) + i10);
        this.zzi = iZzb;
        this.zzj -= i10;
        if (iZzb >= 0) {
            zzB(new zzcbk(zzceuVar), z10);
        } else {
            this.zzk.zzb(this.zzq, zzcck.FLOW_CONTROL_ERROR);
            this.zzm.zzn(this.zzq, zzbng.zzh.zze("Received data size exceeded our receiving window size"), zzbpd.PROCESSED, false, null, null);
        }
    }

    final zzcem zzI() {
        return this.zzo;
    }

    final int zzJ() {
        return this.zzq;
    }

    final zzcbp zzK() {
        zzcbp zzcbpVar;
        synchronized (this.zzc) {
            zzcbpVar = this.zzp;
        }
        return zzcbpVar;
    }

    final /* synthetic */ void zzL(zzbng zzbngVar, boolean z10, zzbma zzbmaVar) throws EOFException {
        zzP(zzbngVar, true, null);
    }

    final /* synthetic */ void zzM(zzceu zzceuVar, boolean z10, boolean z11) {
        if (this.zzh) {
            return;
        }
        if (!this.zzn) {
            j0.h0(this.zzq != -1, "streamId should be set");
            this.zzl.zzc(z10, this.zzp, zzceuVar, z11);
        } else {
            this.zze.zzc(zzceuVar, (int) zzceuVar.zzb());
            this.zzf |= z10;
            this.zzg |= z11;
        }
    }

    final /* synthetic */ void zzN(zzbma zzbmaVar, String str) {
        zzcbe zzcbeVar = this.zzm;
        boolean zZzh = zzcbeVar.zzh();
        zzcco zzccoVar = zzcam.zza;
        j0.F(zzbmaVar, "headers");
        j0.F(str, "defaultPath");
        zzcav zzcavVar = this.zza;
        String strZzI = zzcavVar.zzI();
        j0.F(strZzI, "authority");
        zzbmaVar.zzd(zzbsq.zzg);
        zzbmaVar.zzd(zzbsq.zzh);
        zzblw zzblwVar = zzbsq.zzi;
        zzbmaVar.zzd(zzblwVar);
        ArrayList arrayList = new ArrayList(zzbks.zzd(zzbmaVar) + 7);
        if (zZzh) {
            arrayList.add(zzcam.zzb);
        } else {
            arrayList.add(zzccoVar);
        }
        arrayList.add(zzcam.zzc);
        String strZzG = zzcavVar.zzG();
        zzcey zzceyVar = zzcco.zze;
        zzcey zzceyVar2 = zzcey.zza;
        arrayList.add(new zzcco(zzceyVar, zzcex.zza(strZzI)));
        arrayList.add(new zzcco(zzcco.zzc, zzcex.zza(str)));
        arrayList.add(new zzcco(zzblwVar.zzd(), strZzG));
        arrayList.add(zzcam.zze);
        arrayList.add(zzcam.zzf);
        byte[][] bArrZza = zzbzw.zza(zzbmaVar);
        for (int i10 = 0; i10 < bArrZza.length; i10 += 2) {
            zzcey zzceyVarZzb = zzcex.zzb(bArrZza[i10]);
            if (zzceyVarZzb.zza().length != 0 && zzceyVarZzb.zza()[0] != 58) {
                arrayList.add(new zzcco(zzceyVarZzb, zzcex.zzb(bArrZza[i10 + 1])));
            }
        }
        this.zzd = arrayList;
        zzcbeVar.zzi(zzcavVar, zzcavVar.zzI());
    }

    final /* synthetic */ Object zzO() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbnw, com.google.android.libraries.places.internal.zzbvv
    public final void zzb(boolean z10) {
        if (zzc()) {
            this.zzm.zzn(this.zzq, null, zzbpd.PROCESSED, false, null, null);
        } else {
            this.zzm.zzn(this.zzq, null, zzbpd.PROCESSED, false, zzcck.CANCEL, null);
        }
        super.zzb(z10);
    }

    @Override // com.google.android.libraries.places.internal.zzbod
    public final void zzy(Runnable runnable) {
        synchronized (this.zzc) {
            runnable.run();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbst
    protected final void zzz(zzbng zzbngVar, boolean z10, zzbma zzbmaVar) throws EOFException {
        zzP(zzbngVar, false, zzbmaVar);
    }
}