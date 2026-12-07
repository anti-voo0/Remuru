package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzbrk implements zzbpc {
    private volatile boolean zza;
    private zzbpe zzb;
    private zzbpc zzc;
    private zzbng zzd;
    private zzbrj zzf;
    private long zzg;
    private long zzh;
    private List zze = new ArrayList();
    private List zzi = new ArrayList();

    zzbrk() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzp() {
        zzbrj zzbrjVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.zze.isEmpty()) {
                    break;
                }
                list = this.zze;
                this.zze = arrayList;
            }
            if (zzbrjVar == null) {
                zzbrjVar.zze();
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.zze = null;
        this.zza = true;
        zzbrjVar = this.zzf;
        if (zzbrjVar == null) {
        }
    }

    private final void zzh(Runnable runnable) {
        j0.h0(this.zzb != null, "May only be called after start");
        synchronized (this) {
            try {
                if (this.zza) {
                    runnable.run();
                } else {
                    this.zze.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzi(zzbpe zzbpeVar) {
        Iterator it = this.zzi.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.zzi = null;
        this.zzc.zzf(zzbpeVar);
    }

    private final void zzj(zzbpc zzbpcVar) {
        zzbpc zzbpcVar2 = this.zzc;
        j0.x0(zzbpcVar2 == null, "realStream already set to %s", zzbpcVar2);
        this.zzc = zzbpcVar;
        this.zzh = System.nanoTime();
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zza(zzbjr zzbjrVar) {
        j0.h0(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbqz(this, zzbjrVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final zzbik zzam() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzb(int i10) {
        j0.h0(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbqy(this, i10));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzc(int i10) {
        j0.h0(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbqx(this, i10));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzd(zzbju zzbjuVar) {
        j0.h0(this.zzb == null, "May only be called before start");
        j0.F(zzbjuVar, "decompressorRegistry");
        this.zzi.add(new zzbqw(this, zzbjuVar));
    }

    protected void zze(zzbng zzbngVar) {
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzf(zzbpe zzbpeVar) {
        zzbng zzbngVar;
        boolean z10;
        j0.F(zzbpeVar, "listener");
        j0.h0(this.zzb == null, "already started");
        synchronized (this) {
            try {
                zzbngVar = this.zzd;
                z10 = this.zza;
                if (!z10) {
                    zzbrj zzbrjVar = new zzbrj(zzbpeVar);
                    this.zzf = zzbrjVar;
                    zzbpeVar = zzbrjVar;
                }
                this.zzb = zzbpeVar;
                this.zzg = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbngVar != null) {
            zzbpeVar.zzc(zzbngVar, zzbpd.PROCESSED, new zzbma());
        } else if (z10) {
            zzi(zzbpeVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzk() {
        j0.h0(this.zzb != null, "May only be called after start");
        zzh(new zzbre(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public void zzl(zzbng zzbngVar) {
        boolean z10 = false;
        j0.h0(this.zzb != null, "May only be called after start");
        j0.F(zzbngVar, "reason");
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    zzj(zzbwe.zza);
                    this.zzd = zzbngVar;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            zzh(new zzbrd(this, zzbngVar));
            return;
        }
        zzp();
        zze(zzbngVar);
        this.zzb.zzc(zzbngVar, zzbpd.PROCESSED, new zzbma());
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final boolean zzm() {
        if (this.zza) {
            return this.zzc.zzm();
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public void zzn(zzbsw zzbswVar) {
        synchronized (this) {
            try {
                if (this.zzb == null) {
                    return;
                }
                if (this.zzc != null) {
                    zzbswVar.zzb("buffered_nanos", Long.valueOf(this.zzh - this.zzg));
                    this.zzc.zzn(zzbswVar);
                } else {
                    zzbswVar.zzb("buffered_nanos", Long.valueOf(System.nanoTime() - this.zzg));
                    zzbswVar.zza("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final Runnable zzo(zzbpc zzbpcVar) {
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    j0.F(zzbpcVar, "stream");
                    zzj(zzbpcVar);
                    zzbpe zzbpeVar = this.zzb;
                    if (zzbpeVar == null) {
                        this.zze = null;
                        this.zza = true;
                    }
                    if (zzbpeVar != null) {
                        zzi(zzbpeVar);
                        return new zzbra(this);
                    }
                }
            } finally {
            }
        }
        return null;
    }

    final /* synthetic */ zzbpc zzq() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzr() {
        j0.h0(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbqu(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzs(int i10) {
        j0.h0(this.zzb != null, "May only be called after start");
        if (this.zza) {
            this.zzc.zzs(i10);
        } else {
            zzh(new zzbqt(this, i10));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzt(InputStream inputStream) {
        j0.h0(this.zzb != null, "May only be called after start");
        j0.F(inputStream, "message");
        if (this.zza) {
            this.zzc.zzt(inputStream);
        } else {
            zzh(new zzbrb(this, inputStream));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzu() {
        j0.h0(this.zzb != null, "May only be called after start");
        if (this.zza) {
            this.zzc.zzu();
        } else {
            zzh(new zzbrc(this));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzv(zzbjf zzbjfVar) {
        j0.h0(this.zzb == null, "May only be called before start");
        j0.F(zzbjfVar, "compressor");
        this.zzi.add(new zzbqv(this, zzbjfVar));
    }
}