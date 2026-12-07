.class public final Lcom/google/android/libraries/places/internal/zzbnn;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Lcom/google/android/libraries/places/internal/zzbnm;

.field private final zzb:Ljava/util/concurrent/ScheduledFuture;


# direct methods
.method synthetic constructor <init>(Lcom/google/android/libraries/places/internal/zzbnm;Ljava/util/concurrent/ScheduledFuture;[B)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string p3, "runnable"

    .line 6
    invoke-static {p1, p3}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbnn;->zza:Lcom/google/android/libraries/places/internal/zzbnm;

    .line 11
    const-string p1, "future"

    .line 13
    invoke-static {p2, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    check-cast p2, Ljava/util/concurrent/ScheduledFuture;

    .line 18
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzbnn;->zzb:Ljava/util/concurrent/ScheduledFuture;

    .line 20
    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbnn;->zza:Lcom/google/android/libraries/places/internal/zzbnm;

    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/google/android/libraries/places/internal/zzbnm;->zzb:Z

    .line 6
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbnn;->zzb:Ljava/util/concurrent/ScheduledFuture;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 12
    return-void
.end method

.method public final zzb()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbnn;->zza:Lcom/google/android/libraries/places/internal/zzbnm;

    .line 3
    iget-boolean v1, v0, Lcom/google/android/libraries/places/internal/zzbnm;->zzc:Z

    .line 5
    if-nez v1, :cond_0

    .line 7
    iget-boolean v0, v0, Lcom/google/android/libraries/places/internal/zzbnm;->zzb:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method
