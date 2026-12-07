package com.google.android.libraries.places.widget.internal.placedetails;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.h1;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.widget.model.Orientation;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.k;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzas {

    @l
    private final View zza;

    @m
    private final zzpp zzb;

    @l
    private final r0 zzc;
    private final int zzd;

    @l
    private final Orientation zze;

    public zzas(@l View view, @m zzpp zzppVar, @l r0 lifecycleScope, @h1 int i10, @l Orientation orientation) {
        Intrinsics.p(view, "view");
        Intrinsics.p(lifecycleScope, "lifecycleScope");
        Intrinsics.p(orientation, "orientation");
        this.zza = view;
        this.zzb = zzppVar;
        this.zzc = lifecycleScope;
        this.zzd = i10;
        this.zze = orientation;
    }

    static /* synthetic */ void zzf(zzas zzasVar, boolean z10, boolean z11, zzbq zzbqVar) {
        View view = zzasVar.zza;
        view.findViewById(R.id.image_loading_failure).setVisibility(8);
        if (z10 && z11) {
            ImageView imageView = (ImageView) view.findViewById(R.id.place_image);
            View viewFindViewById = view.findViewById(R.id.place_image_container);
            imageView.setVisibility(0);
            viewFindViewById.setVisibility(0);
            if (zzbqVar instanceof zzbm) {
                k.f(zzasVar.zzc, null, null, new zzar(zzasVar, zzbqVar, imageView, null), 3, null);
                return;
            }
            if (zzbqVar instanceof zzbn) {
                imageView.setImageDrawable(view.getContext().getResources().getDrawable(R.drawable.place_details_image_loading_background, new ContextThemeWrapper(view.getContext(), zzasVar.zzd).getTheme()));
                return;
            }
            if (zzbqVar instanceof zzbo) {
                return;
            }
            if (zzbqVar instanceof zzbp) {
                imageView.setImageDrawable(view.getContext().getResources().getDrawable(zzasVar.zze == Orientation.HORIZONTAL ? R.drawable.place_details_placeholder_horizontal : R.drawable.place_details_placeholder_vertical, new ContextThemeWrapper(view.getContext(), zzasVar.zzd).getTheme()));
            } else {
                if (!(zzbqVar instanceof zzbl)) {
                    throw new NoWhenBranchMatchedException();
                }
                zzasVar.zzg(imageView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(ImageView imageView) {
        View view = this.zza;
        imageView.setImageDrawable(view.getContext().getResources().getDrawable(R.drawable.place_details_image_loading_background, new ContextThemeWrapper(view.getContext(), this.zzd).getTheme()));
        view.findViewById(R.id.image_loading_failure).setVisibility(0);
    }

    private static final void zzh(TextView textView, CharSequence charSequence, boolean z10) {
        if (!z10 || charSequence == null || StringsKt.O3(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public final void zza() {
        int lineHeight;
        Orientation orientation = this.zze;
        Orientation orientation2 = Orientation.HORIZONTAL;
        if (orientation == orientation2) {
            lineHeight = ((Button) this.zza.findViewById(R.id.open_in_maps_icon_measurement)).getLineHeight();
        } else {
            View viewFindViewById = this.zza.findViewById(R.id.open_in_maps);
            Intrinsics.n(viewFindViewById, "null cannot be cast to non-null type android.widget.Button");
            lineHeight = ((Button) viewFindViewById).getLineHeight();
        }
        View view = this.zza;
        Drawable drawable = view.getContext().getDrawable(R.drawable.open_in_new);
        if (drawable != null) {
            drawable.setBounds(0, 0, lineHeight, lineHeight);
        } else {
            drawable = null;
        }
        if (orientation != orientation2) {
            View viewFindViewById2 = view.findViewById(R.id.open_in_maps);
            Intrinsics.o(viewFindViewById2, "findViewById(...)");
            ((TextView) viewFindViewById2).setCompoundDrawablesRelative(null, null, drawable, null);
            return;
        }
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.open_in_maps);
        imageButton.setImageDrawable(drawable);
        imageButton.getLayoutParams().height = imageButton.getPaddingBottom() + imageButton.getPaddingTop() + lineHeight;
        imageButton.getLayoutParams().width = imageButton.getPaddingEnd() + imageButton.getPaddingStart() + lineHeight;
    }

    public final void zzb(@l Place place, boolean z10, boolean z11) {
        Intrinsics.p(place, "place");
        View view = this.zza;
        TextView textView = (TextView) view.findViewById(R.id.place_address);
        TextView textView2 = (TextView) view.findViewById(R.id.place_name);
        if (z10) {
            textView.setMaxLines(1);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView.setEllipsize(truncateAt);
            textView2.setMaxLines(1);
            textView2.setEllipsize(truncateAt);
        }
        Intrinsics.m(textView2);
        zzh(textView2, place.getDisplayName(), true);
        Intrinsics.m(textView);
        zzh(textView, place.getFormattedAddress(), z11);
    }

    public final void zzc(@l final zzbq placeImage, final boolean z10, final boolean z11) {
        Intrinsics.p(placeImage, "placeImage");
        this.zza.post(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzap
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzas.zzf(this.zza, z10, z11, placeImage);
            }
        });
    }
}