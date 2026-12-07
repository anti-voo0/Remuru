package com.google.android.libraries.places.widget.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated(message = "Use PlaceAutocomplete and PredictionSelectionListener instead.", replaceWith = @ReplaceWith(expression = "PredictionSelectionListener", imports = {"com.google.android.libraries.places.widget.PlaceAutocomplete", "com.google.android.libraries.places.widget.listener.PredictionSelectionListener"}))
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionSuccess;", "Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionResult;", "place", "Lcom/google/android/libraries/places/api/model/Place;", "<init>", "(Lcom/google/android/libraries/places/api/model/Place;)V", "getPlace", "()Lcom/google/android/libraries/places/api/model/Place;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "java.com.google.android.libraries.places.widget.kotlin_kotlin_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaceSelectionSuccess extends PlaceSelectionResult {

    @l
    private final Place zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaceSelectionSuccess(@RecentlyNonNull Place place) {
        super(null);
        Intrinsics.p(place, "place");
        this.zza = place;
    }

    @RecentlyNonNull
    public static /* synthetic */ PlaceSelectionSuccess copy$default(@RecentlyNonNull PlaceSelectionSuccess placeSelectionSuccess, @RecentlyNonNull Place place, int i10, @RecentlyNonNull Object obj) {
        if ((i10 & 1) != 0) {
            place = placeSelectionSuccess.zza;
        }
        return placeSelectionSuccess.copy(place);
    }

    @l
    public final Place component1() {
        return this.zza;
    }

    @l
    public final PlaceSelectionSuccess copy(@RecentlyNonNull Place place) {
        Intrinsics.p(place, "place");
        return new PlaceSelectionSuccess(place);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PlaceSelectionSuccess) && Intrinsics.g(this.zza, ((PlaceSelectionSuccess) obj).zza);
    }

    @l
    public final Place getPlace() {
        return this.zza;
    }

    public int hashCode() {
        return this.zza.hashCode();
    }

    @l
    public String toString() {
        Place place = this.zza;
        StringBuilder sb2 = new StringBuilder(String.valueOf(place).length() + 29);
        sb2.append("PlaceSelectionSuccess(place=");
        sb2.append(place);
        sb2.append(")");
        return sb2.toString();
    }
}