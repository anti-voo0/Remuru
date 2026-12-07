package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.net.URI;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbvm {
    public final URI zza;
    public final zzbmr zzb;

    public zzbvm(URI uri, zzbmr zzbmrVar) {
        j0.F(uri, "targetUri");
        this.zza = uri;
        j0.F(zzbmrVar, "provider");
        this.zzb = zzbmrVar;
    }
}