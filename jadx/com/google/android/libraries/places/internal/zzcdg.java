package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdg implements zzbme {
    private static final ThreadLocal zza = new ThreadLocal();
    private final zzbfb zzb;
    private final zzbet zzc;

    zzcdg(zzbet zzbetVar, int i10) {
        j0.F(zzbetVar, "defaultInstance cannot be null");
        this.zzc = zzbetVar;
        this.zzb = zzbetVar.zzbp();
    }

    @Override // com.google.android.libraries.places.internal.zzbmc
    public final /* bridge */ /* synthetic */ InputStream zza(Object obj) {
        return new zzcdf((zzbet) obj, this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzbmc
    public final /* bridge */ /* synthetic */ Object zzb(InputStream inputStream) {
        zzbck zzbckVarZzF;
        byte[] bArr;
        if (inputStream instanceof zzcdf) {
            zzcdf zzcdfVar = (zzcdf) inputStream;
            if (zzcdfVar.zzc() == this.zzb) {
                try {
                    return zzcdfVar.zzb();
                } catch (IllegalStateException unused) {
                }
            }
        }
        try {
            if (inputStream instanceof zzbkw) {
                int iAvailable = inputStream.available();
                if (iAvailable <= 0 || iAvailable > 4194304) {
                    if (iAvailable == 0) {
                        return this.zzc;
                    }
                    zzbckVarZzF = null;
                } else {
                    ThreadLocal threadLocal = zza;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i10 = iAvailable;
                    while (i10 > 0) {
                        int i11 = inputStream.read(bArr, iAvailable - i10, i10);
                        if (i11 == -1) {
                            break;
                        }
                        i10 -= i11;
                    }
                    if (i10 != 0) {
                        int i12 = iAvailable - i10;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iAvailable).length() + 21 + String.valueOf(i12).length());
                        sb2.append("size inaccurate: ");
                        sb2.append(iAvailable);
                        sb2.append(" != ");
                        sb2.append(i12);
                        throw new RuntimeException(sb2.toString());
                    }
                    zzbckVarZzF = zzbck.zzG(bArr, 0, iAvailable);
                }
            } else {
                zzbckVarZzF = null;
            }
            if (zzbckVarZzF == null) {
                zzbckVarZzF = zzbck.zzF(inputStream, 4096);
            }
            zzbckVarZzF.zzL(Integer.MAX_VALUE);
            try {
                zzbet zzbetVar = (zzbet) this.zzb.zza(zzbckVarZzF, zzcdh.zza);
                try {
                    zzbckVarZzF.zzb(0);
                    return zzbetVar;
                } catch (zzbdz e10) {
                    throw e10;
                }
            } catch (zzbdz e11) {
                throw new zzbnj(zzbng.zzh.zze("Invalid protobuf byte sequence").zzd(e11), null);
            }
        } catch (IOException e12) {
            throw new RuntimeException(e12);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbme
    public final Class zzc() {
        return this.zzc.getClass();
    }
}