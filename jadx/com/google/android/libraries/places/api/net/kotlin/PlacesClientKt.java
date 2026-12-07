package com.google.android.libraries.places.api.net.kotlin;

import androidx.annotation.Keep;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.b1;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.IsOpenRequest;
import com.google.android.libraries.places.api.net.IsOpenResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import com.google.android.libraries.places.internal.zzmu;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.tasks.e;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087@¢\u0006\u0002\u0010\b\u001a5\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087@¢\u0006\u0002\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087@¢\u0006\u0002\u0010\u000e\u001aC\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087@¢\u0006\u0002\u0010\u001a\u001a \u0010\u001b\u001a\u00020\u001c*\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0087@¢\u0006\u0002\u0010\u001d\u001a&\u0010\u001e\u001a\u00020\u001f*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0087@¢\u0006\u0002\u0010\"\u001a&\u0010\u001e\u001a\u00020\u001f*\u00020\u00022\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0087@¢\u0006\u0002\u0010%\u001aC\u0010&\u001a\u00020'*\u00020\u00022\u0006\u0010(\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087@¢\u0006\u0002\u0010\u001a\u001aC\u0010*\u001a\u00020+*\u00020\u00022\u0006\u0010,\u001a\u00020-2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087@¢\u0006\u0002\u0010/¨\u00060"}, d2 = {"awaitFindAutocompletePredictions", "Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest$Builder;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFetchPhoto", "Lcom/google/android/libraries/places/api/net/FetchPhotoResponse;", "photoMetadata", "Lcom/google/android/libraries/places/api/model/PhotoMetadata;", "Lcom/google/android/libraries/places/api/net/FetchPhotoRequest$Builder;", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Lcom/google/android/libraries/places/api/model/PhotoMetadata;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFetchResolvedPhotoUri", "Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriResponse;", "Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest$Builder;", "awaitFetchPlace", "Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;", "placeId", "", "placeFields", "", "Lcom/google/android/libraries/places/api/model/Place$Field;", "Lcom/google/android/libraries/places/api/net/FetchPlaceRequest$Builder;", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFindCurrentPlace", "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceResponse;", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitIsOpen", "Lcom/google/android/libraries/places/api/net/IsOpenResponse;", "utcTimeMillis", "", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Ljava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "place", "Lcom/google/android/libraries/places/api/model/Place;", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Lcom/google/android/libraries/places/api/model/Place;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitSearchByText", "Lcom/google/android/libraries/places/api/net/SearchByTextResponse;", "textQuery", "Lcom/google/android/libraries/places/api/net/SearchByTextRequest$Builder;", "awaitSearchNearby", "Lcom/google/android/libraries/places/api/net/SearchNearbyResponse;", "locationRestriction", "Lcom/google/android/libraries/places/api/model/LocationRestriction;", "Lcom/google/android/libraries/places/api/net/SearchNearbyRequest$Builder;", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Lcom/google/android/libraries/places/api/model/LocationRestriction;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "java.com.google.android.libraries.places.api.net.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlacesClientKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    @Deprecated(message = "Replaced with new API.", replaceWith = @ReplaceWith(expression = "awaitFetchResolvedPhotoUri", imports = {"com.google.android.libraries.places.api.net.kotlin.awaitFetchResolvedPhotoUri"}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFetchPhoto(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull PhotoMetadata photoMetadata, @RecentlyNonNull Function1<? super FetchPhotoRequest.Builder, Unit> function1, @RecentlyNonNull Continuation<? super FetchPhotoResponse> continuation) throws ApiException {
        zzi zziVar;
        if (continuation instanceof zzi) {
            zziVar = (zzi) continuation;
            int i10 = zziVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zziVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zziVar = new zzi(continuation);
            }
        }
        Object objL = zziVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zziVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            FetchPhotoRequest.Builder builder = FetchPhotoRequest.builder(photoMetadata);
            builder.setCancellationToken(cancellationTokenSource.getToken());
            function1.invoke(builder);
            Task taskZzb = placesClient.zzb(builder.build(), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzb, "fetchPhoto(...)");
            zziVar.zzb = 1;
            objL = e.l(taskZzb, cancellationTokenSource, zziVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitFetchPhoto$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull PhotoMetadata photoMetadata, @RecentlyNonNull Function1 function1, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 2) != 0) {
            function1 = zzh.zza;
        }
        return awaitFetchPhoto(placesClient, photoMetadata, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFetchPlace(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull String str, @RecentlyNonNull List<? extends Place.Field> list, @RecentlyNonNull Function1<? super FetchPlaceRequest.Builder, Unit> function1, @RecentlyNonNull Continuation<? super FetchPlaceResponse> continuation) throws ApiException {
        zzj zzjVar;
        if (continuation instanceof zzj) {
            zzjVar = (zzj) continuation;
            int i10 = zzjVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzjVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzjVar = new zzj(continuation);
            }
        }
        Object objL = zzjVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzjVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            FetchPlaceRequest.Builder builder = FetchPlaceRequest.builder(str, list);
            builder.setCancellationToken(cancellationTokenSource.getToken());
            function1.invoke(builder);
            Task taskZzd = placesClient.zzd(builder.build(), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzd, "fetchPlace(...)");
            zzjVar.zzb = 1;
            objL = e.l(taskZzd, cancellationTokenSource, zzjVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitFetchPlace$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull String str, @RecentlyNonNull List list, @RecentlyNonNull Function1 function1, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 4) != 0) {
            function1 = zzb.zza;
        }
        return awaitFetchPlace(placesClient, str, list, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFetchResolvedPhotoUri(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull PhotoMetadata photoMetadata, @RecentlyNonNull Function1<? super FetchResolvedPhotoUriRequest.Builder, Unit> function1, @RecentlyNonNull Continuation<? super FetchResolvedPhotoUriResponse> continuation) throws ApiException {
        zzk zzkVar;
        if (continuation instanceof zzk) {
            zzkVar = (zzk) continuation;
            int i10 = zzkVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzkVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzkVar = new zzk(continuation);
            }
        }
        Object objL = zzkVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzkVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            FetchResolvedPhotoUriRequest.Builder builder = FetchResolvedPhotoUriRequest.builder(photoMetadata);
            builder.setCancellationToken(cancellationTokenSource.getToken());
            function1.invoke(builder);
            Task taskZzc = placesClient.zzc(builder.build(), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzc, "fetchResolvedPhotoUri(...)");
            zzkVar.zzb = 1;
            objL = e.l(taskZzc, cancellationTokenSource, zzkVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitFetchResolvedPhotoUri$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull PhotoMetadata photoMetadata, @RecentlyNonNull Function1 function1, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 2) != 0) {
            function1 = zza.zza;
        }
        return awaitFetchResolvedPhotoUri(placesClient, photoMetadata, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFindAutocompletePredictions(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull Function1<? super FindAutocompletePredictionsRequest.Builder, Unit> function1, @RecentlyNonNull Continuation<? super FindAutocompletePredictionsResponse> continuation) throws ApiException {
        zzl zzlVar;
        if (continuation instanceof zzl) {
            zzlVar = (zzl) continuation;
            int i10 = zzlVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzlVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzlVar = new zzl(continuation);
            }
        }
        Object objL = zzlVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzlVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            FindAutocompletePredictionsRequest.Builder builder = FindAutocompletePredictionsRequest.builder();
            builder.setCancellationToken(cancellationTokenSource.getToken());
            function1.invoke(builder);
            Task taskZza = placesClient.zza(builder.build(), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZza, "findAutocompletePredictions(...)");
            zzlVar.zzb = 1;
            objL = e.l(taskZza, cancellationTokenSource, zzlVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    @Deprecated(message = "Replaced with new API.", replaceWith = @ReplaceWith(expression = "awaitSearchNearby", imports = {"com.google.android.libraries.places.api.net.kotlin.awaitSearchNearby"}))
    @b1(anyOf = {"ACCESS_COARSE_LOCATION", "ACCESS_FINE_LOCATION"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFindCurrentPlace(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull List<? extends Place.Field> list, @RecentlyNonNull Continuation<? super FindCurrentPlaceResponse> continuation) throws ApiException {
        zzm zzmVar;
        if (continuation instanceof zzm) {
            zzmVar = (zzm) continuation;
            int i10 = zzmVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzmVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzmVar = new zzm(continuation);
            }
        }
        Object objL = zzmVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzmVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            Task taskZzf = placesClient.zzf(FindCurrentPlaceRequestKt.findCurrentPlaceRequest(list, new Function1() { // from class: com.google.android.libraries.places.api.net.kotlin.zzc
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    FindCurrentPlaceRequest.Builder findCurrentPlaceRequest = (FindCurrentPlaceRequest.Builder) obj;
                    Intrinsics.p(findCurrentPlaceRequest, "$this$findCurrentPlaceRequest");
                    findCurrentPlaceRequest.setCancellationToken(cancellationTokenSource.getToken());
                    return Unit.f107790a;
                }
            }), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzf, "findCurrentPlace(...)");
            zzmVar.zzb = 1;
            objL = e.l(taskZzf, cancellationTokenSource, zzmVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitIsOpen(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull Place place, @m Long l10, @RecentlyNonNull Continuation<? super IsOpenResponse> continuation) throws ApiException {
        zzo zzoVar;
        if (continuation instanceof zzo) {
            zzoVar = (zzo) continuation;
            int i10 = zzoVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzoVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzoVar = new zzo(continuation);
            }
        }
        Object objL = zzoVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzoVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            Task taskZzh = placesClient.zzh(IsOpenRequestKt.isOpenRequest(place, l10, new Function1() { // from class: com.google.android.libraries.places.api.net.kotlin.zze
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    IsOpenRequest.Builder isOpenRequest = (IsOpenRequest.Builder) obj;
                    Intrinsics.p(isOpenRequest, "$this$isOpenRequest");
                    isOpenRequest.setCancellationToken(cancellationTokenSource.getToken());
                    return Unit.f107790a;
                }
            }), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzh, "isOpen(...)");
            zzoVar.zzb = 1;
            objL = e.l(taskZzh, cancellationTokenSource, zzoVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitIsOpen$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull Place place, @RecentlyNonNull Long l10, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        return awaitIsOpen(placesClient, place, l10, (Continuation<? super IsOpenResponse>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitSearchByText(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull String str, @RecentlyNonNull List<? extends Place.Field> list, @RecentlyNonNull Function1<? super SearchByTextRequest.Builder, Unit> function1, @RecentlyNonNull Continuation<? super SearchByTextResponse> continuation) throws ApiException {
        zzp zzpVar;
        if (continuation instanceof zzp) {
            zzpVar = (zzp) continuation;
            int i10 = zzpVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzpVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzpVar = new zzp(continuation);
            }
        }
        Object objL = zzpVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzpVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            SearchByTextRequest.Builder builder = SearchByTextRequest.builder(str, list);
            builder.setCancellationToken(cancellationTokenSource.getToken());
            function1.invoke(builder);
            Task taskZzi = placesClient.zzi(builder.build(), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzi, "searchByText(...)");
            zzpVar.zzb = 1;
            objL = e.l(taskZzi, cancellationTokenSource, zzpVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitSearchByText$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull String str, @RecentlyNonNull List list, @RecentlyNonNull Function1 function1, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 4) != 0) {
            function1 = zzf.zza;
        }
        return awaitSearchByText(placesClient, str, list, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitSearchNearby(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull LocationRestriction locationRestriction, @RecentlyNonNull List<? extends Place.Field> list, @RecentlyNonNull Function1<? super SearchNearbyRequest.Builder, Unit> function1, @RecentlyNonNull Continuation<? super SearchNearbyResponse> continuation) throws ApiException {
        zzq zzqVar;
        if (continuation instanceof zzq) {
            zzqVar = (zzq) continuation;
            int i10 = zzqVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzqVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzqVar = new zzq(continuation);
            }
        }
        Object objL = zzqVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzqVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            SearchNearbyRequest.Builder builder = SearchNearbyRequest.builder(locationRestriction, list);
            builder.setCancellationToken(cancellationTokenSource.getToken());
            function1.invoke(builder);
            Task taskZzj = placesClient.zzj(builder.build(), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzj, "searchNearby(...)");
            zzqVar.zzb = 1;
            objL = e.l(taskZzj, cancellationTokenSource, zzqVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitSearchNearby$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull LocationRestriction locationRestriction, @RecentlyNonNull List list, @RecentlyNonNull Function1 function1, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 4) != 0) {
            function1 = zzg.zza;
        }
        return awaitSearchNearby(placesClient, locationRestriction, list, function1, continuation);
    }

    @RecentlyNonNull
    public static /* synthetic */ Object awaitIsOpen$default(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull String str, @RecentlyNonNull Long l10, @RecentlyNonNull Continuation continuation, int i10, @RecentlyNonNull Object obj) throws ApiException {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        return awaitIsOpen(placesClient, str, l10, (Continuation<? super IsOpenResponse>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RecentlyNullable
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitIsOpen(@RecentlyNonNull PlacesClient placesClient, @RecentlyNonNull String str, @m Long l10, @RecentlyNonNull Continuation<? super IsOpenResponse> continuation) throws ApiException {
        zzn zznVar;
        if (continuation instanceof zzn) {
            zznVar = (zzn) continuation;
            int i10 = zznVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zznVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zznVar = new zzn(continuation);
            }
        }
        Object objL = zznVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zznVar.zzb;
        if (i11 == 0) {
            ResultKt.n(objL);
            final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
            Task taskZzh = placesClient.zzh(IsOpenRequestKt.isOpenRequest(str, l10, new Function1() { // from class: com.google.android.libraries.places.api.net.kotlin.zzd
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    IsOpenRequest.Builder isOpenRequest = (IsOpenRequest.Builder) obj;
                    Intrinsics.p(isOpenRequest, "$this$isOpenRequest");
                    isOpenRequest.setCancellationToken(cancellationTokenSource.getToken());
                    return Unit.f107790a;
                }
            }), zzmu.PROGRAMMATIC_KOTLIN_API);
            Intrinsics.o(taskZzh, "isOpen(...)");
            zznVar.zzb = 1;
            objL = e.l(taskZzh, cancellationTokenSource, zznVar);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL);
        }
        Intrinsics.o(objL, "await(...)");
        return objL;
    }
}