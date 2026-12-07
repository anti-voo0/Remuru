.class final Lcom/google/android/libraries/places/internal/zzbgd;
.super Ljava/lang/IllegalArgumentException;
.source "com.google.android.libraries.places:places@@5.0.0"


# direct methods
.method constructor <init>(II)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "Unpaired surrogate at index "

    .line 3
    const-string v1, " of "

    .line 5
    const/16 v2, 0x20

    .line 7
    invoke-static {p2, p1, v2, v0, v1}, Lcom/google/android/libraries/places/internal/zzbca;->zzb(IIBLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    return-void
.end method
