.class public final Landroidx/media3/exoplayer/source/c;
.super Ljava/lang/Object;
.source "BundledExtractorsAdapter.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/e1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/x;

.field private b:Landroidx/media3/extractor/s;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroidx/media3/extractor/t;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/c;->a:Landroidx/media3/extractor/x;

    .line 6
    return-void
.end method

.method public static synthetic g(Landroidx/media3/extractor/s;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/extractor/s;->b()Landroidx/media3/extractor/s;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/s;->a(JJ)V

    .line 9
    return-void
.end method

.method public b(Landroidx/media3/common/b0;Landroid/net/Uri;Ljava/util/Map;JJLandroidx/media3/extractor/u;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/b0;",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;JJ",
            "Landroidx/media3/extractor/u;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Landroidx/media3/extractor/k;

    .line 3
    move-object v2, p1

    .line 4
    move-wide v3, p4

    .line 5
    move-wide v5, p6

    .line 6
    invoke-direct/range {v1 .. v6}, Landroidx/media3/extractor/k;-><init>(Landroidx/media3/common/b0;JJ)V

    .line 9
    iput-object v1, p0, Landroidx/media3/exoplayer/source/c;->c:Landroidx/media3/extractor/t;

    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/c;->a:Landroidx/media3/extractor/x;

    .line 18
    invoke-interface {p1, p2, p3}, Landroidx/media3/extractor/x;->d(Landroid/net/Uri;Ljava/util/Map;)[Landroidx/media3/extractor/s;

    .line 21
    move-result-object p1

    .line 22
    array-length p3, p1

    .line 23
    invoke-static {p3}, Lcom/google/common/collect/k6;->t(I)Lcom/google/common/collect/k6$a;

    .line 26
    move-result-object p3

    .line 27
    array-length p4, p1

    .line 28
    const/4 p5, 0x1

    .line 29
    const/4 p6, 0x0

    .line 30
    if-ne p4, p5, :cond_1

    .line 32
    aget-object p1, p1, p6

    .line 34
    iput-object p1, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 36
    goto/16 :goto_7

    .line 38
    :cond_1
    array-length p4, p1

    .line 39
    move p7, p6

    .line 40
    :goto_0
    if-ge p7, p4, :cond_7

    .line 42
    aget-object v0, p1, p7

    .line 44
    :try_start_0
    invoke-interface {v0, v1}, Landroidx/media3/extractor/s;->e(Landroidx/media3/extractor/t;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 50
    iput-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->o()V

    .line 55
    goto :goto_6

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p1, v0

    .line 58
    goto :goto_3

    .line 59
    :cond_2
    :try_start_1
    invoke-interface {v0}, Landroidx/media3/extractor/s;->c()Ljava/util/List;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p3, v0}, Lcom/google/common/collect/k6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/k6$a;
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 68
    if-nez v0, :cond_4

    .line 70
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->getPosition()J

    .line 73
    move-result-wide v5

    .line 74
    cmp-long v0, v5, v3

    .line 76
    if-nez v0, :cond_3

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move v0, p6

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    move v0, p5

    .line 82
    :goto_2
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 85
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->o()V

    .line 88
    goto :goto_5

    .line 89
    :goto_3
    iget-object p2, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 91
    if-nez p2, :cond_6

    .line 93
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->getPosition()J

    .line 96
    move-result-wide p2

    .line 97
    cmp-long p2, p2, v3

    .line 99
    if-nez p2, :cond_5

    .line 101
    goto :goto_4

    .line 102
    :cond_5
    move p5, p6

    .line 103
    :cond_6
    :goto_4
    invoke-static {p5}, Lcom/google/common/base/j0;->g0(Z)V

    .line 106
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->o()V

    .line 109
    throw p1

    .line 110
    :catch_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 112
    if-nez v0, :cond_4

    .line 114
    invoke-virtual {v1}, Landroidx/media3/extractor/k;->getPosition()J

    .line 117
    move-result-wide v5

    .line 118
    cmp-long v0, v5, v3

    .line 120
    if-nez v0, :cond_3

    .line 122
    goto :goto_1

    .line 123
    :goto_5
    add-int/lit8 p7, p7, 0x1

    .line 125
    goto :goto_0

    .line 126
    :cond_7
    :goto_6
    iget-object p4, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 128
    if-eqz p4, :cond_8

    .line 130
    :goto_7
    iget-object p1, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 132
    invoke-interface {p1, p8}, Landroidx/media3/extractor/s;->f(Landroidx/media3/extractor/u;)V

    .line 135
    return-void

    .line 136
    :cond_8
    new-instance p4, Landroidx/media3/exoplayer/source/UnrecognizedInputFormatException;

    .line 138
    new-instance p5, Ljava/lang/StringBuilder;

    .line 140
    const-string p6, "None of the available extractors ("

    .line 142
    invoke-direct {p5, p6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    const-string p6, ", "

    .line 147
    invoke-static {p6}, Lcom/google/common/base/a0;->p(Ljava/lang/String;)Lcom/google/common/base/a0;

    .line 150
    move-result-object p6

    .line 151
    invoke-static {p1}, Lcom/google/common/collect/k6;->E([Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 154
    move-result-object p1

    .line 155
    new-instance p7, Landroidx/media3/exoplayer/source/b;

    .line 157
    invoke-direct {p7}, Ljava/lang/Object;-><init>()V

    .line 160
    invoke-static {p1, p7}, Lcom/google/common/collect/w7;->D(Ljava/util/List;Lcom/google/common/base/t;)Ljava/util/List;

    .line 163
    move-result-object p1

    .line 164
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p6, p1}, Lcom/google/common/base/a0;->m(Ljava/util/Iterator;)Ljava/lang/String;

    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    const-string p1, ") could read the stream."

    .line 177
    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    invoke-virtual {p3}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 190
    move-result-object p3

    .line 191
    invoke-direct {p4, p1, p2, p3}, Landroidx/media3/exoplayer/source/UnrecognizedInputFormatException;-><init>(Ljava/lang/String;Landroid/net/Uri;Ljava/util/List;)V

    .line 194
    throw p4
.end method

.method public c()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->c:Landroidx/media3/extractor/t;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/extractor/t;->getPosition()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, -0x1

    .line 12
    return-wide v0
.end method

.method public d()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/extractor/s;->b()Landroidx/media3/extractor/s;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return-object v0
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {v0}, Landroidx/media3/extractor/s;->b()Landroidx/media3/extractor/s;

    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Landroidx/media3/extractor/mp3/g;

    .line 12
    if-eqz v1, :cond_1

    .line 14
    check-cast v0, Landroidx/media3/extractor/mp3/g;

    .line 16
    invoke-virtual {v0}, Landroidx/media3/extractor/mp3/g;->m()V

    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public f(Landroidx/media3/extractor/q0;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/source/c;->c:Landroidx/media3/extractor/t;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-interface {v0, v1, p1}, Landroidx/media3/extractor/s;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public release()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/media3/extractor/s;->release()V

    .line 9
    iput-object v1, p0, Landroidx/media3/exoplayer/source/c;->b:Landroidx/media3/extractor/s;

    .line 11
    :cond_0
    iput-object v1, p0, Landroidx/media3/exoplayer/source/c;->c:Landroidx/media3/extractor/t;

    .line 13
    return-void
.end method
