.class final Lcom/google/android/libraries/places/api/model/zzeu;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/api/model/zzev;

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v2

    .line 16
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 22
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 25
    move-result-object v3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object v3, v2

    .line 28
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_2

    .line 34
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 37
    move-result-object v4

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v4, v2

    .line 40
    :goto_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 43
    move-result v5

    .line 44
    if-nez v5, :cond_3

    .line 46
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 49
    move-result-object v5

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object v5, v2

    .line 52
    :goto_3
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 55
    move-result v6

    .line 56
    if-nez v6, :cond_4

    .line 58
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 61
    move-result-object v6

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    move-object v6, v2

    .line 64
    :goto_4
    invoke-virtual {p1}, Landroid/os/Parcel;->readDouble()D

    .line 67
    move-result-wide v7

    .line 68
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 71
    move-result-object v7

    .line 72
    const-class v8, Lcom/google/android/libraries/places/api/model/Review;

    .line 74
    invoke-virtual {v8}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 77
    move-result-object v9

    .line 78
    invoke-virtual {p1, v9}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 81
    move-result-object v9

    .line 82
    check-cast v9, Lcom/google/android/libraries/places/api/model/AuthorAttribution;

    .line 84
    move-object v10, v8

    .line 85
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 92
    move-result v11

    .line 93
    if-nez v11, :cond_5

    .line 95
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 98
    move-result-object v2

    .line 99
    :cond_5
    invoke-virtual {v10}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 102
    move-result-object v11

    .line 103
    invoke-virtual {p1, v11}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 106
    move-result-object v11

    .line 107
    check-cast v11, Landroid/net/Uri;

    .line 109
    invoke-virtual {v10}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 112
    move-result-object v10

    .line 113
    invoke-virtual {p1, v10}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/google/android/libraries/places/api/model/LocalDate;

    .line 119
    move-object v10, v9

    .line 120
    move-object v9, v2

    .line 121
    move-object v2, v3

    .line 122
    move-object v3, v4

    .line 123
    move-object v4, v5

    .line 124
    move-object v5, v6

    .line 125
    move-object v6, v7

    .line 126
    move-object v7, v10

    .line 127
    move-object v10, v11

    .line 128
    move-object v11, p1

    .line 129
    invoke-direct/range {v0 .. v11}, Lcom/google/android/libraries/places/api/model/zzev;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/google/android/libraries/places/api/model/AuthorAttribution;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/google/android/libraries/places/api/model/LocalDate;)V

    .line 132
    return-object v0
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    new-array p1, p1, [Lcom/google/android/libraries/places/api/model/zzev;

    .line 3
    return-object p1
.end method
