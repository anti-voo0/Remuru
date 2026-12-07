package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxl extends zzbdm implements zzbeu {
    private static final zzxl zzN;
    private static volatile zzbfb zzO;
    private zzae zzA;
    private zzcp zzB;
    private zzbh zzC;
    private zzahu zzD;
    private zzby zzE;
    private zzcf zzF;
    private zzasd zzG;
    private zzacr zzH;
    private zzaru zzI;
    private zzarq zzJ;
    private zzap zzK;
    private zzxn zzL;
    private int zzb;
    private int zze;
    private zzaof zzg;
    private zzaaa zzh;
    private zzasf zzi;
    private zzajx zzj;
    private zzafh zzk;
    private zzbq zzl;
    private zzzv zzm;
    private zzzd zzn;
    private zzacp zzo;
    private zzahd zzp;
    private zzahx zzq;
    private zzahz zzr;
    private zzye zzs;
    private zzadj zzt;
    private zzd zzu;
    private zzal zzv;
    private zzav zzw;
    private zzdd zzx;
    private zzax zzy;
    private zzbc zzz;
    private byte zzM = 2;
    private int zzf = 1;

    static {
        zzxl zzxlVar = new zzxl();
        zzN = zzxlVar;
        zzbdm.zzbx(zzxl.class, zzxlVar);
    }

    private zzxl() {
    }

    public static zzxj zza() {
        return (zzxj) zzN.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzM);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzN, "\u0001!\u0000\u0002\u0001\"!\u0000\u0000\u0002\u0001᠌\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000fဉ\r\u0010ဉ\u000e\u0011ဉ\u000f\u0012ဉ\u0010\u0013ဉ\u0011\u0014ဉ\u0012\u0015ဉ\u0013\u0016ဉ\u0014\u0017ဉ\u0015\u0018ဉ\u0016\u0019ဉ\u0017\u001aဉ\u0018\u001bဉ\u0019\u001cဉ\u001a\u001dဉ\u001b\u001eဉ\u001c\u001fဉ\u001d ဉ\u001e!ဉ\u001f\"ဉ ", new Object[]{"zzb", "zze", "zzf", zzxk.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL"});
        }
        if (i11 == 3) {
            return new zzxl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzxj(bArr);
        }
        if (i11 == 5) {
            return zzN;
        }
        if (i11 != 6) {
            this.zzM = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzO;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzxl.class) {
            try {
                zzbdhVar = zzO;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzN);
                    zzO = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(zzaof zzaofVar) {
        zzaofVar.getClass();
        this.zzg = zzaofVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zze(int i10) {
        this.zzf = 1;
        this.zzb = 1 | this.zzb;
    }
}