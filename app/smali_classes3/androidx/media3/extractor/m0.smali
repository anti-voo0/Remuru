.class public final Landroidx/media3/extractor/m0;
.super Ljava/lang/Object;
.source "Id3Peeker.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/util/s0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 6
    const/16 v1, 0xa

    .line 8
    invoke-direct {v0, v1}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 11
    iput-object v0, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 13
    return-void
.end method

.method private c(Landroidx/media3/extractor/t;I)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :cond_0
    rem-int/lit8 v2, v1, 0xa

    .line 5
    add-int/lit8 v3, v2, 0xa

    .line 7
    const/16 v4, 0xa

    .line 9
    if-nez v2, :cond_1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    iget-object v5, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 15
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->f()[B

    .line 18
    move-result-object v5

    .line 19
    iget-object v6, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 21
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 24
    move-result-object v6

    .line 25
    const/16 v7, 0x9

    .line 27
    invoke-static {v5, v4, v6, v0, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    :cond_1
    const/4 v5, 0x1

    .line 31
    if-nez v1, :cond_2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move v4, v5

    .line 35
    :goto_0
    :try_start_0
    iget-object v6, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 37
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 40
    move-result-object v6

    .line 41
    sub-int v7, v3, v4

    .line 43
    invoke-interface {p1, v6, v7, v4}, Landroidx/media3/extractor/t;->j([BII)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    iget-object v4, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 48
    invoke-virtual {v4, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 51
    iget-object v2, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 53
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 56
    iget-object v2, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 58
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->s()I

    .line 61
    move-result v2

    .line 62
    const v3, 0x494433

    .line 65
    if-ne v2, v3, :cond_3

    .line 67
    return v5

    .line 68
    :cond_3
    iget-object v2, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 70
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->q()I

    .line 73
    move-result v2

    .line 74
    invoke-static {v2}, Landroidx/media3/extractor/o0;->j(I)I

    .line 77
    move-result v2

    .line 78
    const/4 v3, -0x1

    .line 79
    if-eq v2, v3, :cond_4

    .line 81
    return v0

    .line 82
    :cond_4
    if-nez v1, :cond_5

    .line 84
    iget-object v2, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 86
    const/16 v3, 0x14

    .line 88
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/s0;->d(I)V

    .line 91
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 93
    if-le v1, p2, :cond_0

    .line 95
    :catch_0
    return v0
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/t;Landroidx/media3/extractor/metadata/id3/h$a;)Landroidx/media3/common/g1;
    .locals 1
    .param p2    # Landroidx/media3/extractor/metadata/id3/h$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/l;
        replacement = "this.peekId3Data(input, id3FramePredicate, /* maxTagPeekBytes= */ 0)"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/extractor/m0;->b(Landroidx/media3/extractor/t;Landroidx/media3/extractor/metadata/id3/h$a;I)Landroidx/media3/common/g1;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public b(Landroidx/media3/extractor/t;Landroidx/media3/extractor/metadata/id3/h$a;I)Landroidx/media3/common/g1;
    .locals 8
    .param p2    # Landroidx/media3/extractor/metadata/id3/h$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v0

    .line 4
    :goto_0
    invoke-direct {p0, p1, p3}, Landroidx/media3/extractor/m0;->c(Landroidx/media3/extractor/t;I)Z

    .line 7
    move-result v3

    .line 8
    if-eqz v3, :cond_1

    .line 10
    iget-object v3, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 12
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->g()I

    .line 15
    move-result v3

    .line 16
    iget-object v4, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 18
    const/4 v5, 0x6

    .line 19
    invoke-virtual {v4, v5}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 22
    iget-object v4, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 24
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->T()I

    .line 27
    move-result v4

    .line 28
    add-int/lit8 v5, v4, 0xa

    .line 30
    if-nez v1, :cond_0

    .line 32
    new-array v1, v5, [B

    .line 34
    iget-object v6, p0, Landroidx/media3/extractor/m0;->a:Landroidx/media3/common/util/s0;

    .line 36
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 39
    move-result-object v6

    .line 40
    const/16 v7, 0xa

    .line 42
    invoke-static {v6, v3, v1, v0, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 45
    invoke-interface {p1, v1, v7, v4}, Landroidx/media3/extractor/t;->j([BII)V

    .line 48
    new-instance v3, Landroidx/media3/extractor/metadata/id3/h;

    .line 50
    invoke-direct {v3, p2}, Landroidx/media3/extractor/metadata/id3/h;-><init>(Landroidx/media3/extractor/metadata/id3/h$a;)V

    .line 53
    invoke-virtual {v3, v1, v5}, Landroidx/media3/extractor/metadata/id3/h;->e([BI)Landroidx/media3/common/g1;

    .line 56
    move-result-object v1

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    invoke-interface {p1, v4}, Landroidx/media3/extractor/t;->q(I)V

    .line 61
    :goto_1
    add-int/2addr v2, v5

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 66
    invoke-interface {p1, v2}, Landroidx/media3/extractor/t;->q(I)V

    .line 69
    return-object v1
.end method
