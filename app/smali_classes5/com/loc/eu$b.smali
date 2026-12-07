.class final Lcom/loc/eu$b;
.super Lcom/loc/cu;
.source "CollectionManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/eu;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Lcom/loc/eu;

.field private b:I

.field private c:Landroid/location/Location;


# direct methods
.method constructor <init>(Lcom/loc/eu;I)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    invoke-direct {p0}, Lcom/loc/cu;-><init>()V

    iput p2, p0, Lcom/loc/eu$b;->b:I

    return-void
.end method

.method constructor <init>(Lcom/loc/eu;Landroid/location/Location;)V
    .locals 1

    .prologue
    .line 2
    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lcom/loc/eu$b;-><init>(Lcom/loc/eu;I)V

    iput-object p2, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    return-void
.end method

.method private b()V
    .locals 7

    .prologue
    .line 1
    :try_start_0
    invoke-static {}, Lcom/loc/fx;->a()V

    .line 4
    iget-object v0, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto/16 :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 12
    invoke-static {v0}, Lcom/loc/eu;->a(Lcom/loc/eu;)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    goto/16 :goto_1

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 22
    iget-object v0, v0, Lcom/loc/eu;->a:Landroid/content/Context;

    .line 24
    invoke-static {v0}, Lcom/loc/gd;->m(Landroid/content/Context;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    invoke-static {}, Lcom/loc/fx;->a()V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_4

    .line 37
    :cond_2
    iget-object v0, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 39
    invoke-virtual {v0}, Landroid/location/Location;->getExtras()Landroid/os/Bundle;

    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_3

    .line 45
    const-string v1, "satellites"

    .line 47
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 50
    move-result v0

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/4 v0, 0x0

    .line 53
    :goto_0
    iget-object v1, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 55
    invoke-static {v1, v0}, Lcom/loc/gd;->a(Landroid/location/Location;I)Z

    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_4

    .line 61
    goto/16 :goto_1

    .line 63
    :cond_4
    iget-object v1, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 65
    iget-object v1, v1, Lcom/loc/eu;->b:Lcom/loc/fj;

    .line 67
    if-eqz v1, :cond_5

    .line 69
    iget-boolean v2, v1, Lcom/loc/fj;->s:Z

    .line 71
    if-nez v2, :cond_5

    .line 73
    invoke-virtual {v1}, Lcom/loc/fj;->f()V

    .line 76
    :cond_5
    iget-object v1, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 78
    iget-object v1, v1, Lcom/loc/eu;->b:Lcom/loc/fj;

    .line 80
    invoke-virtual {v1}, Lcom/loc/fj;->a()Ljava/util/ArrayList;

    .line 83
    move-result-object v1

    .line 84
    iget-object v2, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 86
    iget-object v2, v2, Lcom/loc/eu;->c:Lcom/loc/fd;

    .line 88
    invoke-virtual {v2}, Lcom/loc/fd;->a()Ljava/util/List;

    .line 91
    move-result-object v2

    .line 92
    new-instance v3, Lcom/loc/dc$a;

    .line 94
    invoke-direct {v3}, Lcom/loc/dc$a;-><init>()V

    .line 97
    new-instance v4, Lcom/loc/eh;

    .line 99
    invoke-direct {v4}, Lcom/loc/eh;-><init>()V

    .line 102
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 104
    invoke-virtual {v5}, Landroid/location/Location;->getAccuracy()F

    .line 107
    move-result v5

    .line 108
    iput v5, v4, Lcom/loc/eg;->i:F

    .line 110
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 112
    invoke-virtual {v5}, Landroid/location/Location;->getAltitude()D

    .line 115
    move-result-wide v5

    .line 116
    iput-wide v5, v4, Lcom/loc/eg;->f:D

    .line 118
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 120
    invoke-virtual {v5}, Landroid/location/Location;->getLatitude()D

    .line 123
    move-result-wide v5

    .line 124
    iput-wide v5, v4, Lcom/loc/eg;->d:D

    .line 126
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 128
    invoke-virtual {v5}, Landroid/location/Location;->getBearing()F

    .line 131
    move-result v5

    .line 132
    iput v5, v4, Lcom/loc/eg;->h:F

    .line 134
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 136
    invoke-virtual {v5}, Landroid/location/Location;->getLongitude()D

    .line 139
    move-result-wide v5

    .line 140
    iput-wide v5, v4, Lcom/loc/eg;->e:D

    .line 142
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 144
    invoke-virtual {v5}, Landroid/location/Location;->isFromMockProvider()Z

    .line 147
    move-result v5

    .line 148
    iput-boolean v5, v4, Lcom/loc/eg;->j:Z

    .line 150
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 152
    invoke-virtual {v5}, Landroid/location/Location;->getProvider()Ljava/lang/String;

    .line 155
    move-result-object v5

    .line 156
    iput-object v5, v4, Lcom/loc/eg;->a:Ljava/lang/String;

    .line 158
    iget-object v5, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 160
    invoke-virtual {v5}, Landroid/location/Location;->getSpeed()F

    .line 163
    move-result v5

    .line 164
    iput v5, v4, Lcom/loc/eg;->g:F

    .line 166
    int-to-byte v0, v0

    .line 167
    iput-byte v0, v4, Lcom/loc/eh;->l:B

    .line 169
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 172
    move-result-wide v5

    .line 173
    iput-wide v5, v4, Lcom/loc/eg;->b:J

    .line 175
    iget-object v0, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 177
    invoke-virtual {v0}, Landroid/location/Location;->getTime()J

    .line 180
    move-result-wide v5

    .line 181
    iput-wide v5, v4, Lcom/loc/eg;->c:J

    .line 183
    iget-object v0, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 185
    invoke-virtual {v0}, Landroid/location/Location;->getTime()J

    .line 188
    move-result-wide v5

    .line 189
    iput-wide v5, v4, Lcom/loc/eh;->k:J

    .line 191
    iput-object v4, v3, Lcom/loc/dc$a;->a:Lcom/loc/eh;

    .line 193
    iput-object v1, v3, Lcom/loc/dc$a;->b:Ljava/util/List;

    .line 195
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 197
    iget-object v0, v0, Lcom/loc/eu;->b:Lcom/loc/fj;

    .line 199
    invoke-virtual {v0}, Lcom/loc/fj;->c()Landroid/net/wifi/WifiInfo;

    .line 202
    move-result-object v0

    .line 203
    if-eqz v0, :cond_6

    .line 205
    invoke-static {v0}, Lcom/loc/fg;->a(Landroid/net/wifi/WifiInfo;)Ljava/lang/String;

    .line 208
    move-result-object v0

    .line 209
    invoke-static {v0}, Lcom/loc/ei;->a(Ljava/lang/String;)J

    .line 212
    move-result-wide v0

    .line 213
    iput-wide v0, v3, Lcom/loc/dc$a;->c:J

    .line 215
    :cond_6
    sget-wide v0, Lcom/loc/fj;->z:J

    .line 217
    iput-wide v0, v3, Lcom/loc/dc$a;->d:J

    .line 219
    iget-object v0, p0, Lcom/loc/eu$b;->c:Landroid/location/Location;

    .line 221
    invoke-virtual {v0}, Landroid/location/Location;->getTime()J

    .line 224
    move-result-wide v0

    .line 225
    iput-wide v0, v3, Lcom/loc/dc$a;->f:J

    .line 227
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 229
    iget-object v0, v0, Lcom/loc/eu;->a:Landroid/content/Context;

    .line 231
    invoke-static {v0}, Lcom/loc/p;->i(Landroid/content/Context;)I

    .line 234
    move-result v0

    .line 235
    int-to-byte v0, v0

    .line 236
    iput-byte v0, v3, Lcom/loc/dc$a;->g:B

    .line 238
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 240
    iget-object v0, v0, Lcom/loc/eu;->a:Landroid/content/Context;

    .line 242
    invoke-static {v0}, Lcom/loc/p;->n(Landroid/content/Context;)Ljava/lang/String;

    .line 245
    move-result-object v0

    .line 246
    iput-object v0, v3, Lcom/loc/dc$a;->h:Ljava/lang/String;

    .line 248
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 250
    iget-object v0, v0, Lcom/loc/eu;->b:Lcom/loc/fj;

    .line 252
    invoke-virtual {v0}, Lcom/loc/fj;->l()Z

    .line 255
    move-result v0

    .line 256
    iput-boolean v0, v3, Lcom/loc/dc$a;->e:Z

    .line 258
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 260
    iget-object v0, v0, Lcom/loc/eu;->a:Landroid/content/Context;

    .line 262
    invoke-static {v0}, Lcom/loc/gd;->a(Landroid/content/Context;)Z

    .line 265
    move-result v0

    .line 266
    iput-boolean v0, v3, Lcom/loc/dc$a;->j:Z

    .line 268
    iput-object v2, v3, Lcom/loc/dc$a;->i:Ljava/util/List;

    .line 270
    invoke-static {v3}, Lcom/loc/dy;->a(Lcom/loc/dc$a;)Lcom/loc/de;

    .line 273
    move-result-object v0

    .line 274
    if-nez v0, :cond_7

    .line 276
    :goto_1
    return-void

    .line 277
    :cond_7
    iget-object v1, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 279
    invoke-static {v1}, Lcom/loc/eu;->b(Lcom/loc/eu;)Ljava/util/ArrayList;

    .line 282
    move-result-object v1

    .line 283
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 284
    :try_start_1
    iget-object v2, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 286
    invoke-static {v2}, Lcom/loc/eu;->b(Lcom/loc/eu;)Ljava/util/ArrayList;

    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 295
    invoke-static {v0}, Lcom/loc/eu;->b(Lcom/loc/eu;)Ljava/util/ArrayList;

    .line 298
    move-result-object v0

    .line 299
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 302
    move-result v0

    .line 303
    const/4 v2, 0x5

    .line 304
    if-lt v0, v2, :cond_8

    .line 306
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 308
    invoke-virtual {v0}, Lcom/loc/eu;->e()V

    .line 311
    goto :goto_2

    .line 312
    :catchall_1
    move-exception v0

    .line 313
    goto :goto_3

    .line 314
    :cond_8
    :goto_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 315
    :try_start_2
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 317
    invoke-virtual {v0}, Lcom/loc/eu;->d()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 320
    return-void

    .line 321
    :goto_3
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 322
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 323
    :goto_4
    const-string v1, "cl"

    .line 325
    const-string v2, "coll"

    .line 327
    invoke-static {v0, v1, v2}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 330
    return-void
.end method

.method private c()V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Lcom/loc/fx;->a()V

    .line 4
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 6
    iget-object v0, v0, Lcom/loc/eu;->a:Landroid/content/Context;

    .line 8
    invoke-static {v0}, Lcom/loc/gd;->m(Landroid/content/Context;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-static {}, Lcom/loc/fx;->a()V

    .line 17
    return-void

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    move-result-wide v1

    .line 23
    invoke-static {v1, v2}, Lcom/loc/eu;->a(J)J

    .line 26
    iget-object v1, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 28
    iget-object v1, v1, Lcom/loc/eu;->e:Lcom/loc/bx;

    .line 30
    iget-object v1, v1, Lcom/loc/bx;->f:Lcom/loc/cq;

    .line 32
    invoke-virtual {v1}, Lcom/loc/cq;->c()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_4

    .line 38
    new-instance v1, Ljava/io/File;

    .line 40
    iget-object v2, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 42
    iget-object v2, v2, Lcom/loc/eu;->e:Lcom/loc/bx;

    .line 44
    iget-object v2, v2, Lcom/loc/bx;->a:Ljava/lang/String;

    .line 46
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 49
    iget-object v2, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 51
    iget-object v2, v2, Lcom/loc/eu;->e:Lcom/loc/bx;

    .line 53
    iget-wide v2, v2, Lcom/loc/bx;->b:J

    .line 55
    invoke-static {v1, v2, v3}, Lcom/loc/bm;->a(Ljava/io/File;J)Lcom/loc/bm;

    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Ljava/util/ArrayList;

    .line 61
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-static {}, Lcom/loc/eu;->f()[B

    .line 67
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    if-nez v2, :cond_2

    .line 70
    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Lcom/loc/bm;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    return-void

    .line 74
    :cond_2
    :try_start_2
    iget-object v3, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 76
    iget-object v3, v3, Lcom/loc/eu;->e:Lcom/loc/bx;

    .line 78
    invoke-static {v0, v3, v1, v2}, Lcom/loc/eu;->a(Lcom/loc/bm;Lcom/loc/bx;Ljava/util/List;[B)Ljava/util/List;

    .line 81
    move-result-object v3

    .line 82
    if-eqz v3, :cond_1

    .line 84
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 87
    move-result v4

    .line 88
    if-nez v4, :cond_3

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    iget-object v4, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 93
    iget-object v4, v4, Lcom/loc/eu;->e:Lcom/loc/bx;

    .line 95
    iget-object v4, v4, Lcom/loc/bx;->f:Lcom/loc/cq;

    .line 97
    const/4 v5, 0x1

    .line 98
    invoke-virtual {v4, v5}, Lcom/loc/cq;->a(Z)V

    .line 101
    invoke-static {}, Lcom/loc/dy;->a()[B

    .line 104
    move-result-object v4

    .line 105
    invoke-static {}, Lcom/loc/y;->c()[B

    .line 108
    move-result-object v5

    .line 109
    invoke-static {v2, v4, v5}, Lcom/loc/q;->b([B[B[B)[B

    .line 112
    move-result-object v4

    .line 113
    invoke-static {v2}, Lcom/loc/fk;->a([B)[B

    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2, v4, v3}, Lcom/loc/dy;->a([B[BLjava/util/List;)[B

    .line 120
    move-result-object v2

    .line 121
    invoke-static {v2}, Lcom/loc/y;->b([B)[B

    .line 124
    move-result-object v2

    .line 125
    invoke-static {v2}, Lcom/loc/dy;->a([B)Z

    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_4

    .line 131
    invoke-static {v0, v1}, Lcom/loc/eu;->a(Lcom/loc/bm;Ljava/util/List;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    goto :goto_1

    .line 135
    :catchall_0
    move-exception v1

    .line 136
    goto :goto_2

    .line 137
    :cond_4
    :goto_1
    if-eqz v0, :cond_5

    .line 139
    goto :goto_0

    .line 140
    :goto_2
    :try_start_3
    const-string v2, "leg"

    .line 142
    const-string v3, "uts"

    .line 144
    invoke-static {v1, v2, v3}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 147
    if-eqz v0, :cond_5

    .line 149
    :try_start_4
    invoke-virtual {v0}, Lcom/loc/bm;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 152
    :catchall_1
    :cond_5
    return-void

    .line 153
    :catchall_2
    move-exception v1

    .line 154
    if-eqz v0, :cond_6

    .line 156
    :try_start_5
    invoke-virtual {v0}, Lcom/loc/bm;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 159
    :catchall_3
    :cond_6
    throw v1
.end method


# virtual methods
.method public final a()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/loc/eu$b;->b:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-direct {p0}, Lcom/loc/eu$b;->b()V

    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    invoke-direct {p0}, Lcom/loc/eu$b;->c()V

    .line 16
    return-void

    .line 17
    :cond_1
    const/4 v1, 0x3

    .line 18
    if-ne v0, v1, :cond_2

    .line 20
    iget-object v0, p0, Lcom/loc/eu$b;->a:Lcom/loc/eu;

    .line 22
    invoke-static {v0}, Lcom/loc/eu;->c(Lcom/loc/eu;)V

    .line 25
    :cond_2
    return-void
.end method
