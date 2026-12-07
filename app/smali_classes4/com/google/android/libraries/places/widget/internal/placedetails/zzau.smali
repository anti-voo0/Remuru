.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzau;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# direct methods
.method public static final zza(Landroid/app/Application;)Landroidx/lifecycle/k2$c;
    .locals 1
    .param p0    # Landroid/app/Application;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "app"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/google/android/libraries/places/widget/internal/placedetails/zzat;

    .line 8
    invoke-direct {v0, p0}, Lcom/google/android/libraries/places/widget/internal/placedetails/zzat;-><init>(Landroid/app/Application;)V

    .line 11
    return-object v0
.end method
