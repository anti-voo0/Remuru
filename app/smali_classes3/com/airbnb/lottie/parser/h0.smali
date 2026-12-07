.class public Lcom/airbnb/lottie/parser/h0;
.super Ljava/lang/Object;
.source "ShapeDataParser.java"

# interfaces
.implements Lcom/airbnb/lottie/parser/n0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/lottie/parser/n0<",
        "Lcom/airbnb/lottie/model/content/n;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/airbnb/lottie/parser/h0;

.field private static final b:Lcom/airbnb/lottie/parser/moshi/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/airbnb/lottie/parser/h0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/airbnb/lottie/parser/h0;->a:Lcom/airbnb/lottie/parser/h0;

    .line 8
    const-string v0, "i"

    .line 10
    const-string v1, "o"

    .line 12
    const-string v2, "c"

    .line 14
    const-string v3, "v"

    .line 16
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/airbnb/lottie/parser/h0;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 26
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


# virtual methods
.method public bridge synthetic a(Lcom/airbnb/lottie/parser/moshi/c;F)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/parser/h0;->b(Lcom/airbnb/lottie/parser/moshi/c;F)Lcom/airbnb/lottie/model/content/n;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lcom/airbnb/lottie/parser/moshi/c;F)Lcom/airbnb/lottie/model/content/n;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    move-object v2, v0

    .line 18
    move-object v3, v2

    .line 19
    move v4, v1

    .line 20
    :goto_0
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 23
    move-result v5

    .line 24
    const/4 v6, 0x1

    .line 25
    if-eqz v5, :cond_5

    .line 27
    sget-object v5, Lcom/airbnb/lottie/parser/h0;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 29
    invoke-virtual {p1, v5}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_4

    .line 35
    if-eq v5, v6, :cond_3

    .line 37
    const/4 v6, 0x2

    .line 38
    if-eq v5, v6, :cond_2

    .line 40
    const/4 v6, 0x3

    .line 41
    if-eq v5, v6, :cond_1

    .line 43
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 46
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-static {p1, p2}, Lcom/airbnb/lottie/parser/s;->f(Lcom/airbnb/lottie/parser/moshi/c;F)Ljava/util/List;

    .line 53
    move-result-object v3

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-static {p1, p2}, Lcom/airbnb/lottie/parser/s;->f(Lcom/airbnb/lottie/parser/moshi/c;F)Ljava/util/List;

    .line 58
    move-result-object v2

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-static {p1, p2}, Lcom/airbnb/lottie/parser/s;->f(Lcom/airbnb/lottie/parser/moshi/c;F)Ljava/util/List;

    .line 63
    move-result-object v0

    .line 64
    goto :goto_0

    .line 65
    :cond_4
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->g()Z

    .line 68
    move-result v4

    .line 69
    goto :goto_0

    .line 70
    :cond_5
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 73
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 76
    move-result-object p2

    .line 77
    sget-object v5, Lcom/airbnb/lottie/parser/moshi/c$b;->END_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 79
    if-ne p2, v5, :cond_6

    .line 81
    invoke-virtual {p1}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 84
    :cond_6
    if-eqz v0, :cond_a

    .line 86
    if-eqz v2, :cond_a

    .line 88
    if-eqz v3, :cond_a

    .line 90
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_7

    .line 96
    new-instance p1, Lcom/airbnb/lottie/model/content/n;

    .line 98
    new-instance p2, Landroid/graphics/PointF;

    .line 100
    invoke-direct {p2}, Landroid/graphics/PointF;-><init>()V

    .line 103
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 105
    invoke-direct {p1, p2, v1, v0}, Lcom/airbnb/lottie/model/content/n;-><init>(Landroid/graphics/PointF;ZLjava/util/List;)V

    .line 108
    return-object p1

    .line 109
    :cond_7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 112
    move-result p1

    .line 113
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Landroid/graphics/PointF;

    .line 119
    new-instance v5, Ljava/util/ArrayList;

    .line 121
    invoke-direct {v5, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 124
    move v7, v6

    .line 125
    :goto_1
    if-ge v7, p1, :cond_8

    .line 127
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    move-result-object v8

    .line 131
    check-cast v8, Landroid/graphics/PointF;

    .line 133
    add-int/lit8 v9, v7, -0x1

    .line 135
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    move-result-object v10

    .line 139
    check-cast v10, Landroid/graphics/PointF;

    .line 141
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    move-result-object v9

    .line 145
    check-cast v9, Landroid/graphics/PointF;

    .line 147
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 150
    move-result-object v11

    .line 151
    check-cast v11, Landroid/graphics/PointF;

    .line 153
    invoke-static {v10, v9}, Lcom/airbnb/lottie/utils/i;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/PointF;

    .line 156
    move-result-object v9

    .line 157
    invoke-static {v8, v11}, Lcom/airbnb/lottie/utils/i;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/PointF;

    .line 160
    move-result-object v10

    .line 161
    new-instance v11, Lcom/airbnb/lottie/model/a;

    .line 163
    invoke-direct {v11, v9, v10, v8}, Lcom/airbnb/lottie/model/a;-><init>(Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;)V

    .line 166
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    add-int/lit8 v7, v7, 0x1

    .line 171
    goto :goto_1

    .line 172
    :cond_8
    if-eqz v4, :cond_9

    .line 174
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    move-result-object v7

    .line 178
    check-cast v7, Landroid/graphics/PointF;

    .line 180
    sub-int/2addr p1, v6

    .line 181
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Landroid/graphics/PointF;

    .line 187
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Landroid/graphics/PointF;

    .line 193
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    move-result-object v1

    .line 197
    check-cast v1, Landroid/graphics/PointF;

    .line 199
    invoke-static {v0, p1}, Lcom/airbnb/lottie/utils/i;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/PointF;

    .line 202
    move-result-object p1

    .line 203
    invoke-static {v7, v1}, Lcom/airbnb/lottie/utils/i;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/PointF;

    .line 206
    move-result-object v0

    .line 207
    new-instance v1, Lcom/airbnb/lottie/model/a;

    .line 209
    invoke-direct {v1, p1, v0, v7}, Lcom/airbnb/lottie/model/a;-><init>(Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;)V

    .line 212
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 215
    :cond_9
    new-instance p1, Lcom/airbnb/lottie/model/content/n;

    .line 217
    invoke-direct {p1, p2, v4, v5}, Lcom/airbnb/lottie/model/content/n;-><init>(Landroid/graphics/PointF;ZLjava/util/List;)V

    .line 220
    return-object p1

    .line 221
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 223
    const-string p2, "Shape data was missing information."

    .line 225
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 228
    throw p1
.end method
