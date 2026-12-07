.class public Landroidx/media3/common/n0;
.super Ljava/lang/Object;
.source "ForwardingPlayer.java"

# interfaces
.implements Landroidx/media3/common/m1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/n0$a;
    }
.end annotation


# instance fields
.field private final f1:Landroidx/media3/common/m1;

.field private final g1:Ljava/util/IdentityHashMap;
    .annotation build Landroidx/annotation/b0;
        value = "listeners"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "Landroidx/media3/common/m1$g;",
            "Landroidx/media3/common/n0$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/common/m1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/IdentityHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/common/n0;->g1:Ljava/util/IdentityHashMap;

    .line 11
    iput-object p1, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 13
    return-void
.end method


# virtual methods
.method public A0()Landroidx/media3/common/e0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->A0()Landroidx/media3/common/e0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public B2(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->B2(I)V

    .line 6
    return-void
.end method

.method public C0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->C0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public C1(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->C1(I)V

    .line 6
    return-void
.end method

.method public D2()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->D2()V

    .line 6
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->E(Ljava/util/List;Z)V

    .line 6
    return-void
.end method

.method public E1(Landroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->E1(Landroidx/media3/common/z0;)V

    .line 6
    return-void
.end method

.method public E2()Landroidx/media3/common/f1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->E2()Landroidx/media3/common/f1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/common/m1;->F0(Ljava/util/List;IJ)V

    .line 6
    return-void
.end method

.method public F1()Landroidx/media3/common/text/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->F1()Landroidx/media3/common/text/e;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public F2()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->F2()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public G0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->G0(I)V

    .line 6
    return-void
.end method

.method public G1()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->G1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public G2()Landroidx/media3/common/m1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    return-object v0
.end method

.method public H0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->H0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public H1(Landroidx/media3/common/m1$g;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->g1:Ljava/util/IdentityHashMap;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/n0;->g1:Ljava/util/IdentityHashMap;

    .line 6
    invoke-virtual {v1, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Landroidx/media3/common/m1$g;

    .line 12
    iget-object v2, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    move-object p1, v1

    .line 17
    :cond_0
    invoke-interface {v2, p1}, Landroidx/media3/common/m1;->H1(Landroidx/media3/common/m1$g;)V

    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p1
.end method

.method public I(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->I(I)V

    .line 6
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->J(Landroid/view/SurfaceView;)V

    .line 6
    return-void
.end method

.method public J0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->J0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public K0()Landroidx/media3/common/f1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->K0()Landroidx/media3/common/f1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K1()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->K1()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public L(Landroidx/media3/common/f1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->L(Landroidx/media3/common/f1;)V

    .line 6
    return-void
.end method

.method public L1(Landroidx/media3/common/m1$g;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->g1:Ljava/util/IdentityHashMap;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/common/n0;->g1:Ljava/util/IdentityHashMap;

    .line 6
    invoke-virtual {v1, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Landroidx/media3/common/n0$a;

    .line 12
    if-nez v1, :cond_0

    .line 14
    new-instance v1, Landroidx/media3/common/n0$a;

    .line 16
    invoke-direct {v1, p0, p1}, Landroidx/media3/common/n0$a;-><init>(Landroidx/media3/common/n0;Landroidx/media3/common/m1$g;)V

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 24
    invoke-interface {v2, v1}, Landroidx/media3/common/m1;->L1(Landroidx/media3/common/m1$g;)V

    .line 27
    iget-object v2, p0, Landroidx/media3/common/n0;->g1:Ljava/util/IdentityHashMap;

    .line 29
    invoke-virtual {v2, p1, v1}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method public M()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->M()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public M1()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->M1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N1()Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public O(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->O(II)V

    .line 6
    return-void
.end method

.method public O0(Landroidx/media3/common/t4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->O0(Landroidx/media3/common/t4;)V

    .line 6
    return-void
.end method

.method public O1()Landroid/os/Looper;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->O1()Landroid/os/Looper;

    .line 6
    move-result-object v0

    .line 7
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->P(Landroid/view/SurfaceHolder;)V

    .line 6
    return-void
.end method

.method public Q0(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->Q0(II)V

    .line 6
    return-void
.end method

.method public Q1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->Q1()V

    .line 6
    return-void
.end method

.method public R()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->R()V

    .line 6
    return-void
.end method

.method public R1(Landroid/view/TextureView;)V
    .locals 1
    .param p1    # Landroid/view/TextureView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->R1(Landroid/view/TextureView;)V

    .line 6
    return-void
.end method

.method public S()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->S()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public S0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->S0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public U(Landroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->U(Landroidx/media3/common/z0;)V

    .line 6
    return-void
.end method

.method public V()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->V()V

    .line 6
    return-void
.end method

.method public V1(ILandroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->V1(ILandroidx/media3/common/z0;)V

    .line 6
    return-void
.end method

.method public W()Landroidx/media3/common/x4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->W()Landroidx/media3/common/x4;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public W0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->W0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public W1(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/m1;->W1(IJ)V

    .line 6
    return-void
.end method

.method public X0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->X0()V

    .line 6
    return-void
.end method

.method public X1()Landroidx/media3/common/m1$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->Y()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Y1()Landroidx/media3/common/b5;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->Y1()Landroidx/media3/common/b5;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->a0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->a1(Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public a2()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->a2()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->b()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b0(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->b0(I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b1()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->b1()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b2(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->b2(II)V

    .line 6
    return-void
.end method

.method public c(Landroidx/media3/common/l1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->c(Landroidx/media3/common/l1;)V

    .line 6
    return-void
.end method

.method public c1()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->c1()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public d0(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->d0(Z)V

    .line 6
    return-void
.end method

.method public d2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->d2()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()Landroidx/media3/common/PlaybackException;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->e()Landroidx/media3/common/PlaybackException;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e1(ZI)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->e1(ZI)V

    .line 6
    return-void
.end method

.method public f()Landroidx/media3/common/h;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->f()Landroidx/media3/common/h;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->f1()V

    .line 6
    return-void
.end method

.method public g(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->g(F)V

    .line 6
    return-void
.end method

.method public g0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->g0()V

    .line 6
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->g1(Landroid/view/Surface;)V

    .line 6
    return-void
.end method

.method public g2()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->g2()V

    .line 6
    return-void
.end method

.method public getPlaybackState()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getRepeatMode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->getRepeatMode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h1()Landroidx/media3/common/z0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->h1()Landroidx/media3/common/z0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h2()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->h2()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i0()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->i0()V

    .line 6
    return-void
.end method

.method public i1()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->i1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j1()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->j1()I

    .line 6
    move-result v0

    .line 7
    return v0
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->j2(ILjava/util/List;)V

    .line 6
    return-void
.end method

.method public k(ILandroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->k(ILandroidx/media3/common/z0;)V

    .line 6
    return-void
.end method

.method public k0()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->k0()Landroidx/media3/common/t4;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k1()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->k1()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k2()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->k2()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->l()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l0(Landroid/view/SurfaceHolder;)V
    .locals 1
    .param p1    # Landroid/view/SurfaceHolder;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->l0(Landroid/view/SurfaceHolder;)V

    .line 6
    return-void
.end method

.method public l1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->l1()V

    .line 6
    return-void
.end method

.method public m1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->m1()V

    .line 6
    return-void
.end method

.method public m2()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->m2()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public n0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->n0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n1()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->n1()V

    .line 6
    return-void
.end method

.method public n2(Landroidx/media3/common/z0;Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->n2(Landroidx/media3/common/z0;Z)V

    .line 6
    return-void
.end method

.method public o0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->o0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/m1;->p(IILjava/util/List;)V

    .line 6
    return-void
.end method

.method public p0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->p0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public p1()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->p1()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public pause()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->pause()V

    .line 6
    return-void
.end method

.method public play()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->play()V

    .line 6
    return-void
.end method

.method public prepare()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->prepare()V

    .line 6
    return-void
.end method

.method public q0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->q0(Z)V

    .line 6
    return-void
.end method

.method public q1()Landroidx/media3/common/util/v0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->q1()Landroidx/media3/common/util/v0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public q2(Landroidx/media3/common/z0;J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/m1;->q2(Landroidx/media3/common/z0;J)V

    .line 6
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->r(F)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->release()V

    .line 6
    return-void
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->s()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s0(I)Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->s0(I)Landroidx/media3/common/z0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public s1(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->s1(I)V

    .line 6
    return-void
.end method

.method public s2()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->s2()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public seekTo(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->seekTo(J)V

    .line 6
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->setRepeatMode(I)V

    .line 6
    return-void
.end method

.method public stop()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->stop()V

    .line 6
    return-void
.end method

.method public t0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->t0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public t1()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->t1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t2()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->t2()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v(Landroid/view/Surface;)V
    .locals 1
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->v(Landroid/view/Surface;)V

    .line 6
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
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->v2(Landroid/view/SurfaceView;)V

    .line 6
    return-void
.end method

.method public w()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->w()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->w0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public w1()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->w1()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w2()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->w2()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->x()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public x0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->x0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->x1()V

    .line 6
    return-void
.end method

.method public x2(III)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/m1;->x2(III)V

    .line 6
    return-void
.end method

.method public y0(Landroid/view/TextureView;)V
    .locals 1
    .param p1    # Landroid/view/TextureView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->y0(Landroid/view/TextureView;)V

    .line 6
    return-void
.end method

.method public y2(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->y2(Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public z0(Landroidx/media3/common/h;Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->z0(Landroidx/media3/common/h;Z)V

    .line 6
    return-void
.end method

.method public z1(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->z1(Z)V

    .line 6
    return-void
.end method

.method public z2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n0;->f1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->z2()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method
