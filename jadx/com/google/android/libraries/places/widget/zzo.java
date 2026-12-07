package com.google.android.libraries.places.widget;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzo extends FunctionReferenceImpl implements Function1 {
    zzo(Object obj) {
        super(1, obj, PlaceDetailsCompactFragment.class, "onPlaceLoadFailed", "onPlaceLoadFailed(Ljava/lang/Exception;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Exception p02 = (Exception) obj;
        Intrinsics.p(p02, "p0");
        PlaceDetailsCompactFragment.zzb((PlaceDetailsCompactFragment) this.receiver, p02);
        return Unit.f107790a;
    }
}