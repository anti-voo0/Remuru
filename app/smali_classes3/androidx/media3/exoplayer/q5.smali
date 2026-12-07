.class public final Landroidx/media3/exoplayer/q5;
.super Ljava/lang/Object;
.source "StandaloneMediaClock.java"

# interfaces
.implements Landroidx/media3/exoplayer/x3;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/util/k;

.field private b:Z

.field private c:J

.field private d:J

.field private e:Landroidx/media3/common/l1;


# direct methods
.method public constructor <init>(Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/q5;->a:Landroidx/media3/common/util/k;

    .line 6
    sget-object p1, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/q5;->e:Landroidx/media3/common/l1;

    .line 10
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/q5;->c:J

    .line 3
    iget-boolean p1, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/q5;->a:Landroidx/media3/common/util/k;

    .line 9
    invoke-interface {p1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 12
    move-result-wide p1

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/q5;->d:J

    .line 15
    :cond_0
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/q5;->a:Landroidx/media3/common/util/k;

    .line 7
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/q5;->d:J

    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 16
    :cond_0
    return-void
.end method

.method public c(Landroidx/media3/common/l1;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/q5;->j()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/q5;->a(J)V

    .line 12
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/q5;->e:Landroidx/media3/common/l1;

    .line 14
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/q5;->e:Landroidx/media3/common/l1;

    .line 3
    return-object v0
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/q5;->j()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/q5;->a(J)V

    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 15
    :cond_0
    return-void
.end method

.method public j()J
    .locals 7

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/q5;->c:J

    .line 3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/q5;->b:Z

    .line 5
    if-eqz v2, :cond_1

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/q5;->a:Landroidx/media3/common/util/k;

    .line 9
    invoke-interface {v2}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 12
    move-result-wide v2

    .line 13
    iget-wide v4, p0, Landroidx/media3/exoplayer/q5;->d:J

    .line 15
    sub-long/2addr v2, v4

    .line 16
    iget-object v4, p0, Landroidx/media3/exoplayer/q5;->e:Landroidx/media3/common/l1;

    .line 18
    iget v5, v4, Landroidx/media3/common/l1;->a:F

    .line 20
    const/high16 v6, 0x3f800000    # 1.0f

    .line 22
    cmpl-float v5, v5, v6

    .line 24
    if-nez v5, :cond_0

    .line 26
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 29
    move-result-wide v2

    .line 30
    :goto_0
    add-long/2addr v2, v0

    .line 31
    return-wide v2

    .line 32
    :cond_0
    invoke-virtual {v4, v2, v3}, Landroidx/media3/common/l1;->b(J)J

    .line 35
    move-result-wide v2

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-wide v0
.end method
