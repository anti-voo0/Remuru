.class final Lcom/google/android/libraries/places/internal/zzcam;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final zza:Lcom/google/android/libraries/places/internal/zzcco;

.field public static final zzb:Lcom/google/android/libraries/places/internal/zzcco;

.field public static final zzc:Lcom/google/android/libraries/places/internal/zzcco;

.field public static final zzd:Lcom/google/android/libraries/places/internal/zzcco;

.field public static final zze:Lcom/google/android/libraries/places/internal/zzcco;

.field public static final zzf:Lcom/google/android/libraries/places/internal/zzcco;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 3
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcco;->zzd:Lcom/google/android/libraries/places/internal/zzcey;

    .line 5
    sget-object v2, Lcom/google/android/libraries/places/internal/zzcey;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 7
    const-string v2, "https"

    .line 9
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 16
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcam;->zza:Lcom/google/android/libraries/places/internal/zzcco;

    .line 18
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 20
    const-string v2, "http"

    .line 22
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 29
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcam;->zzb:Lcom/google/android/libraries/places/internal/zzcco;

    .line 31
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 33
    sget-object v1, Lcom/google/android/libraries/places/internal/zzcco;->zzb:Lcom/google/android/libraries/places/internal/zzcey;

    .line 35
    const-string v2, "POST"

    .line 37
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 40
    move-result-object v2

    .line 41
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 44
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcam;->zzc:Lcom/google/android/libraries/places/internal/zzcco;

    .line 46
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 48
    const-string v2, "GET"

    .line 50
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 53
    move-result-object v2

    .line 54
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 57
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcam;->zzd:Lcom/google/android/libraries/places/internal/zzcco;

    .line 59
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 61
    sget-object v1, Lcom/google/android/libraries/places/internal/zzbsq;->zzg:Lcom/google/android/libraries/places/internal/zzblw;

    .line 63
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzblw;->zzd()Ljava/lang/String;

    .line 66
    move-result-object v1

    .line 67
    const-string v2, "application/grpc"

    .line 69
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcam;->zze:Lcom/google/android/libraries/places/internal/zzcco;

    .line 74
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 76
    const-string v1, "te"

    .line 78
    const-string v2, "trailers"

    .line 80
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcam;->zzf:Lcom/google/android/libraries/places/internal/zzcco;

    .line 85
    return-void
.end method
