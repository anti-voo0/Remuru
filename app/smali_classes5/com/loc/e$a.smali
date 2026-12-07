.class public final Lcom/loc/e$a;
.super Landroid/os/Handler;
.source "ApsManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Lcom/loc/e;


# direct methods
.method public constructor <init>(Lcom/loc/e;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 6
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 7
    :try_start_1
    iget-object v3, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 9
    if-eqz v2, :cond_0

    .line 11
    :try_start_2
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 14
    move-result v4

    .line 15
    if-nez v4, :cond_0

    .line 17
    const-string v4, "c"

    .line 19
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object v4

    .line 23
    iget-object v5, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 25
    invoke-virtual {v5, v4}, Lcom/loc/e;->a(Ljava/lang/String;)Z

    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_0

    .line 31
    iget v4, p1, Landroid/os/Message;->what:I

    .line 33
    if-ne v4, v0, :cond_5

    .line 35
    const/16 v4, 0x836

    .line 37
    invoke-static {v1, v4}, Lcom/loc/gb;->a(Ljava/lang/String;I)V

    .line 40
    const-string v1, "invalid handlder scode!!!#1002"

    .line 42
    invoke-static {v1}, Lcom/loc/e;->b(Ljava/lang/String;)Lcom/loc/ey;

    .line 45
    move-result-object v1

    .line 46
    new-instance v4, Lcom/loc/es;

    .line 48
    invoke-direct {v4}, Lcom/loc/es;-><init>()V

    .line 51
    const-string v5, "#1002"

    .line 53
    invoke-virtual {v4, v5}, Lcom/loc/es;->f(Ljava/lang/String;)V

    .line 56
    const-string v5, "conitue"

    .line 58
    invoke-virtual {v4, v5}, Lcom/loc/es;->e(Ljava/lang/String;)V

    .line 61
    iget-object v5, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 63
    invoke-virtual {v1}, Lcom/loc/ey;->k()Ljava/lang/String;

    .line 66
    move-result-object v6

    .line 67
    invoke-static {v5, v3, v1, v6, v4}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Messenger;Lcom/amap/api/location/AMapLocation;Ljava/lang/String;Lcom/loc/es;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    return-void

    .line 71
    :catchall_0
    move-exception v1

    .line 72
    goto :goto_0

    .line 73
    :catchall_1
    move-exception v3

    .line 74
    move-object v7, v3

    .line 75
    move-object v3, v1

    .line 76
    move-object v1, v7

    .line 77
    goto :goto_0

    .line 78
    :catchall_2
    move-exception v2

    .line 79
    move-object v3, v1

    .line 80
    move-object v1, v2

    .line 81
    move-object v2, v3

    .line 82
    :goto_0
    :try_start_3
    const-string v4, "ApsServiceCore"

    .line 84
    const-string v5, "ActionHandler handlerMessage"

    .line 86
    invoke-static {v1, v4, v5}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    :cond_0
    iget v1, p1, Landroid/os/Message;->what:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 91
    if-eqz v1, :cond_3

    .line 93
    if-eq v1, v0, :cond_2

    .line 95
    const-string v4, "objHash"

    .line 97
    const-string v5, "FINE_LOC"

    .line 99
    packed-switch v1, :pswitch_data_0

    .line 102
    goto/16 :goto_2

    .line 104
    :pswitch_0
    :try_start_4
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 106
    invoke-static {v0, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Bundle;)V

    .line 109
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 111
    const/16 v1, 0xc

    .line 113
    invoke-virtual {v0, v3, v2, v5, v1}, Lcom/loc/e;->a(Landroid/os/Messenger;Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 116
    goto/16 :goto_2

    .line 118
    :catchall_3
    move-exception p1

    .line 119
    goto/16 :goto_3

    .line 121
    :pswitch_1
    if-eqz v2, :cond_4

    .line 123
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_4

    .line 129
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    move-result-object v0

    .line 133
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 135
    invoke-static {v1}, Lcom/loc/e;->b(Lcom/loc/e;)Ljava/util/HashMap;

    .line 138
    move-result-object v1

    .line 139
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 141
    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 146
    :goto_1
    invoke-virtual {v0}, Lcom/loc/e;->c()V

    .line 149
    goto/16 :goto_2

    .line 151
    :pswitch_2
    if-eqz v2, :cond_4

    .line 153
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_4

    .line 159
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 162
    move-result-object v0

    .line 163
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 165
    invoke-static {v1}, Lcom/loc/e;->b(Lcom/loc/e;)Ljava/util/HashMap;

    .line 168
    move-result-object v1

    .line 169
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 171
    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 176
    goto :goto_1

    .line 177
    :pswitch_3
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 179
    invoke-static {v1, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Bundle;)V

    .line 182
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 184
    const-string v4, "COARSE_LOC"

    .line 186
    invoke-virtual {v1, v3, v2, v4, v0}, Lcom/loc/e;->a(Landroid/os/Messenger;Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 189
    goto/16 :goto_2

    .line 191
    :pswitch_4
    iget-object v0, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 193
    if-eqz v0, :cond_1

    .line 195
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 197
    invoke-static {v1}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 200
    move-result-object v1

    .line 201
    if-eqz v1, :cond_1

    .line 203
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 205
    invoke-static {v1}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 208
    move-result-object v1

    .line 209
    invoke-interface {v1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 212
    move-result v1

    .line 213
    if-eqz v1, :cond_1

    .line 215
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 217
    invoke-static {v1}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 220
    move-result-object v1

    .line 221
    invoke-interface {v1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 224
    :cond_1
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 226
    invoke-static {v0}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 229
    move-result-object v0

    .line 230
    if-eqz v0, :cond_4

    .line 232
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 234
    invoke-static {v0}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 237
    move-result-object v0

    .line 238
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 241
    move-result v0

    .line 242
    if-nez v0, :cond_4

    .line 244
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 246
    iget-object v0, v0, Lcom/loc/e;->f:Lcom/loc/et;

    .line 248
    invoke-virtual {v0}, Lcom/loc/et;->h()V

    .line 251
    goto :goto_2

    .line 252
    :pswitch_5
    iget-object v1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 254
    if-eqz v1, :cond_4

    .line 256
    iget-object v2, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 258
    invoke-static {v2}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 261
    move-result-object v2

    .line 262
    if-eqz v2, :cond_4

    .line 264
    iget-object v2, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 266
    invoke-static {v2}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 269
    move-result-object v2

    .line 270
    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 273
    move-result v2

    .line 274
    if-nez v2, :cond_4

    .line 276
    iget-object v2, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 278
    invoke-static {v2}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 281
    move-result-object v2

    .line 282
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 285
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 287
    invoke-static {v1}, Lcom/loc/e;->c(Lcom/loc/e;)Ljava/util/List;

    .line 290
    move-result-object v1

    .line 291
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 294
    move-result v1

    .line 295
    if-ne v1, v0, :cond_4

    .line 297
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 299
    invoke-static {v0}, Lcom/loc/e;->d(Lcom/loc/e;)V

    .line 302
    goto :goto_2

    .line 303
    :pswitch_6
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 305
    invoke-static {v0, v3}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Messenger;)V

    .line 308
    goto :goto_2

    .line 309
    :pswitch_7
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 311
    invoke-virtual {v0}, Lcom/loc/e;->d()V

    .line 314
    goto :goto_2

    .line 315
    :pswitch_8
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 317
    invoke-static {v1, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Bundle;)V

    .line 320
    iget-object v1, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 322
    invoke-virtual {v1, v3, v2, v5, v0}, Lcom/loc/e;->a(Landroid/os/Messenger;Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 325
    goto :goto_2

    .line 326
    :pswitch_9
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 328
    invoke-static {v0, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Bundle;)V

    .line 331
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 333
    invoke-static {v0}, Lcom/loc/e;->a(Lcom/loc/e;)V

    .line 336
    goto :goto_2

    .line 337
    :cond_2
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 339
    invoke-static {v0, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Bundle;)V

    .line 342
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 344
    invoke-static {v0, v3, v2}, Lcom/loc/e;->b(Lcom/loc/e;Landroid/os/Messenger;Landroid/os/Bundle;)V

    .line 347
    goto :goto_2

    .line 348
    :cond_3
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 350
    invoke-static {v0, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Bundle;)V

    .line 353
    iget-object v0, p0, Lcom/loc/e$a;->a:Lcom/loc/e;

    .line 355
    invoke-static {v0, v3, v2}, Lcom/loc/e;->a(Lcom/loc/e;Landroid/os/Messenger;Landroid/os/Bundle;)V

    .line 358
    :cond_4
    :goto_2
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 361
    :cond_5
    return-void

    .line 362
    :goto_3
    const-string v0, "actionHandler"

    .line 364
    const-string v1, "handleMessage"

    .line 366
    invoke-static {p1, v0, v1}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 369
    return-void

    .line 99
    nop

    :pswitch_data_0
    .packed-switch 0x9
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
