package com.google.android.libraries.places.widget.internal.placedetails;

import com.google.android.libraries.places.api.model.Place;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzal extends FunctionReferenceImpl implements Function1 {
    zzal(Object obj) {
        super(1, obj, zzao.class, "updateUi", "updateUi(Lcom/google/android/libraries/places/api/model/Place;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        Place p02 = (Place) obj;
        Intrinsics.p(p02, "p0");
        ((zzao) this.receiver).zzh(p02);
        return Unit.f107790a;
    }
}