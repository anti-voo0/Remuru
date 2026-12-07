package com.google.android.libraries.places.widget.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.AutocompleteSupportFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.k;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/places/widget/AutocompleteSupportFragment;", "Lkotlinx/coroutines/flow/i;", "Lcom/google/android/libraries/places/widget/kotlin/PlaceSelectionResult;", "placeSelectionEvents", "(Lcom/google/android/libraries/places/widget/AutocompleteSupportFragment;)Lkotlinx/coroutines/flow/i;", "java.com.google.android.libraries.places.widget.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AutocompleteSupportFragmentKt {

    /* JADX INFO: renamed from: com.google.android.libraries.places.widget.kotlin.AutocompleteSupportFragmentKt$placeSelectionEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public static final /* synthetic */ int zzc = 0;
        int zza;
        final /* synthetic */ AutocompleteSupportFragment zzb;
        private /* synthetic */ Object zzd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AutocompleteSupportFragment autocompleteSupportFragment, Continuation continuation) {
            super(2, continuation);
            this.zzb = autocompleteSupportFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.zzb, continuation);
            anonymousClass1.zzd = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((j0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.zza;
            ResultKt.n(obj);
            if (i10 == 0) {
                final j0 j0Var = (j0) this.zzd;
                final AutocompleteSupportFragment autocompleteSupportFragment = this.zzb;
                autocompleteSupportFragment.setOnPlaceSelectedListener(new PlaceSelectionListener() { // from class: com.google.android.libraries.places.widget.kotlin.AutocompleteSupportFragmentKt.placeSelectionEvents.1.1
                    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
                    public void onError(Status status) {
                        Intrinsics.p(status, "status");
                        j0Var.n(new PlaceSelectionError(status));
                    }

                    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
                    public void onPlaceSelected(Place place) {
                        Intrinsics.p(place, "place");
                        j0Var.n(new PlaceSelectionSuccess(place));
                    }
                });
                Function0 function0 = new Function0() { // from class: com.google.android.libraries.places.widget.kotlin.zza
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        autocompleteSupportFragment.setOnPlaceSelectedListener(null);
                        return Unit.f107790a;
                    }
                };
                this.zza = 1;
                if (h0.b(j0Var, function0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }
    }

    @Deprecated(message = "Use PlaceAutocomplete and PredictionSelectionListener instead.", replaceWith = @ReplaceWith(expression = "PredictionSelectionListener", imports = {"com.google.android.libraries.places.widget.PlaceAutocomplete", "com.google.android.libraries.places.widget.listener.PredictionSelectionListener"}))
    @l
    public static final i<PlaceSelectionResult> placeSelectionEvents(@RecentlyNonNull AutocompleteSupportFragment autocompleteSupportFragment) {
        Intrinsics.p(autocompleteSupportFragment, "<this>");
        return k.r(new AnonymousClass1(autocompleteSupportFragment, null));
    }
}