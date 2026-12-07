.class public Landroidx/constraintlayout/core/widgets/analyzer/i;
.super Ljava/lang/Object;
.source "Grouping.java"


# static fields
.field private static final a:Z = false

.field private static final b:Z = false

.field private static final c:Z = true


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/e;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ">;",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ")",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget v0, p0, Landroidx/constraintlayout/core/widgets/e;->S0:I

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/widgets/e;->T0:I

    .line 8
    :goto_0
    const/4 v1, 0x0

    .line 9
    const/4 v2, -0x1

    .line 10
    if-eq v0, v2, :cond_4

    .line 12
    if-eqz p3, :cond_1

    .line 14
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/analyzer/o;->f()I

    .line 17
    move-result v3

    .line 18
    if-eq v0, v3, :cond_4

    .line 20
    :cond_1
    move v3, v1

    .line 21
    :goto_1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 24
    move-result v4

    .line 25
    if-ge v3, v4, :cond_5

    .line 27
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 33
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/analyzer/o;->f()I

    .line 36
    move-result v5

    .line 37
    if-ne v5, v0, :cond_3

    .line 39
    if-eqz p3, :cond_2

    .line 41
    invoke-virtual {p3, p1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/o;->m(ILandroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 44
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 47
    :cond_2
    move-object p3, v4

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    if-eq v0, v2, :cond_5

    .line 54
    return-object p3

    .line 55
    :cond_5
    :goto_2
    if-nez p3, :cond_9

    .line 57
    instance-of v0, p0, Landroidx/constraintlayout/core/widgets/j;

    .line 59
    if-eqz v0, :cond_7

    .line 61
    move-object v0, p0

    .line 62
    check-cast v0, Landroidx/constraintlayout/core/widgets/j;

    .line 64
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/j;->m2(I)I

    .line 67
    move-result v0

    .line 68
    if-eq v0, v2, :cond_7

    .line 70
    move v2, v1

    .line 71
    :goto_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 74
    move-result v3

    .line 75
    if-ge v2, v3, :cond_7

    .line 77
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 83
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/analyzer/o;->f()I

    .line 86
    move-result v4

    .line 87
    if-ne v4, v0, :cond_6

    .line 89
    move-object p3, v3

    .line 90
    goto :goto_4

    .line 91
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 93
    goto :goto_3

    .line 94
    :cond_7
    :goto_4
    if-nez p3, :cond_8

    .line 96
    new-instance p3, Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 98
    invoke-direct {p3, p1}, Landroidx/constraintlayout/core/widgets/analyzer/o;-><init>(I)V

    .line 101
    :cond_8
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    :cond_9
    invoke-virtual {p3, p0}, Landroidx/constraintlayout/core/widgets/analyzer/o;->a(Landroidx/constraintlayout/core/widgets/e;)Z

    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_d

    .line 110
    instance-of v0, p0, Landroidx/constraintlayout/core/widgets/h;

    .line 112
    if-eqz v0, :cond_b

    .line 114
    move-object v0, p0

    .line 115
    check-cast v0, Landroidx/constraintlayout/core/widgets/h;

    .line 117
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/h;->m2()Landroidx/constraintlayout/core/widgets/d;

    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_a

    .line 127
    const/4 v1, 0x1

    .line 128
    :cond_a
    invoke-virtual {v2, v1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 131
    :cond_b
    if-nez p1, :cond_c

    .line 133
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/analyzer/o;->f()I

    .line 136
    move-result v0

    .line 137
    iput v0, p0, Landroidx/constraintlayout/core/widgets/e;->S0:I

    .line 139
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 141
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 144
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 146
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 149
    goto :goto_5

    .line 150
    :cond_c
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/analyzer/o;->f()I

    .line 153
    move-result v0

    .line 154
    iput v0, p0, Landroidx/constraintlayout/core/widgets/e;->T0:I

    .line 156
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 158
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 161
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/e;->U:Landroidx/constraintlayout/core/widgets/d;

    .line 163
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 166
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 168
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 171
    :goto_5
    iget-object p0, p0, Landroidx/constraintlayout/core/widgets/e;->X:Landroidx/constraintlayout/core/widgets/d;

    .line 173
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/d;->d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 176
    :cond_d
    return-object p3
.end method

.method private static b(Ljava/util/ArrayList;I)Landroidx/constraintlayout/core/widgets/analyzer/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ">;I)",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 14
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/analyzer/o;->f()I

    .line 17
    move-result v3

    .line 18
    if-ne p1, v3, :cond_0

    .line 20
    return-object v2

    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public static c(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)Z
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    move v4, v3

    .line 13
    :goto_0
    if-ge v4, v2, :cond_2

    .line 15
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v5

    .line 19
    check-cast v5, Landroidx/constraintlayout/core/widgets/e;

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 24
    move-result-object v6

    .line 25
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 28
    move-result-object v7

    .line 29
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 32
    move-result-object v8

    .line 33
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 36
    move-result-object v9

    .line 37
    invoke-static {v6, v7, v8, v9}, Landroidx/constraintlayout/core/widgets/analyzer/i;->d(Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;)Z

    .line 40
    move-result v6

    .line 41
    if-nez v6, :cond_0

    .line 43
    :goto_1
    move/from16 v16, v3

    .line 45
    goto/16 :goto_17

    .line 47
    :cond_0
    instance-of v5, v5, Landroidx/constraintlayout/core/widgets/g;

    .line 49
    if-eqz v5, :cond_1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object v4, v0, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 57
    if-eqz v4, :cond_3

    .line 59
    iget-wide v5, v4, Landroidx/constraintlayout/core/f;->L:J

    .line 61
    const-wide/16 v7, 0x1

    .line 63
    add-long/2addr v5, v7

    .line 64
    iput-wide v5, v4, Landroidx/constraintlayout/core/f;->L:J

    .line 66
    :cond_3
    move v5, v3

    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v7, 0x0

    .line 69
    const/4 v8, 0x0

    .line 70
    const/4 v9, 0x0

    .line 71
    const/4 v10, 0x0

    .line 72
    const/4 v11, 0x0

    .line 73
    :goto_2
    if-ge v5, v2, :cond_14

    .line 75
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    move-result-object v13

    .line 79
    check-cast v13, Landroidx/constraintlayout/core/widgets/e;

    .line 81
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 84
    move-result-object v14

    .line 85
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 88
    move-result-object v15

    .line 89
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 96
    move-result-object v12

    .line 97
    invoke-static {v14, v15, v4, v12}, Landroidx/constraintlayout/core/widgets/analyzer/i;->d(Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;)Z

    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_4

    .line 103
    iget-object v4, v0, Landroidx/constraintlayout/core/widgets/f;->g2:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 105
    sget v12, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 107
    move-object/from16 v14, p1

    .line 109
    invoke-static {v3, v13, v14, v4, v12}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 112
    goto :goto_3

    .line 113
    :cond_4
    move-object/from16 v14, p1

    .line 115
    :goto_3
    instance-of v4, v13, Landroidx/constraintlayout/core/widgets/h;

    .line 117
    if-eqz v4, :cond_8

    .line 119
    move-object v12, v13

    .line 120
    check-cast v12, Landroidx/constraintlayout/core/widgets/h;

    .line 122
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 125
    move-result v15

    .line 126
    if-nez v15, :cond_6

    .line 128
    if-nez v8, :cond_5

    .line 130
    new-instance v8, Ljava/util/ArrayList;

    .line 132
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 135
    :cond_5
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    :cond_6
    invoke-virtual {v12}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 141
    move-result v15

    .line 142
    const/4 v3, 0x1

    .line 143
    if-ne v15, v3, :cond_8

    .line 145
    if-nez v6, :cond_7

    .line 147
    new-instance v6, Ljava/util/ArrayList;

    .line 149
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 152
    :cond_7
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    :cond_8
    instance-of v3, v13, Landroidx/constraintlayout/core/widgets/j;

    .line 157
    if-eqz v3, :cond_f

    .line 159
    instance-of v3, v13, Landroidx/constraintlayout/core/widgets/a;

    .line 161
    if-eqz v3, :cond_c

    .line 163
    move-object v3, v13

    .line 164
    check-cast v3, Landroidx/constraintlayout/core/widgets/a;

    .line 166
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/a;->s2()I

    .line 169
    move-result v12

    .line 170
    if-nez v12, :cond_a

    .line 172
    if-nez v7, :cond_9

    .line 174
    new-instance v7, Ljava/util/ArrayList;

    .line 176
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 179
    :cond_9
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 182
    :cond_a
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/a;->s2()I

    .line 185
    move-result v12

    .line 186
    const/4 v15, 0x1

    .line 187
    if-ne v12, v15, :cond_f

    .line 189
    if-nez v9, :cond_b

    .line 191
    new-instance v9, Ljava/util/ArrayList;

    .line 193
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 196
    :cond_b
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    goto :goto_4

    .line 200
    :cond_c
    move-object v3, v13

    .line 201
    check-cast v3, Landroidx/constraintlayout/core/widgets/j;

    .line 203
    if-nez v7, :cond_d

    .line 205
    new-instance v7, Ljava/util/ArrayList;

    .line 207
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 210
    :cond_d
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 213
    if-nez v9, :cond_e

    .line 215
    new-instance v9, Ljava/util/ArrayList;

    .line 217
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 220
    :cond_e
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 223
    :cond_f
    :goto_4
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 225
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 227
    if-nez v3, :cond_11

    .line 229
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 231
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 233
    if-nez v3, :cond_11

    .line 235
    if-nez v4, :cond_11

    .line 237
    instance-of v3, v13, Landroidx/constraintlayout/core/widgets/a;

    .line 239
    if-nez v3, :cond_11

    .line 241
    if-nez v10, :cond_10

    .line 243
    new-instance v10, Ljava/util/ArrayList;

    .line 245
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 248
    :cond_10
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 251
    :cond_11
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 253
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 255
    if-nez v3, :cond_13

    .line 257
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 259
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 261
    if-nez v3, :cond_13

    .line 263
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->U:Landroidx/constraintlayout/core/widgets/d;

    .line 265
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 267
    if-nez v3, :cond_13

    .line 269
    if-nez v4, :cond_13

    .line 271
    instance-of v3, v13, Landroidx/constraintlayout/core/widgets/a;

    .line 273
    if-nez v3, :cond_13

    .line 275
    if-nez v11, :cond_12

    .line 277
    new-instance v11, Ljava/util/ArrayList;

    .line 279
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 282
    :cond_12
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 285
    :cond_13
    add-int/lit8 v5, v5, 0x1

    .line 287
    const/4 v3, 0x0

    .line 288
    goto/16 :goto_2

    .line 290
    :cond_14
    new-instance v3, Ljava/util/ArrayList;

    .line 292
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 295
    if-eqz v6, :cond_15

    .line 297
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 300
    move-result v4

    .line 301
    const/4 v5, 0x0

    .line 302
    :goto_5
    if-ge v5, v4, :cond_15

    .line 304
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 307
    move-result-object v12

    .line 308
    add-int/lit8 v5, v5, 0x1

    .line 310
    check-cast v12, Landroidx/constraintlayout/core/widgets/h;

    .line 312
    const/4 v13, 0x0

    .line 313
    const/4 v14, 0x0

    .line 314
    invoke-static {v12, v13, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 317
    goto :goto_5

    .line 318
    :cond_15
    if-eqz v7, :cond_16

    .line 320
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 323
    move-result v4

    .line 324
    const/4 v5, 0x0

    .line 325
    :goto_6
    if-ge v5, v4, :cond_16

    .line 327
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 330
    move-result-object v6

    .line 331
    add-int/lit8 v5, v5, 0x1

    .line 333
    check-cast v6, Landroidx/constraintlayout/core/widgets/j;

    .line 335
    const/4 v13, 0x0

    .line 336
    const/4 v14, 0x0

    .line 337
    invoke-static {v6, v13, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 340
    move-result-object v12

    .line 341
    invoke-virtual {v6, v3, v13, v12}, Landroidx/constraintlayout/core/widgets/j;->l2(Ljava/util/ArrayList;ILandroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 344
    invoke-virtual {v12, v3}, Landroidx/constraintlayout/core/widgets/analyzer/o;->c(Ljava/util/ArrayList;)V

    .line 347
    goto :goto_6

    .line 348
    :cond_16
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 350
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 353
    move-result-object v4

    .line 354
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 357
    move-result-object v5

    .line 358
    if-eqz v5, :cond_17

    .line 360
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 363
    move-result-object v4

    .line 364
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 367
    move-result-object v4

    .line 368
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_17

    .line 374
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 377
    move-result-object v5

    .line 378
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 380
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 382
    const/4 v13, 0x0

    .line 383
    const/4 v14, 0x0

    .line 384
    invoke-static {v5, v13, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 387
    goto :goto_7

    .line 388
    :cond_17
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 390
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 393
    move-result-object v4

    .line 394
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 397
    move-result-object v5

    .line 398
    if-eqz v5, :cond_18

    .line 400
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 403
    move-result-object v4

    .line 404
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 407
    move-result-object v4

    .line 408
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 411
    move-result v5

    .line 412
    if-eqz v5, :cond_18

    .line 414
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 417
    move-result-object v5

    .line 418
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 420
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 422
    const/4 v13, 0x0

    .line 423
    const/4 v14, 0x0

    .line 424
    invoke-static {v5, v13, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 427
    goto :goto_8

    .line 428
    :cond_18
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->CENTER:Landroidx/constraintlayout/core/widgets/d$a;

    .line 430
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 433
    move-result-object v4

    .line 434
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 437
    move-result-object v5

    .line 438
    if-eqz v5, :cond_19

    .line 440
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 443
    move-result-object v4

    .line 444
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 447
    move-result-object v4

    .line 448
    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 451
    move-result v5

    .line 452
    if-eqz v5, :cond_19

    .line 454
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 457
    move-result-object v5

    .line 458
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 460
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 462
    const/4 v13, 0x0

    .line 463
    const/4 v14, 0x0

    .line 464
    invoke-static {v5, v13, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 467
    goto :goto_9

    .line 468
    :cond_19
    if-eqz v10, :cond_1a

    .line 470
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 473
    move-result v4

    .line 474
    const/4 v5, 0x0

    .line 475
    :goto_a
    if-ge v5, v4, :cond_1a

    .line 477
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 480
    move-result-object v6

    .line 481
    add-int/lit8 v5, v5, 0x1

    .line 483
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 485
    const/4 v13, 0x0

    .line 486
    const/4 v14, 0x0

    .line 487
    invoke-static {v6, v13, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 490
    goto :goto_a

    .line 491
    :cond_1a
    if-eqz v8, :cond_1b

    .line 493
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 496
    move-result v4

    .line 497
    const/4 v5, 0x0

    .line 498
    :goto_b
    if-ge v5, v4, :cond_1b

    .line 500
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 503
    move-result-object v6

    .line 504
    add-int/lit8 v5, v5, 0x1

    .line 506
    check-cast v6, Landroidx/constraintlayout/core/widgets/h;

    .line 508
    const/4 v14, 0x0

    .line 509
    const/4 v15, 0x1

    .line 510
    invoke-static {v6, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 513
    goto :goto_b

    .line 514
    :cond_1b
    if-eqz v9, :cond_1c

    .line 516
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 519
    move-result v4

    .line 520
    const/4 v5, 0x0

    .line 521
    :goto_c
    if-ge v5, v4, :cond_1c

    .line 523
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 526
    move-result-object v6

    .line 527
    add-int/lit8 v5, v5, 0x1

    .line 529
    check-cast v6, Landroidx/constraintlayout/core/widgets/j;

    .line 531
    const/4 v14, 0x0

    .line 532
    const/4 v15, 0x1

    .line 533
    invoke-static {v6, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 536
    move-result-object v7

    .line 537
    invoke-virtual {v6, v3, v15, v7}, Landroidx/constraintlayout/core/widgets/j;->l2(Ljava/util/ArrayList;ILandroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 540
    invoke-virtual {v7, v3}, Landroidx/constraintlayout/core/widgets/analyzer/o;->c(Ljava/util/ArrayList;)V

    .line 543
    goto :goto_c

    .line 544
    :cond_1c
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 546
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 549
    move-result-object v4

    .line 550
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 553
    move-result-object v5

    .line 554
    if-eqz v5, :cond_1d

    .line 556
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 559
    move-result-object v4

    .line 560
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 563
    move-result-object v4

    .line 564
    :goto_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 567
    move-result v5

    .line 568
    if-eqz v5, :cond_1d

    .line 570
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 573
    move-result-object v5

    .line 574
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 576
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 578
    const/4 v14, 0x0

    .line 579
    const/4 v15, 0x1

    .line 580
    invoke-static {v5, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 583
    goto :goto_d

    .line 584
    :cond_1d
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 586
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 589
    move-result-object v4

    .line 590
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 593
    move-result-object v5

    .line 594
    if-eqz v5, :cond_1e

    .line 596
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 599
    move-result-object v4

    .line 600
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 603
    move-result-object v4

    .line 604
    :goto_e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 607
    move-result v5

    .line 608
    if-eqz v5, :cond_1e

    .line 610
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 613
    move-result-object v5

    .line 614
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 616
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 618
    const/4 v14, 0x0

    .line 619
    const/4 v15, 0x1

    .line 620
    invoke-static {v5, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 623
    goto :goto_e

    .line 624
    :cond_1e
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 626
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 629
    move-result-object v4

    .line 630
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 633
    move-result-object v5

    .line 634
    if-eqz v5, :cond_1f

    .line 636
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 639
    move-result-object v4

    .line 640
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 643
    move-result-object v4

    .line 644
    :goto_f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 647
    move-result v5

    .line 648
    if-eqz v5, :cond_1f

    .line 650
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 653
    move-result-object v5

    .line 654
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 656
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 658
    const/4 v14, 0x0

    .line 659
    const/4 v15, 0x1

    .line 660
    invoke-static {v5, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 663
    goto :goto_f

    .line 664
    :cond_1f
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->CENTER:Landroidx/constraintlayout/core/widgets/d$a;

    .line 666
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 669
    move-result-object v4

    .line 670
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 673
    move-result-object v5

    .line 674
    if-eqz v5, :cond_20

    .line 676
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->e()Ljava/util/HashSet;

    .line 679
    move-result-object v4

    .line 680
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 683
    move-result-object v4

    .line 684
    :goto_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 687
    move-result v5

    .line 688
    if-eqz v5, :cond_20

    .line 690
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 693
    move-result-object v5

    .line 694
    check-cast v5, Landroidx/constraintlayout/core/widgets/d;

    .line 696
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 698
    const/4 v14, 0x0

    .line 699
    const/4 v15, 0x1

    .line 700
    invoke-static {v5, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 703
    goto :goto_10

    .line 704
    :cond_20
    if-eqz v11, :cond_21

    .line 706
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 709
    move-result v4

    .line 710
    const/4 v5, 0x0

    .line 711
    :goto_11
    if-ge v5, v4, :cond_21

    .line 713
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 716
    move-result-object v6

    .line 717
    add-int/lit8 v5, v5, 0x1

    .line 719
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 721
    const/4 v14, 0x0

    .line 722
    const/4 v15, 0x1

    .line 723
    invoke-static {v6, v15, v3, v14}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 726
    goto :goto_11

    .line 727
    :cond_21
    const/4 v14, 0x0

    .line 728
    const/4 v4, 0x0

    .line 729
    :goto_12
    if-ge v4, v2, :cond_23

    .line 731
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 734
    move-result-object v5

    .line 735
    check-cast v5, Landroidx/constraintlayout/core/widgets/e;

    .line 737
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->Q0()Z

    .line 740
    move-result v6

    .line 741
    if-eqz v6, :cond_22

    .line 743
    iget v6, v5, Landroidx/constraintlayout/core/widgets/e;->S0:I

    .line 745
    invoke-static {v3, v6}, Landroidx/constraintlayout/core/widgets/analyzer/i;->b(Ljava/util/ArrayList;I)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 748
    move-result-object v6

    .line 749
    iget v5, v5, Landroidx/constraintlayout/core/widgets/e;->T0:I

    .line 751
    invoke-static {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/i;->b(Ljava/util/ArrayList;I)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 754
    move-result-object v5

    .line 755
    if-eqz v6, :cond_22

    .line 757
    if-eqz v5, :cond_22

    .line 759
    const/4 v13, 0x0

    .line 760
    invoke-virtual {v6, v13, v5}, Landroidx/constraintlayout/core/widgets/analyzer/o;->m(ILandroidx/constraintlayout/core/widgets/analyzer/o;)V

    .line 763
    const/4 v7, 0x2

    .line 764
    invoke-virtual {v5, v7}, Landroidx/constraintlayout/core/widgets/analyzer/o;->o(I)V

    .line 767
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 770
    :cond_22
    add-int/lit8 v4, v4, 0x1

    .line 772
    goto :goto_12

    .line 773
    :cond_23
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 776
    move-result v1

    .line 777
    const/4 v15, 0x1

    .line 778
    if-gt v1, v15, :cond_25

    .line 780
    :cond_24
    const/16 v16, 0x0

    .line 782
    goto/16 :goto_17

    .line 784
    :cond_25
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 787
    move-result-object v1

    .line 788
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 790
    if-ne v1, v2, :cond_29

    .line 792
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 795
    move-result v1

    .line 796
    move-object v2, v14

    .line 797
    const/4 v4, 0x0

    .line 798
    const/4 v5, 0x0

    .line 799
    :cond_26
    :goto_13
    if-ge v5, v1, :cond_28

    .line 801
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 804
    move-result-object v6

    .line 805
    add-int/lit8 v5, v5, 0x1

    .line 807
    check-cast v6, Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 809
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/analyzer/o;->g()I

    .line 812
    move-result v7

    .line 813
    const/4 v15, 0x1

    .line 814
    if-ne v7, v15, :cond_27

    .line 816
    goto :goto_13

    .line 817
    :cond_27
    const/4 v13, 0x0

    .line 818
    invoke-virtual {v6, v13}, Landroidx/constraintlayout/core/widgets/analyzer/o;->n(Z)V

    .line 821
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/f;->J2()Landroidx/constraintlayout/core/e;

    .line 824
    move-result-object v7

    .line 825
    invoke-virtual {v6, v7, v13}, Landroidx/constraintlayout/core/widgets/analyzer/o;->l(Landroidx/constraintlayout/core/e;I)I

    .line 828
    move-result v7

    .line 829
    if-le v7, v4, :cond_26

    .line 831
    move-object v2, v6

    .line 832
    move v4, v7

    .line 833
    goto :goto_13

    .line 834
    :cond_28
    if-eqz v2, :cond_29

    .line 836
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 838
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 841
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 844
    const/4 v15, 0x1

    .line 845
    invoke-virtual {v2, v15}, Landroidx/constraintlayout/core/widgets/analyzer/o;->n(Z)V

    .line 848
    goto :goto_14

    .line 849
    :cond_29
    move-object v2, v14

    .line 850
    :goto_14
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 853
    move-result-object v1

    .line 854
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 856
    if-ne v1, v4, :cond_2d

    .line 858
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 861
    move-result v1

    .line 862
    move-object v4, v14

    .line 863
    const/4 v5, 0x0

    .line 864
    const/4 v13, 0x0

    .line 865
    :cond_2a
    :goto_15
    if-ge v5, v1, :cond_2c

    .line 867
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 870
    move-result-object v6

    .line 871
    add-int/lit8 v5, v5, 0x1

    .line 873
    check-cast v6, Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 875
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/analyzer/o;->g()I

    .line 878
    move-result v7

    .line 879
    if-nez v7, :cond_2b

    .line 881
    goto :goto_15

    .line 882
    :cond_2b
    const/4 v7, 0x0

    .line 883
    invoke-virtual {v6, v7}, Landroidx/constraintlayout/core/widgets/analyzer/o;->n(Z)V

    .line 886
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/f;->J2()Landroidx/constraintlayout/core/e;

    .line 889
    move-result-object v7

    .line 890
    const/4 v15, 0x1

    .line 891
    invoke-virtual {v6, v7, v15}, Landroidx/constraintlayout/core/widgets/analyzer/o;->l(Landroidx/constraintlayout/core/e;I)I

    .line 894
    move-result v7

    .line 895
    if-le v7, v13, :cond_2a

    .line 897
    move-object v4, v6

    .line 898
    move v13, v7

    .line 899
    goto :goto_15

    .line 900
    :cond_2c
    const/4 v15, 0x1

    .line 901
    if-eqz v4, :cond_2e

    .line 903
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 905
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 908
    invoke-virtual {v0, v13}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 911
    invoke-virtual {v4, v15}, Landroidx/constraintlayout/core/widgets/analyzer/o;->n(Z)V

    .line 914
    goto :goto_16

    .line 915
    :cond_2d
    const/4 v15, 0x1

    .line 916
    :cond_2e
    move-object v4, v14

    .line 917
    :goto_16
    if-nez v2, :cond_2f

    .line 919
    if-eqz v4, :cond_24

    .line 921
    goto :goto_18

    .line 922
    :goto_17
    return v16

    .line 923
    :cond_2f
    :goto_18
    return v15
.end method

.method public static d(Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;)Z
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p2, v0, :cond_1

    .line 7
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 9
    if-eq p2, v3, :cond_1

    .line 11
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 13
    if-ne p2, v4, :cond_0

    .line 15
    if-eq p0, v3, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p0, v2

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move p0, v1

    .line 21
    :goto_1
    if-eq p3, v0, :cond_3

    .line 23
    sget-object p2, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 25
    if-eq p3, p2, :cond_3

    .line 27
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 29
    if-ne p3, v0, :cond_2

    .line 31
    if-eq p1, p2, :cond_2

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move p1, v2

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    :goto_2
    move p1, v1

    .line 37
    :goto_3
    if-nez p0, :cond_5

    .line 39
    if-eqz p1, :cond_4

    .line 41
    goto :goto_4

    .line 42
    :cond_4
    return v2

    .line 43
    :cond_5
    :goto_4
    return v1
.end method
