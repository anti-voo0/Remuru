package com.google.android.libraries.places.widget.internal.placedetails;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzx extends RecyclerView.e0 {

    @l
    private final TextView zza;

    @l
    private final TextView zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzx(@l View itemView) {
        super(itemView);
        Intrinsics.p(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.fuel_type);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        this.zza = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.fuel_price);
        Intrinsics.o(viewFindViewById2, "findViewById(...)");
        this.zzb = (TextView) viewFindViewById2;
    }

    @l
    public final TextView zza() {
        return this.zza;
    }

    @l
    public final TextView zzb() {
        return this.zzb;
    }
}