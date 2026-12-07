package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.target.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpk extends j {

    @l
    private final ImageView zza;

    @m
    private final Function1 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpk(@l ImageView view, @m Function1 function1) {
        super(view);
        Intrinsics.p(view, "view");
        this.zza = view;
        this.zzb = function1;
    }

    @Override // com.bumptech.glide.request.target.j, com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.p
    public final void onLoadFailed(@m Drawable drawable) {
        Function1 function1 = this.zzb;
        if (function1 != null) {
            function1.invoke(this.zza);
        }
    }

    @Override // com.bumptech.glide.request.target.j
    public final /* bridge */ /* synthetic */ void setResource(Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        this.zza.post(new Runnable() { // from class: com.google.android.libraries.places.internal.zzpj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zza.setImageBitmap(bitmap);
            }
        });
    }
}