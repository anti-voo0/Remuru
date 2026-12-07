package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcl implements zzbfg {
    private final zzbck zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzbcl(zzbck zzbckVar) {
        byte[] bArr = zzbdx.zzb;
        this.zza = zzbckVar;
        zzbckVar.zze = this;
    }

    private final void zzR(int i10) throws IOException {
        if ((this.zzb & 7) != i10) {
            throw new zzbdy("Protocol message tag had invalid wire type.");
        }
    }

    private final void zzS(Object obj, zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        zzbck zzbckVar = this.zza;
        int iZzo = zzbckVar.zzo();
        zzbckVar.zzI();
        int iZzz = zzbckVar.zzz(iZzo);
        zzbckVar.zza++;
        zzbfhVar.zzg(obj, this, zzbcxVar);
        zzbckVar.zzb(0);
        zzbckVar.zza--;
        zzbckVar.zzA(iZzz);
    }

    private final Object zzT(zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        Object objZza = zzbfhVar.zza();
        zzS(objZza, zzbfhVar, zzbcxVar);
        zzbfhVar.zzh(objZza);
        return objZza;
    }

    private final void zzU(Object obj, zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        int i10 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzbfhVar.zzg(obj, this, zzbcxVar);
            if (this.zzb == this.zzc) {
            } else {
                throw new zzbdz("Failed to parse the message.");
            }
        } finally {
            this.zzc = i10;
        }
    }

    private final Object zzV(zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        Object objZza = zzbfhVar.zza();
        zzU(objZza, zzbfhVar, zzbcxVar);
        zzbfhVar.zzh(objZza);
        return objZza;
    }

    private final void zzW(int i10) throws IOException {
        if (this.zza.zzC() != i10) {
            throw new zzbdz("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static final void zzX(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw new zzbdz("Failed to parse the message.");
        }
    }

    private static final void zzY(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw new zzbdz("Failed to parse the message.");
        }
    }

    public static zzbcl zza(zzbck zzbckVar) {
        Object obj = zzbckVar.zze;
        return obj != null ? (zzbcl) obj : new zzbcl(zzbckVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzA(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbde) {
            zzbde zzbdeVar = (zzbde) list;
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                zzbck zzbckVar = this.zza;
                int iZzo = zzbckVar.zzo();
                zzX(iZzo);
                int iZzC = zzbckVar.zzC() + iZzo;
                do {
                    zzbdeVar.zzf(zzbckVar.zze());
                } while (zzbckVar.zzC() < iZzC);
                return;
            }
            if (i10 != 5) {
                throw new zzbdy("Protocol message tag had invalid wire type.");
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdeVar.zzf(zzbckVar2.zze());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 2) {
                zzbck zzbckVar3 = this.zza;
                int iZzo2 = zzbckVar3.zzo();
                zzX(iZzo2);
                int iZzC2 = zzbckVar3.zzC() + iZzo2;
                do {
                    list.add(Float.valueOf(zzbckVar3.zze()));
                } while (zzbckVar3.zzC() < iZzC2);
                return;
            }
            if (i11 != 5) {
                throw new zzbdy("Protocol message tag had invalid wire type.");
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Float.valueOf(zzbckVar4.zze()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzB(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbei) {
            zzbei zzbeiVar = (zzbei) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbeiVar.zzf(zzbckVar.zzf());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbeiVar.zzf(zzbckVar2.zzf());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Long.valueOf(zzbckVar3.zzf()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Long.valueOf(zzbckVar4.zzf()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzC(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbei) {
            zzbei zzbeiVar = (zzbei) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbeiVar.zzf(zzbckVar.zzg());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbeiVar.zzf(zzbckVar2.zzg());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Long.valueOf(zzbckVar3.zzg()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Long.valueOf(zzbckVar4.zzg()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzD(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbdn) {
            zzbdn zzbdnVar = (zzbdn) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbdnVar.zzh(zzbckVar.zzh());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdnVar.zzh(zzbckVar2.zzh());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzbckVar3.zzh()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Integer.valueOf(zzbckVar4.zzh()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzE(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbei) {
            zzbei zzbeiVar = (zzbei) list;
            int i10 = this.zzb & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzo = zzbckVar.zzo();
                zzY(iZzo);
                int iZzC = zzbckVar.zzC() + iZzo;
                do {
                    zzbeiVar.zzf(zzbckVar.zzi());
                } while (zzbckVar.zzC() < iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbeiVar.zzf(zzbckVar2.zzi());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzo2 = zzbckVar3.zzo();
                zzY(iZzo2);
                int iZzC2 = zzbckVar3.zzC() + iZzo2;
                do {
                    list.add(Long.valueOf(zzbckVar3.zzi()));
                } while (zzbckVar3.zzC() < iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Long.valueOf(zzbckVar4.zzi()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzF(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbdn) {
            zzbdn zzbdnVar = (zzbdn) list;
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                zzbck zzbckVar = this.zza;
                int iZzo = zzbckVar.zzo();
                zzX(iZzo);
                int iZzC = zzbckVar.zzC() + iZzo;
                do {
                    zzbdnVar.zzh(zzbckVar.zzj());
                } while (zzbckVar.zzC() < iZzC);
                return;
            }
            if (i10 != 5) {
                throw new zzbdy("Protocol message tag had invalid wire type.");
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdnVar.zzh(zzbckVar2.zzj());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 2) {
                zzbck zzbckVar3 = this.zza;
                int iZzo2 = zzbckVar3.zzo();
                zzX(iZzo2);
                int iZzC2 = zzbckVar3.zzC() + iZzo2;
                do {
                    list.add(Integer.valueOf(zzbckVar3.zzj()));
                } while (zzbckVar3.zzC() < iZzC2);
                return;
            }
            if (i11 != 5) {
                throw new zzbdy("Protocol message tag had invalid wire type.");
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Integer.valueOf(zzbckVar4.zzj()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzG(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbbz) {
            zzbbz zzbbzVar = (zzbbz) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbbzVar.zzf(zzbckVar.zzk());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbbzVar.zzf(zzbckVar2.zzk());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Boolean.valueOf(zzbckVar3.zzk()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Boolean.valueOf(zzbckVar4.zzk()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzH(List list, boolean z10) throws IOException {
        int iZza;
        int iZza2;
        if ((this.zzb & 7) != 2) {
            throw new zzbdy("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzbef) && !z10) {
            zzbef zzbefVar = (zzbef) list;
            do {
                zzs();
                zzbefVar.zzb();
                zzbck zzbckVar = this.zza;
                if (zzbckVar.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            do {
                list.add(z10 ? zzn() : zzm());
                zzbck zzbckVar2 = this.zza;
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar2.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzI(List list, zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        int iZza;
        int i10 = this.zzb;
        if ((i10 & 7) != 2) {
            throw new zzbdy("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzT(zzbfhVar, zzbcxVar));
            zzbck zzbckVar = this.zza;
            if (zzbckVar.zzB() || this.zzd != 0) {
                return;
            } else {
                iZza = zzbckVar.zza();
            }
        } while (iZza == i10);
        this.zzd = iZza;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    @Deprecated
    public final void zzJ(List list, zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        int iZza;
        int i10 = this.zzb;
        if ((i10 & 7) != 3) {
            throw new zzbdy("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzV(zzbfhVar, zzbcxVar));
            zzbck zzbckVar = this.zza;
            if (zzbckVar.zzB() || this.zzd != 0) {
                return;
            } else {
                iZza = zzbckVar.zza();
            }
        } while (iZza == i10);
        this.zzd = iZza;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzK(List list) throws IOException {
        int iZza;
        if ((this.zzb & 7) != 2) {
            throw new zzbdy("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzs());
            zzbck zzbckVar = this.zza;
            if (zzbckVar.zzB()) {
                return;
            } else {
                iZza = zzbckVar.zza();
            }
        } while (iZza == this.zzb);
        this.zzd = iZza;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzL(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbdn) {
            zzbdn zzbdnVar = (zzbdn) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbdnVar.zzh(zzbckVar.zzo());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdnVar.zzh(zzbckVar2.zzo());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzbckVar3.zzo()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Integer.valueOf(zzbckVar4.zzo()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzM(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbdn) {
            zzbdn zzbdnVar = (zzbdn) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbdnVar.zzh(zzbckVar.zzp());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdnVar.zzh(zzbckVar2.zzp());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzbckVar3.zzp()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Integer.valueOf(zzbckVar4.zzp()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzN(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbdn) {
            zzbdn zzbdnVar = (zzbdn) list;
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                zzbck zzbckVar = this.zza;
                int iZzo = zzbckVar.zzo();
                zzX(iZzo);
                int iZzC = zzbckVar.zzC() + iZzo;
                do {
                    zzbdnVar.zzh(zzbckVar.zzq());
                } while (zzbckVar.zzC() < iZzC);
                return;
            }
            if (i10 != 5) {
                throw new zzbdy("Protocol message tag had invalid wire type.");
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdnVar.zzh(zzbckVar2.zzq());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 2) {
                zzbck zzbckVar3 = this.zza;
                int iZzo2 = zzbckVar3.zzo();
                zzX(iZzo2);
                int iZzC2 = zzbckVar3.zzC() + iZzo2;
                do {
                    list.add(Integer.valueOf(zzbckVar3.zzq()));
                } while (zzbckVar3.zzC() < iZzC2);
                return;
            }
            if (i11 != 5) {
                throw new zzbdy("Protocol message tag had invalid wire type.");
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Integer.valueOf(zzbckVar4.zzq()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzO(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbei) {
            zzbei zzbeiVar = (zzbei) list;
            int i10 = this.zzb & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzo = zzbckVar.zzo();
                zzY(iZzo);
                int iZzC = zzbckVar.zzC() + iZzo;
                do {
                    zzbeiVar.zzf(zzbckVar.zzr());
                } while (zzbckVar.zzC() < iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbeiVar.zzf(zzbckVar2.zzr());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzo2 = zzbckVar3.zzo();
                zzY(iZzo2);
                int iZzC2 = zzbckVar3.zzC() + iZzo2;
                do {
                    list.add(Long.valueOf(zzbckVar3.zzr()));
                } while (zzbckVar3.zzC() < iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Long.valueOf(zzbckVar4.zzr()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzP(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbdn) {
            zzbdn zzbdnVar = (zzbdn) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbdnVar.zzh(zzbckVar.zzs());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbdnVar.zzh(zzbckVar2.zzs());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzbckVar3.zzs()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Integer.valueOf(zzbckVar4.zzs()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzQ(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbei) {
            zzbei zzbeiVar = (zzbei) list;
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzC = zzbckVar.zzC() + zzbckVar.zzo();
                do {
                    zzbeiVar.zzf(zzbckVar.zzt());
                } while (zzbckVar.zzC() < iZzC);
                zzW(iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbeiVar.zzf(zzbckVar2.zzt());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzC2 = zzbckVar3.zzC() + zzbckVar3.zzo();
                do {
                    list.add(Long.valueOf(zzbckVar3.zzt()));
                } while (zzbckVar3.zzC() < iZzC2);
                zzW(iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Long.valueOf(zzbckVar4.zzt()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzb() throws IOException {
        int iZza = this.zzd;
        if (iZza != 0) {
            this.zzb = iZza;
            this.zzd = 0;
        } else {
            iZza = this.zza.zza();
            this.zzb = iZza;
        }
        if (iZza == 0 || iZza == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZza >>> 3;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzc() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final boolean zzd() throws IOException {
        int i10;
        zzbck zzbckVar = this.zza;
        if (zzbckVar.zzB() || (i10 = this.zzb) == this.zzc) {
            return false;
        }
        return zzbckVar.zzc(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final double zze() throws IOException {
        zzR(1);
        return this.zza.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final float zzf() throws IOException {
        zzR(5);
        return this.zza.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final long zzg() throws IOException {
        zzR(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final long zzh() throws IOException {
        zzR(0);
        return this.zza.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzi() throws IOException {
        zzR(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final long zzj() throws IOException {
        zzR(1);
        return this.zza.zzi();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzk() throws IOException {
        zzR(5);
        return this.zza.zzj();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final boolean zzl() throws IOException {
        zzR(0);
        return this.zza.zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final String zzm() throws IOException {
        zzR(2);
        return this.zza.zzl();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final String zzn() throws IOException {
        zzR(2);
        return this.zza.zzm();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final Object zzo(Class cls, zzbcx zzbcxVar) throws IOException {
        zzR(2);
        return zzT(zzbfd.zza().zzb(cls), zzbcxVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    @Deprecated
    public final Object zzp(Class cls, zzbcx zzbcxVar) throws IOException {
        zzR(3);
        return zzV(zzbfd.zza().zzb(cls), zzbcxVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzq(Object obj, zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        zzR(2);
        zzS(obj, zzbfhVar, zzbcxVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzr(Object obj, zzbfh zzbfhVar, zzbcx zzbcxVar) throws IOException {
        zzR(3);
        zzU(obj, zzbfhVar, zzbcxVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final zzbch zzs() throws IOException {
        zzR(2);
        return this.zza.zzn();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzt() throws IOException {
        zzR(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzu() throws IOException {
        zzR(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzv() throws IOException {
        zzR(5);
        return this.zza.zzq();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final long zzw() throws IOException {
        zzR(1);
        return this.zza.zzr();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final int zzx() throws IOException {
        zzR(0);
        return this.zza.zzs();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final long zzy() throws IOException {
        zzR(0);
        return this.zza.zzt();
    }

    @Override // com.google.android.libraries.places.internal.zzbfg
    public final void zzz(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzbcs) {
            zzbcs zzbcsVar = (zzbcs) list;
            int i10 = this.zzb & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar = this.zza;
                int iZzo = zzbckVar.zzo();
                zzY(iZzo);
                int iZzC = zzbckVar.zzC() + iZzo;
                do {
                    zzbcsVar.zzf(zzbckVar.zzd());
                } while (zzbckVar.zzC() < iZzC);
                return;
            }
            do {
                zzbck zzbckVar2 = this.zza;
                zzbcsVar.zzf(zzbckVar2.zzd());
                if (zzbckVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzbckVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i11 = this.zzb & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new zzbdy("Protocol message tag had invalid wire type.");
                }
                zzbck zzbckVar3 = this.zza;
                int iZzo2 = zzbckVar3.zzo();
                zzY(iZzo2);
                int iZzC2 = zzbckVar3.zzC() + iZzo2;
                do {
                    list.add(Double.valueOf(zzbckVar3.zzd()));
                } while (zzbckVar3.zzC() < iZzC2);
                return;
            }
            do {
                zzbck zzbckVar4 = this.zza;
                list.add(Double.valueOf(zzbckVar4.zzd()));
                if (zzbckVar4.zzB()) {
                    return;
                } else {
                    iZza = zzbckVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }
}