.class final Lcom/google/android/libraries/places/internal/zznh;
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
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    new-instance v1, Lcom/google/android/libraries/places/internal/zzni;

    .line 5
    const-class v2, Lcom/google/android/libraries/places/internal/zznm;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Lcom/google/android/libraries/places/internal/zzos;

    .line 17
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

    .line 27
    const-class v5, Lcom/google/android/libraries/places/api/model/Place$Field;

    .line 29
    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v0, v5}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 36
    move-result-object v5

    .line 37
    invoke-static {v5}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {v0, v6}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 48
    move-result-object v6

    .line 49
    check-cast v6, Lcom/google/android/libraries/places/internal/zzon;

    .line 51
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 54
    move-result-object v7

    .line 55
    invoke-virtual {v0, v7}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 58
    move-result-object v7

    .line 59
    check-cast v7, Lcom/google/android/gms/maps/model/LatLng;

    .line 61
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 64
    move-result v8

    .line 65
    const/4 v9, 0x0

    .line 66
    if-nez v8, :cond_0

    .line 68
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 71
    move-result-object v8

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move-object v8, v9

    .line 74
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 77
    move-result v10

    .line 78
    if-nez v10, :cond_1

    .line 80
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 83
    move-result-object v10

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    move-object v10, v9

    .line 86
    :goto_1
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 89
    move-result-object v11

    .line 90
    invoke-virtual {v0, v11}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 93
    move-result-object v11

    .line 94
    check-cast v11, Lcom/google/android/libraries/places/api/model/LocationBias;

    .line 96
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 99
    move-result-object v12

    .line 100
    invoke-virtual {v0, v12}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 103
    move-result-object v12

    .line 104
    check-cast v12, Lcom/google/android/libraries/places/api/model/LocationRestriction;

    .line 106
    const-class v13, Ljava/lang/String;

    .line 108
    invoke-virtual {v13}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 111
    move-result-object v14

    .line 112
    invoke-virtual {v0, v14}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 115
    move-result-object v14

    .line 116
    invoke-static {v14}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 119
    move-result-object v14

    .line 120
    invoke-virtual {v13}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 123
    move-result-object v13

    .line 124
    invoke-virtual {v0, v13}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 127
    move-result-object v13

    .line 128
    invoke-static {v13}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 131
    move-result-object v13

    .line 132
    move-object v15, v9

    .line 133
    move-object v9, v12

    .line 134
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 137
    move-result v12

    .line 138
    move-object/from16 v16, v2

    .line 140
    move-object v2, v4

    .line 141
    move-object v4, v6

    .line 142
    move-object v6, v8

    .line 143
    move-object v8, v11

    .line 144
    move-object v11, v13

    .line 145
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 148
    move-result v13

    .line 149
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 152
    move-result v17

    .line 153
    if-nez v17, :cond_2

    .line 155
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 158
    move-result-object v15

    .line 159
    :cond_2
    move-object/from16 v17, v1

    .line 161
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 168
    move-result-object v1

    .line 169
    check-cast v1, Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;

    .line 171
    move-object/from16 v18, v1

    .line 173
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 176
    move-result v1

    .line 177
    move-object/from16 v19, v2

    .line 179
    const/4 v2, 0x1

    .line 180
    if-ne v1, v2, :cond_3

    .line 182
    goto :goto_2

    .line 183
    :cond_3
    const/4 v2, 0x0

    .line 184
    :goto_2
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

    .line 194
    move-object/from16 v1, v17

    .line 196
    move-object/from16 v17, v0

    .line 198
    move-object v0, v1

    .line 199
    move/from16 v16, v2

    .line 201
    move-object v1, v3

    .line 202
    move-object v3, v5

    .line 203
    move-object v5, v7

    .line 204
    move-object v7, v10

    .line 205
    move-object v10, v14

    .line 206
    move-object v14, v15

    .line 207
    move-object/from16 v15, v18

    .line 209
    move-object/from16 v2, v19

    .line 211
    invoke-direct/range {v0 .. v17}, Lcom/google/android/libraries/places/internal/zzni;-><init>(Lcom/google/android/libraries/places/internal/zzos;Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;Lcom/google/common/collect/k6;Lcom/google/android/libraries/places/internal/zzon;Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/LocationBias;Lcom/google/android/libraries/places/api/model/LocationRestriction;Lcom/google/common/collect/k6;Lcom/google/common/collect/k6;IILjava/lang/String;Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;ZLcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)V

    .line 214
    return-object v0
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    new-array p1, p1, [Lcom/google/android/libraries/places/internal/zzni;

    .line 3
    return-object p1
.end method
