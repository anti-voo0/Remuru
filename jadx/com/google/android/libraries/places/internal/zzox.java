package com.google.android.libraries.places.internal;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.h1;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.ConsumerAlert;
import com.google.android.libraries.places.api.model.ConsumerAlertDetails;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzox extends Dialog {
    private final int zza;

    @l
    private final ConsumerAlert zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzox(@l Context context, @h1 int i10, @l ConsumerAlert consumerAlert) {
        super(context, i10);
        Intrinsics.p(context, "context");
        Intrinsics.p(consumerAlert, "consumerAlert");
        this.zza = i10;
        this.zzb = consumerAlert;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzb(TextView textView, zzox zzoxVar, View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        ConsumerAlertDetails details = zzoxVar.zzb.getDetails();
        intent.setData(details != null ? details.getAboutLinkUri() : null);
        try {
            textView.getContext().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Context context = textView.getContext();
            Intrinsics.o(context, "getContext(...)");
            new zzph(context, zzoxVar.zza).show();
        }
    }

    private static final void zzc(View view, CharSequence charSequence) {
        if (charSequence == null || StringsKt.O3(charSequence)) {
            view.setVisibility(8);
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        view.setVisibility(0);
    }

    @Override // android.app.Dialog
    protected final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.cma_dialog);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setFlags(2, 2);
            window.setDimAmount(0.6f);
        }
        View viewFindViewById = findViewById(R.id.cma_details_title);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        ConsumerAlert consumerAlert = this.zzb;
        ConsumerAlertDetails details = consumerAlert.getDetails();
        zzc(viewFindViewById, details != null ? details.getTitle() : null);
        View viewFindViewById2 = findViewById(R.id.cma_details_description);
        Intrinsics.o(viewFindViewById2, "findViewById(...)");
        ConsumerAlertDetails details2 = consumerAlert.getDetails();
        zzc(viewFindViewById2, details2 != null ? details2.getDescription() : null);
        final TextView textView = (TextView) findViewById(R.id.cma_details_link);
        Intrinsics.m(textView);
        ConsumerAlertDetails details3 = consumerAlert.getDetails();
        zzc(textView, details3 != null ? details3.getAboutLinkTitle() : null);
        Drawable drawable = textView.getCompoundDrawablesRelative()[2];
        if (drawable != null) {
            drawable.setBounds(0, 0, textView.getLineHeight(), textView.getLineHeight());
            textView.setCompoundDrawablesRelative(null, null, drawable, null);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzow
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                zzox.zzb(textView, this, view);
            }
        });
        Button button = (Button) findViewById(R.id.cma_alert_ok);
        Intrinsics.m(button);
        Object parent = button.getParent();
        Intrinsics.n(parent, "null cannot be cast to non-null type android.view.View");
        Context context = button.getContext();
        Intrinsics.o(context, "getContext(...)");
        zzol.zza(button, (View) parent, context, 48, 48);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.internal.zzov
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                this.zza.dismiss();
            }
        });
    }
}