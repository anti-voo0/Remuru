.class final Landroidx/media3/exoplayer/trackselection/o$h;
.super Landroidx/media3/exoplayer/trackselection/o$i;
.source "DefaultTrackSelector.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/trackselection/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/trackselection/o$i<",
        "Landroidx/media3/exoplayer/trackselection/o$h;",
        ">;",
        "Ljava/lang/Comparable<",
        "Landroidx/media3/exoplayer/trackselection/o$h;",
        ">;"
    }
.end annotation


# instance fields
.field private final e:I

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:I

.field private final j:I

.field private final k:I

.field private final l:I

.field private final m:I

.field private final n:Z


# direct methods
.method public constructor <init>(ILandroidx/media3/common/q4;ILandroidx/media3/exoplayer/trackselection/o$e;ILjava/lang/String;Ljava/lang/String;)V
    .locals 5
    .param p6    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o$i;-><init>(ILandroidx/media3/common/q4;I)V

    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-static {p5, p1}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 8
    move-result p2

    .line 9
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$h;->f:Z

    .line 11
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 13
    iget p2, p2, Landroidx/media3/common/m0;->e:I

    .line 15
    iget p3, p4, Landroidx/media3/common/t4;->C:I

    .line 17
    not-int p3, p3

    .line 18
    and-int/2addr p2, p3

    .line 19
    and-int/lit8 p3, p2, 0x1

    .line 21
    const/4 v0, 0x1

    .line 22
    if-eqz p3, :cond_0

    .line 24
    move p3, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move p3, p1

    .line 27
    :goto_0
    iput-boolean p3, p0, Landroidx/media3/exoplayer/trackselection/o$h;->g:Z

    .line 29
    and-int/lit8 p2, p2, 0x2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    move p2, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move p2, p1

    .line 36
    :goto_1
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$h;->h:Z

    .line 38
    if-eqz p7, :cond_2

    .line 40
    invoke-static {p7}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 43
    move-result-object p2

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iget-object p2, p4, Landroidx/media3/common/t4;->y:Lcom/google/common/collect/k6;

    .line 47
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_3

    .line 53
    const-string p2, ""

    .line 55
    invoke-static {p2}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 58
    move-result-object p2

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    iget-object p2, p4, Landroidx/media3/common/t4;->y:Lcom/google/common/collect/k6;

    .line 62
    :goto_2
    move p3, p1

    .line 63
    :goto_3
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->size()I

    .line 66
    move-result v1

    .line 67
    const v2, 0x7fffffff

    .line 70
    if-ge p3, v1, :cond_5

    .line 72
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 74
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Ljava/lang/String;

    .line 80
    iget-boolean v4, p4, Landroidx/media3/common/t4;->D:Z

    .line 82
    invoke-static {v1, v3, v4}, Landroidx/media3/exoplayer/trackselection/o;->N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I

    .line 85
    move-result v1

    .line 86
    if-lez v1, :cond_4

    .line 88
    goto :goto_4

    .line 89
    :cond_4
    add-int/lit8 p3, p3, 0x1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    move v1, p1

    .line 93
    move p3, v2

    .line 94
    :goto_4
    iput p3, p0, Landroidx/media3/exoplayer/trackselection/o$h;->i:I

    .line 96
    iput v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->j:I

    .line 98
    const/16 p2, 0x440

    .line 100
    if-eqz p7, :cond_6

    .line 102
    move p3, p2

    .line 103
    goto :goto_5

    .line 104
    :cond_6
    iget p3, p4, Landroidx/media3/common/t4;->A:I

    .line 106
    :goto_5
    iget-object p7, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 108
    iget p7, p7, Landroidx/media3/common/m0;->f:I

    .line 110
    invoke-static {p7, p3}, Landroidx/media3/exoplayer/trackselection/o;->A(II)I

    .line 113
    move-result p3

    .line 114
    iput p3, p0, Landroidx/media3/exoplayer/trackselection/o$h;->k:I

    .line 116
    iget-object p7, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 118
    iget v3, p7, Landroidx/media3/common/m0;->f:I

    .line 120
    and-int/2addr p2, v3

    .line 121
    if-eqz p2, :cond_7

    .line 123
    move p2, v0

    .line 124
    goto :goto_6

    .line 125
    :cond_7
    move p2, p1

    .line 126
    :goto_6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$h;->n:Z

    .line 128
    iget-object p2, p4, Landroidx/media3/common/t4;->z:Lcom/google/common/collect/k6;

    .line 130
    invoke-static {p7, p2}, Landroidx/media3/exoplayer/trackselection/o;->B(Landroidx/media3/common/m0;Lcom/google/common/collect/k6;)I

    .line 133
    move-result p2

    .line 134
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$h;->l:I

    .line 136
    invoke-static {p6}, Landroidx/media3/exoplayer/trackselection/o;->c0(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    move-result-object p7

    .line 140
    if-nez p7, :cond_8

    .line 142
    move p7, v0

    .line 143
    goto :goto_7

    .line 144
    :cond_8
    move p7, p1

    .line 145
    :goto_7
    iget-object v3, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 147
    invoke-static {v3, p6, p7}, Landroidx/media3/exoplayer/trackselection/o;->N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I

    .line 150
    move-result p6

    .line 151
    iput p6, p0, Landroidx/media3/exoplayer/trackselection/o$h;->m:I

    .line 153
    if-gtz v1, :cond_d

    .line 155
    iget-object p7, p4, Landroidx/media3/common/t4;->y:Lcom/google/common/collect/k6;

    .line 157
    invoke-virtual {p7}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 160
    move-result p7

    .line 161
    if-eqz p7, :cond_9

    .line 163
    if-gtz p3, :cond_d

    .line 165
    :cond_9
    iget-object p3, p4, Landroidx/media3/common/t4;->y:Lcom/google/common/collect/k6;

    .line 167
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 170
    move-result p3

    .line 171
    if-eqz p3, :cond_a

    .line 173
    if-ne p2, v2, :cond_d

    .line 175
    :cond_a
    iget-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$h;->g:Z

    .line 177
    if-nez p2, :cond_d

    .line 179
    iget-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$h;->h:Z

    .line 181
    if-eqz p2, :cond_b

    .line 183
    if-gtz p6, :cond_d

    .line 185
    :cond_b
    iget-boolean p2, p4, Landroidx/media3/common/t4;->x:Z

    .line 187
    if-eqz p2, :cond_c

    .line 189
    goto :goto_8

    .line 190
    :cond_c
    move p2, p1

    .line 191
    goto :goto_9

    .line 192
    :cond_d
    :goto_8
    move p2, v0

    .line 193
    :goto_9
    iget-boolean p3, p4, Landroidx/media3/exoplayer/trackselection/o$e;->J0:Z

    .line 195
    invoke-static {p5, p3}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 198
    move-result p3

    .line 199
    if-eqz p3, :cond_e

    .line 201
    if-eqz p2, :cond_e

    .line 203
    move p1, v0

    .line 204
    :cond_e
    iput p1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->e:I

    .line 206
    return-void
.end method

.method public static c(Ljava/util/List;Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$h;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$h;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object p0

    .line 6
    check-cast p0, Landroidx/media3/exoplayer/trackselection/o$h;

    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$h;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$h;->d(Landroidx/media3/exoplayer/trackselection/o$h;)I

    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static e(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[ILjava/lang/String;Ljava/lang/String;)Lcom/google/common/collect/k6;
    .locals 10
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/q4;",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "[I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/trackselection/o$h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v5, v1

    .line 7
    :goto_0
    iget v1, p1, Landroidx/media3/common/q4;->a:I

    .line 9
    if-ge v5, v1, :cond_0

    .line 11
    new-instance v2, Landroidx/media3/exoplayer/trackselection/o$h;

    .line 13
    aget v7, p3, v5

    .line 15
    move v3, p0

    .line 16
    move-object v4, p1

    .line 17
    move-object v6, p2

    .line 18
    move-object v8, p4

    .line 19
    move-object v9, p5

    .line 20
    invoke-direct/range {v2 .. v9}, Landroidx/media3/exoplayer/trackselection/o$h;-><init>(ILandroidx/media3/common/q4;ILandroidx/media3/exoplayer/trackselection/o$e;ILjava/lang/String;Ljava/lang/String;)V

    .line 23
    invoke-virtual {v0, v2}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 26
    add-int/lit8 v5, v5, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/trackselection/o$h;->e:I

    .line 3
    return v0
.end method

.method public bridge synthetic b(Landroidx/media3/exoplayer/trackselection/o$i;)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$h;

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$h;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$h;->d(Landroidx/media3/exoplayer/trackselection/o$h;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Landroidx/media3/exoplayer/trackselection/o$h;)I
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/n3;->n()Lcom/google/common/collect/n3;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->f:Z

    .line 7
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->f:Z

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->i:I

    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v1

    .line 19
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->i:I

    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object v2

    .line 25
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 36
    move-result-object v0

    .line 37
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->j:I

    .line 39
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->j:I

    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 44
    move-result-object v0

    .line 45
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->k:I

    .line 47
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->k:I

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 52
    move-result-object v0

    .line 53
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->l:I

    .line 55
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    move-result-object v1

    .line 59
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->l:I

    .line 61
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    move-result-object v2

    .line 65
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 76
    move-result-object v0

    .line 77
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->g:Z

    .line 79
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->g:Z

    .line 81
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 84
    move-result-object v0

    .line 85
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->h:Z

    .line 87
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    move-result-object v1

    .line 91
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->h:Z

    .line 93
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    move-result-object v2

    .line 97
    iget v3, p0, Landroidx/media3/exoplayer/trackselection/o$h;->j:I

    .line 99
    if-nez v3, :cond_0

    .line 101
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 104
    move-result-object v3

    .line 105
    goto :goto_0

    .line 106
    :cond_0
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v3}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 113
    move-result-object v3

    .line 114
    :goto_0
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 117
    move-result-object v0

    .line 118
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->m:I

    .line 120
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$h;->m:I

    .line 122
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 125
    move-result-object v0

    .line 126
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->k:I

    .line 128
    if-nez v1, :cond_1

    .line 130
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$h;->n:Z

    .line 132
    iget-boolean p1, p1, Landroidx/media3/exoplayer/trackselection/o$h;->n:Z

    .line 134
    invoke-virtual {v0, v1, p1}, Lcom/google/common/collect/n3;->l(ZZ)Lcom/google/common/collect/n3;

    .line 137
    move-result-object v0

    .line 138
    :cond_1
    invoke-virtual {v0}, Lcom/google/common/collect/n3;->m()I

    .line 141
    move-result p1

    .line 142
    return p1
.end method

.method public f(Landroidx/media3/exoplayer/trackselection/o$h;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
