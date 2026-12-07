package com.google.android.libraries.places.internal;

import android.net.Uri;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzqk implements Function1 {
    final /* synthetic */ n zza;

    zzqk(n nVar) {
        this.zza = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Uri uri = ((FetchResolvedPhotoUriResponse) obj).getUri();
        if (uri == null) {
            n nVar = this.zza;
            com.google.android.libraries.places.widget.internal.placedetails.zzbp zzbpVar = com.google.android.libraries.places.widget.internal.placedetails.zzbp.zza;
            Result.b(zzbpVar);
            nVar.resumeWith(zzbpVar);
        } else {
            n nVar2 = this.zza;
            com.google.android.libraries.places.widget.internal.placedetails.zzbm zzbmVar = new com.google.android.libraries.places.widget.internal.placedetails.zzbm(uri);
            Result.b(zzbmVar);
            nVar2.resumeWith(zzbmVar);
        }
        return Unit.f107790a;
    }
}