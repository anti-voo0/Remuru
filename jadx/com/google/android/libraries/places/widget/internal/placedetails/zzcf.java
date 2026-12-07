package com.google.android.libraries.places.widget.internal.placedetails;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcf extends RecyclerView.e0 {

    @l
    private final ConstraintLayout zza;

    @l
    private final ImageView zzb;

    @l
    private final TextView zzc;

    @l
    private final TextView zzd;

    @l
    private final RatingStarsView zze;

    @l
    private final TextView zzf;

    @l
    private final TextView zzg;

    @l
    private final ImageView zzh;

    @l
    private final TextView zzi;

    @l
    private final TextView zzj;

    @l
    private final TextView zzk;

    @l
    private final View zzl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcf(@l View itemView) {
        super(itemView);
        Intrinsics.p(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.author_attribution);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        this.zza = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.author_image);
        Intrinsics.o(viewFindViewById2, "findViewById(...)");
        this.zzb = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.author_name);
        Intrinsics.o(viewFindViewById3, "findViewById(...)");
        this.zzc = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.publish_time);
        Intrinsics.o(viewFindViewById4, "findViewById(...)");
        this.zzd = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.rating_stars);
        Intrinsics.o(viewFindViewById5, "findViewById(...)");
        this.zze = (RatingStarsView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.review_text);
        Intrinsics.o(viewFindViewById6, "findViewById(...)");
        this.zzf = (TextView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.visit_date);
        Intrinsics.o(viewFindViewById7, "findViewById(...)");
        this.zzg = (TextView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.review_options);
        Intrinsics.o(viewFindViewById8, "findViewById(...)");
        this.zzh = (ImageView) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.translated_by_google);
        Intrinsics.o(viewFindViewById9, "findViewById(...)");
        this.zzi = (TextView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.see_original);
        Intrinsics.o(viewFindViewById10, "findViewById(...)");
        this.zzj = (TextView) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.see_translation);
        Intrinsics.o(viewFindViewById11, "findViewById(...)");
        this.zzk = (TextView) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.translation_options);
        Intrinsics.o(viewFindViewById12, "findViewById(...)");
        this.zzl = viewFindViewById12;
    }

    @l
    public final ConstraintLayout zza() {
        return this.zza;
    }

    @l
    public final ImageView zzb() {
        return this.zzb;
    }

    @l
    public final TextView zzc() {
        return this.zzc;
    }

    @l
    public final TextView zzd() {
        return this.zzd;
    }

    @l
    public final RatingStarsView zze() {
        return this.zze;
    }

    @l
    public final TextView zzf() {
        return this.zzf;
    }

    @l
    public final TextView zzg() {
        return this.zzg;
    }

    @l
    public final ImageView zzh() {
        return this.zzh;
    }

    @l
    public final TextView zzi() {
        return this.zzi;
    }

    @l
    public final TextView zzj() {
        return this.zzj;
    }

    @l
    public final TextView zzk() {
        return this.zzk;
    }

    @l
    public final View zzl() {
        return this.zzl;
    }
}