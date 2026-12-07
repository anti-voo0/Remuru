.class final Lcom/google/android/libraries/places/api/model/zzek;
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
    .locals 73

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    new-instance v1, Lcom/google/android/libraries/places/api/model/zzel;

    .line 5
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_1

    .line 23
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 26
    move-result-object v4

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v4, 0x0

    .line 29
    :goto_1
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 32
    move-result v5

    .line 33
    if-nez v5, :cond_2

    .line 35
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 38
    move-result-object v5

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/4 v5, 0x0

    .line 41
    :goto_2
    const-class v6, Lcom/google/android/libraries/places/api/model/Place;

    .line 43
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {v0, v7}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 50
    move-result-object v7

    .line 51
    check-cast v7, Lcom/google/android/libraries/places/api/model/AddressComponents;

    .line 53
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {v0, v8}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 60
    move-result-object v8

    .line 61
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 64
    move-result-object v9

    .line 65
    invoke-virtual {v0, v9}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 68
    move-result-object v9

    .line 69
    check-cast v9, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 71
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 74
    move-result-object v10

    .line 75
    invoke-virtual {v0, v10}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 78
    move-result-object v10

    .line 79
    check-cast v10, Lcom/google/android/libraries/places/api/model/ConsumerAlert;

    .line 81
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 84
    move-result-object v11

    .line 85
    invoke-virtual {v0, v11}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 88
    move-result-object v11

    .line 89
    check-cast v11, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 91
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 94
    move-result-object v12

    .line 95
    invoke-virtual {v0, v12}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 98
    move-result-object v12

    .line 99
    check-cast v12, Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 101
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 104
    move-result-object v13

    .line 105
    invoke-virtual {v0, v13}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 108
    move-result-object v13

    .line 109
    check-cast v13, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 111
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 114
    move-result-object v14

    .line 115
    invoke-virtual {v0, v14}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 118
    move-result-object v14

    .line 119
    check-cast v14, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 121
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 124
    move-result v15

    .line 125
    if-nez v15, :cond_3

    .line 127
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 130
    move-result-object v15

    .line 131
    goto :goto_3

    .line 132
    :cond_3
    const/4 v15, 0x0

    .line 133
    :goto_3
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 136
    move-result v16

    .line 137
    if-nez v16, :cond_4

    .line 139
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 142
    move-result-object v16

    .line 143
    goto :goto_4

    .line 144
    :cond_4
    const/16 v16, 0x0

    .line 146
    :goto_4
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 149
    move-result v17

    .line 150
    if-nez v17, :cond_5

    .line 152
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 155
    move-result v17

    .line 156
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    move-result-object v17

    .line 160
    goto :goto_5

    .line 161
    :cond_5
    const/16 v17, 0x0

    .line 163
    :goto_5
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 166
    move-result v18

    .line 167
    if-nez v18, :cond_6

    .line 169
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 172
    move-result-object v18

    .line 173
    goto :goto_6

    .line 174
    :cond_6
    const/16 v18, 0x0

    .line 176
    :goto_6
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 179
    move-result v19

    .line 180
    if-nez v19, :cond_7

    .line 182
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 185
    move-result-object v19

    .line 186
    goto :goto_7

    .line 187
    :cond_7
    const/16 v19, 0x0

    .line 189
    :goto_7
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 196
    move-result-object v3

    .line 197
    check-cast v3, Lcom/google/android/gms/maps/model/LatLng;

    .line 199
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 202
    move-result v21

    .line 203
    if-nez v21, :cond_8

    .line 205
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 208
    move-result-object v21

    .line 209
    goto :goto_8

    .line 210
    :cond_8
    const/16 v21, 0x0

    .line 212
    :goto_8
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 215
    move-result v22

    .line 216
    if-nez v22, :cond_9

    .line 218
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 221
    move-result-object v22

    .line 222
    goto :goto_9

    .line 223
    :cond_9
    const/16 v22, 0x0

    .line 225
    :goto_9
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 228
    move-result v23

    .line 229
    if-nez v23, :cond_a

    .line 231
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 234
    move-result-object v23

    .line 235
    :goto_a
    move-object/from16 v24, v1

    .line 237
    goto :goto_b

    .line 238
    :cond_a
    const/16 v23, 0x0

    .line 240
    goto :goto_a

    .line 241
    :goto_b
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 244
    move-result-object v1

    .line 245
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 248
    move-result-object v1

    .line 249
    check-cast v1, Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 251
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 254
    move-result v25

    .line 255
    if-nez v25, :cond_b

    .line 257
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 260
    move-result-object v25

    .line 261
    goto :goto_c

    .line 262
    :cond_b
    const/16 v25, 0x0

    .line 264
    :goto_c
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 267
    move-result v26

    .line 268
    if-nez v26, :cond_c

    .line 270
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 273
    move-result-object v26

    .line 274
    :goto_d
    move-object/from16 v27, v1

    .line 276
    goto :goto_e

    .line 277
    :cond_c
    const/16 v26, 0x0

    .line 279
    goto :goto_d

    .line 280
    :goto_e
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 287
    move-result-object v1

    .line 288
    move-object/from16 v28, v1

    .line 290
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 293
    move-result-object v1

    .line 294
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 297
    move-result-object v1

    .line 298
    move-object/from16 v29, v1

    .line 300
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 307
    move-result-object v1

    .line 308
    move-object/from16 v30, v1

    .line 310
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 317
    move-result-object v1

    .line 318
    check-cast v1, Lcom/google/android/libraries/places/api/model/PlusCode;

    .line 320
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 323
    move-result v31

    .line 324
    if-nez v31, :cond_d

    .line 326
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 329
    move-result v31

    .line 330
    invoke-static/range {v31 .. v31}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    move-result-object v31

    .line 334
    :goto_f
    move-object/from16 v32, v1

    .line 336
    goto :goto_10

    .line 337
    :cond_d
    const/16 v31, 0x0

    .line 339
    goto :goto_f

    .line 340
    :goto_10
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 347
    move-result-object v1

    .line 348
    check-cast v1, Lcom/google/android/libraries/places/api/model/zzga;

    .line 350
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 353
    move-result v33

    .line 354
    if-nez v33, :cond_e

    .line 356
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 359
    move-result-object v33

    .line 360
    goto :goto_11

    .line 361
    :cond_e
    const/16 v33, 0x0

    .line 363
    :goto_11
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 366
    move-result v34

    .line 367
    if-nez v34, :cond_f

    .line 369
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 372
    move-result-object v34

    .line 373
    goto :goto_12

    .line 374
    :cond_f
    const/16 v34, 0x0

    .line 376
    :goto_12
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 379
    move-result v35

    .line 380
    if-nez v35, :cond_10

    .line 382
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 385
    move-result-object v35

    .line 386
    goto :goto_13

    .line 387
    :cond_10
    const/16 v35, 0x0

    .line 389
    :goto_13
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 392
    move-result v36

    .line 393
    if-nez v36, :cond_11

    .line 395
    invoke-virtual {v0}, Landroid/os/Parcel;->readDouble()D

    .line 398
    move-result-wide v36

    .line 399
    invoke-static/range {v36 .. v37}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 402
    move-result-object v36

    .line 403
    :goto_14
    move-object/from16 v37, v1

    .line 405
    goto :goto_15

    .line 406
    :cond_11
    const/16 v36, 0x0

    .line 408
    goto :goto_14

    .line 409
    :goto_15
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 412
    move-result-object v1

    .line 413
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 416
    move-result-object v1

    .line 417
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 419
    move-object/from16 v38, v1

    .line 421
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 424
    move-result-object v1

    .line 425
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 428
    move-result-object v1

    .line 429
    move-object/from16 v39, v1

    .line 431
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 434
    move-result-object v1

    .line 435
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 438
    move-result-object v1

    .line 439
    move-object/from16 v40, v1

    .line 441
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 444
    move-result-object v1

    .line 445
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 448
    move-result-object v1

    .line 449
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 451
    move-object/from16 v41, v1

    .line 453
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 456
    move-result-object v1

    .line 457
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 460
    move-result-object v1

    .line 461
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 463
    move-object/from16 v42, v1

    .line 465
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 468
    move-result-object v1

    .line 469
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 472
    move-result-object v1

    .line 473
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 475
    move-object/from16 v43, v1

    .line 477
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 480
    move-result-object v1

    .line 481
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 484
    move-result-object v1

    .line 485
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 487
    move-object/from16 v44, v1

    .line 489
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 492
    move-result-object v1

    .line 493
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 496
    move-result-object v1

    .line 497
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 499
    move-object/from16 v45, v1

    .line 501
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 504
    move-result-object v1

    .line 505
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 508
    move-result-object v1

    .line 509
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 511
    move-object/from16 v46, v1

    .line 513
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 516
    move-result-object v1

    .line 517
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 520
    move-result-object v1

    .line 521
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 523
    move-object/from16 v47, v1

    .line 525
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 528
    move-result-object v1

    .line 529
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 532
    move-result-object v1

    .line 533
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 535
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 538
    move-result v48

    .line 539
    if-nez v48, :cond_12

    .line 541
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 544
    move-result v48

    .line 545
    invoke-static/range {v48 .. v48}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 548
    move-result-object v48

    .line 549
    goto :goto_16

    .line 550
    :cond_12
    const/16 v48, 0x0

    .line 552
    :goto_16
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 555
    move-result v49

    .line 556
    if-nez v49, :cond_13

    .line 558
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 561
    move-result v20

    .line 562
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 565
    move-result-object v20

    .line 566
    :goto_17
    move-object/from16 v49, v1

    .line 568
    goto :goto_18

    .line 569
    :cond_13
    const/16 v20, 0x0

    .line 571
    goto :goto_17

    .line 572
    :goto_18
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 575
    move-result-object v1

    .line 576
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 579
    move-result-object v1

    .line 580
    check-cast v1, Lcom/google/android/gms/maps/model/LatLngBounds;

    .line 582
    move-object/from16 v50, v1

    .line 584
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 587
    move-result-object v1

    .line 588
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 591
    move-result-object v1

    .line 592
    check-cast v1, Landroid/net/Uri;

    .line 594
    move-object/from16 v51, v1

    .line 596
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 599
    move-result-object v1

    .line 600
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 603
    move-result-object v1

    .line 604
    check-cast v1, Landroid/net/Uri;

    .line 606
    move-object/from16 v52, v1

    .line 608
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 611
    move-result-object v1

    .line 612
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 615
    move-result-object v1

    .line 616
    check-cast v1, Lcom/google/android/libraries/places/api/model/AccessibilityOptions;

    .line 618
    move-object/from16 v53, v1

    .line 620
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 623
    move-result-object v1

    .line 624
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 627
    move-result-object v1

    .line 628
    check-cast v1, Lcom/google/android/libraries/places/api/model/ParkingOptions;

    .line 630
    move-object/from16 v54, v1

    .line 632
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 635
    move-result-object v1

    .line 636
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 639
    move-result-object v1

    .line 640
    check-cast v1, Lcom/google/android/libraries/places/api/model/PaymentOptions;

    .line 642
    move-object/from16 v55, v1

    .line 644
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 647
    move-result-object v1

    .line 648
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 651
    move-result-object v1

    .line 652
    check-cast v1, Lcom/google/android/libraries/places/api/model/EVChargeOptions;

    .line 654
    move-object/from16 v56, v1

    .line 656
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 659
    move-result-object v1

    .line 660
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 663
    move-result-object v1

    .line 664
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 666
    move-object/from16 v57, v1

    .line 668
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 671
    move-result-object v1

    .line 672
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 675
    move-result-object v1

    .line 676
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 678
    move-object/from16 v58, v1

    .line 680
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 683
    move-result-object v1

    .line 684
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 687
    move-result-object v1

    .line 688
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 690
    move-object/from16 v59, v1

    .line 692
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 695
    move-result-object v1

    .line 696
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 699
    move-result-object v1

    .line 700
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 702
    move-object/from16 v60, v1

    .line 704
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 707
    move-result-object v1

    .line 708
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 711
    move-result-object v1

    .line 712
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 714
    move-object/from16 v61, v1

    .line 716
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 719
    move-result-object v1

    .line 720
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 723
    move-result-object v1

    .line 724
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 726
    move-object/from16 v62, v1

    .line 728
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 731
    move-result-object v1

    .line 732
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 735
    move-result-object v1

    .line 736
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 738
    move-object/from16 v63, v1

    .line 740
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 743
    move-result-object v1

    .line 744
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 747
    move-result-object v1

    .line 748
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 750
    move-object/from16 v64, v1

    .line 752
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 755
    move-result-object v1

    .line 756
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 759
    move-result-object v1

    .line 760
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 762
    move-object/from16 v65, v1

    .line 764
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 767
    move-result-object v1

    .line 768
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 771
    move-result-object v1

    .line 772
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 774
    move-object/from16 v66, v1

    .line 776
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 779
    move-result-object v1

    .line 780
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 783
    move-result-object v1

    .line 784
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 786
    move-object/from16 v67, v1

    .line 788
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 791
    move-result-object v1

    .line 792
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 795
    move-result-object v1

    .line 796
    move-object/from16 v68, v1

    .line 798
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 801
    move-result-object v1

    .line 802
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 805
    move-result-object v1

    .line 806
    check-cast v1, Lcom/google/android/libraries/places/api/model/FuelOptions;

    .line 808
    move-object/from16 v69, v1

    .line 810
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 813
    move-result-object v1

    .line 814
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 817
    move-result-object v1

    .line 818
    check-cast v1, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 820
    move-object/from16 v70, v1

    .line 822
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 825
    move-result-object v1

    .line 826
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 829
    move-result-object v1

    .line 830
    check-cast v1, Lcom/google/android/libraries/places/api/model/GenerativeSummary;

    .line 832
    move-object/from16 v71, v1

    .line 834
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 837
    move-result-object v1

    .line 838
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 841
    move-result-object v1

    .line 842
    check-cast v1, Lcom/google/android/libraries/places/api/model/EvChargeAmenitySummary;

    .line 844
    move-object/from16 v72, v1

    .line 846
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 849
    move-result-object v1

    .line 850
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 853
    move-result-object v1

    .line 854
    check-cast v1, Lcom/google/android/libraries/places/api/model/NeighborhoodSummary;

    .line 856
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 859
    move-result-object v6

    .line 860
    invoke-virtual {v0, v6}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 863
    move-result-object v0

    .line 864
    check-cast v0, Lcom/google/android/libraries/places/api/model/ReviewSummary;

    .line 866
    move-object/from16 v6, v17

    .line 868
    move-object/from16 v17, v3

    .line 870
    move-object v3, v5

    .line 871
    move-object v5, v8

    .line 872
    move-object v8, v11

    .line 873
    move-object v11, v14

    .line 874
    move-object v14, v6

    .line 875
    move-object v6, v9

    .line 876
    move-object v9, v12

    .line 877
    move-object v12, v15

    .line 878
    move-object/from16 v15, v18

    .line 880
    move-object/from16 v18, v21

    .line 882
    move-object/from16 v21, v27

    .line 884
    move-object/from16 v27, v32

    .line 886
    move-object/from16 v32, v35

    .line 888
    move-object/from16 v35, v39

    .line 890
    move-object/from16 v39, v43

    .line 892
    move-object/from16 v43, v47

    .line 894
    move-object/from16 v47, v50

    .line 896
    move-object/from16 v50, v53

    .line 898
    move-object/from16 v53, v56

    .line 900
    move-object/from16 v56, v59

    .line 902
    move-object/from16 v59, v62

    .line 904
    move-object/from16 v62, v65

    .line 906
    move-object/from16 v65, v68

    .line 908
    move-object/from16 v68, v71

    .line 910
    move-object/from16 v71, v0

    .line 912
    move-object/from16 v0, v24

    .line 914
    move-object/from16 v24, v28

    .line 916
    move-object/from16 v28, v31

    .line 918
    move-object/from16 v31, v34

    .line 920
    move-object/from16 v34, v38

    .line 922
    move-object/from16 v38, v42

    .line 924
    move-object/from16 v42, v46

    .line 926
    move-object/from16 v46, v20

    .line 928
    move-object/from16 v20, v23

    .line 930
    move-object/from16 v23, v26

    .line 932
    move-object/from16 v26, v30

    .line 934
    move-object/from16 v30, v33

    .line 936
    move-object/from16 v33, v36

    .line 938
    move-object/from16 v36, v40

    .line 940
    move-object/from16 v40, v44

    .line 942
    move-object/from16 v44, v49

    .line 944
    move-object/from16 v49, v52

    .line 946
    move-object/from16 v52, v55

    .line 948
    move-object/from16 v55, v58

    .line 950
    move-object/from16 v58, v61

    .line 952
    move-object/from16 v61, v64

    .line 954
    move-object/from16 v64, v67

    .line 956
    move-object/from16 v67, v70

    .line 958
    move-object/from16 v70, v1

    .line 960
    move-object v1, v2

    .line 961
    move-object v2, v4

    .line 962
    move-object v4, v7

    .line 963
    move-object v7, v10

    .line 964
    move-object v10, v13

    .line 965
    move-object/from16 v13, v16

    .line 967
    move-object/from16 v16, v19

    .line 969
    move-object/from16 v19, v22

    .line 971
    move-object/from16 v22, v25

    .line 973
    move-object/from16 v25, v29

    .line 975
    move-object/from16 v29, v37

    .line 977
    move-object/from16 v37, v41

    .line 979
    move-object/from16 v41, v45

    .line 981
    move-object/from16 v45, v48

    .line 983
    move-object/from16 v48, v51

    .line 985
    move-object/from16 v51, v54

    .line 987
    move-object/from16 v54, v57

    .line 989
    move-object/from16 v57, v60

    .line 991
    move-object/from16 v60, v63

    .line 993
    move-object/from16 v63, v66

    .line 995
    move-object/from16 v66, v69

    .line 997
    move-object/from16 v69, v72

    .line 999
    invoke-direct/range {v0 .. v71}, Lcom/google/android/libraries/places/api/model/zzel;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/AddressComponents;Ljava/util/List;Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;Lcom/google/android/libraries/places/api/model/ConsumerAlert;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/OpeningHours;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/OpeningHours;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/google/android/libraries/places/api/model/PlusCode;Ljava/lang/Integer;Lcom/google/android/libraries/places/api/model/zzga;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Ljava/util/List;Ljava/util/List;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/google/android/gms/maps/model/LatLngBounds;Landroid/net/Uri;Landroid/net/Uri;Lcom/google/android/libraries/places/api/model/AccessibilityOptions;Lcom/google/android/libraries/places/api/model/ParkingOptions;Lcom/google/android/libraries/places/api/model/PaymentOptions;Lcom/google/android/libraries/places/api/model/EVChargeOptions;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Ljava/util/List;Lcom/google/android/libraries/places/api/model/FuelOptions;Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;Lcom/google/android/libraries/places/api/model/GenerativeSummary;Lcom/google/android/libraries/places/api/model/EvChargeAmenitySummary;Lcom/google/android/libraries/places/api/model/NeighborhoodSummary;Lcom/google/android/libraries/places/api/model/ReviewSummary;)V

    .line 1002
    return-object v0
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    new-array p1, p1, [Lcom/google/android/libraries/places/api/model/zzel;

    .line 3
    return-object p1
.end method
