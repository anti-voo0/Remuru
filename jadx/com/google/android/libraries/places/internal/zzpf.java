package com.google.android.libraries.places.internal;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.h1;
import com.google.android.libraries.places.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpf extends Dialog {

    @l
    private static final Uri zzd = Uri.parse("https://support.google.com/contributionpolicy/answer/7422880");

    @l
    private static final Uri zze = Uri.parse("https://support.google.com/maps/answer/3092445");

    @l
    private static final Uri zzf = Uri.parse("https://support.google.com/maps/contact/14718793");

    @l
    private static final Uri zzg = Uri.parse("https://policies.google.com/privacy");

    @l
    private static final Uri zzh = Uri.parse("https://www.google.com/help/terms_maps/");

    @l
    private final Context zza;
    private final int zzb;

    @l
    private final List zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpf(@l Context context, @h1 int i10, @l List sections) {
        super(context, i10);
        Intrinsics.p(context, "context");
        Intrinsics.p(sections, "sections");
        this.zza = context;
        this.zzb = i10;
        this.zzc = sections;
    }

    private final void zzf() {
        TextView textView = (TextView) findViewById(R.id.view_terms_link_text);
        int lineHeight = textView != null ? textView.getLineHeight() : (int) this.zza.getResources().getDimension(R.dimen.gmp_sys_measurement_icon_size_small);
        for (ImageView imageView : CollectionsKt.S((ImageView) findViewById(R.id.reviews_disclosure_learn_more_link_icon), (ImageView) findViewById(R.id.about_these_results_link_icon), (ImageView) findViewById(R.id.view_terms_link_icon), (ImageView) findViewById(R.id.view_privacy_link_icon), (ImageView) findViewById(R.id.report_business_conduct_link_icon))) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = lineHeight;
            marginLayoutParams.width = lineHeight;
            imageView.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(Uri uri) {
        try {
            this.zza.startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (ActivityNotFoundException unused) {
            new zzph(this.zza, this.zzb).show();
        }
    }

    @Override // android.app.Dialog
    protected final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.legal_disclosures_dialog);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -2);
            window.setFlags(2, 2);
            window.setDimAmount(0.6f);
        }
        setTitle(R.string.place_widgets_legal_disclosures_icon_a11y_label);
        zzf();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.reviews_disclosure_learn_more_link);
        if (linearLayout != null) {
            zzol.zzb(linearLayout);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzpd
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzg(zzpf.zzd);
                }
            });
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.about_these_results_link);
        if (linearLayout2 != null) {
            zzol.zzb(linearLayout2);
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzoy
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzg(zzpf.zze);
                }
            });
        }
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.view_terms_link);
        if (linearLayout3 != null) {
            zzol.zzb(linearLayout3);
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzoz
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzg(zzpf.zzh);
                }
            });
        }
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.view_privacy_link);
        if (linearLayout4 != null) {
            zzol.zzb(linearLayout4);
            linearLayout4.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzpa
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzg(zzpf.zzg);
                }
            });
        }
        LinearLayout linearLayout5 = (LinearLayout) findViewById(R.id.report_business_conduct_link);
        if (linearLayout5 != null) {
            zzol.zzb(linearLayout5);
            linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzpb
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view) {
                    this.zza.zzg(zzpf.zzf);
                }
            });
        }
        ((Button) findViewById(R.id.legal_disclosures_ok)).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzpc
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                this.zza.dismiss();
            }
        });
        for (zzpe zzpeVar : this.zzc) {
            zzpe zzpeVar2 = zzpe.zza;
            int iOrdinal = zzpeVar.ordinal();
            if (iOrdinal == 0) {
                LinearLayout linearLayout6 = (LinearLayout) findViewById(R.id.reviews_disclosure_container);
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
            } else if (iOrdinal == 1) {
                LinearLayout linearLayout7 = (LinearLayout) findViewById(R.id.about_these_results_container);
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(0);
                }
            } else if (iOrdinal == 2) {
                LinearLayout linearLayout8 = (LinearLayout) findViewById(R.id.review_ordering_container);
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(0);
                }
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                LinearLayout linearLayout9 = (LinearLayout) findViewById(R.id.report_business_conduct_container);
                if (linearLayout9 != null) {
                    linearLayout9.setVisibility(0);
                }
            }
        }
    }
}