.class public final Landroidx/compose/ui/graphics/f0;
.super Ljava/lang/Object;
.source "AndroidBlendMode.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/f0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0013\u0010\u0008\u001a\u00020\u0007*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0007H\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/n1;",
        "",
        "a",
        "(I)Z",
        "Landroid/graphics/PorterDuff$Mode;",
        "d",
        "(I)Landroid/graphics/PorterDuff$Mode;",
        "Landroid/graphics/BlendMode;",
        "b",
        "(I)Landroid/graphics/BlendMode;",
        "c",
        "(Landroid/graphics/BlendMode;)I",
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


# direct methods
.method public static final a(I)Z
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-ge v0, v1, :cond_2

    .line 7
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 15
    move-result v0

    .line 16
    if-ne p0, v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/graphics/f0;->d(I)Landroid/graphics/PorterDuff$Mode;

    .line 22
    move-result-object p0

    .line 23
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 25
    if-eq p0, v0, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method public static final b(I)Landroid/graphics/BlendMode;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/l;->a()Landroid/graphics/BlendMode;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->x()I

    .line 23
    move-result v1

    .line 24
    if-ne p0, v1, :cond_1

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/d;->a()Landroid/graphics/BlendMode;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->g()I

    .line 37
    move-result v1

    .line 38
    if-ne p0, v1, :cond_2

    .line 40
    invoke-static {}, Landroidx/compose/ui/graphics/p;->a()Landroid/graphics/BlendMode;

    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 51
    move-result v1

    .line 52
    if-ne p0, v1, :cond_3

    .line 54
    invoke-static {}, Landroidx/compose/ui/graphics/o;->a()Landroid/graphics/BlendMode;

    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->k()I

    .line 65
    move-result v1

    .line 66
    if-ne p0, v1, :cond_4

    .line 68
    invoke-static {}, Landroidx/compose/ui/graphics/q;->a()Landroid/graphics/BlendMode;

    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 79
    move-result v1

    .line 80
    if-ne p0, v1, :cond_5

    .line 82
    invoke-static {}, Landroidx/compose/ui/graphics/r;->a()Landroid/graphics/BlendMode;

    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->i()I

    .line 93
    move-result v1

    .line 94
    if-ne p0, v1, :cond_6

    .line 96
    invoke-static {}, Landroidx/compose/ui/graphics/s;->a()Landroid/graphics/BlendMode;

    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->A()I

    .line 107
    move-result v1

    .line 108
    if-ne p0, v1, :cond_7

    .line 110
    invoke-static {}, Landroidx/compose/ui/graphics/t;->a()Landroid/graphics/BlendMode;

    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->j()I

    .line 121
    move-result v1

    .line 122
    if-ne p0, v1, :cond_8

    .line 124
    invoke-static {}, Landroidx/compose/ui/graphics/u;->a()Landroid/graphics/BlendMode;

    .line 127
    move-result-object p0

    .line 128
    return-object p0

    .line 129
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->y()I

    .line 135
    move-result v1

    .line 136
    if-ne p0, v1, :cond_9

    .line 138
    invoke-static {}, Landroidx/compose/ui/graphics/v;->a()Landroid/graphics/BlendMode;

    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->h()I

    .line 149
    move-result v1

    .line 150
    if-ne p0, v1, :cond_a

    .line 152
    invoke-static {}, Landroidx/compose/ui/graphics/w;->a()Landroid/graphics/BlendMode;

    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->C()I

    .line 163
    move-result v1

    .line 164
    if-ne p0, v1, :cond_b

    .line 166
    invoke-static {}, Landroidx/compose/ui/graphics/x;->a()Landroid/graphics/BlendMode;

    .line 169
    move-result-object p0

    .line 170
    return-object p0

    .line 171
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->t()I

    .line 177
    move-result v1

    .line 178
    if-ne p0, v1, :cond_c

    .line 180
    invoke-static {}, Landroidx/compose/ui/graphics/y;->a()Landroid/graphics/BlendMode;

    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :cond_c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->q()I

    .line 191
    move-result v1

    .line 192
    if-ne p0, v1, :cond_d

    .line 194
    invoke-static {}, Landroidx/compose/ui/graphics/z;->a()Landroid/graphics/BlendMode;

    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :cond_d
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->v()I

    .line 205
    move-result v1

    .line 206
    if-ne p0, v1, :cond_e

    .line 208
    invoke-static {}, Landroidx/compose/ui/graphics/a0;->a()Landroid/graphics/BlendMode;

    .line 211
    move-result-object p0

    .line 212
    return-object p0

    .line 213
    :cond_e
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->s()I

    .line 219
    move-result v1

    .line 220
    if-ne p0, v1, :cond_f

    .line 222
    invoke-static {}, Landroidx/compose/ui/graphics/b0;->a()Landroid/graphics/BlendMode;

    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :cond_f
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->e()I

    .line 233
    move-result v1

    .line 234
    if-ne p0, v1, :cond_10

    .line 236
    invoke-static {}, Landroidx/compose/ui/graphics/c0;->a()Landroid/graphics/BlendMode;

    .line 239
    move-result-object p0

    .line 240
    return-object p0

    .line 241
    :cond_10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->o()I

    .line 247
    move-result v1

    .line 248
    if-ne p0, v1, :cond_11

    .line 250
    invoke-static {}, Landroidx/compose/ui/graphics/d0;->a()Landroid/graphics/BlendMode;

    .line 253
    move-result-object p0

    .line 254
    return-object p0

    .line 255
    :cond_11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->d()I

    .line 261
    move-result v1

    .line 262
    if-ne p0, v1, :cond_12

    .line 264
    invoke-static {}, Landroidx/compose/ui/graphics/b;->a()Landroid/graphics/BlendMode;

    .line 267
    move-result-object p0

    .line 268
    return-object p0

    .line 269
    :cond_12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->c()I

    .line 275
    move-result v1

    .line 276
    if-ne p0, v1, :cond_13

    .line 278
    invoke-static {}, Landroidx/compose/ui/graphics/c;->a()Landroid/graphics/BlendMode;

    .line 281
    move-result-object p0

    .line 282
    return-object p0

    .line 283
    :cond_13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->m()I

    .line 289
    move-result v1

    .line 290
    if-ne p0, v1, :cond_14

    .line 292
    invoke-static {}, Landroidx/compose/ui/graphics/e;->a()Landroid/graphics/BlendMode;

    .line 295
    move-result-object p0

    .line 296
    return-object p0

    .line 297
    :cond_14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->w()I

    .line 303
    move-result v1

    .line 304
    if-ne p0, v1, :cond_15

    .line 306
    invoke-static {}, Landroidx/compose/ui/graphics/f;->a()Landroid/graphics/BlendMode;

    .line 309
    move-result-object p0

    .line 310
    return-object p0

    .line 311
    :cond_15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 314
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->f()I

    .line 317
    move-result v1

    .line 318
    if-ne p0, v1, :cond_16

    .line 320
    invoke-static {}, Landroidx/compose/ui/graphics/g;->a()Landroid/graphics/BlendMode;

    .line 323
    move-result-object p0

    .line 324
    return-object p0

    .line 325
    :cond_16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 328
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->l()I

    .line 331
    move-result v1

    .line 332
    if-ne p0, v1, :cond_17

    .line 334
    invoke-static {}, Landroidx/compose/ui/graphics/h;->a()Landroid/graphics/BlendMode;

    .line 337
    move-result-object p0

    .line 338
    return-object p0

    .line 339
    :cond_17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 342
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->r()I

    .line 345
    move-result v1

    .line 346
    if-ne p0, v1, :cond_18

    .line 348
    invoke-static {}, Landroidx/compose/ui/graphics/i;->a()Landroid/graphics/BlendMode;

    .line 351
    move-result-object p0

    .line 352
    return-object p0

    .line 353
    :cond_18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->n()I

    .line 359
    move-result v1

    .line 360
    if-ne p0, v1, :cond_19

    .line 362
    invoke-static {}, Landroidx/compose/ui/graphics/j;->a()Landroid/graphics/BlendMode;

    .line 365
    move-result-object p0

    .line 366
    return-object p0

    .line 367
    :cond_19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->u()I

    .line 373
    move-result v1

    .line 374
    if-ne p0, v1, :cond_1a

    .line 376
    invoke-static {}, Landroidx/compose/ui/graphics/k;->a()Landroid/graphics/BlendMode;

    .line 379
    move-result-object p0

    .line 380
    return-object p0

    .line 381
    :cond_1a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->b()I

    .line 387
    move-result v1

    .line 388
    if-ne p0, v1, :cond_1b

    .line 390
    invoke-static {}, Landroidx/compose/ui/graphics/m;->a()Landroid/graphics/BlendMode;

    .line 393
    move-result-object p0

    .line 394
    return-object p0

    .line 395
    :cond_1b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->p()I

    .line 401
    move-result v0

    .line 402
    if-ne p0, v0, :cond_1c

    .line 404
    invoke-static {}, Landroidx/compose/ui/graphics/n;->a()Landroid/graphics/BlendMode;

    .line 407
    move-result-object p0

    .line 408
    return-object p0

    .line 409
    :cond_1c
    invoke-static {}, Landroidx/compose/ui/graphics/o;->a()Landroid/graphics/BlendMode;

    .line 412
    move-result-object p0

    .line 413
    return-object p0
.end method

.method public static final c(Landroid/graphics/BlendMode;)I
    .locals 1
    .param p0    # Landroid/graphics/BlendMode;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/f0$a;->a:[I

    .line 3
    invoke-static {p0}, Landroidx/compose/ui/graphics/a;->a(Landroid/graphics/BlendMode;)I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    packed-switch p0, :pswitch_data_0

    .line 12
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 14
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 17
    throw p0

    .line 18
    :pswitch_0
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->p()I

    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :pswitch_1
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->b()I

    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :pswitch_2
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->u()I

    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :pswitch_3
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 50
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->n()I

    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :pswitch_4
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->r()I

    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :pswitch_5
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 70
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->l()I

    .line 76
    move-result p0

    .line 77
    return p0

    .line 78
    :pswitch_6
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 80
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->f()I

    .line 86
    move-result p0

    .line 87
    return p0

    .line 88
    :pswitch_7
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 90
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->w()I

    .line 96
    move-result p0

    .line 97
    return p0

    .line 98
    :pswitch_8
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 100
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->m()I

    .line 106
    move-result p0

    .line 107
    return p0

    .line 108
    :pswitch_9
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 110
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->c()I

    .line 116
    move-result p0

    .line 117
    return p0

    .line 118
    :pswitch_a
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 120
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->d()I

    .line 126
    move-result p0

    .line 127
    return p0

    .line 128
    :pswitch_b
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 130
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->o()I

    .line 136
    move-result p0

    .line 137
    return p0

    .line 138
    :pswitch_c
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->e()I

    .line 146
    move-result p0

    .line 147
    return p0

    .line 148
    :pswitch_d
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->s()I

    .line 156
    move-result p0

    .line 157
    return p0

    .line 158
    :pswitch_e
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 160
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->v()I

    .line 166
    move-result p0

    .line 167
    return p0

    .line 168
    :pswitch_f
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 170
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->q()I

    .line 176
    move-result p0

    .line 177
    return p0

    .line 178
    :pswitch_10
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 180
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->t()I

    .line 186
    move-result p0

    .line 187
    return p0

    .line 188
    :pswitch_11
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 190
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->C()I

    .line 196
    move-result p0

    .line 197
    return p0

    .line 198
    :pswitch_12
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 200
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->h()I

    .line 206
    move-result p0

    .line 207
    return p0

    .line 208
    :pswitch_13
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 210
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->y()I

    .line 216
    move-result p0

    .line 217
    return p0

    .line 218
    :pswitch_14
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 220
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->j()I

    .line 226
    move-result p0

    .line 227
    return p0

    .line 228
    :pswitch_15
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 230
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->A()I

    .line 236
    move-result p0

    .line 237
    return p0

    .line 238
    :pswitch_16
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 240
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->i()I

    .line 246
    move-result p0

    .line 247
    return p0

    .line 248
    :pswitch_17
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 250
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 256
    move-result p0

    .line 257
    return p0

    .line 258
    :pswitch_18
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 260
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->k()I

    .line 266
    move-result p0

    .line 267
    return p0

    .line 268
    :pswitch_19
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 270
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 276
    move-result p0

    .line 277
    return p0

    .line 278
    :pswitch_1a
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 280
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->g()I

    .line 286
    move-result p0

    .line 287
    return p0

    .line 288
    :pswitch_1b
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 290
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->x()I

    .line 296
    move-result p0

    .line 297
    return p0

    .line 298
    :pswitch_1c
    sget-object p0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 300
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 306
    move-result p0

    .line 307
    return p0

    .line 9
    nop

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

.method public static final d(I)Landroid/graphics/PorterDuff$Mode;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->x()I

    .line 21
    move-result v1

    .line 22
    if-ne p0, v1, :cond_1

    .line 24
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->g()I

    .line 33
    move-result v1

    .line 34
    if-ne p0, v1, :cond_2

    .line 36
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST:Landroid/graphics/PorterDuff$Mode;

    .line 38
    return-object p0

    .line 39
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 45
    move-result v1

    .line 46
    if-ne p0, v1, :cond_3

    .line 48
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 50
    return-object p0

    .line 51
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->k()I

    .line 57
    move-result v1

    .line 58
    if-ne p0, v1, :cond_4

    .line 60
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 62
    return-object p0

    .line 63
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->z()I

    .line 69
    move-result v1

    .line 70
    if-ne p0, v1, :cond_5

    .line 72
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 74
    return-object p0

    .line 75
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->i()I

    .line 81
    move-result v1

    .line 82
    if-ne p0, v1, :cond_6

    .line 84
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 86
    return-object p0

    .line 87
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->A()I

    .line 93
    move-result v1

    .line 94
    if-ne p0, v1, :cond_7

    .line 96
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 98
    return-object p0

    .line 99
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->j()I

    .line 105
    move-result v1

    .line 106
    if-ne p0, v1, :cond_8

    .line 108
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 110
    return-object p0

    .line 111
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->y()I

    .line 117
    move-result v1

    .line 118
    if-ne p0, v1, :cond_9

    .line 120
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 122
    return-object p0

    .line 123
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->h()I

    .line 129
    move-result v1

    .line 130
    if-ne p0, v1, :cond_a

    .line 132
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DST_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 134
    return-object p0

    .line 135
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->C()I

    .line 141
    move-result v1

    .line 142
    if-ne p0, v1, :cond_b

    .line 144
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->XOR:Landroid/graphics/PorterDuff$Mode;

    .line 146
    return-object p0

    .line 147
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->t()I

    .line 153
    move-result v1

    .line 154
    if-ne p0, v1, :cond_c

    .line 156
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 158
    return-object p0

    .line 159
    :cond_c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->v()I

    .line 165
    move-result v1

    .line 166
    if-ne p0, v1, :cond_d

    .line 168
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SCREEN:Landroid/graphics/PorterDuff$Mode;

    .line 170
    return-object p0

    .line 171
    :cond_d
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->s()I

    .line 177
    move-result v1

    .line 178
    if-ne p0, v1, :cond_e

    .line 180
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->OVERLAY:Landroid/graphics/PorterDuff$Mode;

    .line 182
    return-object p0

    .line 183
    :cond_e
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->e()I

    .line 189
    move-result v1

    .line 190
    if-ne p0, v1, :cond_f

    .line 192
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->DARKEN:Landroid/graphics/PorterDuff$Mode;

    .line 194
    return-object p0

    .line 195
    :cond_f
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->o()I

    .line 201
    move-result v1

    .line 202
    if-ne p0, v1, :cond_10

    .line 204
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->LIGHTEN:Landroid/graphics/PorterDuff$Mode;

    .line 206
    return-object p0

    .line 207
    :cond_10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->q()I

    .line 213
    move-result v0

    .line 214
    if-ne p0, v0, :cond_11

    .line 216
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->MULTIPLY:Landroid/graphics/PorterDuff$Mode;

    .line 218
    return-object p0

    .line 219
    :cond_11
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 221
    return-object p0
.end method
