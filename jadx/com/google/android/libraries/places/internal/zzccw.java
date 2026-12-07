package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzccw implements zzcda {
    private static final Logger zza = Logger.getLogger(zzcct.class.getName());
    private static final zzcey zzb;

    static {
        zzcey zzceyVar = zzcey.zza;
        zzb = zzcex.zza("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    static /* synthetic */ IllegalArgumentException zzc(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    static /* synthetic */ int zze(int i10, byte b10, short s10) throws IOException {
        if ((b10 & 8) != 0) {
            i10--;
        }
        if (s10 <= i10) {
            return i10 - s10;
        }
        throw zzi("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s10), Integer.valueOf(i10));
    }

    static /* synthetic */ int zzf(zzcew zzcewVar) {
        return (zzcewVar.zzj() & 255) | ((zzcewVar.zzj() & 255) << 16) | ((zzcewVar.zzj() & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException zzi(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    @Override // com.google.android.libraries.places.internal.zzcda
    public final zzccm zza(zzcew zzcewVar, boolean z10) {
        return new zzccu(zzcewVar, 4096, true);
    }

    @Override // com.google.android.libraries.places.internal.zzcda
    public final zzccn zzb(zzcev zzcevVar, boolean z10) {
        return new zzccv(zzcevVar, true);
    }
}