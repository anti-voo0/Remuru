.class final Lcom/google/common/collect/ja;
.super Lcom/google/common/collect/s9;
.source "SparseImmutableTable.java"


# annotations
.annotation build Lcom/google/common/annotations/b;
.end annotation

.annotation runtime Lcom/google/common/collect/z3;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        "C:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/google/common/collect/s9<",
        "TR;TC;TV;>;"
    }
.end annotation

.annotation runtime Ly5/j;
    containerOf = {
        "R",
        "C",
        "V"
    }
.end annotation


# static fields
.field static final h:Lcom/google/common/collect/j7;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/j7<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final d:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "TR;",
            "Lcom/google/common/collect/m6<",
            "TC;TV;>;>;"
        }
    .end annotation
.end field

.field private final e:Lcom/google/common/collect/m6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "TC;",
            "Lcom/google/common/collect/m6<",
            "TR;TV;>;>;"
        }
    .end annotation
.end field

.field private final f:[I

.field private final g:[I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/ja;

    .line 3
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {}, Lcom/google/common/collect/y6;->J()Lcom/google/common/collect/y6;

    .line 10
    move-result-object v2

    .line 11
    sget-object v3, Lcom/google/common/collect/o9;->o:Lcom/google/common/collect/o9;

    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/google/common/collect/ja;-><init>(Lcom/google/common/collect/k6;Lcom/google/common/collect/y6;Lcom/google/common/collect/y6;)V

    .line 16
    sput-object v0, Lcom/google/common/collect/ja;->h:Lcom/google/common/collect/j7;

    .line 18
    return-void
.end method

.method constructor <init>(Lcom/google/common/collect/k6;Lcom/google/common/collect/y6;Lcom/google/common/collect/y6;)V
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "cellList",
            "rowSpace",
            "columnSpace"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/k6<",
            "Lcom/google/common/collect/na$a<",
            "TR;TC;TV;>;>;",
            "Lcom/google/common/collect/y6<",
            "TR;>;",
            "Lcom/google/common/collect/y6<",
            "TC;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/common/collect/j7;-><init>()V

    .line 4
    invoke-static {p2}, Lcom/google/common/collect/a8;->Q(Ljava/util/Collection;)Lcom/google/common/collect/m6;

    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 10
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 13
    invoke-virtual {p2}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 16
    move-result-object p2

    .line 17
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 29
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 32
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 38
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 41
    invoke-virtual {p3}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 44
    move-result-object p3

    .line 45
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 51
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    move-result-object v2

    .line 55
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 57
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 60
    invoke-interface {p2, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 67
    move-result p3

    .line 68
    new-array p3, p3, [I

    .line 70
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 73
    move-result v2

    .line 74
    new-array v2, v2, [I

    .line 76
    const/4 v3, 0x0

    .line 77
    :goto_2
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 80
    move-result v4

    .line 81
    if-ge v3, v4, :cond_2

    .line 83
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object v4

    .line 87
    check-cast v4, Lcom/google/common/collect/na$a;

    .line 89
    invoke-interface {v4}, Lcom/google/common/collect/na$a;->b()Ljava/lang/Object;

    .line 92
    move-result-object v5

    .line 93
    invoke-interface {v4}, Lcom/google/common/collect/na$a;->a()Ljava/lang/Object;

    .line 96
    move-result-object v6

    .line 97
    invoke-interface {v4}, Lcom/google/common/collect/na$a;->getValue()Ljava/lang/Object;

    .line 100
    move-result-object v4

    .line 101
    move-object v7, v0

    .line 102
    check-cast v7, Lcom/google/common/collect/m9;

    .line 104
    invoke-virtual {v7, v5}, Lcom/google/common/collect/m9;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    move-result-object v7

    .line 108
    check-cast v7, Ljava/lang/Integer;

    .line 110
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 116
    move-result v7

    .line 117
    aput v7, p3, v3

    .line 119
    invoke-virtual {v1, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    move-result-object v7

    .line 123
    check-cast v7, Ljava/util/Map;

    .line 125
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    check-cast v7, Ljava/util/Map;

    .line 130
    invoke-interface {v7}, Ljava/util/Map;->size()I

    .line 133
    move-result v8

    .line 134
    aput v8, v2, v3

    .line 136
    invoke-interface {v7, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    move-result-object v7

    .line 140
    invoke-virtual {p0, v5, v6, v7, v4}, Lcom/google/common/collect/s9;->C(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 143
    invoke-virtual {p2, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    move-result-object v6

    .line 147
    check-cast v6, Ljava/util/Map;

    .line 149
    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    check-cast v6, Ljava/util/Map;

    .line 154
    invoke-interface {v6, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    add-int/lit8 v3, v3, 0x1

    .line 159
    goto :goto_2

    .line 160
    :cond_2
    iput-object p3, p0, Lcom/google/common/collect/ja;->f:[I

    .line 162
    iput-object v2, p0, Lcom/google/common/collect/ja;->g:[I

    .line 164
    new-instance p1, Lcom/google/common/collect/m6$b;

    .line 166
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 169
    move-result p3

    .line 170
    invoke-direct {p1, p3}, Lcom/google/common/collect/m6$b;-><init>(I)V

    .line 173
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 176
    move-result-object p3

    .line 177
    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 180
    move-result-object p3

    .line 181
    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_3

    .line 187
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Ljava/util/Map$Entry;

    .line 193
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Ljava/util/Map;

    .line 203
    invoke-static {v0}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {p1, v1, v0}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 210
    goto :goto_3

    .line 211
    :cond_3
    invoke-virtual {p1}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 214
    move-result-object p1

    .line 215
    iput-object p1, p0, Lcom/google/common/collect/ja;->d:Lcom/google/common/collect/m6;

    .line 217
    new-instance p1, Lcom/google/common/collect/m6$b;

    .line 219
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 222
    move-result p3

    .line 223
    invoke-direct {p1, p3}, Lcom/google/common/collect/m6$b;-><init>(I)V

    .line 226
    invoke-virtual {p2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 229
    move-result-object p2

    .line 230
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 233
    move-result-object p2

    .line 234
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    move-result p3

    .line 238
    if-eqz p3, :cond_4

    .line 240
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    move-result-object p3

    .line 244
    check-cast p3, Ljava/util/Map$Entry;

    .line 246
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 249
    move-result-object v0

    .line 250
    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 253
    move-result-object p3

    .line 254
    check-cast p3, Ljava/util/Map;

    .line 256
    invoke-static {p3}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 259
    move-result-object p3

    .line 260
    invoke-virtual {p1, v0, p3}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 263
    goto :goto_4

    .line 264
    :cond_4
    invoke-virtual {p1}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 267
    move-result-object p1

    .line 268
    iput-object p1, p0, Lcom/google/common/collect/ja;->e:Lcom/google/common/collect/m6;

    .line 270
    return-void
.end method


# virtual methods
.method A()Ljava/lang/Object;
    .locals 7
    .annotation build Lcom/google/common/annotations/c;
    .end annotation

    .annotation build Lcom/google/common/annotations/d;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/collect/j7;->j()Lcom/google/common/collect/y6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/common/collect/a8;->Q(Ljava/util/Collection;)Lcom/google/common/collect/m6;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/google/common/collect/j7;->h()Lcom/google/common/collect/y6;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 16
    move-result v1

    .line 17
    new-array v1, v1, [I

    .line 19
    invoke-virtual {p0}, Lcom/google/common/collect/j7;->h()Lcom/google/common/collect/y6;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 34
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Lcom/google/common/collect/na$a;

    .line 40
    add-int/lit8 v5, v3, 0x1

    .line 42
    invoke-interface {v4}, Lcom/google/common/collect/na$a;->a()Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    move-object v6, v0

    .line 47
    check-cast v6, Lcom/google/common/collect/m9;

    .line 49
    invoke-virtual {v6, v4}, Lcom/google/common/collect/m9;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Ljava/lang/Integer;

    .line 55
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 61
    move-result v4

    .line 62
    aput v4, v1, v3

    .line 64
    move v3, v5

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v0, p0, Lcom/google/common/collect/ja;->f:[I

    .line 68
    invoke-static {p0, v0, v1}, Lcom/google/common/collect/j7$b;->a(Lcom/google/common/collect/j7;[I[I)Lcom/google/common/collect/j7$b;

    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method

.method H(I)Lcom/google/common/collect/na$a;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "index"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/collect/na$a<",
            "TR;TC;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->f:[I

    .line 3
    aget v0, v0, p1

    .line 5
    iget-object v1, p0, Lcom/google/common/collect/ja;->d:Lcom/google/common/collect/m6;

    .line 7
    invoke-virtual {v1}, Lcom/google/common/collect/m6;->m()Lcom/google/common/collect/y6;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/google/common/collect/y6;->b()Lcom/google/common/collect/k6;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/common/collect/m6;

    .line 27
    iget-object v2, p0, Lcom/google/common/collect/ja;->g:[I

    .line 29
    aget p1, v2, p1

    .line 31
    invoke-virtual {v1}, Lcom/google/common/collect/m6;->m()Lcom/google/common/collect/y6;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/google/common/collect/y6;->b()Lcom/google/common/collect/k6;

    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/util/Map$Entry;

    .line 45
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 48
    move-result-object v0

    .line 49
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 52
    move-result-object v1

    .line 53
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    invoke-static {v0, v1, p1}, Lcom/google/common/collect/j7;->g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/na$a;

    .line 60
    move-result-object p1

    .line 61
    return-object p1
.end method

.method I(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "index"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->f:[I

    .line 3
    aget v0, v0, p1

    .line 5
    iget-object v1, p0, Lcom/google/common/collect/ja;->d:Lcom/google/common/collect/m6;

    .line 7
    invoke-virtual {v1}, Lcom/google/common/collect/m6;->G()Lcom/google/common/collect/g6;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/google/common/collect/g6;->b()Lcom/google/common/collect/k6;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/google/common/collect/m6;

    .line 21
    iget-object v1, p0, Lcom/google/common/collect/ja;->g:[I

    .line 23
    aget p1, v1, p1

    .line 25
    invoke-virtual {v0}, Lcom/google/common/collect/m6;->G()Lcom/google/common/collect/g6;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/google/common/collect/g6;->b()Lcom/google/common/collect/k6;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public k()Lcom/google/common/collect/m6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/m6<",
            "TC;",
            "Ljava/util/Map<",
            "TR;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->e:Lcom/google/common/collect/m6;

    .line 3
    invoke-static {v0}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m1()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->e:Lcom/google/common/collect/m6;

    .line 3
    invoke-static {v0}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->d:Lcom/google/common/collect/m6;

    .line 3
    invoke-static {v0}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->f:[I

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public w()Lcom/google/common/collect/m6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/m6<",
            "TR;",
            "Ljava/util/Map<",
            "TC;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/ja;->d:Lcom/google/common/collect/m6;

    .line 3
    invoke-static {v0}, Lcom/google/common/collect/m6;->h(Ljava/util/Map;)Lcom/google/common/collect/m6;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
