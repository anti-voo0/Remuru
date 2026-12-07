package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaof extends zzbdm implements zzbeu {
    private static final zzaof zzU;
    private static volatile zzbfb zzV;
    private zzall zzA;
    private zzarg zzB;
    private boolean zzC;
    private zzalv zzE;
    private boolean zzF;
    private int zzH;
    private int zzK;
    private int zzM;
    private int zzN;
    private zzbhh zzO;
    private zzakr zzP;
    private boolean zzQ;
    private zzami zzR;
    private zzand zzS;
    private int zzb;
    private int zze;
    private int zzf;
    private zzxw zzh;
    private zzadc zzi;
    private int zzj;
    private float zzk;
    private zzapr zzm;
    private zzaly zzo;
    private zzamp zzp;
    private zzapj zzq;
    private zzaos zzr;
    private zzapc zzs;
    private zzaoy zzt;
    private zzapo zzu;
    private zzans zzv;
    private zzaoh zzw;
    private zzape zzx;
    private zzanv zzy;
    private zzams zzz;
    private byte zzT = 2;
    private int zzg = 1;
    private zzbdw zzl = zzbdm.zzbE();
    private zzbdw zzn = zzbdm.zzbE();
    private String zzD = "";
    private String zzG = "";
    private String zzI = "";
    private String zzJ = "";
    private String zzL = "";

    static {
        zzaof zzaofVar = new zzaof();
        zzU = zzaofVar;
        zzbdm.zzbx(zzaof.class, zzaofVar);
    }

    private zzaof() {
    }

    public static zzany zza() {
        return (zzany) zzU.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzT);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzU, "\u0001(\u0000\u0002\u0001((\u0000\u0002\u0003\u0001᠌\u0001\u0002ဉ\u0002\u0003ᐉ\u0003\u0004\u001b\u0005ᐉ\u0006\u0006\u001b\u0007ဉ\u0007\bᐉ\b\t᠌\u0004\nခ\u0005\u000bဇ\u0015\fဉ\t\rဈ\u0016\u000eဉ\n\u000fဉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012ဉ\u000e\u0013ဉ\u000f\u0014ဉ\u0010\u0015ဉ\u0011\u0016ဉ\u0012\u0017ဉ\u0013\u0018ဉ\u0017\u0019င\u0000\u001aဉ\u0014\u001bဇ\u0018\u001cဈ\u0019\u001d᠌\u001a\u001eဈ\u001b\u001fဈ\u001c ᠌\u001d!ဈ\u001e\"᠌\u001f#᠌ $ဉ!%ဉ\"&ဇ#'ဉ$(ဉ%", new Object[]{"zzb", "zze", "zzg", zzaoa.zza, "zzh", "zzi", "zzl", zzarw.class, "zzm", "zzn", zzaly.class, "zzo", "zzp", "zzj", zzanz.zza, "zzk", "zzC", "zzq", "zzD", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzE", "zzf", "zzB", "zzF", "zzG", "zzH", zzaob.zza, "zzI", "zzJ", "zzK", zzaoe.zza, "zzL", "zzM", zzaod.zza, "zzN", zzaoc.zza, "zzO", "zzP", "zzQ", "zzR", "zzS"});
        }
        if (i11 == 3) {
            return new zzaof();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzany(bArr);
        }
        if (i11 == 5) {
            return zzU;
        }
        if (i11 != 6) {
            this.zzT = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzV;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaof.class) {
            try {
                zzbdhVar = zzV;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzU);
                    zzV = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(zzxw zzxwVar) {
        zzxwVar.getClass();
        this.zzh = zzxwVar;
        this.zzb |= 4;
    }

    final /* synthetic */ void zzd(zzapr zzaprVar) {
        zzaprVar.getClass();
        this.zzm = zzaprVar;
        this.zzb |= 64;
    }

    final /* synthetic */ void zze(zzapj zzapjVar) {
        zzapjVar.getClass();
        this.zzq = zzapjVar;
        this.zzb |= 512;
    }

    final /* synthetic */ void zzf(zzaos zzaosVar) {
        zzaosVar.getClass();
        this.zzr = zzaosVar;
        this.zzb |= 1024;
    }

    final /* synthetic */ void zzg(zzans zzansVar) {
        zzansVar.getClass();
        this.zzv = zzansVar;
        this.zzb |= 16384;
    }

    final /* synthetic */ void zzh(zzalv zzalvVar) {
        zzalvVar.getClass();
        this.zzE = zzalvVar;
        this.zzb |= 8388608;
    }

    final /* synthetic */ void zzi(boolean z10) {
        this.zzb |= 16777216;
        this.zzF = z10;
    }

    final /* synthetic */ void zzj(String str) {
        str.getClass();
        this.zzb |= 33554432;
        this.zzG = str;
    }

    final /* synthetic */ void zzk(String str) {
        this.zzb |= 134217728;
        this.zzI = "5.0.0";
    }

    final /* synthetic */ void zzl(String str) {
        str.getClass();
        this.zzb |= 1073741824;
        this.zzL = str;
    }

    final /* synthetic */ void zzm(zzbhh zzbhhVar) {
        zzbhhVar.getClass();
        this.zzO = zzbhhVar;
        this.zze |= 2;
    }

    final /* synthetic */ void zzn(zzakr zzakrVar) {
        zzakrVar.getClass();
        this.zzP = zzakrVar;
        this.zze |= 4;
    }

    final /* synthetic */ void zzo(boolean z10) {
        this.zze |= 8;
        this.zzQ = z10;
    }

    final /* synthetic */ void zzp(zzami zzamiVar) {
        zzamiVar.getClass();
        this.zzR = zzamiVar;
        this.zze |= 16;
    }

    final /* synthetic */ void zzq(zzand zzandVar) {
        zzandVar.getClass();
        this.zzS = zzandVar;
        this.zze |= 32;
    }

    final /* synthetic */ void zzs(int i10) {
        this.zzg = i10;
        this.zzb |= 2;
    }

    final /* synthetic */ void zzt(int i10) {
        this.zzK = i10 - 1;
        this.zzb |= 536870912;
    }

    final /* synthetic */ void zzu(int i10) {
        this.zzM = i10 - 1;
        this.zzb |= Integer.MIN_VALUE;
    }

    final /* synthetic */ void zzv(int i10) {
        this.zzN = i10 - 1;
        this.zze |= 1;
    }
}