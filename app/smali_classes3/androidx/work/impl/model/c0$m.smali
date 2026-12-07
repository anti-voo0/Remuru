.class Landroidx/work/impl/model/c0$m;
.super Ljava/lang/Object;
.source "WorkSpecDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/model/c0;->p(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Landroidx/work/impl/model/x$c;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/j2;

.field final synthetic b:Landroidx/work/impl/model/c0;


# direct methods
.method constructor <init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$_statement"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/model/c0$m;->a:Landroidx/room/j2;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 42
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 5
    invoke-static {v0}, Landroidx/work/impl/model/c0;->X(Landroidx/work/impl/model/c0;)Landroidx/room/u1;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 12
    :try_start_0
    iget-object v0, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 14
    invoke-static {v0}, Landroidx/work/impl/model/c0;->X(Landroidx/work/impl/model/c0;)Landroidx/room/u1;

    .line 17
    move-result-object v0

    .line 18
    iget-object v2, v1, Landroidx/work/impl/model/c0$m;->a:Landroidx/room/j2;

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-static {v0, v2, v4, v3}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 25
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    .line 28
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 31
    new-instance v3, Ljava/util/HashMap;

    .line 33
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 36
    :cond_0
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 39
    move-result v5

    .line 40
    const/4 v6, 0x0

    .line 41
    if-eqz v5, :cond_2

    .line 43
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 50
    move-result v7

    .line 51
    if-nez v7, :cond_1

    .line 53
    new-instance v7, Ljava/util/ArrayList;

    .line 55
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 58
    invoke-virtual {v0, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    goto :goto_1

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto/16 :goto_7

    .line 65
    :cond_1
    :goto_1
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_0

    .line 75
    new-instance v6, Ljava/util/ArrayList;

    .line 77
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 80
    invoke-virtual {v3, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const/4 v5, -0x1

    .line 85
    invoke-interface {v2, v5}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 88
    iget-object v5, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 90
    invoke-static {v5, v0}, Landroidx/work/impl/model/c0;->Y(Landroidx/work/impl/model/c0;Ljava/util/HashMap;)V

    .line 93
    iget-object v5, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 95
    invoke-static {v5, v3}, Landroidx/work/impl/model/c0;->Z(Landroidx/work/impl/model/c0;Ljava/util/HashMap;)V

    .line 98
    new-instance v5, Ljava/util/ArrayList;

    .line 100
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 103
    move-result v7

    .line 104
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 107
    :goto_2
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 110
    move-result v7

    .line 111
    if-eqz v7, :cond_7

    .line 113
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 116
    move-result-object v9

    .line 117
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 120
    move-result v7

    .line 121
    invoke-static {v7}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 124
    move-result-object v10

    .line 125
    const/4 v7, 0x2

    .line 126
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 129
    move-result-object v7

    .line 130
    invoke-static {v7}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 133
    move-result-object v11

    .line 134
    const/4 v7, 0x3

    .line 135
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 138
    move-result v19

    .line 139
    const/4 v7, 0x4

    .line 140
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 143
    move-result v26

    .line 144
    const/16 v7, 0xe

    .line 146
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 149
    move-result-wide v12

    .line 150
    const/16 v7, 0xf

    .line 152
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 155
    move-result-wide v14

    .line 156
    const/16 v7, 0x10

    .line 158
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 161
    move-result-wide v16

    .line 162
    const/16 v7, 0x11

    .line 164
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 167
    move-result v7

    .line 168
    invoke-static {v7}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 171
    move-result-object v20

    .line 172
    const/16 v7, 0x12

    .line 174
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 177
    move-result-wide v21

    .line 178
    const/16 v7, 0x13

    .line 180
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 183
    move-result-wide v23

    .line 184
    const/16 v7, 0x14

    .line 186
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 189
    move-result v25

    .line 190
    const/16 v7, 0x15

    .line 192
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 195
    move-result-wide v27

    .line 196
    const/16 v7, 0x16

    .line 198
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 201
    move-result v29

    .line 202
    const/4 v7, 0x5

    .line 203
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 206
    move-result v7

    .line 207
    invoke-static {v7}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 210
    move-result-object v32

    .line 211
    const/4 v7, 0x6

    .line 212
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 215
    move-result-object v7

    .line 216
    invoke-static {v7}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 219
    move-result-object v31

    .line 220
    const/4 v7, 0x7

    .line 221
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 224
    move-result v7

    .line 225
    if-eqz v7, :cond_3

    .line 227
    move/from16 v33, v4

    .line 229
    goto :goto_3

    .line 230
    :cond_3
    move/from16 v33, v6

    .line 232
    :goto_3
    const/16 v7, 0x8

    .line 234
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 237
    move-result v7

    .line 238
    if-eqz v7, :cond_4

    .line 240
    move/from16 v34, v4

    .line 242
    goto :goto_4

    .line 243
    :cond_4
    move/from16 v34, v6

    .line 245
    :goto_4
    const/16 v7, 0x9

    .line 247
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 250
    move-result v7

    .line 251
    if-eqz v7, :cond_5

    .line 253
    move/from16 v35, v4

    .line 255
    goto :goto_5

    .line 256
    :cond_5
    move/from16 v35, v6

    .line 258
    :goto_5
    const/16 v7, 0xa

    .line 260
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 263
    move-result v7

    .line 264
    if-eqz v7, :cond_6

    .line 266
    move/from16 v36, v4

    .line 268
    goto :goto_6

    .line 269
    :cond_6
    move/from16 v36, v6

    .line 271
    :goto_6
    const/16 v7, 0xb

    .line 273
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 276
    move-result-wide v37

    .line 277
    const/16 v7, 0xc

    .line 279
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 282
    move-result-wide v39

    .line 283
    const/16 v7, 0xd

    .line 285
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 288
    move-result-object v7

    .line 289
    invoke-static {v7}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 292
    move-result-object v41

    .line 293
    new-instance v18, Landroidx/work/e;

    .line 295
    move-object/from16 v30, v18

    .line 297
    invoke-direct/range {v30 .. v41}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 300
    move-object/from16 v18, v30

    .line 302
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 305
    move-result-object v7

    .line 306
    invoke-virtual {v0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    move-result-object v7

    .line 310
    move-object/from16 v30, v7

    .line 312
    check-cast v30, Ljava/util/ArrayList;

    .line 314
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 317
    move-result-object v7

    .line 318
    invoke-virtual {v3, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    move-result-object v7

    .line 322
    move-object/from16 v31, v7

    .line 324
    check-cast v31, Ljava/util/ArrayList;

    .line 326
    new-instance v8, Landroidx/work/impl/model/x$c;

    .line 328
    invoke-direct/range {v8 .. v31}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 331
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 334
    goto/16 :goto_2

    .line 336
    :cond_7
    iget-object v0, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 338
    invoke-static {v0}, Landroidx/work/impl/model/c0;->X(Landroidx/work/impl/model/c0;)Landroidx/room/u1;

    .line 341
    move-result-object v0

    .line 342
    invoke-virtual {v0}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 345
    :try_start_2
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 348
    iget-object v0, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 350
    invoke-static {v0}, Landroidx/work/impl/model/c0;->X(Landroidx/work/impl/model/c0;)Landroidx/room/u1;

    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 357
    return-object v5

    .line 358
    :catchall_1
    move-exception v0

    .line 359
    goto :goto_8

    .line 360
    :goto_7
    :try_start_3
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 363
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 364
    :goto_8
    iget-object v2, v1, Landroidx/work/impl/model/c0$m;->b:Landroidx/work/impl/model/c0;

    .line 366
    invoke-static {v2}, Landroidx/work/impl/model/c0;->X(Landroidx/work/impl/model/c0;)Landroidx/room/u1;

    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 373
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/model/c0$m;->a()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected finalize()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0$m;->a:Landroidx/room/j2;

    .line 3
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 6
    return-void
.end method
