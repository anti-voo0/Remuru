.class final Landroidx/media3/exoplayer/trackselection/o$b;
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
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/trackselection/o$i<",
        "Landroidx/media3/exoplayer/trackselection/o$b;",
        ">;",
        "Ljava/lang/Comparable<",
        "Landroidx/media3/exoplayer/trackselection/o$b;",
        ">;"
    }
.end annotation


# instance fields
.field private final e:I

.field private final f:Z

.field private final g:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final h:Landroidx/media3/exoplayer/trackselection/o$e;

.field private final i:Z

.field private final j:I

.field private final k:I

.field private final l:I

.field private final m:I

.field private final n:Z

.field private final o:Z

.field private final p:I

.field private final q:I

.field private final r:Z

.field private final s:I

.field private final t:I

.field private final u:I

.field private final v:I

.field private final w:Z

.field private final x:Z

.field private final y:Z


# direct methods
.method public constructor <init>(ILandroidx/media3/common/q4;ILandroidx/media3/exoplayer/trackselection/o$e;IZLcom/google/common/base/k0;I)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/q4;",
            "I",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "IZ",
            "Lcom/google/common/base/k0<",
            "Landroidx/media3/common/m0;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o$i;-><init>(ILandroidx/media3/common/q4;I)V

    .line 4
    iput-object p4, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iget-boolean p1, p4, Landroidx/media3/exoplayer/trackselection/o$e;->H0:Z

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/16 p1, 0x18

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 p1, 0x10

    .line 15
    :goto_0
    iget-boolean p2, p4, Landroidx/media3/exoplayer/trackselection/o$e;->D0:Z

    .line 17
    const/4 p3, 0x1

    .line 18
    const/4 v0, 0x0

    .line 19
    if-eqz p2, :cond_1

    .line 21
    and-int p2, p8, p1

    .line 23
    if-eqz p2, :cond_1

    .line 25
    move p2, p3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move p2, v0

    .line 28
    :goto_1
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->n:Z

    .line 30
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 32
    iget-object p2, p2, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 34
    invoke-static {p2}, Landroidx/media3/exoplayer/trackselection/o;->c0(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object p2

    .line 38
    iput-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->g:Ljava/lang/String;

    .line 40
    invoke-static {p5, v0}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 43
    move-result p2

    .line 44
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->i:Z

    .line 46
    move p2, v0

    .line 47
    :goto_2
    iget-object p8, p4, Landroidx/media3/common/t4;->q:Lcom/google/common/collect/k6;

    .line 49
    invoke-virtual {p8}, Ljava/util/AbstractCollection;->size()I

    .line 52
    move-result p8

    .line 53
    const v1, 0x7fffffff

    .line 56
    if-ge p2, p8, :cond_3

    .line 58
    iget-object p8, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 60
    iget-object v2, p4, Landroidx/media3/common/t4;->q:Lcom/google/common/collect/k6;

    .line 62
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/String;

    .line 68
    invoke-static {p8, v2, v0}, Landroidx/media3/exoplayer/trackselection/o;->N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I

    .line 71
    move-result p8

    .line 72
    if-lez p8, :cond_2

    .line 74
    goto :goto_3

    .line 75
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move p8, v0

    .line 79
    move p2, v1

    .line 80
    :goto_3
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->k:I

    .line 82
    iput p8, p0, Landroidx/media3/exoplayer/trackselection/o$b;->j:I

    .line 84
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 86
    iget p2, p2, Landroidx/media3/common/m0;->f:I

    .line 88
    iget p8, p4, Landroidx/media3/common/t4;->s:I

    .line 90
    invoke-static {p2, p8}, Landroidx/media3/exoplayer/trackselection/o;->A(II)I

    .line 93
    move-result p2

    .line 94
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->l:I

    .line 96
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 98
    iget-object p8, p4, Landroidx/media3/common/t4;->r:Lcom/google/common/collect/k6;

    .line 100
    invoke-static {p2, p8}, Landroidx/media3/exoplayer/trackselection/o;->B(Landroidx/media3/common/m0;Lcom/google/common/collect/k6;)I

    .line 103
    move-result p2

    .line 104
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->m:I

    .line 106
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 108
    iget p8, p2, Landroidx/media3/common/m0;->f:I

    .line 110
    if-eqz p8, :cond_5

    .line 112
    and-int/2addr p8, p3

    .line 113
    if-eqz p8, :cond_4

    .line 115
    goto :goto_4

    .line 116
    :cond_4
    move p8, v0

    .line 117
    goto :goto_5

    .line 118
    :cond_5
    :goto_4
    move p8, p3

    .line 119
    :goto_5
    iput-boolean p8, p0, Landroidx/media3/exoplayer/trackselection/o$b;->o:Z

    .line 121
    iget p8, p2, Landroidx/media3/common/m0;->e:I

    .line 123
    and-int/2addr p8, p3

    .line 124
    if-eqz p8, :cond_6

    .line 126
    move p8, p3

    .line 127
    goto :goto_6

    .line 128
    :cond_6
    move p8, v0

    .line 129
    :goto_6
    iput-boolean p8, p0, Landroidx/media3/exoplayer/trackselection/o$b;->r:Z

    .line 131
    invoke-static {p2}, Landroidx/media3/exoplayer/trackselection/o;->E(Landroidx/media3/common/m0;)Z

    .line 134
    move-result p2

    .line 135
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->y:Z

    .line 137
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 139
    iget p8, p2, Landroidx/media3/common/m0;->H:I

    .line 141
    iput p8, p0, Landroidx/media3/exoplayer/trackselection/o$b;->s:I

    .line 143
    iget v2, p2, Landroidx/media3/common/m0;->I:I

    .line 145
    iput v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->t:I

    .line 147
    iget v2, p2, Landroidx/media3/common/m0;->j:I

    .line 149
    iput v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->u:I

    .line 151
    const/4 v3, -0x1

    .line 152
    if-eq v2, v3, :cond_7

    .line 154
    iget v4, p4, Landroidx/media3/common/t4;->u:I

    .line 156
    if-gt v2, v4, :cond_9

    .line 158
    :cond_7
    if-eq p8, v3, :cond_8

    .line 160
    iget v2, p4, Landroidx/media3/common/t4;->t:I

    .line 162
    if-gt p8, v2, :cond_9

    .line 164
    :cond_8
    invoke-interface {p7, p2}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 167
    move-result p2

    .line 168
    if-eqz p2, :cond_9

    .line 170
    move p2, p3

    .line 171
    goto :goto_7

    .line 172
    :cond_9
    move p2, v0

    .line 173
    :goto_7
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->f:Z

    .line 175
    invoke-static {}, Landroidx/media3/common/util/r1;->S0()[Ljava/lang/String;

    .line 178
    move-result-object p2

    .line 179
    move p7, v0

    .line 180
    :goto_8
    array-length p8, p2

    .line 181
    if-ge p7, p8, :cond_b

    .line 183
    iget-object p8, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 185
    aget-object v2, p2, p7

    .line 187
    invoke-static {p8, v2, v0}, Landroidx/media3/exoplayer/trackselection/o;->N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I

    .line 190
    move-result p8

    .line 191
    if-lez p8, :cond_a

    .line 193
    goto :goto_9

    .line 194
    :cond_a
    add-int/lit8 p7, p7, 0x1

    .line 196
    goto :goto_8

    .line 197
    :cond_b
    move p8, v0

    .line 198
    move p7, v1

    .line 199
    :goto_9
    iput p7, p0, Landroidx/media3/exoplayer/trackselection/o$b;->p:I

    .line 201
    iput p8, p0, Landroidx/media3/exoplayer/trackselection/o$b;->q:I

    .line 203
    move p2, v0

    .line 204
    :goto_a
    iget-object p7, p4, Landroidx/media3/common/t4;->v:Lcom/google/common/collect/k6;

    .line 206
    invoke-virtual {p7}, Ljava/util/AbstractCollection;->size()I

    .line 209
    move-result p7

    .line 210
    if-ge p2, p7, :cond_d

    .line 212
    iget-object p7, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 214
    iget-object p7, p7, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 216
    if-eqz p7, :cond_c

    .line 218
    iget-object p8, p4, Landroidx/media3/common/t4;->v:Lcom/google/common/collect/k6;

    .line 220
    invoke-interface {p8, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 223
    move-result-object p8

    .line 224
    invoke-virtual {p7, p8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    move-result p7

    .line 228
    if-eqz p7, :cond_c

    .line 230
    move v1, p2

    .line 231
    goto :goto_b

    .line 232
    :cond_c
    add-int/lit8 p2, p2, 0x1

    .line 234
    goto :goto_a

    .line 235
    :cond_d
    :goto_b
    iput v1, p0, Landroidx/media3/exoplayer/trackselection/o$b;->v:I

    .line 237
    and-int/lit16 p2, p5, 0x180

    .line 239
    const/16 p4, 0x80

    .line 241
    if-ne p2, p4, :cond_e

    .line 243
    move p2, p3

    .line 244
    goto :goto_c

    .line 245
    :cond_e
    move p2, v0

    .line 246
    :goto_c
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->w:Z

    .line 248
    and-int/lit8 p2, p5, 0x40

    .line 250
    const/16 p4, 0x40

    .line 252
    if-ne p2, p4, :cond_f

    .line 254
    goto :goto_d

    .line 255
    :cond_f
    move p3, v0

    .line 256
    :goto_d
    iput-boolean p3, p0, Landroidx/media3/exoplayer/trackselection/o$b;->x:Z

    .line 258
    invoke-direct {p0, p5, p6, p1}, Landroidx/media3/exoplayer/trackselection/o$b;->f(IZI)I

    .line 261
    move-result p1

    .line 262
    iput p1, p0, Landroidx/media3/exoplayer/trackselection/o$b;->e:I

    .line 264
    return-void
.end method

.method public static c(Ljava/util/List;Ljava/util/List;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$b;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$b;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/media3/exoplayer/trackselection/o$b;

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$b;

    .line 13
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$b;->d(Landroidx/media3/exoplayer/trackselection/o$b;)I

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static e(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[IZLcom/google/common/base/k0;I)Lcom/google/common/collect/k6;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/q4;",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "[IZ",
            "Lcom/google/common/base/k0<",
            "Landroidx/media3/common/m0;",
            ">;I)",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/trackselection/o$b;",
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
    new-instance v2, Landroidx/media3/exoplayer/trackselection/o$b;

    .line 13
    aget v7, p3, v5

    .line 15
    move v3, p0

    .line 16
    move-object v4, p1

    .line 17
    move-object v6, p2

    .line 18
    move v8, p4

    .line 19
    move-object/from16 v9, p5

    .line 21
    move/from16 v10, p6

    .line 23
    invoke-direct/range {v2 .. v10}, Landroidx/media3/exoplayer/trackselection/o$b;-><init>(ILandroidx/media3/common/q4;ILandroidx/media3/exoplayer/trackselection/o$e;IZLcom/google/common/base/k0;I)V

    .line 26
    invoke-virtual {v0, v2}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 29
    add-int/lit8 v5, v5, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private f(IZI)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->J0:Z

    .line 5
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->f:Z

    .line 15
    if-nez v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 19
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->C0:Z

    .line 21
    if-nez v0, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 26
    iget-object v2, v0, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 28
    iget v2, v2, Landroidx/media3/common/t4$b;->a:I

    .line 30
    const/4 v3, 0x2

    .line 31
    if-ne v2, v3, :cond_2

    .line 33
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 35
    invoke-static {v0, p1, v2}, Landroidx/media3/exoplayer/trackselection/o;->F(Landroidx/media3/exoplayer/trackselection/o$e;ILandroidx/media3/common/m0;)Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 41
    return v1

    .line 42
    :cond_2
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_4

    .line 48
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->f:Z

    .line 50
    if-eqz v0, :cond_4

    .line 52
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 54
    iget v0, v0, Landroidx/media3/common/m0;->j:I

    .line 56
    const/4 v1, -0x1

    .line 57
    if-eq v0, v1, :cond_4

    .line 59
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 61
    iget-boolean v1, v0, Landroidx/media3/common/t4;->G:Z

    .line 63
    if-nez v1, :cond_4

    .line 65
    iget-boolean v1, v0, Landroidx/media3/common/t4;->F:Z

    .line 67
    if-nez v1, :cond_4

    .line 69
    iget-boolean v1, v0, Landroidx/media3/exoplayer/trackselection/o$e;->L0:Z

    .line 71
    if-nez v1, :cond_3

    .line 73
    if-nez p2, :cond_4

    .line 75
    :cond_3
    iget-object p2, v0, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 77
    iget p2, p2, Landroidx/media3/common/t4$b;->a:I

    .line 79
    if-eq p2, v3, :cond_4

    .line 81
    and-int/2addr p1, p3

    .line 82
    if-eqz p1, :cond_4

    .line 84
    return v3

    .line 85
    :cond_4
    const/4 p1, 0x1

    .line 86
    return p1
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->e:I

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
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$b;->g(Landroidx/media3/exoplayer/trackselection/o$b;)Z

    .line 6
    move-result p1

    .line 7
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
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$b;->d(Landroidx/media3/exoplayer/trackselection/o$b;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(Landroidx/media3/exoplayer/trackselection/o$b;)I
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->i:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o;->D()Lcom/google/common/collect/z8;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o;->D()Lcom/google/common/collect/z8;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-static {}, Lcom/google/common/collect/n3;->n()Lcom/google/common/collect/n3;

    .line 25
    move-result-object v1

    .line 26
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->i:Z

    .line 28
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->i:Z

    .line 30
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 33
    move-result-object v1

    .line 34
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->k:I

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object v2

    .line 40
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->k:I

    .line 42
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v3

    .line 46
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v4}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 57
    move-result-object v1

    .line 58
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->j:I

    .line 60
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->j:I

    .line 62
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 65
    move-result-object v1

    .line 66
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->l:I

    .line 68
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->l:I

    .line 70
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 73
    move-result-object v1

    .line 74
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->m:I

    .line 76
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    move-result-object v2

    .line 80
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->m:I

    .line 82
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object v3

    .line 86
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v4}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 97
    move-result-object v1

    .line 98
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->r:Z

    .line 100
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->r:Z

    .line 102
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 105
    move-result-object v1

    .line 106
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->o:Z

    .line 108
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->o:Z

    .line 110
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 113
    move-result-object v1

    .line 114
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->p:I

    .line 116
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object v2

    .line 120
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->p:I

    .line 122
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    move-result-object v3

    .line 126
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v4}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 137
    move-result-object v1

    .line 138
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->q:I

    .line 140
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->q:I

    .line 142
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 145
    move-result-object v1

    .line 146
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->f:Z

    .line 148
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->f:Z

    .line 150
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 153
    move-result-object v1

    .line 154
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->v:I

    .line 156
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    move-result-object v2

    .line 160
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->v:I

    .line 162
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    move-result-object v3

    .line 166
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 169
    move-result-object v4

    .line 170
    invoke-virtual {v4}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 173
    move-result-object v4

    .line 174
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 177
    move-result-object v1

    .line 178
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 180
    iget-boolean v2, v2, Landroidx/media3/common/t4;->F:Z

    .line 182
    if-eqz v2, :cond_1

    .line 184
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->u:I

    .line 186
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    move-result-object v2

    .line 190
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->u:I

    .line 192
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    move-result-object v3

    .line 196
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o;->D()Lcom/google/common/collect/z8;

    .line 199
    move-result-object v4

    .line 200
    invoke-virtual {v4}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 203
    move-result-object v4

    .line 204
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 207
    move-result-object v1

    .line 208
    :cond_1
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->w:Z

    .line 210
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->w:Z

    .line 212
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 215
    move-result-object v1

    .line 216
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->x:Z

    .line 218
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->x:Z

    .line 220
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 223
    move-result-object v1

    .line 224
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->y:Z

    .line 226
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->y:Z

    .line 228
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 231
    move-result-object v1

    .line 232
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->s:I

    .line 234
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 237
    move-result-object v2

    .line 238
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->s:I

    .line 240
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    move-result-object v3

    .line 244
    invoke-virtual {v1, v2, v3, v0}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 247
    move-result-object v1

    .line 248
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->t:I

    .line 250
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    move-result-object v2

    .line 254
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->t:I

    .line 256
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    move-result-object v3

    .line 260
    invoke-virtual {v1, v2, v3, v0}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 263
    move-result-object v1

    .line 264
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->g:Ljava/lang/String;

    .line 266
    iget-object v3, p1, Landroidx/media3/exoplayer/trackselection/o$b;->g:Ljava/lang/String;

    .line 268
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    move-result v2

    .line 272
    if-eqz v2, :cond_2

    .line 274
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$b;->u:I

    .line 276
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    move-result-object v2

    .line 280
    iget p1, p1, Landroidx/media3/exoplayer/trackselection/o$b;->u:I

    .line 282
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    move-result-object p1

    .line 286
    invoke-virtual {v1, v2, p1, v0}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 289
    move-result-object v1

    .line 290
    :cond_2
    invoke-virtual {v1}, Lcom/google/common/collect/n3;->m()I

    .line 293
    move-result p1

    .line 294
    return p1
.end method

.method public g(Landroidx/media3/exoplayer/trackselection/o$b;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->F0:Z

    .line 5
    const/4 v1, -0x1

    .line 6
    if-nez v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 10
    iget v0, v0, Landroidx/media3/common/m0;->H:I

    .line 12
    if-eq v0, v1, :cond_3

    .line 14
    iget-object v2, p1, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 16
    iget v2, v2, Landroidx/media3/common/m0;->H:I

    .line 18
    if-ne v0, v2, :cond_3

    .line 20
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->n:Z

    .line 22
    if-nez v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 26
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 28
    if-eqz v0, :cond_3

    .line 30
    iget-object v2, p1, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 32
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 34
    invoke-static {v0, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 40
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->h:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 42
    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->E0:Z

    .line 44
    if-nez v2, :cond_2

    .line 46
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 48
    iget v2, v2, Landroidx/media3/common/m0;->I:I

    .line 50
    if-eq v2, v1, :cond_3

    .line 52
    iget-object v1, p1, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 54
    iget v1, v1, Landroidx/media3/common/m0;->I:I

    .line 56
    if-ne v2, v1, :cond_3

    .line 58
    :cond_2
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->G0:Z

    .line 60
    if-nez v0, :cond_4

    .line 62
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->w:Z

    .line 64
    iget-boolean v1, p1, Landroidx/media3/exoplayer/trackselection/o$b;->w:Z

    .line 66
    if-ne v0, v1, :cond_3

    .line 68
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$b;->x:Z

    .line 70
    iget-boolean p1, p1, Landroidx/media3/exoplayer/trackselection/o$b;->x:Z

    .line 72
    if-ne v0, p1, :cond_3

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    const/4 p1, 0x0

    .line 76
    return p1

    .line 77
    :cond_4
    :goto_0
    const/4 p1, 0x1

    .line 78
    return p1
.end method
