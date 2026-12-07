package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcfa {
    @l
    public static final zzcfi zza(@l Socket socket) throws IOException {
        int i10 = zzcfb.zza;
        Intrinsics.p(socket, "<this>");
        zzcfj zzcfjVar = new zzcfj(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.o(outputStream, "getOutputStream(...)");
        return new zzcer(zzcfjVar, new zzcfc(outputStream, zzcfjVar));
    }

    @l
    public static final zzcfk zzb(@l Socket socket) throws IOException {
        int i10 = zzcfb.zza;
        Intrinsics.p(socket, "<this>");
        zzcfj zzcfjVar = new zzcfj(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.o(inputStream, "getInputStream(...)");
        return new zzces(zzcfjVar, new zzcez(inputStream, zzcfjVar));
    }

    @l
    public static final zzcew zzc(@l zzcfk zzcfkVar) {
        Intrinsics.p(zzcfkVar, "<this>");
        return new zzcfe(zzcfkVar);
    }

    @l
    public static final zzcev zzd(@l zzcfi zzcfiVar) {
        Intrinsics.p(zzcfiVar, "<this>");
        return new zzcfd(zzcfiVar);
    }
}