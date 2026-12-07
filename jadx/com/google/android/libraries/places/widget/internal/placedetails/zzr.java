package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.ConsumerAlert;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzox;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzr {

    @l
    private final Context zza;
    private final int zzb;

    @l
    private final View zzc;

    @l
    private final TextView zzd;

    @l
    private final TextView zze;

    public zzr(@l Context context, int i10, @l View view) {
        Intrinsics.p(context, "context");
        Intrinsics.p(view, "view");
        this.zza = context;
        this.zzb = i10;
        View viewFindViewById = view.findViewById(R.id.consumer_alert);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        this.zzc = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.consumer_alert_overview);
        Intrinsics.o(viewFindViewById2, "findViewById(...)");
        this.zzd = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.consumer_alert_details);
        Intrinsics.o(viewFindViewById3, "findViewById(...)");
        this.zze = (TextView) viewFindViewById3;
    }

    static /* synthetic */ void zzb(zzr zzrVar) {
        TextView textView = zzrVar.zze;
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        Intrinsics.o(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
        Drawable drawable = compoundDrawablesRelative[2];
        if (drawable != null) {
            int lineHeight = textView.getLineHeight();
            drawable.setBounds(0, 0, lineHeight, lineHeight);
            textView.setCompoundDrawablesRelative(null, null, drawable, null);
        }
    }

    public final void zza(@l Place place) {
        Intrinsics.p(place, "place");
        final ConsumerAlert consumerAlert = place.getConsumerAlert();
        if (consumerAlert == null) {
            this.zzc.setVisibility(8);
            return;
        }
        this.zzc.setVisibility(0);
        this.zzd.setText(consumerAlert.getOverview());
        TextView textView = this.zze;
        textView.post(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzr.zzb(this.zza);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzp
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                zzr zzrVar = this.zza;
                new zzox(zzrVar.zza, zzrVar.zzb, consumerAlert).show();
            }
        });
    }
}