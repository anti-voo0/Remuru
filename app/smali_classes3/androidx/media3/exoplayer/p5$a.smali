.class public final Landroidx/media3/exoplayer/p5$a;
.super Ljava/lang/Object;
.source "SimpleExoPlayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/p5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/ExoPlayer$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/v3;Landroidx/media3/exoplayer/upstream/d;Landroidx/media3/exoplayer/analytics/a;)V
    .locals 8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v3, p4

    move-object v5, p5

    move-object v6, p6

    move-object v7, p7

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/v3;Landroidx/media3/exoplayer/upstream/d;Landroidx/media3/exoplayer/analytics/a;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;Landroidx/media3/extractor/x;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    new-instance v1, Landroidx/media3/exoplayer/source/o;

    invoke-direct {v1, p1, p3}, Landroidx/media3/exoplayer/source/o;-><init>(Landroid/content/Context;Landroidx/media3/extractor/x;)V

    invoke-direct {v0, p1, p2, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/m5;Landroidx/media3/exoplayer/source/s0$a;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/extractor/x;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    new-instance v1, Landroidx/media3/exoplayer/source/o;

    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/source/o;-><init>(Landroid/content/Context;Landroidx/media3/extractor/x;)V

    invoke-direct {v0, p1, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/source/s0$a;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/p5$a;)Landroidx/media3/exoplayer/ExoPlayer$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Landroidx/media3/exoplayer/p5;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->x()Landroidx/media3/exoplayer/p5;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(J)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;->A(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public d(Landroidx/media3/exoplayer/analytics/a;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->B(Landroidx/media3/exoplayer/analytics/a;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public e(Landroidx/media3/common/h;Z)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;->C(Landroidx/media3/common/h;Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public f(Landroidx/media3/exoplayer/upstream/d;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->E(Landroidx/media3/exoplayer/upstream/d;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public g(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->F(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public h(J)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;->G(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public i(Z)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->I(Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public j(Landroidx/media3/exoplayer/u3;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->J(Landroidx/media3/exoplayer/u3;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public k(Landroidx/media3/exoplayer/v3;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->K(Landroidx/media3/exoplayer/v3;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public l(Landroid/os/Looper;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->L(Landroid/os/Looper;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public m(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->N(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public n(Z)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->P(Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public o(Landroidx/media3/common/PriorityTaskManager;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .param p1    # Landroidx/media3/common/PriorityTaskManager;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->T(Landroidx/media3/common/PriorityTaskManager;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public p(J)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;->U(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public q(J)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .param p1    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;->X(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public r(J)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .param p1    # J
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/ExoPlayer$b;->Y(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public s(Landroidx/media3/exoplayer/o5;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->Z(Landroidx/media3/exoplayer/o5;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public t(Z)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->a0(Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public u(Landroidx/media3/exoplayer/trackselection/e0;)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->h0(Landroidx/media3/exoplayer/trackselection/e0;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public v(Z)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->i0(Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public w(I)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->k0(I)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public x(I)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->l0(I)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method

.method public y(I)Landroidx/media3/exoplayer/p5$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/p5$a;->a:Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->m0(I)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 6
    return-object p0
.end method
