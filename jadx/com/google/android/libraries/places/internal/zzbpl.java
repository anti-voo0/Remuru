package com.google.android.libraries.places.internal;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbpl implements zzbpn {
    zzbpl() {
    }

    @Override // com.google.android.libraries.places.internal.zzbpo
    public final /* bridge */ /* synthetic */ int zza(zzbxf zzbxfVar, int i10, Object obj, int i11) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + i10);
        zzbxfVar.zzj(byteBuffer);
        byteBuffer.limit(iLimit);
        return 0;
    }
}