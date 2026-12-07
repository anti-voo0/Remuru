.class final Landroidx/compose/material3/i00$x;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i00;->E0(Landroidx/compose/ui/g0;ZILkotlin/ranges/ClosedFloatingPointRange;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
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
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlin/ranges/ClosedFloatingPointRange;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:I

.field final synthetic e:Z

.field final synthetic f:F

.field final synthetic g:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(ZLkotlin/jvm/functions/Function1;Lkotlin/ranges/ClosedFloatingPointRange;IZFLkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;IZF",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/i00$x;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 7
    iput p4, p0, Landroidx/compose/material3/i00$x;->d:I

    .line 9
    iput-boolean p5, p0, Landroidx/compose/material3/i00$x;->e:Z

    .line 11
    iput p6, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 13
    iput-object p7, p0, Landroidx/compose/material3/i00$x;->g:Lkotlin/jvm/functions/Function0;

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/i00$x;->a:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 10
    if-nez v0, :cond_1

    .line 12
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 18
    move-result v0

    .line 19
    sget-object v1, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x1

    .line 30
    if-ne v0, v2, :cond_c

    .line 32
    iget-object v0, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 34
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/Number;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 43
    move-result v0

    .line 44
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 46
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/Number;

    .line 52
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 55
    move-result v1

    .line 56
    sub-float/2addr v0, v1

    .line 57
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 60
    move-result v0

    .line 61
    iget v1, p0, Landroidx/compose/material3/i00$x;->d:I

    .line 63
    if-lez v1, :cond_2

    .line 65
    add-int/2addr v1, v4

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const/16 v1, 0x64

    .line 69
    :goto_0
    int-to-float v2, v1

    .line 70
    div-float/2addr v0, v2

    .line 71
    iget-boolean v2, p0, Landroidx/compose/material3/i00$x;->e:Z

    .line 73
    if-eqz v2, :cond_3

    .line 75
    const/4 v2, -0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    move v2, v4

    .line 78
    :goto_1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 81
    move-result p1

    .line 82
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 85
    move-result-wide v5

    .line 86
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 88
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 94
    move-result-wide v7

    .line 95
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_5

    .line 101
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 103
    iget v1, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 105
    int-to-float v2, v2

    .line 106
    mul-float/2addr v2, v0

    .line 107
    add-float/2addr v2, v1

    .line 108
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 111
    move-result-object v0

    .line 112
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 114
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    :cond_4
    :goto_2
    move v3, v4

    .line 122
    goto/16 :goto_3

    .line 124
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 130
    move-result-wide v7

    .line 131
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 134
    move-result v7

    .line 135
    if-eqz v7, :cond_6

    .line 137
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 139
    iget v1, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 141
    int-to-float v2, v2

    .line 142
    mul-float/2addr v2, v0

    .line 143
    sub-float/2addr v1, v2

    .line 144
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 147
    move-result-object v0

    .line 148
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 150
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 153
    move-result-object v0

    .line 154
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    goto :goto_2

    .line 158
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 164
    move-result-wide v7

    .line 165
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 168
    move-result v7

    .line 169
    if-eqz v7, :cond_7

    .line 171
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 173
    iget v1, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 175
    int-to-float v2, v2

    .line 176
    mul-float/2addr v2, v0

    .line 177
    add-float/2addr v2, v1

    .line 178
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 181
    move-result-object v0

    .line 182
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 184
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 187
    move-result-object v0

    .line 188
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    goto :goto_2

    .line 192
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 198
    move-result-wide v7

    .line 199
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 202
    move-result v7

    .line 203
    if-eqz v7, :cond_8

    .line 205
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 207
    iget v1, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 209
    int-to-float v2, v2

    .line 210
    mul-float/2addr v2, v0

    .line 211
    sub-float/2addr v1, v2

    .line 212
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 215
    move-result-object v0

    .line 216
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 218
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 221
    move-result-object v0

    .line 222
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    goto :goto_2

    .line 226
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 232
    move-result-wide v7

    .line 233
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_9

    .line 239
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 241
    iget-object v0, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 243
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 246
    move-result-object v0

    .line 247
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    goto/16 :goto_2

    .line 252
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 258
    move-result-wide v7

    .line 259
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 262
    move-result v2

    .line 263
    if-eqz v2, :cond_a

    .line 265
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 267
    iget-object v0, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 269
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 272
    move-result-object v0

    .line 273
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    goto/16 :goto_2

    .line 278
    :cond_a
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 284
    move-result-wide v7

    .line 285
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 288
    move-result v2

    .line 289
    const/16 v7, 0xa

    .line 291
    if-eqz v2, :cond_b

    .line 293
    div-int/2addr v1, v7

    .line 294
    invoke-static {v1, v4, v7}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 297
    move-result p1

    .line 298
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 300
    iget v2, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 302
    int-to-float p1, p1

    .line 303
    mul-float/2addr p1, v0

    .line 304
    sub-float/2addr v2, p1

    .line 305
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 308
    move-result-object p1

    .line 309
    iget-object v0, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 311
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 314
    move-result-object p1

    .line 315
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    goto/16 :goto_2

    .line 320
    :cond_b
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 326
    move-result-wide v8

    .line 327
    invoke-static {v5, v6, v8, v9}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 330
    move-result p1

    .line 331
    if-eqz p1, :cond_e

    .line 333
    div-int/2addr v1, v7

    .line 334
    invoke-static {v1, v4, v7}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 337
    move-result p1

    .line 338
    iget-object v1, p0, Landroidx/compose/material3/i00$x;->b:Lkotlin/jvm/functions/Function1;

    .line 340
    iget v2, p0, Landroidx/compose/material3/i00$x;->f:F

    .line 342
    int-to-float p1, p1

    .line 343
    mul-float/2addr p1, v0

    .line 344
    add-float/2addr p1, v2

    .line 345
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 348
    move-result-object p1

    .line 349
    iget-object v0, p0, Landroidx/compose/material3/i00$x;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 351
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 354
    move-result-object p1

    .line 355
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    goto/16 :goto_2

    .line 360
    :cond_c
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    invoke-static {}, Landroidx/compose/ui/input/key/d;->b()I

    .line 366
    move-result v1

    .line 367
    if-ne v0, v1, :cond_e

    .line 369
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 372
    move-result p1

    .line 373
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 376
    move-result-wide v0

    .line 377
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 379
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 385
    move-result-wide v5

    .line 386
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 389
    move-result v2

    .line 390
    if-nez v2, :cond_d

    .line 392
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 398
    move-result-wide v5

    .line 399
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 402
    move-result v2

    .line 403
    if-nez v2, :cond_d

    .line 405
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 408
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 411
    move-result-wide v5

    .line 412
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 415
    move-result v2

    .line 416
    if-nez v2, :cond_d

    .line 418
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 421
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 424
    move-result-wide v5

    .line 425
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 428
    move-result v2

    .line 429
    if-nez v2, :cond_d

    .line 431
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 434
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 437
    move-result-wide v5

    .line 438
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 441
    move-result v2

    .line 442
    if-nez v2, :cond_d

    .line 444
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 447
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 450
    move-result-wide v5

    .line 451
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 454
    move-result v2

    .line 455
    if-nez v2, :cond_d

    .line 457
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 460
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 463
    move-result-wide v5

    .line 464
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 467
    move-result v2

    .line 468
    if-nez v2, :cond_d

    .line 470
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 476
    move-result-wide v5

    .line 477
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 480
    move-result p1

    .line 481
    if-eqz p1, :cond_e

    .line 483
    :cond_d
    iget-object p1, p0, Landroidx/compose/material3/i00$x;->g:Lkotlin/jvm/functions/Function0;

    .line 485
    if-eqz p1, :cond_4

    .line 487
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 490
    goto/16 :goto_2

    .line 492
    :cond_e
    :goto_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 495
    move-result-object p1

    .line 496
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
    invoke-virtual {p0, p1}, Landroidx/compose/material3/i00$x;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
