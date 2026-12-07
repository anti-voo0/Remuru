.class Landroidx/camera/core/internal/l;
.super Ljava/lang/Object;
.source "SupportedOutputSizesSorterLegacy.java"


# static fields
.field private static final e:Ljava/lang/String;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Landroid/util/Rational;

.field private final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SupportedOutputSizesCollector"

    sput-object v0, Landroidx/camera/core/internal/l;->e:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/h0;Landroid/util/Rational;)V
    .locals 1
    .param p1    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-interface {p1}, Landroidx/camera/core/v;->t()I

    .line 7
    move-result v0

    .line 8
    iput v0, p0, Landroidx/camera/core/internal/l;->a:I

    .line 10
    invoke-interface {p1}, Landroidx/camera/core/v;->l()I

    .line 13
    move-result p1

    .line 14
    iput p1, p0, Landroidx/camera/core/internal/l;->b:I

    .line 16
    iput-object p2, p0, Landroidx/camera/core/internal/l;->c:Landroid/util/Rational;

    .line 18
    const/4 p1, 0x1

    .line 19
    if-eqz p2, :cond_1

    .line 21
    invoke-virtual {p2}, Landroid/util/Rational;->getNumerator()I

    .line 24
    move-result v0

    .line 25
    invoke-virtual {p2}, Landroid/util/Rational;->getDenominator()I

    .line 28
    move-result p2

    .line 29
    if-lt v0, p2, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    :cond_1
    :goto_0
    iput-boolean p1, p0, Landroidx/camera/core/internal/l;->d:Z

    .line 35
    return-void
.end method

.method private static a(Landroid/util/Size;III)Landroid/util/Size;
    .locals 0
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-static {p1, p2, p3}, Landroidx/camera/core/internal/l;->e(III)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    new-instance p1, Landroid/util/Size;

    .line 11
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 14
    move-result p2

    .line 15
    invoke-virtual {p0}, Landroid/util/Size;->getWidth()I

    .line 18
    move-result p0

    .line 19
    invoke-direct {p1, p2, p0}, Landroid/util/Size;-><init>(II)V

    .line 22
    return-object p1

    .line 23
    :cond_0
    return-object p0
.end method

.method private static b(Landroid/util/Size;Ljava/util/List;)Landroid/util/Rational;
    .locals 4
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Size;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Landroid/util/Rational;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-static {p1}, Landroidx/camera/core/internal/k;->k(Ljava/util/List;)Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/util/ArrayList;

    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :cond_1
    if-ge v1, v0, :cond_2

    .line 18
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    check-cast v2, Landroid/util/Rational;

    .line 26
    sget-object v3, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 28
    invoke-static {p0, v2, v3}, Landroidx/camera/core/impl/utils/b;->b(Landroid/util/Size;Landroid/util/Rational;Landroid/util/Size;)Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    return-object v2

    .line 35
    :cond_2
    new-instance p1, Landroid/util/Rational;

    .line 37
    invoke-virtual {p0}, Landroid/util/Size;->getWidth()I

    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 44
    move-result p0

    .line 45
    invoke-direct {p1, v0, p0}, Landroid/util/Rational;-><init>(II)V

    .line 48
    return-object p1
.end method

.method private c(Landroidx/camera/core/impl/u1;Ljava/util/List;)Landroid/util/Rational;
    .locals 1
    .param p1    # Landroidx/camera/core/impl/u1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/u1;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Landroid/util/Rational;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/camera/core/impl/u1;->d0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p1}, Landroidx/camera/core/impl/u1;->f0()I

    .line 10
    move-result p1

    .line 11
    iget-boolean p2, p0, Landroidx/camera/core/internal/l;->d:Z

    .line 13
    invoke-static {p1, p2}, Landroidx/camera/core/internal/k;->n(IZ)Landroid/util/Rational;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-direct {p0, p1}, Landroidx/camera/core/internal/l;->d(Landroidx/camera/core/impl/u1;)Landroid/util/Size;

    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_1

    .line 24
    invoke-static {p1, p2}, Landroidx/camera/core/internal/l;->b(Landroid/util/Size;Ljava/util/List;)Landroid/util/Rational;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method private d(Landroidx/camera/core/impl/u1;)Landroid/util/Size;
    .locals 3
    .param p1    # Landroidx/camera/core/impl/u1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Landroidx/camera/core/impl/u1;->z(I)I

    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-interface {p1, v1}, Landroidx/camera/core/impl/u1;->H(Landroid/util/Size;)Landroid/util/Size;

    .line 10
    move-result-object p1

    .line 11
    iget v1, p0, Landroidx/camera/core/internal/l;->b:I

    .line 13
    iget v2, p0, Landroidx/camera/core/internal/l;->a:I

    .line 15
    invoke-static {p1, v0, v1, v2}, Landroidx/camera/core/internal/l;->a(Landroid/util/Size;III)Landroid/util/Size;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private static e(III)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/camera/core/impl/utils/e;->c(I)I

    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v1, p1, :cond_0

    .line 9
    move p1, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move p1, v0

    .line 12
    :goto_0
    invoke-static {p0, p2, p1}, Landroidx/camera/core/impl/utils/e;->b(IIZ)I

    .line 15
    move-result p0

    .line 16
    const/16 p1, 0x5a

    .line 18
    if-eq p0, p1, :cond_2

    .line 20
    const/16 p1, 0x10e

    .line 22
    if-ne p0, p1, :cond_1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    return v0

    .line 26
    :cond_2
    :goto_1
    return v1
.end method


# virtual methods
.method f(Ljava/util/List;Landroidx/camera/core/impl/s3;)Ljava/util/List;
    .locals 13
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/s3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Landroidx/camera/core/impl/s3<",
            "*>;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    new-instance p1, Landroidx/camera/core/impl/utils/g;

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {p1, v1}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 19
    invoke-static {v0, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 22
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 27
    check-cast p2, Landroidx/camera/core/impl/u1;

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-interface {p2, v2}, Landroidx/camera/core/impl/u1;->k(Landroid/util/Size;)Landroid/util/Size;

    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Landroid/util/Size;

    .line 41
    if-eqz v3, :cond_1

    .line 43
    invoke-static {v5}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 46
    move-result v6

    .line 47
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 50
    move-result v7

    .line 51
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 54
    move-result v8

    .line 55
    mul-int/2addr v8, v7

    .line 56
    if-ge v6, v8, :cond_2

    .line 58
    :cond_1
    move-object v3, v5

    .line 59
    :cond_2
    invoke-direct {p0, p2}, Landroidx/camera/core/internal/l;->d(Landroidx/camera/core/impl/u1;)Landroid/util/Size;

    .line 62
    move-result-object v5

    .line 63
    sget-object v6, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 65
    invoke-static {v6}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 68
    move-result v7

    .line 69
    invoke-static {v3}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 72
    move-result v8

    .line 73
    if-ge v8, v7, :cond_3

    .line 75
    sget-object v6, Landroidx/camera/core/internal/utils/c;->a:Landroid/util/Size;

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    if-eqz v5, :cond_4

    .line 80
    invoke-virtual {v5}, Landroid/util/Size;->getWidth()I

    .line 83
    move-result v8

    .line 84
    invoke-virtual {v5}, Landroid/util/Size;->getHeight()I

    .line 87
    move-result v9

    .line 88
    mul-int/2addr v9, v8

    .line 89
    if-ge v9, v7, :cond_4

    .line 91
    move-object v6, v5

    .line 92
    :cond_4
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 95
    move-result v7

    .line 96
    move v8, v4

    .line 97
    :cond_5
    :goto_1
    if-ge v8, v7, :cond_6

    .line 99
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v9

    .line 103
    add-int/lit8 v8, v8, 0x1

    .line 105
    check-cast v9, Landroid/util/Size;

    .line 107
    invoke-static {v9}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 110
    move-result v10

    .line 111
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 114
    move-result v11

    .line 115
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 118
    move-result v12

    .line 119
    mul-int/2addr v12, v11

    .line 120
    if-gt v10, v12, :cond_5

    .line 122
    invoke-virtual {v9}, Landroid/util/Size;->getWidth()I

    .line 125
    move-result v10

    .line 126
    invoke-virtual {v9}, Landroid/util/Size;->getHeight()I

    .line 129
    move-result v11

    .line 130
    mul-int/2addr v11, v10

    .line 131
    invoke-static {v6}, Landroidx/camera/core/internal/utils/c;->c(Landroid/util/Size;)I

    .line 134
    move-result v10

    .line 135
    if-lt v11, v10, :cond_5

    .line 137
    invoke-virtual {p1, v9}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 140
    move-result v10

    .line 141
    if-nez v10, :cond_5

    .line 143
    invoke-virtual {p1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    goto :goto_1

    .line 147
    :cond_6
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 150
    move-result v7

    .line 151
    if-nez v7, :cond_d

    .line 153
    invoke-direct {p0, p2, p1}, Landroidx/camera/core/internal/l;->c(Landroidx/camera/core/impl/u1;Ljava/util/List;)Landroid/util/Rational;

    .line 156
    move-result-object v0

    .line 157
    if-nez v5, :cond_7

    .line 159
    invoke-interface {p2, v2}, Landroidx/camera/core/impl/u1;->h0(Landroid/util/Size;)Landroid/util/Size;

    .line 162
    move-result-object v5

    .line 163
    :cond_7
    new-instance p2, Ljava/util/ArrayList;

    .line 165
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 168
    new-instance v2, Ljava/util/HashMap;

    .line 170
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 173
    if-nez v0, :cond_8

    .line 175
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 178
    if-eqz v5, :cond_c

    .line 180
    invoke-static {p2, v5, v1}, Landroidx/camera/core/internal/k;->q(Ljava/util/List;Landroid/util/Size;Z)V

    .line 183
    return-object p2

    .line 184
    :cond_8
    invoke-static {p1}, Landroidx/camera/core/internal/k;->o(Ljava/util/List;)Ljava/util/Map;

    .line 187
    move-result-object p1

    .line 188
    if-eqz v5, :cond_9

    .line 190
    move-object v2, p1

    .line 191
    check-cast v2, Ljava/util/HashMap;

    .line 193
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 196
    move-result-object v3

    .line 197
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 200
    move-result-object v3

    .line 201
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 204
    move-result v6

    .line 205
    if-eqz v6, :cond_9

    .line 207
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 210
    move-result-object v6

    .line 211
    check-cast v6, Landroid/util/Rational;

    .line 213
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    move-result-object v6

    .line 217
    check-cast v6, Ljava/util/List;

    .line 219
    invoke-static {v6, v5, v1}, Landroidx/camera/core/internal/k;->q(Ljava/util/List;Landroid/util/Size;Z)V

    .line 222
    goto :goto_2

    .line 223
    :cond_9
    new-instance v1, Ljava/util/ArrayList;

    .line 225
    check-cast p1, Ljava/util/HashMap;

    .line 227
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 230
    move-result-object v2

    .line 231
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 234
    new-instance v2, Landroidx/camera/core/impl/utils/b$a;

    .line 236
    iget-object v3, p0, Landroidx/camera/core/internal/l;->c:Landroid/util/Rational;

    .line 238
    invoke-direct {v2, v0, v3}, Landroidx/camera/core/impl/utils/b$a;-><init>(Landroid/util/Rational;Landroid/util/Rational;)V

    .line 241
    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 244
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 247
    move-result v0

    .line 248
    :cond_a
    if-ge v4, v0, :cond_c

    .line 250
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 253
    move-result-object v2

    .line 254
    add-int/lit8 v4, v4, 0x1

    .line 256
    check-cast v2, Landroid/util/Rational;

    .line 258
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    move-result-object v2

    .line 262
    check-cast v2, Ljava/util/List;

    .line 264
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 267
    move-result-object v2

    .line 268
    :cond_b
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 271
    move-result v3

    .line 272
    if-eqz v3, :cond_a

    .line 274
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 277
    move-result-object v3

    .line 278
    check-cast v3, Landroid/util/Size;

    .line 280
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 283
    move-result v5

    .line 284
    if-nez v5, :cond_b

    .line 286
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 289
    goto :goto_3

    .line 290
    :cond_c
    return-object p2

    .line 291
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 293
    new-instance p2, Ljava/lang/StringBuilder;

    .line 295
    const-string v1, "All supported output sizes are filtered out according to current resolution selection settings. \nminSize = "

    .line 297
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 300
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 303
    const-string v1, "\nmaxSize = "

    .line 305
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 311
    const-string v1, "\ninitial size list: "

    .line 313
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 319
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    move-result-object p2

    .line 323
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 326
    throw p1
.end method
