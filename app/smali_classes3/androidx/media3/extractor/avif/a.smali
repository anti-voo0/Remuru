.class public final Landroidx/media3/extractor/avif/a;
.super Ljava/lang/Object;
.source "AvifExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final f:I = 0x66747970

.field private static final g:I = 0x61766966

.field private static final h:I = 0x4


# instance fields
.field private final d:Landroidx/media3/common/util/s0;

.field private final e:Landroidx/media3/extractor/u0;


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 10
    iput-object v0, p0, Landroidx/media3/extractor/avif/a;->d:Landroidx/media3/common/util/s0;

    .line 12
    new-instance v0, Landroidx/media3/extractor/u0;

    .line 14
    const/4 v1, -0x1

    .line 15
    const-string v2, "image/avif"

    .line 17
    invoke-direct {v0, v1, v1, v2}, Landroidx/media3/extractor/u0;-><init>(IILjava/lang/String;)V

    .line 20
    iput-object v0, p0, Landroidx/media3/extractor/avif/a;->e:Landroidx/media3/extractor/u0;

    .line 22
    return-void
.end method

.method private g(Landroidx/media3/extractor/t;I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/avif/a;->d:Landroidx/media3/common/util/s0;

    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 7
    iget-object v0, p0, Landroidx/media3/extractor/avif/a;->d:Landroidx/media3/common/util/s0;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 12
    move-result-object v0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-interface {p1, v0, v2, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 17
    iget-object p1, p0, Landroidx/media3/extractor/avif/a;->d:Landroidx/media3/common/util/s0;

    .line 19
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->W()J

    .line 22
    move-result-wide v0

    .line 23
    int-to-long p1, p2

    .line 24
    cmp-long p1, v0, p1

    .line 26
    if-nez p1, :cond_0

    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    return v2
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/avif/a;->e:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/u0;->a(JJ)V

    .line 6
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/avif/a;->e:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/u0;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->q(I)V

    .line 5
    const v0, 0x66747970

    .line 8
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/avif/a;->g(Landroidx/media3/extractor/t;I)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const v0, 0x61766966

    .line 17
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/avif/a;->g(Landroidx/media3/extractor/t;I)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/avif/a;->e:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/extractor/u0;->f(Landroidx/media3/extractor/u;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
