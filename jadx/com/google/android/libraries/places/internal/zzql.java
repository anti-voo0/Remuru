package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.OnFailureListener;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzql implements OnFailureListener {
    final /* synthetic */ n zza;

    zzql(n nVar) {
        this.zza = nVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception e10) {
        Intrinsics.p(e10, "e");
        e10.printStackTrace();
        Unit unit = Unit.f107790a;
        new StringBuilder(String.valueOf(unit).length() + 38);
        "Failed to fetch photo URI with error: ".concat(String.valueOf(unit));
        n nVar = this.zza;
        com.google.android.libraries.places.widget.internal.placedetails.zzbl zzblVar = com.google.android.libraries.places.widget.internal.placedetails.zzbl.zza;
        Result.b(zzblVar);
        nVar.resumeWith(zzblVar);
    }
}