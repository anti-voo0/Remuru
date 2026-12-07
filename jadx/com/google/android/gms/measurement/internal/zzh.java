package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.n1;
import androidx.annotation.q0;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzh {
    private final zzhw zza;

    @q0
    private Long zzaa;

    @q0
    private Long zzab;
    private long zzac;

    @q0
    private String zzad;
    private int zzae;
    private int zzaf;
    private long zzag;
    private String zzah;

    @q0
    private byte[] zzai;
    private long zzaj;
    private long zzak;
    private long zzal;
    private long zzam;
    private long zzan;
    private long zzao;

    @q0
    private String zzap;
    private boolean zzaq;
    private long zzar;
    private long zzas;
    private final String zzb;

    @q0
    private String zzc;

    @q0
    private String zzd;

    @q0
    private String zze;

    @q0
    private String zzf;
    private long zzg;
    private long zzh;
    private long zzi;

    @q0
    private String zzj;
    private long zzk;

    @q0
    private String zzl;
    private long zzm;
    private long zzn;
    private boolean zzo;
    private boolean zzp;

    @q0
    private String zzq;

    @q0
    private Boolean zzr;
    private long zzs;

    @q0
    private List<String> zzt;

    @q0
    private String zzu;
    private boolean zzv;
    private long zzw;
    private long zzx;
    private int zzy;
    private boolean zzz;

    @n1
    zzh(zzhw zzhwVar, String str) {
        Preconditions.checkNotNull(zzhwVar);
        Preconditions.checkNotEmpty(str);
        this.zza = zzhwVar;
        this.zzb = str;
        zzhwVar.zzl().zzt();
    }

    @n1
    public final int zza() {
        this.zza.zzl().zzt();
        return this.zzy;
    }

    @n1
    @q0
    public final String zzaa() {
        this.zza.zzl().zzt();
        return this.zzq;
    }

    @n1
    @q0
    public final String zzab() {
        this.zza.zzl().zzt();
        String str = this.zzap;
        zzg((String) null);
        return str;
    }

    @n1
    public final String zzac() {
        this.zza.zzl().zzt();
        return this.zzb;
    }

    @n1
    @q0
    public final String zzad() {
        this.zza.zzl().zzt();
        return this.zzc;
    }

    @n1
    @q0
    public final String zzae() {
        this.zza.zzl().zzt();
        return this.zzl;
    }

    @n1
    @q0
    public final String zzaf() {
        this.zza.zzl().zzt();
        return this.zzj;
    }

    @n1
    @q0
    public final String zzag() {
        this.zza.zzl().zzt();
        return this.zzf;
    }

    @n1
    @q0
    public final String zzah() {
        this.zza.zzl().zzt();
        return this.zzd;
    }

    @n1
    @q0
    public final String zzai() {
        this.zza.zzl().zzt();
        return this.zzap;
    }

    @n1
    @q0
    public final String zzaj() {
        this.zza.zzl().zzt();
        return this.zze;
    }

    @n1
    public final String zzak() {
        this.zza.zzl().zzt();
        return this.zzah;
    }

    @n1
    @q0
    public final String zzal() {
        this.zza.zzl().zzt();
        return this.zzu;
    }

    @n1
    @q0
    public final String zzam() {
        this.zza.zzl().zzt();
        return this.zzad;
    }

    @n1
    @q0
    public final List<String> zzan() {
        this.zza.zzl().zzt();
        return this.zzt;
    }

    @n1
    public final void zzao() {
        this.zza.zzl().zzt();
        this.zzaq = false;
    }

    @n1
    public final void zzap() {
        this.zza.zzl().zzt();
        long j10 = this.zzg + 1;
        if (j10 > 2147483647L) {
            this.zza.zzj().zzu().zza("Bundle index overflow. appId", zzgi.zza(this.zzb));
            j10 = 0;
        }
        this.zzaq = true;
        this.zzg = j10;
    }

    @n1
    public final boolean zzaq() {
        this.zza.zzl().zzt();
        return this.zzp;
    }

    @n1
    public final boolean zzar() {
        this.zza.zzl().zzt();
        return this.zzo;
    }

    @n1
    public final boolean zzas() {
        this.zza.zzl().zzt();
        return this.zzaq;
    }

    @n1
    public final boolean zzat() {
        this.zza.zzl().zzt();
        return this.zzv;
    }

    @n1
    public final boolean zzau() {
        this.zza.zzl().zzt();
        return this.zzz;
    }

    @n1
    @q0
    public final byte[] zzav() {
        this.zza.zzl().zzt();
        return this.zzai;
    }

    @n1
    public final int zzb() {
        this.zza.zzl().zzt();
        return this.zzaf;
    }

    @n1
    public final int zzc() {
        this.zza.zzl().zzt();
        return this.zzae;
    }

    @n1
    public final long zzd() {
        this.zza.zzl().zzt();
        return 0L;
    }

    @n1
    public final long zze() {
        this.zza.zzl().zzt();
        return this.zzk;
    }

    @n1
    public final long zzf() {
        this.zza.zzl().zzt();
        return this.zzac;
    }

    @n1
    public final long zzg() {
        this.zza.zzl().zzt();
        return this.zzar;
    }

    @n1
    public final long zzh() {
        this.zza.zzl().zzt();
        return this.zzam;
    }

    @n1
    public final long zzi() {
        this.zza.zzl().zzt();
        return this.zzan;
    }

    @n1
    public final long zzj() {
        this.zza.zzl().zzt();
        return this.zzal;
    }

    @n1
    public final long zzk() {
        this.zza.zzl().zzt();
        return this.zzak;
    }

    @n1
    public final long zzl() {
        this.zza.zzl().zzt();
        return this.zzao;
    }

    @n1
    public final long zzm() {
        this.zza.zzl().zzt();
        return this.zzaj;
    }

    @n1
    public final long zzn() {
        this.zza.zzl().zzt();
        return this.zzn;
    }

    @n1
    public final long zzo() {
        this.zza.zzl().zzt();
        return this.zzs;
    }

    @n1
    public final long zzp() {
        this.zza.zzl().zzt();
        return this.zzas;
    }

    @n1
    public final long zzq() {
        this.zza.zzl().zzt();
        return this.zzm;
    }

    @n1
    public final long zzr() {
        this.zza.zzl().zzt();
        return this.zzag;
    }

    @n1
    public final long zzs() {
        this.zza.zzl().zzt();
        return this.zzi;
    }

    @n1
    public final long zzt() {
        this.zza.zzl().zzt();
        return this.zzg;
    }

    @n1
    public final long zzu() {
        this.zza.zzl().zzt();
        return this.zzh;
    }

    @n1
    public final long zzv() {
        this.zza.zzl().zzt();
        return this.zzx;
    }

    @n1
    public final long zzw() {
        this.zza.zzl().zzt();
        return this.zzw;
    }

    @n1
    @q0
    public final Boolean zzx() {
        this.zza.zzl().zzt();
        return this.zzr;
    }

    @n1
    @q0
    public final Long zzy() {
        this.zza.zzl().zzt();
        return this.zzaa;
    }

    @n1
    @q0
    public final Long zzz() {
        this.zza.zzl().zzt();
        return this.zzab;
    }

    @n1
    public final void zzd(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzj, str);
        this.zzj = str;
    }

    @n1
    public final void zza(long j10) {
        this.zza.zzl().zzt();
        long j11 = this.zzg + j10;
        if (j11 > 2147483647L) {
            this.zza.zzj().zzu().zza("Bundle index overflow. appId", zzgi.zza(this.zzb));
            j11 = j10 - 1;
        }
        long j12 = this.zzag + 1;
        if (j12 > 2147483647L) {
            this.zza.zzj().zzu().zza("Delivery index overflow. appId", zzgi.zza(this.zzb));
            j12 = 0;
        }
        this.zzaq = true;
        this.zzg = j11;
        this.zzag = j12;
    }

    @n1
    public final void zzb(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzc, str);
        this.zzc = str;
    }

    @n1
    public final void zzc(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzl, str);
        this.zzl = str;
    }

    @n1
    public final void zze(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzam != j10;
        this.zzam = j10;
    }

    @n1
    public final void zzf(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzan != j10;
        this.zzan = j10;
    }

    @n1
    public final void zzg(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzal != j10;
        this.zzal = j10;
    }

    @n1
    public final void zzh(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzak != j10;
        this.zzak = j10;
    }

    @n1
    public final void zzi(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzao != j10;
        this.zzao = j10;
    }

    @n1
    public final void zzj(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzaj != j10;
        this.zzaj = j10;
    }

    @n1
    public final void zzk(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzn != j10;
        this.zzn = j10;
    }

    @n1
    public final void zzl(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzs != j10;
        this.zzs = j10;
    }

    @n1
    public final void zzm(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzas != j10;
        this.zzas = j10;
    }

    @n1
    public final void zzn(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzm != j10;
        this.zzm = j10;
    }

    @n1
    public final void zzo(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzag != j10;
        this.zzag = j10;
    }

    @n1
    public final void zzp(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzi != j10;
        this.zzi = j10;
    }

    @n1
    public final void zzq(long j10) {
        Preconditions.checkArgument(j10 >= 0);
        this.zza.zzl().zzt();
        this.zzaq |= this.zzg != j10;
        this.zzg = j10;
    }

    @n1
    public final void zzr(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzh != j10;
        this.zzh = j10;
    }

    @n1
    public final void zzs(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzx != j10;
        this.zzx = j10;
    }

    @n1
    public final void zzt(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzw != j10;
        this.zzw = j10;
    }

    @n1
    public final void zzd(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzar != j10;
        this.zzar = j10;
    }

    @n1
    public final void zzb(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzk != j10;
        this.zzk = j10;
    }

    @n1
    public final void zzc(long j10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzac != j10;
        this.zzac = j10;
    }

    @n1
    public final void zze(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzf, str);
        this.zzf = str;
    }

    @n1
    public final void zzf(@q0 String str) {
        this.zza.zzl().zzt();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.zzaq |= !Objects.equals(this.zzd, str);
        this.zzd = str;
    }

    @n1
    public final void zzg(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzap, str);
        this.zzap = str;
    }

    @n1
    public final void zzh(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zze, str);
        this.zze = str;
    }

    @n1
    public final void zzi(String str) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzah != str;
        this.zzah = str;
    }

    @n1
    public final void zzj(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzu, str);
        this.zzu = str;
    }

    @n1
    public final void zzk(@q0 String str) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzad != str;
        this.zzad = str;
    }

    @n1
    public final void zzd(boolean z10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzz != z10;
        this.zzz = z10;
    }

    @n1
    public final void zzb(int i10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzaf != i10;
        this.zzaf = i10;
    }

    @n1
    public final void zzc(int i10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzae != i10;
        this.zzae = i10;
    }

    @n1
    public final void zza(@q0 byte[] bArr) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzai != bArr;
        this.zzai = bArr;
    }

    @n1
    public final void zzb(boolean z10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzo != z10;
        this.zzo = z10;
    }

    @n1
    public final void zzc(boolean z10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzv != z10;
        this.zzv = z10;
    }

    @n1
    public final void zza(@q0 String str) {
        this.zza.zzl().zzt();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.zzaq |= !Objects.equals(this.zzq, str);
        this.zzq = str;
    }

    @n1
    public final void zzb(@q0 Long l10) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzab, l10);
        this.zzab = l10;
    }

    @n1
    public final void zza(int i10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzy != i10;
        this.zzy = i10;
    }

    @n1
    public final void zza(boolean z10) {
        this.zza.zzl().zzt();
        this.zzaq |= this.zzp != z10;
        this.zzp = z10;
    }

    @n1
    public final void zza(@q0 Boolean bool) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzr, bool);
        this.zzr = bool;
    }

    @n1
    public final void zza(@q0 List<String> list) {
        this.zza.zzl().zzt();
        if (Objects.equals(this.zzt, list)) {
            return;
        }
        this.zzaq = true;
        this.zzt = list != null ? new ArrayList(list) : null;
    }

    @n1
    public final void zza(@q0 Long l10) {
        this.zza.zzl().zzt();
        this.zzaq |= !Objects.equals(this.zzaa, l10);
        this.zzaa = l10;
    }
}