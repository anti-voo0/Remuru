package com.google.android.libraries.places.internal;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcfe implements zzcew {

    @l
    @JvmField
    public final zzcfk zza;

    @l
    @JvmField
    public final zzceu zzb;

    @JvmField
    public boolean zzc;

    public zzcfe(@l zzcfk source) {
        Intrinsics.p(source, "source");
        this.zza = source;
        this.zzb = new zzceu();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, com.google.android.libraries.places.internal.zzcfk
    public final void close() throws IOException {
        if (this.zzc) {
            return;
        }
        this.zzc = true;
        this.zza.close();
        zzceu zzceuVar = this.zzb;
        zzceuVar.zzt(zzceuVar.zzb());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.zzc;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@l ByteBuffer sink) {
        Intrinsics.p(sink, "sink");
        zzceu zzceuVar = this.zzb;
        if (zzceuVar.zzb() == 0 && this.zza.zza(zzceuVar, 8192L) == -1) {
            return -1;
        }
        return zzceuVar.read(sink);
    }

    @l
    public final String toString() {
        zzcfk zzcfkVar = this.zza;
        StringBuilder sb2 = new StringBuilder(zzcfkVar.toString().length() + 8);
        sb2.append("buffer(");
        sb2.append(zzcfkVar);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzcfk
    public final long zza(@l zzceu sink, long j10) {
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 15);
            sb2.append("byteCount < 0: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        zzceu zzceuVar = this.zzb;
        if (zzceuVar.zzb() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.zza.zza(zzceuVar, 8192L) == -1) {
                return -1L;
            }
        }
        return zzceuVar.zza(sink, Math.min(j10, zzceuVar.zzb()));
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    @l
    public final zzceu zze() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final boolean zzf() {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        zzceu zzceuVar = this.zzb;
        return zzceuVar.zzf() && this.zza.zza(zzceuVar, 8192L) == -1;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final void zzg(long j10) throws EOFException {
        zzceu zzceuVar;
        if (j10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 15);
            sb2.append("byteCount < 0: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        do {
            zzceuVar = this.zzb;
            if (zzceuVar.zzb() >= j10) {
                return;
            }
        } while (this.zza.zza(zzceuVar, 8192L) != -1);
        throw new EOFException();
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final byte zzj() throws EOFException {
        zzg(1L);
        return this.zzb.zzj();
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final short zzl() throws EOFException {
        zzg(2L);
        return this.zzb.zzl();
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final int zzm() throws EOFException {
        zzg(4L);
        return this.zzb.zzm();
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    @l
    public final zzcey zzn(long j10) throws EOFException {
        zzg(j10);
        return this.zzb.zzn(j10);
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    @l
    public final byte[] zzr(long j10) throws EOFException {
        zzg(j10);
        return this.zzb.zzr(j10);
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final void zzt(long j10) throws EOFException {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            zzceu zzceuVar = this.zzb;
            if (zzceuVar.zzb() == 0 && this.zza.zza(zzceuVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, zzceuVar.zzb());
            zzceuVar.zzt(jMin);
            j10 -= jMin;
        }
    }
}