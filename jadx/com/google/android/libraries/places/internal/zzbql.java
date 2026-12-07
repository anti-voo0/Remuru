package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzbql extends zzbit {
    private static final zzbit zzj;

    @h
    private final ScheduledFuture zza;
    private final Executor zzb;
    private final zzbjo zzc;
    private volatile boolean zzd;
    private zzbis zze;
    private zzbit zzf;
    private zzbng zzg;
    private List zzh = new ArrayList();
    private zzbqk zzi;

    static {
        Logger.getLogger(zzbql.class.getName());
        zzj = new zzbqe();
    }

    protected zzbql(Executor executor, ScheduledExecutorService scheduledExecutorService, @h zzbjr zzbjrVar) {
        ScheduledFuture<?> scheduledFutureSchedule;
        j0.F(executor, "callExecutor");
        this.zzb = executor;
        j0.F(scheduledExecutorService, "scheduler");
        this.zzc = zzbjo.zza();
        if (zzbjrVar != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jZzc = zzbjrVar.zzc(timeUnit);
            scheduledFutureSchedule = scheduledExecutorService.schedule(new zzbpx(this, jZzc, "CallOptions"), jZzc, timeUnit);
        } else {
            scheduledFutureSchedule = null;
        }
        this.zza = scheduledFutureSchedule;
    }

    private final void zzl(zzbng zzbngVar, boolean z10) {
        zzbis zzbisVar;
        boolean z11;
        synchronized (this) {
            try {
                if (this.zzf == null) {
                    zzo(zzj);
                    zzbisVar = this.zze;
                    this.zzg = zzbngVar;
                    z11 = false;
                } else {
                    if (z10) {
                        return;
                    }
                    zzbisVar = null;
                    z11 = true;
                }
                if (z11) {
                    zzm(new zzbqa(this, zzbngVar));
                } else {
                    if (zzbisVar != null) {
                        this.zzb.execute(new zzbqf(this, zzbisVar, zzbngVar));
                    }
                    zzi();
                }
                zzg();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzm(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.zzd) {
                    runnable.run();
                } else {
                    this.zzh.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi() {
        zzbqk zzbqkVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.zzh.isEmpty()) {
                    break;
                }
                list = this.zzh;
                this.zzh = arrayList;
            }
            if (zzbqkVar == null) {
                this.zzb.execute(new zzbpy(this, zzbqkVar));
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.zzh = null;
        this.zzd = true;
        zzbqkVar = this.zzi;
        if (zzbqkVar == null) {
        }
    }

    private final void zzo(zzbit zzbitVar) {
        zzbit zzbitVar2 = this.zzf;
        j0.x0(zzbitVar2 == null, "realCall already set to %s", zzbitVar2);
        ScheduledFuture scheduledFuture = this.zza;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zzf = zzbitVar;
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("realCall", this.zzf);
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zza(zzbis zzbisVar, zzbma zzbmaVar) {
        zzbng zzbngVar;
        boolean z10;
        j0.h0(this.zze == null, "already started");
        synchronized (this) {
            try {
                j0.F(zzbisVar, "listener");
                this.zze = zzbisVar;
                zzbngVar = this.zzg;
                z10 = this.zzd;
                if (!z10) {
                    zzbqk zzbqkVar = new zzbqk(zzbisVar);
                    this.zzi = zzbqkVar;
                    zzbisVar = zzbqkVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbngVar != null) {
            this.zzb.execute(new zzbqf(this, zzbisVar, zzbngVar));
        } else if (z10) {
            this.zzf.zza(zzbisVar, zzbmaVar);
        } else {
            zzm(new zzbpz(this, zzbisVar, zzbmaVar));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzb(Object obj) {
        if (this.zzd) {
            this.zzf.zzb(obj);
        } else {
            zzm(new zzbqb(this, obj));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzc(int i10) {
        if (this.zzd) {
            this.zzf.zzc(i10);
        } else {
            zzm(new zzbqc(this, i10));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzd() {
        zzm(new zzbqd(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zze(@h String str, @h Throwable th) {
        zzbng zzbngVar = zzbng.zzb;
        zzbng zzbngVarZze = str != null ? zzbngVar.zze(str) : zzbngVar.zze("Call cancelled without message");
        if (th != null) {
            zzbngVarZze = zzbngVarZze.zzd(th);
        }
        zzl(zzbngVarZze, false);
    }

    public final Runnable zzf(zzbit zzbitVar) {
        synchronized (this) {
            try {
                if (this.zzf != null) {
                    return null;
                }
                j0.F(zzbitVar, "call");
                zzo(zzbitVar);
                return new zzbpw(this, this.zzc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void zzg() {
    }

    final /* synthetic */ void zzh(zzbng zzbngVar, boolean z10) {
        zzl(zzbngVar, true);
    }

    final /* synthetic */ zzbjo zzj() {
        return this.zzc;
    }

    final /* synthetic */ zzbit zzk() {
        return this.zzf;
    }
}