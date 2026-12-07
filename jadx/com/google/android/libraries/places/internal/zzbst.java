package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbst extends zzbnw {
    private static final zzbkr zza;
    private static final zzblw zzb;
    private zzbng zzc;
    private zzbma zzd;
    private Charset zze;
    private boolean zzf;

    static {
        zzbss zzbssVar = new zzbss();
        zza = zzbssVar;
        zzb = zzbks.zza(":status", zzbssVar);
    }

    protected zzbst(int i10, zzbzr zzbzrVar, zzcaa zzcaaVar, zzbio zzbioVar) {
        super(i10, zzbzrVar, zzcaaVar, zzbioVar);
        this.zze = StandardCharsets.UTF_8;
    }

    private static Charset zzF(zzbma zzbmaVar) {
        String str = (String) zzbmaVar.zzb(zzbsq.zzg);
        if (str != null) {
            try {
                return Charset.forName(str.split("charset=", 2)[r2.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return StandardCharsets.UTF_8;
    }

    private static void zzG(zzbma zzbmaVar) {
        zzbmaVar.zzd(zzb);
        zzbmaVar.zzd(zzbku.zzb);
        zzbmaVar.zzd(zzbku.zza);
    }

    @h
    private static final zzbng zzH(zzbma zzbmaVar) {
        char cCharAt;
        Integer num = (Integer) zzbmaVar.zzb(zzb);
        if (num == null) {
            return zzbng.zzh.zze("Missing HTTP status code");
        }
        String str = (String) zzbmaVar.zzb(zzbsq.zzg);
        if (str != null && str.length() >= 16) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';')) {
                return null;
            }
        }
        return zzbsq.zza(num.intValue()).zzf("invalid content-type: ".concat(String.valueOf(str)));
    }

    protected final void zzA(zzbma zzbmaVar) {
        j0.F(zzbmaVar, "headers");
        zzbng zzbngVar = this.zzc;
        if (zzbngVar != null) {
            this.zzc = zzbngVar.zzf("headers: ".concat(zzbmaVar.toString()));
            return;
        }
        try {
            if (this.zzf) {
                this.zzc = zzbng.zzh.zze("Received headers twice");
            } else {
                Integer num = (Integer) zzbmaVar.zzb(zzb);
                if (num == null || num.intValue() < 100 || num.intValue() >= 200) {
                    this.zzf = true;
                    zzbng zzbngVarZzH = zzH(zzbmaVar);
                    this.zzc = zzbngVarZzH;
                    if (zzbngVarZzH != null) {
                        this.zzc = zzbngVarZzH.zzf("headers: ".concat(zzbmaVar.toString()));
                        this.zzd = zzbmaVar;
                        this.zze = zzF(zzbmaVar);
                        return;
                    }
                    zzG(zzbmaVar);
                    zzd(zzbmaVar);
                }
            }
            zzbng zzbngVar2 = this.zzc;
            if (zzbngVar2 != null) {
                this.zzc = zzbngVar2.zzf("headers: ".concat(zzbmaVar.toString()));
                this.zzd = zzbmaVar;
                this.zze = zzF(zzbmaVar);
            }
        } catch (Throwable th) {
            zzbng zzbngVar3 = this.zzc;
            if (zzbngVar3 != null) {
                this.zzc = zzbngVar3.zzf("headers: ".concat(zzbmaVar.toString()));
                this.zzd = zzbmaVar;
                this.zze = zzF(zzbmaVar);
            }
            throw th;
        }
    }

    protected final void zzB(zzbxf zzbxfVar, boolean z10) throws Throwable {
        zzbng zzbngVar = this.zzc;
        if (zzbngVar != null) {
            Charset charset = this.zze;
            int i10 = zzbxi.zza;
            j0.F(charset, "charset");
            j0.F(zzbxfVar, "buffer");
            int iZzf = zzbxfVar.zzf();
            byte[] bArr = new byte[iZzf];
            zzbxfVar.zzi(bArr, 0, iZzf);
            this.zzc = zzbngVar.zzf("DATA-----------------------------\n".concat(new String(bArr, charset)));
            zzbxfVar.close();
            if (this.zzc.zzh().length() > 1000 || z10) {
                zzz(this.zzc, false, this.zzd);
                return;
            }
            return;
        }
        if (!this.zzf) {
            zzbxfVar.close();
            zzz(zzbng.zzh.zze("headers not received before payload"), false, new zzbma());
            return;
        }
        int iZzf2 = zzbxfVar.zzf();
        zze(zzbxfVar);
        if (z10) {
            if (iZzf2 > 0) {
                this.zzc = zzbng.zzh.zze("Received unexpected EOS on non-empty DATA frame from server");
            } else {
                this.zzc = zzbng.zzh.zze("Received unexpected EOS on empty DATA frame from server");
            }
            zzbma zzbmaVar = new zzbma();
            this.zzd = zzbmaVar;
            zzg(this.zzc, zzbpd.PROCESSED, false, zzbmaVar);
        }
    }

    protected final void zzC(zzbma zzbmaVar) {
        zzbng zzbngVarZzf;
        j0.F(zzbmaVar, "trailers");
        zzbng zzbngVarZzH = this.zzc;
        if (zzbngVarZzH == null && !this.zzf) {
            zzbngVarZzH = zzH(zzbmaVar);
            this.zzc = zzbngVarZzH;
            if (zzbngVarZzH != null) {
                this.zzd = zzbmaVar;
            }
        }
        if (zzbngVarZzH != null) {
            zzbng zzbngVarZzf2 = zzbngVarZzH.zzf("trailers: ".concat(zzbmaVar.toString()));
            this.zzc = zzbngVarZzf2;
            zzz(zzbngVarZzf2, false, this.zzd);
            return;
        }
        zzbng zzbngVar = (zzbng) zzbmaVar.zzb(zzbku.zzb);
        if (zzbngVar != null) {
            zzbngVarZzf = zzbngVar.zze((String) zzbmaVar.zzb(zzbku.zza));
        } else if (this.zzf) {
            zzbngVarZzf = zzbng.zzc.zze("missing GRPC status in response");
        } else {
            Integer num = (Integer) zzbmaVar.zzb(zzb);
            zzbngVarZzf = (num != null ? zzbsq.zza(num.intValue()) : zzbng.zzh.zze("missing HTTP status code")).zzf("missing GRPC status, inferred error from HTTP status code");
        }
        zzG(zzbmaVar);
        zzf(zzbmaVar, zzbngVarZzf);
    }

    protected abstract void zzz(zzbng zzbngVar, boolean z10, zzbma zzbmaVar);
}