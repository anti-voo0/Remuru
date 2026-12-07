package com.google.android.libraries.places.widget.internal.placedetails;

import android.text.style.ClickableSpan;
import android.view.View;
import com.google.android.libraries.places.api.model.Place;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzac extends ClickableSpan {
    final /* synthetic */ zzad zza;
    final /* synthetic */ Place zzb;
    final /* synthetic */ zzo zzc;

    zzac(zzad zzadVar, Place place, zzo zzoVar) {
        this.zza = zzadVar;
        this.zzb = place;
        this.zzc = zzoVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.p(widget, "widget");
        zzad zzadVar = this.zza;
        zzadVar.zzh(zzad.zzi(this.zzb));
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zzf(zzadVar.zzb);
        }
    }
}