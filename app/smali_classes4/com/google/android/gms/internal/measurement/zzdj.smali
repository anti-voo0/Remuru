.class public abstract Lcom/google/android/gms/internal/measurement/zzdj;
.super Lcom/google/android/gms/internal/measurement/zzbx;
.source "com.google.android.gms:play-services-measurement-base@@22.1.0"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/zzdk;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService"

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/measurement/zzbx;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public static asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/internal/measurement/zzdk;
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string v0, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService"

    .line 7
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/zzdk;

    .line 13
    if-eqz v1, :cond_1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/measurement/zzdk;

    .line 17
    return-object v0

    .line 18
    :cond_1
    new-instance v0, Lcom/google/android/gms/internal/measurement/zzdm;

    .line 20
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/zzdm;-><init>(Landroid/os/IBinder;)V

    .line 23
    return-object v0
.end method


# virtual methods
.method protected final zza(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v2, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy"

    .line 3
    const-string v3, "com.google.android.gms.measurement.api.internal.IBundleReceiver"

    .line 5
    const/4 v4, 0x0

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 9
    :pswitch_0
    const/4 v1, 0x0

    .line 10
    return v1

    .line 11
    :pswitch_1
    sget-object v2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 13
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroid/os/Bundle;

    .line 19
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 22
    invoke-interface {p0, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->setDefaultEventParametersWithBackfill(Landroid/os/Bundle;)V

    .line 25
    goto/16 :goto_13

    .line 27
    :pswitch_2
    sget-object v2, Landroid/content/Intent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 29
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroid/content/Intent;

    .line 35
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 38
    invoke-interface {p0, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->setSgtmDebugInfo(Landroid/content/Intent;)V

    .line 41
    goto/16 :goto_13

    .line 43
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 46
    move-result-object v2

    .line 47
    if-nez v2, :cond_0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 53
    move-result-object v3

    .line 54
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 56
    if-eqz v4, :cond_1

    .line 58
    move-object v4, v3

    .line 59
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 64
    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 67
    :goto_0
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 70
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getSessionId(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 73
    goto/16 :goto_13

    .line 75
    :pswitch_4
    sget-object v2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 77
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Landroid/os/Bundle;

    .line 83
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 86
    move-result-wide v3

    .line 87
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 90
    invoke-interface {p0, v2, v3, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->setConsentThirdParty(Landroid/os/Bundle;J)V

    .line 93
    goto/16 :goto_13

    .line 95
    :pswitch_5
    sget-object v2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 97
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Landroid/os/Bundle;

    .line 103
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 106
    move-result-wide v3

    .line 107
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 110
    invoke-interface {p0, v2, v3, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->setConsent(Landroid/os/Bundle;J)V

    .line 113
    goto/16 :goto_13

    .line 115
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 118
    move-result-wide v2

    .line 119
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 122
    invoke-interface {p0, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->clearMeasurementEnabled(J)V

    .line 125
    goto/16 :goto_13

    .line 127
    :pswitch_7
    sget-object v2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 129
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Landroid/os/Bundle;

    .line 135
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 138
    invoke-interface {p0, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->setDefaultEventParameters(Landroid/os/Bundle;)V

    .line 141
    goto/16 :goto_13

    .line 143
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 146
    move-result-object v2

    .line 147
    if-nez v2, :cond_2

    .line 149
    goto :goto_1

    .line 150
    :cond_2
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 153
    move-result-object v3

    .line 154
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 156
    if-eqz v4, :cond_3

    .line 158
    move-object v4, v3

    .line 159
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 161
    goto :goto_1

    .line 162
    :cond_3
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 164
    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 167
    :goto_1
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 170
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->isDataCollectionEnabled(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 173
    goto/16 :goto_13

    .line 175
    :pswitch_9
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzc(Landroid/os/Parcel;)Z

    .line 178
    move-result v2

    .line 179
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 182
    invoke-interface {p0, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->setDataCollectionEnabled(Z)V

    .line 185
    goto/16 :goto_13

    .line 187
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 190
    move-result-object v2

    .line 191
    if-nez v2, :cond_4

    .line 193
    goto :goto_2

    .line 194
    :cond_4
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 197
    move-result-object v3

    .line 198
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 200
    if-eqz v4, :cond_5

    .line 202
    move-object v4, v3

    .line 203
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 205
    goto :goto_2

    .line 206
    :cond_5
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 208
    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 211
    :goto_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 214
    move-result v2

    .line 215
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 218
    invoke-interface {p0, v4, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->getTestFlag(Lcom/google/android/gms/internal/measurement/zzdl;I)V

    .line 221
    goto/16 :goto_13

    .line 223
    :pswitch_b
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;)Ljava/util/HashMap;

    .line 226
    move-result-object v2

    .line 227
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 230
    invoke-interface {p0, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->initForTests(Ljava/util/Map;)V

    .line 233
    goto/16 :goto_13

    .line 235
    :pswitch_c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 238
    move-result-object v3

    .line 239
    if-nez v3, :cond_6

    .line 241
    goto :goto_3

    .line 242
    :cond_6
    invoke-interface {v3, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 245
    move-result-object v2

    .line 246
    instance-of v4, v2, Lcom/google/android/gms/internal/measurement/zzdq;

    .line 248
    if-eqz v4, :cond_7

    .line 250
    move-object v4, v2

    .line 251
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdq;

    .line 253
    goto :goto_3

    .line 254
    :cond_7
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzds;

    .line 256
    invoke-direct {v4, v3}, Lcom/google/android/gms/internal/measurement/zzds;-><init>(Landroid/os/IBinder;)V

    .line 259
    :goto_3
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 262
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->unregisterOnMeasurementEventListener(Lcom/google/android/gms/internal/measurement/zzdq;)V

    .line 265
    goto/16 :goto_13

    .line 267
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 270
    move-result-object v3

    .line 271
    if-nez v3, :cond_8

    .line 273
    goto :goto_4

    .line 274
    :cond_8
    invoke-interface {v3, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 277
    move-result-object v2

    .line 278
    instance-of v4, v2, Lcom/google/android/gms/internal/measurement/zzdq;

    .line 280
    if-eqz v4, :cond_9

    .line 282
    move-object v4, v2

    .line 283
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdq;

    .line 285
    goto :goto_4

    .line 286
    :cond_9
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzds;

    .line 288
    invoke-direct {v4, v3}, Lcom/google/android/gms/internal/measurement/zzds;-><init>(Landroid/os/IBinder;)V

    .line 291
    :goto_4
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 294
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->registerOnMeasurementEventListener(Lcom/google/android/gms/internal/measurement/zzdq;)V

    .line 297
    goto/16 :goto_13

    .line 299
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 302
    move-result-object v3

    .line 303
    if-nez v3, :cond_a

    .line 305
    goto :goto_5

    .line 306
    :cond_a
    invoke-interface {v3, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 309
    move-result-object v2

    .line 310
    instance-of v4, v2, Lcom/google/android/gms/internal/measurement/zzdq;

    .line 312
    if-eqz v4, :cond_b

    .line 314
    move-object v4, v2

    .line 315
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdq;

    .line 317
    goto :goto_5

    .line 318
    :cond_b
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzds;

    .line 320
    invoke-direct {v4, v3}, Lcom/google/android/gms/internal/measurement/zzds;-><init>(Landroid/os/IBinder;)V

    .line 323
    :goto_5
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 326
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->setEventInterceptor(Lcom/google/android/gms/internal/measurement/zzdq;)V

    .line 329
    goto/16 :goto_13

    .line 331
    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 334
    move-result v1

    .line 335
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 338
    move-result-object v2

    .line 339
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 342
    move-result-object v3

    .line 343
    invoke-static {v3}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 346
    move-result-object v3

    .line 347
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 350
    move-result-object v4

    .line 351
    invoke-static {v4}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 354
    move-result-object v4

    .line 355
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 358
    move-result-object v6

    .line 359
    invoke-static {v6}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 362
    move-result-object v6

    .line 363
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 366
    move-object v0, p0

    .line 367
    move-object v5, v6

    .line 368
    invoke-interface/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/zzdk;->logHealthData(ILjava/lang/String;Lcom/google/android/gms/dynamic/IObjectWrapper;Lcom/google/android/gms/dynamic/IObjectWrapper;Lcom/google/android/gms/dynamic/IObjectWrapper;)V

    .line 371
    goto/16 :goto_13

    .line 373
    :pswitch_10
    sget-object v1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 375
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 378
    move-result-object v1

    .line 379
    check-cast v1, Landroid/os/Bundle;

    .line 381
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 384
    move-result-object v2

    .line 385
    if-nez v2, :cond_c

    .line 387
    goto :goto_6

    .line 388
    :cond_c
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 391
    move-result-object v3

    .line 392
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 394
    if-eqz v4, :cond_d

    .line 396
    move-object v4, v3

    .line 397
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 399
    goto :goto_6

    .line 400
    :cond_d
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 402
    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 405
    :goto_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 408
    move-result-wide v2

    .line 409
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 412
    invoke-interface {p0, v1, v4, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->performAction(Landroid/os/Bundle;Lcom/google/android/gms/internal/measurement/zzdl;J)V

    .line 415
    goto/16 :goto_13

    .line 417
    :pswitch_11
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 420
    move-result-object v1

    .line 421
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 424
    move-result-object v1

    .line 425
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 428
    move-result-object v2

    .line 429
    if-nez v2, :cond_e

    .line 431
    goto :goto_7

    .line 432
    :cond_e
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 435
    move-result-object v3

    .line 436
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 438
    if-eqz v4, :cond_f

    .line 440
    move-object v4, v3

    .line 441
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 443
    goto :goto_7

    .line 444
    :cond_f
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 446
    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 449
    :goto_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 452
    move-result-wide v2

    .line 453
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 456
    invoke-interface {p0, v1, v4, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivitySaveInstanceState(Lcom/google/android/gms/dynamic/IObjectWrapper;Lcom/google/android/gms/internal/measurement/zzdl;J)V

    .line 459
    goto/16 :goto_13

    .line 461
    :pswitch_12
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 464
    move-result-object v1

    .line 465
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 468
    move-result-object v1

    .line 469
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 472
    move-result-wide v2

    .line 473
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 476
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivityResumed(Lcom/google/android/gms/dynamic/IObjectWrapper;J)V

    .line 479
    goto/16 :goto_13

    .line 481
    :pswitch_13
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 484
    move-result-object v1

    .line 485
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 488
    move-result-object v1

    .line 489
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 492
    move-result-wide v2

    .line 493
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 496
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivityPaused(Lcom/google/android/gms/dynamic/IObjectWrapper;J)V

    .line 499
    goto/16 :goto_13

    .line 501
    :pswitch_14
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 504
    move-result-object v1

    .line 505
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 508
    move-result-object v1

    .line 509
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 512
    move-result-wide v2

    .line 513
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 516
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivityDestroyed(Lcom/google/android/gms/dynamic/IObjectWrapper;J)V

    .line 519
    goto/16 :goto_13

    .line 521
    :pswitch_15
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 524
    move-result-object v1

    .line 525
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 528
    move-result-object v1

    .line 529
    sget-object v2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 531
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 534
    move-result-object v2

    .line 535
    check-cast v2, Landroid/os/Bundle;

    .line 537
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 540
    move-result-wide v3

    .line 541
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 544
    invoke-interface {p0, v1, v2, v3, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivityCreated(Lcom/google/android/gms/dynamic/IObjectWrapper;Landroid/os/Bundle;J)V

    .line 547
    goto/16 :goto_13

    .line 549
    :pswitch_16
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 552
    move-result-object v1

    .line 553
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 556
    move-result-object v1

    .line 557
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 560
    move-result-wide v2

    .line 561
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 564
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivityStopped(Lcom/google/android/gms/dynamic/IObjectWrapper;J)V

    .line 567
    goto/16 :goto_13

    .line 569
    :pswitch_17
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 572
    move-result-object v1

    .line 573
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 576
    move-result-object v1

    .line 577
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 580
    move-result-wide v2

    .line 581
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 584
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->onActivityStarted(Lcom/google/android/gms/dynamic/IObjectWrapper;J)V

    .line 587
    goto/16 :goto_13

    .line 589
    :pswitch_18
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 592
    move-result-object v1

    .line 593
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 596
    move-result-wide v2

    .line 597
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 600
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->endAdUnitExposure(Ljava/lang/String;J)V

    .line 603
    goto/16 :goto_13

    .line 605
    :pswitch_19
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 608
    move-result-object v1

    .line 609
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 612
    move-result-wide v2

    .line 613
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 616
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->beginAdUnitExposure(Ljava/lang/String;J)V

    .line 619
    goto/16 :goto_13

    .line 621
    :pswitch_1a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 624
    move-result-object v1

    .line 625
    if-nez v1, :cond_10

    .line 627
    goto :goto_8

    .line 628
    :cond_10
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 631
    move-result-object v2

    .line 632
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 634
    if-eqz v3, :cond_11

    .line 636
    move-object v4, v2

    .line 637
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 639
    goto :goto_8

    .line 640
    :cond_11
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 642
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 645
    :goto_8
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 648
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->generateEventId(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 651
    goto/16 :goto_13

    .line 653
    :pswitch_1b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 656
    move-result-object v1

    .line 657
    if-nez v1, :cond_12

    .line 659
    goto :goto_9

    .line 660
    :cond_12
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 663
    move-result-object v2

    .line 664
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 666
    if-eqz v3, :cond_13

    .line 668
    move-object v4, v2

    .line 669
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 671
    goto :goto_9

    .line 672
    :cond_13
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 674
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 677
    :goto_9
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 680
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getGmpAppId(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 683
    goto/16 :goto_13

    .line 685
    :pswitch_1c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 688
    move-result-object v1

    .line 689
    if-nez v1, :cond_14

    .line 691
    goto :goto_a

    .line 692
    :cond_14
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 695
    move-result-object v2

    .line 696
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 698
    if-eqz v3, :cond_15

    .line 700
    move-object v4, v2

    .line 701
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 703
    goto :goto_a

    .line 704
    :cond_15
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 706
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 709
    :goto_a
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 712
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getAppInstanceId(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 715
    goto/16 :goto_13

    .line 717
    :pswitch_1d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 720
    move-result-object v1

    .line 721
    if-nez v1, :cond_16

    .line 723
    goto :goto_b

    .line 724
    :cond_16
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 727
    move-result-object v2

    .line 728
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 730
    if-eqz v3, :cond_17

    .line 732
    move-object v4, v2

    .line 733
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 735
    goto :goto_b

    .line 736
    :cond_17
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 738
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 741
    :goto_b
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 744
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getCachedAppInstanceId(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 747
    goto/16 :goto_13

    .line 749
    :pswitch_1e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 752
    move-result-object v1

    .line 753
    if-nez v1, :cond_18

    .line 755
    goto :goto_c

    .line 756
    :cond_18
    const-string v2, "com.google.android.gms.measurement.api.internal.IStringProvider"

    .line 758
    invoke-interface {v1, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 761
    move-result-object v2

    .line 762
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdr;

    .line 764
    if-eqz v3, :cond_19

    .line 766
    move-object v4, v2

    .line 767
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdr;

    .line 769
    goto :goto_c

    .line 770
    :cond_19
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdu;

    .line 772
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdu;-><init>(Landroid/os/IBinder;)V

    .line 775
    :goto_c
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 778
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->setInstanceIdProvider(Lcom/google/android/gms/internal/measurement/zzdr;)V

    .line 781
    goto/16 :goto_13

    .line 783
    :pswitch_1f
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 786
    move-result-object v1

    .line 787
    if-nez v1, :cond_1a

    .line 789
    goto :goto_d

    .line 790
    :cond_1a
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 793
    move-result-object v2

    .line 794
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 796
    if-eqz v3, :cond_1b

    .line 798
    move-object v4, v2

    .line 799
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 801
    goto :goto_d

    .line 802
    :cond_1b
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 804
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 807
    :goto_d
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 810
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getCurrentScreenClass(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 813
    goto/16 :goto_13

    .line 815
    :pswitch_20
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 818
    move-result-object v1

    .line 819
    if-nez v1, :cond_1c

    .line 821
    goto :goto_e

    .line 822
    :cond_1c
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 825
    move-result-object v2

    .line 826
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 828
    if-eqz v3, :cond_1d

    .line 830
    move-object v4, v2

    .line 831
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 833
    goto :goto_e

    .line 834
    :cond_1d
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 836
    invoke-direct {v4, v1}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 839
    :goto_e
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 842
    invoke-interface {p0, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getCurrentScreenName(Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 845
    goto/16 :goto_13

    .line 847
    :pswitch_21
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 850
    move-result-object v1

    .line 851
    invoke-static {v1}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 854
    move-result-object v1

    .line 855
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 858
    move-result-object v2

    .line 859
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 862
    move-result-object v3

    .line 863
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 866
    move-result-wide v4

    .line 867
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 870
    move-object v0, p0

    .line 871
    invoke-interface/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/zzdk;->setCurrentScreen(Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;Ljava/lang/String;J)V

    .line 874
    goto/16 :goto_13

    .line 876
    :pswitch_22
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 879
    move-result-wide v1

    .line 880
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 883
    invoke-interface {p0, v1, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->setSessionTimeoutDuration(J)V

    .line 886
    goto/16 :goto_13

    .line 888
    :pswitch_23
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 891
    move-result-wide v1

    .line 892
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 895
    invoke-interface {p0, v1, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->setMinimumSessionDuration(J)V

    .line 898
    goto/16 :goto_13

    .line 900
    :pswitch_24
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 903
    move-result-wide v1

    .line 904
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 907
    invoke-interface {p0, v1, v2}, Lcom/google/android/gms/internal/measurement/zzdk;->resetAnalyticsData(J)V

    .line 910
    goto/16 :goto_13

    .line 912
    :pswitch_25
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzc(Landroid/os/Parcel;)Z

    .line 915
    move-result v1

    .line 916
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 919
    move-result-wide v2

    .line 920
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 923
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->setMeasurementEnabled(ZJ)V

    .line 926
    goto/16 :goto_13

    .line 928
    :pswitch_26
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 931
    move-result-object v1

    .line 932
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 935
    move-result-object v2

    .line 936
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 939
    move-result-object v5

    .line 940
    if-nez v5, :cond_1e

    .line 942
    goto :goto_f

    .line 943
    :cond_1e
    invoke-interface {v5, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 946
    move-result-object v3

    .line 947
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 949
    if-eqz v4, :cond_1f

    .line 951
    move-object v4, v3

    .line 952
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 954
    goto :goto_f

    .line 955
    :cond_1f
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 957
    invoke-direct {v4, v5}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 960
    :goto_f
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 963
    invoke-interface {p0, v1, v2, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getConditionalUserProperties(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 966
    goto/16 :goto_13

    .line 968
    :pswitch_27
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 971
    move-result-object v1

    .line 972
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 975
    move-result-object v2

    .line 976
    sget-object v3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 978
    invoke-static {p2, v3}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 981
    move-result-object v3

    .line 982
    check-cast v3, Landroid/os/Bundle;

    .line 984
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 987
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->clearConditionalUserProperty(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 990
    goto/16 :goto_13

    .line 992
    :pswitch_28
    sget-object v1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 994
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 997
    move-result-object v1

    .line 998
    check-cast v1, Landroid/os/Bundle;

    .line 1000
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1003
    move-result-wide v2

    .line 1004
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1007
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->setConditionalUserProperty(Landroid/os/Bundle;J)V

    .line 1010
    goto/16 :goto_13

    .line 1012
    :pswitch_29
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1015
    move-result-object v1

    .line 1016
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1019
    move-result-wide v2

    .line 1020
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1023
    invoke-interface {p0, v1, v2, v3}, Lcom/google/android/gms/internal/measurement/zzdk;->setUserId(Ljava/lang/String;J)V

    .line 1026
    goto/16 :goto_13

    .line 1028
    :pswitch_2a
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1031
    move-result-object v1

    .line 1032
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1035
    move-result-object v2

    .line 1036
    if-nez v2, :cond_20

    .line 1038
    goto :goto_10

    .line 1039
    :cond_20
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 1042
    move-result-object v3

    .line 1043
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 1045
    if-eqz v4, :cond_21

    .line 1047
    move-object v4, v3

    .line 1048
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 1050
    goto :goto_10

    .line 1051
    :cond_21
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 1053
    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 1056
    :goto_10
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1059
    invoke-interface {p0, v1, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getMaxUserProperties(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/zzdl;)V

    .line 1062
    goto/16 :goto_13

    .line 1064
    :pswitch_2b
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1067
    move-result-object v1

    .line 1068
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1071
    move-result-object v2

    .line 1072
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzc(Landroid/os/Parcel;)Z

    .line 1075
    move-result v5

    .line 1076
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1079
    move-result-object v7

    .line 1080
    if-nez v7, :cond_22

    .line 1082
    goto :goto_11

    .line 1083
    :cond_22
    invoke-interface {v7, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 1086
    move-result-object v3

    .line 1087
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 1089
    if-eqz v4, :cond_23

    .line 1091
    move-object v4, v3

    .line 1092
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 1094
    goto :goto_11

    .line 1095
    :cond_23
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 1097
    invoke-direct {v4, v7}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 1100
    :goto_11
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1103
    invoke-interface {p0, v1, v2, v5, v4}, Lcom/google/android/gms/internal/measurement/zzdk;->getUserProperties(Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/gms/internal/measurement/zzdl;)V

    .line 1106
    goto/16 :goto_13

    .line 1108
    :pswitch_2c
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1111
    move-result-object v1

    .line 1112
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1115
    move-result-object v2

    .line 1116
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1119
    move-result-object v3

    .line 1120
    invoke-static {v3}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 1123
    move-result-object v3

    .line 1124
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzc(Landroid/os/Parcel;)Z

    .line 1127
    move-result v4

    .line 1128
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1131
    move-result-wide v5

    .line 1132
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1135
    move-object v0, p0

    .line 1136
    invoke-interface/range {v0 .. v6}, Lcom/google/android/gms/internal/measurement/zzdk;->setUserProperty(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/dynamic/IObjectWrapper;ZJ)V

    .line 1139
    goto/16 :goto_13

    .line 1141
    :pswitch_2d
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1144
    move-result-object v1

    .line 1145
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1148
    move-result-object v2

    .line 1149
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1151
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1154
    move-result-object v0

    .line 1155
    check-cast v0, Landroid/os/Bundle;

    .line 1157
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1160
    move-result-object v5

    .line 1161
    if-nez v5, :cond_24

    .line 1163
    goto :goto_12

    .line 1164
    :cond_24
    invoke-interface {v5, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 1167
    move-result-object v3

    .line 1168
    instance-of v4, v3, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 1170
    if-eqz v4, :cond_25

    .line 1172
    move-object v4, v3

    .line 1173
    check-cast v4, Lcom/google/android/gms/internal/measurement/zzdl;

    .line 1175
    goto :goto_12

    .line 1176
    :cond_25
    new-instance v4, Lcom/google/android/gms/internal/measurement/zzdn;

    .line 1178
    invoke-direct {v4, v5}, Lcom/google/android/gms/internal/measurement/zzdn;-><init>(Landroid/os/IBinder;)V

    .line 1181
    :goto_12
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1184
    move-result-wide v5

    .line 1185
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1188
    move-object v3, v0

    .line 1189
    move-object v0, p0

    .line 1190
    invoke-interface/range {v0 .. v6}, Lcom/google/android/gms/internal/measurement/zzdk;->logEventAndBundle(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/measurement/zzdl;J)V

    .line 1193
    goto :goto_13

    .line 1194
    :pswitch_2e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1197
    move-result-object v1

    .line 1198
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1201
    move-result-object v2

    .line 1202
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1204
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1207
    move-result-object v0

    .line 1208
    move-object v3, v0

    .line 1209
    check-cast v3, Landroid/os/Bundle;

    .line 1211
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzc(Landroid/os/Parcel;)Z

    .line 1214
    move-result v4

    .line 1215
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzc(Landroid/os/Parcel;)Z

    .line 1218
    move-result v5

    .line 1219
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1222
    move-result-wide v6

    .line 1223
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1226
    move-object v0, p0

    .line 1227
    invoke-interface/range {v0 .. v7}, Lcom/google/android/gms/internal/measurement/zzdk;->logEvent(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V

    .line 1230
    goto :goto_13

    .line 1231
    :pswitch_2f
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1234
    move-result-object v2

    .line 1235
    invoke-static {v2}, Lcom/google/android/gms/dynamic/IObjectWrapper$Stub;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    .line 1238
    move-result-object v2

    .line 1239
    sget-object v3, Lcom/google/android/gms/internal/measurement/zzdt;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1241
    invoke-static {p2, v3}, Lcom/google/android/gms/internal/measurement/zzbw;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1244
    move-result-object v3

    .line 1245
    check-cast v3, Lcom/google/android/gms/internal/measurement/zzdt;

    .line 1247
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1250
    move-result-wide v4

    .line 1251
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/zzbw;->zzb(Landroid/os/Parcel;)V

    .line 1254
    invoke-interface {p0, v2, v3, v4, v5}, Lcom/google/android/gms/internal/measurement/zzdk;->initialize(Lcom/google/android/gms/dynamic/IObjectWrapper;Lcom/google/android/gms/internal/measurement/zzdt;J)V

    .line 1257
    :goto_13
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 1260
    const/4 v0, 0x1

    .line 1261
    return v0

    .line 6
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
