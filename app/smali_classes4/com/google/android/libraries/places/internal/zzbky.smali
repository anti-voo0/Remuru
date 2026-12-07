.class public final Lcom/google/android/libraries/places/internal/zzbky;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Ljava/lang/String;

.field private final zzb:Ljava/lang/Object;


# direct methods
.method private constructor <init>(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbky;->zza:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbky;->zzb:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public static zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbky;
    .locals 2

    .prologue
    .line 1
    new-instance p0, Lcom/google/android/libraries/places/internal/zzbky;

    .line 3
    const/4 v0, 0x0

    .line 4
    const-string v1, "internal:health-check-consumer-listener"

    .line 6
    invoke-direct {p0, v1, v0}, Lcom/google/android/libraries/places/internal/zzbky;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    return-object p0
.end method

.method public static zzb(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbky;
    .locals 1

    .prologue
    .line 1
    new-instance p0, Lcom/google/android/libraries/places/internal/zzbky;

    .line 3
    const-string v0, "internal:disable-subchannel-reconnect"

    .line 5
    invoke-direct {p0, v0, p1}, Lcom/google/android/libraries/places/internal/zzbky;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 8
    return-object p0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbky;->zza:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method final synthetic zzc()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbky;->zzb:Ljava/lang/Object;

    .line 3
    return-object v0
.end method
