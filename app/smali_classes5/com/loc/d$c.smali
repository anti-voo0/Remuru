.class public final Lcom/loc/d$c;
.super Landroid/os/Handler;
.source "AmapLocationManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field final synthetic a:Lcom/loc/d;


# direct methods
.method public constructor <init>(Lcom/loc/d;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/loc/d;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 2
    iput-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 5
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 7
    iget-boolean v2, v1, Lcom/loc/d;->r:Z

    .line 9
    if-eqz v2, :cond_0

    .line 11
    goto/16 :goto_4

    .line 13
    :cond_0
    iget v2, p1, Landroid/os/Message;->what:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eq v2, v3, :cond_6

    .line 18
    const/4 v3, 0x2

    .line 19
    const/16 v4, 0xd

    .line 21
    if-eq v2, v3, :cond_4

    .line 23
    const/16 v3, 0x11

    .line 25
    if-eq v2, v3, :cond_3

    .line 27
    const/16 v3, 0x12

    .line 29
    if-eq v2, v3, :cond_2

    .line 31
    const-string v5, "optBundle"

    .line 33
    packed-switch v2, :pswitch_data_0

    .line 36
    packed-switch v2, :pswitch_data_1

    .line 39
    packed-switch v2, :pswitch_data_2

    .line 42
    goto/16 :goto_4

    .line 44
    :pswitch_0
    :try_start_1
    const-string v0, "handleMessage RESULT_COARSE_GEO_SUCCESS"

    .line 46
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 49
    move-result-object p1

    .line 50
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 52
    invoke-static {v1}, Lcom/loc/d;->c(Lcom/loc/d;)Lcom/loc/g;

    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_5

    .line 58
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 60
    invoke-static {v1}, Lcom/loc/d;->c(Lcom/loc/d;)Lcom/loc/g;

    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1, p1}, Lcom/loc/g;->a(Landroid/os/Bundle;)V

    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto/16 :goto_5

    .line 71
    :pswitch_1
    const-string v0, "handleMessage RESULT_COARSE_LOCATIONCHANGE"

    .line 73
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 76
    move-result-object p1

    .line 77
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 79
    iget-object v1, v1, Lcom/loc/d;->b:Lcom/amap/api/location/AMapLocationClientOption;

    .line 81
    invoke-static {v1}, Lcom/loc/fv;->a(Lcom/amap/api/location/AMapLocationClientOption;)Landroid/os/Bundle;

    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {p1, v5, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 88
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 90
    const/16 v2, 0xf

    .line 92
    invoke-static {v1, v2, p1}, Lcom/loc/d;->a(Lcom/loc/d;ILandroid/os/Bundle;)V

    .line 95
    return-void

    .line 96
    :pswitch_2
    const/16 v1, 0x86b

    .line 98
    invoke-static {v0, v1}, Lcom/loc/gb;->a(Ljava/lang/String;I)V

    .line 101
    :pswitch_3
    const-string v0, "handleMessage RESULT_COARSE_LOCATIONSUCCESS"

    .line 103
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 106
    move-result-object v1

    .line 107
    const/16 v2, 0x404

    .line 109
    iput v2, v1, Landroid/os/Message;->what:I

    .line 111
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 113
    iput-object p1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 115
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 117
    iget-object p1, p1, Lcom/loc/d;->B:Lcom/loc/d$a;

    .line 119
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 122
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 124
    invoke-static {p1}, Lcom/loc/d;->a(Lcom/loc/d;)Lcom/amap/api/location/AMapLocationClientOption;

    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_5

    .line 130
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 132
    invoke-static {p1}, Lcom/loc/d;->a(Lcom/loc/d;)Lcom/amap/api/location/AMapLocationClientOption;

    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocationClientOption;->getCacheCallBack()Z

    .line 139
    move-result p1

    .line 140
    if-eqz p1, :cond_5

    .line 142
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 144
    iget-object p1, p1, Lcom/loc/d;->c:Lcom/loc/d$c;

    .line 146
    if-eqz p1, :cond_5

    .line 148
    :goto_0
    invoke-virtual {p1, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 151
    return-void

    .line 152
    :pswitch_4
    const-string v0, "handleMessage RESULT_NETWORK_LOCATIONCHANGE"

    .line 154
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 157
    move-result-object p1

    .line 158
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 160
    iget-object v1, v1, Lcom/loc/d;->b:Lcom/amap/api/location/AMapLocationClientOption;

    .line 162
    invoke-static {v1}, Lcom/loc/fv;->a(Lcom/amap/api/location/AMapLocationClientOption;)Landroid/os/Bundle;

    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {p1, v5, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 169
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 171
    invoke-static {v1, v3, p1}, Lcom/loc/d;->a(Lcom/loc/d;ILandroid/os/Bundle;)V

    .line 174
    return-void

    .line 175
    :pswitch_5
    const-string v0, "handleMessage RESULT_CACHE_CALLBACK"

    .line 177
    iget-object p1, v1, Lcom/loc/d;->a:Lcom/loc/ey;

    .line 179
    if-eqz p1, :cond_1

    .line 181
    :goto_1
    invoke-static {v1, p1}, Lcom/loc/d;->a(Lcom/loc/d;Lcom/amap/api/location/AMapLocation;)V

    .line 184
    return-void

    .line 185
    :cond_1
    new-instance p1, Lcom/amap/api/location/AMapLocation;

    .line 187
    const-string v1, "LBS"

    .line 189
    invoke-direct {p1, v1}, Lcom/amap/api/location/AMapLocation;-><init>(Ljava/lang/String;)V

    .line 192
    const/16 v1, 0x21

    .line 194
    invoke-virtual {p1, v1}, Lcom/amap/api/location/AMapLocation;->setErrorCode(I)V

    .line 197
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 199
    goto :goto_1

    .line 200
    :pswitch_6
    const-string v0, "handleMessage RESULT_LBS_ON_CALLBACK"

    .line 202
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 204
    check-cast p1, Lcom/amap/api/location/AMapLocation;

    .line 206
    goto :goto_1

    .line 207
    :pswitch_7
    const-string v0, "handleMessage RESULT_INSTALLED_MOCK_APP"

    .line 209
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 212
    move-result-object p1

    .line 213
    const-string v1, "installMockApp"

    .line 215
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 218
    move-result p1

    .line 219
    invoke-static {p1}, Lcom/loc/d;->b(Z)Z

    .line 222
    return-void

    .line 223
    :pswitch_8
    const/16 v1, 0x85d    # 3.0E-42f

    .line 225
    invoke-static {v0, v1}, Lcom/loc/gb;->a(Ljava/lang/String;I)V

    .line 228
    goto :goto_3

    .line 229
    :pswitch_9
    const-string v0, "handleMessage RESULT_NGPS_ABLE"

    .line 231
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 234
    move-result-object p1

    .line 235
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 237
    const-string v2, "ngpsAble"

    .line 239
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 242
    move-result p1

    .line 243
    invoke-static {v1, p1}, Lcom/loc/d;->b(Lcom/loc/d;Z)Z

    .line 246
    return-void

    .line 247
    :pswitch_a
    const-string v0, "handleMessage RESULT_GPS_GEO_SUCCESS"

    .line 249
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 252
    move-result-object p1

    .line 253
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 255
    iget-object v1, v1, Lcom/loc/d;->d:Lcom/loc/h;

    .line 257
    if-eqz v1, :cond_5

    .line 259
    invoke-virtual {v1, p1}, Lcom/loc/h;->a(Landroid/os/Bundle;)V

    .line 262
    return-void

    .line 263
    :pswitch_b
    const-string v0, "handleMessage RESULT_GPS_LOCATIONCHANGE"

    .line 265
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 268
    move-result-object p1

    .line 269
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 271
    iget-object v1, v1, Lcom/loc/d;->b:Lcom/amap/api/location/AMapLocationClientOption;

    .line 273
    invoke-static {v1}, Lcom/loc/fv;->a(Lcom/amap/api/location/AMapLocationClientOption;)Landroid/os/Bundle;

    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {p1, v5, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 280
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 282
    const/16 v2, 0xa

    .line 284
    invoke-static {v1, v2, p1}, Lcom/loc/d;->a(Lcom/loc/d;ILandroid/os/Bundle;)V

    .line 287
    return-void

    .line 288
    :cond_2
    const-string v0, "handleMessage RESULT_NETWORK_GEO_SUCCESS"

    .line 290
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 293
    move-result-object p1

    .line 294
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 296
    invoke-static {v1}, Lcom/loc/d;->b(Lcom/loc/d;)Lcom/loc/k;

    .line 299
    move-result-object v1

    .line 300
    if-eqz v1, :cond_5

    .line 302
    iget-object v1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 304
    invoke-static {v1}, Lcom/loc/d;->b(Lcom/loc/d;)Lcom/loc/k;

    .line 307
    move-result-object v1

    .line 308
    invoke-virtual {v1, p1}, Lcom/loc/k;->a(Landroid/os/Bundle;)V

    .line 311
    return-void

    .line 312
    :cond_3
    const/16 v1, 0x853

    .line 314
    invoke-static {v0, v1}, Lcom/loc/gb;->a(Ljava/lang/String;I)V

    .line 317
    :pswitch_c
    const-string v0, "handleMessage RESULT_NETWORK_LOCATIONSUCCESS"

    .line 319
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 322
    move-result-object v1

    .line 323
    const/16 v2, 0x10

    .line 325
    iput v2, v1, Landroid/os/Message;->what:I

    .line 327
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 329
    iput-object p1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 331
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 333
    iget-object p1, p1, Lcom/loc/d;->B:Lcom/loc/d$a;

    .line 335
    :goto_2
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 338
    return-void

    .line 339
    :cond_4
    :goto_3
    const-string v0, "handleMessage RESULT_GPS_LOCATIONSUCCESS"

    .line 341
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 344
    move-result-object v1

    .line 345
    const/16 v2, 0xc

    .line 347
    iput v2, v1, Landroid/os/Message;->what:I

    .line 349
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 351
    iput-object p1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 353
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 355
    iget-object p1, p1, Lcom/loc/d;->B:Lcom/loc/d$a;

    .line 357
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 360
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 362
    invoke-static {p1}, Lcom/loc/d;->a(Lcom/loc/d;)Lcom/amap/api/location/AMapLocationClientOption;

    .line 365
    move-result-object p1

    .line 366
    if-eqz p1, :cond_5

    .line 368
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 370
    invoke-static {p1}, Lcom/loc/d;->a(Lcom/loc/d;)Lcom/amap/api/location/AMapLocationClientOption;

    .line 373
    move-result-object p1

    .line 374
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocationClientOption;->getCacheCallBack()Z

    .line 377
    move-result p1

    .line 378
    if-eqz p1, :cond_5

    .line 380
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 382
    iget-object p1, p1, Lcom/loc/d;->c:Lcom/loc/d$c;

    .line 384
    if-eqz p1, :cond_5

    .line 386
    goto/16 :goto_0

    .line 388
    :cond_5
    :goto_4
    return-void

    .line 389
    :cond_6
    const-string v0, "handleMessage RESULT_LBS_LOCATIONSUCCESS"

    .line 391
    iget-object v1, v1, Lcom/loc/d;->B:Lcom/loc/d$a;

    .line 393
    invoke-virtual {v1}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 396
    move-result-object v1

    .line 397
    const/16 v2, 0xb

    .line 399
    iput v2, v1, Landroid/os/Message;->what:I

    .line 401
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 404
    move-result-object p1

    .line 405
    invoke-virtual {v1, p1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 408
    iget-object p1, p0, Lcom/loc/d$c;->a:Lcom/loc/d;

    .line 410
    iget-object p1, p1, Lcom/loc/d;->B:Lcom/loc/d$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 412
    goto :goto_2

    .line 413
    :goto_5
    if-nez v0, :cond_7

    .line 415
    const-string v0, "handleMessage"

    .line 417
    :cond_7
    const-string v1, "AmapLocationManager$MainHandler"

    .line 419
    invoke-static {p1, v1, v0}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 422
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 36
    :pswitch_data_1
    .packed-switch 0xd
        :pswitch_5
        :pswitch_4
        :pswitch_c
    .end packed-switch

    .line 39
    :pswitch_data_2
    .packed-switch 0x64
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
