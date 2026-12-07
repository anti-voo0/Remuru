.class final Lcom/google/android/libraries/places/internal/zzcbf;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# direct methods
.method public static synthetic zza(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 4
    const-string p0, "OUTBOUND"

    .line 6
    return-object p0

    .line 7
    :cond_0
    const-string p0, "INBOUND"

    .line 9
    return-object p0
.end method
