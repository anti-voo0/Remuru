.class final Landroidx/media3/exoplayer/source/j$c;
.super Landroidx/media3/exoplayer/source/a;
.source "ConcatenatingMediaSource.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/media3/exoplayer/source/j$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    return-void
.end method


# virtual methods
.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public b()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/source/j;->F0()Landroidx/media3/common/z0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected o0(Landroidx/media3/datasource/m1;)V
    .locals 0
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method protected q0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
