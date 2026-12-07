package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbae extends zzbdm implements zzbeu {
    private static final zzbae zzaH;
    private static volatile zzbfb zzaI;
    private zzbhx zzA;
    private int zzD;
    private int zzE;
    private int zzG;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private boolean zzU;
    private zzazt zzV;
    private zzbhr zzY;
    private boolean zzZ;
    private zzawa zzaA;
    private zzazi zzaB;
    private zzbam zzaC;
    private zzbab zzaD;
    private zzaze zzaE;
    private zzazk zzaF;
    private zzaza zzaG;
    private boolean zzaa;
    private boolean zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private boolean zzag;
    private boolean zzah;
    private boolean zzai;
    private boolean zzaj;
    private boolean zzak;
    private zzazx zzal;
    private zzazv zzam;
    private zzaym zzao;
    private boolean zzap;
    private boolean zzaq;
    private boolean zzar;
    private boolean zzas;
    private boolean zzat;
    private zzaya zzau;
    private zzaxu zzav;
    private zzazg zzaw;
    private zzayq zzax;
    private boolean zzaz;
    private int zzb;
    private int zze;
    private zzbhr zzh;
    private zzbhr zzk;
    private zzbhv zzp;
    private zzazz zzr;
    private zzbhp zzs;
    private zzatw zzt;
    private double zzu;
    private zzazt zzy;
    private int zzz;
    private String zzf = "";
    private String zzg = "";
    private zzbdw zzi = zzbdm.zzbE();
    private String zzj = "";
    private String zzl = "";
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private zzbdw zzq = zzbdm.zzbE();
    private String zzv = "";
    private String zzw = "";
    private zzbdw zzx = zzbdm.zzbE();
    private zzbdw zzB = zzbdm.zzbE();
    private String zzC = "";
    private zzbdw zzF = zzbdm.zzbE();
    private String zzH = "";
    private String zzI = "";
    private zzbdw zzW = zzbdm.zzbE();
    private zzbdw zzX = zzbdm.zzbE();
    private zzbdw zzan = zzbdm.zzbE();
    private zzbdw zzay = zzbdm.zzbE();

    static {
        zzbae zzbaeVar = new zzbae();
        zzaH = zzbaeVar;
        zzbdm.zzbx(zzbae.class, zzbaeVar);
    }

    private zzbae() {
    }

    public static zzbae zzbg() {
        return zzaH;
    }

    public final boolean zzA() {
        return (this.zzb & 128) != 0;
    }

    public final int zzB() {
        return this.zzz;
    }

    public final List zzC() {
        return this.zzB;
    }

    public final String zzD() {
        return this.zzC;
    }

    public final zzayu zzE() {
        int i10 = this.zzD;
        zzayu zzayuVar = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? null : zzayu.FUTURE_OPENING : zzayu.CLOSED_PERMANENTLY : zzayu.CLOSED_TEMPORARILY : zzayu.OPERATIONAL : zzayu.BUSINESS_STATUS_UNSPECIFIED;
        return zzayuVar == null ? zzayu.UNRECOGNIZED : zzayuVar;
    }

    public final zzbak zzF() {
        int i10 = this.zzE;
        zzbak zzbakVar = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? null : zzbak.PRICE_LEVEL_VERY_EXPENSIVE : zzbak.PRICE_LEVEL_EXPENSIVE : zzbak.PRICE_LEVEL_MODERATE : zzbak.PRICE_LEVEL_INEXPENSIVE : zzbak.PRICE_LEVEL_FREE : zzbak.PRICE_LEVEL_UNSPECIFIED;
        return zzbakVar == null ? zzbak.UNRECOGNIZED : zzbakVar;
    }

    public final List zzG() {
        return this.zzF;
    }

    public final boolean zzH() {
        return (this.zzb & 512) != 0;
    }

    public final int zzI() {
        return this.zzG;
    }

    public final String zzJ() {
        return this.zzH;
    }

    public final String zzK() {
        return this.zzI;
    }

    public final boolean zzL() {
        return (this.zzb & 1024) != 0;
    }

    public final boolean zzM() {
        return this.zzJ;
    }

    public final boolean zzN() {
        return (this.zzb & 2048) != 0;
    }

    public final boolean zzO() {
        return this.zzK;
    }

    public final boolean zzP() {
        return (this.zzb & 4096) != 0;
    }

    public final boolean zzQ() {
        return this.zzL;
    }

    public final boolean zzR() {
        return (this.zzb & 8192) != 0;
    }

    public final boolean zzS() {
        return this.zzM;
    }

    public final boolean zzT() {
        return (this.zzb & 16384) != 0;
    }

    public final boolean zzU() {
        return this.zzN;
    }

    public final boolean zzV() {
        return (this.zzb & 32768) != 0;
    }

    public final boolean zzW() {
        return this.zzO;
    }

    public final boolean zzX() {
        return (this.zzb & 65536) != 0;
    }

    public final boolean zzY() {
        return this.zzP;
    }

    public final boolean zzZ() {
        return (this.zzb & 131072) != 0;
    }

    public final String zza() {
        return this.zzf;
    }

    public final boolean zzaA() {
        return this.zzae;
    }

    public final boolean zzaB() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean zzaC() {
        return this.zzag;
    }

    public final boolean zzaD() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzaE() {
        return this.zzah;
    }

    public final boolean zzaF() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzaG() {
        return this.zzai;
    }

    public final boolean zzaH() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzaI() {
        return this.zzaj;
    }

    public final boolean zzaJ() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzaK() {
        return this.zzak;
    }

    public final zzazx zzaL() {
        zzazx zzazxVar = this.zzal;
        return zzazxVar == null ? zzazx.zzj() : zzazxVar;
    }

    public final zzazv zzaM() {
        zzazv zzazvVar = this.zzam;
        return zzazvVar == null ? zzazv.zzp() : zzazvVar;
    }

    public final List zzaN() {
        return this.zzan;
    }

    public final zzaym zzaO() {
        zzaym zzaymVar = this.zzao;
        return zzaymVar == null ? zzaym.zzj() : zzaymVar;
    }

    public final boolean zzaP() {
        return (this.zze & 4096) != 0;
    }

    public final zzaya zzaQ() {
        zzaya zzayaVar = this.zzau;
        return zzayaVar == null ? zzaya.zzc() : zzayaVar;
    }

    public final boolean zzaR() {
        return (this.zze & 8192) != 0;
    }

    public final zzaxu zzaS() {
        zzaxu zzaxuVar = this.zzav;
        return zzaxuVar == null ? zzaxu.zzd() : zzaxuVar;
    }

    public final boolean zzaT() {
        return (this.zze & 16384) != 0;
    }

    public final zzazg zzaU() {
        zzazg zzazgVar = this.zzaw;
        return zzazgVar == null ? zzazg.zzg() : zzazgVar;
    }

    public final boolean zzaV() {
        return (this.zze & 65536) != 0;
    }

    public final boolean zzaW() {
        return this.zzaz;
    }

    public final zzbam zzaX() {
        zzbam zzbamVar = this.zzaC;
        return zzbamVar == null ? zzbam.zzf() : zzbamVar;
    }

    public final boolean zzaY() {
        return (this.zze & 1048576) != 0;
    }

    public final zzbab zzaZ() {
        zzbab zzbabVar = this.zzaD;
        return zzbabVar == null ? zzbab.zzf() : zzbabVar;
    }

    public final boolean zzaa() {
        return this.zzQ;
    }

    public final boolean zzab() {
        return (this.zzb & 262144) != 0;
    }

    public final boolean zzac() {
        return this.zzR;
    }

    public final boolean zzad() {
        return (this.zzb & 524288) != 0;
    }

    public final boolean zzae() {
        return this.zzS;
    }

    public final boolean zzaf() {
        return (this.zzb & 1048576) != 0;
    }

    public final boolean zzag() {
        return this.zzT;
    }

    public final boolean zzah() {
        return (this.zzb & 2097152) != 0;
    }

    public final boolean zzai() {
        return this.zzU;
    }

    public final boolean zzaj() {
        return (this.zzb & 4194304) != 0;
    }

    public final zzazt zzak() {
        zzazt zzaztVar = this.zzV;
        return zzaztVar == null ? zzazt.zzl() : zzaztVar;
    }

    public final List zzal() {
        return this.zzW;
    }

    public final List zzam() {
        return this.zzX;
    }

    public final boolean zzan() {
        return (this.zzb & 8388608) != 0;
    }

    public final zzbhr zzao() {
        zzbhr zzbhrVar = this.zzY;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final boolean zzap() {
        return (this.zzb & 16777216) != 0;
    }

    public final boolean zzaq() {
        return this.zzZ;
    }

    public final boolean zzar() {
        return (this.zzb & 33554432) != 0;
    }

    public final boolean zzas() {
        return this.zzaa;
    }

    public final boolean zzat() {
        return (this.zzb & 67108864) != 0;
    }

    public final boolean zzau() {
        return this.zzab;
    }

    public final boolean zzav() {
        return (this.zzb & 134217728) != 0;
    }

    public final boolean zzaw() {
        return this.zzac;
    }

    public final boolean zzax() {
        return (this.zzb & 268435456) != 0;
    }

    public final boolean zzay() {
        return this.zzad;
    }

    public final boolean zzaz() {
        return (this.zzb & 536870912) != 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzaH, "\u0000P\u0000\u0002\u0001\\P\u0000\t\u0000\u0001Ȉ\u0002Ȉ\u0005Ț\u0007Ȉ\bȈ\tȈ\n\u001b\u000bဉ\u0003\fဉ\u0004\rဉ\u0005\u000e\u0000\u000fȈ\u0010Ȉ\u0015ဉ\u0006\u0016င\u0007\u0018Ȉ\u0019\f\u001a\f\u001b\u001b\u001cင\t\u001dȈ\u001eȈ\u001fဉ\u0000 ဉ\u0001!ဇ\n\"ဇ\u000b#ဇ\f$ဇ\r&ဇ\u000e'ဇ\u000f(ဇ\u0010)ဇ\u0011*ဇ\u0012+ဇ\u0013,ဇ\u0014-ဇ\u0015.ဉ\u0016/\u001b1\u001b2Ȉ3Ȉ4ဉ\u00175\u001b6\u001b7ဇ\u00188ဇ\u00199ဇ\u001a:ဇ\u001b;ဇ\u001c<ဇ\u001d=ဇ\u001e>ဇ\u001f?ဇ @ဇ!Aဇ\"Bဇ#Cဉ$Fဉ%G\u001bHဉ&Iဇ'Jဇ(Kဇ)Lဇ*Mဇ+Nဉ,Oဉ-Pဉ.Qဉ/R\u001bSဇ0Tဉ1Uဉ2Vဉ3Wဉ4Xဉ\bYဉ5Zဉ\u0002[ဉ6\\ဉ7", new Object[]{"zzb", "zze", "zzf", "zzg", "zzi", "zzl", "zzm", "zzn", "zzq", zzayo.class, "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzy", "zzz", "zzC", "zzD", "zzE", "zzF", zzays.class, "zzG", "zzH", "zzI", "zzh", "zzk", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", zzazt.class, "zzX", zzazt.class, "zzj", "zzo", "zzY", "zzx", zzbaq.class, "zzB", zzayi.class, "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", zzbad.class, "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax", "zzay", zzazc.class, "zzaz", "zzaA", "zzaB", "zzaC", "zzaD", "zzA", "zzaE", "zzp", "zzaF", "zzaG"});
        }
        if (i11 == 3) {
            return new zzbae();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayt(bArr);
        }
        if (i11 == 5) {
            return zzaH;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzaI;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbae.class) {
            try {
                zzbdhVar = zzaI;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzaH);
                    zzaI = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final boolean zzba() {
        return (this.zze & 2097152) != 0;
    }

    public final zzaze zzbb() {
        zzaze zzazeVar = this.zzaE;
        return zzazeVar == null ? zzaze.zzk() : zzazeVar;
    }

    public final boolean zzbc() {
        return (this.zze & 4194304) != 0;
    }

    public final zzazk zzbd() {
        zzazk zzazkVar = this.zzaF;
        return zzazkVar == null ? zzazk.zzh() : zzazkVar;
    }

    public final boolean zzbe() {
        return (this.zze & 8388608) != 0;
    }

    public final zzaza zzbf() {
        zzaza zzazaVar = this.zzaG;
        return zzazaVar == null ? zzaza.zzf() : zzazaVar;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return (this.zzb & 1) != 0;
    }

    public final zzbhr zze() {
        zzbhr zzbhrVar = this.zzh;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final List zzf() {
        return this.zzi;
    }

    public final String zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return (this.zzb & 2) != 0;
    }

    public final zzbhr zzi() {
        zzbhr zzbhrVar = this.zzk;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final String zzj() {
        return this.zzl;
    }

    public final String zzk() {
        return this.zzm;
    }

    public final String zzl() {
        return this.zzn;
    }

    public final String zzm() {
        return this.zzo;
    }

    public final List zzn() {
        return this.zzq;
    }

    public final boolean zzo() {
        return (this.zzb & 8) != 0;
    }

    public final zzazz zzp() {
        zzazz zzazzVar = this.zzr;
        return zzazzVar == null ? zzazz.zzd() : zzazzVar;
    }

    public final boolean zzq() {
        return (this.zzb & 16) != 0;
    }

    public final zzbhp zzr() {
        zzbhp zzbhpVar = this.zzs;
        return zzbhpVar == null ? zzbhp.zzg() : zzbhpVar;
    }

    public final boolean zzs() {
        return (this.zzb & 32) != 0;
    }

    public final zzatw zzt() {
        zzatw zzatwVar = this.zzt;
        return zzatwVar == null ? zzatw.zze() : zzatwVar;
    }

    public final double zzu() {
        return this.zzu;
    }

    public final String zzv() {
        return this.zzv;
    }

    public final String zzw() {
        return this.zzw;
    }

    public final List zzx() {
        return this.zzx;
    }

    public final boolean zzy() {
        return (this.zzb & 64) != 0;
    }

    public final zzazt zzz() {
        zzazt zzaztVar = this.zzy;
        return zzaztVar == null ? zzazt.zzl() : zzaztVar;
    }
}