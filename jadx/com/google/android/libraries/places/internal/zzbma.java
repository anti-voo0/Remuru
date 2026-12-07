package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.io.BaseEncoding;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.c
public final class zzbma {
    private Object[] zzd;
    private int zze;
    private static final Logger zzc = Logger.getLogger(zzbma.class.getName());
    public static final zzblv zza = new zzblt();
    static final BaseEncoding zzb = BaseEncoding.d().w();

    public zzbma() {
    }

    private final byte[] zzh(int i10) {
        return (byte[]) this.zzd[i10 + i10];
    }

    private final Object zzi(int i10) {
        return this.zzd[i10 + i10 + 1];
    }

    private final byte[] zzj(int i10) {
        Object objZzi = zzi(i10);
        if (objZzi instanceof byte[]) {
            return (byte[]) objZzi;
        }
        throw null;
    }

    private final int zzk() {
        Object[] objArr = this.zzd;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private final boolean zzl() {
        return this.zze == 0;
    }

    private final void zzm(int i10) {
        Object[] objArr = new Object[i10];
        if (!zzl()) {
            Object[] objArr2 = this.zzd;
            int i11 = this.zze;
            System.arraycopy(objArr2, 0, objArr, 0, i11 + i11);
        }
        this.zzd = objArr;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i10 = 0; i10 < this.zze; i10++) {
            if (i10 != 0) {
                sb2.append(StringUtil.COMMA);
            }
            byte[] bArrZzh = zzh(i10);
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArrZzh, charset);
            sb2.append(str);
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            if (str.endsWith("-bin")) {
                sb2.append(zzb.l(zzj(i10)));
            } else {
                sb2.append(new String(zzj(i10), charset));
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    final int zza() {
        return this.zze;
    }

    @h
    public final Object zzb(zzblw zzblwVar) {
        int i10 = this.zze;
        do {
            i10--;
            if (i10 < 0) {
                return null;
            }
        } while (!Arrays.equals(zzblwVar.zze(), zzh(i10)));
        Object objZzi = zzi(i10);
        if (objZzi instanceof byte[]) {
            return zzblwVar.zzb((byte[]) objZzi);
        }
        throw null;
    }

    public final void zzc(zzblw zzblwVar, Object obj) {
        j0.F(zzblwVar, "key");
        j0.F(obj, "value");
        int i10 = this.zze;
        int i11 = i10 + i10;
        if (i11 == 0 || i11 == zzk()) {
            zzm(Math.max(i11 + i11, 8));
        }
        int i12 = this.zze;
        this.zzd[i12 + i12] = zzblwVar.zze();
        int i13 = this.zze;
        this.zzd[i13 + i13 + 1] = zzblwVar.zza(obj);
        this.zze++;
    }

    public final void zzd(zzblw zzblwVar) {
        if (zzl()) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = this.zze;
            if (i10 >= i12) {
                Arrays.fill(this.zzd, i11 + i11, i12 + i12, (Object) null);
                this.zze = i11;
                return;
            }
            if (!Arrays.equals(zzblwVar.zze(), zzh(i10))) {
                int i13 = i11 + i11;
                this.zzd[i13] = zzh(i10);
                Object objZzi = zzi(i10);
                if (this.zzd instanceof byte[][]) {
                    zzm(zzk());
                }
                this.zzd[i13 + 1] = objZzi;
                i11++;
            }
            i10++;
        }
    }

    @h
    final byte[][] zze() {
        int i10 = this.zze;
        int i11 = i10 + i10;
        byte[][] bArr = new byte[i11][];
        Object[] objArr = this.zzd;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i11);
            return bArr;
        }
        for (int i12 = 0; i12 < this.zze; i12++) {
            int i13 = i12 + i12;
            bArr[i13] = zzh(i12);
            bArr[i13 + 1] = zzj(i12);
        }
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(zzbma zzbmaVar) {
        if (zzbmaVar.zzl()) {
            return;
        }
        int iZzk = zzk();
        int i10 = this.zze;
        int i11 = i10 + i10;
        int i12 = iZzk - i11;
        if (!zzl()) {
            int i13 = zzbmaVar.zze;
            if (i12 < i13 + i13) {
                int i14 = zzbmaVar.zze;
                zzm(i14 + i14 + i11);
            }
        }
        Object[] objArr = zzbmaVar.zzd;
        Object[] objArr2 = this.zzd;
        int i15 = this.zze;
        int i16 = zzbmaVar.zze;
        System.arraycopy(objArr, 0, objArr2, i15 + i15, i16 + i16);
        this.zze += zzbmaVar.zze;
    }

    zzbma(int i10, Object[] objArr) {
        this.zze = i10;
        this.zzd = objArr;
    }
}