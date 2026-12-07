.class public final Landroidx/compose/ui/graphics/q4;
.super Ljava/lang/Object;
.source "PathSvg.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/q4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPathSvg.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathSvg.kt\nandroidx/compose/ui/graphics/PathSvgKt\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n*L\n1#1,128:1\n57#2,6:129\n*S KotlinDebug\n*F\n+ 1 PathSvg.kt\nandroidx/compose/ui/graphics/PathSvgKt\n*L\n64#1:129,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001b\u0010\u0008\u001a\u00020\u0001*\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/d4;",
        "",
        "pathData",
        "",
        "a",
        "(Landroidx/compose/ui/graphics/d4;Ljava/lang/String;)V",
        "",
        "asDocument",
        "c",
        "(Landroidx/compose/ui/graphics/d4;Z)Ljava/lang/String;",
        "Landroidx/compose/ui/graphics/o4$a;",
        "type",
        "lastType",
        "b",
        "(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;",
        "ui-graphics"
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
        "SMAP\nPathSvg.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathSvg.kt\nandroidx/compose/ui/graphics/PathSvgKt\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n*L\n1#1,128:1\n57#2,6:129\n*S KotlinDebug\n*F\n+ 1 PathSvg.kt\nandroidx/compose/ui/graphics/PathSvgKt\n*L\n64#1:129,6\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/graphics/d4;Ljava/lang/String;)V
    .locals 1
    .param p0    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/vector/j;

    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/graphics/vector/j;-><init>()V

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/vector/j;->c(Ljava/lang/String;)Landroidx/compose/ui/graphics/vector/j;

    .line 9
    invoke-virtual {v0, p0}, Landroidx/compose/ui/graphics/vector/j;->h(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 12
    return-void
.end method

.method private static final b(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    if-eq p0, p1, :cond_5

    .line 3
    sget-object p1, Landroidx/compose/ui/graphics/q4$a;->a:[I

    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result p0

    .line 9
    aget p0, p1, p0

    .line 11
    const/4 p1, 0x1

    .line 12
    if-eq p0, p1, :cond_4

    .line 14
    const/4 p1, 0x2

    .line 15
    if-eq p0, p1, :cond_3

    .line 17
    const/4 p1, 0x3

    .line 18
    if-eq p0, p1, :cond_2

    .line 20
    const/4 p1, 0x5

    .line 21
    if-eq p0, p1, :cond_1

    .line 23
    const/4 p1, 0x6

    .line 24
    if-eq p0, p1, :cond_0

    .line 26
    const-string p0, ""

    .line 28
    return-object p0

    .line 29
    :cond_0
    const-string p0, "Z"

    .line 31
    return-object p0

    .line 32
    :cond_1
    const-string p0, "C"

    .line 34
    return-object p0

    .line 35
    :cond_2
    const-string p0, "Q"

    .line 37
    return-object p0

    .line 38
    :cond_3
    const-string p0, "L"

    .line 40
    return-object p0

    .line 41
    :cond_4
    const-string p0, "M"

    .line 43
    return-object p0

    .line 44
    :cond_5
    const-string p0, " "

    .line 46
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/graphics/d4;Z)Ljava/lang/String;
    .locals 12
    .param p0    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-interface {p0}, Landroidx/compose/ui/graphics/d4;->getBounds()Lo0/j;

    .line 9
    move-result-object v1

    .line 10
    const/16 v2, 0x20

    .line 12
    if-eqz p1, :cond_0

    .line 14
    const-string v3, "<svg xmlns=\"http://www.w3.org/2000/svg\" "

    .line 16
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    .line 21
    const-string v4, "viewBox=\""

    .line 23
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-virtual {v1}, Lo0/j;->t()F

    .line 29
    move-result v4

    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v1}, Lo0/j;->B()F

    .line 39
    move-result v4

    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v1}, Lo0/j;->x()F

    .line 49
    move-result v4

    .line 50
    invoke-virtual {v1}, Lo0/j;->t()F

    .line 53
    move-result v5

    .line 54
    sub-float/2addr v4, v5

    .line 55
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v1}, Lo0/j;->j()F

    .line 64
    move-result v4

    .line 65
    invoke-virtual {v1}, Lo0/j;->B()F

    .line 68
    move-result v1

    .line 69
    sub-float/2addr v4, v1

    .line 70
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, "\">"

    .line 75
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    const/16 v1, 0xa

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    :cond_0
    invoke-interface {p0}, Landroidx/compose/ui/graphics/d4;->iterator()Landroidx/compose/ui/graphics/j4;

    .line 93
    move-result-object v1

    .line 94
    const/16 v3, 0x8

    .line 96
    new-array v3, v3, [F

    .line 98
    sget-object v4, Landroidx/compose/ui/graphics/o4$a;->Done:Landroidx/compose/ui/graphics/o4$a;

    .line 100
    move-object v5, v1

    .line 101
    check-cast v5, Landroidx/compose/ui/graphics/y0;

    .line 103
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/y0;->hasNext()Z

    .line 106
    move-result v6

    .line 107
    if-eqz v6, :cond_4

    .line 109
    if-eqz p1, :cond_2

    .line 111
    invoke-interface {p0}, Landroidx/compose/ui/graphics/d4;->y()I

    .line 114
    move-result p0

    .line 115
    sget-object v6, Landroidx/compose/ui/graphics/f4;->b:Landroidx/compose/ui/graphics/f4$a;

    .line 117
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {}, Landroidx/compose/ui/graphics/f4;->a()I

    .line 123
    move-result v6

    .line 124
    if-ne p0, v6, :cond_1

    .line 126
    const-string p0, "  <path fill-rule=\"evenodd\" d=\""

    .line 128
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    goto :goto_0

    .line 132
    :cond_1
    const-string p0, "  <path d=\""

    .line 134
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    :cond_2
    :goto_0
    :pswitch_0
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/y0;->hasNext()Z

    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_3

    .line 143
    const/4 p0, 0x0

    .line 144
    const/4 v6, 0x2

    .line 145
    const/4 v7, 0x0

    .line 146
    invoke-static {v1, v3, p0, v6, v7}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 149
    move-result-object v7

    .line 150
    sget-object v8, Landroidx/compose/ui/graphics/q4$a;->a:[I

    .line 152
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 155
    move-result v9

    .line 156
    aget v8, v8, v9

    .line 158
    const/4 v9, 0x5

    .line 159
    const/4 v10, 0x4

    .line 160
    const/4 v11, 0x3

    .line 161
    packed-switch v8, :pswitch_data_0

    .line 164
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 166
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 169
    throw p0

    .line 170
    :pswitch_1
    sget-object p0, Landroidx/compose/ui/graphics/o4$a;->Close:Landroidx/compose/ui/graphics/o4$a;

    .line 172
    invoke-static {p0, v4}, Landroidx/compose/ui/graphics/q4;->b(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;

    .line 175
    move-result-object p0

    .line 176
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    goto/16 :goto_1

    .line 181
    :pswitch_2
    sget-object p0, Landroidx/compose/ui/graphics/o4$a;->Cubic:Landroidx/compose/ui/graphics/o4$a;

    .line 183
    invoke-static {p0, v4}, Landroidx/compose/ui/graphics/q4;->b(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;

    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    new-instance p0, Ljava/lang/StringBuilder;

    .line 192
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    aget v4, v3, v6

    .line 197
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 200
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 203
    aget v4, v3, v11

    .line 205
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 208
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 211
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    move-result-object p0

    .line 215
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    new-instance p0, Ljava/lang/StringBuilder;

    .line 220
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 223
    aget v4, v3, v10

    .line 225
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 228
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 231
    aget v4, v3, v9

    .line 233
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 236
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 239
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    move-result-object p0

    .line 243
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    new-instance p0, Ljava/lang/StringBuilder;

    .line 248
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    const/4 v4, 0x6

    .line 252
    aget v4, v3, v4

    .line 254
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 257
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 260
    const/4 v4, 0x7

    .line 261
    aget v4, v3, v4

    .line 263
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 266
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    move-result-object p0

    .line 270
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    goto/16 :goto_1

    .line 275
    :pswitch_3
    sget-object p0, Landroidx/compose/ui/graphics/o4$a;->Quadratic:Landroidx/compose/ui/graphics/o4$a;

    .line 277
    invoke-static {p0, v4}, Landroidx/compose/ui/graphics/q4;->b(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;

    .line 280
    move-result-object p0

    .line 281
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    new-instance p0, Ljava/lang/StringBuilder;

    .line 286
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    aget v4, v3, v6

    .line 291
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 294
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 297
    aget v4, v3, v11

    .line 299
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 302
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 305
    aget v4, v3, v10

    .line 307
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 310
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 313
    aget v4, v3, v9

    .line 315
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 318
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    move-result-object p0

    .line 322
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    goto :goto_1

    .line 326
    :pswitch_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 328
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 331
    sget-object v8, Landroidx/compose/ui/graphics/o4$a;->Line:Landroidx/compose/ui/graphics/o4$a;

    .line 333
    invoke-static {v8, v4}, Landroidx/compose/ui/graphics/q4;->b(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;

    .line 336
    move-result-object v4

    .line 337
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    aget v4, v3, v6

    .line 342
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 345
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 348
    aget v4, v3, v11

    .line 350
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 353
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    move-result-object p0

    .line 357
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    goto :goto_1

    .line 361
    :pswitch_5
    new-instance v6, Ljava/lang/StringBuilder;

    .line 363
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 366
    sget-object v8, Landroidx/compose/ui/graphics/o4$a;->Move:Landroidx/compose/ui/graphics/o4$a;

    .line 368
    invoke-static {v8, v4}, Landroidx/compose/ui/graphics/q4;->b(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;

    .line 371
    move-result-object v4

    .line 372
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    aget p0, v3, p0

    .line 377
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 380
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 383
    const/4 p0, 0x1

    .line 384
    aget p0, v3, p0

    .line 386
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 389
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    move-result-object p0

    .line 393
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    :goto_1
    move-object v4, v7

    .line 397
    goto/16 :goto_0

    .line 399
    :cond_3
    if-eqz p1, :cond_4

    .line 401
    const-string p0, "\"/>\n"

    .line 403
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    :cond_4
    if-eqz p1, :cond_5

    .line 408
    const-string p0, "</svg>\n"

    .line 410
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 416
    move-result-object p0

    .line 417
    return-object p0

    .line 161
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic d(Landroidx/compose/ui/graphics/d4;ZILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/q4;->c(Landroidx/compose/ui/graphics/d4;Z)Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
