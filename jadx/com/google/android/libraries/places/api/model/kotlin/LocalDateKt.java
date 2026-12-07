package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.g0;
import com.google.android.libraries.places.api.model.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0003¨\u0006\u0006"}, d2 = {"localDate", "Lcom/google/android/libraries/places/api/model/LocalDate;", "year", "", "month", "day", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LocalDateKt {
    @l
    public static final LocalDate localDate(int i10, @g0(from = 1, to = 12) int i11, @g0(from = 1, to = 31) int i12) {
        LocalDate localDateNewInstance = LocalDate.newInstance(i10, i11, i12);
        Intrinsics.o(localDateNewInstance, "newInstance(...)");
        return localDateNewInstance;
    }
}