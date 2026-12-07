package com.google.android.libraries.places.widget.internal.placedetails;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzk extends RecyclerView.e0 {

    @l
    private final TextView zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(@l View itemView) {
        super(itemView);
        Intrinsics.p(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.section_title);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        this.zza = (TextView) viewFindViewById;
    }

    @l
    public final TextView zza() {
        return this.zza;
    }
}