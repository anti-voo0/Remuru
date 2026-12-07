.class public Lcom/airbnb/lottie/parser/c;
.super Ljava/lang/Object;
.source "AnimatableTransformParser.java"


# static fields
.field private static final a:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final b:Lcom/airbnb/lottie/parser/moshi/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    const-string v8, "sk"

    .line 3
    const-string v9, "sa"

    .line 5
    const-string v0, "a"

    .line 7
    const-string v1, "p"

    .line 9
    const-string v2, "s"

    .line 11
    const-string v3, "rz"

    .line 13
    const-string v4, "r"

    .line 15
    const-string v5, "o"

    .line 17
    const-string v6, "so"

    .line 19
    const-string v7, "eo"

    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/airbnb/lottie/parser/c;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 31
    const-string v0, "k"

    .line 33
    filled-new-array {v0}, [Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/airbnb/lottie/parser/c;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 43
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Lcom/airbnb/lottie/model/animatable/e;)Z
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/e;->c()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/e;->b()Ljava/util/List;

    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/lottie/value/a;

    .line 20
    iget-object p0, p0, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 22
    check-cast p0, Landroid/graphics/PointF;

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p0, v0, v0}, Landroid/graphics/PointF;->equals(FF)Z

    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return v1

    .line 33
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 34
    return p0
.end method

.method private static b(Lcom/airbnb/lottie/model/animatable/m;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/model/animatable/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    instance-of v0, p0, Lcom/airbnb/lottie/model/animatable/i;

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-interface {p0}, Lcom/airbnb/lottie/model/animatable/m;->c()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-interface {p0}, Lcom/airbnb/lottie/model/animatable/m;->b()Ljava/util/List;

    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/airbnb/lottie/value/a;

    .line 24
    iget-object p0, p0, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 26
    check-cast p0, Landroid/graphics/PointF;

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p0, v0, v0}, Landroid/graphics/PointF;->equals(FF)Z

    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return v1

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method private static c(Lcom/airbnb/lottie/model/animatable/b;)Z
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/b;->c()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/lottie/value/a;

    .line 20
    iget-object p0, p0, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 22
    check-cast p0, Ljava/lang/Float;

    .line 24
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x0

    .line 29
    cmpl-float p0, p0, v0

    .line 31
    if-nez p0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v1

    .line 35
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method private static d(Lcom/airbnb/lottie/model/animatable/g;)Z
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/g;->c()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/g;->b()Ljava/util/List;

    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/lottie/value/a;

    .line 20
    iget-object p0, p0, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 22
    check-cast p0, Lcom/airbnb/lottie/value/k;

    .line 24
    const/high16 v0, 0x3f800000    # 1.0f

    .line 26
    invoke-virtual {p0, v0, v0}, Lcom/airbnb/lottie/value/k;->a(FF)Z

    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return v1

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 35
    return p0
.end method

.method private static e(Lcom/airbnb/lottie/model/animatable/b;)Z
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/b;->c()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/lottie/value/a;

    .line 20
    iget-object p0, p0, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 22
    check-cast p0, Ljava/lang/Float;

    .line 24
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x0

    .line 29
    cmpl-float p0, p0, v0

    .line 31
    if-nez p0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v1

    .line 35
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method private static f(Lcom/airbnb/lottie/model/animatable/b;)Z
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/b;->c()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/lottie/value/a;

    .line 20
    iget-object p0, p0, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 22
    check-cast p0, Ljava/lang/Float;

    .line 24
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x0

    .line 29
    cmpl-float p0, p0, v0

    .line 31
    if-nez p0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v1

    .line 35
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method public static g(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/l;
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 8
    move-result-object v1

    .line 9
    sget-object v3, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 11
    const/4 v8, 0x0

    .line 12
    if-ne v1, v3, :cond_0

    .line 14
    const/4 v1, 0x1

    .line 15
    move v9, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v9, v8

    .line 18
    :goto_0
    if-eqz v9, :cond_1

    .line 20
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    const/4 v11, 0x0

    .line 25
    const/4 v12, 0x0

    .line 26
    const/4 v13, 0x0

    .line 27
    const/4 v14, 0x0

    .line 28
    const/4 v15, 0x0

    .line 29
    const/16 v21, 0x0

    .line 31
    const/16 v22, 0x0

    .line 33
    const/16 v23, 0x0

    .line 35
    :goto_1
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_6

    .line 41
    sget-object v3, Lcom/airbnb/lottie/parser/c;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 43
    invoke-virtual {v0, v3}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 46
    move-result v3

    .line 47
    packed-switch v3, :pswitch_data_0

    .line 50
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 53
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 56
    goto :goto_1

    .line 57
    :pswitch_0
    invoke-static {v0, v2, v8}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 60
    move-result-object v15

    .line 61
    goto :goto_1

    .line 62
    :pswitch_1
    invoke-static {v0, v2, v8}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 65
    move-result-object v14

    .line 66
    goto :goto_1

    .line 67
    :pswitch_2
    invoke-static {v0, v2, v8}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 70
    move-result-object v23

    .line 71
    goto :goto_1

    .line 72
    :pswitch_3
    invoke-static {v0, v2, v8}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 75
    move-result-object v22

    .line 76
    goto :goto_1

    .line 77
    :pswitch_4
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/d;->h(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/d;

    .line 80
    move-result-object v21

    .line 81
    goto :goto_1

    .line 82
    :pswitch_5
    const-string v1, "Lottie doesn\'t support 3D layers."

    .line 84
    invoke-virtual {v2, v1}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 87
    :pswitch_6
    invoke-static {v0, v2, v8}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 90
    move-result-object v16

    .line 91
    invoke-virtual/range {v16 .. v16}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 98
    move-result v1

    .line 99
    const/4 v3, 0x0

    .line 100
    if-eqz v1, :cond_2

    .line 102
    invoke-virtual/range {v16 .. v16}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 105
    move-result-object v1

    .line 106
    move-object v4, v1

    .line 107
    new-instance v1, Lcom/airbnb/lottie/value/a;

    .line 109
    move v5, v3

    .line 110
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 113
    move-result-object v3

    .line 114
    move-object v6, v4

    .line 115
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {v2}, Lcom/airbnb/lottie/k;->f()F

    .line 122
    move-result v5

    .line 123
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 126
    move-result-object v7

    .line 127
    const/4 v5, 0x0

    .line 128
    move-object/from16 v17, v6

    .line 130
    const/4 v6, 0x0

    .line 131
    move-object/from16 v10, v17

    .line 133
    invoke-direct/range {v1 .. v7}, Lcom/airbnb/lottie/value/a;-><init>(Lcom/airbnb/lottie/k;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 136
    invoke-interface {v10, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    goto :goto_2

    .line 140
    :cond_2
    move v5, v3

    .line 141
    invoke-virtual/range {v16 .. v16}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 148
    move-result-object v1

    .line 149
    check-cast v1, Lcom/airbnb/lottie/value/a;

    .line 151
    iget-object v1, v1, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 153
    if-nez v1, :cond_3

    .line 155
    invoke-virtual/range {v16 .. v16}, Lcom/airbnb/lottie/model/animatable/b;->b()Ljava/util/List;

    .line 158
    move-result-object v10

    .line 159
    new-instance v1, Lcom/airbnb/lottie/value/a;

    .line 161
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 164
    move-result-object v3

    .line 165
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 168
    move-result-object v4

    .line 169
    invoke-virtual/range {p1 .. p1}, Lcom/airbnb/lottie/k;->f()F

    .line 172
    move-result v2

    .line 173
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 176
    move-result-object v7

    .line 177
    const/4 v5, 0x0

    .line 178
    const/4 v6, 0x0

    .line 179
    move-object/from16 v2, p1

    .line 181
    invoke-direct/range {v1 .. v7}, Lcom/airbnb/lottie/value/a;-><init>(Lcom/airbnb/lottie/k;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 184
    invoke-interface {v10, v8, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 187
    :cond_3
    :goto_2
    move-object/from16 v2, p1

    .line 189
    move-object/from16 v1, v16

    .line 191
    goto/16 :goto_1

    .line 193
    :pswitch_7
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/d;->j(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/g;

    .line 196
    move-result-object v13

    .line 197
    :goto_3
    move-object/from16 v2, p1

    .line 199
    goto/16 :goto_1

    .line 201
    :pswitch_8
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/a;->b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/m;

    .line 204
    move-result-object v12

    .line 205
    goto :goto_3

    .line 206
    :pswitch_9
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 209
    :goto_4
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 212
    move-result v2

    .line 213
    if-eqz v2, :cond_5

    .line 215
    sget-object v2, Lcom/airbnb/lottie/parser/c;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 217
    invoke-virtual {v0, v2}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_4

    .line 223
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 226
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 229
    goto :goto_4

    .line 230
    :cond_4
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/a;->a(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/e;

    .line 233
    move-result-object v11

    .line 234
    goto :goto_4

    .line 235
    :cond_5
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 238
    goto :goto_3

    .line 239
    :cond_6
    if-eqz v9, :cond_7

    .line 241
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 244
    :cond_7
    invoke-static {v11}, Lcom/airbnb/lottie/parser/c;->a(Lcom/airbnb/lottie/model/animatable/e;)Z

    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_8

    .line 250
    const/16 v17, 0x0

    .line 252
    goto :goto_5

    .line 253
    :cond_8
    move-object/from16 v17, v11

    .line 255
    :goto_5
    invoke-static {v12}, Lcom/airbnb/lottie/parser/c;->b(Lcom/airbnb/lottie/model/animatable/m;)Z

    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_9

    .line 261
    const/4 v12, 0x0

    .line 262
    :cond_9
    invoke-static {v1}, Lcom/airbnb/lottie/parser/c;->c(Lcom/airbnb/lottie/model/animatable/b;)Z

    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_a

    .line 268
    const/16 v20, 0x0

    .line 270
    goto :goto_6

    .line 271
    :cond_a
    move-object/from16 v20, v1

    .line 273
    :goto_6
    invoke-static {v13}, Lcom/airbnb/lottie/parser/c;->d(Lcom/airbnb/lottie/model/animatable/g;)Z

    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_b

    .line 279
    const/16 v19, 0x0

    .line 281
    goto :goto_7

    .line 282
    :cond_b
    move-object/from16 v19, v13

    .line 284
    :goto_7
    invoke-static {v14}, Lcom/airbnb/lottie/parser/c;->f(Lcom/airbnb/lottie/model/animatable/b;)Z

    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_c

    .line 290
    const/16 v24, 0x0

    .line 292
    goto :goto_8

    .line 293
    :cond_c
    move-object/from16 v24, v14

    .line 295
    :goto_8
    invoke-static {v15}, Lcom/airbnb/lottie/parser/c;->e(Lcom/airbnb/lottie/model/animatable/b;)Z

    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_d

    .line 301
    const/16 v25, 0x0

    .line 303
    goto :goto_9

    .line 304
    :cond_d
    move-object/from16 v25, v15

    .line 306
    :goto_9
    new-instance v16, Lcom/airbnb/lottie/model/animatable/l;

    .line 308
    move-object/from16 v18, v12

    .line 310
    invoke-direct/range {v16 .. v25}, Lcom/airbnb/lottie/model/animatable/l;-><init>(Lcom/airbnb/lottie/model/animatable/e;Lcom/airbnb/lottie/model/animatable/m;Lcom/airbnb/lottie/model/animatable/g;Lcom/airbnb/lottie/model/animatable/b;Lcom/airbnb/lottie/model/animatable/d;Lcom/airbnb/lottie/model/animatable/b;Lcom/airbnb/lottie/model/animatable/b;Lcom/airbnb/lottie/model/animatable/b;Lcom/airbnb/lottie/model/animatable/b;)V

    .line 313
    return-object v16

    .line 47
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_5
        :pswitch_6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
