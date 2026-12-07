package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.annotation.h1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.Review;
import com.google.android.libraries.places.internal.zzol;
import com.google.android.libraries.places.internal.zzph;
import com.google.android.libraries.places.internal.zzpi;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.k;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzci extends RecyclerView.h {
    public static final /* synthetic */ int zza = 0;

    @l
    private static final Lazy zzf = LazyKt.c(zzcd.zza);

    @l
    private final List zzb;

    @l
    private final r0 zzc;
    private final int zzd;

    @l
    private final Function0 zze;

    @m
    private final zzpi zzg;

    public zzci(@l List reviews, @m zzpi zzpiVar, @l r0 scope, @h1 int i10, @l Function0 onReviewContentUpdated) {
        Intrinsics.p(reviews, "reviews");
        Intrinsics.p(scope, "scope");
        Intrinsics.p(onReviewContentUpdated, "onReviewContentUpdated");
        this.zzb = reviews;
        this.zzg = zzpiVar;
        this.zzc = scope;
        this.zzd = i10;
        this.zze = onReviewContentUpdated;
    }

    static /* synthetic */ void zzb(zzcf zzcfVar, zzci zzciVar, Review review, View view) {
        zzcfVar.zzi().setVisibility(8);
        zzcfVar.zzj().setVisibility(8);
        zzcfVar.zzk().setVisibility(0);
        TextView textViewZzf = zzcfVar.zzf();
        String originalText = review.getOriginalText();
        if (originalText == null) {
            originalText = "";
        }
        zzi(textViewZzf, originalText);
        zzciVar.zze.invoke();
    }

    static /* synthetic */ void zzc(zzcf zzcfVar, zzci zzciVar, Review review, View view) {
        zzcfVar.zzi().setVisibility(0);
        zzcfVar.zzj().setVisibility(0);
        zzcfVar.zzk().setVisibility(8);
        TextView textViewZzf = zzcfVar.zzf();
        String text = review.getText();
        if (text == null) {
            text = "";
        }
        zzi(textViewZzf, text);
        zzciVar.zze.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzg(Context context, zzci zzciVar, Review review, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.report_review_menu_option) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(review.getFlagContentUri());
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            Intrinsics.m(context);
            new zzph(context, zzciVar.zzd).show();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzh(Context context, zzci zzciVar, Review review, View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        String uri = review.getAuthorAttribution().getUri();
        intent.setData(uri != null ? Uri.parse(uri) : null);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intrinsics.m(context);
            new zzph(context, zzciVar.zzd).show();
        }
    }

    private static final void zzi(View view, CharSequence charSequence) {
        if (charSequence == null || StringsKt.O3(charSequence)) {
            view.setVisibility(8);
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        view.setVisibility(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zzb.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final /* bridge */ /* synthetic */ RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.p(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.place_details_reviews_item, viewGroup, false);
        Intrinsics.m(viewInflate);
        return new zzcf(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@l zzcf viewHolder, int i10) {
        final zzcf zzcfVar;
        String string;
        String textLanguageCode;
        String originalTextLanguageCode;
        Intrinsics.p(viewHolder, "viewHolder");
        final Review review = (Review) this.zzb.get(i10);
        final Context context = viewHolder.itemView.getContext();
        String photoUri = review.getAuthorAttribution().getPhotoUri();
        Drawable drawable = context.getDrawable(R.drawable.review_author_image_placeholder);
        viewHolder.zzb().setImageDrawable(drawable);
        if (photoUri != null) {
            zzcfVar = viewHolder;
            k.f(this.zzc, null, null, new zzch(this, photoUri, zzcfVar, drawable, null), 3, null);
        } else {
            zzcfVar = viewHolder;
        }
        zzi(zzcfVar.zzc(), review.getAuthorAttribution().getName());
        zzi(zzcfVar.zzd(), review.getRelativePublishTimeDescription());
        RatingStarsView ratingStarsViewZze = zzcfVar.zze();
        Double rating = review.getRating();
        Intrinsics.o(rating, "getRating(...)");
        ratingStarsViewZze.zza(rating.doubleValue());
        TextView textViewZzf = zzcfVar.zzf();
        String text = review.getText();
        if (text == null) {
            text = "";
        }
        zzi(textViewZzf, text);
        if (Intrinsics.g(review.getTextLanguageCode(), review.getOriginalTextLanguageCode()) || (textLanguageCode = review.getTextLanguageCode()) == null || StringsKt.O3(textLanguageCode) || (originalTextLanguageCode = review.getOriginalTextLanguageCode()) == null || StringsKt.O3(originalTextLanguageCode)) {
            zzcfVar.zzl().setVisibility(8);
            zzcfVar.zzi().setVisibility(8);
            zzcfVar.zzj().setVisibility(8);
            zzcfVar.zzk().setVisibility(8);
        } else {
            String originalTextLanguageCode2 = review.getOriginalTextLanguageCode();
            Intrinsics.n(originalTextLanguageCode2, "null cannot be cast to non-null type kotlin.String");
            String displayName = Locale.forLanguageTag(originalTextLanguageCode2).getDisplayName();
            Intrinsics.o(displayName, "getDisplayName(...)");
            String string2 = context.getString(R.string.place_details_see_original, displayName);
            Intrinsics.o(string2, "getString(...)");
            zzi(zzcfVar.zzj(), string2);
            zzcfVar.zzj().setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzce
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    zzci.zzb(zzcfVar, this, review, view);
                }
            });
            zzcfVar.zzk().setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzbz
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    zzci.zzc(zzcfVar, this, review, view);
                }
            });
            zzcfVar.zzl().setVisibility(0);
            zzcfVar.zzi().setVisibility(0);
            zzcfVar.zzk().setVisibility(8);
        }
        LocalDate visitDate = review.getVisitDate();
        if (visitDate != null) {
            Calendar calendar = Calendar.getInstance();
            Intrinsics.o(calendar, "getInstance(...)");
            calendar.clear();
            calendar.set(visitDate.getYear(), visitDate.getMonth() - 1, visitDate.getDay());
            string = context.getString(R.string.place_details_visited_text, ((SimpleDateFormat) zzf.getValue()).format(calendar.getTime()));
        } else {
            string = null;
        }
        zzi(zzcfVar.zzg(), string);
        zzcfVar.zzh().setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzca
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                final Context context2 = context;
                PopupMenu popupMenu = new PopupMenu(context2, view);
                popupMenu.inflate(R.menu.review_more_menu);
                final zzci zzciVar = this;
                final Review review2 = review;
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzcc
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public final /* synthetic */ boolean onMenuItemClick(MenuItem menuItem) {
                        return zzci.zzg(context2, zzciVar, review2, menuItem);
                    }
                });
                popupMenu.show();
            }
        });
        zzcfVar.zza().setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzcb
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                zzci.zzh(context, this, review, view);
            }
        });
        ConstraintLayout constraintLayoutZza = zzcfVar.zza();
        View itemView = zzcfVar.itemView;
        Intrinsics.o(itemView, "itemView");
        zzol.zza(constraintLayoutZza, itemView, context, 48, 48);
        zzcfVar.zza().setContentDescription(context.getString(R.string.place_details_view_review_author_content_description, review.getAuthorAttribution().getName()));
        zzol.zzb(zzcfVar.zza());
    }
}