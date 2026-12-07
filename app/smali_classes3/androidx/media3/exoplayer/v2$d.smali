.class final Landroidx/media3/exoplayer/v2$d;
.super Ljava/lang/Object;
.source "ExoPlayerImpl.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/r0;
.implements Landroidx/media3/exoplayer/audio/f0;
.implements Landroidx/media3/exoplayer/text/h;
.implements Landroidx/media3/exoplayer/metadata/b;
.implements Landroid/view/SurfaceHolder$Callback;
.implements Landroid/view/TextureView$SurfaceTextureListener;
.implements Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView$b;
.implements Landroidx/media3/common/audio/c$c;
.implements Landroidx/media3/exoplayer/f6$b;
.implements Landroidx/media3/exoplayer/ExoPlayer$a;
.implements Landroidx/media3/common/util/y0$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/v2;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/v2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/v2$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/v2$d;-><init>(Landroidx/media3/exoplayer/v2;)V

    return-void
.end method

.method public static synthetic K(IZLandroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p2, p0, p1}, Landroidx/media3/common/m1$g;->G(IZ)V

    .line 4
    return-void
.end method

.method public static synthetic L(Landroidx/media3/common/e0;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->S(Landroidx/media3/common/e0;)V

    .line 4
    return-void
.end method

.method public static synthetic M(ILjava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic N(Landroidx/media3/common/g1;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->z(Landroidx/media3/common/g1;)V

    .line 4
    return-void
.end method

.method public static synthetic O(Landroidx/media3/common/b5;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->a(Landroidx/media3/common/b5;)V

    .line 4
    return-void
.end method

.method public static synthetic P(ILjava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic Q(Landroidx/media3/exoplayer/v2$d;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v2;->P3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/f1;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->I(Landroidx/media3/common/f1;)V

    .line 10
    return-void
.end method

.method public static synthetic R(Landroidx/media3/common/text/e;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->x(Landroidx/media3/common/text/e;)V

    .line 4
    return-void
.end method

.method public static synthetic S(ZLandroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->e(Z)V

    .line 4
    return-void
.end method

.method public static synthetic T(Ljava/util/List;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->s(Ljava/util/List;)V

    .line 4
    return-void
.end method


# virtual methods
.method public A(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->A3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/analytics/a;->A(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 15
    return-void
.end method

.method public B(Landroidx/media3/exoplayer/e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->B(Landroidx/media3/exoplayer/e;)V

    .line 10
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->A3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 18
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->g4(Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/e;)Landroidx/media3/exoplayer/e;

    .line 21
    return-void
.end method

.method public C(IJJ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v1

    .line 7
    move v2, p1

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/analytics/a;->C(IJJ)V

    .line 13
    return-void
.end method

.method public D(Landroidx/media3/common/util/StuckPlayerException;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    const/16 v1, 0x3eb

    .line 5
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/ExoPlaybackException;->q(Ljava/lang/RuntimeException;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->b4(Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/ExoPlaybackException;)V

    .line 12
    return-void
.end method

.method public F(Z)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->a4(Landroidx/media3/exoplayer/v2;)V

    .line 6
    return-void
.end method

.method public G(I)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->W3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/f6;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->X3(Landroidx/media3/exoplayer/f6;)Landroidx/media3/common/e0;

    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->Y3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/e0;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Landroidx/media3/common/e0;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 25
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->Z3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/e0;)Landroidx/media3/common/e0;

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 30
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Landroidx/media3/exoplayer/f3;

    .line 36
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/f3;-><init>(Landroidx/media3/common/e0;)V

    .line 39
    const/16 p1, 0x1d

    .line 41
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 44
    :cond_0
    return-void
.end method

.method public H(Landroid/view/Surface;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->S3(Landroidx/media3/exoplayer/v2;Ljava/lang/Object;)V

    .line 7
    return-void
.end method

.method public I(Landroid/view/Surface;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->S3(Landroidx/media3/exoplayer/v2;Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public J(IZ)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/g3;

    .line 9
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/g3;-><init>(IZ)V

    .line 12
    const/16 p1, 0x1e

    .line 14
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 17
    return-void
.end method

.method public a(Landroidx/media3/common/b5;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->B3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/b5;)Landroidx/media3/common/b5;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Landroidx/media3/exoplayer/e3;

    .line 14
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/e3;-><init>(Landroidx/media3/common/b5;)V

    .line 17
    const/16 p1, 0x19

    .line 19
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 22
    return-void
.end method

.method public b(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->I3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/g;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/y2;

    .line 9
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/y2;-><init>(I)V

    .line 12
    new-instance v2, Landroidx/media3/exoplayer/z2;

    .line 14
    invoke-direct {v2, p1}, Landroidx/media3/exoplayer/z2;-><init>(I)V

    .line 17
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 20
    return-void
.end method

.method public c(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->c(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 10
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->d(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 10
    return-void
.end method

.method public e(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->G3(Landroidx/media3/exoplayer/v2;)Z

    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 12
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->H3(Landroidx/media3/exoplayer/v2;Z)Z

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 17
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Landroidx/media3/exoplayer/c3;

    .line 23
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/c3;-><init>(Z)V

    .line 26
    const/16 p1, 0x17

    .line 28
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 31
    return-void
.end method

.method public f(Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->f(Ljava/lang/Exception;)V

    .line 10
    return-void
.end method

.method public g(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->g(Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->h(Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public i(Ljava/lang/String;JJ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v1

    .line 7
    move-object v2, p1

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/analytics/a;->i(Ljava/lang/String;JJ)V

    .line 13
    return-void
.end method

.method public j(Landroidx/media3/exoplayer/e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->E3(Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/e;)Landroidx/media3/exoplayer/e;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->j(Landroidx/media3/exoplayer/e;)V

    .line 15
    return-void
.end method

.method public k(Landroidx/media3/exoplayer/e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->g4(Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/e;)Landroidx/media3/exoplayer/e;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->k(Landroidx/media3/exoplayer/e;)V

    .line 15
    return-void
.end method

.method public l(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->F3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/analytics/a;->l(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 15
    return-void
.end method

.method public m(Landroidx/media3/exoplayer/e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->m(Landroidx/media3/exoplayer/e;)V

    .line 10
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->F3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 18
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->E3(Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/e;)Landroidx/media3/exoplayer/e;

    .line 21
    return-void
.end method

.method public n(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/analytics/a;->n(IJ)V

    .line 10
    return-void
.end method

.method public o(Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->o(Ljava/lang/Exception;)V

    .line 10
    return-void
.end method

.method public onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->U3(Landroidx/media3/exoplayer/v2;Landroid/graphics/SurfaceTexture;)V

    .line 6
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {p1, p2, p3}, Landroidx/media3/exoplayer/v2;->T3(Landroidx/media3/exoplayer/v2;II)V

    .line 11
    return-void
.end method

.method public onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->S3(Landroidx/media3/exoplayer/v2;Ljava/lang/Object;)V

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {p1, v0, v0}, Landroidx/media3/exoplayer/v2;->T3(Landroidx/media3/exoplayer/v2;II)V

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1
.end method

.method public onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {p1, p2, p3}, Landroidx/media3/exoplayer/v2;->T3(Landroidx/media3/exoplayer/v2;II)V

    .line 6
    return-void
.end method

.method public onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public p(JI)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/analytics/a;->p(JI)V

    .line 10
    return-void
.end method

.method public q(Ljava/lang/String;JJ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v1

    .line 7
    move-object v2, p1

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/analytics/a;->q(Ljava/lang/String;JJ)V

    .line 13
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->K3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/v2$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2$c;->a(Landroidx/media3/exoplayer/v2$c;Landroidx/media3/exoplayer/c;)V

    .line 10
    return-void
.end method

.method public s(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/d3;

    .line 9
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/d3;-><init>(Ljava/util/List;)V

    .line 12
    const/16 p1, 0x1b

    .line 14
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 17
    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {p1, p3, p4}, Landroidx/media3/exoplayer/v2;->T3(Landroidx/media3/exoplayer/v2;II)V

    .line 6
    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->R3(Landroidx/media3/exoplayer/v2;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 11
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->S3(Landroidx/media3/exoplayer/v2;Ljava/lang/Object;)V

    .line 18
    :cond_0
    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->R3(Landroidx/media3/exoplayer/v2;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/v2;->S3(Landroidx/media3/exoplayer/v2;Ljava/lang/Object;)V

    .line 15
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-static {p1, v0, v0}, Landroidx/media3/exoplayer/v2;->T3(Landroidx/media3/exoplayer/v2;II)V

    .line 21
    return-void
.end method

.method public t(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/analytics/a;->t(J)V

    .line 10
    return-void
.end method

.method public u(Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/analytics/a;->u(Ljava/lang/Exception;)V

    .line 10
    return-void
.end method

.method public v()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/v2;->V3(Landroidx/media3/exoplayer/v2;ZI)V

    .line 8
    return-void
.end method

.method public w(Ljava/lang/Object;J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->z3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/analytics/a;->w(Ljava/lang/Object;J)V

    .line 10
    iget-object p2, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 12
    invoke-static {p2}, Landroidx/media3/exoplayer/v2;->D3(Landroidx/media3/exoplayer/v2;)Ljava/lang/Object;

    .line 15
    move-result-object p2

    .line 16
    if-ne p2, p1, :cond_0

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 20
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 23
    move-result-object p1

    .line 24
    new-instance p2, Landroidx/media3/common/d2;

    .line 26
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 29
    const/16 p3, 0x1a

    .line 31
    invoke-virtual {p1, p3, p2}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 34
    :cond_0
    return-void
.end method

.method public x(Landroidx/media3/common/text/e;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2;->L3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/text/e;)Landroidx/media3/common/text/e;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 8
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Landroidx/media3/exoplayer/x2;

    .line 14
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/x2;-><init>(Landroidx/media3/common/text/e;)V

    .line 17
    const/16 p1, 0x1b

    .line 19
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 22
    return-void
.end method

.method public y(Landroidx/media3/exoplayer/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->J3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/exoplayer/v2$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/v2$c;->a(Landroidx/media3/exoplayer/v2$c;Landroidx/media3/exoplayer/c;)V

    .line 10
    return-void
.end method

.method public z(Landroidx/media3/common/g1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->M3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/f1;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/media3/common/f1;->b()Landroidx/media3/common/f1$b;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, p1}, Landroidx/media3/common/f1$b;->O(Landroidx/media3/common/g1;)Landroidx/media3/common/f1$b;

    .line 14
    invoke-virtual {v1}, Landroidx/media3/common/f1$b;->L()Landroidx/media3/common/f1;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/v2;->N3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/f1;)Landroidx/media3/common/f1;

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 23
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->O3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/f1;

    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 29
    invoke-static {v1}, Landroidx/media3/exoplayer/v2;->P3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/f1;

    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Landroidx/media3/common/f1;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 39
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 41
    invoke-static {v1, v0}, Landroidx/media3/exoplayer/v2;->Q3(Landroidx/media3/exoplayer/v2;Landroidx/media3/common/f1;)Landroidx/media3/common/f1;

    .line 44
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 46
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Landroidx/media3/exoplayer/a3;

    .line 52
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/a3;-><init>(Landroidx/media3/exoplayer/v2$d;)V

    .line 55
    const/16 v2, 0xe

    .line 57
    invoke-virtual {v0, v2, v1}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 60
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 62
    invoke-static {v0}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Landroidx/media3/exoplayer/b3;

    .line 68
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/b3;-><init>(Landroidx/media3/common/g1;)V

    .line 71
    const/16 p1, 0x1c

    .line 73
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 76
    iget-object p1, p0, Landroidx/media3/exoplayer/v2$d;->a:Landroidx/media3/exoplayer/v2;

    .line 78
    invoke-static {p1}, Landroidx/media3/exoplayer/v2;->C3(Landroidx/media3/exoplayer/v2;)Landroidx/media3/common/util/b0;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Landroidx/media3/common/util/b0;->i()V

    .line 85
    return-void
.end method
