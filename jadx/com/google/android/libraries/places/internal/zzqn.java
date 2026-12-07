package com.google.android.libraries.places.internal;

import android.app.Application;
import androidx.lifecycle.b1;
import androidx.lifecycle.h2;
import androidx.lifecycle.v0;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k;
import kotlinx.coroutines.p;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqn extends androidx.lifecycle.b {
    public static final /* synthetic */ int zza = 0;

    @l
    private final b1 zzb;

    @l
    private final v0 zzc;

    @l
    private final b1 zzd;

    @l
    private final v0 zze;

    @l
    private final b1 zzf;

    @l
    private final v0 zzg;

    @m
    private PlacesClient zzh;

    @m
    private zzpp zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqn(@l Application app) {
        super(app);
        Intrinsics.p(app, "app");
        b1 b1Var = new b1();
        this.zzb = b1Var;
        this.zzc = b1Var;
        b1 b1Var2 = new b1();
        this.zzd = b1Var2;
        this.zze = b1Var2;
        b1 b1Var3 = new b1();
        this.zzf = b1Var3;
        this.zzg = b1Var3;
    }

    static /* synthetic */ Unit zzk(zzqn zzqnVar, SearchByTextResponse searchByTextResponse) {
        zzqnVar.zzb.o(searchByTextResponse.getPlaces());
        List places = searchByTextResponse.getPlaces();
        Intrinsics.o(places, "getPlaces(...)");
        zzqnVar.zzh(places);
        return Unit.f107790a;
    }

    static /* synthetic */ void zzl(zzqn zzqnVar, Exception e10) {
        Intrinsics.p(e10, "e");
        zzqnVar.zzd.o(e10);
    }

    static /* synthetic */ Unit zzm(zzqn zzqnVar, SearchNearbyResponse searchNearbyResponse) {
        zzqnVar.zzb.o(searchNearbyResponse.getPlaces());
        List places = searchNearbyResponse.getPlaces();
        Intrinsics.o(places, "getPlaces(...)");
        zzqnVar.zzh(places);
        return Unit.f107790a;
    }

    static /* synthetic */ void zzn(zzqn zzqnVar, Exception e10) {
        Intrinsics.p(e10, "e");
        zzqnVar.zzd.o(e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzo(List list, Continuation continuation) {
        PhotoMetadata photoMetadata = list != null ? (PhotoMetadata) CollectionsKt.L2(list) : null;
        if (photoMetadata == null) {
            return com.google.android.libraries.places.widget.internal.placedetails.zzbp.zza;
        }
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequestNewInstance = FetchResolvedPhotoUriRequest.newInstance(photoMetadata);
        PlacesClient placesClientZzd = zzd();
        Task taskZzc = placesClientZzd != null ? placesClientZzd.zzc(fetchResolvedPhotoUriRequestNewInstance, zzmu.PLACES_UI_KIT) : null;
        if (taskZzc != null) {
            final zzqk zzqkVar = new zzqk(pVar);
            taskZzc.addOnSuccessListener(new OnSuccessListener(zzqkVar) { // from class: com.google.android.libraries.places.internal.zzqm
                private final /* synthetic */ Function1 zza;

                {
                    Intrinsics.p(zzqkVar, "function");
                    this.zza = zzqkVar;
                }

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    this.zza.invoke(obj);
                }
            });
        }
        if (taskZzc != null) {
            taskZzc.addOnFailureListener(new zzql(pVar));
        }
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @Override // androidx.lifecycle.g2
    protected final void onCleared() {
        System.out.println("onCleared");
        super.onCleared();
        PlacesClient placesClientZzd = zzd();
        if (placesClientZzd != null) {
            placesClientZzd.zzk();
        }
    }

    @l
    public final v0 zza() {
        return this.zzc;
    }

    @l
    public final v0 zzb() {
        return this.zze;
    }

    @l
    public final v0 zzc() {
        return this.zzg;
    }

    @m
    public final PlacesClient zzd() {
        if (this.zzh == null) {
            zzpp zzppVarZze = zze();
            this.zzh = zzppVarZze != null ? zzppVarZze.zzc() : null;
        }
        return this.zzh;
    }

    @m
    public final zzpp zze() {
        if (this.zzi == null) {
            zzpo zzpoVarZza = zzpn.zza();
            zzpoVarZza.zzc(getApplication().getApplicationContext());
            zzpoVarZza.zzb(zzmu.PLACES_UI_KIT);
            this.zzi = zzpoVarZza.zza();
        }
        return this.zzi;
    }

    public final void zzf(@l SearchByTextRequest searchByTextRequest, @l List placeFields) {
        Intrinsics.p(searchByTextRequest, "searchByTextRequest");
        Intrinsics.p(placeFields, "placeFields");
        SearchByTextRequest.Builder builderZza = searchByTextRequest.zza();
        Intrinsics.o(builderZza, "toBuilder(...)");
        builderZza.setPlaceFields(placeFields);
        builderZza.setRoutingSummariesIncluded(false);
        PlacesClient placesClientZzd = zzd();
        Task taskZzi = placesClientZzd != null ? placesClientZzd.zzi(builderZza.build(), zzmu.PLACES_UI_KIT) : null;
        if (taskZzi != null) {
            final Function1 function1 = new Function1() { // from class: com.google.android.libraries.places.internal.zzqh
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzqn.zzk(this.zza, (SearchByTextResponse) obj);
                }
            };
            taskZzi.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.libraries.places.internal.zzqc
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
        if (taskZzi != null) {
            taskZzi.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.libraries.places.internal.zzqd
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzqn.zzl(this.zza, exc);
                }
            });
        }
    }

    public final void zzg(@l SearchNearbyRequest searchNearbyRequest, @l List placeFields) {
        Intrinsics.p(searchNearbyRequest, "searchNearbyRequest");
        Intrinsics.p(placeFields, "placeFields");
        SearchNearbyRequest.Builder builderZza = searchNearbyRequest.zza();
        Intrinsics.o(builderZza, "toBuilder(...)");
        builderZza.setPlaceFields(placeFields);
        builderZza.setRoutingSummariesIncluded(false);
        PlacesClient placesClientZzd = zzd();
        Task taskZzj = placesClientZzd != null ? placesClientZzd.zzj(builderZza.build(), zzmu.PLACES_UI_KIT) : null;
        if (taskZzj != null) {
            final Function1 function1 = new Function1() { // from class: com.google.android.libraries.places.internal.zzqe
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzqn.zzm(this.zza, (SearchNearbyResponse) obj);
                }
            };
            taskZzj.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.libraries.places.internal.zzqf
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
        if (taskZzj != null) {
            taskZzj.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.libraries.places.internal.zzqg
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzqn.zzn(this.zza, exc);
                }
            });
        }
    }

    public final void zzh(@l List places) {
        Intrinsics.p(places, "places");
        k.f(h2.a(this), null, null, new zzqj(places, this, null), 3, null);
    }
}