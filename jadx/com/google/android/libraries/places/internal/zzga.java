package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.q;
import com.android.volley.toolbox.r;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzga extends r {
    final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzga(zzge zzgeVar, String str, q.b bVar, int i10, int i11, ImageView.ScaleType scaleType, Bitmap.Config config, q.a aVar, Map map) {
        super(str, bVar, 0, 0, scaleType, config, aVar);
        this.zza = map;
        Objects.requireNonNull(zzgeVar);
    }

    @Override // com.android.volley.n
    public final Map getHeaders() {
        return this.zza;
    }
}