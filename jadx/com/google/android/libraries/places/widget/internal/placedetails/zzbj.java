package com.google.android.libraries.places.widget.internal.placedetails;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.b;
import androidx.lifecycle.b1;
import androidx.lifecycle.h2;
import androidx.lifecycle.v0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AuthorAttribution;
import com.google.android.libraries.places.api.model.AuthorAttributions;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzmu;
import com.google.android.libraries.places.internal.zzpn;
import com.google.android.libraries.places.internal.zzpo;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.internal.zzpq;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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
public final class zzbj extends b {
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
    private final List zzf;

    @l
    private final List zzg;

    @l
    private final List zzh;

    @l
    private final b1 zzi;

    @l
    private final b1 zzj;

    @m
    private zzpp zzk;

    @m
    private PlacesClient zzl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(@l Application app) {
        super(app);
        Intrinsics.p(app, "app");
        b1 b1Var = new b1();
        this.zzb = b1Var;
        this.zzc = b1Var;
        b1 b1Var2 = new b1();
        this.zzd = b1Var2;
        this.zze = b1Var2;
        List listU = CollectionsKt.U(new b1(), new b1(), new b1());
        this.zzf = listU;
        this.zzg = new ArrayList();
        this.zzh = listU;
        b1 b1Var3 = new b1();
        this.zzi = b1Var3;
        this.zzj = b1Var3;
    }

    static /* synthetic */ Unit zzl(zzbj zzbjVar, zzbd zzbdVar, FetchPlaceResponse fetchPlaceResponse) {
        List list;
        b1 b1Var = zzbjVar.zzb;
        Place place = fetchPlaceResponse.getPlace();
        b1Var.o(place);
        if (zzbdVar.zza()) {
            List<PhotoMetadata> photoMetadatas = place.getPhotoMetadatas();
            int i10 = 0;
            if (photoMetadatas == null) {
                List list2 = zzbjVar.zzf;
                ((b1) list2.get(0)).o(zzbp.zza);
                b1 b1Var2 = (b1) list2.get(1);
                zzbo zzboVar = zzbo.zza;
                b1Var2.o(zzboVar);
                ((b1) list2.get(2)).o(zzboVar);
            } else if (photoMetadatas.isEmpty()) {
                ((b1) zzbjVar.zzf.get(0)).o(zzbp.zza);
            } else {
                while (true) {
                    list = zzbjVar.zzf;
                    if (list.size() >= photoMetadatas.size()) {
                        break;
                    }
                    list.add(new b1());
                }
                List list3 = zzbjVar.zzg;
                int size = photoMetadatas.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList.add(new b1());
                }
                list3.addAll(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (PhotoMetadata photoMetadata : photoMetadatas) {
                    arrayList2.add(new zzav(photoMetadata, zzbdVar.zzc(), (b1) list.get(i10)));
                    arrayList2.add(new zzav(photoMetadata, zzbdVar.zzd(), (b1) list3.get(i10)));
                    i10++;
                }
                for (int size2 = photoMetadatas.size(); size2 < 3; size2++) {
                    ((b1) list.get(size2)).o(zzbo.zza);
                }
                k.f(h2.a(zzbjVar), null, null, new zzbf(arrayList2, zzbjVar, null), 3, null);
            }
        }
        return Unit.f107790a;
    }

    static /* synthetic */ void zzm(zzbj zzbjVar, String str, Exception e10) {
        Intrinsics.p(e10, "e");
        zzbjVar.zzd.o(e10);
        "Failed to load details for ".concat(String.valueOf(str));
    }

    static /* synthetic */ void zzn(zzbj zzbjVar, LatLng latLng, Exception e10) {
        Intrinsics.p(e10, "e");
        zzbjVar.zzd.o(e10);
        new StringBuilder(String.valueOf(latLng).length() + 27);
        Objects.toString(latLng);
        "Failed to load details for ".concat(String.valueOf(latLng));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzo(PhotoMetadata photoMetadata, int i10, Continuation continuation) {
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        FetchResolvedPhotoUriRequest.Builder builder = FetchResolvedPhotoUriRequest.builder(photoMetadata);
        builder.setMaxWidth(new Integer(i10));
        builder.setMaxHeight(new Integer(i10));
        FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequestBuild = builder.build();
        PlacesClient placesClient = this.zzl;
        Task taskZzc = placesClient != null ? placesClient.zzc(fetchResolvedPhotoUriRequestBuild, zzmu.PLACES_UI_KIT) : null;
        if (taskZzc != null) {
            final zzbg zzbgVar = new zzbg(pVar);
            taskZzc.addOnSuccessListener(new OnSuccessListener(zzbgVar) { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzbi
                private final /* synthetic */ Function1 zza;

                {
                    Intrinsics.p(zzbgVar, "function");
                    this.zza = zzbgVar;
                }

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    this.zza.invoke(obj);
                }
            });
        }
        if (taskZzc != null) {
            taskZzc.addOnFailureListener(new zzbh(pVar));
        }
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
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
    public final List zzc() {
        return this.zzh;
    }

    @l
    public final b1 zzd() {
        return this.zzj;
    }

    @m
    public final zzpp zze() {
        if (this.zzk == null) {
            zzpo zzpoVarZza = zzpn.zza();
            zzpoVarZza.zzc(getApplication().getApplicationContext());
            zzpoVarZza.zzb(zzmu.PLACES_UI_KIT);
            this.zzk = zzpoVarZza.zza();
        }
        return this.zzk;
    }

    public final void zzf(@l final String placeId, @l final zzbd configuration) {
        Intrinsics.p(placeId, "placeId");
        Intrinsics.p(configuration, "configuration");
        for (int i10 = 0; i10 < 3; i10++) {
            ((b1) this.zzf.get(i10)).o(zzbn.zza);
        }
        zzpp zzppVarZze = zze();
        this.zzl = zzppVarZze != null ? zzppVarZze.zzc() : null;
        FetchPlaceRequest fetchPlaceRequestNewInstance = FetchPlaceRequest.newInstance(placeId, configuration.zzb());
        PlacesClient placesClient = this.zzl;
        Task taskZzd = placesClient != null ? placesClient.zzd(fetchPlaceRequestNewInstance, zzmu.PLACES_UI_KIT) : null;
        if (taskZzd != null) {
            final Function1 function1 = new Function1() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzbb
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzbj.zzl(this.zza, configuration, (FetchPlaceResponse) obj);
                }
            };
            taskZzd.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzaw
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
        if (taskZzd != null) {
            taskZzd.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzax
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzbj.zzm(this.zza, placeId, exc);
                }
            });
        }
    }

    public final void zzg(@l final LatLng coordinates, @l final zzbd configuration) {
        Intrinsics.p(coordinates, "coordinates");
        Intrinsics.p(configuration, "configuration");
        for (int i10 = 0; i10 < 3; i10++) {
            ((b1) this.zzf.get(i10)).o(zzbn.zza);
        }
        zzpp zzppVarZze = zze();
        PlacesClient placesClientZzc = zzppVarZze != null ? zzppVarZze.zzc() : null;
        this.zzl = placesClientZzc;
        Task taskZze = placesClientZzc != null ? placesClientZzc.zze(coordinates) : null;
        if (taskZze != null) {
            final Function1 function1 = new Function1() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzay
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    String str = (String) obj;
                    Intrinsics.m(str);
                    this.zza.zzf(str, configuration);
                    return Unit.f107790a;
                }
            };
            taskZze.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzaz
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
        if (taskZze != null) {
            taskZze.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzba
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzbj.zzn(this.zza, coordinates, exc);
                }
            });
        }
    }

    public final void zzh() {
        this.zzi.o(Unit.f107790a);
    }

    @m
    public final zzpq zzi() {
        zzpp zzppVarZze = zze();
        if (zzppVarZze != null) {
            return zzppVarZze.zzd();
        }
        return null;
    }

    @l
    public final ArrayList zzj() {
        List photoMetadatas;
        ArrayList arrayList = new ArrayList();
        Place place = (Place) this.zzb.f();
        if (place != null && (photoMetadatas = place.getPhotoMetadatas()) != null) {
            int size = photoMetadatas.size();
            for (int i10 = 0; i10 < size; i10++) {
                PhotoMetadata photoMetadata = (PhotoMetadata) photoMetadatas.get(i10);
                Uri uriZzc = photoMetadata.zzc();
                String uri = null;
                String string = uriZzc != null ? uriZzc.toString() : null;
                AuthorAttributions authorAttributions = photoMetadata.getAuthorAttributions();
                AuthorAttribution authorAttribution = authorAttributions != null ? (AuthorAttribution) authorAttributions.asList().get(0) : null;
                b1 b1Var = (b1) CollectionsKt.b3(this.zzg, i10);
                zzbq zzbqVar = b1Var != null ? (zzbq) b1Var.f() : null;
                Intrinsics.n(zzbqVar, "null cannot be cast to non-null type com.google.android.libraries.places.widget.internal.placedetails.PlaceImage.ImageUri");
                String string2 = ((zzbm) zzbqVar).zza().toString();
                Intrinsics.o(string2, "toString(...)");
                b1 b1Var2 = (b1) CollectionsKt.b3(this.zzf, i10);
                zzbq zzbqVar2 = b1Var2 != null ? (zzbq) b1Var2.f() : null;
                zzbm zzbmVar = zzbqVar2 instanceof zzbm ? (zzbm) zzbqVar2 : null;
                String string3 = zzbmVar != null ? zzbmVar.zza().toString() : null;
                String name = authorAttribution != null ? authorAttribution.getName() : null;
                String photoUri = authorAttribution != null ? authorAttribution.getPhotoUri() : null;
                if (authorAttribution != null) {
                    uri = authorAttribution.getUri();
                }
                arrayList.add(new com.google.android.libraries.places.widget.internal.photoviewer.zzd(string2, string3, string, name, photoUri, uri));
            }
        }
        return arrayList;
    }
}