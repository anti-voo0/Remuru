.class public final Lcom/google/android/libraries/places/internal/zzof;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    const-string v0, "parcel"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Lcom/google/android/libraries/places/internal/zzog;

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 19
    move-result v3

    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 23
    move-result v4

    .line 24
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 27
    move-result p1

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x1

    .line 30
    if-eqz v0, :cond_0

    .line 32
    move v0, v2

    .line 33
    move v2, v6

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v2

    .line 36
    move v2, v5

    .line 37
    :goto_0
    if-eqz v0, :cond_1

    .line 39
    move v0, v3

    .line 40
    move v3, v6

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v0, v3

    .line 43
    move v3, v5

    .line 44
    :goto_1
    if-eqz v0, :cond_2

    .line 46
    move v0, v4

    .line 47
    move v4, v6

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move v0, v4

    .line 50
    move v4, v5

    .line 51
    :goto_2
    if-eqz v0, :cond_3

    .line 53
    move v0, v5

    .line 54
    move v5, v6

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move v0, v5

    .line 57
    :goto_3
    if-eqz p1, :cond_4

    .line 59
    goto :goto_4

    .line 60
    :cond_4
    move v6, v0

    .line 61
    :goto_4
    invoke-direct/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzog;-><init>(ZZZZZ)V

    .line 64
    return-object v1
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    new-array p1, p1, [Lcom/google/android/libraries/places/internal/zzog;

    .line 3
    return-object p1
.end method
