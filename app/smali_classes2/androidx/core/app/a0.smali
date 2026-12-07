.class Landroidx/core/app/a0;
.super Ljava/lang/Object;
.source "NotificationCompatBuilder.java"

# interfaces
.implements Landroidx/core/app/u;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/a0$e;,
        Landroidx/core/app/a0$c;,
        Landroidx/core/app/a0$a;,
        Landroidx/core/app/a0$b;,
        Landroidx/core/app/a0$d;,
        Landroidx/core/app/a0$f;,
        Landroidx/core/app/a0$g;,
        Landroidx/core/app/a0$h;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/app/Notification$Builder;

.field private final c:Landroidx/core/app/y$n;

.field private d:Landroid/widget/RemoteViews;

.field private e:Landroid/widget/RemoteViews;

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Landroid/os/Bundle;

.field private h:I

.field private i:Landroid/widget/RemoteViews;


# direct methods
.method constructor <init>(Landroidx/core/app/y$n;)V
    .locals 13

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/core/app/a0;->f:Ljava/util/List;

    .line 11
    new-instance v0, Landroid/os/Bundle;

    .line 13
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/core/app/a0;->g:Landroid/os/Bundle;

    .line 18
    iput-object p1, p0, Landroidx/core/app/a0;->c:Landroidx/core/app/y$n;

    .line 20
    iget-object v0, p1, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 22
    iput-object v0, p0, Landroidx/core/app/a0;->a:Landroid/content/Context;

    .line 24
    iget-object v1, p1, Landroidx/core/app/y$n;->L:Ljava/lang/String;

    .line 26
    new-instance v2, Landroid/app/Notification$Builder;

    .line 28
    invoke-direct {v2, v0, v1}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 31
    iput-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 33
    iget-object v1, p1, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 35
    iget-wide v3, v1, Landroid/app/Notification;->when:J

    .line 37
    invoke-virtual {v2, v3, v4}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    .line 40
    move-result-object v3

    .line 41
    iget v4, v1, Landroid/app/Notification;->icon:I

    .line 43
    iget v5, v1, Landroid/app/Notification;->iconLevel:I

    .line 45
    invoke-virtual {v3, v4, v5}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    .line 48
    move-result-object v3

    .line 49
    iget-object v4, v1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 51
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 54
    move-result-object v3

    .line 55
    iget-object v4, v1, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 57
    iget-object v5, p1, Landroidx/core/app/y$n;->i:Landroid/widget/RemoteViews;

    .line 59
    invoke-virtual {v3, v4, v5}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 62
    move-result-object v3

    .line 63
    iget-object v4, v1, Landroid/app/Notification;->vibrate:[J

    .line 65
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 68
    move-result-object v3

    .line 69
    iget v4, v1, Landroid/app/Notification;->ledARGB:I

    .line 71
    iget v5, v1, Landroid/app/Notification;->ledOnMS:I

    .line 73
    iget v6, v1, Landroid/app/Notification;->ledOffMS:I

    .line 75
    invoke-virtual {v3, v4, v5, v6}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 78
    move-result-object v3

    .line 79
    iget v4, v1, Landroid/app/Notification;->flags:I

    .line 81
    const/4 v5, 0x2

    .line 82
    and-int/2addr v4, v5

    .line 83
    const/4 v6, 0x1

    .line 84
    const/4 v7, 0x0

    .line 85
    if-eqz v4, :cond_0

    .line 87
    move v4, v6

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    move v4, v7

    .line 90
    :goto_0
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 93
    move-result-object v3

    .line 94
    iget v4, v1, Landroid/app/Notification;->flags:I

    .line 96
    and-int/lit8 v4, v4, 0x8

    .line 98
    if-eqz v4, :cond_1

    .line 100
    move v4, v6

    .line 101
    goto :goto_1

    .line 102
    :cond_1
    move v4, v7

    .line 103
    :goto_1
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    .line 106
    move-result-object v3

    .line 107
    iget v4, v1, Landroid/app/Notification;->flags:I

    .line 109
    and-int/lit8 v4, v4, 0x10

    .line 111
    if-eqz v4, :cond_2

    .line 113
    move v4, v6

    .line 114
    goto :goto_2

    .line 115
    :cond_2
    move v4, v7

    .line 116
    :goto_2
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    .line 119
    move-result-object v3

    .line 120
    iget v4, v1, Landroid/app/Notification;->defaults:I

    .line 122
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 125
    move-result-object v3

    .line 126
    iget-object v4, p1, Landroidx/core/app/y$n;->e:Ljava/lang/CharSequence;

    .line 128
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 131
    move-result-object v3

    .line 132
    iget-object v4, p1, Landroidx/core/app/y$n;->f:Ljava/lang/CharSequence;

    .line 134
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 137
    move-result-object v3

    .line 138
    iget-object v4, p1, Landroidx/core/app/y$n;->k:Ljava/lang/CharSequence;

    .line 140
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 143
    move-result-object v3

    .line 144
    iget-object v4, p1, Landroidx/core/app/y$n;->g:Landroid/app/PendingIntent;

    .line 146
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 149
    move-result-object v3

    .line 150
    iget-object v4, v1, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 152
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 155
    move-result-object v3

    .line 156
    iget-object v4, p1, Landroidx/core/app/y$n;->h:Landroid/app/PendingIntent;

    .line 158
    iget v8, v1, Landroid/app/Notification;->flags:I

    .line 160
    and-int/lit16 v8, v8, 0x80

    .line 162
    if-eqz v8, :cond_3

    .line 164
    move v8, v6

    .line 165
    goto :goto_3

    .line 166
    :cond_3
    move v8, v7

    .line 167
    :goto_3
    invoke-virtual {v3, v4, v8}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    .line 170
    move-result-object v3

    .line 171
    iget v4, p1, Landroidx/core/app/y$n;->l:I

    .line 173
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    .line 176
    move-result-object v3

    .line 177
    iget v4, p1, Landroidx/core/app/y$n;->u:I

    .line 179
    iget v8, p1, Landroidx/core/app/y$n;->v:I

    .line 181
    iget-boolean v9, p1, Landroidx/core/app/y$n;->w:Z

    .line 183
    invoke-virtual {v3, v4, v8, v9}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 186
    iget-object v3, p1, Landroidx/core/app/y$n;->j:Landroidx/core/graphics/drawable/IconCompat;

    .line 188
    const/4 v4, 0x0

    .line 189
    if-nez v3, :cond_4

    .line 191
    move-object v0, v4

    .line 192
    goto :goto_4

    .line 193
    :cond_4
    invoke-virtual {v3, v0}, Landroidx/core/graphics/drawable/IconCompat;->K(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 196
    move-result-object v0

    .line 197
    :goto_4
    invoke-virtual {v2, v0}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 200
    iget-object v0, p1, Landroidx/core/app/y$n;->r:Ljava/lang/CharSequence;

    .line 202
    invoke-virtual {v2, v0}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 205
    move-result-object v0

    .line 206
    iget-boolean v2, p1, Landroidx/core/app/y$n;->o:Z

    .line 208
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    .line 211
    move-result-object v0

    .line 212
    iget v2, p1, Landroidx/core/app/y$n;->m:I

    .line 214
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 217
    iget-object v0, p1, Landroidx/core/app/y$n;->q:Landroidx/core/app/y$y;

    .line 219
    instance-of v2, v0, Landroidx/core/app/y$o;

    .line 221
    if-eqz v2, :cond_5

    .line 223
    check-cast v0, Landroidx/core/app/y$o;

    .line 225
    invoke-virtual {v0}, Landroidx/core/app/y$o;->D()Ljava/util/ArrayList;

    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 232
    move-result v2

    .line 233
    move v3, v7

    .line 234
    :goto_5
    if-ge v3, v2, :cond_6

    .line 236
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 239
    move-result-object v8

    .line 240
    add-int/lit8 v3, v3, 0x1

    .line 242
    check-cast v8, Landroidx/core/app/y$b;

    .line 244
    invoke-direct {p0, v8}, Landroidx/core/app/a0;->b(Landroidx/core/app/y$b;)V

    .line 247
    goto :goto_5

    .line 248
    :cond_5
    iget-object v0, p1, Landroidx/core/app/y$n;->b:Ljava/util/ArrayList;

    .line 250
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 253
    move-result v2

    .line 254
    move v3, v7

    .line 255
    :goto_6
    if-ge v3, v2, :cond_6

    .line 257
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 260
    move-result-object v8

    .line 261
    add-int/lit8 v3, v3, 0x1

    .line 263
    check-cast v8, Landroidx/core/app/y$b;

    .line 265
    invoke-direct {p0, v8}, Landroidx/core/app/a0;->b(Landroidx/core/app/y$b;)V

    .line 268
    goto :goto_6

    .line 269
    :cond_6
    iget-object v0, p1, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 271
    if-eqz v0, :cond_7

    .line 273
    iget-object v2, p0, Landroidx/core/app/a0;->g:Landroid/os/Bundle;

    .line 275
    invoke-virtual {v2, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 278
    :cond_7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 280
    iget-object v2, p1, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 282
    iput-object v2, p0, Landroidx/core/app/a0;->d:Landroid/widget/RemoteViews;

    .line 284
    iget-object v2, p1, Landroidx/core/app/y$n;->J:Landroid/widget/RemoteViews;

    .line 286
    iput-object v2, p0, Landroidx/core/app/a0;->e:Landroid/widget/RemoteViews;

    .line 288
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 290
    iget-boolean v3, p1, Landroidx/core/app/y$n;->n:Z

    .line 292
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 295
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 297
    iget-boolean v3, p1, Landroidx/core/app/y$n;->A:Z

    .line 299
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 302
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 304
    iget-object v3, p1, Landroidx/core/app/y$n;->x:Ljava/lang/String;

    .line 306
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 309
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 311
    iget-object v3, p1, Landroidx/core/app/y$n;->z:Ljava/lang/String;

    .line 313
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setSortKey(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 316
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 318
    iget-boolean v3, p1, Landroidx/core/app/y$n;->y:Z

    .line 320
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setGroupSummary(Z)Landroid/app/Notification$Builder;

    .line 323
    iget v2, p1, Landroidx/core/app/y$n;->Q:I

    .line 325
    iput v2, p0, Landroidx/core/app/a0;->h:I

    .line 327
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 329
    iget-object v3, p1, Landroidx/core/app/y$n;->D:Ljava/lang/String;

    .line 331
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 334
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 336
    iget v3, p1, Landroidx/core/app/y$n;->F:I

    .line 338
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 341
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 343
    iget v3, p1, Landroidx/core/app/y$n;->G:I

    .line 345
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 348
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 350
    iget-object v3, p1, Landroidx/core/app/y$n;->H:Landroid/app/Notification;

    .line 352
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setPublicVersion(Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 355
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 357
    iget-object v3, v1, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 359
    iget-object v8, v1, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 361
    invoke-virtual {v2, v3, v8}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroid/app/Notification$Builder;

    .line 364
    const/16 v2, 0x1c

    .line 366
    if-ge v0, v2, :cond_8

    .line 368
    iget-object v0, p1, Landroidx/core/app/y$n;->c:Ljava/util/ArrayList;

    .line 370
    invoke-static {v0}, Landroidx/core/app/a0;->g(Ljava/util/List;)Ljava/util/List;

    .line 373
    move-result-object v0

    .line 374
    iget-object v3, p1, Landroidx/core/app/y$n;->X:Ljava/util/ArrayList;

    .line 376
    invoke-static {v0, v3}, Landroidx/core/app/a0;->e(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 379
    move-result-object v0

    .line 380
    goto :goto_7

    .line 381
    :cond_8
    iget-object v0, p1, Landroidx/core/app/y$n;->X:Ljava/util/ArrayList;

    .line 383
    :goto_7
    if-eqz v0, :cond_9

    .line 385
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 388
    move-result v3

    .line 389
    if-nez v3, :cond_9

    .line 391
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 394
    move-result-object v0

    .line 395
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 398
    move-result v3

    .line 399
    if-eqz v3, :cond_9

    .line 401
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 404
    move-result-object v3

    .line 405
    check-cast v3, Ljava/lang/String;

    .line 407
    iget-object v8, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 409
    invoke-virtual {v8, v3}, Landroid/app/Notification$Builder;->addPerson(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 412
    goto :goto_8

    .line 413
    :cond_9
    iget-object v0, p1, Landroidx/core/app/y$n;->K:Landroid/widget/RemoteViews;

    .line 415
    iput-object v0, p0, Landroidx/core/app/a0;->i:Landroid/widget/RemoteViews;

    .line 417
    iget-object v0, p1, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    .line 419
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 422
    move-result v0

    .line 423
    if-lez v0, :cond_c

    .line 425
    invoke-virtual {p1}, Landroidx/core/app/y$n;->t()Landroid/os/Bundle;

    .line 428
    move-result-object v0

    .line 429
    const-string v3, "android.car.EXTENSIONS"

    .line 431
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 434
    move-result-object v0

    .line 435
    if-nez v0, :cond_a

    .line 437
    new-instance v0, Landroid/os/Bundle;

    .line 439
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 442
    :cond_a
    new-instance v8, Landroid/os/Bundle;

    .line 444
    invoke-direct {v8, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 447
    new-instance v9, Landroid/os/Bundle;

    .line 449
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 452
    move v10, v7

    .line 453
    :goto_9
    iget-object v11, p1, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    .line 455
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 458
    move-result v11

    .line 459
    if-ge v10, v11, :cond_b

    .line 461
    invoke-static {v10}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 464
    move-result-object v11

    .line 465
    iget-object v12, p1, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    .line 467
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 470
    move-result-object v12

    .line 471
    check-cast v12, Landroidx/core/app/y$b;

    .line 473
    invoke-static {v12}, Landroidx/core/app/c0;->j(Landroidx/core/app/y$b;)Landroid/os/Bundle;

    .line 476
    move-result-object v12

    .line 477
    invoke-virtual {v9, v11, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 480
    add-int/lit8 v10, v10, 0x1

    .line 482
    goto :goto_9

    .line 483
    :cond_b
    const-string v10, "invisible_actions"

    .line 485
    invoke-virtual {v0, v10, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 488
    invoke-virtual {v8, v10, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 491
    invoke-virtual {p1}, Landroidx/core/app/y$n;->t()Landroid/os/Bundle;

    .line 494
    move-result-object v9

    .line 495
    invoke-virtual {v9, v3, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 498
    iget-object v0, p0, Landroidx/core/app/a0;->g:Landroid/os/Bundle;

    .line 500
    invoke-virtual {v0, v3, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 503
    :cond_c
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 505
    iget-object v3, p1, Landroidx/core/app/y$n;->W:Ljava/lang/Object;

    .line 507
    if-eqz v3, :cond_d

    .line 509
    iget-object v8, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 511
    invoke-static {v8, v3}, Landroidx/core/app/a0$c;->c(Landroid/app/Notification$Builder;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    .line 514
    :cond_d
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 516
    iget-object v8, p1, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 518
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 521
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 523
    iget-object v8, p1, Landroidx/core/app/y$n;->t:[Ljava/lang/CharSequence;

    .line 525
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setRemoteInputHistory([Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 528
    iget-object v3, p1, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 530
    if-eqz v3, :cond_e

    .line 532
    iget-object v8, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 534
    invoke-virtual {v8, v3}, Landroid/app/Notification$Builder;->setCustomContentView(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 537
    :cond_e
    iget-object v3, p1, Landroidx/core/app/y$n;->J:Landroid/widget/RemoteViews;

    .line 539
    if-eqz v3, :cond_f

    .line 541
    iget-object v8, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 543
    invoke-virtual {v8, v3}, Landroid/app/Notification$Builder;->setCustomBigContentView(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 546
    :cond_f
    iget-object v3, p1, Landroidx/core/app/y$n;->K:Landroid/widget/RemoteViews;

    .line 548
    if-eqz v3, :cond_10

    .line 550
    iget-object v8, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 552
    invoke-virtual {v8, v3}, Landroid/app/Notification$Builder;->setCustomHeadsUpContentView(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 555
    :cond_10
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 557
    iget v8, p1, Landroidx/core/app/y$n;->M:I

    .line 559
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setBadgeIconType(I)Landroid/app/Notification$Builder;

    .line 562
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 564
    iget-object v8, p1, Landroidx/core/app/y$n;->s:Ljava/lang/CharSequence;

    .line 566
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setSettingsText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 569
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 571
    iget-object v8, p1, Landroidx/core/app/y$n;->N:Ljava/lang/String;

    .line 573
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setShortcutId(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 576
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 578
    iget-wide v8, p1, Landroidx/core/app/y$n;->P:J

    .line 580
    invoke-virtual {v3, v8, v9}, Landroid/app/Notification$Builder;->setTimeoutAfter(J)Landroid/app/Notification$Builder;

    .line 583
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 585
    iget v8, p1, Landroidx/core/app/y$n;->Q:I

    .line 587
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setGroupAlertBehavior(I)Landroid/app/Notification$Builder;

    .line 590
    iget-boolean v3, p1, Landroidx/core/app/y$n;->C:Z

    .line 592
    if-eqz v3, :cond_11

    .line 594
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 596
    iget-boolean v8, p1, Landroidx/core/app/y$n;->B:Z

    .line 598
    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setColorized(Z)Landroid/app/Notification$Builder;

    .line 601
    :cond_11
    iget-object v3, p1, Landroidx/core/app/y$n;->L:Ljava/lang/String;

    .line 603
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 606
    move-result v3

    .line 607
    if-nez v3, :cond_12

    .line 609
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 611
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    .line 614
    move-result-object v3

    .line 615
    invoke-virtual {v3, v7}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 618
    move-result-object v3

    .line 619
    invoke-virtual {v3, v7, v7, v7}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 622
    move-result-object v3

    .line 623
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 626
    :cond_12
    if-lt v0, v2, :cond_13

    .line 628
    iget-object v0, p1, Landroidx/core/app/y$n;->c:Ljava/util/ArrayList;

    .line 630
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 633
    move-result v2

    .line 634
    :goto_a
    if-ge v7, v2, :cond_13

    .line 636
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 639
    move-result-object v3

    .line 640
    add-int/lit8 v7, v7, 0x1

    .line 642
    check-cast v3, Landroidx/core/app/k0;

    .line 644
    iget-object v8, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 646
    invoke-virtual {v3}, Landroidx/core/app/k0;->k()Landroid/app/Person;

    .line 649
    move-result-object v3

    .line 650
    invoke-static {v8, v3}, Landroidx/core/app/a0$f;->a(Landroid/app/Notification$Builder;Landroid/app/Person;)Landroid/app/Notification$Builder;

    .line 653
    goto :goto_a

    .line 654
    :cond_13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 656
    const/16 v2, 0x1d

    .line 658
    if-lt v0, v2, :cond_14

    .line 660
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 662
    iget-boolean v3, p1, Landroidx/core/app/y$n;->S:Z

    .line 664
    invoke-static {v2, v3}, Landroidx/core/app/a0$g;->a(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 667
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 669
    iget-object v3, p1, Landroidx/core/app/y$n;->T:Landroidx/core/app/y$m;

    .line 671
    invoke-static {v3}, Landroidx/core/app/y$m;->k(Landroidx/core/app/y$m;)Landroid/app/Notification$BubbleMetadata;

    .line 674
    move-result-object v3

    .line 675
    invoke-static {v2, v3}, Landroidx/core/app/a0$g;->b(Landroid/app/Notification$Builder;Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    .line 678
    iget-object v2, p1, Landroidx/core/app/y$n;->O:Landroidx/core/content/b0;

    .line 680
    if-eqz v2, :cond_14

    .line 682
    iget-object v3, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 684
    invoke-virtual {v2}, Landroidx/core/content/b0;->c()Landroid/content/LocusId;

    .line 687
    move-result-object v2

    .line 688
    invoke-static {v3, v2}, Landroidx/core/app/a0$g;->d(Landroid/app/Notification$Builder;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    .line 691
    :cond_14
    const/16 v2, 0x1f

    .line 693
    if-lt v0, v2, :cond_15

    .line 695
    iget v0, p1, Landroidx/core/app/y$n;->R:I

    .line 697
    if-eqz v0, :cond_15

    .line 699
    iget-object v2, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 701
    invoke-static {v2, v0}, Landroidx/core/app/a0$h;->b(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 704
    :cond_15
    iget-boolean p1, p1, Landroidx/core/app/y$n;->V:Z

    .line 706
    if-eqz p1, :cond_18

    .line 708
    iget-object p1, p0, Landroidx/core/app/a0;->c:Landroidx/core/app/y$n;

    .line 710
    iget-boolean p1, p1, Landroidx/core/app/y$n;->y:Z

    .line 712
    if-eqz p1, :cond_16

    .line 714
    iput v5, p0, Landroidx/core/app/a0;->h:I

    .line 716
    goto :goto_b

    .line 717
    :cond_16
    iput v6, p0, Landroidx/core/app/a0;->h:I

    .line 719
    :goto_b
    iget-object p1, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 721
    invoke-virtual {p1, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 724
    iget-object p1, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 726
    invoke-virtual {p1, v4}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    .line 729
    iget p1, v1, Landroid/app/Notification;->defaults:I

    .line 731
    and-int/lit8 p1, p1, -0x4

    .line 733
    iput p1, v1, Landroid/app/Notification;->defaults:I

    .line 735
    iget-object v0, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 737
    invoke-virtual {v0, p1}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 740
    iget-object p1, p0, Landroidx/core/app/a0;->c:Landroidx/core/app/y$n;

    .line 742
    iget-object p1, p1, Landroidx/core/app/y$n;->x:Ljava/lang/String;

    .line 744
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 747
    move-result p1

    .line 748
    if-eqz p1, :cond_17

    .line 750
    iget-object p1, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 752
    const-string v0, "silent"

    .line 754
    invoke-virtual {p1, v0}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 757
    :cond_17
    iget-object p1, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 759
    iget v0, p0, Landroidx/core/app/a0;->h:I

    .line 761
    invoke-virtual {p1, v0}, Landroid/app/Notification$Builder;->setGroupAlertBehavior(I)Landroid/app/Notification$Builder;

    .line 764
    :cond_18
    return-void
.end method

.method private b(Landroidx/core/app/y$b;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/core/app/y$b;->f()Landroidx/core/graphics/drawable/IconCompat;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/core/graphics/drawable/IconCompat;->J()Landroid/graphics/drawable/Icon;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, Landroidx/core/app/y$b;->j()Ljava/lang/CharSequence;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Landroidx/core/app/y$b;->a()Landroid/app/PendingIntent;

    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Landroid/app/Notification$Action$Builder;

    .line 23
    invoke-direct {v3, v0, v1, v2}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 26
    invoke-virtual {p1}, Landroidx/core/app/y$b;->g()[Landroidx/core/app/m0;

    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {p1}, Landroidx/core/app/y$b;->g()[Landroidx/core/app/m0;

    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Landroidx/core/app/m0;->d([Landroidx/core/app/m0;)[Landroid/app/RemoteInput;

    .line 39
    move-result-object v0

    .line 40
    array-length v1, v0

    .line 41
    const/4 v2, 0x0

    .line 42
    :goto_1
    if-ge v2, v1, :cond_1

    .line 44
    aget-object v4, v0, v2

    .line 46
    invoke-virtual {v3, v4}, Landroid/app/Notification$Action$Builder;->addRemoteInput(Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p1}, Landroidx/core/app/y$b;->d()Landroid/os/Bundle;

    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_2

    .line 58
    new-instance v0, Landroid/os/Bundle;

    .line 60
    invoke-virtual {p1}, Landroidx/core/app/y$b;->d()Landroid/os/Bundle;

    .line 63
    move-result-object v1

    .line 64
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    new-instance v0, Landroid/os/Bundle;

    .line 70
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 73
    :goto_2
    const-string v1, "android.support.allowGeneratedReplies"

    .line 75
    invoke-virtual {p1}, Landroidx/core/app/y$b;->b()Z

    .line 78
    move-result v2

    .line 79
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 82
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 84
    invoke-virtual {p1}, Landroidx/core/app/y$b;->b()Z

    .line 87
    move-result v2

    .line 88
    invoke-virtual {v3, v2}, Landroid/app/Notification$Action$Builder;->setAllowGeneratedReplies(Z)Landroid/app/Notification$Action$Builder;

    .line 91
    const-string v2, "android.support.action.semanticAction"

    .line 93
    invoke-virtual {p1}, Landroidx/core/app/y$b;->h()I

    .line 96
    move-result v4

    .line 97
    invoke-virtual {v0, v2, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 100
    const/16 v2, 0x1c

    .line 102
    if-lt v1, v2, :cond_3

    .line 104
    invoke-virtual {p1}, Landroidx/core/app/y$b;->h()I

    .line 107
    move-result v2

    .line 108
    invoke-static {v3, v2}, Landroidx/core/app/a0$f;->b(Landroid/app/Notification$Action$Builder;I)Landroid/app/Notification$Action$Builder;

    .line 111
    :cond_3
    const/16 v2, 0x1d

    .line 113
    if-lt v1, v2, :cond_4

    .line 115
    invoke-virtual {p1}, Landroidx/core/app/y$b;->l()Z

    .line 118
    move-result v2

    .line 119
    invoke-static {v3, v2}, Landroidx/core/app/a0$g;->c(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 122
    :cond_4
    const/16 v2, 0x1f

    .line 124
    if-lt v1, v2, :cond_5

    .line 126
    invoke-virtual {p1}, Landroidx/core/app/y$b;->k()Z

    .line 129
    move-result v1

    .line 130
    invoke-static {v3, v1}, Landroidx/core/app/a0$h;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 133
    :cond_5
    const-string v1, "android.support.action.showsUserInterface"

    .line 135
    invoke-virtual {p1}, Landroidx/core/app/y$b;->i()Z

    .line 138
    move-result p1

    .line 139
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 142
    invoke-virtual {v3, v0}, Landroid/app/Notification$Action$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 145
    iget-object p1, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 147
    invoke-virtual {v3}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p1, v0}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 154
    return-void
.end method

.method private static e(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 6
    return-object p0

    .line 7
    :cond_1
    new-instance v0, Landroidx/collection/d;

    .line 9
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 12
    move-result v1

    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    move-result v2

    .line 17
    add-int/2addr v2, v1

    .line 18
    invoke-direct {v0, v2}, Landroidx/collection/d;-><init>(I)V

    .line 21
    invoke-virtual {v0, p0}, Landroidx/collection/d;->addAll(Ljava/util/Collection;)Z

    .line 24
    invoke-virtual {v0, p1}, Landroidx/collection/d;->addAll(Ljava/util/Collection;)Z

    .line 27
    new-instance p0, Ljava/util/ArrayList;

    .line 29
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 32
    return-object p0
.end method

.method private static g(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/app/k0;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 10
    move-result v1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroidx/core/app/k0;

    .line 30
    invoke-virtual {v1}, Landroidx/core/app/k0;->j()Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method

.method private h(Landroid/app/Notification;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p1, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 4
    iput-object v0, p1, Landroid/app/Notification;->vibrate:[J

    .line 6
    iget v0, p1, Landroid/app/Notification;->defaults:I

    .line 8
    and-int/lit8 v0, v0, -0x4

    .line 10
    iput v0, p1, Landroid/app/Notification;->defaults:I

    .line 12
    return-void
.end method


# virtual methods
.method public a()Landroid/app/Notification$Builder;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 3
    return-object v0
.end method

.method public c()Landroid/app/Notification;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/a0;->c:Landroidx/core/app/y$n;

    .line 3
    iget-object v0, v0, Landroidx/core/app/y$n;->q:Landroidx/core/app/y$y;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p0}, Landroidx/core/app/y$y;->b(Landroidx/core/app/u;)V

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/core/app/a0;->d()Landroid/app/Notification;

    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Landroidx/core/app/a0;->c:Landroidx/core/app/y$n;

    .line 16
    iget-object v3, v2, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 18
    if-eqz v3, :cond_1

    .line 20
    iput-object v3, v1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 22
    :cond_1
    if-eqz v0, :cond_2

    .line 24
    iget-object v2, v2, Landroidx/core/app/y$n;->q:Landroidx/core/app/y$y;

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    :cond_2
    if-eqz v0, :cond_3

    .line 31
    iget-object v2, v1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 33
    if-eqz v2, :cond_3

    .line 35
    invoke-virtual {v0, v2}, Landroidx/core/app/y$y;->a(Landroid/os/Bundle;)V

    .line 38
    :cond_3
    return-object v1
.end method

.method protected d()Landroid/app/Notification;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/a0;->b:Landroid/app/Notification$Builder;

    .line 3
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method f()Landroid/content/Context;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/a0;->a:Landroid/content/Context;

    .line 3
    return-object v0
.end method
