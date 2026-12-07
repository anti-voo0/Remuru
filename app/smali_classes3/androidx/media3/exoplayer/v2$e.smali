.class final Landroidx/media3/exoplayer/v2$e;
.super Ljava/lang/Object;
.source "ExoPlayerImpl.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/u;
.implements Landroidx/media3/exoplayer/video/spherical/a;
.implements Landroidx/media3/exoplayer/e5$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# static fields
.field public static final e:I = 0x7

.field public static final f:I = 0x8

.field public static final g:I = 0x2710


# instance fields
.field private a:Landroidx/media3/exoplayer/video/u;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Landroidx/media3/exoplayer/video/spherical/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/video/u;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/exoplayer/video/spherical/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/media3/exoplayer/v2$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(J[F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$e;->d:Landroidx/media3/exoplayer/video/spherical/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/video/spherical/a;->a(J[F)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$e;->b:Landroidx/media3/exoplayer/video/spherical/a;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/video/spherical/a;->a(J[F)V

    .line 15
    :cond_1
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$e;->d:Landroidx/media3/exoplayer/video/spherical/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/spherical/a;->c()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$e;->b:Landroidx/media3/exoplayer/video/spherical/a;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/spherical/a;->c()V

    .line 15
    :cond_1
    return-void
.end method

.method public j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 8
    .param p6    # Landroid/media/MediaFormat;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$e;->c:Landroidx/media3/exoplayer/video/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-wide v1, p1

    .line 6
    move-wide v3, p3

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/video/u;->j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 12
    move-object v7, v6

    .line 13
    move-object v6, v5

    .line 14
    move-wide v4, v3

    .line 15
    move-wide v2, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v2, p1

    .line 18
    move-wide v4, p3

    .line 19
    move-object v6, p5

    .line 20
    move-object v7, p6

    .line 21
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$e;->a:Landroidx/media3/exoplayer/video/u;

    .line 23
    if-eqz v1, :cond_1

    .line 25
    invoke-interface/range {v1 .. v7}, Landroidx/media3/exoplayer/video/u;->j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 28
    :cond_1
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x7

    .line 2
    if-eq p1, v0, :cond_3

    .line 4
    const/16 v0, 0x8

    .line 6
    if-eq p1, v0, :cond_2

    .line 8
    const/16 v0, 0x2710

    .line 10
    if-eq p1, v0, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    check-cast p2, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

    .line 15
    if-nez p2, :cond_1

    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$e;->c:Landroidx/media3/exoplayer/video/u;

    .line 20
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$e;->d:Landroidx/media3/exoplayer/video/spherical/a;

    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;->f()Landroidx/media3/exoplayer/video/u;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$e;->c:Landroidx/media3/exoplayer/video/u;

    .line 29
    invoke-virtual {p2}, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;->e()Landroidx/media3/exoplayer/video/spherical/a;

    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$e;->d:Landroidx/media3/exoplayer/video/spherical/a;

    .line 35
    return-void

    .line 36
    :cond_2
    check-cast p2, Landroidx/media3/exoplayer/video/spherical/a;

    .line 38
    iput-object p2, p0, Landroidx/media3/exoplayer/v2$e;->b:Landroidx/media3/exoplayer/video/spherical/a;

    .line 40
    return-void

    .line 41
    :cond_3
    check-cast p2, Landroidx/media3/exoplayer/video/u;

    .line 43
    iput-object p2, p0, Landroidx/media3/exoplayer/v2$e;->a:Landroidx/media3/exoplayer/video/u;

    .line 45
    return-void
.end method
