.class final Landroidx/compose/material/oj$k;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/oj;->q0(Landroidx/compose/ui/g0;ZILkotlin/ranges/ClosedFloatingPointRange;FZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/input/key/c;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Lkotlin/ranges/ClosedFloatingPointRange;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:I

.field final synthetic d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic e:F

.field final synthetic f:Z

.field final synthetic g:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(ZLkotlin/ranges/ClosedFloatingPointRange;ILandroidx/compose/runtime/d9;FZLandroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;I",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;>;FZ",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material/oj$k;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 5
    iput p3, p0, Landroidx/compose/material/oj$k;->c:I

    .line 7
    iput-object p4, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 9
    iput p5, p0, Landroidx/compose/material/oj$k;->e:F

    .line 11
    iput-boolean p6, p0, Landroidx/compose/material/oj$k;->f:Z

    .line 13
    iput-object p7, p0, Landroidx/compose/material/oj$k;->g:Landroidx/compose/runtime/d9;

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 9

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/oj$k;->a:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 11
    move-result v0

    .line 12
    sget-object v1, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-ne v0, v1, :cond_c

    .line 25
    iget-object v0, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 27
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/Number;

    .line 33
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 39
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/Number;

    .line 45
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 48
    move-result v1

    .line 49
    sub-float/2addr v0, v1

    .line 50
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 53
    move-result v0

    .line 54
    iget v1, p0, Landroidx/compose/material/oj$k;->c:I

    .line 56
    if-lez v1, :cond_1

    .line 58
    add-int/2addr v1, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/16 v1, 0x64

    .line 62
    :goto_0
    int-to-float v4, v1

    .line 63
    div-float/2addr v0, v4

    .line 64
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 67
    move-result p1

    .line 68
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 71
    move-result-wide v4

    .line 72
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 80
    move-result-wide v6

    .line 81
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_3

    .line 87
    iget-object p1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 89
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 95
    iget v1, p0, Landroidx/compose/material/oj$k;->e:F

    .line 97
    add-float/2addr v1, v0

    .line 98
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 101
    move-result-object v0

    .line 102
    iget-object v1, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 104
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 107
    move-result-object v0

    .line 108
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    :cond_2
    :goto_1
    move v2, v3

    .line 112
    goto/16 :goto_4

    .line 114
    :cond_3
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 117
    move-result-wide v6

    .line 118
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_4

    .line 124
    iget-object p1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 126
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 132
    iget v1, p0, Landroidx/compose/material/oj$k;->e:F

    .line 134
    sub-float/2addr v1, v0

    .line 135
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 138
    move-result-object v0

    .line 139
    iget-object v1, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 141
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 144
    move-result-object v0

    .line 145
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    goto :goto_1

    .line 149
    :cond_4
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 152
    move-result-wide v6

    .line 153
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 156
    move-result p1

    .line 157
    const/4 v6, -0x1

    .line 158
    if-eqz p1, :cond_6

    .line 160
    iget-boolean p1, p0, Landroidx/compose/material/oj$k;->f:Z

    .line 162
    if-eqz p1, :cond_5

    .line 164
    goto :goto_2

    .line 165
    :cond_5
    move v6, v3

    .line 166
    :goto_2
    iget-object p1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 168
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 171
    move-result-object p1

    .line 172
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 174
    iget v1, p0, Landroidx/compose/material/oj$k;->e:F

    .line 176
    int-to-float v2, v6

    .line 177
    mul-float/2addr v2, v0

    .line 178
    add-float/2addr v2, v1

    .line 179
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 182
    move-result-object v0

    .line 183
    iget-object v1, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 185
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 188
    move-result-object v0

    .line 189
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    goto :goto_1

    .line 193
    :cond_6
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 196
    move-result-wide v7

    .line 197
    invoke-static {v4, v5, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 200
    move-result p1

    .line 201
    if-eqz p1, :cond_8

    .line 203
    iget-boolean p1, p0, Landroidx/compose/material/oj$k;->f:Z

    .line 205
    if-eqz p1, :cond_7

    .line 207
    goto :goto_3

    .line 208
    :cond_7
    move v6, v3

    .line 209
    :goto_3
    iget-object p1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 211
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 214
    move-result-object p1

    .line 215
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 217
    iget v1, p0, Landroidx/compose/material/oj$k;->e:F

    .line 219
    int-to-float v2, v6

    .line 220
    mul-float/2addr v2, v0

    .line 221
    sub-float/2addr v1, v2

    .line 222
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 225
    move-result-object v0

    .line 226
    iget-object v1, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 228
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 231
    move-result-object v0

    .line 232
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    goto :goto_1

    .line 236
    :cond_8
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 239
    move-result-wide v6

    .line 240
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_9

    .line 246
    iget-object p1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 248
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 251
    move-result-object p1

    .line 252
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 254
    iget-object v0, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 256
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 259
    move-result-object v0

    .line 260
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    goto/16 :goto_1

    .line 265
    :cond_9
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 268
    move-result-wide v6

    .line 269
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 272
    move-result p1

    .line 273
    if-eqz p1, :cond_a

    .line 275
    iget-object p1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 277
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 280
    move-result-object p1

    .line 281
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 283
    iget-object v0, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 285
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 288
    move-result-object v0

    .line 289
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    goto/16 :goto_1

    .line 294
    :cond_a
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 297
    move-result-wide v6

    .line 298
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 301
    move-result p1

    .line 302
    const/16 v6, 0xa

    .line 304
    if-eqz p1, :cond_b

    .line 306
    div-int/2addr v1, v6

    .line 307
    invoke-static {v1, v3, v6}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 310
    move-result p1

    .line 311
    iget-object v1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 313
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 316
    move-result-object v1

    .line 317
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 319
    iget v2, p0, Landroidx/compose/material/oj$k;->e:F

    .line 321
    int-to-float p1, p1

    .line 322
    mul-float/2addr p1, v0

    .line 323
    sub-float/2addr v2, p1

    .line 324
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 327
    move-result-object p1

    .line 328
    iget-object v0, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 330
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 333
    move-result-object p1

    .line 334
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    goto/16 :goto_1

    .line 339
    :cond_b
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 342
    move-result-wide v7

    .line 343
    invoke-static {v4, v5, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 346
    move-result p1

    .line 347
    if-eqz p1, :cond_e

    .line 349
    div-int/2addr v1, v6

    .line 350
    invoke-static {v1, v3, v6}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 353
    move-result p1

    .line 354
    iget-object v1, p0, Landroidx/compose/material/oj$k;->d:Landroidx/compose/runtime/d9;

    .line 356
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 359
    move-result-object v1

    .line 360
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 362
    iget v2, p0, Landroidx/compose/material/oj$k;->e:F

    .line 364
    int-to-float p1, p1

    .line 365
    mul-float/2addr p1, v0

    .line 366
    add-float/2addr p1, v2

    .line 367
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 370
    move-result-object p1

    .line 371
    iget-object v0, p0, Landroidx/compose/material/oj$k;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 373
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 376
    move-result-object p1

    .line 377
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    goto/16 :goto_1

    .line 382
    :cond_c
    invoke-static {}, Landroidx/compose/ui/input/key/d;->b()I

    .line 385
    move-result v1

    .line 386
    if-ne v0, v1, :cond_e

    .line 388
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 391
    move-result p1

    .line 392
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 395
    move-result-wide v0

    .line 396
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 398
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 401
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 404
    move-result-wide v4

    .line 405
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 408
    move-result p1

    .line 409
    if-nez p1, :cond_d

    .line 411
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 414
    move-result-wide v4

    .line 415
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 418
    move-result p1

    .line 419
    if-nez p1, :cond_d

    .line 421
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 424
    move-result-wide v4

    .line 425
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 428
    move-result p1

    .line 429
    if-nez p1, :cond_d

    .line 431
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 434
    move-result-wide v4

    .line 435
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 438
    move-result p1

    .line 439
    if-nez p1, :cond_d

    .line 441
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 444
    move-result-wide v4

    .line 445
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 448
    move-result p1

    .line 449
    if-nez p1, :cond_d

    .line 451
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 454
    move-result-wide v4

    .line 455
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 458
    move-result p1

    .line 459
    if-nez p1, :cond_d

    .line 461
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 464
    move-result-wide v4

    .line 465
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 468
    move-result p1

    .line 469
    if-nez p1, :cond_d

    .line 471
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 474
    move-result-wide v4

    .line 475
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 478
    move-result p1

    .line 479
    if-eqz p1, :cond_e

    .line 481
    :cond_d
    iget-object p1, p0, Landroidx/compose/material/oj$k;->g:Landroidx/compose/runtime/d9;

    .line 483
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 486
    move-result-object p1

    .line 487
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 489
    if-eqz p1, :cond_2

    .line 491
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 494
    goto/16 :goto_1

    .line 496
    :cond_e
    :goto_4
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 499
    move-result-object p1

    .line 500
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/key/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/input/key/c;->h()Landroid/view/KeyEvent;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/material/oj$k;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
