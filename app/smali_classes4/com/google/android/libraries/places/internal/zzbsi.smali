.class public final Lcom/google/android/libraries/places/internal/zzbsi;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final zza:Lcom/google/android/libraries/places/internal/zzbij;

.field public static final zzb:Lcom/google/android/libraries/places/internal/zzbij;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "io.grpc.internal.GrpcAttributes.securityLevel"

    .line 3
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbij;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbij;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbsi;->zza:Lcom/google/android/libraries/places/internal/zzbij;

    .line 9
    const-string v0, "io.grpc.internal.GrpcAttributes.clientEagAttrs"

    .line 11
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbij;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbij;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbsi;->zzb:Lcom/google/android/libraries/places/internal/zzbij;

    .line 17
    return-void
.end method
