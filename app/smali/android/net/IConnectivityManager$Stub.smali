.class public abstract Landroid/net/IConnectivityManager$Stub;
.super Landroid/os/Binder;
.source "IConnectivityManager.java"

# interfaces
.implements Landroid/net/IConnectivityManager;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroid/net/IConnectivityManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Stub"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroid/net/IConnectivityManager$Stub$Proxy;
    }
.end annotation


# static fields
.field public static final DESCRIPTOR:Ljava/lang/String;

.field static final TRANSACTION_getLastTetherError:I = 0xf

.field static final TRANSACTION_getMobileDataEnabled:I = 0xa

.field static final TRANSACTION_getNetworkPreference:I = 0x2

.field static final TRANSACTION_getTetherableBluetoothRegexs:I = 0x17

.field static final TRANSACTION_getTetherableIfaces:I = 0x11

.field static final TRANSACTION_getTetherableUsbRegexs:I = 0x15

.field static final TRANSACTION_getTetherableWifiRegexs:I = 0x16

.field static final TRANSACTION_getTetheredIfacePairs:I = 0x13

.field static final TRANSACTION_getTetheredIfaces:I = 0x12

.field static final TRANSACTION_getTetheringErroredIfaces:I = 0x14

.field static final TRANSACTION_isNetworkSupported:I = 0x3

.field static final TRANSACTION_isTetheringSupported:I = 0x10

.field static final TRANSACTION_prepareVpn:I = 0x1d

.field static final TRANSACTION_protectVpn:I = 0x1c

.field static final TRANSACTION_reportInetCondition:I = 0x1a

.field static final TRANSACTION_requestNetworkTransitionWakelock:I = 0x19

.field static final TRANSACTION_requestRouteToHost:I = 0x8

.field static final TRANSACTION_requestRouteToHostAddress:I = 0x9

.field static final TRANSACTION_setDataDependency:I = 0x1b

.field static final TRANSACTION_setMobileDataEnabled:I = 0xb

.field static final TRANSACTION_setNetworkPreference:I = 0x1

.field static final TRANSACTION_setPolicyDataEnable:I = 0xc

.field static final TRANSACTION_setRadio:I = 0x5

.field static final TRANSACTION_setRadios:I = 0x4

.field static final TRANSACTION_setUsbTethering:I = 0x18

.field static final TRANSACTION_startUsingNetworkFeature:I = 0x6

.field static final TRANSACTION_stopUsingNetworkFeature:I = 0x7

.field static final TRANSACTION_tether:I = 0xd

.field static final TRANSACTION_untether:I = 0xe


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "android.net.IConnectivityManager"

    sput-object v0, Landroid/net/IConnectivityManager$Stub;->DESCRIPTOR:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    const-string v0, "android.net.IConnectivityManager"

    .line 6
    invoke-virtual {p0, p0, v0}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 9
    return-void
.end method

.method public static asInterface(Landroid/os/IBinder;)Landroid/net/IConnectivityManager;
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
    const-string v0, "android.net.IConnectivityManager"

    .line 7
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    instance-of v1, v0, Landroid/net/IConnectivityManager;

    .line 15
    if-eqz v1, :cond_1

    .line 17
    check-cast v0, Landroid/net/IConnectivityManager;

    .line 19
    return-object v0

    .line 20
    :cond_1
    new-instance v0, Landroid/net/IConnectivityManager$Stub$Proxy;

    .line 22
    invoke-direct {v0, p0}, Landroid/net/IConnectivityManager$Stub$Proxy;-><init>(Landroid/os/IBinder;)V

    .line 25
    return-object v0
.end method


# virtual methods
.method public asBinder()Landroid/os/IBinder;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "android.net.IConnectivityManager"

    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt p1, v1, :cond_0

    .line 6
    const v2, 0xffffff

    .line 9
    if-gt p1, v2, :cond_0

    .line 11
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    .line 14
    :cond_0
    const v2, 0x5f4e5446

    .line 17
    if-ne p1, v2, :cond_1

    .line 19
    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 22
    return v1

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    packed-switch p1, :pswitch_data_0

    .line 27
    invoke-super {p0, p1, p2, p3, p4}, Landroid/os/Binder;->onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p0, p1, p2}, Landroid/net/IConnectivityManager;->prepareVpn(Ljava/lang/String;Ljava/lang/String;)Z

    .line 43
    move-result p1

    .line 44
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 47
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 50
    goto/16 :goto_0

    .line 52
    :pswitch_1
    sget-object p1, Landroid/os/ParcelFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 54
    invoke-static {p2, p1}, Landroid/net/IConnectivityManager$_Parcel;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Landroid/os/ParcelFileDescriptor;

    .line 60
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->protectVpn(Landroid/os/ParcelFileDescriptor;)Z

    .line 63
    move-result p1

    .line 64
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 67
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 70
    goto/16 :goto_0

    .line 72
    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 75
    move-result p1

    .line 76
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_2

    .line 82
    move v0, v1

    .line 83
    :cond_2
    invoke-interface {p0, p1, v0}, Landroid/net/IConnectivityManager;->setDataDependency(IZ)V

    .line 86
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 89
    goto/16 :goto_0

    .line 91
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 94
    move-result p1

    .line 95
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 98
    move-result p2

    .line 99
    invoke-interface {p0, p1, p2}, Landroid/net/IConnectivityManager;->reportInetCondition(II)V

    .line 102
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 105
    goto/16 :goto_0

    .line 107
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 110
    move-result-object p1

    .line 111
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->requestNetworkTransitionWakelock(Ljava/lang/String;)V

    .line 114
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 117
    goto/16 :goto_0

    .line 119
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_3

    .line 125
    move v0, v1

    .line 126
    :cond_3
    invoke-interface {p0, v0}, Landroid/net/IConnectivityManager;->setUsbTethering(Z)I

    .line 129
    move-result p1

    .line 130
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 133
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 136
    goto/16 :goto_0

    .line 138
    :pswitch_6
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetherableBluetoothRegexs()[Ljava/lang/String;

    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 145
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 148
    goto/16 :goto_0

    .line 150
    :pswitch_7
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetherableWifiRegexs()[Ljava/lang/String;

    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 157
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 160
    goto/16 :goto_0

    .line 162
    :pswitch_8
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetherableUsbRegexs()[Ljava/lang/String;

    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 169
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 172
    goto/16 :goto_0

    .line 174
    :pswitch_9
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetheringErroredIfaces()[Ljava/lang/String;

    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 181
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 184
    goto/16 :goto_0

    .line 186
    :pswitch_a
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetheredIfacePairs()[Ljava/lang/String;

    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 193
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 196
    goto/16 :goto_0

    .line 198
    :pswitch_b
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetheredIfaces()[Ljava/lang/String;

    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 205
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 208
    goto/16 :goto_0

    .line 210
    :pswitch_c
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getTetherableIfaces()[Ljava/lang/String;

    .line 213
    move-result-object p1

    .line 214
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 217
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 220
    goto/16 :goto_0

    .line 222
    :pswitch_d
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->isTetheringSupported()Z

    .line 225
    move-result p1

    .line 226
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 229
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 232
    goto/16 :goto_0

    .line 234
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 237
    move-result-object p1

    .line 238
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->getLastTetherError(Ljava/lang/String;)I

    .line 241
    move-result p1

    .line 242
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 245
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 248
    goto/16 :goto_0

    .line 250
    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 253
    move-result-object p1

    .line 254
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->untether(Ljava/lang/String;)I

    .line 257
    move-result p1

    .line 258
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 261
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 264
    goto/16 :goto_0

    .line 266
    :pswitch_10
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 269
    move-result-object p1

    .line 270
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->tether(Ljava/lang/String;)I

    .line 273
    move-result p1

    .line 274
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 277
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 280
    goto/16 :goto_0

    .line 282
    :pswitch_11
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 285
    move-result p1

    .line 286
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 289
    move-result p2

    .line 290
    if-eqz p2, :cond_4

    .line 292
    move v0, v1

    .line 293
    :cond_4
    invoke-interface {p0, p1, v0}, Landroid/net/IConnectivityManager;->setPolicyDataEnable(IZ)V

    .line 296
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 299
    goto/16 :goto_0

    .line 301
    :pswitch_12
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 304
    move-result p1

    .line 305
    if-eqz p1, :cond_5

    .line 307
    move v0, v1

    .line 308
    :cond_5
    invoke-interface {p0, v0}, Landroid/net/IConnectivityManager;->setMobileDataEnabled(Z)V

    .line 311
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 314
    goto/16 :goto_0

    .line 316
    :pswitch_13
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getMobileDataEnabled()Z

    .line 319
    move-result p1

    .line 320
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 323
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 326
    goto/16 :goto_0

    .line 328
    :pswitch_14
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 331
    move-result p1

    .line 332
    invoke-virtual {p2}, Landroid/os/Parcel;->createByteArray()[B

    .line 335
    move-result-object p2

    .line 336
    invoke-interface {p0, p1, p2}, Landroid/net/IConnectivityManager;->requestRouteToHostAddress(I[B)Z

    .line 339
    move-result p1

    .line 340
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 343
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 346
    goto/16 :goto_0

    .line 348
    :pswitch_15
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 351
    move-result p1

    .line 352
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 355
    move-result p2

    .line 356
    invoke-interface {p0, p1, p2}, Landroid/net/IConnectivityManager;->requestRouteToHost(II)Z

    .line 359
    move-result p1

    .line 360
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 363
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 366
    goto/16 :goto_0

    .line 368
    :pswitch_16
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 371
    move-result p1

    .line 372
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 375
    move-result-object p2

    .line 376
    invoke-interface {p0, p1, p2}, Landroid/net/IConnectivityManager;->stopUsingNetworkFeature(ILjava/lang/String;)I

    .line 379
    move-result p1

    .line 380
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 383
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 386
    goto :goto_0

    .line 387
    :pswitch_17
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 390
    move-result p1

    .line 391
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 394
    move-result-object p4

    .line 395
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 398
    move-result-object p2

    .line 399
    invoke-interface {p0, p1, p4, p2}, Landroid/net/IConnectivityManager;->startUsingNetworkFeature(ILjava/lang/String;Landroid/os/IBinder;)I

    .line 402
    move-result p1

    .line 403
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 406
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 409
    goto :goto_0

    .line 410
    :pswitch_18
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 413
    move-result p1

    .line 414
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 417
    move-result p2

    .line 418
    if-eqz p2, :cond_6

    .line 420
    move v0, v1

    .line 421
    :cond_6
    invoke-interface {p0, p1, v0}, Landroid/net/IConnectivityManager;->setRadio(IZ)Z

    .line 424
    move-result p1

    .line 425
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 428
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 431
    goto :goto_0

    .line 432
    :pswitch_19
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 435
    move-result p1

    .line 436
    if-eqz p1, :cond_7

    .line 438
    move v0, v1

    .line 439
    :cond_7
    invoke-interface {p0, v0}, Landroid/net/IConnectivityManager;->setRadios(Z)Z

    .line 442
    move-result p1

    .line 443
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 446
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 449
    goto :goto_0

    .line 450
    :pswitch_1a
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 453
    move-result p1

    .line 454
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->isNetworkSupported(I)Z

    .line 457
    move-result p1

    .line 458
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 461
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 464
    goto :goto_0

    .line 465
    :pswitch_1b
    invoke-interface {p0}, Landroid/net/IConnectivityManager;->getNetworkPreference()I

    .line 468
    move-result p1

    .line 469
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 472
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 475
    goto :goto_0

    .line 476
    :pswitch_1c
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 479
    move-result p1

    .line 480
    invoke-interface {p0, p1}, Landroid/net/IConnectivityManager;->setNetworkPreference(I)V

    .line 483
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 486
    :goto_0
    return v1

    .line 24
    :pswitch_data_0
    .packed-switch 0x1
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
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
