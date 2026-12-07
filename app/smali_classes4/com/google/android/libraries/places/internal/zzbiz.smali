.class public final Lcom/google/android/libraries/places/internal/zzbiz;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Lcom/google/android/libraries/places/internal/zzbio;

.field private final zzb:I

.field private final zzc:Z


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzbio;IZ)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "callOptions"

    .line 6
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbiz;->zza:Lcom/google/android/libraries/places/internal/zzbio;

    .line 11
    iput p2, p0, Lcom/google/android/libraries/places/internal/zzbiz;->zzb:I

    .line 13
    iput-boolean p3, p0, Lcom/google/android/libraries/places/internal/zzbiz;->zzc:Z

    .line 15
    return-void
.end method

.method public static zza()Lcom/google/android/libraries/places/internal/zzbiy;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbiy;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbiy;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/b0;->c(Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "callOptions"

    .line 7
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbiz;->zza:Lcom/google/android/libraries/places/internal/zzbio;

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 12
    const-string v1, "previousAttempts"

    .line 14
    iget v2, p0, Lcom/google/android/libraries/places/internal/zzbiz;->zzb:I

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->d(Ljava/lang/String;I)Lcom/google/common/base/b0$b;

    .line 19
    const-string v1, "isTransparentRetry"

    .line 21
    iget-boolean v2, p0, Lcom/google/android/libraries/places/internal/zzbiz;->zzc:Z

    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->g(Ljava/lang/String;Z)Lcom/google/common/base/b0$b;

    .line 26
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
