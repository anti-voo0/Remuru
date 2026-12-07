.class public final Lcom/google/zxing/multi/b;
.super Ljava/lang/Object;
.source "GenericMultipleBarcodeReader.java"

# interfaces
.implements Lcom/google/zxing/multi/c;


# static fields
.field private static final b:I = 0x64

.field private static final c:I = 0x4

.field static final d:[Lcom/google/zxing/n;


# instance fields
.field private final a:Lcom/google/zxing/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lcom/google/zxing/n;

    .line 4
    sput-object v0, Lcom/google/zxing/multi/b;->d:[Lcom/google/zxing/n;

    .line 6
    return-void
.end method

.method public constructor <init>(Lcom/google/zxing/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/zxing/multi/b;->a:Lcom/google/zxing/m;

    .line 6
    return-void
.end method

.method private a(Lcom/google/zxing/c;Ljava/util/Map;Ljava/util/List;III)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/c;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;",
            "Ljava/util/List<",
            "Lcom/google/zxing/n;",
            ">;III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v5, p4

    .line 5
    move/from16 v6, p5

    .line 7
    move/from16 v8, p6

    .line 9
    const/4 v1, 0x4

    .line 10
    if-le v8, v1, :cond_0

    .line 12
    goto/16 :goto_3

    .line 14
    :cond_0
    move-object/from16 v1, p0

    .line 16
    :try_start_0
    iget-object v2, v1, Lcom/google/zxing/multi/b;->a:Lcom/google/zxing/m;

    .line 18
    move-object/from16 v3, p2

    .line 20
    invoke-interface {v2, v0, v3}, Lcom/google/zxing/m;->a(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;

    .line 23
    move-result-object v2
    :try_end_0
    .catch Lcom/google/zxing/ReaderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object v4

    .line 28
    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v7

    .line 32
    if-eqz v7, :cond_2

    .line 34
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v7

    .line 38
    check-cast v7, Lcom/google/zxing/n;

    .line 40
    invoke-virtual {v7}, Lcom/google/zxing/n;->g()Ljava/lang/String;

    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {v2}, Lcom/google/zxing/n;->g()Ljava/lang/String;

    .line 47
    move-result-object v9

    .line 48
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v7

    .line 52
    if-eqz v7, :cond_1

    .line 54
    move-object/from16 v7, p3

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-static {v2, v5, v6}, Lcom/google/zxing/multi/b;->c(Lcom/google/zxing/n;II)Lcom/google/zxing/n;

    .line 60
    move-result-object v4

    .line 61
    move-object/from16 v7, p3

    .line 63
    invoke-interface {v7, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    :goto_0
    invoke-virtual {v2}, Lcom/google/zxing/n;->f()[Lcom/google/zxing/p;

    .line 69
    move-result-object v2

    .line 70
    if-eqz v2, :cond_c

    .line 72
    array-length v4, v2

    .line 73
    if-nez v4, :cond_3

    .line 75
    goto/16 :goto_3

    .line 77
    :cond_3
    invoke-virtual {v0}, Lcom/google/zxing/c;->e()I

    .line 80
    move-result v9

    .line 81
    invoke-virtual {v0}, Lcom/google/zxing/c;->d()I

    .line 84
    move-result v10

    .line 85
    int-to-float v4, v9

    .line 86
    int-to-float v11, v10

    .line 87
    array-length v12, v2

    .line 88
    const/4 v13, 0x0

    .line 89
    move v15, v13

    .line 90
    const/4 v14, 0x0

    .line 91
    :goto_1
    if-ge v14, v12, :cond_8

    .line 93
    aget-object v16, v2, v14

    .line 95
    if-eqz v16, :cond_7

    .line 97
    invoke-virtual/range {v16 .. v16}, Lcom/google/zxing/p;->c()F

    .line 100
    move-result v17

    .line 101
    invoke-virtual/range {v16 .. v16}, Lcom/google/zxing/p;->d()F

    .line 104
    move-result v16

    .line 105
    cmpg-float v18, v17, v4

    .line 107
    if-gez v18, :cond_4

    .line 109
    move/from16 v4, v17

    .line 111
    :cond_4
    cmpg-float v18, v16, v11

    .line 113
    if-gez v18, :cond_5

    .line 115
    move/from16 v11, v16

    .line 117
    :cond_5
    cmpl-float v18, v17, v13

    .line 119
    if-lez v18, :cond_6

    .line 121
    move/from16 v13, v17

    .line 123
    :cond_6
    cmpl-float v17, v16, v15

    .line 125
    if-lez v17, :cond_7

    .line 127
    move/from16 v15, v16

    .line 129
    :cond_7
    add-int/lit8 v14, v14, 0x1

    .line 131
    goto :goto_1

    .line 132
    :cond_8
    const/high16 v12, 0x42c80000    # 100.0f

    .line 134
    cmpl-float v2, v4, v12

    .line 136
    if-lez v2, :cond_9

    .line 138
    float-to-int v2, v4

    .line 139
    const/4 v14, 0x0

    .line 140
    invoke-virtual {v0, v14, v14, v2, v10}, Lcom/google/zxing/c;->a(IIII)Lcom/google/zxing/c;

    .line 143
    move-result-object v2

    .line 144
    add-int/lit8 v7, v8, 0x1

    .line 146
    move-object/from16 v4, p3

    .line 148
    invoke-direct/range {v1 .. v7}, Lcom/google/zxing/multi/b;->a(Lcom/google/zxing/c;Ljava/util/Map;Ljava/util/List;III)V

    .line 151
    goto :goto_2

    .line 152
    :cond_9
    const/4 v14, 0x0

    .line 153
    :goto_2
    cmpl-float v1, v11, v12

    .line 155
    if-lez v1, :cond_a

    .line 157
    float-to-int v1, v11

    .line 158
    invoke-virtual {v0, v14, v14, v9, v1}, Lcom/google/zxing/c;->a(IIII)Lcom/google/zxing/c;

    .line 161
    move-result-object v2

    .line 162
    add-int/lit8 v7, v8, 0x1

    .line 164
    move-object/from16 v1, p0

    .line 166
    move-object/from16 v3, p2

    .line 168
    move-object/from16 v4, p3

    .line 170
    move/from16 v5, p4

    .line 172
    move/from16 v6, p5

    .line 174
    invoke-direct/range {v1 .. v7}, Lcom/google/zxing/multi/b;->a(Lcom/google/zxing/c;Ljava/util/Map;Ljava/util/List;III)V

    .line 177
    :cond_a
    add-int/lit8 v1, v9, -0x64

    .line 179
    int-to-float v1, v1

    .line 180
    cmpg-float v1, v13, v1

    .line 182
    if-gez v1, :cond_b

    .line 184
    float-to-int v1, v13

    .line 185
    sub-int v2, v9, v1

    .line 187
    const/4 v14, 0x0

    .line 188
    invoke-virtual {v0, v1, v14, v2, v10}, Lcom/google/zxing/c;->a(IIII)Lcom/google/zxing/c;

    .line 191
    move-result-object v2

    .line 192
    add-int v5, p4, v1

    .line 194
    add-int/lit8 v7, v8, 0x1

    .line 196
    move-object/from16 v1, p0

    .line 198
    move-object/from16 v3, p2

    .line 200
    move-object/from16 v4, p3

    .line 202
    move/from16 v6, p5

    .line 204
    invoke-direct/range {v1 .. v7}, Lcom/google/zxing/multi/b;->a(Lcom/google/zxing/c;Ljava/util/Map;Ljava/util/List;III)V

    .line 207
    :cond_b
    add-int/lit8 v1, v10, -0x64

    .line 209
    int-to-float v1, v1

    .line 210
    cmpg-float v1, v15, v1

    .line 212
    if-gez v1, :cond_c

    .line 214
    float-to-int v1, v15

    .line 215
    sub-int/2addr v10, v1

    .line 216
    const/4 v14, 0x0

    .line 217
    invoke-virtual {v0, v14, v1, v9, v10}, Lcom/google/zxing/c;->a(IIII)Lcom/google/zxing/c;

    .line 220
    move-result-object v0

    .line 221
    add-int v5, p5, v1

    .line 223
    add-int/lit8 v6, v8, 0x1

    .line 225
    move-object/from16 v2, p2

    .line 227
    move-object/from16 v3, p3

    .line 229
    move/from16 v4, p4

    .line 231
    move-object v1, v0

    .line 232
    move-object/from16 v0, p0

    .line 234
    invoke-direct/range {v0 .. v6}, Lcom/google/zxing/multi/b;->a(Lcom/google/zxing/c;Ljava/util/Map;Ljava/util/List;III)V

    .line 237
    :catch_0
    :cond_c
    :goto_3
    return-void
.end method

.method private static c(Lcom/google/zxing/n;II)Lcom/google/zxing/n;
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/n;->f()[Lcom/google/zxing/p;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    array-length v1, v0

    .line 9
    new-array v6, v1, [Lcom/google/zxing/p;

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    array-length v2, v0

    .line 13
    if-ge v1, v2, :cond_2

    .line 15
    aget-object v2, v0, v1

    .line 17
    if-eqz v2, :cond_1

    .line 19
    new-instance v3, Lcom/google/zxing/p;

    .line 21
    invoke-virtual {v2}, Lcom/google/zxing/p;->c()F

    .line 24
    move-result v4

    .line 25
    int-to-float v5, p1

    .line 26
    add-float/2addr v4, v5

    .line 27
    invoke-virtual {v2}, Lcom/google/zxing/p;->d()F

    .line 30
    move-result v2

    .line 31
    int-to-float v5, p2

    .line 32
    add-float/2addr v2, v5

    .line 33
    invoke-direct {v3, v4, v2}, Lcom/google/zxing/p;-><init>(FF)V

    .line 36
    aput-object v3, v6, v1

    .line 38
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    new-instance v2, Lcom/google/zxing/n;

    .line 43
    invoke-virtual {p0}, Lcom/google/zxing/n;->g()Ljava/lang/String;

    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {p0}, Lcom/google/zxing/n;->d()[B

    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {p0}, Lcom/google/zxing/n;->c()I

    .line 54
    move-result v5

    .line 55
    invoke-virtual {p0}, Lcom/google/zxing/n;->b()Lcom/google/zxing/a;

    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {p0}, Lcom/google/zxing/n;->h()J

    .line 62
    move-result-wide v8

    .line 63
    invoke-direct/range {v2 .. v9}, Lcom/google/zxing/n;-><init>(Ljava/lang/String;[BI[Lcom/google/zxing/p;Lcom/google/zxing/a;J)V

    .line 66
    invoke-virtual {p0}, Lcom/google/zxing/n;->e()Ljava/util/Map;

    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v2, p0}, Lcom/google/zxing/n;->i(Ljava/util/Map;)V

    .line 73
    return-object v2
.end method


# virtual methods
.method public b(Lcom/google/zxing/c;)[Lcom/google/zxing/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/zxing/multi/b;->d(Lcom/google/zxing/c;Ljava/util/Map;)[Lcom/google/zxing/n;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public d(Lcom/google/zxing/c;Ljava/util/Map;)[Lcom/google/zxing/n;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/c;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;)[",
            "Lcom/google/zxing/n;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v3, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lcom/google/zxing/multi/b;->a(Lcom/google/zxing/c;Ljava/util/Map;Ljava/util/List;III)V

    .line 15
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 21
    sget-object p1, Lcom/google/zxing/multi/b;->d:[Lcom/google/zxing/n;

    .line 23
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, [Lcom/google/zxing/n;

    .line 29
    return-object p1

    .line 30
    :cond_0
    invoke-static {}, Lcom/google/zxing/NotFoundException;->a()Lcom/google/zxing/NotFoundException;

    .line 33
    move-result-object p1

    .line 34
    throw p1
.end method
