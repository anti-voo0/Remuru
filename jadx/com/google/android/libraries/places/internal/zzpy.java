package com.google.android.libraries.places.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class zzpy extends RecyclerView.e0 {
    final /* synthetic */ zzpz zza;

    @l
    private final View zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpy(@l final zzpz zzpzVar, View itemview) {
        super(itemview);
        Intrinsics.p(itemview, "itemview");
        this.zza = zzpzVar;
        this.zzb = itemview;
        View viewFindViewById = itemview.findViewById(R.id.place_details_compact_layout);
        if (!zzpzVar.zze) {
            viewFindViewById.setClickable(false);
            viewFindViewById.setFocusable(false);
            return;
        }
        y1.I1(viewFindViewById, new zzpv(viewFindViewById));
        viewFindViewById.setClickable(true);
        viewFindViewById.setFocusable(true);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzpx
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                Integer numValueOf = Integer.valueOf(this.zza.getBindingAdapterPosition());
                if (numValueOf.intValue() == -1) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    zzpzVar.zzj.invoke(Integer.valueOf(numValueOf.intValue()));
                }
            }
        });
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.libraries.places.internal.zzpw
            @Override // android.view.View.OnTouchListener
            public final /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
                zzpy.zzc(this.zza, view, motionEvent);
                return false;
            }
        });
    }

    static /* synthetic */ boolean zzc(zzpy zzpyVar, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            zzpyVar.zzb.findViewById(R.id.place_highlight_scrim).setVisibility(0);
        } else if (action == 1 || action == 3) {
            zzpyVar.zzb.findViewById(R.id.place_highlight_scrim).setVisibility(8);
        }
        return false;
    }

    private final void zzd() {
        View view = this.zzb;
        ((TextView) view.findViewById(R.id.place_details_attribution)).setVisibility(8);
        ((ImageView) view.findViewById(R.id.legal_disclosures_icon)).setVisibility(8);
    }

    public final void zza() {
        View view = this.zzb;
        CardView cardView = (CardView) view.findViewById(R.id.place_details_compact_horizontal_card);
        cardView.L(0.0f);
        cardView.getLayoutParams().width = -1;
        cardView.getLayoutParams().height = -2;
        ((ConstraintLayout) view.findViewById(R.id.place_details_compact_layout)).setForeground(null);
        ImageView imageView = (ImageView) view.findViewById(R.id.place_image);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        zzpz zzpzVar = this.zza;
        layoutParams.height = zzpzVar.zzd;
        imageView.getLayoutParams().width = zzpzVar.zzd;
        View viewFindViewById = view.findViewById(R.id.image_loading_failure);
        viewFindViewById.getLayoutParams().height = zzpzVar.zzd;
        viewFindViewById.getLayoutParams().width = zzpzVar.zzd;
        zzd();
    }

    public final void zzb() {
        View view = this.zzb;
        Context context = view.getContext();
        Intrinsics.m(context);
        int i10 = this.zza.zzc;
        int[] PlacesMaterialThemeAttrs = R.styleable.PlacesMaterialThemeAttrs;
        Intrinsics.o(PlacesMaterialThemeAttrs, "PlacesMaterialThemeAttrs");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, PlacesMaterialThemeAttrs);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.PlacesMaterialThemeAttrs_placesCornerRadiusCard, context.getResources().getDimensionPixelSize(R.dimen.gmp_sys_shape_corner_medium_corner_size));
        CardView cardView = (CardView) view.findViewById(R.id.place_details_compact_vertical_card);
        cardView.getLayoutParams().width = context.getResources().getDimensionPixelSize(R.dimen.place_search_horizontal_card_width);
        cardView.L(dimension);
        typedArrayObtainStyledAttributes.recycle();
        view.findViewById(R.id.place_details_compact_layout).getLayoutParams().height = -1;
        ViewGroup.LayoutParams layoutParams = ((Button) view.findViewById(R.id.open_in_maps)).getLayoutParams();
        Intrinsics.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.f40945l = 0;
        layoutParams2.H = 1.0f;
        zzd();
    }
}