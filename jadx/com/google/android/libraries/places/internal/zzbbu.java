package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.android.libraries.places.internal.zzbbt;
import com.google.android.libraries.places.internal.zzbbu;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbbu<MessageType extends zzbbu<MessageType, BuilderType>, BuilderType extends zzbbt<MessageType, BuilderType>> implements zzbet {
    protected int zza = 0;

    protected static void zzbm(Iterable iterable, List list) {
        zzbbt.zzv(iterable, list);
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final zzbch zzbi() {
        try {
            int iZzbv = zzbv();
            zzbch zzbchVar = zzbch.zzb;
            byte[] bArr = new byte[iZzbv];
            int i10 = zzbcq.zzf;
            zzbcn zzbcnVar = new zzbcn(bArr, 0, iZzbv);
            zzbJ(zzbcnVar);
            zzbcnVar.zzC();
            return new zzbcg(bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(v0.a(new StringBuilder(name.length() + 72), "Serializing ", name, " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final byte[] zzbj() {
        try {
            int iZzbv = zzbv();
            byte[] bArr = new byte[iZzbv];
            int i10 = zzbcq.zzf;
            zzbcn zzbcnVar = new zzbcn(bArr, 0, iZzbv);
            zzbJ(zzbcnVar);
            zzbcnVar.zzC();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(v0.a(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final void zzbk(OutputStream outputStream) throws IOException {
        int iZzbv = zzbv();
        int i10 = zzbcq.zzf;
        if (iZzbv > 4096) {
            iZzbv = 4096;
        }
        zzbcp zzbcpVar = new zzbcp(outputStream, iZzbv);
        zzbJ(zzbcpVar);
        zzbcpVar.zzw();
    }

    int zzbl(zzbfh zzbfhVar) {
        throw null;
    }
}