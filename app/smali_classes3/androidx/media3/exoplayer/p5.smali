.class public Landroidx/media3/exoplayer/p5;
.super Landroidx/media3/common/n;
.source "SimpleExoPlayer.java"

# interfaces
.implements Landroidx/media3/exoplayer/ExoPlayer;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/p5$a;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final g1:Landroidx/media3/exoplayer/v2;

.field private final h1:Landroidx/media3/common/util/p;


# direct methods
.method protected constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/v3;Landroidx/media3/exoplayer/upstream/d;Landroidx/media3/exoplayer/analytics/a;ZLandroidx/media3/common/util/k;Landroid/os/Looper;)V
    .locals 8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v3, p4

    move-object v5, p5

    move-object v6, p6

    move-object v7, p7

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/v3;Landroidx/media3/exoplayer/upstream/d;Landroidx/media3/exoplayer/analytics/a;)V

    move/from16 p1, p8

    .line 2
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->i0(Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    move-object/from16 p1, p9

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->F(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/ExoPlayer$b;

    move-object/from16 p1, p10

    .line 4
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->L(Landroid/os/Looper;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/p5;-><init>(Landroidx/media3/exoplayer/ExoPlayer$b;)V

    return-void
.end method

.method constructor <init>(Landroidx/media3/exoplayer/ExoPlayer$b;)V
    .locals 2

    .prologue
    .line 7
    invoke-direct {p0}, Landroidx/media3/common/n;-><init>()V

    .line 8
    new-instance v0, Landroidx/media3/common/util/p;

    invoke-direct {v0}, Landroidx/media3/common/util/p;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/p5;->h1:Landroidx/media3/common/util/p;

    .line 9
    :try_start_0
    new-instance v1, Landroidx/media3/exoplayer/v2;

    invoke-direct {v1, p1, p0}, Landroidx/media3/exoplayer/v2;-><init>(Landroidx/media3/exoplayer/ExoPlayer$b;Landroidx/media3/common/m1;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/p;->g()Z

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->h1:Landroidx/media3/common/util/p;

    invoke-virtual {v0}, Landroidx/media3/common/util/p;->g()Z

    .line 11
    throw p1
.end method

.method protected constructor <init>(Landroidx/media3/exoplayer/p5$a;)V
    .locals 0

    .prologue
    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/p5$a;->a(Landroidx/media3/exoplayer/p5$a;)Landroidx/media3/exoplayer/ExoPlayer$b;

    move-result-object p1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/p5;-><init>(Landroidx/media3/exoplayer/ExoPlayer$b;)V

    return-void
.end method

.method private P2()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->h1:Landroidx/media3/common/util/p;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/p;->c()V

    .line 6
    return-void
.end method


# virtual methods
.method public A(Landroidx/media3/exoplayer/c;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->A(Landroidx/media3/exoplayer/c;)V

    .line 9
    return-void
.end method

.method public A0()Landroidx/media3/common/e0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->A0()Landroidx/media3/common/e0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public A1()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->A1()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public A2(Landroidx/media3/exoplayer/video/spherical/a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->A2(Landroidx/media3/exoplayer/video/spherical/a;)V

    .line 9
    return-void
.end method

.method public B()Landroidx/media3/common/util/k;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->B()Landroidx/media3/common/util/k;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public B0(Landroidx/media3/exoplayer/ExoPlayer$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->B0(Landroidx/media3/exoplayer/ExoPlayer$a;)V

    .line 9
    return-void
.end method

.method public B1()Landroidx/media3/common/m0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->B1()Landroidx/media3/common/m0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public B2(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->B2(I)V

    .line 9
    return-void
.end method

.method public C()Landroidx/media3/exoplayer/trackselection/e0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->C()Landroidx/media3/exoplayer/trackselection/e0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public C0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->C0()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public C1(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->C1(I)V

    .line 9
    return-void
.end method

.method public C2(Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->C2(Landroidx/media3/exoplayer/source/s0;)V

    .line 9
    return-void
.end method

.method public D(J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->D(J)V

    .line 9
    return-void
.end method

.method public D0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->D0(Ljava/util/List;)V

    .line 9
    return-void
.end method

.method public D1(Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->D1(Ljava/util/List;Z)V

    .line 9
    return-void
.end method

.method public E(Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->E(Ljava/util/List;Z)V

    .line 9
    return-void
.end method

.method public E0(Landroidx/media3/exoplayer/source/s0;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->E0(Landroidx/media3/exoplayer/source/s0;)V

    .line 9
    return-void
.end method

.method public E2()Landroidx/media3/common/f1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->E2()Landroidx/media3/common/f1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public F(Landroidx/media3/exoplayer/o5;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/o5;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->F(Landroidx/media3/exoplayer/o5;)V

    .line 9
    return-void
.end method

.method public F0(Ljava/util/List;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;IJ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/v2;->F0(Ljava/util/List;IJ)V

    .line 9
    return-void
.end method

.method public F1()Landroidx/media3/common/text/e;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->F1()Landroidx/media3/common/text/e;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public F2()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->F2()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public G(Landroidx/media3/exoplayer/source/s0;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->G(Landroidx/media3/exoplayer/source/s0;Z)V

    .line 9
    return-void
.end method

.method public H(Landroidx/media3/exoplayer/ExoPlayer$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->H(Landroidx/media3/exoplayer/ExoPlayer$a;)V

    .line 9
    return-void
.end method

.method public H0()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->H0()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public H1(Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->H1(Landroidx/media3/common/m1$g;)V

    .line 9
    return-void
.end method

.method public I(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->I(I)V

    .line 9
    return-void
.end method

.method public I0()Landroidx/media3/exoplayer/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->I0()Landroidx/media3/exoplayer/e;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public I1(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->I1(Z)V

    .line 9
    return-void
.end method

.method public J(Landroid/view/SurfaceView;)V
    .locals 1
    .param p1    # Landroid/view/SurfaceView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->J(Landroid/view/SurfaceView;)V

    .line 9
    return-void
.end method

.method public J1(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->J1(I)V

    .line 9
    return-void
.end method

.method protected J2(IJIZ)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    move v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/v2;->J2(IJIZ)V

    .line 13
    return-void
.end method

.method public K(Landroidx/media3/exoplayer/source/s0;J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/v2;->K(Landroidx/media3/exoplayer/source/s0;J)V

    .line 9
    return-void
.end method

.method public K0()Landroidx/media3/common/f1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->K0()Landroidx/media3/common/f1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public L(Landroidx/media3/common/f1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->L(Landroidx/media3/common/f1;)V

    .line 9
    return-void
.end method

.method public L0(Landroidx/media3/exoplayer/source/s0;ZZ)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/v2;->L0(Landroidx/media3/exoplayer/source/s0;ZZ)V

    .line 9
    return-void
.end method

.method public L1(Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->L1(Landroidx/media3/common/m1$g;)V

    .line 9
    return-void
.end method

.method public M0(Landroidx/media3/exoplayer/n5;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->M0(Landroidx/media3/exoplayer/n5;)V

    .line 9
    return-void
.end method

.method public M1()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->M1()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public N(Landroidx/media3/exoplayer/c;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->N(Landroidx/media3/exoplayer/c;)V

    .line 9
    return-void
.end method

.method public N0(Landroidx/media3/common/PriorityTaskManager;)V
    .locals 1
    .param p1    # Landroidx/media3/common/PriorityTaskManager;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->N0(Landroidx/media3/common/PriorityTaskManager;)V

    .line 9
    return-void
.end method

.method public N1()Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->N1()Landroidx/media3/common/o4;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public O(II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->O(II)V

    .line 9
    return-void
.end method

.method public O0(Landroidx/media3/common/t4;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->O0(Landroidx/media3/common/t4;)V

    .line 9
    return-void
.end method

.method public O1()Landroid/os/Looper;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->O1()Landroid/os/Looper;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public P(Landroid/view/SurfaceHolder;)V
    .locals 1
    .param p1    # Landroid/view/SurfaceHolder;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->P(Landroid/view/SurfaceHolder;)V

    .line 9
    return-void
.end method

.method public P0()Landroidx/media3/exoplayer/o5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->P0()Landroidx/media3/exoplayer/o5;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public P1(Landroidx/media3/exoplayer/analytics/b;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->P1(Landroidx/media3/exoplayer/analytics/b;)V

    .line 9
    return-void
.end method

.method public Q()Landroidx/media3/exoplayer/n5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->Q()Landroidx/media3/exoplayer/n5;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method Q2(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->R4(Z)V

    .line 9
    return-void
.end method

.method public R()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->R()V

    .line 9
    return-void
.end method

.method public R0()Landroidx/media3/exoplayer/analytics/a;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->R0()Landroidx/media3/exoplayer/analytics/a;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public R1(Landroid/view/TextureView;)V
    .locals 1
    .param p1    # Landroid/view/TextureView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->R1(Landroid/view/TextureView;)V

    .line 9
    return-void
.end method

.method public S0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->S0()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public S1()Landroidx/media3/exoplayer/trackselection/c0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->S1()Landroidx/media3/exoplayer/trackselection/c0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public T(Landroidx/media3/exoplayer/analytics/b;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->T(Landroidx/media3/exoplayer/analytics/b;)V

    .line 9
    return-void
.end method

.method public T0(Landroidx/media3/exoplayer/video/spherical/a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->T0(Landroidx/media3/exoplayer/video/spherical/a;)V

    .line 9
    return-void
.end method

.method public T1(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->T1(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public U0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->U0()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public U1()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->U1()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public V0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->V0()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public W()Landroidx/media3/common/x4;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->W()Landroidx/media3/common/x4;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public W0()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->W0()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public X(Landroid/media/AudioDeviceInfo;)V
    .locals 1
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->X(Landroid/media/AudioDeviceInfo;)V

    .line 9
    return-void
.end method

.method public X1()Landroidx/media3/common/m1$c;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->X1()Landroidx/media3/common/m1$c;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public Y0()Landroidx/media3/exoplayer/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->Y0()Landroidx/media3/exoplayer/e;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public Y1()Landroidx/media3/common/b5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->Y1()Landroidx/media3/common/b5;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public Z(J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->Z(J)V

    .line 9
    return-void
.end method

.method public Z0(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->Z0(I)V

    .line 9
    return-void
.end method

.method public Z1(J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->Z1(J)V

    .line 9
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->a()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public a0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->a0()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public a2()F
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->a2()F

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->b()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public b1()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->b1()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public b2(II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->b2(II)V

    .line 9
    return-void
.end method

.method public c(Landroidx/media3/common/l1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->c(Landroidx/media3/common/l1;)V

    .line 9
    return-void
.end method

.method public c0(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->c0(Z)V

    .line 9
    return-void
.end method

.method public c2(Landroidx/media3/exoplayer/d;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/d;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->c2(Landroidx/media3/exoplayer/d;Ljava/util/List;)V

    .line 9
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->d()Landroidx/media3/common/l1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public d0(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->d0(Z)V

    .line 9
    return-void
.end method

.method public d1(Landroidx/media3/exoplayer/d;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->d1(Landroidx/media3/exoplayer/d;)V

    .line 9
    return-void
.end method

.method public bridge synthetic e()Landroidx/media3/common/PlaybackException;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/p5;->e()Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    return-object v0
.end method

.method public e()Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->e()Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    return-object v0
.end method

.method public e0(Ljava/util/List;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;IJ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/v2;->e0(Ljava/util/List;IJ)V

    .line 9
    return-void
.end method

.method public e1(ZI)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->e1(ZI)V

    .line 9
    return-void
.end method

.method public e2(I)Landroidx/media3/exoplayer/h5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->e2(I)Landroidx/media3/exoplayer/h5;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f()Landroidx/media3/common/h;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->f()Landroidx/media3/common/h;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public f0()Landroidx/media3/exoplayer/source/f2;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->f0()Landroidx/media3/exoplayer/source/f2;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public f2()Landroidx/media3/exoplayer/ExoPlayer$c;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->f2()Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public g(F)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->g(F)V

    .line 9
    return-void
.end method

.method public g0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->g0()V

    .line 9
    return-void
.end method

.method public g1(Landroid/view/Surface;)V
    .locals 1
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->g1(Landroid/view/Surface;)V

    .line 9
    return-void
.end method

.method public g2()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->g2()V

    .line 9
    return-void
.end method

.method public getPlaybackState()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->getPlaybackState()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public getRepeatMode()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->getRepeatMode()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public h(Landroidx/media3/exoplayer/video/u;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->h(Landroidx/media3/exoplayer/video/u;)V

    .line 9
    return-void
.end method

.method public h0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->h0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h2()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->h2()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public i(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->i(I)V

    .line 9
    return-void
.end method

.method public i0()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->i0()V

    .line 9
    return-void
.end method

.method public i2()Landroidx/media3/common/m0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->i2()Landroidx/media3/common/m0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public isScrubbingModeEnabled()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->isScrubbingModeEnabled()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public j(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->j(I)V

    .line 9
    return-void
.end method

.method public j0(Landroidx/media3/exoplayer/d;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/d;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->j0(Landroidx/media3/exoplayer/d;Ljava/util/List;)V

    .line 9
    return-void
.end method

.method public j2(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->j2(ILjava/util/List;)V

    .line 9
    return-void
.end method

.method public k0()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->k0()Landroidx/media3/common/t4;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public l0(Landroid/view/SurfaceHolder;)V
    .locals 1
    .param p1    # Landroid/view/SurfaceHolder;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->l0(Landroid/view/SurfaceHolder;)V

    .line 9
    return-void
.end method

.method public l2(ILandroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->l2(ILandroidx/media3/exoplayer/source/s0;)V

    .line 9
    return-void
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->m()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public m0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->m0()V

    .line 9
    return-void
.end method

.method public m2()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->m2()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public n(Landroidx/media3/common/m;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->n(Landroidx/media3/common/m;)V

    .line 9
    return-void
.end method

.method public n0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->n0()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public n1()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->n1()V

    .line 9
    return-void
.end method

.method public o(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->o(I)V

    .line 9
    return-void
.end method

.method public o1(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->o1(Z)V

    .line 9
    return-void
.end method

.method public o2(Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->o2(Landroidx/media3/exoplayer/source/s0;)V

    .line 9
    return-void
.end method

.method public p(IILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/v2;->p(IILjava/util/List;)V

    .line 9
    return-void
.end method

.method public p0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->p0()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public p2(Landroidx/media3/exoplayer/video/u;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->p2(Landroidx/media3/exoplayer/video/u;)V

    .line 9
    return-void
.end method

.method public prepare()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->prepare()V

    .line 9
    return-void
.end method

.method public q(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->q(Ljava/util/List;)V

    .line 9
    return-void
.end method

.method public q0(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->q0(Z)V

    .line 9
    return-void
.end method

.method public q1()Landroidx/media3/common/util/v0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->q1()Landroidx/media3/common/util/v0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public r0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->r0()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public r1(Landroidx/media3/exoplayer/ExoPlayer$c;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->r1(Landroidx/media3/exoplayer/ExoPlayer$c;)V

    .line 9
    return-void
.end method

.method public r2()Landroid/os/Looper;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->r2()Landroid/os/Looper;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->release()V

    .line 9
    return-void
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->s()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public s2()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->s2()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public setImageOutput(Landroidx/media3/exoplayer/image/ImageOutput;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/image/ImageOutput;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->setImageOutput(Landroidx/media3/exoplayer/image/ImageOutput;)V

    .line 9
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->setRepeatMode(I)V

    .line 9
    return-void
.end method

.method public setScrubbingModeEnabled(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->setScrubbingModeEnabled(Z)V

    .line 9
    return-void
.end method

.method public stop()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->stop()V

    .line 9
    return-void
.end method

.method public t(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->t(Z)V

    .line 9
    return-void
.end method

.method public t0()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->t0()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public u()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->u()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public u0(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->u0(ILjava/util/List;)V

    .line 9
    return-void
.end method

.method public u1(Landroidx/media3/exoplayer/d;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->u1(Landroidx/media3/exoplayer/d;)V

    .line 9
    return-void
.end method

.method public u2(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->u2(I)V

    .line 9
    return-void
.end method

.method public v(Landroid/view/Surface;)V
    .locals 1
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->v(Landroid/view/Surface;)V

    .line 9
    return-void
.end method

.method public v0(I)Landroidx/media3/exoplayer/h5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->v0(I)Landroidx/media3/exoplayer/h5;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public v1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->v1(Ljava/util/List;)V

    .line 9
    return-void
.end method

.method public v2(Landroid/view/SurfaceView;)V
    .locals 1
    .param p1    # Landroid/view/SurfaceView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->v2(Landroid/view/SurfaceView;)V

    .line 9
    return-void
.end method

.method public w()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->w()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public x()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->x()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public x0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->x0()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public x2(III)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/v2;->x2(III)V

    .line 9
    return-void
.end method

.method public y()Landroidx/media3/exoplayer/source/s1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->y()Landroidx/media3/exoplayer/source/s1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public y0(Landroid/view/TextureView;)V
    .locals 1
    .param p1    # Landroid/view/TextureView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->y0(Landroid/view/TextureView;)V

    .line 9
    return-void
.end method

.method public y1(Landroidx/media3/exoplayer/e5$b;)Landroidx/media3/exoplayer/e5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->y1(Landroidx/media3/exoplayer/e5$b;)Landroidx/media3/exoplayer/e5;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public z(Landroidx/media3/exoplayer/source/s1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->z(Landroidx/media3/exoplayer/source/s1;)V

    .line 9
    return-void
.end method

.method public z0(Landroidx/media3/common/h;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->z0(Landroidx/media3/common/h;Z)V

    .line 9
    return-void
.end method

.method public z1(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/v2;->z1(Z)V

    .line 9
    return-void
.end method

.method public z2()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/p5;->P2()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/p5;->g1:Landroidx/media3/exoplayer/v2;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/v2;->z2()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method
