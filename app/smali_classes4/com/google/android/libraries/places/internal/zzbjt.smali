.class final Lcom/google/android/libraries/places/internal/zzbjt;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field final zza:Lcom/google/android/libraries/places/internal/zzbjs;

.field final zzb:Z


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzbjs;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "decompressor"

    .line 6
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbjs;

    .line 11
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbjt;->zza:Lcom/google/android/libraries/places/internal/zzbjs;

    .line 13
    iput-boolean p2, p0, Lcom/google/android/libraries/places/internal/zzbjt;->zzb:Z

    .line 15
    return-void
.end method
