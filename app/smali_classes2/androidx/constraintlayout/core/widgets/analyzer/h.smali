.class public Landroidx/constraintlayout/core/widgets/analyzer/h;
.super Ljava/lang/Object;
.source "Direct.java"


# static fields
.field private static final a:Z = false

.field private static final b:Z = false

.field private static c:Landroidx/constraintlayout/core/widgets/analyzer/b$a; = null

.field private static final d:Z = true

.field private static e:I

.field private static f:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/core/widgets/analyzer/h;->c:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(ILandroidx/constraintlayout/core/widgets/e;)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/constraintlayout/core/widgets/f;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-eqz v1, :cond_1

    .line 25
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 31
    :cond_1
    if-eqz v1, :cond_2

    .line 33
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 39
    :cond_2
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x1

    .line 44
    if-eq p0, v1, :cond_5

    .line 46
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_5

    .line 52
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 54
    if-eq p0, v5, :cond_5

    .line 56
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 58
    if-ne p0, v5, :cond_3

    .line 60
    iget v6, p1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 62
    if-nez v6, :cond_3

    .line 64
    iget v6, p1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 66
    cmpl-float v6, v6, v2

    .line 68
    if-nez v6, :cond_3

    .line 70
    invoke-virtual {p1, v3}, Landroidx/constraintlayout/core/widgets/e;->r0(I)Z

    .line 73
    move-result v6

    .line 74
    if-nez v6, :cond_5

    .line 76
    :cond_3
    if-ne p0, v5, :cond_4

    .line 78
    iget p0, p1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 80
    if-ne p0, v4, :cond_4

    .line 82
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 85
    move-result p0

    .line 86
    invoke-virtual {p1, v3, p0}, Landroidx/constraintlayout/core/widgets/e;->u0(II)Z

    .line 89
    move-result p0

    .line 90
    if-eqz p0, :cond_4

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    move p0, v3

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    :goto_1
    move p0, v4

    .line 96
    :goto_2
    if-eq v0, v1, :cond_8

    .line 98
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_8

    .line 104
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 106
    if-eq v0, v1, :cond_8

    .line 108
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 110
    if-ne v0, v1, :cond_6

    .line 112
    iget v5, p1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 114
    if-nez v5, :cond_6

    .line 116
    iget v5, p1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 118
    cmpl-float v5, v5, v2

    .line 120
    if-nez v5, :cond_6

    .line 122
    invoke-virtual {p1, v4}, Landroidx/constraintlayout/core/widgets/e;->r0(I)Z

    .line 125
    move-result v5

    .line 126
    if-nez v5, :cond_8

    .line 128
    :cond_6
    if-ne v0, v1, :cond_7

    .line 130
    iget v0, p1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 132
    if-ne v0, v4, :cond_7

    .line 134
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 137
    move-result v0

    .line 138
    invoke-virtual {p1, v4, v0}, Landroidx/constraintlayout/core/widgets/e;->u0(II)Z

    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_7

    .line 144
    goto :goto_3

    .line 145
    :cond_7
    move v0, v3

    .line 146
    goto :goto_4

    .line 147
    :cond_8
    :goto_3
    move v0, v4

    .line 148
    :goto_4
    iget p1, p1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 150
    cmpl-float p1, p1, v2

    .line 152
    if-lez p1, :cond_9

    .line 154
    if-nez p0, :cond_a

    .line 156
    if-eqz v0, :cond_9

    .line 158
    goto :goto_5

    .line 159
    :cond_9
    if-eqz p0, :cond_b

    .line 161
    if-eqz v0, :cond_b

    .line 163
    :cond_a
    :goto_5
    return v4

    .line 164
    :cond_b
    return v3
.end method

.method private static b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move/from16 v2, p3

    .line 7
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->z0()Z

    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    sget v3, Landroidx/constraintlayout/core/widgets/analyzer/h;->e:I

    .line 16
    const/4 v4, 0x1

    .line 17
    add-int/2addr v3, v4

    .line 18
    sput v3, Landroidx/constraintlayout/core/widgets/analyzer/h;->e:I

    .line 20
    instance-of v3, v0, Landroidx/constraintlayout/core/widgets/f;

    .line 22
    if-nez v3, :cond_1

    .line 24
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 30
    add-int/lit8 v3, p0, 0x1

    .line 32
    invoke-static {v3, v0}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_1

    .line 38
    new-instance v5, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 40
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 43
    sget v6, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 45
    invoke-static {v3, v0, v1, v5, v6}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 48
    :cond_1
    sget-object v3, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 50
    invoke-virtual {v0, v3}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 53
    move-result-object v3

    .line 54
    sget-object v5, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 56
    invoke-virtual {v0, v5}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 63
    move-result v6

    .line 64
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 67
    move-result v7

    .line 68
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 71
    move-result-object v8

    .line 72
    const/16 v10, 0x8

    .line 74
    const/4 v11, 0x0

    .line 75
    if-eqz v8, :cond_d

    .line 77
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_d

    .line 83
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 90
    move-result-object v3

    .line 91
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    move-result v8

    .line 95
    if-eqz v8, :cond_d

    .line 97
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    move-result-object v8

    .line 101
    check-cast v8, Landroidx/constraintlayout/core/widgets/d;

    .line 103
    iget-object v12, v8, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 105
    add-int/lit8 v13, p0, 0x1

    .line 107
    invoke-static {v13, v12}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 110
    move-result v14

    .line 111
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 114
    move-result v15

    .line 115
    if-eqz v15, :cond_2

    .line 117
    if-eqz v14, :cond_2

    .line 119
    new-instance v15, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 121
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 124
    move/from16 v16, v4

    .line 126
    sget v4, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 128
    invoke-static {v13, v12, v1, v15, v4}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 131
    goto :goto_1

    .line 132
    :cond_2
    move/from16 v16, v4

    .line 134
    :goto_1
    iget-object v4, v12, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 136
    if-ne v8, v4, :cond_3

    .line 138
    iget-object v4, v12, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 140
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 142
    if-eqz v4, :cond_3

    .line 144
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 147
    move-result v4

    .line 148
    if-nez v4, :cond_4

    .line 150
    :cond_3
    iget-object v4, v12, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 152
    if-ne v8, v4, :cond_5

    .line 154
    iget-object v4, v12, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 156
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 158
    if-eqz v4, :cond_5

    .line 160
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 163
    move-result v4

    .line 164
    if-eqz v4, :cond_5

    .line 166
    :cond_4
    move/from16 v4, v16

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    move v4, v11

    .line 170
    :goto_2
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 173
    move-result-object v15

    .line 174
    const/16 v17, 0x0

    .line 176
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 178
    if-ne v15, v9, :cond_8

    .line 180
    if-eqz v14, :cond_6

    .line 182
    goto :goto_3

    .line 183
    :cond_6
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 186
    move-result-object v8

    .line 187
    if-ne v8, v9, :cond_9

    .line 189
    iget v8, v12, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 191
    if-ltz v8, :cond_9

    .line 193
    iget v8, v12, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 195
    if-ltz v8, :cond_9

    .line 197
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 200
    move-result v8

    .line 201
    if-eq v8, v10, :cond_7

    .line 203
    iget v8, v12, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 205
    if-nez v8, :cond_9

    .line 207
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 210
    move-result v8

    .line 211
    cmpl-float v8, v8, v17

    .line 213
    if-nez v8, :cond_9

    .line 215
    :cond_7
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 218
    move-result v8

    .line 219
    if-nez v8, :cond_9

    .line 221
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->E0()Z

    .line 224
    move-result v8

    .line 225
    if-nez v8, :cond_9

    .line 227
    if-eqz v4, :cond_9

    .line 229
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 232
    move-result v4

    .line 233
    if-nez v4, :cond_9

    .line 235
    invoke-static {v13, v0, v1, v12, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->g(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;Z)V

    .line 238
    goto :goto_4

    .line 239
    :cond_8
    :goto_3
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 242
    move-result v9

    .line 243
    if-eqz v9, :cond_a

    .line 245
    :cond_9
    :goto_4
    move/from16 v4, v16

    .line 247
    goto/16 :goto_0

    .line 249
    :cond_a
    iget-object v9, v12, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 251
    if-ne v8, v9, :cond_b

    .line 253
    iget-object v14, v12, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 255
    iget-object v14, v14, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 257
    if-nez v14, :cond_b

    .line 259
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 262
    move-result v4

    .line 263
    add-int/2addr v4, v6

    .line 264
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 267
    move-result v8

    .line 268
    add-int/2addr v8, v4

    .line 269
    invoke-virtual {v12, v4, v8}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 272
    invoke-static {v13, v12, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 275
    goto :goto_4

    .line 276
    :cond_b
    iget-object v14, v12, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 278
    if-ne v8, v14, :cond_c

    .line 280
    iget-object v8, v9, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 282
    if-nez v8, :cond_c

    .line 284
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 287
    move-result v4

    .line 288
    sub-int v4, v6, v4

    .line 290
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 293
    move-result v8

    .line 294
    sub-int v8, v4, v8

    .line 296
    invoke-virtual {v12, v8, v4}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 299
    invoke-static {v13, v12, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 302
    goto :goto_4

    .line 303
    :cond_c
    if-eqz v4, :cond_9

    .line 305
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 308
    move-result v4

    .line 309
    if-nez v4, :cond_9

    .line 311
    invoke-static {v13, v1, v12, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->f(ILandroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;Z)V

    .line 314
    goto :goto_4

    .line 315
    :cond_d
    move/from16 v16, v4

    .line 317
    const/16 v17, 0x0

    .line 319
    instance-of v3, v0, Landroidx/constraintlayout/core/widgets/h;

    .line 321
    if-eqz v3, :cond_e

    .line 323
    return-void

    .line 324
    :cond_e
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 327
    move-result-object v3

    .line 328
    if-eqz v3, :cond_1a

    .line 330
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_1a

    .line 336
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 339
    move-result-object v3

    .line 340
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 343
    move-result-object v3

    .line 344
    :cond_f
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 347
    move-result v4

    .line 348
    if-eqz v4, :cond_1a

    .line 350
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 353
    move-result-object v4

    .line 354
    check-cast v4, Landroidx/constraintlayout/core/widgets/d;

    .line 356
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 358
    add-int/lit8 v6, p0, 0x1

    .line 360
    invoke-static {v6, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 363
    move-result v8

    .line 364
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 367
    move-result v9

    .line 368
    if-eqz v9, :cond_10

    .line 370
    if-eqz v8, :cond_10

    .line 372
    new-instance v9, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 374
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 377
    sget v12, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 379
    invoke-static {v6, v5, v1, v9, v12}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 382
    :cond_10
    iget-object v9, v5, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 384
    if-ne v4, v9, :cond_11

    .line 386
    iget-object v9, v5, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 388
    iget-object v9, v9, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 390
    if-eqz v9, :cond_11

    .line 392
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 395
    move-result v9

    .line 396
    if-nez v9, :cond_12

    .line 398
    :cond_11
    iget-object v9, v5, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 400
    if-ne v4, v9, :cond_13

    .line 402
    iget-object v9, v5, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 404
    iget-object v9, v9, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 406
    if-eqz v9, :cond_13

    .line 408
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 411
    move-result v9

    .line 412
    if-eqz v9, :cond_13

    .line 414
    :cond_12
    move/from16 v9, v16

    .line 416
    goto :goto_6

    .line 417
    :cond_13
    move v9, v11

    .line 418
    :goto_6
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 421
    move-result-object v12

    .line 422
    sget-object v13, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 424
    if-ne v12, v13, :cond_16

    .line 426
    if-eqz v8, :cond_14

    .line 428
    goto :goto_7

    .line 429
    :cond_14
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 432
    move-result-object v4

    .line 433
    if-ne v4, v13, :cond_f

    .line 435
    iget v4, v5, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 437
    if-ltz v4, :cond_f

    .line 439
    iget v4, v5, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 441
    if-ltz v4, :cond_f

    .line 443
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 446
    move-result v4

    .line 447
    if-eq v4, v10, :cond_15

    .line 449
    iget v4, v5, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 451
    if-nez v4, :cond_f

    .line 453
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 456
    move-result v4

    .line 457
    cmpl-float v4, v4, v17

    .line 459
    if-nez v4, :cond_f

    .line 461
    :cond_15
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 464
    move-result v4

    .line 465
    if-nez v4, :cond_f

    .line 467
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->E0()Z

    .line 470
    move-result v4

    .line 471
    if-nez v4, :cond_f

    .line 473
    if-eqz v9, :cond_f

    .line 475
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 478
    move-result v4

    .line 479
    if-nez v4, :cond_f

    .line 481
    invoke-static {v6, v0, v1, v5, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->g(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;Z)V

    .line 484
    goto/16 :goto_5

    .line 486
    :cond_16
    :goto_7
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 489
    move-result v8

    .line 490
    if-eqz v8, :cond_17

    .line 492
    goto/16 :goto_5

    .line 494
    :cond_17
    iget-object v8, v5, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 496
    if-ne v4, v8, :cond_18

    .line 498
    iget-object v12, v5, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 500
    iget-object v12, v12, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 502
    if-nez v12, :cond_18

    .line 504
    invoke-virtual {v8}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 507
    move-result v4

    .line 508
    add-int/2addr v4, v7

    .line 509
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 512
    move-result v8

    .line 513
    add-int/2addr v8, v4

    .line 514
    invoke-virtual {v5, v4, v8}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 517
    invoke-static {v6, v5, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 520
    goto/16 :goto_5

    .line 522
    :cond_18
    iget-object v12, v5, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 524
    if-ne v4, v12, :cond_19

    .line 526
    iget-object v4, v8, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 528
    if-nez v4, :cond_19

    .line 530
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 533
    move-result v4

    .line 534
    sub-int v4, v7, v4

    .line 536
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 539
    move-result v8

    .line 540
    sub-int v8, v4, v8

    .line 542
    invoke-virtual {v5, v8, v4}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 545
    invoke-static {v6, v5, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 548
    goto/16 :goto_5

    .line 550
    :cond_19
    if-eqz v9, :cond_f

    .line 552
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 555
    move-result v4

    .line 556
    if-nez v4, :cond_f

    .line 558
    invoke-static {v6, v1, v5, v2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->f(ILandroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;Z)V

    .line 561
    goto/16 :goto_5

    .line 563
    :cond_1a
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->N0()V

    .line 566
    return-void
.end method

.method public static c(I)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, p0, :cond_0

    .line 9
    const-string v2, "  "

    .line 11
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    const-string v2, "+-("

    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    const-string p0, ") "

    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method private static d(ILandroidx/constraintlayout/core/widgets/a;Landroidx/constraintlayout/core/widgets/analyzer/b$b;IZ)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/a;->n2()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    if-nez p3, :cond_0

    .line 9
    add-int/lit8 p0, p0, 0x1

    .line 11
    invoke-static {p0, p1, p2, p4}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 14
    return-void

    .line 15
    :cond_0
    add-int/lit8 p0, p0, 0x1

    .line 17
    invoke-static {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 20
    :cond_1
    return-void
.end method

.method public static e(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;IILandroidx/constraintlayout/core/widgets/c;ZZZ)Z
    .locals 20

    .prologue
    .line 1
    if-eqz p7, :cond_1

    .line 3
    :cond_0
    :goto_0
    const/16 v16, 0x0

    .line 5
    goto/16 :goto_10

    .line 7
    :cond_1
    if-nez p2, :cond_2

    .line 9
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_3

    .line 15
    goto :goto_0

    .line 16
    :cond_2
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_3

    .line 22
    goto :goto_0

    .line 23
    :cond_3
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->P2()Z

    .line 26
    move-result v1

    .line 27
    invoke-virtual/range {p4 .. p4}, Landroidx/constraintlayout/core/widgets/c;->c()Landroidx/constraintlayout/core/widgets/e;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual/range {p4 .. p4}, Landroidx/constraintlayout/core/widgets/c;->g()Landroidx/constraintlayout/core/widgets/e;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual/range {p4 .. p4}, Landroidx/constraintlayout/core/widgets/c;->e()Landroidx/constraintlayout/core/widgets/e;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual/range {p4 .. p4}, Landroidx/constraintlayout/core/widgets/c;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 42
    move-result-object v5

    .line 43
    invoke-virtual/range {p4 .. p4}, Landroidx/constraintlayout/core/widgets/c;->f()Landroidx/constraintlayout/core/widgets/e;

    .line 46
    move-result-object v6

    .line 47
    iget-object v7, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 49
    aget-object v7, v7, p3

    .line 51
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 53
    add-int/lit8 v8, p3, 0x1

    .line 55
    aget-object v3, v3, v8

    .line 57
    iget-object v9, v7, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 59
    if-eqz v9, :cond_0

    .line 61
    iget-object v10, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 63
    if-nez v10, :cond_4

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 69
    move-result v9

    .line 70
    if-eqz v9, :cond_0

    .line 72
    iget-object v9, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 74
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 77
    move-result v9

    .line 78
    if-nez v9, :cond_5

    .line 80
    goto :goto_0

    .line 81
    :cond_5
    if-eqz v4, :cond_0

    .line 83
    if-nez v5, :cond_6

    .line 85
    goto :goto_0

    .line 86
    :cond_6
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 88
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 91
    move-result v7

    .line 92
    iget-object v9, v4, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 94
    aget-object v9, v9, p3

    .line 96
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 99
    move-result v9

    .line 100
    add-int/2addr v9, v7

    .line 101
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 103
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 106
    move-result v3

    .line 107
    iget-object v7, v5, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 109
    aget-object v7, v7, v8

    .line 111
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 114
    move-result v7

    .line 115
    sub-int/2addr v3, v7

    .line 116
    sub-int v7, v3, v9

    .line 118
    if-gtz v7, :cond_7

    .line 120
    goto :goto_0

    .line 121
    :cond_7
    new-instance v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 123
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 126
    move-object v13, v2

    .line 127
    const/4 v11, 0x0

    .line 128
    const/4 v12, 0x0

    .line 129
    const/4 v14, 0x0

    .line 130
    const/4 v15, 0x0

    .line 131
    :goto_1
    const/16 v17, 0x0

    .line 133
    if-nez v11, :cond_10

    .line 135
    const/4 v0, 0x1

    .line 136
    invoke-static {v0, v13}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 139
    move-result v18

    .line 140
    if-nez v18, :cond_8

    .line 142
    goto/16 :goto_0

    .line 144
    :cond_8
    iget-object v0, v13, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 146
    aget-object v0, v0, p2

    .line 148
    move-object/from16 v18, v2

    .line 150
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 152
    if-ne v0, v2, :cond_9

    .line 154
    goto/16 :goto_0

    .line 156
    :cond_9
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_a

    .line 162
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 165
    move-result-object v0

    .line 166
    sget v2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 168
    move-object/from16 v19, v6

    .line 170
    const/4 v6, 0x1

    .line 171
    invoke-static {v6, v13, v0, v10, v2}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 174
    goto :goto_2

    .line 175
    :cond_a
    move-object/from16 v19, v6

    .line 177
    :goto_2
    iget-object v0, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 179
    aget-object v0, v0, p3

    .line 181
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 184
    move-result v0

    .line 185
    add-int/2addr v0, v15

    .line 186
    if-nez p2, :cond_b

    .line 188
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 191
    move-result v2

    .line 192
    :goto_3
    add-int/2addr v2, v0

    .line 193
    goto :goto_4

    .line 194
    :cond_b
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 197
    move-result v2

    .line 198
    goto :goto_3

    .line 199
    :goto_4
    iget-object v0, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 201
    aget-object v0, v0, v8

    .line 203
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 206
    move-result v0

    .line 207
    add-int v15, v0, v2

    .line 209
    add-int/lit8 v14, v14, 0x1

    .line 211
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 214
    move-result v0

    .line 215
    const/16 v2, 0x8

    .line 217
    if-eq v0, v2, :cond_c

    .line 219
    add-int/lit8 v12, v12, 0x1

    .line 221
    :cond_c
    iget-object v0, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 223
    aget-object v0, v0, v8

    .line 225
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 227
    if-eqz v0, :cond_e

    .line 229
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 231
    iget-object v2, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 233
    aget-object v2, v2, p3

    .line 235
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 237
    if-eqz v2, :cond_e

    .line 239
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 241
    if-eq v2, v13, :cond_d

    .line 243
    goto :goto_5

    .line 244
    :cond_d
    move-object/from16 v17, v0

    .line 246
    :cond_e
    :goto_5
    if-eqz v17, :cond_f

    .line 248
    move-object/from16 v13, v17

    .line 250
    goto :goto_6

    .line 251
    :cond_f
    const/4 v11, 0x1

    .line 252
    :goto_6
    move-object/from16 v2, v18

    .line 254
    move-object/from16 v6, v19

    .line 256
    goto :goto_1

    .line 257
    :cond_10
    move-object/from16 v18, v2

    .line 259
    move-object/from16 v19, v6

    .line 261
    if-nez v12, :cond_11

    .line 263
    goto/16 :goto_0

    .line 265
    :cond_11
    if-eq v12, v14, :cond_12

    .line 267
    goto/16 :goto_0

    .line 269
    :cond_12
    if-ge v7, v15, :cond_13

    .line 271
    goto/16 :goto_0

    .line 273
    :cond_13
    sub-int/2addr v7, v15

    .line 274
    const/4 v0, 0x2

    .line 275
    if-eqz p5, :cond_15

    .line 277
    add-int/lit8 v2, v12, 0x1

    .line 279
    div-int/2addr v7, v2

    .line 280
    :cond_14
    const/4 v6, 0x1

    .line 281
    goto :goto_7

    .line 282
    :cond_15
    if-eqz p6, :cond_14

    .line 284
    if-le v12, v0, :cond_14

    .line 286
    div-int/2addr v7, v12

    .line 287
    const/4 v6, 0x1

    .line 288
    sub-int/2addr v7, v6

    .line 289
    :goto_7
    if-ne v12, v6, :cond_18

    .line 291
    if-nez p2, :cond_16

    .line 293
    invoke-virtual/range {v19 .. v19}, Landroidx/constraintlayout/core/widgets/e;->E()F

    .line 296
    move-result v0

    .line 297
    goto :goto_8

    .line 298
    :cond_16
    invoke-virtual/range {v19 .. v19}, Landroidx/constraintlayout/core/widgets/e;->g0()F

    .line 301
    move-result v0

    .line 302
    :goto_8
    const/high16 v2, 0x3f000000    # 0.5f

    .line 304
    int-to-float v3, v9

    .line 305
    add-float/2addr v3, v2

    .line 306
    int-to-float v2, v7

    .line 307
    mul-float/2addr v2, v0

    .line 308
    add-float/2addr v2, v3

    .line 309
    float-to-int v0, v2

    .line 310
    if-nez p2, :cond_17

    .line 312
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 315
    move-result v2

    .line 316
    add-int/2addr v2, v0

    .line 317
    invoke-virtual {v4, v0, v2}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 320
    goto :goto_9

    .line 321
    :cond_17
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 324
    move-result v2

    .line 325
    add-int/2addr v2, v0

    .line 326
    invoke-virtual {v4, v0, v2}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 329
    :goto_9
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 332
    move-result-object v0

    .line 333
    const/4 v6, 0x1

    .line 334
    invoke-static {v6, v4, v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 337
    return v6

    .line 338
    :cond_18
    if-eqz p5, :cond_1f

    .line 340
    add-int/2addr v9, v7

    .line 341
    move-object/from16 v2, v18

    .line 343
    const/4 v0, 0x0

    .line 344
    :goto_a
    if-nez v0, :cond_22

    .line 346
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 349
    move-result v3

    .line 350
    const/16 v4, 0x8

    .line 352
    if-ne v3, v4, :cond_1a

    .line 354
    if-nez p2, :cond_19

    .line 356
    invoke-virtual {v2, v9, v9}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 359
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 362
    move-result-object v3

    .line 363
    invoke-static {v6, v2, v3, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 366
    goto :goto_b

    .line 367
    :cond_19
    invoke-virtual {v2, v9, v9}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 370
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 373
    move-result-object v3

    .line 374
    invoke-static {v6, v2, v3}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 377
    :goto_b
    move-object/from16 v3, p1

    .line 379
    const/4 v5, 0x0

    .line 380
    goto :goto_e

    .line 381
    :cond_1a
    iget-object v3, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 383
    aget-object v3, v3, p3

    .line 385
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 388
    move-result v3

    .line 389
    add-int/2addr v3, v9

    .line 390
    if-nez p2, :cond_1b

    .line 392
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 395
    move-result v5

    .line 396
    add-int/2addr v5, v3

    .line 397
    invoke-virtual {v2, v3, v5}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 400
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 403
    move-result-object v5

    .line 404
    const/4 v6, 0x1

    .line 405
    invoke-static {v6, v2, v5, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 408
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 411
    move-result v5

    .line 412
    :goto_c
    add-int/2addr v5, v3

    .line 413
    goto :goto_d

    .line 414
    :cond_1b
    const/4 v6, 0x1

    .line 415
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 418
    move-result v5

    .line 419
    add-int/2addr v5, v3

    .line 420
    invoke-virtual {v2, v3, v5}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 423
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 426
    move-result-object v5

    .line 427
    invoke-static {v6, v2, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 430
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 433
    move-result v5

    .line 434
    goto :goto_c

    .line 435
    :goto_d
    iget-object v3, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 437
    aget-object v3, v3, v8

    .line 439
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 442
    move-result v3

    .line 443
    add-int/2addr v3, v5

    .line 444
    add-int/2addr v3, v7

    .line 445
    move v9, v3

    .line 446
    const/4 v5, 0x0

    .line 447
    move-object/from16 v3, p1

    .line 449
    :goto_e
    invoke-virtual {v2, v3, v5}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 452
    iget-object v5, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 454
    aget-object v5, v5, v8

    .line 456
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 458
    if-eqz v5, :cond_1c

    .line 460
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 462
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 464
    aget-object v6, v6, p3

    .line 466
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 468
    if-eqz v6, :cond_1c

    .line 470
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 472
    if-eq v6, v2, :cond_1d

    .line 474
    :cond_1c
    move-object/from16 v5, v17

    .line 476
    :cond_1d
    if-eqz v5, :cond_1e

    .line 478
    move-object v2, v5

    .line 479
    goto :goto_f

    .line 480
    :cond_1e
    const/4 v0, 0x1

    .line 481
    :goto_f
    const/4 v6, 0x1

    .line 482
    goto/16 :goto_a

    .line 484
    :cond_1f
    if-eqz p6, :cond_21

    .line 486
    if-ne v12, v0, :cond_0

    .line 488
    if-nez p2, :cond_20

    .line 490
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 493
    move-result v0

    .line 494
    add-int/2addr v0, v9

    .line 495
    invoke-virtual {v4, v9, v0}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 498
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 501
    move-result v0

    .line 502
    sub-int v0, v3, v0

    .line 504
    invoke-virtual {v5, v0, v3}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 507
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 510
    move-result-object v0

    .line 511
    const/4 v6, 0x1

    .line 512
    invoke-static {v6, v4, v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 515
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 518
    move-result-object v0

    .line 519
    invoke-static {v6, v5, v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 522
    return v6

    .line 523
    :cond_20
    const/4 v6, 0x1

    .line 524
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 527
    move-result v0

    .line 528
    add-int/2addr v0, v9

    .line 529
    invoke-virtual {v4, v9, v0}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 532
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 535
    move-result v0

    .line 536
    sub-int v0, v3, v0

    .line 538
    invoke-virtual {v5, v0, v3}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 541
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 544
    move-result-object v0

    .line 545
    invoke-static {v6, v4, v0}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 548
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 551
    move-result-object v0

    .line 552
    invoke-static {v6, v5, v0}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 555
    return v6

    .line 556
    :cond_21
    const/4 v6, 0x1

    .line 557
    :cond_22
    return v6

    .line 558
    :goto_10
    return v16
.end method

.method private static f(ILandroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;Z)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->E()F

    .line 4
    move-result v0

    .line 5
    iget-object v1, p2, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 7
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 9
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p2, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 15
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 17
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 20
    move-result v2

    .line 21
    iget-object v3, p2, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 23
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, v1

    .line 28
    iget-object v4, p2, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 30
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 33
    move-result v4

    .line 34
    sub-int v4, v2, v4

    .line 36
    const/high16 v5, 0x3f000000    # 0.5f

    .line 38
    if-ne v1, v2, :cond_0

    .line 40
    move v0, v5

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v1, v3

    .line 43
    move v2, v4

    .line 44
    :goto_0
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 47
    move-result v3

    .line 48
    sub-int v4, v2, v1

    .line 50
    sub-int/2addr v4, v3

    .line 51
    if-le v1, v2, :cond_1

    .line 53
    sub-int v4, v1, v2

    .line 55
    sub-int/2addr v4, v3

    .line 56
    :cond_1
    if-lez v4, :cond_2

    .line 58
    int-to-float v4, v4

    .line 59
    mul-float/2addr v0, v4

    .line 60
    add-float/2addr v0, v5

    .line 61
    :goto_1
    float-to-int v0, v0

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    int-to-float v4, v4

    .line 64
    mul-float/2addr v0, v4

    .line 65
    goto :goto_1

    .line 66
    :goto_2
    add-int/2addr v0, v1

    .line 67
    add-int v4, v0, v3

    .line 69
    if-le v1, v2, :cond_3

    .line 71
    sub-int v4, v0, v3

    .line 73
    :cond_3
    invoke-virtual {p2, v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 76
    add-int/lit8 p0, p0, 0x1

    .line 78
    invoke-static {p0, p2, p1, p3}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 81
    return-void
.end method

.method private static g(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;Z)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->E()F

    .line 4
    move-result v0

    .line 5
    iget-object v1, p3, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 7
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 9
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p3, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 15
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 18
    move-result v2

    .line 19
    add-int/2addr v2, v1

    .line 20
    iget-object v1, p3, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 22
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 24
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 27
    move-result v1

    .line 28
    iget-object v3, p3, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 30
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 33
    move-result v3

    .line 34
    sub-int/2addr v1, v3

    .line 35
    if-lt v1, v2, :cond_4

    .line 37
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 40
    move-result v3

    .line 41
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 44
    move-result v4

    .line 45
    const/16 v5, 0x8

    .line 47
    const/high16 v6, 0x3f000000    # 0.5f

    .line 49
    if-eq v4, v5, :cond_3

    .line 51
    iget v4, p3, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 53
    const/4 v5, 0x2

    .line 54
    if-ne v4, v5, :cond_1

    .line 56
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/f;

    .line 58
    if-eqz v3, :cond_0

    .line 60
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 63
    move-result p1

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 72
    move-result p1

    .line 73
    :goto_0
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->E()F

    .line 76
    move-result v3

    .line 77
    mul-float/2addr v3, v6

    .line 78
    int-to-float p1, p1

    .line 79
    mul-float/2addr v3, p1

    .line 80
    float-to-int v3, v3

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    if-nez v4, :cond_2

    .line 84
    sub-int v3, v1, v2

    .line 86
    :cond_2
    :goto_1
    iget p1, p3, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 88
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 91
    move-result v3

    .line 92
    iget p1, p3, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 94
    if-lez p1, :cond_3

    .line 96
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 99
    move-result v3

    .line 100
    :cond_3
    sub-int/2addr v1, v2

    .line 101
    sub-int/2addr v1, v3

    .line 102
    int-to-float p1, v1

    .line 103
    mul-float/2addr v0, p1

    .line 104
    add-float/2addr v0, v6

    .line 105
    float-to-int p1, v0

    .line 106
    add-int/2addr v2, p1

    .line 107
    add-int/2addr v3, v2

    .line 108
    invoke-virtual {p3, v2, v3}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 111
    add-int/lit8 p0, p0, 0x1

    .line 113
    invoke-static {p0, p3, p2, p4}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 116
    :cond_4
    return-void
.end method

.method private static h(ILandroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->g0()F

    .line 4
    move-result v0

    .line 5
    iget-object v1, p2, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 7
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 9
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p2, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 15
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 17
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 20
    move-result v2

    .line 21
    iget-object v3, p2, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 23
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, v1

    .line 28
    iget-object v4, p2, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 30
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 33
    move-result v4

    .line 34
    sub-int v4, v2, v4

    .line 36
    const/high16 v5, 0x3f000000    # 0.5f

    .line 38
    if-ne v1, v2, :cond_0

    .line 40
    move v0, v5

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v1, v3

    .line 43
    move v2, v4

    .line 44
    :goto_0
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 47
    move-result v3

    .line 48
    sub-int v4, v2, v1

    .line 50
    sub-int/2addr v4, v3

    .line 51
    if-le v1, v2, :cond_1

    .line 53
    sub-int v4, v1, v2

    .line 55
    sub-int/2addr v4, v3

    .line 56
    :cond_1
    if-lez v4, :cond_2

    .line 58
    int-to-float v4, v4

    .line 59
    mul-float/2addr v0, v4

    .line 60
    add-float/2addr v0, v5

    .line 61
    :goto_1
    float-to-int v0, v0

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    int-to-float v4, v4

    .line 64
    mul-float/2addr v0, v4

    .line 65
    goto :goto_1

    .line 66
    :goto_2
    add-int v4, v1, v0

    .line 68
    add-int v5, v4, v3

    .line 70
    if-le v1, v2, :cond_3

    .line 72
    sub-int v4, v1, v0

    .line 74
    sub-int v5, v4, v3

    .line 76
    :cond_3
    invoke-virtual {p2, v4, v5}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 79
    add-int/lit8 p0, p0, 0x1

    .line 81
    invoke-static {p0, p2, p1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 84
    return-void
.end method

.method private static i(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->g0()F

    .line 4
    move-result v0

    .line 5
    iget-object v1, p3, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 7
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 9
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p3, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 15
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 18
    move-result v2

    .line 19
    add-int/2addr v2, v1

    .line 20
    iget-object v1, p3, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 22
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 24
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 27
    move-result v1

    .line 28
    iget-object v3, p3, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 30
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 33
    move-result v3

    .line 34
    sub-int/2addr v1, v3

    .line 35
    if-lt v1, v2, :cond_4

    .line 37
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 40
    move-result v3

    .line 41
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 44
    move-result v4

    .line 45
    const/16 v5, 0x8

    .line 47
    const/high16 v6, 0x3f000000    # 0.5f

    .line 49
    if-eq v4, v5, :cond_3

    .line 51
    iget v4, p3, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 53
    const/4 v5, 0x2

    .line 54
    if-ne v4, v5, :cond_1

    .line 56
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/f;

    .line 58
    if-eqz v3, :cond_0

    .line 60
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 63
    move-result p1

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 72
    move-result p1

    .line 73
    :goto_0
    mul-float v3, v0, v6

    .line 75
    int-to-float p1, p1

    .line 76
    mul-float/2addr v3, p1

    .line 77
    float-to-int v3, v3

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    if-nez v4, :cond_2

    .line 81
    sub-int v3, v1, v2

    .line 83
    :cond_2
    :goto_1
    iget p1, p3, Landroidx/constraintlayout/core/widgets/e;->C:I

    .line 85
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 88
    move-result v3

    .line 89
    iget p1, p3, Landroidx/constraintlayout/core/widgets/e;->D:I

    .line 91
    if-lez p1, :cond_3

    .line 93
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 96
    move-result v3

    .line 97
    :cond_3
    sub-int/2addr v1, v2

    .line 98
    sub-int/2addr v1, v3

    .line 99
    int-to-float p1, v1

    .line 100
    mul-float/2addr v0, p1

    .line 101
    add-float/2addr v0, v6

    .line 102
    float-to-int p1, v0

    .line 103
    add-int/2addr v2, p1

    .line 104
    add-int/2addr v3, v2

    .line 105
    invoke-virtual {p3, v2, v3}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 108
    add-int/lit8 p0, p0, 0x1

    .line 110
    invoke-static {p0, p3, p2}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 113
    :cond_4
    return-void
.end method

.method public static j(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    sput v2, Landroidx/constraintlayout/core/widgets/analyzer/h;->e:I

    .line 12
    sput v2, Landroidx/constraintlayout/core/widgets/analyzer/h;->f:I

    .line 14
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->V0()V

    .line 17
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 24
    move-result v4

    .line 25
    move v5, v2

    .line 26
    :goto_0
    if-ge v5, v4, :cond_0

    .line 28
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v6

    .line 32
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 34
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->V0()V

    .line 37
    add-int/lit8 v5, v5, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/f;->P2()Z

    .line 43
    move-result v5

    .line 44
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 46
    if-ne v0, v6, :cond_1

    .line 48
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 51
    move-result v0

    .line 52
    invoke-virtual {p0, v2, v0}, Landroidx/constraintlayout/core/widgets/e;->r1(II)V

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/core/widgets/e;->s1(I)V

    .line 59
    :goto_1
    move v0, v2

    .line 60
    move v6, v0

    .line 61
    move v7, v6

    .line 62
    :goto_2
    const/4 v8, 0x1

    .line 63
    const/high16 v9, 0x3f000000    # 0.5f

    .line 65
    const/4 v10, -0x1

    .line 66
    if-ge v0, v4, :cond_7

    .line 68
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    move-result-object v11

    .line 72
    check-cast v11, Landroidx/constraintlayout/core/widgets/e;

    .line 74
    instance-of v12, v11, Landroidx/constraintlayout/core/widgets/h;

    .line 76
    if-eqz v12, :cond_5

    .line 78
    check-cast v11, Landroidx/constraintlayout/core/widgets/h;

    .line 80
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 83
    move-result v12

    .line 84
    if-ne v12, v8, :cond_6

    .line 86
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/h;->p2()I

    .line 89
    move-result v6

    .line 90
    if-eq v6, v10, :cond_2

    .line 92
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/h;->p2()I

    .line 95
    move-result v6

    .line 96
    invoke-virtual {v11, v6}, Landroidx/constraintlayout/core/widgets/h;->x2(I)V

    .line 99
    goto :goto_3

    .line 100
    :cond_2
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/h;->r2()I

    .line 103
    move-result v6

    .line 104
    if-eq v6, v10, :cond_3

    .line 106
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_3

    .line 112
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 115
    move-result v6

    .line 116
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/h;->r2()I

    .line 119
    move-result v9

    .line 120
    sub-int/2addr v6, v9

    .line 121
    invoke-virtual {v11, v6}, Landroidx/constraintlayout/core/widgets/h;->x2(I)V

    .line 124
    goto :goto_3

    .line 125
    :cond_3
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_4

    .line 131
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/h;->s2()F

    .line 134
    move-result v6

    .line 135
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 138
    move-result v10

    .line 139
    int-to-float v10, v10

    .line 140
    mul-float/2addr v6, v10

    .line 141
    add-float/2addr v6, v9

    .line 142
    float-to-int v6, v6

    .line 143
    invoke-virtual {v11, v6}, Landroidx/constraintlayout/core/widgets/h;->x2(I)V

    .line 146
    :cond_4
    :goto_3
    move v6, v8

    .line 147
    goto :goto_4

    .line 148
    :cond_5
    instance-of v9, v11, Landroidx/constraintlayout/core/widgets/a;

    .line 150
    if-eqz v9, :cond_6

    .line 152
    check-cast v11, Landroidx/constraintlayout/core/widgets/a;

    .line 154
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/a;->s2()I

    .line 157
    move-result v9

    .line 158
    if-nez v9, :cond_6

    .line 160
    move v7, v8

    .line 161
    :cond_6
    :goto_4
    add-int/lit8 v0, v0, 0x1

    .line 163
    goto :goto_2

    .line 164
    :cond_7
    if-eqz v6, :cond_9

    .line 166
    move v0, v2

    .line 167
    :goto_5
    if-ge v0, v4, :cond_9

    .line 169
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 172
    move-result-object v6

    .line 173
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 175
    instance-of v11, v6, Landroidx/constraintlayout/core/widgets/h;

    .line 177
    if-eqz v11, :cond_8

    .line 179
    check-cast v6, Landroidx/constraintlayout/core/widgets/h;

    .line 181
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 184
    move-result v11

    .line 185
    if-ne v11, v8, :cond_8

    .line 187
    invoke-static {v2, v6, p1, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 190
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 192
    goto :goto_5

    .line 193
    :cond_9
    invoke-static {v2, p0, p1, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 196
    if-eqz v7, :cond_b

    .line 198
    move v0, v2

    .line 199
    :goto_6
    if-ge v0, v4, :cond_b

    .line 201
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 204
    move-result-object v6

    .line 205
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 207
    instance-of v7, v6, Landroidx/constraintlayout/core/widgets/a;

    .line 209
    if-eqz v7, :cond_a

    .line 211
    check-cast v6, Landroidx/constraintlayout/core/widgets/a;

    .line 213
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/a;->s2()I

    .line 216
    move-result v7

    .line 217
    if-nez v7, :cond_a

    .line 219
    invoke-static {v2, v6, p1, v2, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->d(ILandroidx/constraintlayout/core/widgets/a;Landroidx/constraintlayout/core/widgets/analyzer/b$b;IZ)V

    .line 222
    :cond_a
    add-int/lit8 v0, v0, 0x1

    .line 224
    goto :goto_6

    .line 225
    :cond_b
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 227
    if-ne v1, v0, :cond_c

    .line 229
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 232
    move-result v0

    .line 233
    invoke-virtual {p0, v2, v0}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 236
    goto :goto_7

    .line 237
    :cond_c
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/core/widgets/e;->t1(I)V

    .line 240
    :goto_7
    move v0, v2

    .line 241
    move v1, v0

    .line 242
    move v6, v1

    .line 243
    :goto_8
    if-ge v0, v4, :cond_12

    .line 245
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 248
    move-result-object v7

    .line 249
    check-cast v7, Landroidx/constraintlayout/core/widgets/e;

    .line 251
    instance-of v11, v7, Landroidx/constraintlayout/core/widgets/h;

    .line 253
    if-eqz v11, :cond_10

    .line 255
    check-cast v7, Landroidx/constraintlayout/core/widgets/h;

    .line 257
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 260
    move-result v11

    .line 261
    if-nez v11, :cond_11

    .line 263
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/h;->p2()I

    .line 266
    move-result v1

    .line 267
    if-eq v1, v10, :cond_d

    .line 269
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/h;->p2()I

    .line 272
    move-result v1

    .line 273
    invoke-virtual {v7, v1}, Landroidx/constraintlayout/core/widgets/h;->x2(I)V

    .line 276
    goto :goto_9

    .line 277
    :cond_d
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/h;->r2()I

    .line 280
    move-result v1

    .line 281
    if-eq v1, v10, :cond_e

    .line 283
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_e

    .line 289
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 292
    move-result v1

    .line 293
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/h;->r2()I

    .line 296
    move-result v11

    .line 297
    sub-int/2addr v1, v11

    .line 298
    invoke-virtual {v7, v1}, Landroidx/constraintlayout/core/widgets/h;->x2(I)V

    .line 301
    goto :goto_9

    .line 302
    :cond_e
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_f

    .line 308
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/h;->s2()F

    .line 311
    move-result v1

    .line 312
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 315
    move-result v11

    .line 316
    int-to-float v11, v11

    .line 317
    mul-float/2addr v1, v11

    .line 318
    add-float/2addr v1, v9

    .line 319
    float-to-int v1, v1

    .line 320
    invoke-virtual {v7, v1}, Landroidx/constraintlayout/core/widgets/h;->x2(I)V

    .line 323
    :cond_f
    :goto_9
    move v1, v8

    .line 324
    goto :goto_a

    .line 325
    :cond_10
    instance-of v11, v7, Landroidx/constraintlayout/core/widgets/a;

    .line 327
    if-eqz v11, :cond_11

    .line 329
    check-cast v7, Landroidx/constraintlayout/core/widgets/a;

    .line 331
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/a;->s2()I

    .line 334
    move-result v7

    .line 335
    if-ne v7, v8, :cond_11

    .line 337
    move v6, v8

    .line 338
    :cond_11
    :goto_a
    add-int/lit8 v0, v0, 0x1

    .line 340
    goto :goto_8

    .line 341
    :cond_12
    if-eqz v1, :cond_14

    .line 343
    move v0, v2

    .line 344
    :goto_b
    if-ge v0, v4, :cond_14

    .line 346
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 349
    move-result-object v1

    .line 350
    check-cast v1, Landroidx/constraintlayout/core/widgets/e;

    .line 352
    instance-of v7, v1, Landroidx/constraintlayout/core/widgets/h;

    .line 354
    if-eqz v7, :cond_13

    .line 356
    check-cast v1, Landroidx/constraintlayout/core/widgets/h;

    .line 358
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 361
    move-result v7

    .line 362
    if-nez v7, :cond_13

    .line 364
    invoke-static {v8, v1, p1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 367
    :cond_13
    add-int/lit8 v0, v0, 0x1

    .line 369
    goto :goto_b

    .line 370
    :cond_14
    invoke-static {v2, p0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 373
    if-eqz v6, :cond_16

    .line 375
    move p0, v2

    .line 376
    :goto_c
    if-ge p0, v4, :cond_16

    .line 378
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 381
    move-result-object v0

    .line 382
    check-cast v0, Landroidx/constraintlayout/core/widgets/e;

    .line 384
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/a;

    .line 386
    if-eqz v1, :cond_15

    .line 388
    check-cast v0, Landroidx/constraintlayout/core/widgets/a;

    .line 390
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/a;->s2()I

    .line 393
    move-result v1

    .line 394
    if-ne v1, v8, :cond_15

    .line 396
    invoke-static {v2, v0, p1, v8, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->d(ILandroidx/constraintlayout/core/widgets/a;Landroidx/constraintlayout/core/widgets/analyzer/b$b;IZ)V

    .line 399
    :cond_15
    add-int/lit8 p0, p0, 0x1

    .line 401
    goto :goto_c

    .line 402
    :cond_16
    move p0, v2

    .line 403
    :goto_d
    if-ge p0, v4, :cond_1a

    .line 405
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 408
    move-result-object v0

    .line 409
    check-cast v0, Landroidx/constraintlayout/core/widgets/e;

    .line 411
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 414
    move-result v1

    .line 415
    if-eqz v1, :cond_19

    .line 417
    invoke-static {v2, v0}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 420
    move-result v1

    .line 421
    if-eqz v1, :cond_19

    .line 423
    sget-object v1, Landroidx/constraintlayout/core/widgets/analyzer/h;->c:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 425
    sget v6, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 427
    invoke-static {v2, v0, p1, v1, v6}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 430
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/h;

    .line 432
    if-eqz v1, :cond_18

    .line 434
    move-object v1, v0

    .line 435
    check-cast v1, Landroidx/constraintlayout/core/widgets/h;

    .line 437
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 440
    move-result v1

    .line 441
    if-nez v1, :cond_17

    .line 443
    invoke-static {v2, v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 446
    goto :goto_e

    .line 447
    :cond_17
    invoke-static {v2, v0, p1, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 450
    goto :goto_e

    .line 451
    :cond_18
    invoke-static {v2, v0, p1, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->b(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Z)V

    .line 454
    invoke-static {v2, v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 457
    :cond_19
    :goto_e
    add-int/lit8 p0, p0, 0x1

    .line 459
    goto :goto_d

    .line 460
    :cond_1a
    return-void
.end method

.method private static k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->L0()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    sget v2, Landroidx/constraintlayout/core/widgets/analyzer/h;->f:I

    .line 14
    const/4 v3, 0x1

    .line 15
    add-int/2addr v2, v3

    .line 16
    sput v2, Landroidx/constraintlayout/core/widgets/analyzer/h;->f:I

    .line 18
    instance-of v2, v0, Landroidx/constraintlayout/core/widgets/f;

    .line 20
    if-nez v2, :cond_1

    .line 22
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    add-int/lit8 v2, p0, 0x1

    .line 30
    invoke-static {v2, v0}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 36
    new-instance v4, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 38
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 41
    sget v5, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 43
    invoke-static {v2, v0, v1, v4, v5}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 46
    :cond_1
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 48
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 51
    move-result-object v2

    .line 52
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 54
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 61
    move-result v5

    .line 62
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 65
    move-result v6

    .line 66
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 69
    move-result-object v7

    .line 70
    const/4 v8, 0x0

    .line 71
    const/16 v9, 0x8

    .line 73
    const/4 v10, 0x0

    .line 74
    if-eqz v7, :cond_d

    .line 76
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_d

    .line 82
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 89
    move-result-object v2

    .line 90
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_d

    .line 96
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Landroidx/constraintlayout/core/widgets/d;

    .line 102
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 104
    add-int/lit8 v12, p0, 0x1

    .line 106
    invoke-static {v12, v11}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 109
    move-result v13

    .line 110
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 113
    move-result v14

    .line 114
    if-eqz v14, :cond_2

    .line 116
    if-eqz v13, :cond_2

    .line 118
    new-instance v14, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 120
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 123
    sget v15, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 125
    invoke-static {v12, v11, v1, v14, v15}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 128
    :cond_2
    iget-object v14, v11, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 130
    if-ne v7, v14, :cond_3

    .line 132
    iget-object v14, v11, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 134
    iget-object v14, v14, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 136
    if-eqz v14, :cond_3

    .line 138
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 141
    move-result v14

    .line 142
    if-nez v14, :cond_4

    .line 144
    :cond_3
    iget-object v14, v11, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 146
    if-ne v7, v14, :cond_5

    .line 148
    iget-object v14, v11, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 150
    iget-object v14, v14, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 152
    if-eqz v14, :cond_5

    .line 154
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 157
    move-result v14

    .line 158
    if-eqz v14, :cond_5

    .line 160
    :cond_4
    move v14, v3

    .line 161
    goto :goto_1

    .line 162
    :cond_5
    move v14, v10

    .line 163
    :goto_1
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 166
    move-result-object v15

    .line 167
    move/from16 v16, v3

    .line 169
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 171
    if-ne v15, v3, :cond_8

    .line 173
    if-eqz v13, :cond_6

    .line 175
    goto :goto_2

    .line 176
    :cond_6
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 179
    move-result-object v7

    .line 180
    if-ne v7, v3, :cond_9

    .line 182
    iget v3, v11, Landroidx/constraintlayout/core/widgets/e;->D:I

    .line 184
    if-ltz v3, :cond_9

    .line 186
    iget v3, v11, Landroidx/constraintlayout/core/widgets/e;->C:I

    .line 188
    if-ltz v3, :cond_9

    .line 190
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 193
    move-result v3

    .line 194
    if-eq v3, v9, :cond_7

    .line 196
    iget v3, v11, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 198
    if-nez v3, :cond_9

    .line 200
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 203
    move-result v3

    .line 204
    cmpl-float v3, v3, v8

    .line 206
    if-nez v3, :cond_9

    .line 208
    :cond_7
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 211
    move-result v3

    .line 212
    if-nez v3, :cond_9

    .line 214
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->E0()Z

    .line 217
    move-result v3

    .line 218
    if-nez v3, :cond_9

    .line 220
    if-eqz v14, :cond_9

    .line 222
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 225
    move-result v3

    .line 226
    if-nez v3, :cond_9

    .line 228
    invoke-static {v12, v0, v1, v11}, Landroidx/constraintlayout/core/widgets/analyzer/h;->i(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;)V

    .line 231
    goto :goto_3

    .line 232
    :cond_8
    :goto_2
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 235
    move-result v3

    .line 236
    if-eqz v3, :cond_a

    .line 238
    :cond_9
    :goto_3
    move/from16 v3, v16

    .line 240
    goto/16 :goto_0

    .line 242
    :cond_a
    iget-object v3, v11, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 244
    if-ne v7, v3, :cond_b

    .line 246
    iget-object v13, v11, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 248
    iget-object v13, v13, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 250
    if-nez v13, :cond_b

    .line 252
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 255
    move-result v3

    .line 256
    add-int/2addr v3, v5

    .line 257
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 260
    move-result v7

    .line 261
    add-int/2addr v7, v3

    .line 262
    invoke-virtual {v11, v3, v7}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 265
    invoke-static {v12, v11, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 268
    goto :goto_3

    .line 269
    :cond_b
    iget-object v13, v11, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 271
    if-ne v7, v13, :cond_c

    .line 273
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 275
    if-nez v3, :cond_c

    .line 277
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 280
    move-result v3

    .line 281
    sub-int v3, v5, v3

    .line 283
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 286
    move-result v7

    .line 287
    sub-int v7, v3, v7

    .line 289
    invoke-virtual {v11, v7, v3}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 292
    invoke-static {v12, v11, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 295
    goto :goto_3

    .line 296
    :cond_c
    if-eqz v14, :cond_9

    .line 298
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 301
    move-result v3

    .line 302
    if-nez v3, :cond_9

    .line 304
    invoke-static {v12, v1, v11}, Landroidx/constraintlayout/core/widgets/analyzer/h;->h(ILandroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;)V

    .line 307
    goto :goto_3

    .line 308
    :cond_d
    move/from16 v16, v3

    .line 310
    instance-of v2, v0, Landroidx/constraintlayout/core/widgets/h;

    .line 312
    if-eqz v2, :cond_e

    .line 314
    return-void

    .line 315
    :cond_e
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 318
    move-result-object v2

    .line 319
    if-eqz v2, :cond_1a

    .line 321
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 324
    move-result v2

    .line 325
    if-eqz v2, :cond_1a

    .line 327
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 330
    move-result-object v2

    .line 331
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 334
    move-result-object v2

    .line 335
    :cond_f
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 338
    move-result v3

    .line 339
    if-eqz v3, :cond_1a

    .line 341
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 344
    move-result-object v3

    .line 345
    check-cast v3, Landroidx/constraintlayout/core/widgets/d;

    .line 347
    iget-object v4, v3, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 349
    add-int/lit8 v5, p0, 0x1

    .line 351
    invoke-static {v5, v4}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 354
    move-result v7

    .line 355
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 358
    move-result v11

    .line 359
    if-eqz v11, :cond_10

    .line 361
    if-eqz v7, :cond_10

    .line 363
    new-instance v11, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 365
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 368
    sget v12, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 370
    invoke-static {v5, v4, v1, v11, v12}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 373
    :cond_10
    iget-object v11, v4, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 375
    if-ne v3, v11, :cond_11

    .line 377
    iget-object v11, v4, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 379
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 381
    if-eqz v11, :cond_11

    .line 383
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 386
    move-result v11

    .line 387
    if-nez v11, :cond_12

    .line 389
    :cond_11
    iget-object v11, v4, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 391
    if-ne v3, v11, :cond_13

    .line 393
    iget-object v11, v4, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 395
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 397
    if-eqz v11, :cond_13

    .line 399
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 402
    move-result v11

    .line 403
    if-eqz v11, :cond_13

    .line 405
    :cond_12
    move/from16 v11, v16

    .line 407
    goto :goto_5

    .line 408
    :cond_13
    move v11, v10

    .line 409
    :goto_5
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 412
    move-result-object v12

    .line 413
    sget-object v13, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 415
    if-ne v12, v13, :cond_16

    .line 417
    if-eqz v7, :cond_14

    .line 419
    goto :goto_6

    .line 420
    :cond_14
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 423
    move-result-object v3

    .line 424
    if-ne v3, v13, :cond_f

    .line 426
    iget v3, v4, Landroidx/constraintlayout/core/widgets/e;->D:I

    .line 428
    if-ltz v3, :cond_f

    .line 430
    iget v3, v4, Landroidx/constraintlayout/core/widgets/e;->C:I

    .line 432
    if-ltz v3, :cond_f

    .line 434
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 437
    move-result v3

    .line 438
    if-eq v3, v9, :cond_15

    .line 440
    iget v3, v4, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 442
    if-nez v3, :cond_f

    .line 444
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 447
    move-result v3

    .line 448
    cmpl-float v3, v3, v8

    .line 450
    if-nez v3, :cond_f

    .line 452
    :cond_15
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 455
    move-result v3

    .line 456
    if-nez v3, :cond_f

    .line 458
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->E0()Z

    .line 461
    move-result v3

    .line 462
    if-nez v3, :cond_f

    .line 464
    if-eqz v11, :cond_f

    .line 466
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 469
    move-result v3

    .line 470
    if-nez v3, :cond_f

    .line 472
    invoke-static {v5, v0, v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/h;->i(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;)V

    .line 475
    goto/16 :goto_4

    .line 477
    :cond_16
    :goto_6
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 480
    move-result v7

    .line 481
    if-eqz v7, :cond_17

    .line 483
    goto/16 :goto_4

    .line 485
    :cond_17
    iget-object v7, v4, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 487
    if-ne v3, v7, :cond_18

    .line 489
    iget-object v12, v4, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 491
    iget-object v12, v12, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 493
    if-nez v12, :cond_18

    .line 495
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 498
    move-result v3

    .line 499
    add-int/2addr v3, v6

    .line 500
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 503
    move-result v7

    .line 504
    add-int/2addr v7, v3

    .line 505
    invoke-virtual {v4, v3, v7}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 508
    invoke-static {v5, v4, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 511
    goto/16 :goto_4

    .line 513
    :cond_18
    iget-object v12, v4, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 515
    if-ne v3, v12, :cond_19

    .line 517
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 519
    if-nez v3, :cond_19

    .line 521
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 524
    move-result v3

    .line 525
    sub-int v3, v6, v3

    .line 527
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 530
    move-result v7

    .line 531
    sub-int v7, v3, v7

    .line 533
    invoke-virtual {v4, v7, v3}, Landroidx/constraintlayout/core/widgets/e;->u1(II)V

    .line 536
    invoke-static {v5, v4, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 539
    goto/16 :goto_4

    .line 541
    :cond_19
    if-eqz v11, :cond_f

    .line 543
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 546
    move-result v3

    .line 547
    if-nez v3, :cond_f

    .line 549
    invoke-static {v5, v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/h;->h(ILandroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;)V

    .line 552
    goto/16 :goto_4

    .line 554
    :cond_1a
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 556
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 559
    move-result-object v2

    .line 560
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 563
    move-result-object v3

    .line 564
    if-eqz v3, :cond_1f

    .line 566
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->o()Z

    .line 569
    move-result v3

    .line 570
    if-eqz v3, :cond_1f

    .line 572
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 575
    move-result v3

    .line 576
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 579
    move-result-object v2

    .line 580
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 583
    move-result-object v2

    .line 584
    :cond_1b
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 587
    move-result v4

    .line 588
    if-eqz v4, :cond_1f

    .line 590
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 593
    move-result-object v4

    .line 594
    check-cast v4, Landroidx/constraintlayout/core/widgets/d;

    .line 596
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 598
    add-int/lit8 v6, p0, 0x1

    .line 600
    invoke-static {v6, v5}, Landroidx/constraintlayout/core/widgets/analyzer/h;->a(ILandroidx/constraintlayout/core/widgets/e;)Z

    .line 603
    move-result v7

    .line 604
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 607
    move-result v8

    .line 608
    if-eqz v8, :cond_1c

    .line 610
    if-eqz v7, :cond_1c

    .line 612
    new-instance v8, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 614
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 617
    sget v9, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 619
    invoke-static {v6, v5, v1, v8, v9}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 622
    :cond_1c
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 625
    move-result-object v8

    .line 626
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 628
    if-ne v8, v9, :cond_1d

    .line 630
    if-eqz v7, :cond_1b

    .line 632
    :cond_1d
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 635
    move-result v7

    .line 636
    if-eqz v7, :cond_1e

    .line 638
    goto :goto_7

    .line 639
    :cond_1e
    iget-object v7, v5, Landroidx/constraintlayout/core/widgets/e;->U:Landroidx/constraintlayout/core/widgets/d;

    .line 641
    if-ne v4, v7, :cond_1b

    .line 643
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 646
    move-result v4

    .line 647
    add-int/2addr v4, v3

    .line 648
    invoke-virtual {v5, v4}, Landroidx/constraintlayout/core/widgets/e;->p1(I)V

    .line 651
    invoke-static {v6, v5, v1}, Landroidx/constraintlayout/core/widgets/analyzer/h;->k(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 654
    goto :goto_7

    .line 655
    :cond_1f
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->O0()V

    .line 658
    return-void
.end method
