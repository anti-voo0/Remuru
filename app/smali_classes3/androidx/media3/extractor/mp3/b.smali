.class final Landroidx/media3/extractor/mp3/b;
.super Ljava/lang/Object;
.source "IndexSeeker.java"

# interfaces
.implements Landroidx/media3/extractor/mp3/i;


# static fields
.field static final e:J = 0x186a0L
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# instance fields
.field private final a:J

.field private final b:J

.field private final c:I

.field private final d:Landroidx/media3/extractor/n0;


# direct methods
.method public constructor <init>(JJJ)V
    .locals 12

    .prologue
    .line 1
    move-wide v0, p3

    .line 2
    move-wide/from16 v2, p5

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v6, Landroidx/media3/extractor/n0;

    .line 9
    const/4 v7, 0x1

    .line 10
    new-array v8, v7, [J

    .line 12
    const/4 v9, 0x0

    .line 13
    aput-wide v0, v8, v9

    .line 15
    const-wide/16 v10, 0x0

    .line 17
    new-array v7, v7, [J

    .line 19
    aput-wide v10, v7, v9

    .line 21
    invoke-direct {v6, v8, v7, p1, p2}, Landroidx/media3/extractor/n0;-><init>([J[JJ)V

    .line 24
    iput-object v6, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 26
    iput-wide v0, p0, Landroidx/media3/extractor/mp3/b;->a:J

    .line 28
    iput-wide v2, p0, Landroidx/media3/extractor/mp3/b;->b:J

    .line 30
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    cmp-long v6, p1, v6

    .line 37
    const v7, -0x7fffffff

    .line 40
    if-eqz v6, :cond_1

    .line 42
    sub-long/2addr v0, v2

    .line 43
    const-wide/16 v2, 0x8

    .line 45
    sget-object v6, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 47
    move-wide v4, p1

    .line 48
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 51
    move-result-wide v0

    .line 52
    cmp-long v2, v0, v10

    .line 54
    if-lez v2, :cond_0

    .line 56
    const-wide/32 v2, 0x7fffffff

    .line 59
    cmp-long v2, v0, v2

    .line 61
    if-gtz v2, :cond_0

    .line 63
    long-to-int v7, v0

    .line 64
    :cond_0
    iput v7, p0, Landroidx/media3/extractor/mp3/b;->c:I

    .line 66
    return-void

    .line 67
    :cond_1
    iput v7, p0, Landroidx/media3/extractor/mp3/b;->c:I

    .line 69
    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/n0;->a(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/n0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(J)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 3
    const-wide/32 v1, 0x186a0

    .line 6
    invoke-virtual {v0, p1, p2, v1, v2}, Landroidx/media3/extractor/n0;->l(JJ)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/extractor/n0;->d()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/b;->a:J

    .line 3
    return-wide v0
.end method

.method public h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp3/b;->b:J

    .line 3
    return-wide v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/b;->c:I

    .line 3
    return v0
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/extractor/n0;->k()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public l(JJ)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/extractor/mp3/b;->c(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 10
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/n0;->c(JJ)V

    .line 13
    return-void
.end method

.method m(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp3/b;->d:Landroidx/media3/extractor/n0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/n0;->m(J)V

    .line 6
    return-void
.end method
