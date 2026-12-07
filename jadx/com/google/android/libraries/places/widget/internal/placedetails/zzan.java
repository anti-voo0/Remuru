package com.google.android.libraries.places.widget.internal.placedetails;

import com.google.android.libraries.places.api.model.FuelPrice;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzan implements Comparator {
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i10;
        int i11;
        FuelPrice.FuelType type = ((FuelPrice) obj).getType();
        if (type != null) {
            int iOrdinal = type.ordinal();
            i10 = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 5 : 3 : 2 : 1 : 4;
        }
        Integer numValueOf = Integer.valueOf(i10);
        FuelPrice.FuelType type2 = ((FuelPrice) obj2).getType();
        if (type2 != null) {
            int iOrdinal2 = type2.ordinal();
            i11 = iOrdinal2 != 1 ? iOrdinal2 != 2 ? iOrdinal2 != 3 ? iOrdinal2 != 4 ? 5 : 3 : 2 : 1 : 4;
        }
        return ComparisonsKt.l(numValueOf, Integer.valueOf(i11));
    }
}