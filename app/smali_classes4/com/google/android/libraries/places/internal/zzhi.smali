.class public final Lcom/google/android/libraries/places/internal/zzhi;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/api/net/PlacesClient;


# instance fields
.field private final zza:Lcom/google/android/libraries/places/internal/zzft;

.field private final zzb:Lcom/google/android/libraries/places/internal/zzfj;

.field private final zzc:Lcom/google/android/libraries/places/internal/zzfo;

.field private final zzd:Lcom/google/android/libraries/places/internal/zzmk;

.field private final zze:Lcom/google/android/libraries/places/internal/zzed;

.field private final zzf:Lcom/google/android/libraries/places/internal/zziw;

.field private final zzg:Lcom/google/android/libraries/places/internal/zzey;

.field private final zzh:Lcom/google/android/libraries/places/internal/zzml;


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzml;Lcom/google/android/libraries/places/internal/zzft;Lcom/google/android/libraries/places/internal/zzfj;Lcom/google/android/libraries/places/internal/zzfo;Lcom/google/android/libraries/places/internal/zzmk;Lcom/google/android/libraries/places/internal/zzed;Lcom/google/android/libraries/places/internal/zziw;Lcom/google/android/libraries/places/internal/zzey;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzh:Lcom/google/android/libraries/places/internal/zzml;

    .line 6
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzhi;->zza:Lcom/google/android/libraries/places/internal/zzft;

    .line 8
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzb:Lcom/google/android/libraries/places/internal/zzfj;

    .line 10
    iput-object p4, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzc:Lcom/google/android/libraries/places/internal/zzfo;

    .line 12
    iput-object p5, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 14
    iput-object p6, p0, Lcom/google/android/libraries/places/internal/zzhi;->zze:Lcom/google/android/libraries/places/internal/zzed;

    .line 16
    iput-object p7, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 18
    iput-object p8, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzg:Lcom/google/android/libraries/places/internal/zzey;

    .line 20
    invoke-interface {p8}, Lcom/google/android/libraries/places/internal/zzey;->zza()V

    .line 23
    return-void
.end method

.method static synthetic zzB(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzD(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzF(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzH(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzJ(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V
    .locals 0
    .param p1    # Lcom/google/android/libraries/places/internal/zzfh;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string p1, "Duration"

    .line 3
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/google/android/libraries/places/internal/zzfg;->zzb(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfg;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 10
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 13
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 16
    const-string p1, "Battery"

    .line 18
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 21
    move-result-object p1

    .line 22
    invoke-static {p0, p1}, Lcom/google/android/libraries/places/internal/zzfg;->zzb(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfg;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 25
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 28
    return-void
.end method

.method private static zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/tasks/Task;->getException()Ljava/lang/Exception;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    instance-of p0, v0, Lcom/google/android/gms/common/api/ApiException;

    .line 9
    if-eqz p0, :cond_0

    .line 11
    check-cast v0, Lcom/google/android/gms/common/api/ApiException;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    instance-of p0, v0, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 16
    if-eqz p0, :cond_1

    .line 18
    check-cast v0, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 20
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzfs;->zzb(Lcom/google/android/libraries/places/internal/zzbnj;)Lcom/google/android/gms/common/api/ApiException;

    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of p0, v0, Ljava/util/concurrent/ExecutionException;

    .line 27
    if-eqz p0, :cond_2

    .line 29
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 32
    move-result-object p0

    .line 33
    instance-of p0, p0, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 35
    if-eqz p0, :cond_2

    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lcom/google/android/libraries/places/internal/zzbnj;

    .line 43
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzfs;->zzb(Lcom/google/android/libraries/places/internal/zzbnj;)Lcom/google/android/gms/common/api/ApiException;

    .line 46
    move-result-object v0

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    new-instance p0, Lcom/google/android/gms/common/api/ApiException;

    .line 50
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 52
    const/16 v2, 0xd

    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    invoke-direct {v1, v2, v0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 61
    invoke-direct {p0, v1}, Lcom/google/android/gms/common/api/ApiException;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 64
    move-object v0, p0

    .line 65
    :goto_0
    invoke-static {v0}, Lcom/google/android/gms/tasks/Tasks;->forException(Ljava/lang/Exception;)Lcom/google/android/gms/tasks/Task;

    .line 68
    move-result-object p0

    .line 69
    :cond_3
    return-object p0
.end method

.method static synthetic zzo(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzq(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzs(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzu(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzw(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic zzy(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzhi;->zzL(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final fetchPhoto(Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/FetchPhotoResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zzb(Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final fetchPlace(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zzd(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final fetchResolvedPhotoUri(Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zzc(Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final findAutocompletePredictions(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zza(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final findCurrentPlace(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation build Landroidx/annotation/b1;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/libraries/places/internal/zzhi;->zzg(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final isOpen(Lcom/google/android/libraries/places/api/net/IsOpenRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/IsOpenRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/IsOpenResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zzh(Lcom/google/android/libraries/places/api/net/IsOpenRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final searchByText(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/SearchByTextRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/SearchByTextResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zzi(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final searchNearby(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lcom/google/android/libraries/places/api/net/SearchNearbyResponse;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzmu;->zza:Lcom/google/android/libraries/places/internal/zzmu;

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/libraries/places/internal/zzhi;->zzj(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method final synthetic zzA(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;JLcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FindCurrentPlaceResponse;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zze:Lcom/google/android/libraries/places/internal/zzed;

    .line 5
    invoke-interface {v1}, Lcom/google/android/libraries/places/internal/zzed;->zzb()J

    .line 8
    move-result-wide v5

    .line 9
    move-object v1, p1

    .line 10
    move-wide v3, p2

    .line 11
    move-object v7, p4

    .line 12
    move-object v2, p6

    .line 13
    invoke-interface/range {v0 .. v7}, Lcom/google/android/libraries/places/internal/zzmk;->zza(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Lcom/google/android/gms/tasks/Task;JJLcom/google/android/libraries/places/internal/zzmu;)V

    .line 16
    const-string p1, "FindCurrentPlace"

    .line 18
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1, p5}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 25
    invoke-virtual {v2}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/google/android/libraries/places/api/net/FindCurrentPlaceResponse;

    .line 31
    return-object p1
.end method

.method final synthetic zzC(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzo(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;ILcom/google/android/libraries/places/internal/zzmu;)V

    .line 7
    const-string p1, "IsOpenFetchPlace"

    .line 9
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 16
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;

    .line 22
    return-object p1
.end method

.method final synthetic zzE(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzo(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;ILcom/google/android/libraries/places/internal/zzmu;)V

    .line 7
    const-string p1, "IsOpenGetPlace"

    .line 9
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 16
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;

    .line 22
    return-object p1
.end method

.method final synthetic zzG(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/SearchByTextResponse;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zze(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Lcom/google/android/libraries/places/internal/zzmu;)V

    .line 6
    const-string p1, "SearchByText"

    .line 8
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 15
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/android/libraries/places/api/net/SearchByTextResponse;

    .line 21
    return-object p1
.end method

.method final synthetic zzI(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/SearchNearbyResponse;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzi(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Lcom/google/android/libraries/places/internal/zzmu;)V

    .line 6
    const-string p1, "SearchNearby"

    .line 8
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 15
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/android/libraries/places/api/net/SearchNearbyResponse;

    .line 21
    return-object p1
.end method

.method public final zza(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 9
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/google/android/libraries/places/internal/zzmu;->zzd:Lcom/google/android/libraries/places/internal/zzmu;

    .line 15
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 21
    sget-object v1, Lcom/google/android/libraries/places/internal/zzmu;->zze:Lcom/google/android/libraries/places/internal/zzmu;

    .line 23
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 29
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzh:Lcom/google/android/libraries/places/internal/zzml;

    .line 31
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzml;->zzh()Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 37
    sget-object v1, Lcom/google/android/libraries/places/internal/zzmu;->zzb:Lcom/google/android/libraries/places/internal/zzmu;

    .line 39
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :catch_1
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zza:Lcom/google/android/libraries/places/internal/zzft;

    .line 52
    invoke-interface {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zzft;->zza(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 55
    move-result-object v1

    .line 56
    new-instance v2, Lcom/google/android/libraries/places/internal/zzhh;

    .line 58
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzhh;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 61
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 64
    move-result-object p1

    .line 65
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgj;->zza:Lcom/google/android/libraries/places/internal/zzgj;

    .line 67
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 74
    invoke-virtual {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zziw;->zzb(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 77
    move-result-object v1

    .line 78
    new-instance v2, Lcom/google/android/libraries/places/internal/zzgu;

    .line 80
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzgu;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 83
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 86
    move-result-object p1

    .line 87
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgz;->zza:Lcom/google/android/libraries/places/internal/zzgz;

    .line 89
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 92
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    return-object p1

    .line 94
    :goto_1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 97
    throw p1
.end method

.method public final zzb(Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 9
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zza:Lcom/google/android/libraries/places/internal/zzft;

    .line 15
    invoke-interface {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zzft;->zzb(Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/google/android/libraries/places/internal/zzha;

    .line 21
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzha;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 27
    move-result-object p1

    .line 28
    sget-object p2, Lcom/google/android/libraries/places/internal/zzhb;->zza:Lcom/google/android/libraries/places/internal/zzhb;

    .line 30
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 33
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p1

    .line 38
    :goto_0
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 41
    throw p1
.end method

.method public final zzc(Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 9
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 15
    invoke-virtual {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zziw;->zzd(Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/google/android/libraries/places/internal/zzhc;

    .line 21
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzhc;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 27
    move-result-object p1

    .line 28
    sget-object p2, Lcom/google/android/libraries/places/internal/zzhd;->zza:Lcom/google/android/libraries/places/internal/zzhd;

    .line 30
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 33
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p1

    .line 38
    :goto_0
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 41
    throw p1
.end method

.method public final zzd(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 9
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzh:Lcom/google/android/libraries/places/internal/zzml;

    .line 15
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzml;->zzh()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    sget-object v1, Lcom/google/android/libraries/places/internal/zzmu;->zzb:Lcom/google/android/libraries/places/internal/zzmu;

    .line 23
    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 29
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 31
    invoke-virtual {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zziw;->zzc(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/google/android/libraries/places/internal/zzhg;

    .line 37
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzhg;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 40
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 43
    move-result-object p1

    .line 44
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgk;->zza:Lcom/google/android/libraries/places/internal/zzgk;

    .line 46
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :catch_0
    move-exception p1

    .line 52
    goto :goto_0

    .line 53
    :catch_1
    move-exception p1

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zza:Lcom/google/android/libraries/places/internal/zzft;

    .line 57
    invoke-interface {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zzft;->zzc(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 60
    move-result-object v1

    .line 61
    new-instance v2, Lcom/google/android/libraries/places/internal/zzhe;

    .line 63
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzhe;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 66
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 69
    move-result-object p1

    .line 70
    sget-object p2, Lcom/google/android/libraries/places/internal/zzhf;->zza:Lcom/google/android/libraries/places/internal/zzhf;

    .line 72
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 75
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    return-object p1

    .line 77
    :goto_0
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 80
    throw p1
.end method

.method public final zze(Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/gms/tasks/Task;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zziw;->zze(Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final zzf(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation build Landroidx/annotation/b1;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/libraries/places/internal/zzhi;->zzg(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final zzg(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 7
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/b1;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-string p2, "Request must not be null."

    .line 3
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzhi;->zze:Lcom/google/android/libraries/places/internal/zzed;

    .line 8
    invoke-interface {p2}, Lcom/google/android/libraries/places/internal/zzed;->zzb()J

    .line 11
    move-result-wide v3

    .line 12
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 15
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 18
    move-result-object v6

    .line 19
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzb:Lcom/google/android/libraries/places/internal/zzfj;

    .line 21
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;->getCancellationToken()Lcom/google/android/gms/tasks/CancellationToken;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2, v0}, Lcom/google/android/libraries/places/internal/zzfj;->zza(Lcom/google/android/gms/tasks/CancellationToken;)Lcom/google/android/gms/tasks/Task;

    .line 28
    move-result-object p2

    .line 29
    new-instance v0, Lcom/google/android/libraries/places/internal/zzgl;

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {v0, p0, p1, v1, p3}, Lcom/google/android/libraries/places/internal/zzgl;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzmu;)V

    .line 35
    invoke-virtual {p2, v0}, Lcom/google/android/gms/tasks/Task;->onSuccessTask(Lcom/google/android/gms/tasks/SuccessContinuation;)Lcom/google/android/gms/tasks/Task;

    .line 38
    move-result-object p2

    .line 39
    new-instance v0, Lcom/google/android/libraries/places/internal/zzgm;

    .line 41
    move-object v1, p0

    .line 42
    move-object v2, p1

    .line 43
    move-object v5, p3

    .line 44
    invoke-direct/range {v0 .. v6}, Lcom/google/android/libraries/places/internal/zzgm;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;JLcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 47
    invoke-virtual {p2, v0}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 50
    move-result-object p1

    .line 51
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgn;->zza:Lcom/google/android/libraries/places/internal/zzgn;

    .line 53
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 56
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    return-object p1

    .line 58
    :catch_0
    move-exception v0

    .line 59
    :goto_0
    move-object p1, v0

    .line 60
    goto :goto_1

    .line 61
    :catch_1
    move-exception v0

    .line 62
    goto :goto_0

    .line 63
    :goto_1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 66
    throw p1
.end method

.method public final zzh(Lcom/google/android/libraries/places/api/net/IsOpenRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 9

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/net/IsOpenRequest;->getPlace()Lcom/google/android/libraries/places/api/model/Place;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/net/IsOpenRequest;->getPlaceId()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/net/IsOpenRequest;->getUtcTimeMillis()J

    .line 17
    move-result-wide v2

    .line 18
    new-instance v4, Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 20
    invoke-direct {v4}, Lcom/google/android/gms/tasks/TaskCompletionSource;-><init>()V

    .line 23
    if-nez v0, :cond_0

    .line 25
    sget v5, Lcom/google/android/libraries/places/api/model/zzfv;->zza:I

    .line 27
    sget-object v5, Lcom/google/android/libraries/places/api/model/Place$Field;->BUSINESS_STATUS:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 29
    sget-object v6, Lcom/google/android/libraries/places/api/model/Place$Field;->CURRENT_OPENING_HOURS:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 31
    sget-object v7, Lcom/google/android/libraries/places/api/model/Place$Field;->OPENING_HOURS:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 33
    sget-object v8, Lcom/google/android/libraries/places/api/model/Place$Field;->UTC_OFFSET:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 35
    filled-new-array {v5, v6, v7, v8}, [Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 38
    move-result-object v5

    .line 39
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    move-result-object v5

    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto/16 :goto_1

    .line 47
    :catch_1
    move-exception p1

    .line 48
    goto/16 :goto_1

    .line 50
    :cond_0
    sget v5, Lcom/google/android/libraries/places/api/model/zzfv;->zza:I

    .line 52
    new-instance v5, Ljava/util/ArrayList;

    .line 54
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 57
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getBusinessStatus()Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 60
    move-result-object v6

    .line 61
    if-eqz v6, :cond_1

    .line 63
    sget-object v7, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;->OPERATIONAL:Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 65
    if-ne v6, v7, :cond_5

    .line 67
    :cond_1
    if-nez v6, :cond_2

    .line 69
    sget-object v6, Lcom/google/android/libraries/places/api/model/Place$Field;->BUSINESS_STATUS:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 71
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getCurrentOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 77
    move-result-object v6

    .line 78
    if-nez v6, :cond_3

    .line 80
    sget-object v6, Lcom/google/android/libraries/places/api/model/Place$Field;->CURRENT_OPENING_HOURS:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 82
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    :cond_3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getOpeningHours()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 88
    move-result-object v6

    .line 89
    if-nez v6, :cond_4

    .line 91
    sget-object v6, Lcom/google/android/libraries/places/api/model/Place$Field;->OPENING_HOURS:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 93
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    :cond_4
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getUtcOffsetMinutes()Ljava/lang/Integer;

    .line 99
    move-result-object v6

    .line 100
    if-nez v6, :cond_5

    .line 102
    sget-object v6, Lcom/google/android/libraries/places/api/model/Place$Field;->UTC_OFFSET:Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 104
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    :cond_5
    :goto_0
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 110
    move-result v6

    .line 111
    if-eqz v6, :cond_6

    .line 113
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    invoke-static {v0, v2, v3}, Lcom/google/android/libraries/places/api/model/zzfv;->zza(Lcom/google/android/libraries/places/api/model/Place;J)Ljava/lang/Boolean;

    .line 119
    move-result-object p1

    .line 120
    invoke-static {p1}, Lcom/google/android/libraries/places/api/net/IsOpenResponse;->newInstance(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/net/IsOpenResponse;

    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {v4, p1}, Lcom/google/android/gms/tasks/TaskCompletionSource;->setResult(Ljava/lang/Object;)V

    .line 127
    invoke-virtual {v4}, Lcom/google/android/gms/tasks/TaskCompletionSource;->getTask()Lcom/google/android/gms/tasks/Task;

    .line 130
    move-result-object p1

    .line 131
    return-object p1

    .line 132
    :cond_6
    if-eqz v0, :cond_7

    .line 134
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place;->getId()Ljava/lang/String;

    .line 137
    move-result-object v1

    .line 138
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    invoke-static {v1, v5}, Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;->builder(Ljava/lang/String;Ljava/util/List;)Lcom/google/android/libraries/places/api/net/FetchPlaceRequest$Builder;

    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {p1}, Lcom/google/android/libraries/places/api/net/IsOpenRequest;->getCancellationToken()Lcom/google/android/gms/tasks/CancellationToken;

    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {v1, p1}, Lcom/google/android/libraries/places/api/net/FetchPlaceRequest$Builder;->setCancellationToken(Lcom/google/android/gms/tasks/CancellationToken;)Lcom/google/android/libraries/places/api/net/FetchPlaceRequest$Builder;

    .line 152
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/net/FetchPlaceRequest$Builder;->build()Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;

    .line 155
    move-result-object p1

    .line 156
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 159
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 162
    move-result-object v1

    .line 163
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzh:Lcom/google/android/libraries/places/internal/zzml;

    .line 165
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzml;->zzh()Z

    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_8

    .line 171
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 173
    invoke-virtual {v5, p1, p2}, Lcom/google/android/libraries/places/internal/zziw;->zzc(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 176
    move-result-object v5

    .line 177
    new-instance v6, Lcom/google/android/libraries/places/internal/zzgr;

    .line 179
    invoke-direct {v6, p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzgr;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 182
    invoke-virtual {v5, v6}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 185
    move-result-object p1

    .line 186
    new-instance p2, Lcom/google/android/libraries/places/internal/zzgs;

    .line 188
    invoke-direct {p2, v0, v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzgs;-><init>(Lcom/google/android/libraries/places/api/model/Place;JLcom/google/android/gms/tasks/TaskCompletionSource;)V

    .line 191
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->onSuccessTask(Lcom/google/android/gms/tasks/SuccessContinuation;)Lcom/google/android/gms/tasks/Task;

    .line 194
    move-result-object p1

    .line 195
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgt;->zza:Lcom/google/android/libraries/places/internal/zzgt;

    .line 197
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 200
    move-result-object p1

    .line 201
    return-object p1

    .line 202
    :cond_8
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzhi;->zza:Lcom/google/android/libraries/places/internal/zzft;

    .line 204
    invoke-interface {v5, p1, p2}, Lcom/google/android/libraries/places/internal/zzft;->zzc(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 207
    move-result-object v5

    .line 208
    new-instance v6, Lcom/google/android/libraries/places/internal/zzgo;

    .line 210
    invoke-direct {v6, p0, p1, p2, v1}, Lcom/google/android/libraries/places/internal/zzgo;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 213
    invoke-virtual {v5, v6}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 216
    move-result-object p1

    .line 217
    new-instance p2, Lcom/google/android/libraries/places/internal/zzgp;

    .line 219
    invoke-direct {p2, v0, v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzgp;-><init>(Lcom/google/android/libraries/places/api/model/Place;JLcom/google/android/gms/tasks/TaskCompletionSource;)V

    .line 222
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->onSuccessTask(Lcom/google/android/gms/tasks/SuccessContinuation;)Lcom/google/android/gms/tasks/Task;

    .line 225
    move-result-object p1

    .line 226
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgq;->zza:Lcom/google/android/libraries/places/internal/zzgq;

    .line 228
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 231
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 232
    return-object p1

    .line 233
    :goto_1
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 236
    throw p1
.end method

.method public final zzi(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 9
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 15
    invoke-virtual {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zziw;->zza(Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/google/android/libraries/places/internal/zzgv;

    .line 21
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzgv;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/SearchByTextRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 27
    move-result-object p1

    .line 28
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgw;->zza:Lcom/google/android/libraries/places/internal/zzgw;

    .line 30
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 33
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p1

    .line 38
    :goto_0
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 41
    throw p1
.end method

.method public final zzj(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    const-string v0, "Request must not be null."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzei;->zza()Lcom/google/android/libraries/places/internal/zzei;

    .line 9
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzfh;->zza()Lcom/google/android/libraries/places/internal/zzfh;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 15
    invoke-virtual {v1, p1, p2}, Lcom/google/android/libraries/places/internal/zziw;->zzf(Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/google/android/libraries/places/internal/zzgx;

    .line 21
    invoke-direct {v2, p0, p1, p2, v0}, Lcom/google/android/libraries/places/internal/zzgx;-><init>(Lcom/google/android/libraries/places/internal/zzhi;Lcom/google/android/libraries/places/api/net/SearchNearbyRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 27
    move-result-object p1

    .line 28
    sget-object p2, Lcom/google/android/libraries/places/internal/zzgy;->zza:Lcom/google/android/libraries/places/internal/zzgy;

    .line 30
    invoke-virtual {p1, p2}, Lcom/google/android/gms/tasks/Task;->continueWithTask(Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 33
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p1

    .line 38
    :goto_0
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzmx;->zzb(Ljava/lang/Throwable;)V

    .line 41
    throw p1
.end method

.method public final zzk()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zziw;->zzg()V

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzg:Lcom/google/android/libraries/places/internal/zzey;

    .line 8
    invoke-interface {v0}, Lcom/google/android/libraries/places/internal/zzey;->zzb()V

    .line 11
    return-void
.end method

.method public final zzl()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zziw;->zzh()V

    .line 6
    return-void
.end method

.method public final zzm()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzf:Lcom/google/android/libraries/places/internal/zziw;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zziw;->zzi()V

    .line 6
    return-void
.end method

.method final synthetic zzn(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzk(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;ILcom/google/android/libraries/places/internal/zzmu;)V

    .line 7
    const-string p1, "FindAutocompletePredictions"

    .line 9
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 16
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;

    .line 22
    return-object p1
.end method

.method final synthetic zzp(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzk(Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsRequest;ILcom/google/android/libraries/places/internal/zzmu;)V

    .line 7
    const-string p1, "FindAutocompletePredictionsOnePlatform"

    .line 9
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 16
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/google/android/libraries/places/api/net/FindAutocompletePredictionsResponse;

    .line 22
    return-object p1
.end method

.method final synthetic zzr(Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FetchPhotoResponse;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzc(Lcom/google/android/libraries/places/api/net/FetchPhotoRequest;Lcom/google/android/libraries/places/internal/zzmu;)V

    .line 6
    const-string p1, "FetchPhoto"

    .line 8
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 15
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/android/libraries/places/api/net/FetchPhotoResponse;

    .line 21
    return-object p1
.end method

.method final synthetic zzt(Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriResponse;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzg(Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;Lcom/google/android/libraries/places/internal/zzmu;)V

    .line 6
    const-string p1, "GetPhotoMedia"

    .line 8
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 15
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriResponse;

    .line 21
    return-object p1
.end method

.method final synthetic zzv(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzm(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;ILcom/google/android/libraries/places/internal/zzmu;)V

    .line 7
    const-string p1, "FetchPlace"

    .line 9
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 16
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;

    .line 22
    return-object p1
.end method

.method final synthetic zzx(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;Lcom/google/android/libraries/places/internal/zzmu;Lcom/google/android/libraries/places/internal/zzfh;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzd:Lcom/google/android/libraries/places/internal/zzmk;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-interface {v0, p1, v1, p2}, Lcom/google/android/libraries/places/internal/zzmk;->zzm(Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;ILcom/google/android/libraries/places/internal/zzmu;)V

    .line 7
    const-string p1, "GetPlace"

    .line 9
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzfg;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzfg;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, p3}, Lcom/google/android/libraries/places/internal/zzhi;->zzK(Lcom/google/android/libraries/places/internal/zzfg;Lcom/google/android/libraries/places/internal/zzfh;)V

    .line 16
    invoke-virtual {p4}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/google/android/libraries/places/api/net/FetchPlaceResponse;

    .line 22
    return-object p1
.end method

.method final synthetic zzz(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Ljava/lang/String;Lcom/google/android/libraries/places/internal/zzmu;Landroid/location/Location;)Lcom/google/android/gms/tasks/Task;
    .locals 1

    .prologue
    .line 1
    const-string p2, "Location must not be null."

    .line 3
    invoke-static {p4, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzhi;->zzc:Lcom/google/android/libraries/places/internal/zzfo;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2, v0}, Lcom/google/android/libraries/places/internal/zzfo;->zza(Ljava/lang/String;)Lcom/google/common/collect/k6;

    .line 12
    move-result-object p2

    .line 13
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzhi;->zza:Lcom/google/android/libraries/places/internal/zzft;

    .line 15
    invoke-interface {v0, p1, p4, p2, p3}, Lcom/google/android/libraries/places/internal/zzft;->zzd(Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;Landroid/location/Location;Lcom/google/common/collect/k6;Lcom/google/android/libraries/places/internal/zzmu;)Lcom/google/android/gms/tasks/Task;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
