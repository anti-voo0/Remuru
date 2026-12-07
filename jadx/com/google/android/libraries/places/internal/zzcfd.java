package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcfd implements zzcev {

    @l
    @JvmField
    public final zzcfi zza;

    @l
    @JvmField
    public final zzceu zzb;

    @JvmField
    public boolean zzc;

    public zzcfd(@l zzcfi sink) {
        Intrinsics.p(sink, "sink");
        this.zza = sink;
        this.zzb = new zzceu();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, com.google.android.libraries.places.internal.zzcfi
    public final void close() throws Throwable {
        Throwable th;
        if (this.zzc) {
            return;
        }
        try {
            zzceu zzceuVar = this.zzb;
            th = null;
            if (zzceuVar.zzb() > 0) {
                this.zza.zzc(zzceuVar, zzceuVar.zzb());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.zza.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.zzc = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzcev, com.google.android.libraries.places.internal.zzcfi, java.io.Flushable
    public final void flush() throws IOException {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        zzceu zzceuVar = this.zzb;
        if (zzceuVar.zzb() > 0) {
            this.zza.zzc(zzceuVar, zzceuVar.zzb());
        }
        this.zza.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.zzc;
    }

    @l
    public final String toString() {
        zzcfi zzcfiVar = this.zza;
        StringBuilder sb2 = new StringBuilder(zzcfiVar.toString().length() + 8);
        sb2.append("buffer(");
        sb2.append(zzcfiVar);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@l ByteBuffer source) throws IOException {
        Intrinsics.p(source, "source");
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.zzb.write(source);
        zza();
        return iWrite;
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    @l
    public final zzcev zzH(@l String string) {
        Intrinsics.p(string, "string");
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        this.zzb.zzv(string);
        return zza();
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    @l
    public final zzcev zzI(@l byte[] source) {
        Intrinsics.p(source, "source");
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        this.zzb.zzy(source);
        return zza();
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    @l
    public final zzcev zzJ(int i10) {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        this.zzb.zzA(i10);
        return zza();
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    @l
    public final zzcev zzK(int i10) {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        this.zzb.zzB(i10);
        return zza();
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    @l
    public final zzcev zzL(int i10) {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        this.zzb.zzC(i10);
        return zza();
    }

    @l
    public final zzcev zza() throws IOException {
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        zzceu zzceuVar = this.zzb;
        long jZzi = zzceuVar.zzi();
        if (jZzi > 0) {
            this.zza.zzc(zzceuVar, jZzi);
        }
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcfi
    public final void zzc(@l zzceu source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        if (this.zzc) {
            throw new IllegalStateException("closed");
        }
        this.zzb.zzc(source, j10);
        zza();
    }
}