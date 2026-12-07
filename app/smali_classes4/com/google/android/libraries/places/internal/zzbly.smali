.class final Lcom/google/android/libraries/places/internal/zzbly;
.super Lcom/google/android/libraries/places/internal/zzblw;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zzb:Lcom/google/android/libraries/places/internal/zzblz;


# direct methods
.method synthetic constructor <init>(Ljava/lang/String;ZLcom/google/android/libraries/places/internal/zzblz;[B)V
    .locals 1

    .prologue
    .line 1
    const/4 p4, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/android/libraries/places/internal/zzblw;-><init>(Ljava/lang/String;ZLjava/lang/Object;[B)V

    .line 5
    const-string p2, "-bin"

    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 10
    move-result p4

    .line 11
    xor-int/lit8 p4, p4, 0x1

    .line 13
    const-string v0, "ASCII header is named %s.  Only binary headers may end with %s"

    .line 15
    invoke-static {p4, v0, p1, p2}, Lcom/google/common/base/j0;->y(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    const-string p1, "marshaller"

    .line 20
    invoke-static {p3, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    check-cast p3, Lcom/google/android/libraries/places/internal/zzblz;

    .line 25
    iput-object p3, p0, Lcom/google/android/libraries/places/internal/zzbly;->zzb:Lcom/google/android/libraries/places/internal/zzblz;

    .line 27
    return-void
.end method


# virtual methods
.method final zza(Ljava/lang/Object;)[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbly;->zzb:Lcom/google/android/libraries/places/internal/zzblz;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/internal/zzblz;->zza(Ljava/lang/Object;)[B

    .line 6
    move-result-object p1

    .line 7
    const-string v0, "null marshaller.toAsciiString()"

    .line 9
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    check-cast p1, [B

    .line 14
    return-object p1
.end method

.method final zzb([B)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbly;->zzb:Lcom/google/android/libraries/places/internal/zzblz;

    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/libraries/places/internal/zzblz;->zzb([B)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
