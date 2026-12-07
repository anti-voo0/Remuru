package com.google.android.libraries.places.widget;

import android.net.Uri;
import android.widget.ImageView;
import com.google.android.libraries.places.internal.zzpi;
import com.google.android.libraries.places.internal.zzpk;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.widget.internal.placedetails.zzbj;
import com.google.android.libraries.places.widget.internal.placedetails.zzbm;
import com.google.android.libraries.places.widget.internal.placedetails.zzbq;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaj extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ PlaceDetailsFragment zzb;
    final /* synthetic */ zzbq zzc;
    final /* synthetic */ ImageView zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaj(PlaceDetailsFragment placeDetailsFragment, zzbq zzbqVar, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.zzb = placeDetailsFragment;
        this.zzc = zzbqVar;
        this.zzd = imageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzaj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaj) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0) {
            final PlaceDetailsFragment placeDetailsFragment = this.zzb;
            zzbj zzbjVarZzd = PlaceDetailsFragment.zzd(placeDetailsFragment);
            if (zzbjVarZzd == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            zzpp zzppVarZze = zzbjVarZzd.zze();
            if (zzppVarZze != null) {
                zzbq zzbqVar = this.zzc;
                zzpi zzpiVarZze = zzppVarZze.zze();
                Uri uriZza = ((zzbm) zzbqVar).zza();
                zzpk zzpkVar = new zzpk(this.zzd, new Function1() { // from class: com.google.android.libraries.places.widget.zzai
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        PlaceDetailsFragment.zze(placeDetailsFragment, (ImageView) obj2);
                        return Unit.f107790a;
                    }
                });
                this.zza = 1;
                if (zzpiVarZze.zza(uriZza, zzpkVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return Unit.f107790a;
    }
}