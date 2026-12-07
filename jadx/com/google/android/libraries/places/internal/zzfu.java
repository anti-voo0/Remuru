package com.google.android.libraries.places.internal;

import com.android.volley.q;
import com.android.volley.toolbox.t;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfu extends t {
    final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfu(zzfy zzfyVar, int i10, String str, JSONObject jSONObject, q.b bVar, q.a aVar, Map map) {
        super(0, str, null, bVar, aVar);
        this.zza = map;
        Objects.requireNonNull(zzfyVar);
    }

    @Override // com.android.volley.n
    public final Map getHeaders() {
        return this.zza;
    }
}