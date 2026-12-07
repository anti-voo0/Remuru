.class Landroidx/constraintlayout/widget/ConstraintLayout$b;
.super Ljava/lang/Object;
.source "ConstraintLayout.java"

# interfaces
.implements Landroidx/constraintlayout/core/widgets/analyzer/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/ConstraintLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field b:I

.field c:I

.field d:I

.field e:I

.field f:I

.field g:I

.field final synthetic h:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    return-void
.end method

.method private d(III)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p2, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    move-result v1

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    move-result p2

    .line 17
    const/high16 v2, 0x40000000    # 2.0f

    .line 19
    if-ne v1, v2, :cond_2

    .line 21
    const/high16 v1, -0x80000000

    .line 23
    if-eq p1, v1, :cond_1

    .line 25
    if-nez p1, :cond_2

    .line 27
    :cond_1
    if-ne p3, p2, :cond_2

    .line 29
    return v0

    .line 30
    :cond_2
    const/4 p1, 0x0

    .line 31
    return p1
.end method


# virtual methods
.method public a(IIIIII)V
    .locals 0

    .prologue
    .line 1
    iput p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b:I

    .line 3
    iput p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c:I

    .line 5
    iput p5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d:I

    .line 7
    iput p6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->e:I

    .line 9
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    .line 11
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    .line 13
    return-void
.end method

.method public final b()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 13
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 16
    move-result-object v3

    .line 17
    instance-of v4, v3, Landroidx/constraintlayout/widget/Placeholder;

    .line 19
    if-eqz v4, :cond_0

    .line 21
    check-cast v3, Landroidx/constraintlayout/widget/Placeholder;

    .line 23
    iget-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 25
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/widget/Placeholder;->f(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 28
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 33
    invoke-static {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->h(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 40
    move-result v0

    .line 41
    if-lez v0, :cond_2

    .line 43
    :goto_1
    if-ge v1, v0, :cond_2

    .line 45
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 47
    invoke-static {v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->h(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintHelper;

    .line 57
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    add-int/lit8 v1, v1, 0x1

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    return-void
.end method

.method public final c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V
    .locals 21
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongCall"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto/16 :goto_1f

    .line 11
    :cond_0
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 14
    move-result v3

    .line 15
    const/16 v4, 0x8

    .line 17
    const/4 v5, 0x0

    .line 18
    if-ne v3, v4, :cond_1

    .line 20
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->C0()Z

    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_1

    .line 26
    iput v5, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 28
    iput v5, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 30
    iput v5, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_2

    .line 39
    goto/16 :goto_1f

    .line 41
    :cond_2
    iget-object v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 43
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroidx/constraintlayout/widget/ConstraintLayout;)Landroidx/constraintlayout/core/f;

    .line 46
    move-result-object v3

    .line 47
    const/4 v4, 0x1

    .line 48
    if-eqz v3, :cond_3

    .line 50
    iget-object v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 52
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroidx/constraintlayout/widget/ConstraintLayout;)Landroidx/constraintlayout/core/f;

    .line 55
    move-result-object v3

    .line 56
    iget v6, v3, Landroidx/constraintlayout/core/f;->N:I

    .line 58
    add-int/2addr v6, v4

    .line 59
    iput v6, v3, Landroidx/constraintlayout/core/f;->N:I

    .line 61
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 64
    move-result-wide v6

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const-wide/16 v6, 0x0

    .line 68
    :goto_0
    iget-object v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 70
    iget-object v8, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 72
    iget v9, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 74
    iget v10, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 76
    iget v11, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b:I

    .line 78
    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c:I

    .line 80
    add-int/2addr v11, v12

    .line 81
    iget v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d:I

    .line 83
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->w()Ljava/lang/Object;

    .line 86
    move-result-object v13

    .line 87
    check-cast v13, Landroid/view/View;

    .line 89
    sget-object v14, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:[I

    .line 91
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 94
    move-result v15

    .line 95
    aget v15, v14, v15

    .line 97
    if-eq v15, v4, :cond_c

    .line 99
    const/4 v5, 0x2

    .line 100
    if-eq v15, v5, :cond_b

    .line 102
    const/4 v5, 0x3

    .line 103
    if-eq v15, v5, :cond_a

    .line 105
    const/4 v5, 0x4

    .line 106
    if-eq v15, v5, :cond_4

    .line 108
    const/4 v5, 0x0

    .line 109
    goto/16 :goto_4

    .line 111
    :cond_4
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    .line 113
    const/4 v9, -0x2

    .line 114
    invoke-static {v5, v12, v9}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 117
    move-result v5

    .line 118
    iget v9, v1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 120
    if-ne v9, v4, :cond_5

    .line 122
    move v9, v4

    .line 123
    goto :goto_1

    .line 124
    :cond_5
    const/4 v9, 0x0

    .line 125
    :goto_1
    iget v12, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 127
    sget v15, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 129
    if-eq v12, v15, :cond_6

    .line 131
    sget v15, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 133
    if-ne v12, v15, :cond_d

    .line 135
    :cond_6
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 138
    move-result v12

    .line 139
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 142
    move-result v15

    .line 143
    if-ne v12, v15, :cond_7

    .line 145
    move v12, v4

    .line 146
    goto :goto_2

    .line 147
    :cond_7
    const/4 v12, 0x0

    .line 148
    :goto_2
    iget v15, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 150
    sget v4, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 152
    if-eq v15, v4, :cond_9

    .line 154
    if-eqz v9, :cond_9

    .line 156
    if-eqz v9, :cond_8

    .line 158
    if-nez v12, :cond_9

    .line 160
    :cond_8
    instance-of v4, v13, Landroidx/constraintlayout/widget/Placeholder;

    .line 162
    if-nez v4, :cond_9

    .line 164
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_d

    .line 170
    :cond_9
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 173
    move-result v4

    .line 174
    const/high16 v5, 0x40000000    # 2.0f

    .line 176
    invoke-static {v4, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 179
    move-result v4

    .line 180
    :goto_3
    move v5, v4

    .line 181
    goto :goto_4

    .line 182
    :cond_a
    const/high16 v5, 0x40000000    # 2.0f

    .line 184
    iget v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    .line 186
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->I()I

    .line 189
    move-result v9

    .line 190
    add-int/2addr v9, v12

    .line 191
    const/4 v12, -0x1

    .line 192
    invoke-static {v4, v9, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 195
    move-result v4

    .line 196
    goto :goto_3

    .line 197
    :cond_b
    const/high16 v5, 0x40000000    # 2.0f

    .line 199
    iget v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    .line 201
    const/4 v9, -0x2

    .line 202
    invoke-static {v4, v12, v9}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 205
    move-result v4

    .line 206
    goto :goto_3

    .line 207
    :cond_c
    const/high16 v5, 0x40000000    # 2.0f

    .line 209
    invoke-static {v9, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 212
    move-result v4

    .line 213
    goto :goto_3

    .line 214
    :cond_d
    :goto_4
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 217
    move-result v4

    .line 218
    aget v4, v14, v4

    .line 220
    const/4 v9, 0x1

    .line 221
    if-eq v4, v9, :cond_16

    .line 223
    const/4 v12, 0x2

    .line 224
    if-eq v4, v12, :cond_15

    .line 226
    const/4 v10, 0x3

    .line 227
    if-eq v4, v10, :cond_14

    .line 229
    const/4 v10, 0x4

    .line 230
    if-eq v4, v10, :cond_e

    .line 232
    const/4 v4, 0x0

    .line 233
    goto :goto_7

    .line 234
    :cond_e
    iget v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    .line 236
    const/4 v10, -0x2

    .line 237
    invoke-static {v4, v11, v10}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 240
    move-result v4

    .line 241
    iget v10, v1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 243
    if-ne v10, v9, :cond_f

    .line 245
    const/4 v9, 0x1

    .line 246
    goto :goto_5

    .line 247
    :cond_f
    const/4 v9, 0x0

    .line 248
    :goto_5
    iget v10, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 250
    sget v11, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 252
    if-eq v10, v11, :cond_10

    .line 254
    sget v11, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 256
    if-ne v10, v11, :cond_17

    .line 258
    :cond_10
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 261
    move-result v10

    .line 262
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 265
    move-result v11

    .line 266
    if-ne v10, v11, :cond_11

    .line 268
    const/4 v10, 0x1

    .line 269
    goto :goto_6

    .line 270
    :cond_11
    const/4 v10, 0x0

    .line 271
    :goto_6
    iget v11, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 273
    sget v12, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 275
    if-eq v11, v12, :cond_13

    .line 277
    if-eqz v9, :cond_13

    .line 279
    if-eqz v9, :cond_12

    .line 281
    if-nez v10, :cond_13

    .line 283
    :cond_12
    instance-of v9, v13, Landroidx/constraintlayout/widget/Placeholder;

    .line 285
    if-nez v9, :cond_13

    .line 287
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 290
    move-result v9

    .line 291
    if-eqz v9, :cond_17

    .line 293
    :cond_13
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 296
    move-result v4

    .line 297
    const/high16 v9, 0x40000000    # 2.0f

    .line 299
    invoke-static {v4, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 302
    move-result v4

    .line 303
    goto :goto_7

    .line 304
    :cond_14
    const/high16 v9, 0x40000000    # 2.0f

    .line 306
    iget v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    .line 308
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->k0()I

    .line 311
    move-result v10

    .line 312
    add-int/2addr v10, v11

    .line 313
    const/4 v12, -0x1

    .line 314
    invoke-static {v4, v10, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 317
    move-result v4

    .line 318
    goto :goto_7

    .line 319
    :cond_15
    const/high16 v9, 0x40000000    # 2.0f

    .line 321
    iget v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    .line 323
    const/4 v10, -0x2

    .line 324
    invoke-static {v4, v11, v10}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 327
    move-result v4

    .line 328
    goto :goto_7

    .line 329
    :cond_16
    const/high16 v9, 0x40000000    # 2.0f

    .line 331
    invoke-static {v10, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 334
    move-result v4

    .line 335
    :cond_17
    :goto_7
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 338
    move-result-object v9

    .line 339
    check-cast v9, Landroidx/constraintlayout/core/widgets/f;

    .line 341
    if-eqz v9, :cond_18

    .line 343
    iget-object v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 345
    invoke-static {v10}, Landroidx/constraintlayout/widget/ConstraintLayout;->f(Landroidx/constraintlayout/widget/ConstraintLayout;)I

    .line 348
    move-result v10

    .line 349
    const/16 v11, 0x100

    .line 351
    invoke-static {v10, v11}, Landroidx/constraintlayout/core/widgets/k;->b(II)Z

    .line 354
    move-result v10

    .line 355
    if-eqz v10, :cond_18

    .line 357
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 360
    move-result v10

    .line 361
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 364
    move-result v11

    .line 365
    if-ne v10, v11, :cond_18

    .line 367
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 370
    move-result v10

    .line 371
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 374
    move-result v11

    .line 375
    if-ge v10, v11, :cond_18

    .line 377
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 380
    move-result v10

    .line 381
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 384
    move-result v11

    .line 385
    if-ne v10, v11, :cond_18

    .line 387
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 390
    move-result v10

    .line 391
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 394
    move-result v9

    .line 395
    if-ge v10, v9, :cond_18

    .line 397
    invoke-virtual {v13}, Landroid/view/View;->getBaseline()I

    .line 400
    move-result v9

    .line 401
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->t()I

    .line 404
    move-result v10

    .line 405
    if-ne v9, v10, :cond_18

    .line 407
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 410
    move-result v9

    .line 411
    if-nez v9, :cond_18

    .line 413
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->J()I

    .line 416
    move-result v9

    .line 417
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 420
    move-result v10

    .line 421
    invoke-direct {v0, v9, v5, v10}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d(III)Z

    .line 424
    move-result v9

    .line 425
    if-eqz v9, :cond_18

    .line 427
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->K()I

    .line 430
    move-result v9

    .line 431
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 434
    move-result v10

    .line 435
    invoke-direct {v0, v9, v4, v10}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d(III)Z

    .line 438
    move-result v9

    .line 439
    if-eqz v9, :cond_18

    .line 441
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 444
    move-result v3

    .line 445
    iput v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 447
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 450
    move-result v3

    .line 451
    iput v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 453
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->t()I

    .line 456
    move-result v1

    .line 457
    iput v1, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 459
    return-void

    .line 460
    :cond_18
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 462
    if-ne v3, v9, :cond_19

    .line 464
    const/4 v10, 0x1

    .line 465
    goto :goto_8

    .line 466
    :cond_19
    const/4 v10, 0x0

    .line 467
    :goto_8
    if-ne v8, v9, :cond_1a

    .line 469
    const/4 v9, 0x1

    .line 470
    goto :goto_9

    .line 471
    :cond_1a
    const/4 v9, 0x0

    .line 472
    :goto_9
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 474
    if-eq v8, v11, :cond_1c

    .line 476
    sget-object v12, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 478
    if-ne v8, v12, :cond_1b

    .line 480
    goto :goto_a

    .line 481
    :cond_1b
    const/4 v8, 0x0

    .line 482
    goto :goto_b

    .line 483
    :cond_1c
    :goto_a
    const/4 v8, 0x1

    .line 484
    :goto_b
    if-eq v3, v11, :cond_1e

    .line 486
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 488
    if-ne v3, v11, :cond_1d

    .line 490
    goto :goto_c

    .line 491
    :cond_1d
    const/4 v3, 0x0

    .line 492
    goto :goto_d

    .line 493
    :cond_1e
    :goto_c
    const/4 v3, 0x1

    .line 494
    :goto_d
    const/4 v11, 0x0

    .line 495
    if-eqz v10, :cond_1f

    .line 497
    iget v12, v1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 499
    cmpl-float v12, v12, v11

    .line 501
    if-lez v12, :cond_1f

    .line 503
    const/4 v12, 0x1

    .line 504
    goto :goto_e

    .line 505
    :cond_1f
    const/4 v12, 0x0

    .line 506
    :goto_e
    if-eqz v9, :cond_20

    .line 508
    iget v14, v1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 510
    cmpl-float v11, v14, v11

    .line 512
    if-lez v11, :cond_20

    .line 514
    const/4 v11, 0x1

    .line 515
    goto :goto_f

    .line 516
    :cond_20
    const/4 v11, 0x0

    .line 517
    :goto_f
    if-nez v13, :cond_21

    .line 519
    goto/16 :goto_1f

    .line 521
    :cond_21
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 524
    move-result-object v14

    .line 525
    check-cast v14, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 527
    iget v15, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 529
    move/from16 v16, v3

    .line 531
    sget v3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 533
    if-eq v15, v3, :cond_23

    .line 535
    sget v3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 537
    if-eq v15, v3, :cond_23

    .line 539
    if-eqz v10, :cond_23

    .line 541
    iget v3, v1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 543
    if-nez v3, :cond_23

    .line 545
    if-eqz v9, :cond_23

    .line 547
    iget v3, v1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 549
    if-eqz v3, :cond_22

    .line 551
    goto :goto_10

    .line 552
    :cond_22
    move-wide/from16 v19, v6

    .line 554
    const/4 v4, 0x0

    .line 555
    const/4 v10, 0x0

    .line 556
    const/4 v12, -0x1

    .line 557
    const/4 v15, 0x0

    .line 558
    goto/16 :goto_1b

    .line 560
    :cond_23
    :goto_10
    instance-of v3, v13, Landroidx/constraintlayout/widget/VirtualLayout;

    .line 562
    if-eqz v3, :cond_24

    .line 564
    instance-of v3, v1, Landroidx/constraintlayout/core/widgets/n;

    .line 566
    if-eqz v3, :cond_24

    .line 568
    move-object v3, v1

    .line 569
    check-cast v3, Landroidx/constraintlayout/core/widgets/n;

    .line 571
    move-object v9, v13

    .line 572
    check-cast v9, Landroidx/constraintlayout/widget/VirtualLayout;

    .line 574
    invoke-virtual {v9, v3, v5, v4}, Landroidx/constraintlayout/widget/VirtualLayout;->R(Landroidx/constraintlayout/core/widgets/n;II)V

    .line 577
    goto :goto_11

    .line 578
    :cond_24
    invoke-virtual {v13, v5, v4}, Landroid/view/View;->measure(II)V

    .line 581
    :goto_11
    invoke-virtual {v1, v5, v4}, Landroidx/constraintlayout/core/widgets/e;->K1(II)V

    .line 584
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 587
    move-result v3

    .line 588
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 591
    move-result v9

    .line 592
    invoke-virtual {v13}, Landroid/view/View;->getBaseline()I

    .line 595
    move-result v10

    .line 596
    iget v15, v1, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 598
    if-lez v15, :cond_25

    .line 600
    invoke-static {v15, v3}, Ljava/lang/Math;->max(II)I

    .line 603
    move-result v15

    .line 604
    :goto_12
    move/from16 v17, v4

    .line 606
    goto :goto_13

    .line 607
    :cond_25
    move v15, v3

    .line 608
    goto :goto_12

    .line 609
    :goto_13
    iget v4, v1, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 611
    if-lez v4, :cond_26

    .line 613
    invoke-static {v4, v15}, Ljava/lang/Math;->min(II)I

    .line 616
    move-result v15

    .line 617
    :cond_26
    iget v4, v1, Landroidx/constraintlayout/core/widgets/e;->C:I

    .line 619
    if-lez v4, :cond_27

    .line 621
    invoke-static {v4, v9}, Ljava/lang/Math;->max(II)I

    .line 624
    move-result v4

    .line 625
    :goto_14
    move/from16 v18, v5

    .line 627
    goto :goto_15

    .line 628
    :cond_27
    move v4, v9

    .line 629
    goto :goto_14

    .line 630
    :goto_15
    iget v5, v1, Landroidx/constraintlayout/core/widgets/e;->D:I

    .line 632
    if-lez v5, :cond_28

    .line 634
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 637
    move-result v4

    .line 638
    :cond_28
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 640
    invoke-static {v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->f(Landroidx/constraintlayout/widget/ConstraintLayout;)I

    .line 643
    move-result v5

    .line 644
    move-wide/from16 v19, v6

    .line 646
    const/4 v6, 0x1

    .line 647
    invoke-static {v5, v6}, Landroidx/constraintlayout/core/widgets/k;->b(II)Z

    .line 650
    move-result v5

    .line 651
    if-nez v5, :cond_2a

    .line 653
    const/high16 v5, 0x3f000000    # 0.5f

    .line 655
    if-eqz v12, :cond_29

    .line 657
    if-eqz v8, :cond_29

    .line 659
    iget v6, v1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 661
    int-to-float v7, v4

    .line 662
    mul-float/2addr v7, v6

    .line 663
    add-float/2addr v7, v5

    .line 664
    float-to-int v15, v7

    .line 665
    goto :goto_16

    .line 666
    :cond_29
    if-eqz v11, :cond_2a

    .line 668
    if-eqz v16, :cond_2a

    .line 670
    iget v4, v1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 672
    int-to-float v6, v15

    .line 673
    div-float/2addr v6, v4

    .line 674
    add-float/2addr v6, v5

    .line 675
    float-to-int v4, v6

    .line 676
    :cond_2a
    :goto_16
    if-ne v3, v15, :cond_2c

    .line 678
    if-eq v9, v4, :cond_2b

    .line 680
    goto :goto_18

    .line 681
    :cond_2b
    :goto_17
    const/4 v12, -0x1

    .line 682
    goto :goto_1b

    .line 683
    :cond_2c
    :goto_18
    const/high16 v5, 0x40000000    # 2.0f

    .line 685
    if-eq v3, v15, :cond_2d

    .line 687
    invoke-static {v15, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 690
    move-result v3

    .line 691
    goto :goto_19

    .line 692
    :cond_2d
    move/from16 v3, v18

    .line 694
    :goto_19
    if-eq v9, v4, :cond_2e

    .line 696
    invoke-static {v4, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 699
    move-result v4

    .line 700
    goto :goto_1a

    .line 701
    :cond_2e
    move/from16 v4, v17

    .line 703
    :goto_1a
    invoke-virtual {v13, v3, v4}, Landroid/view/View;->measure(II)V

    .line 706
    invoke-virtual {v1, v3, v4}, Landroidx/constraintlayout/core/widgets/e;->K1(II)V

    .line 709
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 712
    move-result v15

    .line 713
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 716
    move-result v4

    .line 717
    invoke-virtual {v13}, Landroid/view/View;->getBaseline()I

    .line 720
    move-result v10

    .line 721
    goto :goto_17

    .line 722
    :goto_1b
    if-eq v10, v12, :cond_2f

    .line 724
    const/4 v9, 0x1

    .line 725
    goto :goto_1c

    .line 726
    :cond_2f
    const/4 v9, 0x0

    .line 727
    :goto_1c
    iget v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 729
    if-ne v15, v3, :cond_31

    .line 731
    iget v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 733
    if-eq v4, v3, :cond_30

    .line 735
    goto :goto_1d

    .line 736
    :cond_30
    const/4 v5, 0x0

    .line 737
    goto :goto_1e

    .line 738
    :cond_31
    :goto_1d
    const/4 v5, 0x1

    .line 739
    :goto_1e
    iput-boolean v5, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 741
    iget-boolean v3, v14, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g0:Z

    .line 743
    if-eqz v3, :cond_32

    .line 745
    const/4 v9, 0x1

    .line 746
    :cond_32
    if-eqz v9, :cond_33

    .line 748
    const/4 v12, -0x1

    .line 749
    if-eq v10, v12, :cond_33

    .line 751
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->t()I

    .line 754
    move-result v1

    .line 755
    if-eq v1, v10, :cond_33

    .line 757
    const/4 v6, 0x1

    .line 758
    iput-boolean v6, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 760
    :cond_33
    iput v15, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 762
    iput v4, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 764
    iput-boolean v9, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->h:Z

    .line 766
    iput v10, v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 768
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 770
    invoke-static {v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroidx/constraintlayout/widget/ConstraintLayout;)Landroidx/constraintlayout/core/f;

    .line 773
    move-result-object v1

    .line 774
    if-eqz v1, :cond_34

    .line 776
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 779
    move-result-wide v1

    .line 780
    iget-object v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 782
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroidx/constraintlayout/widget/ConstraintLayout;)Landroidx/constraintlayout/core/f;

    .line 785
    move-result-object v3

    .line 786
    iget-wide v4, v3, Landroidx/constraintlayout/core/f;->a:J

    .line 788
    sub-long v1, v1, v19

    .line 790
    add-long/2addr v1, v4

    .line 791
    iput-wide v1, v3, Landroidx/constraintlayout/core/f;->a:J

    .line 793
    :cond_34
    :goto_1f
    return-void
.end method
