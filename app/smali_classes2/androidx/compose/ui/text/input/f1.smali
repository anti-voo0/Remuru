.class public final Landroidx/compose/ui/text/input/f1;
.super Ljava/lang/Object;
.source "TextInputServiceAndroid.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1#2:583\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a#\u0010\u0008\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0013\u0010\u000c\u001a\u00020\u000b*\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroid/view/inputmethod/EditorInfo;",
        "",
        "i",
        "(Landroid/view/inputmethod/EditorInfo;)V",
        "Landroidx/compose/ui/text/input/u;",
        "imeOptions",
        "Landroidx/compose/ui/text/input/y0;",
        "textFieldValue",
        "h",
        "(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/text/input/y0;)V",
        "Landroid/view/Choreographer;",
        "Ljava/util/concurrent/Executor;",
        "d",
        "(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;",
        "",
        "bits",
        "flag",
        "",
        "g",
        "(II)Z",
        "",
        "a",
        "Ljava/lang/String;",
        "DEBUG_CLASS",
        "ui"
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
        "SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1#2:583\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "TextInputServiceAndroid"

    sput-object v0, Landroidx/compose/ui/text/input/f1;->a:Ljava/lang/String;

    return-void
.end method

.method public static synthetic a(Landroid/view/Choreographer;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/text/input/f1;->e(Landroid/view/Choreographer;Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method public static b(Ljava/lang/Runnable;J)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroid/view/inputmethod/EditorInfo;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/text/input/f1;->i(Landroid/view/inputmethod/EditorInfo;)V

    .line 4
    return-void
.end method

.method public static final d(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;
    .locals 1
    .param p0    # Landroid/view/Choreographer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/d1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/text/input/d1;-><init>(Landroid/view/Choreographer;)V

    .line 6
    return-object v0
.end method

.method private static final e(Landroid/view/Choreographer;Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/e1;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/text/input/e1;-><init>(Ljava/lang/Runnable;)V

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 9
    return-void
.end method

.method private static final f(Ljava/lang/Runnable;J)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    return-void
.end method

.method private static final g(II)Z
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

.method public static final h(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/text/input/y0;)V
    .locals 7
    .param p0    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->k()I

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
    const/4 v5, 0x6

    .line 17
    const/4 v6, 0x1

    .line 18
    if-ne v0, v2, :cond_1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->n()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v5, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/text/input/t;->e()I

    .line 35
    move-result v2

    .line 36
    if-ne v0, v2, :cond_2

    .line 38
    move v5, v6

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/text/input/t;->c()I

    .line 46
    move-result v2

    .line 47
    if-ne v0, v2, :cond_3

    .line 49
    move v5, v4

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/text/input/t;->d()I

    .line 57
    move-result v2

    .line 58
    if-ne v0, v2, :cond_4

    .line 60
    const/4 v5, 0x5

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    invoke-static {}, Landroidx/compose/ui/text/input/t;->f()I

    .line 68
    move-result v2

    .line 69
    if-ne v0, v2, :cond_5

    .line 71
    const/4 v5, 0x7

    .line 72
    goto :goto_0

    .line 73
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    .line 79
    move-result v2

    .line 80
    if-ne v0, v2, :cond_6

    .line 82
    move v5, v3

    .line 83
    goto :goto_0

    .line 84
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    invoke-static {}, Landroidx/compose/ui/text/input/t;->h()I

    .line 90
    move-result v2

    .line 91
    if-ne v0, v2, :cond_7

    .line 93
    const/4 v5, 0x4

    .line 94
    goto :goto_0

    .line 95
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-static {}, Landroidx/compose/ui/text/input/t;->b()I

    .line 101
    move-result v2

    .line 102
    if-ne v0, v2, :cond_17

    .line 104
    :goto_0
    iput v5, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 106
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->m()Landroidx/compose/ui/text/input/p0;

    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_8

    .line 112
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/p0;->a()Ljava/lang/String;

    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_8

    .line 118
    iput-object v0, p0, Landroid/view/inputmethod/EditorInfo;->privateImeOptions:Ljava/lang/String;

    .line 120
    :cond_8
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->l()I

    .line 123
    move-result v0

    .line 124
    sget-object v2, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 126
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->h()I

    .line 132
    move-result v5

    .line 133
    if-ne v0, v5, :cond_9

    .line 135
    iput v6, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 137
    goto/16 :goto_1

    .line 139
    :cond_9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->a()I

    .line 145
    move-result v5

    .line 146
    if-ne v0, v5, :cond_a

    .line 148
    iput v6, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 150
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 152
    const/high16 v2, -0x80000000

    .line 154
    or-int/2addr v0, v2

    .line 155
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 157
    goto :goto_1

    .line 158
    :cond_a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->d()I

    .line 164
    move-result v5

    .line 165
    if-ne v0, v5, :cond_b

    .line 167
    iput v4, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 169
    goto :goto_1

    .line 170
    :cond_b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->g()I

    .line 176
    move-result v4

    .line 177
    if-ne v0, v4, :cond_c

    .line 179
    iput v3, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 181
    goto :goto_1

    .line 182
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->j()I

    .line 188
    move-result v3

    .line 189
    if-ne v0, v3, :cond_d

    .line 191
    const/16 v0, 0x11

    .line 193
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 195
    goto :goto_1

    .line 196
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->c()I

    .line 202
    move-result v3

    .line 203
    if-ne v0, v3, :cond_e

    .line 205
    const/16 v0, 0x21

    .line 207
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 209
    goto :goto_1

    .line 210
    :cond_e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 216
    move-result v3

    .line 217
    if-ne v0, v3, :cond_f

    .line 219
    const/16 v0, 0x81

    .line 221
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 223
    goto :goto_1

    .line 224
    :cond_f
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->e()I

    .line 230
    move-result v3

    .line 231
    if-ne v0, v3, :cond_10

    .line 233
    const/16 v0, 0x12

    .line 235
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 237
    goto :goto_1

    .line 238
    :cond_10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->b()I

    .line 244
    move-result v2

    .line 245
    if-ne v0, v2, :cond_16

    .line 247
    const/16 v0, 0x2002

    .line 249
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 251
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->n()Z

    .line 254
    move-result v0

    .line 255
    if-nez v0, :cond_11

    .line 257
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 259
    invoke-static {v0, v6}, Landroidx/compose/ui/text/input/f1;->g(II)Z

    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_11

    .line 265
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 267
    const/high16 v2, 0x20000

    .line 269
    or-int/2addr v0, v2

    .line 270
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 272
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->k()I

    .line 275
    move-result v0

    .line 276
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 282
    move-result v1

    .line 283
    if-ne v0, v1, :cond_11

    .line 285
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 287
    const/high16 v1, 0x40000000    # 2.0f

    .line 289
    or-int/2addr v0, v1

    .line 290
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 292
    :cond_11
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 294
    invoke-static {v0, v6}, Landroidx/compose/ui/text/input/f1;->g(II)Z

    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_15

    .line 300
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->i()I

    .line 303
    move-result v0

    .line 304
    sget-object v1, Landroidx/compose/ui/text/input/a0;->b:Landroidx/compose/ui/text/input/a0$a;

    .line 306
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->a()I

    .line 312
    move-result v2

    .line 313
    if-ne v0, v2, :cond_12

    .line 315
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 317
    or-int/lit16 v0, v0, 0x1000

    .line 319
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 321
    goto :goto_2

    .line 322
    :cond_12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->e()I

    .line 328
    move-result v2

    .line 329
    if-ne v0, v2, :cond_13

    .line 331
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 333
    or-int/lit16 v0, v0, 0x2000

    .line 335
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 337
    goto :goto_2

    .line 338
    :cond_13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    invoke-static {}, Landroidx/compose/ui/text/input/a0;->c()I

    .line 344
    move-result v1

    .line 345
    if-ne v0, v1, :cond_14

    .line 347
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 349
    or-int/lit16 v0, v0, 0x4000

    .line 351
    iput v0, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 353
    :cond_14
    :goto_2
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/u;->h()Z

    .line 356
    move-result p1

    .line 357
    if-eqz p1, :cond_15

    .line 359
    iget p1, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 361
    const v0, 0x8000

    .line 364
    or-int/2addr p1, v0

    .line 365
    iput p1, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    .line 367
    :cond_15
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 370
    move-result-wide v0

    .line 371
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 374
    move-result p1

    .line 375
    iput p1, p0, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    .line 377
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 380
    move-result-wide v0

    .line 381
    const-wide v2, 0xffffffffL

    .line 386
    and-long/2addr v0, v2

    .line 387
    long-to-int p1, v0

    .line 388
    iput p1, p0, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    .line 390
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 393
    move-result-object p1

    .line 394
    invoke-static {p0, p1}, Landroidx/core/view/inputmethod/a;->k(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    .line 397
    iget p1, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 399
    const/high16 p2, 0x2000000

    .line 401
    or-int/2addr p1, p2

    .line 402
    iput p1, p0, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    .line 404
    return-void

    .line 405
    :cond_16
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 407
    const-string p1, "Invalid Keyboard Type"

    .line 409
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 412
    throw p0

    .line 413
    :cond_17
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 415
    const-string p1, "invalid ImeAction"

    .line 417
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 420
    throw p0
.end method

.method private static final i(Landroid/view/inputmethod/EditorInfo;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/emoji2/text/g;->q()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p0}, Landroidx/emoji2/text/g;->G(Landroid/view/inputmethod/EditorInfo;)V

    .line 15
    return-void
.end method
