package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.base.q0;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbrw extends zzbmr {
    private static final boolean zza = zzbkt.zza(zzbrw.class.getClassLoader());

    @Override // com.google.android.libraries.places.internal.zzbml
    public final zzbmq zza(URI uri, zzbmj zzbmjVar) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        j0.F(path, "targetPath");
        j0.y(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        return new zzbrv(uri.getAuthority(), path.substring(1), zzbmjVar, zzbsq.zzm, q0.e(), zza);
    }

    @Override // com.google.android.libraries.places.internal.zzbml
    public final String zzb() {
        return "dns";
    }

    @Override // com.google.android.libraries.places.internal.zzbmr
    protected final boolean zzc() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbmr
    public final int zzd() {
        return 5;
    }

    @Override // com.google.android.libraries.places.internal.zzbmr
    public final Collection zze() {
        return Collections.singleton(InetSocketAddress.class);
    }
}