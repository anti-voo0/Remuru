package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzcew extends ReadableByteChannel, zzcfk {
    @l
    zzceu zze();

    boolean zzf() throws IOException;

    void zzg(long j10) throws IOException;

    byte zzj() throws IOException;

    short zzl() throws IOException;

    int zzm() throws IOException;

    @l
    zzcey zzn(long j10) throws IOException;

    @l
    byte[] zzr(long j10) throws IOException;

    void zzt(long j10) throws IOException;
}