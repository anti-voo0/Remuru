package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzarl extends zzbdm implements zzbeu {
    private static final zzarl zzJ;
    private static volatile zzbfb zzK;
    private double zzA;
    private zzarp zzB;
    private zzarp zzC;
    private zzarp zzD;
    private zzarp zzE;
    private zzarp zzF;
    private zzarp zzG;
    private zzbdu zzH = zzbdm.zzbB();
    private int zzI;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private zzarn zzj;
    private zzarn zzk;
    private zzarn zzl;
    private zzarn zzm;
    private zzarn zzn;
    private zzarn zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private float zzt;
    private int zzu;
    private double zzv;
    private int zzw;
    private int zzx;
    private float zzy;
    private long zzz;

    static {
        zzarl zzarlVar = new zzarl();
        zzJ = zzarlVar;
        zzbdm.zzbx(zzarl.class, zzarlVar);
    }

    private zzarl() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzJ, "\u0001\u001f\u0000\u0001\u0001\u001f\u001f\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ဂ\u0004\u0006င\r\u0007င\u000e\bခ\u000f\tင\u0010\nက\u0011\u000bင\u0012\fင\u0013\rခ\u0014\u000eဂ\u0015\u000fက\u0016\u0010ဉ\u0005\u0011ဉ\u0006\u0012ဉ\u0007\u0013ဉ\b\u0014ဉ\t\u0015ဉ\n\u0016ဉ\u0017\u0017ဉ\u0018\u0018ဉ\u0019\u0019ဉ\u001a\u001aဉ\u001b\u001bဉ\u001c\u001cင\u000b\u001d'\u001eင\f\u001fင\u001d", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG", "zzp", "zzH", "zzq", "zzI"});
        }
        if (i11 == 3) {
            return new zzarl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzark(bArr);
        }
        if (i11 == 5) {
            return zzJ;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzK;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzarl.class) {
            try {
                zzbdhVar = zzK;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzJ);
                    zzK = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}