package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.h1;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AccessibilityOptions;
import com.google.android.libraries.places.api.model.Money;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.zzga;
import com.google.android.libraries.places.internal.zzed;
import com.google.android.libraries.places.internal.zzol;
import com.google.android.libraries.places.internal.zzph;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzad {

    @l
    private final View zza;

    @l
    private final Context zzb;
    private final int zzc;

    @m
    private final zzed zzd;

    @l
    private final zzab zze;

    @l
    private final TextView zzf;

    @l
    private final View zzg;

    @l
    private final LinearLayout zzh;

    @l
    private final TextView zzi;

    @l
    private final TextView zzj;

    @l
    private final TextView zzk;

    @l
    private final ImageView zzl;

    @l
    private final TextView zzm;

    @l
    private final TextView zzn;

    @l
    private final TextView zzo;

    @l
    private final TextView zzp;

    @l
    private final TextView zzq;

    @l
    private final TextView zzr;

    @l
    private final View zzs;

    public zzad(@l View view, @l Context context, @h1 int i10, @m zzed zzedVar, @l zzab widget) {
        Intrinsics.p(view, "view");
        Intrinsics.p(context, "context");
        Intrinsics.p(widget, "widget");
        this.zza = view;
        this.zzb = context;
        this.zzc = i10;
        this.zzd = zzedVar;
        this.zze = widget;
        View viewFindViewById = view.findViewById(R.id.place_rating);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        this.zzf = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rating_stars);
        Intrinsics.o(viewFindViewById2, "findViewById(...)");
        this.zzg = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.place_rating_container);
        Intrinsics.o(viewFindViewById3, "findViewById(...)");
        this.zzh = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.place_rating_count);
        Intrinsics.o(viewFindViewById4, "findViewById(...)");
        this.zzi = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.place_type);
        Intrinsics.o(viewFindViewById5, "findViewById(...)");
        this.zzj = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.place_price);
        Intrinsics.o(viewFindViewById6, "findViewById(...)");
        this.zzk = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.wheelchair_accessibility_icon);
        Intrinsics.o(viewFindViewById7, "findViewById(...)");
        this.zzl = (ImageView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.place_wheelchair_icon_label);
        Intrinsics.o(viewFindViewById8, "findViewById(...)");
        this.zzm = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.place_type_price_spacer);
        Intrinsics.o(viewFindViewById9, "findViewById(...)");
        this.zzn = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R.id.place_price_a11y_spacer);
        Intrinsics.o(viewFindViewById10, "findViewById(...)");
        this.zzo = (TextView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(R.id.place_open_status);
        Intrinsics.o(viewFindViewById11, "findViewById(...)");
        this.zzp = (TextView) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(R.id.place_open_status_and_time_spacer);
        Intrinsics.o(viewFindViewById12, "findViewById(...)");
        this.zzq = (TextView) viewFindViewById12;
        View viewFindViewById13 = view.findViewById(R.id.place_next_open_or_close_time);
        Intrinsics.o(viewFindViewById13, "findViewById(...)");
        this.zzr = (TextView) viewFindViewById13;
        View viewFindViewById14 = view.findViewById(R.id.open_in_maps);
        Intrinsics.o(viewFindViewById14, "findViewById(...)");
        this.zzs = viewFindViewById14;
    }

    static /* synthetic */ void zzg(zzad zzadVar, Place place, zzo zzoVar, View view) {
        zzadVar.zzh(zzi(place));
        if (zzoVar != null) {
            zzoVar.zze(zzadVar.zzb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh(Intent intent) {
        try {
            this.zzb.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            new zzph(this.zzb, this.zzc).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent zzi(Place place) {
        Uri googleMapsUri = place.getGoogleMapsUri();
        if (googleMapsUri == null) {
            String formattedAddress = place.getFormattedAddress();
            String id2 = place.getId();
            StringBuilder sb2 = new StringBuilder(String.valueOf(formattedAddress).length() + 64 + String.valueOf(id2).length());
            sb2.append("https://www.google.com/maps/search/?api=1&query=");
            sb2.append(formattedAddress);
            sb2.append("&query_place_id=");
            sb2.append(id2);
            googleMapsUri = Uri.parse(sb2.toString());
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(googleMapsUri);
        return intent;
    }

    private static final void zzj(View view, CharSequence charSequence, boolean z10) {
        if (!z10 || charSequence == null || StringsKt.O3(charSequence)) {
            view.setVisibility(8);
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        view.setVisibility(0);
    }

    public final void zza(@l Place place, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, @m zzo zzoVar) {
        Integer userRatingCount;
        String string;
        String currencyCode;
        String string2;
        zzab zzabVar;
        Intrinsics.p(place, "place");
        if (place.getConsumerAlert() == null || !((zzabVar = this.zze) == zzab.zza || zzabVar == zzab.zzc)) {
            Double rating = place.getRating();
            if (rating == null || place.getUserRatingCount() == null || ((userRatingCount = place.getUserRatingCount()) != null && userRatingCount.intValue() == 0)) {
                TextView textView = this.zzf;
                Context context = this.zzb;
                zzj(textView, context.getString(R.string.place_details_no_reviews), z10);
                this.zzg.setVisibility(8);
                this.zzi.setVisibility(8);
                this.zzh.setContentDescription(context.getResources().getString(R.string.place_details_no_reviews));
            } else {
                TextView textView2 = this.zzf;
                zzj(textView2, rating.toString(), z10);
                View view = this.zzg;
                if (view instanceof RatingStarsView) {
                    RatingStarsView ratingStarsView = (RatingStarsView) view;
                    ratingStarsView.getLayoutParams().height = textView2.getLineHeight();
                    ratingStarsView.zza(rating.doubleValue());
                } else {
                    view.getLayoutParams().height = textView2.getLineHeight();
                    view.getLayoutParams().width = textView2.getLineHeight();
                }
                zzj(view, rating.toString(), z10);
                int iDoubleValue = Intrinsics.c(rating, 1.0d) ? (int) rating.doubleValue() : 5;
                LinearLayout linearLayout = this.zzh;
                Context context2 = this.zzb;
                linearLayout.setContentDescription(context2.getResources().getQuantityString(R.plurals.place_details_ratings_content_description, iDoubleValue, rating.toString()));
                Integer userRatingCount2 = place.getUserRatingCount();
                if (userRatingCount2 != null) {
                    string = context2.getString(R.string.place_details_review_count, NumberFormat.getNumberInstance(Locale.getDefault()).format(userRatingCount2));
                    Intrinsics.o(string, "getString(...)");
                } else {
                    string = null;
                }
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(new zzac(this, place, zzoVar), 1, spannableString.length() - 1, 33);
                TextView textView3 = this.zzi;
                zzj(textView3, spannableString, z10);
                textView3.setMovementMethod(new LinkMovementMethod());
                Resources resources = context2.getResources();
                int i10 = R.plurals.place_details_review_count_a11y_label;
                Integer userRatingCount3 = place.getUserRatingCount();
                textView3.setContentDescription(resources.getQuantityString(i10, userRatingCount3 != null ? userRatingCount3.intValue() : 0, place.getUserRatingCount()));
            }
        } else {
            this.zzf.setVisibility(8);
            this.zzg.setVisibility(8);
            this.zzi.setVisibility(8);
        }
        TextView textView4 = this.zzj;
        zzj(textView4, place.getPrimaryTypeDisplayName(), z11);
        TextView textView5 = this.zzk;
        Context context3 = this.zzb;
        Intrinsics.p(context3, "context");
        zzga zzgaVarZza = place.zza();
        Money moneyZza = zzgaVarZza != null ? zzgaVarZza.zza() : null;
        zzga zzgaVarZza2 = place.zza();
        Money moneyZzb = zzgaVarZza2 != null ? zzgaVarZza2.zzb() : null;
        if (moneyZza == null || (currencyCode = moneyZza.getCurrencyCode()) == null) {
            currencyCode = moneyZzb != null ? moneyZzb.getCurrencyCode() : null;
        }
        if (place.zza() == null || currencyCode == null || moneyZza == null) {
            string2 = null;
        } else {
            Currency currency = Currency.getInstance(currencyCode);
            Intrinsics.o(currency, "getInstance(...)");
            String symbol = currency.getSymbol(Locale.getDefault());
            Intrinsics.o(symbol, "getSymbol(...)");
            string2 = moneyZzb != null ? context3.getString(R.string.place_details_price_range, symbol, moneyZza.getUnits(), moneyZzb.getUnits()) : context3.getString(R.string.place_details_price_range_no_upper_bound, symbol, moneyZza.getUnits());
        }
        if (string2 == null) {
            Integer priceLevel = place.getPriceLevel();
            string2 = (priceLevel != null && priceLevel.intValue() == 1) ? context3.getString(R.string.place_details_price_level_1) : (priceLevel != null && priceLevel.intValue() == 2) ? context3.getString(R.string.place_details_price_level_2) : (priceLevel != null && priceLevel.intValue() == 3) ? context3.getString(R.string.place_details_price_level_3) : (priceLevel != null && priceLevel.intValue() == 4) ? context3.getString(R.string.place_details_price_level_4) : null;
        }
        zzj(textView5, string2, z12);
        AccessibilityOptions accessibilityOptions = place.getAccessibilityOptions();
        if ((accessibilityOptions != null ? accessibilityOptions.getWheelchairAccessibleEntrance() : null) == Place.BooleanPlaceAttributeValue.TRUE && z13) {
            ImageView imageView = this.zzl;
            imageView.setVisibility(0);
            TextView textView6 = this.zzm;
            imageView.getLayoutParams().height = textView6.getLineHeight();
            imageView.getLayoutParams().width = textView6.getLineHeight();
            if (textView4.getVisibility() == 8 && textView5.getVisibility() == 8) {
                textView6.setVisibility(0);
            } else {
                textView6.setVisibility(8);
            }
        } else {
            this.zzl.setVisibility(8);
            this.zzm.setVisibility(8);
        }
        TextView textView7 = this.zzp;
        zzj(textView7, zzag.zzc(place, context3), z14);
        textView7.setTextColor(zzag.zza(place, context3, this.zzc));
        TextView textView8 = this.zzr;
        zzed zzedVar = this.zzd;
        zzj(textView8, zzag.zzb(place, zzedVar != null ? zzedVar.zza() : null, context3), z14);
        if (textView4.getVisibility() == 0 && (textView5.getVisibility() == 0 || this.zzl.getVisibility() == 0)) {
            this.zzn.setVisibility(0);
        } else {
            this.zzn.setVisibility(8);
        }
        if (textView5.getVisibility() == 0 && this.zzl.getVisibility() == 0) {
            this.zzo.setVisibility(0);
        } else {
            this.zzo.setVisibility(8);
        }
        if (textView7.getVisibility() == 0 && textView8.getVisibility() == 0) {
            this.zzq.setVisibility(0);
        } else {
            this.zzq.setVisibility(8);
        }
    }

    public final void zzb(@l final Place place, @m final zzo zzoVar) {
        Intrinsics.p(place, "place");
        View view = this.zzs;
        view.setVisibility(0);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzaa
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                zzad.zzg(this.zza, place, zzoVar, view2);
            }
        });
        zzol.zza(view, this.zza, this.zzb, 48, 48);
    }

    public final void zzc() {
        this.zzf.setVisibility(8);
        this.zzg.setVisibility(8);
        this.zzi.setVisibility(8);
        this.zzj.setVisibility(8);
        this.zzk.setVisibility(8);
        this.zzl.setVisibility(8);
        this.zzm.setVisibility(8);
        this.zzn.setVisibility(8);
        this.zzo.setVisibility(8);
        this.zzp.setVisibility(8);
        this.zzq.setVisibility(8);
        this.zzr.setVisibility(8);
        this.zzs.setVisibility(8);
    }
}