.class public final Landroidx/compose/ui/graphics/g4;
.super Ljava/lang/Object;
.source "PathGeometry.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/g4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPathGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n+ 2 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n1#1,316:1\n453#2:317\n*S KotlinDebug\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n*L\n127#1:317\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\'\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0004*\u00020\u00002\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/graphics/d4$c;",
        "a",
        "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4$c;",
        "",
        "contours",
        "b",
        "(Landroidx/compose/ui/graphics/d4;Ljava/util/List;)Ljava/util/List;",
        "destination",
        "e",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/graphics/o4$a;",
        "type",
        "",
        "d",
        "(Landroidx/compose/ui/graphics/o4$a;)I",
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
        "SMAP\nPathGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n+ 2 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n1#1,316:1\n453#2:317\n*S KotlinDebug\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n*L\n127#1:317\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4$c;
    .locals 33
    .param p0    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/d4;->iterator()Landroidx/compose/ui/graphics/j4;

    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x8

    .line 7
    new-array v1, v1, [F

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x2

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 15
    move-result-object v5

    .line 16
    const/4 v6, 0x1

    .line 17
    move v8, v6

    .line 18
    const/4 v9, 0x0

    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x0

    .line 21
    const/4 v14, 0x0

    .line 22
    const/4 v15, 0x0

    .line 23
    :goto_0
    :pswitch_0
    sget-object v12, Landroidx/compose/ui/graphics/o4$a;->Done:Landroidx/compose/ui/graphics/o4$a;

    .line 25
    if-eq v5, v12, :cond_0

    .line 27
    sget-object v12, Landroidx/compose/ui/graphics/g4$a;->a:[I

    .line 29
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 32
    move-result v13

    .line 33
    aget v12, v12, v13

    .line 35
    const/4 v13, 0x5

    .line 36
    const/16 v16, 0x4

    .line 38
    const/16 v17, 0x3

    .line 40
    packed-switch v12, :pswitch_data_0

    .line 43
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 45
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 48
    throw v0

    .line 49
    :cond_0
    :pswitch_1
    const/16 p0, 0x0

    .line 51
    goto/16 :goto_3

    .line 53
    :pswitch_2
    sub-float v5, v10, v14

    .line 55
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 58
    move-result v5

    .line 59
    const v12, 0x358cedba    # 1.05E-6f

    .line 62
    cmpg-float v5, v5, v12

    .line 64
    if-gez v5, :cond_1

    .line 66
    sub-float v5, v11, v15

    .line 68
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 71
    move-result v5

    .line 72
    cmpg-float v5, v5, v12

    .line 74
    if-gez v5, :cond_1

    .line 76
    move/from16 v24, v6

    .line 78
    :goto_1
    const/16 p0, 0x0

    .line 80
    goto/16 :goto_2

    .line 82
    :cond_1
    move v12, v10

    .line 83
    move v13, v11

    .line 84
    move/from16 v16, v14

    .line 86
    move/from16 v17, v15

    .line 88
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/m1;->k(FFFFFFFF)F

    .line 91
    move-result v5

    .line 92
    add-float/2addr v9, v5

    .line 93
    move/from16 v24, v6

    .line 95
    move v10, v14

    .line 96
    move v11, v15

    .line 97
    goto :goto_1

    .line 98
    :pswitch_3
    move/from16 v5, v16

    .line 100
    aget v16, v1, v2

    .line 102
    move/from16 v10, v17

    .line 104
    aget v17, v1, v6

    .line 106
    aget v18, v1, v3

    .line 108
    aget v19, v1, v10

    .line 110
    aget v20, v1, v5

    .line 112
    aget v21, v1, v13

    .line 114
    const/4 v5, 0x6

    .line 115
    aget v22, v1, v5

    .line 117
    const/4 v10, 0x7

    .line 118
    aget v23, v1, v10

    .line 120
    invoke-static/range {v16 .. v23}, Landroidx/compose/ui/graphics/m1;->k(FFFFFFFF)F

    .line 123
    move-result v11

    .line 124
    add-float/2addr v9, v11

    .line 125
    aget v5, v1, v5

    .line 127
    aget v10, v1, v10

    .line 129
    move/from16 v24, v6

    .line 131
    move v11, v10

    .line 132
    const/16 p0, 0x0

    .line 134
    move v10, v5

    .line 135
    goto/16 :goto_2

    .line 137
    :pswitch_4
    move/from16 v5, v16

    .line 139
    move/from16 v10, v17

    .line 141
    aget v11, v1, v2

    .line 143
    aget v12, v1, v6

    .line 145
    move/from16 p0, v5

    .line 147
    aget v5, v1, v3

    .line 149
    aget v10, v1, v10

    .line 151
    move/from16 v24, v6

    .line 153
    aget v6, v1, p0

    .line 155
    aget v13, v1, v13

    .line 157
    const/16 p0, 0x0

    .line 159
    const v7, 0x3f2aaaab

    .line 162
    invoke-static {v5, v11, v7, v11}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 165
    move-result v18

    .line 166
    invoke-static {v10, v12, v7, v12}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 169
    move-result v19

    .line 170
    invoke-static {v5, v6, v7, v6}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 173
    move-result v20

    .line 174
    invoke-static {v10, v13, v7, v13}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 177
    move-result v21

    .line 178
    move/from16 v22, v6

    .line 180
    move/from16 v16, v11

    .line 182
    move/from16 v17, v12

    .line 184
    move/from16 v23, v13

    .line 186
    invoke-static/range {v16 .. v23}, Landroidx/compose/ui/graphics/m1;->k(FFFFFFFF)F

    .line 189
    move-result v5

    .line 190
    add-float/2addr v9, v5

    .line 191
    move/from16 v10, v22

    .line 193
    move/from16 v11, v23

    .line 195
    goto :goto_2

    .line 196
    :pswitch_5
    move/from16 v24, v6

    .line 198
    move/from16 v10, v17

    .line 200
    const/16 p0, 0x0

    .line 202
    aget v25, v1, v2

    .line 204
    aget v26, v1, v24

    .line 206
    aget v29, v1, v3

    .line 208
    aget v30, v1, v10

    .line 210
    move/from16 v27, v25

    .line 212
    move/from16 v28, v26

    .line 214
    move/from16 v31, v29

    .line 216
    move/from16 v32, v30

    .line 218
    invoke-static/range {v25 .. v32}, Landroidx/compose/ui/graphics/m1;->k(FFFFFFFF)F

    .line 221
    move-result v5

    .line 222
    add-float/2addr v9, v5

    .line 223
    move/from16 v10, v29

    .line 225
    move/from16 v11, v30

    .line 227
    goto :goto_2

    .line 228
    :pswitch_6
    move/from16 v24, v6

    .line 230
    const/16 p0, 0x0

    .line 232
    if-nez v8, :cond_2

    .line 234
    goto :goto_3

    .line 235
    :cond_2
    aget v5, v1, v2

    .line 237
    aget v6, v1, v24

    .line 239
    move v8, v2

    .line 240
    move v14, v5

    .line 241
    move v15, v6

    .line 242
    :goto_2
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 245
    move-result-object v5

    .line 246
    move/from16 v6, v24

    .line 248
    goto/16 :goto_0

    .line 250
    :goto_3
    cmpl-float v0, v9, p0

    .line 252
    if-ltz v0, :cond_3

    .line 254
    sget-object v0, Landroidx/compose/ui/graphics/d4$c;->Clockwise:Landroidx/compose/ui/graphics/d4$c;

    .line 256
    return-object v0

    .line 257
    :cond_3
    sget-object v0, Landroidx/compose/ui/graphics/d4$c;->CounterClockwise:Landroidx/compose/ui/graphics/d4$c;

    .line 259
    return-object v0

    .line 40
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static final b(Landroidx/compose/ui/graphics/d4;Ljava/util/List;)Ljava/util/List;
    .locals 18
    .param p0    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/d4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/d4;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/d4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/d4;->iterator()Landroidx/compose/ui/graphics/j4;

    .line 10
    move-result-object v2

    .line 11
    const/16 v3, 0x8

    .line 13
    new-array v3, v3, [F

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x2

    .line 17
    const/4 v6, 0x0

    .line 18
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 21
    move-result-object v7

    .line 22
    const/4 v8, 0x1

    .line 23
    move v9, v8

    .line 24
    move v10, v9

    .line 25
    :goto_0
    :pswitch_0
    sget-object v11, Landroidx/compose/ui/graphics/o4$a;->Done:Landroidx/compose/ui/graphics/o4$a;

    .line 27
    if-eq v7, v11, :cond_1

    .line 29
    sget-object v11, Landroidx/compose/ui/graphics/g4$a;->a:[I

    .line 31
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 34
    move-result v12

    .line 35
    aget v11, v11, v12

    .line 37
    const/4 v12, 0x5

    .line 38
    const/4 v13, 0x4

    .line 39
    const/4 v14, 0x3

    .line 40
    packed-switch v11, :pswitch_data_0

    .line 43
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 45
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 48
    throw v0

    .line 49
    :pswitch_1
    check-cast v1, Landroidx/compose/ui/graphics/v0;

    .line 51
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/v0;->close()V

    .line 54
    goto :goto_2

    .line 55
    :pswitch_2
    move v7, v12

    .line 56
    aget v12, v3, v5

    .line 58
    move v10, v13

    .line 59
    aget v13, v3, v14

    .line 61
    aget v14, v3, v10

    .line 63
    aget v15, v3, v7

    .line 65
    const/4 v7, 0x6

    .line 66
    aget v16, v3, v7

    .line 68
    const/4 v7, 0x7

    .line 69
    aget v17, v3, v7

    .line 71
    move-object v11, v1

    .line 72
    check-cast v11, Landroidx/compose/ui/graphics/v0;

    .line 74
    invoke-virtual/range {v11 .. v17}, Landroidx/compose/ui/graphics/v0;->T(FFFFFF)V

    .line 77
    move v10, v4

    .line 78
    move-object v1, v11

    .line 79
    goto :goto_2

    .line 80
    :pswitch_3
    move v7, v12

    .line 81
    move v10, v13

    .line 82
    aget v11, v3, v5

    .line 84
    aget v12, v3, v14

    .line 86
    aget v10, v3, v10

    .line 88
    aget v7, v3, v7

    .line 90
    invoke-interface {v1, v11, v12, v10, v7}, Landroidx/compose/ui/graphics/d4;->O(FFFF)V

    .line 93
    :goto_1
    move v10, v4

    .line 94
    goto :goto_2

    .line 95
    :pswitch_4
    aget v7, v3, v5

    .line 97
    aget v10, v3, v14

    .line 99
    invoke-interface {v1, v7, v10}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 102
    goto :goto_1

    .line 103
    :pswitch_5
    if-nez v9, :cond_0

    .line 105
    if-nez v10, :cond_0

    .line 107
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 113
    move-result-object v1

    .line 114
    :cond_0
    aget v7, v3, v4

    .line 116
    aget v9, v3, v8

    .line 118
    invoke-interface {v1, v7, v9}, Landroidx/compose/ui/graphics/d4;->E(FF)V

    .line 121
    move v9, v4

    .line 122
    move v10, v8

    .line 123
    :goto_2
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 126
    move-result-object v7

    .line 127
    goto :goto_0

    .line 128
    :cond_1
    if-nez v9, :cond_2

    .line 130
    if-nez v10, :cond_2

    .line 132
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 135
    :cond_2
    return-object v0

    .line 40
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

.method public static synthetic c(Landroidx/compose/ui/graphics/d4;Ljava/util/List;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/g4;->b(Landroidx/compose/ui/graphics/d4;Ljava/util/List;)Ljava/util/List;

    .line 13
    return-object p1
.end method

.method private static final d(Landroidx/compose/ui/graphics/o4$a;)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/g4$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    const/16 v0, 0x8

    .line 11
    const/4 v1, 0x0

    .line 12
    packed-switch p0, :pswitch_data_0

    .line 15
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 17
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 20
    throw p0

    .line 21
    :pswitch_0
    return v1

    .line 22
    :pswitch_1
    return v0

    .line 23
    :pswitch_2
    const/4 p0, 0x6

    .line 24
    return p0

    .line 25
    :pswitch_3
    const/4 p0, 0x4

    .line 26
    return p0

    .line 27
    :pswitch_4
    const/4 p0, 0x2

    .line 28
    return p0

    .line 12
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final e(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 16
    .param p0    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/d4;->iterator()Landroidx/compose/ui/graphics/j4;

    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Landroidx/compose/ui/graphics/y0;

    .line 10
    const/4 v7, 0x0

    .line 11
    invoke-virtual {v2, v7}, Landroidx/compose/ui/graphics/y0;->k2(Z)I

    .line 14
    move-result v2

    .line 15
    new-instance v8, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v8, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    new-instance v9, Ljava/util/ArrayList;

    .line 22
    invoke-direct {v9, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    const/16 v2, 0x8

    .line 27
    new-array v2, v2, [F

    .line 29
    const/4 v10, 0x2

    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-static {v1, v2, v7, v10, v3}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 34
    move-result-object v4

    .line 35
    :goto_0
    sget-object v5, Landroidx/compose/ui/graphics/o4$a;->Done:Landroidx/compose/ui/graphics/o4$a;

    .line 37
    if-eq v4, v5, :cond_1

    .line 39
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    sget-object v5, Landroidx/compose/ui/graphics/o4$a;->Close:Landroidx/compose/ui/graphics/o4$a;

    .line 44
    if-eq v4, v5, :cond_0

    .line 46
    invoke-static {v4}, Landroidx/compose/ui/graphics/g4;->d(Landroidx/compose/ui/graphics/o4$a;)I

    .line 49
    move-result v4

    .line 50
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 53
    move-result-object v4

    .line 54
    const-string v5, "copyOf(...)"

    .line 56
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    :cond_0
    invoke-static {v1, v2, v7, v10, v3}, Landroidx/compose/ui/graphics/j4;->V0(Landroidx/compose/ui/graphics/j4;[FIILjava/lang/Object;)Landroidx/compose/ui/graphics/o4$a;

    .line 65
    move-result-object v4

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 70
    move-result v1

    .line 71
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 74
    move-result v2

    .line 75
    const/4 v11, 0x1

    .line 76
    sub-int/2addr v2, v11

    .line 77
    move v12, v2

    .line 78
    move v13, v7

    .line 79
    move v2, v11

    .line 80
    :goto_1
    const/4 v3, -0x1

    .line 81
    if-ge v3, v12, :cond_4

    .line 83
    if-eqz v2, :cond_2

    .line 85
    add-int/lit8 v1, v1, -0x1

    .line 87
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v2

    .line 91
    check-cast v2, [F

    .line 93
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->Le([F)I

    .line 96
    move-result v3

    .line 97
    add-int/lit8 v4, v3, -0x1

    .line 99
    aget v4, v2, v4

    .line 101
    aget v3, v2, v3

    .line 103
    invoke-interface {v0, v4, v3}, Landroidx/compose/ui/graphics/d4;->E(FF)V

    .line 106
    move v15, v7

    .line 107
    :goto_2
    move v14, v1

    .line 108
    goto :goto_3

    .line 109
    :cond_2
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    move-result-object v3

    .line 113
    check-cast v3, [F

    .line 115
    move v15, v2

    .line 116
    move-object v2, v3

    .line 117
    goto :goto_2

    .line 118
    :goto_3
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Landroidx/compose/ui/graphics/o4$a;

    .line 124
    sget-object v3, Landroidx/compose/ui/graphics/g4$a;->a:[I

    .line 126
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 129
    move-result v1

    .line 130
    aget v1, v3, v1

    .line 132
    const/4 v3, 0x3

    .line 133
    packed-switch v1, :pswitch_data_0

    .line 136
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 138
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 141
    throw v0

    .line 142
    :pswitch_0
    move v13, v11

    .line 143
    :goto_4
    :pswitch_1
    move v1, v14

    .line 144
    move v2, v15

    .line 145
    goto :goto_6

    .line 146
    :pswitch_2
    const/4 v1, 0x4

    .line 147
    aget v1, v2, v1

    .line 149
    const/4 v4, 0x5

    .line 150
    aget v4, v2, v4

    .line 152
    move v5, v3

    .line 153
    aget v3, v2, v10

    .line 155
    move-object v6, v2

    .line 156
    move v2, v4

    .line 157
    aget v4, v6, v5

    .line 159
    aget v5, v6, v7

    .line 161
    aget v6, v6, v11

    .line 163
    invoke-interface/range {v0 .. v6}, Landroidx/compose/ui/graphics/d4;->T(FFFFFF)V

    .line 166
    :goto_5
    add-int/lit8 v14, v14, -0x1

    .line 168
    goto :goto_4

    .line 169
    :pswitch_3
    move-object v6, v2

    .line 170
    move v5, v3

    .line 171
    aget v1, v6, v10

    .line 173
    aget v2, v6, v5

    .line 175
    aget v3, v6, v7

    .line 177
    aget v4, v6, v11

    .line 179
    invoke-interface {v0, v1, v2, v3, v4}, Landroidx/compose/ui/graphics/d4;->O(FFFF)V

    .line 182
    goto :goto_5

    .line 183
    :pswitch_4
    move-object v6, v2

    .line 184
    aget v1, v6, v7

    .line 186
    aget v2, v6, v11

    .line 188
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 191
    goto :goto_5

    .line 192
    :pswitch_5
    if-eqz v13, :cond_3

    .line 194
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->close()V

    .line 197
    move v13, v7

    .line 198
    :cond_3
    move v2, v11

    .line 199
    move v1, v14

    .line 200
    :goto_6
    add-int/lit8 v12, v12, -0x1

    .line 202
    goto :goto_1

    .line 203
    :cond_4
    if-eqz v13, :cond_5

    .line 205
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->close()V

    .line 208
    :cond_5
    return-object v0

    .line 133
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_1
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static synthetic f(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;ILjava/lang/Object;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/g4;->e(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 12
    return-object p1
.end method
