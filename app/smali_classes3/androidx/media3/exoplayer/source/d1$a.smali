.class final Landroidx/media3/exoplayer/source/d1$a;
.super Landroidx/media3/exoplayer/trackselection/x;
.source "MergingMediaPeriod.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/d1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final d:Landroidx/media3/common/q4;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/trackselection/v;Landroidx/media3/common/q4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/x;-><init>(Landroidx/media3/exoplayer/trackselection/v;)V

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 6
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/trackselection/x;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    instance-of v0, p1, Landroidx/media3/exoplayer/source/d1$a;

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast p1, Landroidx/media3/exoplayer/source/d1$a;

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 16
    iget-object p1, p1, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/media3/common/q4;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/trackselection/x;->hashCode()I

    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 9
    invoke-virtual {v1}, Landroidx/media3/common/q4;->hashCode()I

    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v0

    .line 14
    return v1
.end method

.method public i()Landroidx/media3/common/q4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 3
    return-object v0
.end method

.method public n()Landroidx/media3/common/m0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/x;->w()Landroidx/media3/exoplayer/trackselection/v;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/media3/exoplayer/trackselection/v;->m()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public p(Landroidx/media3/common/m0;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/x;->w()Landroidx/media3/exoplayer/trackselection/v;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 7
    invoke-virtual {v1, p1}, Landroidx/media3/common/q4;->d(Landroidx/media3/common/m0;)I

    .line 10
    move-result p1

    .line 11
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/trackselection/b0;->h(I)I

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public q(I)Landroidx/media3/common/m0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/d1$a;->d:Landroidx/media3/common/q4;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/x;->w()Landroidx/media3/exoplayer/trackselection/v;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1, p1}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
