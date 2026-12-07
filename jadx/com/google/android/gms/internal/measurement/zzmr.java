package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzlc;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzmr<T> implements zznd<T> {
    private final zzml zza;
    private final zznx<?, ?> zzb;
    private final boolean zzc;
    private final zzkr<?> zzd;

    private zzmr(zznx<?, ?> zznxVar, zzkr<?> zzkrVar, zzml zzmlVar) {
        this.zzb = zznxVar;
        this.zzc = zzkrVar.zza(zzmlVar);
        this.zzd = zzkrVar;
        this.zza = zzmlVar;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final int zza(T t10) {
        zznx<?, ?> zznxVar = this.zzb;
        int iZzb = zznxVar.zzb(zznxVar.zzd(t10));
        return this.zzc ? iZzb + this.zzd.zza(t10).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final int zzb(T t10) {
        int iHashCode = this.zzb.zzd(t10).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t10).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zzd(T t10) {
        this.zzb.zzf(t10);
        this.zzd.zzc(t10);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zze(T t10) {
        return this.zzd.zza(t10).zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zzb(T t10, T t11) {
        if (!this.zzb.zzd(t10).equals(this.zzb.zzd(t11))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t10).equals(this.zzd.zza(t11));
        }
        return true;
    }

    static <T> zzmr<T> zza(zznx<?, ?> zznxVar, zzkr<?> zzkrVar, zzml zzmlVar) {
        return new zzmr<>(zznxVar, zzkrVar, zzmlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final T zza() {
        zzml zzmlVar = this.zza;
        if (zzmlVar instanceof zzlc) {
            return (T) ((zzlc) zzmlVar).zzce();
        }
        return (T) zzmlVar.zzci().zzaj();
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t10, T t11) {
        zznf.zza(this.zzb, t10, t11);
        if (this.zzc) {
            zznf.zza(this.zzd, t10, t11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t10, zzna zznaVar, zzkp zzkpVar) throws IOException {
        boolean zZzt;
        zznx<?, ?> zznxVar = this.zzb;
        zzkr<?> zzkrVar = this.zzd;
        Object objZzc = zznxVar.zzc(t10);
        zzkv zzkvVarZzb = zzkrVar.zzb(t10);
        while (zznaVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zznaVar.zzd();
                int iZzj = 0;
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzkrVar.zza(zzkpVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzkrVar.zza(zznaVar, objZza, zzkpVar, zzkvVarZzb);
                        } else {
                            zZzt = zznxVar.zza(objZzc, zznaVar, 0);
                        }
                    } else {
                        zZzt = zznaVar.zzt();
                    }
                    if (zZzt) {
                        zznxVar.zzb(t10, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    zzjs zzjsVarZzp = null;
                    while (zznaVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zznaVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zznaVar.zzj();
                            objZza2 = zzkrVar.zza(zzkpVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzkrVar.zza(zznaVar, objZza2, zzkpVar, zzkvVarZzb);
                            } else {
                                zzjsVarZzp = zznaVar.zzp();
                            }
                        } else if (!zznaVar.zzt()) {
                            break;
                        }
                    }
                    if (zznaVar.zzd() != 12) {
                        throw zzlk.zzb();
                    }
                    if (zzjsVarZzp != null) {
                        if (objZza2 != null) {
                            zzkrVar.zza(zzjsVarZzp, objZza2, zzkpVar, zzkvVarZzb);
                        } else {
                            zznxVar.zza(objZzc, iZzj, zzjsVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (zZzt) {
                }
            } catch (Throwable th) {
                zznxVar.zzb(t10, objZzc);
                throw th;
            }
        }
        zznxVar.zzb(t10, objZzc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        if (r12 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        r6.zza((r11 << 3) | 2, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a9, code lost:
    
        r12 = r13;
        r11 = r3;
        r13 = r5;
        r14 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zznd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t10, byte[] bArr, int i10, int i11, zzjn zzjnVar) throws IOException {
        int iZzc;
        zzlc zzlcVar = (zzlc) t10;
        zznw zznwVarZzd = zzlcVar.zzb;
        if (zznwVarZzd == zznw.zzc()) {
            zznwVarZzd = zznw.zzd();
            zzlcVar.zzb = zznwVarZzd;
        }
        zznw zznwVar = zznwVarZzd;
        ((zzlc.zzd) t10).zza();
        zzlc.zzf zzfVar = null;
        while (i10 < i11) {
            int iZzc2 = zzjo.zzc(bArr, i10, zzjnVar);
            int i12 = zzjnVar.zza;
            if (i12 == 11) {
                byte[] bArr2 = bArr;
                int i13 = i11;
                zzjn zzjnVar2 = zzjnVar;
                int i14 = 0;
                zzjs zzjsVar = null;
                while (true) {
                    if (iZzc2 >= i13) {
                        iZzc = iZzc2;
                        break;
                    }
                    iZzc = zzjo.zzc(bArr2, iZzc2, zzjnVar2);
                    int i15 = zzjnVar2.zza;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != 2) {
                        if (i16 == 3) {
                            if (zzfVar != null) {
                                zzmz.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i17 == 2) {
                                iZzc2 = zzjo.zza(bArr2, iZzc, zzjnVar2);
                                zzjsVar = (zzjs) zzjnVar2.zzc;
                            }
                        }
                        if (i15 != 12) {
                            break;
                        } else {
                            iZzc2 = zzjo.zza(i15, bArr2, iZzc, i13, zzjnVar2);
                        }
                    } else if (i17 == 0) {
                        iZzc2 = zzjo.zzc(bArr2, iZzc, zzjnVar2);
                        i14 = zzjnVar2.zza;
                        zzfVar = (zzlc.zzf) this.zzd.zza(zzjnVar2.zzd, this.zza, i14);
                    } else if (i15 != 12) {
                    }
                }
            } else if ((i12 & 7) == 2) {
                zzfVar = (zzlc.zzf) this.zzd.zza(zzjnVar.zzd, this.zza, i12 >>> 3);
                if (zzfVar == null) {
                    i10 = zzjo.zza(i12, bArr, iZzc2, i11, zznwVar, zzjnVar);
                } else {
                    zzmz.zza();
                    throw new NoSuchMethodError();
                }
            } else {
                i10 = zzjo.zza(i12, bArr, iZzc2, i11, zzjnVar);
            }
        }
        if (i10 != i11) {
            throw zzlk.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final void zza(T t10, zzos zzosVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t10).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzkx zzkxVar = (zzkx) entry.getKey();
            if (zzkxVar.zzc() == zzop.MESSAGE && !zzkxVar.zze() && !zzkxVar.zzd()) {
                if (entry instanceof zzlo) {
                    zzosVar.zza(zzkxVar.zza(), (Object) ((zzlo) entry).zza().zzb());
                } else {
                    zzosVar.zza(zzkxVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zznx<?, ?> zznxVar = this.zzb;
        zznxVar.zza(zznxVar.zzd(t10), zzosVar);
    }
}