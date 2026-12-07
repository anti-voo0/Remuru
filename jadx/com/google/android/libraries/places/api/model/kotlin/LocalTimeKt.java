package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.g0;
import com.google.android.libraries.places.api.model.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"localTime", "Lcom/google/android/libraries/places/api/model/LocalTime;", "hours", "", "minutes", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LocalTimeKt {
    @l
    public static final LocalTime localTime(@g0(from = 0, to = 23) int i10, @g0(from = 0, to = 59) int i11) {
        LocalTime localTimeNewInstance = LocalTime.newInstance(i10, i11);
        Intrinsics.o(localTimeNewInstance, "newInstance(...)");
        return localTimeNewInstance;
    }
}