package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.support.v4.media.b;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.v0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.widget.model.AutocompleteListDensity;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.android.libraries.places.widget.model.AutocompleteUiIcon;
import com.google.android.material.color.u;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzq extends RecyclerView.e0 {
    private final TextView zza;
    private final TextView zzb;
    private final ImageView zzc;
    private final FrameLayout zzd;
    private final zznm zze;
    private AutocompletePrediction zzf;
    private boolean zzg;
    private final ForegroundColorSpan zzh;
    private final ForegroundColorSpan zzi;

    public zzq(final zzp zzpVar, View view, zznm zznmVar) {
        super(view);
        this.zzh = new ForegroundColorSpan(u.d(view, R.attr.placesColorOnSurfaceVariant));
        this.zzi = new ForegroundColorSpan(u.d(view, R.attr.placesColorOnSurface));
        this.zza = (TextView) view.findViewById(R.id.autocomplete_prediction_primary_text);
        this.zzb = (TextView) view.findViewById(R.id.autocomplete_prediction_secondary_text);
        this.zzc = (ImageView) view.findViewById(R.id.list_item_icon);
        this.zzd = (FrameLayout) view.findViewById(R.id.list_item_icon_container);
        this.zze = zznmVar;
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.autocomplete.ui.zzo
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.zzc(zzpVar, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzc(zzp zzpVar, View view) {
        AutocompletePrediction autocompletePrediction = this.zzf;
        if (autocompletePrediction == null) {
            return;
        }
        try {
            zzpVar.zza(autocompletePrediction, getAdapterPosition());
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public final void zza(AutocompletePrediction autocompletePrediction, boolean z10) {
        String strConcat;
        this.zzf = autocompletePrediction;
        this.zzg = z10;
        AutocompleteUiCustomization autocompleteUiCustomizationZzo = this.zze.zzo();
        if (autocompleteUiCustomizationZzo != null) {
            AutocompleteUiIcon autocompleteUiIconListItemIcon = autocompleteUiCustomizationZzo.listItemIcon();
            if (autocompleteUiIconListItemIcon != null) {
                int iResourceId = autocompleteUiIconListItemIcon.resourceId();
                if (iResourceId != 0) {
                    this.zzd.setVisibility(0);
                    this.zzc.setImageResource(iResourceId);
                } else {
                    this.zzd.setVisibility(8);
                }
            }
            AutocompleteListDensity autocompleteListDensityListDensity = autocompleteUiCustomizationZzo.listDensity();
            if (autocompleteListDensityListDensity != null && autocompleteListDensityListDensity.ordinal() == 1) {
                this.zza.setSingleLine(false);
                this.zzb.setSingleLine(false);
            }
        }
        this.zza.setText(autocompletePrediction.getPrimaryText(this.zzh));
        SpannableString secondaryText = autocompletePrediction.getSecondaryText(null);
        Integer distanceMeters = this.zzf.getDistanceMeters();
        if (distanceMeters == null) {
            strConcat = "";
        } else {
            double dIntValue = ((double) distanceMeters.intValue()) * 6.21371E-4d;
            if (dIntValue % 1.0d == 0.0d) {
                int i10 = (int) dIntValue;
                strConcat = b.a(new StringBuilder(String.valueOf(i10).length() + 3), i10, " mi");
            } else {
                strConcat = String.valueOf(new DecimalFormat("#.#").format(dIntValue)).concat(" mi");
            }
        }
        TextView textView = this.zzb;
        textView.setVisibility(0);
        if (secondaryText.length() != 0 && strConcat.length() != 0) {
            String strValueOf = String.valueOf(secondaryText);
            SpannableString spannableString = new SpannableString(v0.a(new StringBuilder(strConcat.length() + 5 + strValueOf.length()), strConcat, "  ·  ", strValueOf));
            int length = strConcat.length();
            spannableString.setSpan(this.zzi, length + 2, length + 3, 33);
            textView.setText(spannableString);
            return;
        }
        if (strConcat.length() != 0) {
            textView.setText(strConcat);
        } else if (secondaryText.length() != 0) {
            textView.setText(secondaryText);
        } else {
            textView.setVisibility(8);
        }
    }

    public final boolean zzb() {
        return this.zzg;
    }
}