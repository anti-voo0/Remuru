package com.google.android.libraries.places.internal;

import android.util.Base64;
import com.google.common.base.o0;
import com.google.common.util.concurrent.e1;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import org.apache.commons.io.j;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjn implements e1 {
    final /* synthetic */ zzbgo zza;
    final /* synthetic */ zzjs zzb;

    zzjn(zzjs zzjsVar, zzbgo zzbgoVar) {
        this.zza = zzbgoVar;
        Objects.requireNonNull(zzjsVar);
        this.zzb = zzjsVar;
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable th) {
        zzjs zzjsVar = this.zzb;
        zzjsVar.zzf(false);
        zzjsVar.zza = null;
        zzjsVar.zzb = null;
        zzjsVar.zzc = this.zza;
    }

    @Override // com.google.common.util.concurrent.e1
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        zzjs zzjsVar = this.zzb;
        zzjsVar.zzf(false);
        String strZzc = ((zzbgy) obj).zzc();
        zzbgo zzbgoVar = this.zza;
        try {
            zzjsVar.zza = strZzc;
            List<String> listO = o0.h(j.f116242a).o(strZzc);
            if (listO.size() < 2) {
                throw new IllegalStateException("Invalid JWT format");
            }
            zzjsVar.zzb = Long.valueOf(Long.parseLong(new JSONObject(new String(Base64.decode(listO.get(1), 8), StandardCharsets.UTF_8)).get("exp").toString()));
            zzjsVar.zzc = zzbgoVar;
        } catch (Exception e10) {
            throw new IllegalStateException("Couldn't decode JWT payload", e10);
        }
    }
}