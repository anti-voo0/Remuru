.class final Landroidx/media3/extractor/text/f;
.super Ljava/lang/Object;
.source "CuesWithTimingSubtitle.java"

# interfaces
.implements Landroidx/media3/extractor/text/j;


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Lcom/google/common/collect/z8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/z8<",
            "Landroidx/media3/extractor/text/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/text/a;",
            ">;>;"
        }
    .end annotation
.end field

.field private final b:[J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "CuesWithTimingSubtitle"

    sput-object v0, Landroidx/media3/extractor/text/f;->c:Ljava/lang/String;

    .line 1
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/media3/extractor/text/e;

    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    invoke-virtual {v0, v1}, Lcom/google/common/collect/z8;->k0(Lcom/google/common/base/t;)Lcom/google/common/collect/z8;

    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Landroidx/media3/extractor/text/f;->d:Lcom/google/common/collect/z8;

    .line 16
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/text/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    if-ne v3, v4, :cond_1

    .line 20
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v3

    .line 24
    invoke-static {v3}, Lcom/google/common/collect/o7;->J(Ljava/util/Iterator;)Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/media3/extractor/text/d;

    .line 30
    iget-wide v7, v3, Landroidx/media3/extractor/text/d;->b:J

    .line 32
    invoke-static {v7, v8}, Landroidx/media3/extractor/text/f;->g(J)J

    .line 35
    move-result-wide v7

    .line 36
    iget-wide v9, v3, Landroidx/media3/extractor/text/d;->c:J

    .line 38
    cmp-long v5, v9, v5

    .line 40
    if-nez v5, :cond_0

    .line 42
    iget-object v1, v3, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 44
    invoke-static {v1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 47
    move-result-object v1

    .line 48
    iput-object v1, v0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 50
    new-array v1, v4, [J

    .line 52
    aput-wide v7, v1, v2

    .line 54
    iput-object v1, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 56
    return-void

    .line 57
    :cond_0
    iget-object v5, v3, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 59
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 62
    move-result-object v6

    .line 63
    invoke-static {v5, v6}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 66
    move-result-object v5

    .line 67
    iput-object v5, v0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 69
    iget-wide v5, v3, Landroidx/media3/extractor/text/d;->c:J

    .line 71
    add-long/2addr v5, v7

    .line 72
    new-array v1, v1, [J

    .line 74
    aput-wide v7, v1, v2

    .line 76
    aput-wide v5, v1, v4

    .line 78
    iput-object v1, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 80
    return-void

    .line 81
    :cond_1
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 84
    move-result v3

    .line 85
    mul-int/2addr v3, v1

    .line 86
    new-array v1, v3, [J

    .line 88
    iput-object v1, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 90
    const-wide v7, 0x7fffffffffffffffL

    .line 95
    invoke-static {v1, v7, v8}, Ljava/util/Arrays;->fill([JJ)V

    .line 98
    new-instance v1, Ljava/util/ArrayList;

    .line 100
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 103
    sget-object v3, Landroidx/media3/extractor/text/f;->d:Lcom/google/common/collect/z8;

    .line 105
    move-object/from16 v7, p1

    .line 107
    invoke-static {v3, v7}, Lcom/google/common/collect/k6;->i0(Ljava/util/Comparator;Ljava/lang/Iterable;)Lcom/google/common/collect/k6;

    .line 110
    move-result-object v3

    .line 111
    move v7, v2

    .line 112
    :goto_0
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    .line 115
    move-result v8

    .line 116
    if-ge v2, v8, :cond_6

    .line 118
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object v8

    .line 122
    check-cast v8, Landroidx/media3/extractor/text/d;

    .line 124
    iget-wide v9, v8, Landroidx/media3/extractor/text/d;->b:J

    .line 126
    invoke-static {v9, v10}, Landroidx/media3/extractor/text/f;->g(J)J

    .line 129
    move-result-wide v9

    .line 130
    iget-wide v11, v8, Landroidx/media3/extractor/text/d;->c:J

    .line 132
    add-long/2addr v11, v9

    .line 133
    if-eqz v7, :cond_4

    .line 135
    iget-object v13, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 137
    add-int/lit8 v14, v7, -0x1

    .line 139
    aget-wide v15, v13, v14

    .line 141
    cmp-long v13, v15, v9

    .line 143
    if-gez v13, :cond_2

    .line 145
    goto :goto_1

    .line 146
    :cond_2
    cmp-long v13, v15, v9

    .line 148
    if-nez v13, :cond_3

    .line 150
    invoke-virtual {v1, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 153
    move-result-object v13

    .line 154
    check-cast v13, Lcom/google/common/collect/k6;

    .line 156
    invoke-virtual {v13}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 159
    move-result v13

    .line 160
    if-eqz v13, :cond_3

    .line 162
    iget-object v9, v8, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 164
    invoke-virtual {v1, v14, v9}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 167
    goto :goto_2

    .line 168
    :cond_3
    const-string v13, "CuesWithTimingSubtitle"

    .line 170
    const-string v15, "Truncating unsupported overlapping cues."

    .line 172
    invoke-static {v13, v15}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 175
    iget-object v13, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 177
    aput-wide v9, v13, v14

    .line 179
    iget-object v9, v8, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 181
    invoke-virtual {v1, v14, v9}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 184
    goto :goto_2

    .line 185
    :cond_4
    :goto_1
    iget-object v13, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 187
    add-int/lit8 v14, v7, 0x1

    .line 189
    aput-wide v9, v13, v7

    .line 191
    iget-object v7, v8, Landroidx/media3/extractor/text/d;->a:Lcom/google/common/collect/k6;

    .line 193
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    move v7, v14

    .line 197
    :goto_2
    iget-wide v8, v8, Landroidx/media3/extractor/text/d;->c:J

    .line 199
    cmp-long v8, v8, v5

    .line 201
    if-eqz v8, :cond_5

    .line 203
    iget-object v8, v0, Landroidx/media3/extractor/text/f;->b:[J

    .line 205
    add-int/lit8 v9, v7, 0x1

    .line 207
    aput-wide v11, v8, v7

    .line 209
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 212
    move-result-object v7

    .line 213
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    move v7, v9

    .line 217
    :cond_5
    add-int/2addr v2, v4

    .line 218
    goto :goto_0

    .line 219
    :cond_6
    invoke-static {v1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 222
    move-result-object v1

    .line 223
    iput-object v1, v0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 225
    return-void
.end method

.method public static synthetic e(Landroidx/media3/extractor/text/d;)Ljava/lang/Comparable;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/text/d;->b:J

    .line 3
    invoke-static {v0, v1}, Landroidx/media3/extractor/text/f;->g(J)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static g(J)J
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p0, v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const-wide/16 p0, 0x0

    .line 12
    :cond_0
    return-wide p0
.end method


# virtual methods
.method public a(I)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/text/f;->b:[J

    .line 17
    aget-wide v1, v0, p1

    .line 19
    return-wide v1
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(J)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/f;->b:[J

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/r1;->j([JJZZ)I

    .line 7
    move-result p1

    .line 8
    iget-object p2, p0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 10
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->size()I

    .line 13
    move-result p2

    .line 14
    if-ge p1, p2, :cond_0

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public bridge synthetic d(J)Ljava/util/List;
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
    invoke-virtual {p0, p1, p2}, Landroidx/media3/extractor/text/f;->f(J)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(J)Lcom/google/common/collect/k6;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/text/a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/f;->b:[J

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v0, p1, p2, v1, v2}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 8
    move-result p1

    .line 9
    const/4 p2, -0x1

    .line 10
    if-ne p1, p2, :cond_0

    .line 12
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object p2, p0, Landroidx/media3/extractor/text/f;->a:Lcom/google/common/collect/k6;

    .line 19
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/google/common/collect/k6;

    .line 25
    return-object p1
.end method
