.class final Landroidx/compose/material3/t70$a;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70;->M(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n230#2,3:2145\n34#2,6:2148\n233#2:2154\n150#2,3:2155\n34#2,6:2158\n153#2:2164\n117#2,2:2165\n34#2,6:2167\n119#2:2173\n117#2,2:2174\n34#2,6:2176\n119#2:2182\n70#2,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n*L\n1985#1:2145,3\n1985#1:2148,6\n1985#1:2154\n1988#1:2155,3\n1988#1:2158,6\n1988#1:2164\n1989#1:2165,2\n1989#1:2167,6\n1989#1:2173\n1990#1:2174,2\n1990#1:2176,6\n1990#1:2182\n1998#1:2183,6\n*E\n"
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n230#2,3:2145\n34#2,6:2148\n233#2:2154\n150#2,3:2155\n34#2,6:2158\n153#2:2164\n117#2,2:2165\n34#2,6:2167\n119#2:2173\n117#2,2:2174\n34#2,6:2176\n119#2:2182\n70#2,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n*L\n1985#1:2145,3\n1985#1:2148,6\n1985#1:2154\n1988#1:2155,3\n1988#1:2158,6\n1988#1:2164\n1989#1:2165,2\n1989#1:2167,6\n1989#1:2173\n1990#1:2174,2\n1990#1:2176,6\n1990#1:2182\n1998#1:2183,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:F


# direct methods
.method constructor <init>(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/t70$a;->a:F

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;Ljava/util/List;Landroidx/compose/ui/layout/t2;JFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/t70$a;->g(Landroidx/compose/ui/layout/t2;Ljava/util/List;Landroidx/compose/ui/layout/t2;JFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;Ljava/util/List;Landroidx/compose/ui/layout/t2;JFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 v7, 0x4

    .line 8
    const/4 v8, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    move-object/from16 v3, p0

    .line 14
    move-object/from16 v2, p7

    .line 16
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 19
    :cond_0
    move-object v2, v0

    .line 20
    check-cast v2, Ljava/util/Collection;

    .line 22
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    const/4 v4, 0x2

    .line 28
    if-ge v3, v2, :cond_1

    .line 30
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    move-object v10, v5

    .line 35
    check-cast v10, Landroidx/compose/ui/layout/t2;

    .line 37
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 40
    move-result v5

    .line 41
    div-int/2addr v5, v4

    .line 42
    invoke-virtual {v10}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 45
    move-result v6

    .line 46
    div-int/2addr v6, v4

    .line 47
    sub-int/2addr v5, v6

    .line 48
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 51
    move-result v6

    .line 52
    div-int/2addr v6, v4

    .line 53
    invoke-virtual {v10}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 56
    move-result v7

    .line 57
    div-int/2addr v7, v4

    .line 58
    sub-int/2addr v6, v7

    .line 59
    move/from16 v7, p5

    .line 61
    float-to-double v8, v7

    .line 62
    int-to-float v4, v3

    .line 63
    mul-float v4, v4, p6

    .line 65
    float-to-double v11, v4

    .line 66
    const-wide v13, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 71
    sub-double/2addr v11, v13

    .line 72
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 75
    move-result-wide v13

    .line 76
    mul-double/2addr v13, v8

    .line 77
    int-to-double v4, v5

    .line 78
    add-double/2addr v13, v4

    .line 79
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 82
    move-result-wide v4

    .line 83
    mul-double/2addr v4, v8

    .line 84
    int-to-double v8, v6

    .line 85
    add-double/2addr v4, v8

    .line 86
    invoke-static {v13, v14}, Lkotlin/math/MathKt;->K0(D)I

    .line 89
    move-result v11

    .line 90
    invoke-static {v4, v5}, Lkotlin/math/MathKt;->K0(D)I

    .line 93
    move-result v12

    .line 94
    const/4 v14, 0x4

    .line 95
    const/4 v15, 0x0

    .line 96
    const/4 v13, 0x0

    .line 97
    move-object/from16 v9, p7

    .line 99
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 102
    add-int/lit8 v3, v3, 0x1

    .line 104
    goto :goto_0

    .line 105
    :cond_1
    if-eqz v1, :cond_2

    .line 107
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 110
    move-result v0

    .line 111
    invoke-static {v1, v0, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 114
    move-result v2

    .line 115
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 118
    move-result v0

    .line 119
    invoke-static {v1, v0, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 122
    move-result v3

    .line 123
    const/4 v5, 0x4

    .line 124
    const/4 v6, 0x0

    .line 125
    const/4 v4, 0x0

    .line 126
    move-object/from16 v0, p7

    .line 128
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 131
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    return-object v0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    move-object/from16 v2, p0

    .line 10
    iget v3, v2, Landroidx/compose/material3/t70$a;->a:F

    .line 12
    mul-float v10, v1, v3

    .line 14
    const/4 v15, 0x0

    .line 15
    const/16 v16, 0x0

    .line 17
    const/4 v13, 0x0

    .line 18
    const/4 v14, 0x0

    .line 19
    const/16 v17, 0xa

    .line 21
    const/16 v18, 0x0

    .line 23
    move-wide/from16 v11, p3

    .line 25
    invoke-static/range {v11 .. v18}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 28
    move-result-wide v4

    .line 29
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 34
    move-result v3

    .line 35
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    move-object v9, v0

    .line 39
    check-cast v9, Ljava/util/Collection;

    .line 41
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 44
    move-result v3

    .line 45
    const/4 v11, 0x0

    .line 46
    move v6, v11

    .line 47
    :goto_0
    if-ge v6, v3, :cond_1

    .line 49
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v7

    .line 53
    move-object v8, v7

    .line 54
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 56
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 59
    move-result-object v12

    .line 60
    sget-object v13, Landroidx/compose/material3/ej;->Selector:Landroidx/compose/material3/ej;

    .line 62
    if-eq v12, v13, :cond_0

    .line 64
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 67
    move-result-object v8

    .line 68
    sget-object v12, Landroidx/compose/material3/ej;->InnerCircle:Landroidx/compose/material3/ej;

    .line 70
    if-eq v8, v12, :cond_0

    .line 72
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    new-instance v6, Ljava/util/ArrayList;

    .line 80
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 83
    move-result v3

    .line 84
    invoke-direct {v6, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 87
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 90
    move-result v12

    .line 91
    move v7, v11

    .line 92
    :goto_1
    if-ge v7, v12, :cond_2

    .line 94
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Landroidx/compose/ui/layout/e1;

    .line 100
    const/4 v8, 0x1

    .line 101
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 104
    move-result v7

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 109
    move-result v1

    .line 110
    move v3, v11

    .line 111
    :goto_2
    const/4 v7, 0x0

    .line 112
    if-ge v3, v1, :cond_4

    .line 114
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    move-result-object v8

    .line 118
    move-object v12, v8

    .line 119
    check-cast v12, Landroidx/compose/ui/layout/e1;

    .line 121
    invoke-static {v12}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 124
    move-result-object v12

    .line 125
    sget-object v13, Landroidx/compose/material3/ej;->Selector:Landroidx/compose/material3/ej;

    .line 127
    if-ne v12, v13, :cond_3

    .line 129
    goto :goto_3

    .line 130
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    move-object v8, v7

    .line 134
    :goto_3
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 136
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 139
    move-result v1

    .line 140
    :goto_4
    if-ge v11, v1, :cond_6

    .line 142
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    move-result-object v3

    .line 146
    move-object v9, v3

    .line 147
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 149
    invoke-static {v9}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 152
    move-result-object v9

    .line 153
    sget-object v12, Landroidx/compose/material3/ej;->InnerCircle:Landroidx/compose/material3/ej;

    .line 155
    if-ne v9, v12, :cond_5

    .line 157
    goto :goto_5

    .line 158
    :cond_5
    add-int/lit8 v11, v11, 0x1

    .line 160
    goto :goto_4

    .line 161
    :cond_6
    move-object v3, v7

    .line 162
    :goto_5
    check-cast v3, Landroidx/compose/ui/layout/e1;

    .line 164
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 167
    move-result v0

    .line 168
    int-to-float v0, v0

    .line 169
    const v1, 0x40c90fdb

    .line 172
    div-float v11, v1, v0

    .line 174
    if-eqz v8, :cond_7

    .line 176
    invoke-interface {v8, v4, v5}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 179
    move-result-object v0

    .line 180
    goto :goto_6

    .line 181
    :cond_7
    move-object v0, v7

    .line 182
    :goto_6
    if-eqz v3, :cond_8

    .line 184
    invoke-interface {v3, v4, v5}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 187
    move-result-object v7

    .line 188
    :cond_8
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 191
    move-result v13

    .line 192
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 195
    move-result v14

    .line 196
    new-instance v16, Landroidx/compose/material3/s70;

    .line 198
    move-wide/from16 v8, p3

    .line 200
    move-object v5, v0

    .line 201
    move-object/from16 v4, v16

    .line 203
    invoke-direct/range {v4 .. v11}, Landroidx/compose/material3/s70;-><init>(Landroidx/compose/ui/layout/t2;Ljava/util/List;Landroidx/compose/ui/layout/t2;JFF)V

    .line 206
    const/16 v18, 0x0

    .line 208
    const/4 v15, 0x0

    .line 209
    const/16 v17, 0x4

    .line 211
    move-object/from16 v12, p1

    .line 213
    invoke-static/range {v12 .. v18}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 216
    move-result-object v0

    .line 217
    return-object v0
.end method
