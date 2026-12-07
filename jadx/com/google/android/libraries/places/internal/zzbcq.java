package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbcq extends zzbca {
    private static final Logger zza = Logger.getLogger(zzbcq.class.getName());
    private static final boolean zzb = zzbgb.zza();
    public static final /* synthetic */ int zzf = 0;
    Object zze;

    private zzbcq() {
        throw null;
    }

    public static int zzA(String str) {
        int length;
        try {
            length = zzbge.zza(str);
        } catch (zzbgd unused) {
            length = str.getBytes(zzbdx.zza).length;
        }
        return zzy(length) + length;
    }

    public static int zzB(zzbet zzbetVar) {
        int iZzbv = zzbetVar.zzbv();
        return zzy(iZzbv) + iZzbv;
    }

    public static zzbcq zzx(byte[] bArr, int i10, int i11) {
        return new zzbcn(bArr, i10, i11);
    }

    public static int zzy(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int zzz(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public final void zzC() {
        if (zzc() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzD(String str, zzbgd zzbgdVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzbgdVar);
        byte[] bytes = str.getBytes(zzbdx.zza);
        try {
            int length = bytes.length;
            zzq(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzbco(e10);
        }
    }

    public abstract void zzH(int i10, int i11) throws IOException;

    public abstract void zzI(int i10, int i11) throws IOException;

    public abstract void zzJ(int i10, int i11) throws IOException;

    public abstract void zzK(int i10, int i11) throws IOException;

    public abstract void zzL(int i10, long j10) throws IOException;

    @Override // com.google.android.libraries.places.internal.zzbca
    public abstract void zza(byte[] bArr, int i10, int i11) throws IOException;

    public abstract int zzc();

    public abstract void zzi(int i10, long j10) throws IOException;

    public abstract void zzj(int i10, boolean z10) throws IOException;

    public abstract void zzk(int i10, String str) throws IOException;

    public abstract void zzl(int i10, zzbch zzbchVar) throws IOException;

    public abstract void zzm(int i10, zzbet zzbetVar) throws IOException;

    public abstract void zzn(int i10, zzbch zzbchVar) throws IOException;

    public abstract void zzo(byte b10) throws IOException;

    public abstract void zzp(int i10) throws IOException;

    public abstract void zzq(int i10) throws IOException;

    public abstract void zzr(int i10) throws IOException;

    public abstract void zzs(long j10) throws IOException;

    public abstract void zzt(long j10) throws IOException;

    public abstract void zzw() throws IOException;

    /* synthetic */ zzbcq(byte[] bArr) {
    }
}