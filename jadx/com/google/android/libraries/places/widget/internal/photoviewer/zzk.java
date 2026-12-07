package com.google.android.libraries.places.widget.internal.photoviewer;

import android.net.Uri;
import android.widget.ImageView;
import com.google.android.libraries.places.internal.zzpi;
import com.google.android.libraries.places.internal.zzpk;
import com.google.android.libraries.places.internal.zzpp;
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
final class zzk extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzl zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzk(zzl zzlVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzk(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0) {
            final zzl zzlVar = this.zzb;
            zzd zzdVar = zzlVar.zze;
            if (zzdVar == null) {
                Intrinsics.S("pageData");
                throw null;
            }
            Uri uri = Uri.parse(zzdVar.zza());
            zzpp zzppVarZza = zzlVar.zza();
            if (zzppVarZza != null) {
                zzpi zzpiVarZze = zzppVarZza.zze();
                ImageView imageView = zzlVar.zzc;
                if (imageView == null) {
                    Intrinsics.S("image");
                    throw null;
                }
                zzpk zzpkVar = new zzpk(imageView, new Function1() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzj
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        zzl.zzd(zzlVar);
                        return Unit.f107790a;
                    }
                });
                this.zza = 1;
                if (zzpiVarZze.zza(uri, zzpkVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return Unit.f107790a;
    }
}