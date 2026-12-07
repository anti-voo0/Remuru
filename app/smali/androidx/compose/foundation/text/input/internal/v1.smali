.class public final Landroidx/compose/foundation/text/input/internal/v1;
.super Ljava/lang/Object;
.source "EditorInfo.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEditorInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorInfo.android.kt\nandroidx/compose/foundation/text/input/internal/EditorInfo_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroid/view/inputmethod/EditorInfo;",
        "",
        "text",
        "Landroidx/compose/ui/text/t4;",
        "selection",
        "Landroidx/compose/ui/text/input/u;",
        "imeOptions",
        "",
        "",
        "contentMimeTypes",
        "",
        "b",
        "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/u;[Ljava/lang/String;)V",
        "",
        "bits",
        "flag",
        "",
        "a",
        "(II)Z",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEditorInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorInfo.android.kt\nandroidx/compose/foundation/text/input/internal/EditorInfo_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(II)Z
    .locals 0

    .prologue
    .line 1
    and-int/2addr p0, p1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public static final b(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/u;[Ljava/lang/String;)V
    .locals 8
    .param p0    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # [Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->k()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x3

    .line 15
    const/4 v4, 0x2

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x6

    .line 18
    const/4 v7, 0x1

    .line 19
    if-ne v0, v2, :cond_1

    .line 21
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->n()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v6, v5

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/input/t;->e()I

    .line 36
    move-result v2

    .line 37
    if-ne v0, v2, :cond_2

    .line 39
    move v6, v7

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/text/input/t;->c()I

    .line 47
    move-result v2

    .line 48
    if-ne v0, v2, :cond_3

    .line 50
    move v6, v4

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/text/input/t;->d()I

    .line 58
    move-result v2

    .line 59
    if-ne v0, v2, :cond_4

    .line 61
    const/4 v6, 0x5

    .line 62
    goto :goto_0

    .line 63
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/ui/text/input/t;->f()I

    .line 69
    move-result v2

    .line 70
    if-ne v0, v2, :cond_5

    .line 72
    const/4 v6, 0x7

    .line 73
    goto :goto_0

    .line 74
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    .line 80
    move-result v2

    .line 81
    if-ne v0, v2, :cond_6

    .line 83
    move v6, v3

    .line 84
    goto :goto_0

    .line 85
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    invoke-static {}, Landroidx/compose/ui/text/input/t;->h()I

    .line 91
    move-result v2

    .line 92
    if-ne v0, v2, :cond_7

    .line 94
    const/4 v6, 0x4

    .line 95
    goto :goto_0

    .line 96
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-static {}, Landroidx/compose/ui/text/input/t;->b()I

    .line 102
    move-result v2

    .line 103
    if-ne v0, v2, :cond_1b

    .line 105
    :goto_0
    iput v6, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 107
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->m()Landroidx/compose/ui/text/input/p0;

    .line 110
    move-result-object v0

    .line 111
    if-eqz v0, :cond_8

    .line 113
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/p0;->a()Ljava/lang/String;

    .line 116
    move-result-object v0

    .line 117
    if-eqz v0, :cond_8

    .line 119
    iput-object v0, p0, Landroid/view/inputmethod/EditorInfo;->privateImeOptions:Ljava/lang/String;

    .line 121
    :cond_8
    sget-object v0, Landroidx/compose/foundation/text/input/internal/j4;->a:Landroidx/compose/foundation/text/input/internal/j4;

    .line 123
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->j()La1/e;

    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v0, p0, v2}, Landroidx/compose/foundation/text/input/internal/j4;->a(Landroid/view/inputmethod/EditorInfo;La1/e;)V

    .line 130
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->l()I

    .line 133
    move-result v0

    .line 134
    sget-object v2, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 136
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    .line 142
    move-result v6

    .line 143
    if-ne v0, v6, :cond_9

    .line 145
    :goto_1
    move v3, v7

    .line 146
    goto :goto_2

    .line 147
    :cond_9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->a()I

    .line 153
    move-result v6

    .line 154
    if-ne v0, v6, :cond_a

    .line 156
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 158
    const/high16 v3, -0x80000000

    .line 160
    or-int/2addr v0, v3

    .line 161
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 163
    goto :goto_1

    .line 164
    :cond_a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->d()I

    .line 170
    move-result v6

    .line 171
    if-ne v0, v6, :cond_b

    .line 173
    move v3, v4

    .line 174
    goto :goto_2

    .line 175
    :cond_b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->g()I

    .line 181
    move-result v4

    .line 182
    if-ne v0, v4, :cond_c

    .line 184
    goto :goto_2

    .line 185
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->j()I

    .line 191
    move-result v3

    .line 192
    if-ne v0, v3, :cond_d

    .line 194
    const/16 v3, 0x11

    .line 196
    goto :goto_2

    .line 197
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->c()I

    .line 203
    move-result v3

    .line 204
    if-ne v0, v3, :cond_e

    .line 206
    const/16 v3, 0x21

    .line 208
    goto :goto_2

    .line 209
    :cond_e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 215
    move-result v3

    .line 216
    if-ne v0, v3, :cond_f

    .line 218
    const/16 v3, 0x81

    .line 220
    goto :goto_2

    .line 221
    :cond_f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->e()I

    .line 227
    move-result v3

    .line 228
    if-ne v0, v3, :cond_10

    .line 230
    const/16 v3, 0x12

    .line 232
    goto :goto_2

    .line 233
    :cond_10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->b()I

    .line 239
    move-result v3

    .line 240
    if-ne v0, v3, :cond_1a

    .line 242
    const/16 v3, 0x2002

    .line 244
    :goto_2
    iput v3, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 246
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->n()Z

    .line 249
    move-result v0

    .line 250
    if-nez v0, :cond_11

    .line 252
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 254
    invoke-static {v0, v7}, Landroidx/compose/foundation/text/input/internal/v1;->a(II)Z

    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_11

    .line 260
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 262
    const/high16 v3, 0x20000

    .line 264
    or-int/2addr v0, v3

    .line 265
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 267
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->k()I

    .line 270
    move-result v0

    .line 271
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 277
    move-result v1

    .line 278
    if-ne v0, v1, :cond_11

    .line 280
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 282
    const/high16 v1, 0x40000000    # 2.0f

    .line 284
    or-int/2addr v0, v1

    .line 285
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 287
    :cond_11
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 289
    invoke-static {v0, v7}, Landroidx/compose/foundation/text/input/internal/v1;->a(II)Z

    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_15

    .line 295
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->i()I

    .line 298
    move-result v0

    .line 299
    sget-object v1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    .line 301
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->a()I

    .line 307
    move-result v3

    .line 308
    if-ne v0, v3, :cond_12

    .line 310
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 312
    or-int/lit16 v0, v0, 0x1000

    .line 314
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 316
    goto :goto_3

    .line 317
    :cond_12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->e()I

    .line 323
    move-result v3

    .line 324
    if-ne v0, v3, :cond_13

    .line 326
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 328
    or-int/lit16 v0, v0, 0x2000

    .line 330
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 332
    goto :goto_3

    .line 333
    :cond_13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->c()I

    .line 339
    move-result v1

    .line 340
    if-ne v0, v1, :cond_14

    .line 342
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 344
    or-int/lit16 v0, v0, 0x4000

    .line 346
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 348
    :cond_14
    :goto_3
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->h()Z

    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_15

    .line 354
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 356
    const v1, 0x8000

    .line 359
    or-int/2addr v0, v1

    .line 360
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 362
    :cond_15
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 365
    move-result v0

    .line 366
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    .line 368
    const-wide v0, 0xffffffffL

    .line 373
    and-long/2addr p2, v0

    .line 374
    long-to-int p2, p2

    .line 375
    iput p2, p0, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    .line 377
    invoke-static {p0, p1}, Landroidx/core/view/inputmethod/a;->k(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    .line 380
    if-eqz p5, :cond_16

    .line 382
    iput-object p5, p0, Landroid/view/inputmethod/EditorInfo;->contentMimeTypes:[Ljava/lang/String;

    .line 384
    :cond_16
    iget p1, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 386
    const/high16 p2, 0x2000000

    .line 388
    or-int/2addr p1, p2

    .line 389
    iput p1, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 391
    invoke-static {}, Landroidx/compose/foundation/text/handwriting/m;->a()Z

    .line 394
    move-result p1

    .line 395
    if-eqz p1, :cond_19

    .line 397
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->l()I

    .line 400
    move-result p1

    .line 401
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 404
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 407
    move-result p2

    .line 408
    if-ne p1, p2, :cond_17

    .line 410
    goto :goto_4

    .line 411
    :cond_17
    invoke-virtual {p4}, Landroidx/compose/ui/text/input/u;->l()I

    .line 414
    move-result p1

    .line 415
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 418
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->e()I

    .line 421
    move-result p2

    .line 422
    if-ne p1, p2, :cond_18

    .line 424
    goto :goto_4

    .line 425
    :cond_18
    invoke-static {p0, v7}, Landroidx/core/view/inputmethod/a;->l(Landroid/view/inputmethod/EditorInfo;Z)V

    .line 428
    sget-object p1, Landroidx/compose/foundation/text/input/internal/u1;->a:Landroidx/compose/foundation/text/input/internal/u1;

    .line 430
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/input/internal/u1;->a(Landroid/view/inputmethod/EditorInfo;)V

    .line 433
    return-void

    .line 434
    :cond_19
    :goto_4
    invoke-static {p0, v5}, Landroidx/core/view/inputmethod/a;->l(Landroid/view/inputmethod/EditorInfo;Z)V

    .line 437
    return-void

    .line 438
    :cond_1a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 440
    const-string p1, "Invalid Keyboard Type"

    .line 442
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 445
    throw p0

    .line 446
    :cond_1b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 448
    const-string p1, "invalid ImeAction"

    .line 450
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 453
    throw p0
.end method

.method public static synthetic c(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/u;[Ljava/lang/String;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x8

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-wide v2, p2

    .line 9
    move-object v4, p4

    .line 10
    move-object v5, p5

    .line 11
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/v1;->b(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/u;[Ljava/lang/String;)V

    .line 14
    return-void
.end method
