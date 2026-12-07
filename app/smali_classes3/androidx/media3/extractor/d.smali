.class public final Landroidx/media3/extractor/d;
.super Ljava/lang/Object;
.source "AvcConfig.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:F

.field public final l:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;IIIIIIIIIFLjava/lang/String;)V
    .locals 0
    .param p12    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;IIIIIIIIIF",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/d;->a:Ljava/util/List;

    .line 6
    iput p2, p0, Landroidx/media3/extractor/d;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/extractor/d;->c:I

    .line 10
    iput p4, p0, Landroidx/media3/extractor/d;->d:I

    .line 12
    iput p5, p0, Landroidx/media3/extractor/d;->e:I

    .line 14
    iput p6, p0, Landroidx/media3/extractor/d;->f:I

    .line 16
    iput p7, p0, Landroidx/media3/extractor/d;->g:I

    .line 18
    iput p8, p0, Landroidx/media3/extractor/d;->h:I

    .line 20
    iput p9, p0, Landroidx/media3/extractor/d;->i:I

    .line 22
    iput p10, p0, Landroidx/media3/extractor/d;->j:I

    .line 24
    iput p11, p0, Landroidx/media3/extractor/d;->k:F

    .line 26
    iput-object p12, p0, Landroidx/media3/extractor/d;->l:Ljava/lang/String;

    .line 28
    return-void
.end method

.method private static a(Landroidx/media3/common/util/s0;)[B
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->c0()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0, v1, v0}, Landroidx/media3/common/util/m;->n([BII)[B

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static b(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/d;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x3

    .line 10
    and-int/2addr v0, v1

    .line 11
    add-int/lit8 v4, v0, 0x1

    .line 13
    if-eq v4, v1, :cond_3

    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 20
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 23
    move-result v0

    .line 24
    and-int/lit8 v0, v0, 0x1f

    .line 26
    const/4 v1, 0x0

    .line 27
    move v2, v1

    .line 28
    :goto_0
    if-ge v2, v0, :cond_0

    .line 30
    invoke-static {p0}, Landroidx/media3/extractor/d;->a(Landroidx/media3/common/util/s0;)[B

    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 43
    move-result v2

    .line 44
    move v5, v1

    .line 45
    :goto_1
    if-ge v5, v2, :cond_1

    .line 47
    invoke-static {p0}, Landroidx/media3/extractor/d;->a(Landroidx/media3/common/util/s0;)[B

    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    add-int/lit8 v5, v5, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    if-lez v0, :cond_2

    .line 59
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object p0

    .line 63
    check-cast p0, [B

    .line 65
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v0

    .line 69
    check-cast v0, [B

    .line 71
    sget-object v1, Landroidx/media3/container/h;->F:[B

    .line 73
    array-length v1, v1

    .line 74
    array-length p0, p0

    .line 75
    invoke-static {v0, v1, p0}, Landroidx/media3/container/h;->G([BII)Landroidx/media3/container/h$m;

    .line 78
    move-result-object p0

    .line 79
    iget v0, p0, Landroidx/media3/container/h$m;->f:I

    .line 81
    iget v1, p0, Landroidx/media3/container/h$m;->g:I

    .line 83
    iget v2, p0, Landroidx/media3/container/h$m;->i:I

    .line 85
    add-int/lit8 v2, v2, 0x8

    .line 87
    iget v5, p0, Landroidx/media3/container/h$m;->j:I

    .line 89
    add-int/lit8 v5, v5, 0x8

    .line 91
    iget v6, p0, Landroidx/media3/container/h$m;->q:I

    .line 93
    iget v7, p0, Landroidx/media3/container/h$m;->r:I

    .line 95
    iget v8, p0, Landroidx/media3/container/h$m;->s:I

    .line 97
    iget v9, p0, Landroidx/media3/container/h$m;->t:I

    .line 99
    iget v10, p0, Landroidx/media3/container/h$m;->h:F

    .line 101
    iget v11, p0, Landroidx/media3/container/h$m;->a:I

    .line 103
    iget v12, p0, Landroidx/media3/container/h$m;->b:I

    .line 105
    iget p0, p0, Landroidx/media3/container/h$m;->c:I

    .line 107
    invoke-static {v11, v12, p0}, Landroidx/media3/common/util/m;->g(III)Ljava/lang/String;

    .line 110
    move-result-object p0

    .line 111
    move v11, v8

    .line 112
    move v12, v9

    .line 113
    move v13, v10

    .line 114
    move v8, v5

    .line 115
    move v9, v6

    .line 116
    move v10, v7

    .line 117
    move v5, v0

    .line 118
    move v6, v1

    .line 119
    move v7, v2

    .line 120
    :goto_2
    move-object v14, p0

    .line 121
    goto :goto_3

    .line 122
    :cond_2
    const/4 v0, -0x1

    .line 123
    const/high16 v10, 0x3f800000    # 1.0f

    .line 125
    const/4 p0, 0x0

    .line 126
    const/16 v9, 0x10

    .line 128
    move v5, v0

    .line 129
    move v6, v5

    .line 130
    move v7, v6

    .line 131
    move v8, v7

    .line 132
    move v11, v8

    .line 133
    move v12, v9

    .line 134
    move v13, v10

    .line 135
    move v9, v11

    .line 136
    move v10, v9

    .line 137
    goto :goto_2

    .line 138
    :goto_3
    new-instance v2, Landroidx/media3/extractor/d;

    .line 140
    invoke-direct/range {v2 .. v14}, Landroidx/media3/extractor/d;-><init>(Ljava/util/List;IIIIIIIIIFLjava/lang/String;)V

    .line 143
    return-object v2

    .line 144
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 146
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 149
    throw p0
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 150
    :catch_0
    move-exception v0

    .line 151
    move-object p0, v0

    .line 152
    const-string v0, "Error parsing AVC config"

    .line 154
    invoke-static {v0, p0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 157
    move-result-object p0

    .line 158
    throw p0
.end method
