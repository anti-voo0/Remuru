package com.google.android.libraries.places.widget.internal.placedetails;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzs extends RecyclerView.e0 {

    @l
    private final TextView zza;

    @l
    private final TextView zzb;

    @l
    private final CardView zzc;

    @l
    private final TextView zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(@l View itemView) {
        super(itemView);
        Intrinsics.p(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.connector_name);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        this.zza = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.max_charge_rate);
        Intrinsics.o(viewFindViewById2, "findViewById(...)");
        this.zzb = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.chargers_available_card);
        Intrinsics.o(viewFindViewById3, "findViewById(...)");
        this.zzc = (CardView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.chargers_available);
        Intrinsics.o(viewFindViewById4, "findViewById(...)");
        this.zzd = (TextView) viewFindViewById4;
    }

    @l
    public final TextView zza() {
        return this.zza;
    }

    @l
    public final TextView zzb() {
        return this.zzb;
    }

    @l
    public final CardView zzc() {
        return this.zzc;
    }

    @l
    public final TextView zzd() {
        return this.zzd;
    }
}