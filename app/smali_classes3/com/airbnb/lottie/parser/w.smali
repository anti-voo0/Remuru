.class public Lcom/airbnb/lottie/parser/w;
.super Ljava/lang/Object;
.source "LottieCompositionMoshiParser.java"


# static fields
.field private static final a:Lcom/airbnb/lottie/parser/moshi/c$a;

.field static b:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final c:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final d:Lcom/airbnb/lottie/parser/moshi/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    .line 1
    const-string v9, "chars"

    .line 3
    const-string v10, "markers"

    .line 5
    const-string v0, "w"

    .line 7
    const-string v1, "h"

    .line 9
    const-string v2, "ip"

    .line 11
    const-string v3, "op"

    .line 13
    const-string v4, "fr"

    .line 15
    const-string v5, "v"

    .line 17
    const-string v6, "layers"

    .line 19
    const-string v7, "assets"

    .line 21
    const-string v8, "fonts"

    .line 23
    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/airbnb/lottie/parser/w;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 33
    const-string v5, "p"

    .line 35
    const-string v6, "u"

    .line 37
    const-string v1, "id"

    .line 39
    const-string v2, "layers"

    .line 41
    const-string v3, "w"

    .line 43
    const-string v4, "h"

    .line 45
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lcom/airbnb/lottie/parser/w;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 55
    const-string v0, "list"

    .line 57
    filled-new-array {v0}, [Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/airbnb/lottie/parser/w;->c:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 67
    const-string v0, "tm"

    .line 69
    const-string v1, "dr"

    .line 71
    const-string v2, "cm"

    .line 73
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 76
    move-result-object v0

    .line 77
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/airbnb/lottie/parser/w;->d:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 83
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

.method public static a(Lcom/airbnb/lottie/parser/moshi/c;)Lcom/airbnb/lottie/k;
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static {}, Lcom/airbnb/lottie/utils/j;->e()F

    .line 6
    move-result v1

    .line 7
    new-instance v8, Landroidx/collection/i1;

    .line 9
    invoke-direct {v8}, Landroidx/collection/i1;-><init>()V

    .line 12
    new-instance v7, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 17
    new-instance v9, Ljava/util/HashMap;

    .line 19
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 22
    new-instance v10, Ljava/util/HashMap;

    .line 24
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 27
    new-instance v12, Ljava/util/HashMap;

    .line 29
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 32
    new-instance v13, Ljava/util/ArrayList;

    .line 34
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 37
    new-instance v11, Landroidx/collection/q3;

    .line 39
    invoke-direct {v11}, Landroidx/collection/q3;-><init>()V

    .line 42
    new-instance v2, Lcom/airbnb/lottie/k;

    .line 44
    invoke-direct {v2}, Lcom/airbnb/lottie/k;-><init>()V

    .line 47
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 50
    const/4 v3, 0x0

    .line 51
    move v5, v3

    .line 52
    move v6, v5

    .line 53
    const/4 v14, 0x0

    .line 54
    const/4 v15, 0x0

    .line 55
    :goto_0
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 58
    move-result v16

    .line 59
    if-eqz v16, :cond_1

    .line 61
    const/16 v16, 0x0

    .line 63
    sget-object v4, Lcom/airbnb/lottie/parser/w;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 65
    invoke-virtual {v0, v4}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 68
    move-result v4

    .line 69
    packed-switch v4, :pswitch_data_0

    .line 72
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 75
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 78
    goto :goto_1

    .line 79
    :pswitch_0
    invoke-static {v0, v13}, Lcom/airbnb/lottie/parser/w;->f(Lcom/airbnb/lottie/parser/moshi/c;Ljava/util/List;)V

    .line 82
    goto :goto_1

    .line 83
    :pswitch_1
    invoke-static {v0, v2, v11}, Lcom/airbnb/lottie/parser/w;->c(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Landroidx/collection/q3;)V

    .line 86
    goto :goto_1

    .line 87
    :pswitch_2
    invoke-static {v0, v12}, Lcom/airbnb/lottie/parser/w;->d(Lcom/airbnb/lottie/parser/moshi/c;Ljava/util/Map;)V

    .line 90
    goto :goto_1

    .line 91
    :pswitch_3
    invoke-static {v0, v2, v9, v10}, Lcom/airbnb/lottie/parser/w;->b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Ljava/util/Map;Ljava/util/Map;)V

    .line 94
    goto :goto_1

    .line 95
    :pswitch_4
    invoke-static {v0, v2, v7, v8}, Lcom/airbnb/lottie/parser/w;->e(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Ljava/util/List;Landroidx/collection/i1;)V

    .line 98
    goto :goto_1

    .line 99
    :pswitch_5
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 102
    move-result-object v4

    .line 103
    const-string v0, "\\."

    .line 105
    invoke-virtual {v4, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 108
    move-result-object v0

    .line 109
    aget-object v4, v0, v16

    .line 111
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 114
    move-result v17

    .line 115
    const/4 v4, 0x1

    .line 116
    aget-object v4, v0, v4

    .line 118
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 121
    move-result v18

    .line 122
    const/4 v4, 0x2

    .line 123
    aget-object v0, v0, v4

    .line 125
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 128
    move-result v19

    .line 129
    const/16 v22, 0x0

    .line 131
    const/16 v20, 0x4

    .line 133
    const/16 v21, 0x4

    .line 135
    invoke-static/range {v17 .. v22}, Lcom/airbnb/lottie/utils/j;->j(IIIIII)Z

    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_0

    .line 141
    const-string v0, "Lottie only supports bodymovin >= 4.4.0"

    .line 143
    invoke-virtual {v2, v0}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 146
    :cond_0
    :goto_1
    move-object/from16 v0, p0

    .line 148
    goto :goto_0

    .line 149
    :pswitch_6
    move v4, v1

    .line 150
    invoke-virtual/range {p0 .. p0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 153
    move-result-wide v0

    .line 154
    double-to-float v6, v0

    .line 155
    :goto_2
    move-object/from16 v0, p0

    .line 157
    move v1, v4

    .line 158
    goto :goto_0

    .line 159
    :pswitch_7
    move v4, v1

    .line 160
    invoke-virtual/range {p0 .. p0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 163
    move-result-wide v0

    .line 164
    double-to-float v0, v0

    .line 165
    const v1, 0x3c23d70a    # 0.01f

    .line 168
    sub-float v5, v0, v1

    .line 170
    goto :goto_2

    .line 171
    :pswitch_8
    move v4, v1

    .line 172
    invoke-virtual/range {p0 .. p0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 175
    move-result-wide v0

    .line 176
    double-to-float v3, v0

    .line 177
    goto :goto_2

    .line 178
    :pswitch_9
    move v4, v1

    .line 179
    invoke-virtual/range {p0 .. p0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 182
    move-result v15

    .line 183
    goto :goto_1

    .line 184
    :pswitch_a
    move v4, v1

    .line 185
    invoke-virtual/range {p0 .. p0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 188
    move-result v14

    .line 189
    goto :goto_1

    .line 190
    :cond_1
    move v4, v1

    .line 191
    const/16 v16, 0x0

    .line 193
    int-to-float v0, v14

    .line 194
    mul-float/2addr v0, v4

    .line 195
    float-to-int v0, v0

    .line 196
    int-to-float v1, v15

    .line 197
    mul-float/2addr v1, v4

    .line 198
    float-to-int v1, v1

    .line 199
    move v4, v3

    .line 200
    new-instance v3, Landroid/graphics/Rect;

    .line 202
    move/from16 v14, v16

    .line 204
    invoke-direct {v3, v14, v14, v0, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 207
    invoke-virtual/range {v2 .. v13}, Lcom/airbnb/lottie/k;->w(Landroid/graphics/Rect;FFFLjava/util/List;Landroidx/collection/i1;Ljava/util/Map;Ljava/util/Map;Landroidx/collection/q3;Ljava/util/Map;Ljava/util/List;)V

    .line 210
    return-object v2

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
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

.method private static b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Ljava/util/Map;Ljava/util/Map;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/parser/moshi/c;",
            "Lcom/airbnb/lottie/k;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/airbnb/lottie/model/layer/e;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/airbnb/lottie/x0;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_9

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    new-instance v1, Landroidx/collection/i1;

    .line 17
    invoke-direct {v1}, Landroidx/collection/i1;-><init>()V

    .line 20
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    move v5, v2

    .line 26
    move v6, v5

    .line 27
    move-object v7, v3

    .line 28
    move-object v8, v7

    .line 29
    move-object v9, v8

    .line 30
    :goto_1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_7

    .line 36
    sget-object v2, Lcom/airbnb/lottie/parser/w;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 38
    invoke-virtual {p0, v2}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_6

    .line 44
    const/4 v3, 0x1

    .line 45
    if-eq v2, v3, :cond_4

    .line 47
    const/4 v3, 0x2

    .line 48
    if-eq v2, v3, :cond_3

    .line 50
    const/4 v3, 0x3

    .line 51
    if-eq v2, v3, :cond_2

    .line 53
    const/4 v3, 0x4

    .line 54
    if-eq v2, v3, :cond_1

    .line 56
    const/4 v3, 0x5

    .line 57
    if-eq v2, v3, :cond_0

    .line 59
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 62
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 69
    move-result-object v9

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 74
    move-result-object v8

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 79
    move-result v6

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 84
    move-result v5

    .line 85
    goto :goto_1

    .line 86
    :cond_4
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 89
    :goto_2
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_5

    .line 95
    invoke-static {p0, p1}, Lcom/airbnb/lottie/parser/v;->b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/layer/e;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2}, Lcom/airbnb/lottie/model/layer/e;->d()J

    .line 102
    move-result-wide v3

    .line 103
    invoke-virtual {v1, v3, v4, v2}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 106
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    goto :goto_2

    .line 110
    :cond_5
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 113
    goto :goto_1

    .line 114
    :cond_6
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 117
    move-result-object v7

    .line 118
    goto :goto_1

    .line 119
    :cond_7
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 122
    if-eqz v8, :cond_8

    .line 124
    new-instance v4, Lcom/airbnb/lottie/x0;

    .line 126
    invoke-direct/range {v4 .. v9}, Lcom/airbnb/lottie/x0;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    invoke-virtual {v4}, Lcom/airbnb/lottie/x0;->e()Ljava/lang/String;

    .line 132
    move-result-object v0

    .line 133
    invoke-interface {p3, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    goto/16 :goto_0

    .line 138
    :cond_8
    invoke-interface {p2, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    goto/16 :goto_0

    .line 143
    :cond_9
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 146
    return-void
.end method

.method private static c(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Landroidx/collection/q3;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/parser/moshi/c;",
            "Lcom/airbnb/lottie/k;",
            "Landroidx/collection/q3<",
            "Lcom/airbnb/lottie/model/d;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-static {p0, p1}, Lcom/airbnb/lottie/parser/m;->a(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/d;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/airbnb/lottie/model/d;->hashCode()I

    .line 17
    move-result v1

    .line 18
    invoke-virtual {p2, v1, v0}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 25
    return-void
.end method

.method private static d(Lcom/airbnb/lottie/parser/moshi/c;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/parser/moshi/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/airbnb/lottie/model/c;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    sget-object v0, Lcom/airbnb/lottie/parser/w;->c:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 12
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 21
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 28
    :goto_1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    invoke-static {p0}, Lcom/airbnb/lottie/parser/n;->a(Lcom/airbnb/lottie/parser/moshi/c;)Lcom/airbnb/lottie/model/c;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/airbnb/lottie/model/c;->c()Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 53
    return-void
.end method

.method private static e(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Ljava/util/List;Landroidx/collection/i1;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/parser/moshi/c;",
            "Lcom/airbnb/lottie/k;",
            "Ljava/util/List<",
            "Lcom/airbnb/lottie/model/layer/e;",
            ">;",
            "Landroidx/collection/i1<",
            "Lcom/airbnb/lottie/model/layer/e;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 4
    const/4 v0, 0x0

    .line 5
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_2

    .line 11
    invoke-static {p0, p1}, Lcom/airbnb/lottie/parser/v;->b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/layer/e;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/airbnb/lottie/model/layer/e;->f()Lcom/airbnb/lottie/model/layer/e$a;

    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lcom/airbnb/lottie/model/layer/e$a;->IMAGE:Lcom/airbnb/lottie/model/layer/e$a;

    .line 21
    if-ne v2, v3, :cond_1

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 25
    :cond_1
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    invoke-virtual {v1}, Lcom/airbnb/lottie/model/layer/e;->d()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {p3, v2, v3, v1}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 35
    const/4 v1, 0x4

    .line 36
    if-le v0, v1, :cond_0

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    const-string v2, "You have "

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    const-string v2, " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers."

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Lcom/airbnb/lottie/utils/d;->e(Ljava/lang/String;)V

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 64
    return-void
.end method

.method private static f(Lcom/airbnb/lottie/parser/moshi/c;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/parser/moshi/c;",
            "Ljava/util/List<",
            "Lcom/airbnb/lottie/model/h;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_4

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    move-object v2, v1

    .line 16
    move v1, v0

    .line 17
    :goto_1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_3

    .line 23
    sget-object v3, Lcom/airbnb/lottie/parser/w;->d:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 25
    invoke-virtual {p0, v3}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 31
    const/4 v4, 0x1

    .line 32
    if-eq v3, v4, :cond_1

    .line 34
    const/4 v4, 0x2

    .line 35
    if-eq v3, v4, :cond_0

    .line 37
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 40
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 47
    move-result-wide v3

    .line 48
    double-to-float v1, v3

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 53
    move-result-wide v3

    .line 54
    double-to-float v0, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 59
    move-result-object v2

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 64
    new-instance v3, Lcom/airbnb/lottie/model/h;

    .line 66
    invoke-direct {v3, v2, v0, v1}, Lcom/airbnb/lottie/model/h;-><init>(Ljava/lang/String;FF)V

    .line 69
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 76
    return-void
.end method
