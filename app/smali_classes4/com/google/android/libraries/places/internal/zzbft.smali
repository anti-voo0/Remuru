.class public final Lcom/google/android/libraries/places/internal/zzbft;
.super Ljava/lang/RuntimeException;
.source "com.google.android.libraries.places:places@@5.0.0"


# direct methods
.method public constructor <init>(Lcom/google/android/libraries/places/internal/zzbet;)V
    .locals 0

    .prologue
    .line 1
    const-string p1, "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."

    .line 3
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final zza()Lcom/google/android/libraries/places/internal/zzbdz;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbdz;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/internal/zzbdz;-><init>(Ljava/lang/String;)V

    .line 10
    return-object v0
.end method
