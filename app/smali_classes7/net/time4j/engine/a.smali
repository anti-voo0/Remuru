.class public abstract Lnet/time4j/engine/a;
.super Ljava/lang/Object;
.source "AbstractDuration.java"

# interfaces
.implements Lnet/time4j/engine/n0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<U::",
        "Lnet/time4j/engine/w;",
        ">",
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/n0<",
        "TU;>;"
    }
.end annotation


# static fields
.field private static final a:I = 0xf4240


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private g(Lnet/time4j/engine/m0;Lnet/time4j/engine/n0;Z)Lnet/time4j/engine/m0;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/m0<",
            "-TU;TT;>;>(TT;",
            "Lnet/time4j/engine/n0<",
            "TU;>;Z)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p1}, Lnet/time4j/engine/m0;->M()Lnet/time4j/engine/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface/range {p2 .. p2}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface/range {p2 .. p2}, Lnet/time4j/engine/n0;->d()Z

    .line 12
    move-result v2

    .line 13
    if-eqz p3, :cond_0

    .line 15
    invoke-interface/range {p2 .. p2}, Lnet/time4j/engine/n0;->d()Z

    .line 18
    move-result v2

    .line 19
    xor-int/lit8 v2, v2, 0x1

    .line 21
    :cond_0
    if-eqz v2, :cond_4

    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 26
    move-result v2

    .line 27
    add-int/lit8 v2, v2, -0x1

    .line 29
    move v9, v2

    .line 30
    move-object/from16 v2, p1

    .line 32
    :goto_0
    if-ltz v9, :cond_3

    .line 34
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v10

    .line 38
    check-cast v10, Lnet/time4j/engine/n0$a;

    .line 40
    invoke-virtual {v10}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 43
    move-result-object v11

    .line 44
    check-cast v11, Lnet/time4j/engine/w;

    .line 46
    invoke-virtual {v10}, Lnet/time4j/engine/n0$a;->a()J

    .line 49
    move-result-wide v12

    .line 50
    add-int/lit8 v9, v9, -0x1

    .line 52
    :goto_1
    if-ltz v9, :cond_1

    .line 54
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    move-result-object v10

    .line 58
    check-cast v10, Lnet/time4j/engine/n0$a;

    .line 60
    invoke-virtual {v10}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 63
    move-result-object v14

    .line 64
    check-cast v14, Lnet/time4j/engine/w;

    .line 66
    const-wide/32 p2, 0xf4240

    .line 69
    invoke-virtual {v10}, Lnet/time4j/engine/n0$a;->a()J

    .line 72
    move-result-wide v3

    .line 73
    const-wide/16 v15, 0x1

    .line 75
    invoke-static {v0, v14, v11}, Lnet/time4j/engine/a;->i(Lnet/time4j/engine/j0;Ljava/lang/Object;Ljava/lang/Object;)J

    .line 78
    move-result-wide v5

    .line 79
    const-wide/32 v17, 0x7fffffff

    .line 82
    long-to-double v7, v5

    .line 83
    invoke-static {v7, v8}, Ljava/lang/Double;->isNaN(D)Z

    .line 86
    move-result v7

    .line 87
    if-nez v7, :cond_2

    .line 89
    cmp-long v7, v3, v17

    .line 91
    if-gez v7, :cond_2

    .line 93
    cmp-long v7, v5, v15

    .line 95
    if-lez v7, :cond_2

    .line 97
    cmp-long v7, v5, p2

    .line 99
    if-gez v7, :cond_2

    .line 101
    invoke-virtual {v0, v14, v11}, Lnet/time4j/engine/j0;->w0(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_2

    .line 107
    invoke-static {v3, v4, v5, v6}, Lnet/time4j/base/c;->i(JJ)J

    .line 110
    move-result-wide v3

    .line 111
    invoke-static {v12, v13, v3, v4}, Lnet/time4j/base/c;->f(JJ)J

    .line 114
    move-result-wide v12

    .line 115
    add-int/lit8 v9, v9, -0x1

    .line 117
    goto :goto_1

    .line 118
    :cond_1
    const-wide/32 p2, 0xf4240

    .line 121
    const-wide/16 v15, 0x1

    .line 123
    const-wide/32 v17, 0x7fffffff

    .line 126
    :cond_2
    invoke-static {v12, v13}, Lnet/time4j/base/c;->k(J)J

    .line 129
    move-result-wide v3

    .line 130
    invoke-virtual {v2, v3, v4, v11}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 133
    move-result-object v2

    .line 134
    goto :goto_0

    .line 135
    :cond_3
    return-object v2

    .line 136
    :cond_4
    const-wide/32 p2, 0xf4240

    .line 139
    const-wide/16 v15, 0x1

    .line 141
    const-wide/32 v17, 0x7fffffff

    .line 144
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 147
    move-result v2

    .line 148
    const/4 v3, 0x0

    .line 149
    move v4, v3

    .line 150
    move-object/from16 v3, p1

    .line 152
    :goto_2
    if-ge v4, v2, :cond_6

    .line 154
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 157
    move-result-object v5

    .line 158
    check-cast v5, Lnet/time4j/engine/n0$a;

    .line 160
    invoke-virtual {v5}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 163
    move-result-object v6

    .line 164
    check-cast v6, Lnet/time4j/engine/w;

    .line 166
    invoke-virtual {v5}, Lnet/time4j/engine/n0$a;->a()J

    .line 169
    move-result-wide v7

    .line 170
    add-int/lit8 v4, v4, 0x1

    .line 172
    :goto_3
    if-ge v4, v2, :cond_5

    .line 174
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    move-result-object v5

    .line 178
    check-cast v5, Lnet/time4j/engine/n0$a;

    .line 180
    invoke-virtual {v5}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 183
    move-result-object v9

    .line 184
    check-cast v9, Lnet/time4j/engine/w;

    .line 186
    invoke-static {v0, v6, v9}, Lnet/time4j/engine/a;->i(Lnet/time4j/engine/j0;Ljava/lang/Object;Ljava/lang/Object;)J

    .line 189
    move-result-wide v10

    .line 190
    long-to-double v12, v10

    .line 191
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 194
    move-result v12

    .line 195
    if-nez v12, :cond_5

    .line 197
    cmp-long v12, v7, v17

    .line 199
    if-gez v12, :cond_5

    .line 201
    cmp-long v12, v10, v15

    .line 203
    if-lez v12, :cond_5

    .line 205
    cmp-long v12, v10, p2

    .line 207
    if-gez v12, :cond_5

    .line 209
    invoke-virtual {v0, v6, v9}, Lnet/time4j/engine/j0;->w0(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    move-result v12

    .line 213
    if-eqz v12, :cond_5

    .line 215
    invoke-virtual {v5}, Lnet/time4j/engine/n0$a;->a()J

    .line 218
    move-result-wide v5

    .line 219
    invoke-static {v7, v8, v10, v11}, Lnet/time4j/base/c;->i(JJ)J

    .line 222
    move-result-wide v7

    .line 223
    invoke-static {v5, v6, v7, v8}, Lnet/time4j/base/c;->f(JJ)J

    .line 226
    move-result-wide v7

    .line 227
    add-int/lit8 v4, v4, 0x1

    .line 229
    move-object v6, v9

    .line 230
    goto :goto_3

    .line 231
    :cond_5
    invoke-virtual {v3, v7, v8, v6}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 234
    move-result-object v3

    .line 235
    goto :goto_2

    .line 236
    :cond_6
    return-object v3
.end method

.method private static i(Lnet/time4j/engine/j0;Ljava/lang/Object;Ljava/lang/Object;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lnet/time4j/engine/j0<",
            "TU;*>;TU;TU;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/engine/j0;->k0(Ljava/lang/Object;)D

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p2}, Lnet/time4j/engine/j0;->k0(Ljava/lang/Object;)D

    .line 8
    move-result-wide p0

    .line 9
    div-double/2addr v0, p0

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method


# virtual methods
.method public final a(Lnet/time4j/engine/m0;)Lnet/time4j/engine/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/m0<",
            "-TU;TT;>;>(TT;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p0, v0}, Lnet/time4j/engine/a;->g(Lnet/time4j/engine/m0;Lnet/time4j/engine/n0;Z)Lnet/time4j/engine/m0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final b(Lnet/time4j/engine/m0;)Lnet/time4j/engine/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/m0<",
            "-TU;TT;>;>(TT;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p0, v0}, Lnet/time4j/engine/a;->g(Lnet/time4j/engine/m0;Lnet/time4j/engine/n0;Z)Lnet/time4j/engine/m0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/engine/n0;->d()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public bridge synthetic contains(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/w;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/engine/a;->h(Lnet/time4j/engine/w;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;)J
    .locals 2

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/w;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/engine/a;->j(Lnet/time4j/engine/w;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public h(Lnet/time4j/engine/w;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lnet/time4j/engine/n0$a;

    .line 22
    invoke-virtual {v1}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 32
    invoke-virtual {v1}, Lnet/time4j/engine/n0$a;->a()J

    .line 35
    move-result-wide v0

    .line 36
    const-wide/16 v3, 0x0

    .line 38
    cmp-long p1, v0, v3

    .line 40
    if-lez p1, :cond_1

    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_1
    return v2
.end method

.method public isEmpty()Z
    .locals 8

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v3, v1, :cond_1

    .line 13
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Lnet/time4j/engine/n0$a;

    .line 19
    invoke-virtual {v4}, Lnet/time4j/engine/n0$a;->a()J

    .line 22
    move-result-wide v4

    .line 23
    const-wide/16 v6, 0x0

    .line 25
    cmp-long v4, v4, v6

    .line 27
    if-lez v4, :cond_0

    .line 29
    return v2

    .line 30
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x1

    .line 34
    return v0
.end method

.method public j(Lnet/time4j/engine/w;)J
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lnet/time4j/engine/n0$a;

    .line 21
    invoke-virtual {v1}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 31
    invoke-virtual {v1}, Lnet/time4j/engine/n0$a;->a()J

    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_1
    const-wide/16 v0, 0x0

    .line 38
    return-wide v0
.end method

.method public abstract k()Lnet/time4j/engine/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/a<",
            "TU;>;"
        }
    .end annotation
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/a;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "PT0S"

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    invoke-interface {p0}, Lnet/time4j/engine/n0;->d()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    const/16 v1, 0x2d

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    :cond_1
    const/16 v1, 0x50

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    invoke-interface {p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x0

    .line 40
    :goto_0
    if-ge v2, v1, :cond_3

    .line 42
    invoke-interface {p0}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Lnet/time4j/engine/n0$a;

    .line 52
    if-lez v2, :cond_2

    .line 54
    const/16 v4, 0x2c

    .line 56
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 59
    :cond_2
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->a()J

    .line 62
    move-result-wide v4

    .line 63
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 66
    const/16 v4, 0x7b

    .line 68
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v3}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    const/16 v3, 0x7d

    .line 80
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    add-int/lit8 v2, v2, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    return-object v0
.end method
