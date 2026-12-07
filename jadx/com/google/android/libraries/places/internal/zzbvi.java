package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.annotations.e;
import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.base.q0;
import com.google.common.base.s0;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import tb.h;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
final class zzbvi extends zzblq implements zzbkp {

    @e
    static final Logger zza = Logger.getLogger(zzbvi.class.getName());
    private static final zzbit zzaj;

    @e
    static final zzbng zzb;

    @e
    static final zzbng zzc;

    @e
    static final zzbng zzd;
    private static final zzbvs zzg;
    private static final zzbkm zzh;
    private static final zzbld zzi;
    private final zzbip zzA;
    private final List zzB;

    @h
    private final String zzC;
    private zzbmq zzD;
    private boolean zzE;

    @h
    private zzbuq zzF;
    private boolean zzG;
    private final Set zzH;

    @h
    private Collection zzI;
    private final Object zzJ;
    private final Set zzK;
    private final zzbqs zzL;
    private final zzbvh zzM;
    private final AtomicBoolean zzN;
    private boolean zzO;
    private boolean zzP;
    private volatile boolean zzQ;
    private final CountDownLatch zzR;
    private final zzbor zzS;
    private final zzbos zzT;
    private final zzbou zzU;
    private final zzbir zzV;
    private final zzbkj zzW;
    private final zzbvc zzX;
    private zzbvs zzY;
    private boolean zzZ;
    private final boolean zzaa;
    private final zzbyf zzab;
    private final long zzac;
    private final long zzad;
    private final boolean zzae;
    private final zzbvt zzaf;
    private final zzbui zzag;
    private final zzbxm zzah;
    private final zzbmh zzai;
    private int zzak;
    private final zzbrx zzal;

    @e
    final zzbno zze;

    @e
    final zzbsv zzf;
    private final zzbkq zzj;
    private final String zzk;
    private final URI zzl;
    private final zzbmr zzm;
    private final zzbmj zzn;
    private final zzbom zzo;
    private final zzbph zzp;
    private final zzbvd zzq;
    private final Executor zzr;
    private final zzbwf zzs;
    private final zzbum zzt;
    private final zzbum zzu;
    private final zzbzv zzv;
    private final zzbju zzw;
    private final s0 zzx;
    private final long zzy;
    private final zzbpt zzz;

    static {
        zzbng zzbngVar = zzbng.zzi;
        zzb = zzbngVar.zze("Channel shutdownNow invoked");
        zzc = zzbngVar.zze("Channel shutdown invoked");
        zzd = zzbngVar.zze("Subchannel shutdown invoked");
        zzg = new zzbvs(null, new HashMap(), new HashMap(), null, null, null);
        zzh = new zzbtz();
        zzi = new zzbue();
        zzaj = new zzbug();
    }

    zzbvi(zzbvn zzbvnVar, zzbph zzbphVar, URI uri, zzbmr zzbmrVar, zzbrx zzbrxVar, zzbwf zzbwfVar, s0 s0Var, List list, zzbzv zzbzvVar) {
        zzbno zzbnoVar = new zzbno(new zzbuf(this));
        this.zze = zzbnoVar;
        this.zzz = new zzbpt();
        this.zzH = new HashSet(16, 0.75f);
        this.zzJ = new Object();
        this.zzK = new HashSet(1, 0.75f);
        byte[] bArr = null;
        this.zzM = new zzbvh(this, bArr);
        this.zzN = new AtomicBoolean(false);
        this.zzR = new CountDownLatch(1);
        this.zzak = 1;
        this.zzY = zzg;
        this.zzZ = false;
        this.zzab = new zzbyf();
        int i10 = zzbjr.zza;
        zzbul zzbulVar = new zzbul(this, bArr);
        this.zzaf = zzbulVar;
        this.zzf = new zzbun(this, bArr);
        this.zzag = new zzbui(this, bArr);
        String str = zzbvnVar.zzh;
        j0.F(str, "target");
        this.zzk = str;
        zzbkq zzbkqVarZzb = zzbkq.zzb("Channel", str);
        this.zzj = zzbkqVarZzb;
        j0.F(zzbzvVar, "timeProvider");
        this.zzv = zzbzvVar;
        zzbwf zzbwfVar2 = zzbvnVar.zzd;
        j0.F(zzbwfVar2, "executorPool");
        zzbwf zzbwfVar3 = zzbwfVar2;
        this.zzs = zzbwfVar3;
        Executor executor = (Executor) zzbwfVar3.zza();
        j0.F(executor, "executor");
        Executor executor2 = executor;
        this.zzr = executor2;
        zzbwf zzbwfVar4 = zzbvnVar.zze;
        j0.F(zzbwfVar4, "offloadExecutorPool");
        zzbum zzbumVar = new zzbum(zzbwfVar4);
        this.zzu = zzbumVar;
        zzboq zzboqVar = new zzboq(zzbphVar, null, zzbumVar);
        this.zzp = zzboqVar;
        new zzboq(zzbphVar, null, zzbumVar);
        zzbvd zzbvdVar = new zzbvd(zzboqVar.zzb(), null);
        this.zzq = zzbvdVar;
        zzbou zzbouVar = new zzbou(zzbkqVarZzb, 0, zzbzvVar.zza(), v0.a(new StringBuilder(String.valueOf(str).length() + 14), "Channel for '", str, "'"));
        this.zzU = zzbouVar;
        zzbot zzbotVar = new zzbot(zzbouVar, zzbzvVar);
        this.zzV = zzbotVar;
        zzbmy zzbmyVar = zzbsq.zzk;
        this.zzae = true;
        zzbom zzbomVar = new zzbom(zzblp.zza(), zzbvnVar.zzj);
        this.zzo = zzbomVar;
        j0.F(uri, "targetUri");
        this.zzl = uri;
        j0.F(zzbmrVar, "nameResolverProvider");
        this.zzm = zzbmrVar;
        zzbzc zzbzcVar = new zzbzc(true, 5, 5, zzbomVar);
        zzbwd zzbwdVar = new zzbwd(zzbvnVar.zzo, zzbmg.zza());
        this.zzai = zzbwdVar;
        zzbmi zzbmiVarZzg = zzbmj.zzg();
        zzbvnVar.zzc();
        zzbmiVarZzg.zza(443);
        zzbmiVarZzg.zzb(zzbmyVar);
        zzbmiVarZzg.zzc(zzbnoVar);
        zzbmiVarZzg.zzd(zzbvdVar);
        zzbmiVarZzg.zze(zzbzcVar);
        zzbmiVarZzg.zzf(zzbotVar);
        zzbmiVarZzg.zzg(zzbumVar);
        zzbmiVarZzg.zzh(zzbwdVar);
        zzbmiVarZzg.zzi(zzbvnVar.zzf);
        zzbmj zzbmjVarZzj = zzbmiVarZzg.zzj();
        this.zzn = zzbmjVarZzj;
        this.zzD = zzf(uri, null, zzbmrVar, zzbmjVarZzj);
        j0.F(zzbwfVar, "balancerRpcExecutorPool");
        this.zzt = new zzbum(zzbwfVar);
        zzbqs zzbqsVar = new zzbqs(executor2, zzbnoVar);
        this.zzL = zzbqsVar;
        zzbqsVar.zzao(zzbulVar);
        this.zzal = zzbrxVar;
        this.zzaa = true;
        zzbvc zzbvcVar = new zzbvc(this, this.zzD.zza(), null);
        this.zzX = zzbvcVar;
        this.zzA = zzbiw.zza(zzbvcVar, list);
        this.zzB = new ArrayList(zzbvnVar.zzg);
        j0.F(s0Var, "stopwatchSupplier");
        this.zzx = s0Var;
        long j10 = zzbvnVar.zzm;
        if (j10 == -1) {
            this.zzy = -1L;
        } else {
            j0.p(j10 >= zzbvn.zzb, "invalid idleTimeoutMillis %s", j10);
            this.zzy = zzbvnVar.zzm;
        }
        this.zzah = new zzbxm(new zzbuo(this, null), zzbnoVar, zzboqVar.zzb(), q0.e());
        zzbju zzbjuVar = zzbvnVar.zzk;
        j0.F(zzbjuVar, "decompressorRegistry");
        this.zzw = zzbjuVar;
        j0.F(zzbvnVar.zzl, "compressorRegistry");
        this.zzC = zzbvnVar.zzi;
        this.zzad = 16777216L;
        this.zzac = 1048576L;
        zzbub zzbubVar = new zzbub(this, zzbzvVar);
        this.zzS = zzbubVar;
        this.zzT = zzbubVar.zza();
        zzbkj zzbkjVar = zzbvnVar.zzn;
        zzbkjVar.getClass();
        this.zzW = zzbkjVar;
        zzbkjVar.zzc(this);
    }

    private final void zzam(boolean z10) {
        this.zze.zzc();
        if (z10) {
            j0.h0(this.zzE, "nameResolver is not started");
            j0.h0(this.zzF != null, "lbHelper is null");
        }
        zzbmq zzbmqVar = this.zzD;
        if (zzbmqVar != null) {
            zzbmqVar.zzc();
            this.zzE = false;
            if (z10) {
                this.zzD = zzf(this.zzl, null, this.zzm, this.zzn);
            } else {
                this.zzD = null;
            }
        }
        zzbuq zzbuqVar = this.zzF;
        if (zzbuqVar != null) {
            zzbuqVar.zza.zzb();
            this.zzF = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzan, reason: merged with bridge method [inline-methods] */
    public final void zzm() {
        long j10 = this.zzy;
        if (j10 == -1) {
            return;
        }
        this.zzah.zza(j10, TimeUnit.MILLISECONDS);
    }

    @e
    static zzbmq zzf(URI uri, @h String str, zzbmr zzbmrVar, zzbmj zzbmjVar) {
        zzbmq zzbmqVarZza = zzbmrVar.zza(uri, zzbmjVar);
        if (zzbmqVarZza != null) {
            return new zzbzb(zzbmqVarZza, new zzboo(new zzbrx(), zzbmjVar.zzd(), zzbmjVar.zzc()), zzbmjVar.zzc());
        }
        throw new IllegalArgumentException("cannot create a NameResolver for ".concat(String.valueOf(uri)));
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.e("logId", this.zzj.zzc());
        bVarC.f("target", this.zzk);
        return bVarC.toString();
    }

    final /* synthetic */ zzbpt zzA() {
        return this.zzz;
    }

    final /* synthetic */ List zzB() {
        return this.zzB;
    }

    final /* synthetic */ String zzC() {
        return this.zzC;
    }

    final /* synthetic */ zzbmq zzD() {
        return this.zzD;
    }

    final /* synthetic */ zzbuq zzE() {
        return this.zzF;
    }

    final /* synthetic */ boolean zzF() {
        return this.zzG;
    }

    final /* synthetic */ Set zzG() {
        return this.zzH;
    }

    final /* synthetic */ Collection zzH() {
        return this.zzI;
    }

    final /* synthetic */ void zzI(Collection collection) {
        this.zzI = collection;
    }

    final /* synthetic */ Object zzJ() {
        return this.zzJ;
    }

    final /* synthetic */ zzbqs zzK() {
        return this.zzL;
    }

    final /* synthetic */ zzbvh zzL() {
        return this.zzM;
    }

    final /* synthetic */ AtomicBoolean zzM() {
        return this.zzN;
    }

    final /* synthetic */ boolean zzN() {
        return this.zzO;
    }

    final /* synthetic */ void zzO(boolean z10) {
        this.zzO = true;
    }

    final /* synthetic */ boolean zzP() {
        return this.zzP;
    }

    final /* synthetic */ void zzQ(boolean z10) {
        this.zzP = true;
    }

    final /* synthetic */ boolean zzR() {
        return this.zzQ;
    }

    final /* synthetic */ zzbor zzS() {
        return this.zzS;
    }

    final /* synthetic */ zzbos zzT() {
        return this.zzT;
    }

    final /* synthetic */ zzbou zzU() {
        return this.zzU;
    }

    final /* synthetic */ zzbir zzV() {
        return this.zzV;
    }

    final /* synthetic */ zzbkj zzW() {
        return this.zzW;
    }

    final /* synthetic */ zzbvc zzX() {
        return this.zzX;
    }

    final /* synthetic */ zzbvs zzY() {
        return this.zzY;
    }

    final /* synthetic */ void zzZ(zzbvs zzbvsVar) {
        this.zzY = zzbvsVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar) {
        return this.zzA.zza(zzbmfVar, zzbioVar);
    }

    final /* synthetic */ boolean zzaa() {
        return this.zzZ;
    }

    final /* synthetic */ void zzab(boolean z10) {
        this.zzZ = true;
    }

    final /* synthetic */ boolean zzac() {
        return this.zzaa;
    }

    final /* synthetic */ zzbyf zzad() {
        return this.zzab;
    }

    final /* synthetic */ long zzae() {
        return this.zzac;
    }

    final /* synthetic */ long zzaf() {
        return this.zzad;
    }

    final /* synthetic */ boolean zzag() {
        return this.zzae;
    }

    final /* synthetic */ zzbui zzah() {
        return this.zzag;
    }

    final /* synthetic */ int zzaj() {
        return this.zzak;
    }

    final /* synthetic */ void zzak(int i10) {
        this.zzak = i10;
    }

    final /* synthetic */ zzbrx zzal() {
        return this.zzal;
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final String zzb() {
        return this.zzA.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbkv
    public final zzbkq zzc() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzblq
    public final /* bridge */ /* synthetic */ zzblq zzd() {
        zzg();
        return this;
    }

    @e
    final void zze() {
        this.zze.zzc();
        if (this.zzN.get() || this.zzG) {
            return;
        }
        if (this.zzf.zzb()) {
            this.zzah.zzb(false);
        } else {
            zzm();
        }
        if (this.zzF == null) {
            this.zzV.zza(2, "Exiting idle mode");
            zzbuq zzbuqVar = new zzbuq(this, null);
            zzbuqVar.zza = new zzboh(this.zzo, zzbuqVar);
            this.zzF = zzbuqVar;
            this.zzz.zza(zzbjj.CONNECTING);
            this.zzD.zzb(new zzbus(this, zzbuqVar, this.zzD));
            this.zzE = true;
        }
    }

    public final zzbvi zzg() {
        zzbir zzbirVar = this.zzV;
        zzbirVar.zza(1, "shutdownNow() called");
        zzbirVar.zza(1, "shutdown() called");
        if (this.zzN.compareAndSet(false, true)) {
            zzbno zzbnoVar = this.zze;
            zzbnoVar.zzb(new zzbuc(this));
            zzbnoVar.zza();
            zzbvc zzbvcVar = this.zzX;
            zzbno zzbnoVar2 = zzbvcVar.zza.zze;
            zzbnoVar2.zzb(new zzbuu(zzbvcVar));
            zzbnoVar2.zza();
            zzbnoVar.zzb(new zzbua(this));
            zzbnoVar.zza();
        }
        zzbvc zzbvcVar2 = this.zzX;
        zzbno zzbnoVar3 = zzbvcVar2.zza.zze;
        zzbnoVar3.zzb(new zzbuv(zzbvcVar2));
        zzbnoVar3.zza();
        zzbno zzbnoVar4 = this.zze;
        zzbnoVar4.zzb(new zzbud(this));
        zzbnoVar4.zza();
        return this;
    }

    @e
    final void zzh(Throwable th) {
        if (this.zzG) {
            return;
        }
        this.zzG = true;
        try {
            this.zzah.zzb(true);
            zzam(false);
        } finally {
            this.zzL.zzg(new zzblb(zzble.zzc(zzbng.zzh.zze("Panic! This is a bug!").zzd(th))));
            this.zzX.zzc(null);
            this.zzV.zza(4, "PANIC! Entering TRANSIENT_FAILURE");
            this.zzz.zza(zzbjj.TRANSIENT_FAILURE);
        }
    }

    final /* synthetic */ void zzi() {
        if (this.zzO) {
            Iterator it = this.zzH.iterator();
            while (it.hasNext()) {
                ((zzbtr) it.next()).zze(zzb);
            }
            Iterator it2 = this.zzK.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
    }

    final /* synthetic */ void zzj(boolean z10) {
        zzam(false);
    }

    final /* synthetic */ void zzk() {
        zzam(true);
        zzbqs zzbqsVar = this.zzL;
        zzbqsVar.zzg(null);
        this.zzV.zza(2, "Entering IDLE state");
        this.zzz.zza(zzbjj.IDLE);
        if (this.zzf.zzc(this.zzJ, zzbqsVar)) {
            zze();
        }
    }

    final /* synthetic */ void zzl(boolean z10) {
        this.zzah.zzb(true);
    }

    final /* synthetic */ void zzn() {
        this.zze.zzc();
        if (this.zzE) {
            this.zzD.zzd();
        }
    }

    final /* synthetic */ void zzo(zzblj zzbljVar) {
        this.zzL.zzg(zzbljVar);
    }

    final /* synthetic */ Executor zzp(zzbio zzbioVar) {
        Executor executorZzj = zzbioVar.zzj();
        return executorZzj == null ? this.zzr : executorZzj;
    }

    final /* synthetic */ void zzq() {
        if (!this.zzQ && this.zzN.get() && this.zzH.isEmpty() && this.zzK.isEmpty()) {
            this.zzV.zza(2, "Terminated");
            this.zzW.zzf(this);
            this.zzs.zzb(this.zzr);
            this.zzt.zzb();
            this.zzu.zzb();
            this.zzp.close();
            this.zzQ = true;
            this.zzR.countDown();
        }
    }

    final /* synthetic */ zzbph zzu() {
        return this.zzp;
    }

    final /* synthetic */ zzbvd zzv() {
        return this.zzq;
    }

    final /* synthetic */ Executor zzw() {
        return this.zzr;
    }

    final /* synthetic */ zzbzv zzx() {
        return this.zzv;
    }

    final /* synthetic */ zzbju zzy() {
        return this.zzw;
    }

    final /* synthetic */ s0 zzz() {
        return this.zzx;
    }
}