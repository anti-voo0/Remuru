.class public Landroidx/media3/common/o0;
.super Landroidx/media3/common/g4;
.source "ForwardingSimpleBasePlayer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/o0$b;,
        Landroidx/media3/common/o0$c;
    }
.end annotation


# instance fields
.field private final o1:Landroidx/media3/common/m1$g;

.field private p1:Landroidx/media3/common/m1;

.field private q1:Landroidx/media3/common/o0$b;

.field private r1:Landroidx/media3/common/g1;

.field private s1:I

.field private t1:I

.field private u1:J

.field private v1:Z


# direct methods
.method public constructor <init>(Landroidx/media3/common/m1;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/common/m1;->O1()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/common/g4;-><init>(Landroid/os/Looper;)V

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/common/o0;->v5(Landroidx/media3/common/m1;)V

    .line 11
    new-instance v0, Landroidx/media3/common/o0$c;

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/o0$c;-><init>(Landroidx/media3/common/o0;Landroidx/media3/common/o0$a;)V

    .line 17
    iput-object v0, p0, Landroidx/media3/common/o0;->o1:Landroidx/media3/common/m1$g;

    .line 19
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->L1(Landroidx/media3/common/m1$g;)V

    .line 22
    return-void
.end method

.method static synthetic m5(Landroidx/media3/common/o0;Landroidx/media3/common/g1;)Landroidx/media3/common/g1;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/o0;->r1:Landroidx/media3/common/g1;

    .line 3
    return-object p1
.end method

.method static synthetic n5(Landroidx/media3/common/o0;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/o0;->s1:I

    .line 3
    return p1
.end method

.method static synthetic o5(Landroidx/media3/common/o0;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/o0;->t1:I

    .line 3
    return p1
.end method

.method static synthetic p5(Landroidx/media3/common/o0;J)J
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/o0;->u1:J

    .line 3
    return-wide p1
.end method

.method static synthetic q5(Landroidx/media3/common/o0;)Landroidx/media3/common/o0$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/o0;->q1:Landroidx/media3/common/o0$b;

    .line 3
    return-object p0
.end method

.method static synthetic r5(Landroidx/media3/common/o0;Landroidx/media3/common/o0$b;)Landroidx/media3/common/o0$b;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/o0;->q1:Landroidx/media3/common/o0$b;

    .line 3
    return-object p1
.end method

.method static synthetic s5(Landroidx/media3/common/o0;)Landroidx/media3/common/m1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    return-object p0
.end method

.method static synthetic t5(Landroidx/media3/common/o0;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/o0;->v1:Z

    .line 3
    return p1
.end method

.method private v5(Landroidx/media3/common/m1;)V
    .locals 4
    .annotation runtime Lxc/d;
        value = {
            "this.player",
            "lastTimedMetadata",
            "playWhenReadyChangeReason",
            "pendingDiscontinuityReason",
            "livePositionSuppliers"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    new-instance v0, Landroidx/media3/common/g1;

    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v1, v1, [Landroidx/media3/common/g1$a;

    .line 8
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    invoke-direct {v0, v2, v3, v1}, Landroidx/media3/common/g1;-><init>(J[Landroidx/media3/common/g1$a;)V

    .line 16
    iput-object v0, p0, Landroidx/media3/common/o0;->r1:Landroidx/media3/common/g1;

    .line 18
    const/4 v0, 0x1

    .line 19
    iput v0, p0, Landroidx/media3/common/o0;->s1:I

    .line 21
    const/4 v0, 0x5

    .line 22
    iput v0, p0, Landroidx/media3/common/o0;->t1:I

    .line 24
    new-instance v0, Landroidx/media3/common/o0$b;

    .line 26
    invoke-direct {v0, p1}, Landroidx/media3/common/o0$b;-><init>(Landroidx/media3/common/m1;)V

    .line 29
    iput-object v0, p0, Landroidx/media3/common/o0;->q1:Landroidx/media3/common/o0$b;

    .line 31
    return-void
.end method


# virtual methods
.method protected E4(ILjava/util/List;)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroidx/media3/common/z0;

    .line 17
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->V1(ILandroidx/media3/common/z0;)V

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 23
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->j2(ILjava/util/List;)V

    .line 26
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method protected F4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/SurfaceView;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 7
    check-cast p1, Landroid/view/SurfaceView;

    .line 9
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->v2(Landroid/view/SurfaceView;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of v0, p1, Landroid/view/TextureView;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 19
    check-cast p1, Landroid/view/TextureView;

    .line 21
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->y0(Landroid/view/TextureView;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of v0, p1, Landroid/view/SurfaceHolder;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 31
    check-cast p1, Landroid/view/SurfaceHolder;

    .line 33
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->l0(Landroid/view/SurfaceHolder;)V

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    instance-of v0, p1, Landroid/view/Surface;

    .line 39
    if-eqz v0, :cond_3

    .line 41
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 43
    check-cast p1, Landroid/view/Surface;

    .line 45
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->g1(Landroid/view/Surface;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    if-nez p1, :cond_4

    .line 51
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 53
    invoke-interface {p1}, Landroidx/media3/common/m1;->g2()V

    .line 56
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 63
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 66
    throw p1
.end method

.method protected G4(I)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    const/16 v1, 0x22

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->b0(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 13
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->C1(I)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 19
    invoke-interface {p1}, Landroidx/media3/common/m1;->n1()V

    .line 22
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method protected H4(I)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    const/16 v1, 0x22

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->b0(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 13
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->I(I)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 19
    invoke-interface {p1}, Landroidx/media3/common/m1;->i0()V

    .line 22
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method protected I4(III)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 7
    invoke-interface {p2, p1, p3}, Landroidx/media3/common/m1;->Q0(II)V

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 13
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/m1;->x2(III)V

    .line 16
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method protected J4()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->prepare()V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method protected K4()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->release()V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method protected L4(II)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 7
    invoke-interface {p2, p1}, Landroidx/media3/common/m1;->s1(I)V

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->O(II)V

    .line 16
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method protected M4(IILjava/util/List;)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Landroidx/media3/common/z0;

    .line 21
    invoke-interface {p2, p1, p3}, Landroidx/media3/common/m1;->k(ILandroidx/media3/common/z0;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 27
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/m1;->p(IILjava/util/List;)V

    .line 30
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method protected N4(IJI)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJI)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    packed-switch p4, :pswitch_data_0

    .line 4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 6
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 9
    throw p1

    .line 10
    :pswitch_0
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 12
    invoke-interface {p1}, Landroidx/media3/common/m1;->X0()V

    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 18
    invoke-interface {p1}, Landroidx/media3/common/m1;->D2()V

    .line 21
    goto :goto_0

    .line 22
    :pswitch_2
    const/4 p4, -0x1

    .line 23
    if-eq p1, p4, :cond_0

    .line 25
    iget-object p4, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 27
    invoke-interface {p4, p1, p2, p3}, Landroidx/media3/common/m1;->W1(IJ)V

    .line 30
    goto :goto_0

    .line 31
    :pswitch_3
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 33
    invoke-interface {p1}, Landroidx/media3/common/m1;->Q1()V

    .line 36
    goto :goto_0

    .line 37
    :pswitch_4
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 39
    invoke-interface {p1}, Landroidx/media3/common/m1;->V()V

    .line 42
    goto :goto_0

    .line 43
    :pswitch_5
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 45
    invoke-interface {p1}, Landroidx/media3/common/m1;->x1()V

    .line 48
    goto :goto_0

    .line 49
    :pswitch_6
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 51
    invoke-interface {p1}, Landroidx/media3/common/m1;->l1()V

    .line 54
    goto :goto_0

    .line 55
    :pswitch_7
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 57
    invoke-interface {p1, p2, p3}, Landroidx/media3/common/m1;->seekTo(J)V

    .line 60
    goto :goto_0

    .line 61
    :pswitch_8
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 63
    invoke-interface {p1}, Landroidx/media3/common/m1;->m1()V

    .line 66
    :cond_0
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 1
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected O4(Landroidx/media3/common/h;Z)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/h;",
            "Z)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->z0(Landroidx/media3/common/h;Z)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected P4(ZI)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZI)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    const/16 v1, 0x22

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->b0(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->e1(ZI)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 19
    invoke-interface {p2, p1}, Landroidx/media3/common/m1;->d0(Z)V

    .line 22
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method protected Q4(II)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    const/16 v1, 0x21

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->b0(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/media3/common/m1;->b2(II)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 19
    invoke-interface {p2, p1}, Landroidx/media3/common/m1;->B2(I)V

    .line 22
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method protected R4(Ljava/util/List;IJ)Lcom/google/common/util/concurrent/t1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;IJ)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v2, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 11
    const/16 v3, 0x1f

    .line 13
    invoke-interface {v0, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v2, v1

    .line 21
    :goto_0
    const/4 v0, -0x1

    .line 22
    if-ne p2, v0, :cond_2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 28
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroidx/media3/common/z0;

    .line 34
    invoke-interface {p2, p1}, Landroidx/media3/common/m1;->U(Landroidx/media3/common/z0;)V

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 40
    invoke-interface {p2, p1}, Landroidx/media3/common/m1;->a1(Ljava/util/List;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    if-eqz v2, :cond_3

    .line 46
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 48
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroidx/media3/common/z0;

    .line 54
    invoke-interface {p2, p1, p3, p4}, Landroidx/media3/common/m1;->q2(Landroidx/media3/common/z0;J)V

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 60
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/common/m1;->F0(Ljava/util/List;IJ)V

    .line 63
    :goto_1
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method

.method protected S4(Z)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->z1(Z)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected T4(Landroidx/media3/common/l1;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/l1;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->c(Landroidx/media3/common/l1;)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected U4(Landroidx/media3/common/f1;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/f1;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->L(Landroidx/media3/common/f1;)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected V4(I)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->setRepeatMode(I)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected W4(Z)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->q0(Z)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected X4(Landroidx/media3/common/t4;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/t4;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->O0(Landroidx/media3/common/t4;)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected Y4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/SurfaceView;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 7
    check-cast p1, Landroid/view/SurfaceView;

    .line 9
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->J(Landroid/view/SurfaceView;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of v0, p1, Landroid/view/TextureView;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 19
    check-cast p1, Landroid/view/TextureView;

    .line 21
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->R1(Landroid/view/TextureView;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of v0, p1, Landroid/view/SurfaceHolder;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 31
    check-cast p1, Landroid/view/SurfaceHolder;

    .line 33
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->P(Landroid/view/SurfaceHolder;)V

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    instance-of v0, p1, Landroid/view/Surface;

    .line 39
    if-eqz v0, :cond_3

    .line 41
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 43
    check-cast p1, Landroid/view/Surface;

    .line 45
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->v(Landroid/view/Surface;)V

    .line 48
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 58
    throw p1
.end method

.method protected final Z4(F)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/m1;->g(F)V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method protected a5(FI)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FI)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    iget-object p2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 5
    invoke-interface {p2, p1}, Landroidx/media3/common/m1;->g(F)V

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x1

    .line 10
    if-ne p2, p1, :cond_1

    .line 12
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 14
    invoke-interface {p1}, Landroidx/media3/common/m1;->g0()V

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p1, 0x2

    .line 19
    if-ne p2, p1, :cond_2

    .line 21
    iget-object p1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 23
    invoke-interface {p1}, Landroidx/media3/common/m1;->R()V

    .line 26
    :goto_0
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    const-string v0, "Unknown volume operation type: "

    .line 35
    invoke-static {v0, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 38
    move-result-object p2

    .line 39
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    throw p1
.end method

.method protected b5()Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->stop()V

    .line 6
    invoke-static {}, Lcom/google/common/util/concurrent/h1;->p()Lcom/google/common/util/concurrent/t1;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method protected final u5()Landroidx/media3/common/m1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    return-object v0
.end method

.method protected final w5(Landroidx/media3/common/m1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {p1}, Landroidx/media3/common/m1;->O1()Landroid/os/Looper;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v0}, Landroidx/media3/common/m1;->O1()Landroid/os/Looper;

    .line 13
    move-result-object v2

    .line 14
    if-ne v1, v2, :cond_1

    .line 16
    iget-object v1, p0, Landroidx/media3/common/o0;->o1:Landroidx/media3/common/m1$g;

    .line 18
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->H1(Landroidx/media3/common/m1$g;)V

    .line 21
    iget-object v0, p0, Landroidx/media3/common/o0;->o1:Landroidx/media3/common/m1$g;

    .line 23
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->L1(Landroidx/media3/common/m1$g;)V

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/common/o0;->v5(Landroidx/media3/common/m1;)V

    .line 29
    invoke-interface {p1}, Landroidx/media3/common/m1;->b1()J

    .line 32
    move-result-wide v0

    .line 33
    iput-wide v0, p0, Landroidx/media3/common/o0;->u1:J

    .line 35
    invoke-virtual {p0}, Landroidx/media3/common/g4;->c5()V

    .line 38
    return-void

    .line 39
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 41
    const-string v0, "Trying to swap players with non-matching loopers."

    .line 43
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    throw p1
.end method

.method protected z4()Landroidx/media3/common/g4$h;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/g4$h$a;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/g4$h$a;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/common/o0;->q1:Landroidx/media3/common/o0$b;

    .line 8
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 10
    const/16 v3, 0x10

    .line 12
    invoke-interface {v2, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    iget-object v2, v1, Landroidx/media3/common/o0$b;->b:Landroidx/media3/common/g4$b;

    .line 20
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->U(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 23
    iget-object v2, v1, Landroidx/media3/common/o0$b;->a:Landroidx/media3/common/g4$b;

    .line 25
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->W(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 28
    :cond_0
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 30
    const/16 v4, 0x15

    .line 32
    invoke-interface {v2, v4}, Landroidx/media3/common/m1;->b0(I)Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 38
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 40
    invoke-interface {v2}, Landroidx/media3/common/m1;->f()Landroidx/media3/common/h;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->X(Landroidx/media3/common/h;)Landroidx/media3/common/g4$h$a;

    .line 47
    :cond_1
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 49
    invoke-interface {v2}, Landroidx/media3/common/m1;->s()I

    .line 52
    move-result v2

    .line 53
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->Y(I)Landroidx/media3/common/g4$h$a;

    .line 56
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 58
    invoke-interface {v2}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->Z(Landroidx/media3/common/m1$c;)Landroidx/media3/common/g4$h$a;

    .line 65
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 67
    invoke-interface {v2, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 70
    move-result v2

    .line 71
    const/16 v4, 0x11

    .line 73
    if-eqz v2, :cond_2

    .line 75
    iget-object v2, v1, Landroidx/media3/common/o0$b;->d:Landroidx/media3/common/g4$b;

    .line 77
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->a0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 80
    iget-object v2, v1, Landroidx/media3/common/o0$b;->c:Landroidx/media3/common/g4$b;

    .line 82
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->c0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 85
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 87
    invoke-interface {v2, v4}, Landroidx/media3/common/m1;->b0(I)Z

    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_2

    .line 93
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 95
    invoke-interface {v2}, Landroidx/media3/common/m1;->a0()I

    .line 98
    move-result v2

    .line 99
    iget-object v5, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 101
    invoke-interface {v5}, Landroidx/media3/common/m1;->C0()I

    .line 104
    move-result v5

    .line 105
    invoke-virtual {v0, v2, v5}, Landroidx/media3/common/g4$h$a;->d0(II)Landroidx/media3/common/g4$h$a;

    .line 108
    :cond_2
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 110
    const/16 v5, 0x1c

    .line 112
    invoke-interface {v2, v5}, Landroidx/media3/common/m1;->b0(I)Z

    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_3

    .line 118
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 120
    invoke-interface {v2}, Landroidx/media3/common/m1;->F1()Landroidx/media3/common/text/e;

    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->e0(Landroidx/media3/common/text/e;)Landroidx/media3/common/g4$h$a;

    .line 127
    :cond_3
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 129
    invoke-interface {v2, v4}, Landroidx/media3/common/m1;->b0(I)Z

    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_4

    .line 135
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 137
    invoke-interface {v2}, Landroidx/media3/common/m1;->s2()I

    .line 140
    move-result v2

    .line 141
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->f0(I)Landroidx/media3/common/g4$h$a;

    .line 144
    :cond_4
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 146
    invoke-interface {v2}, Landroidx/media3/common/m1;->A0()Landroidx/media3/common/e0;

    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->g0(Landroidx/media3/common/e0;)Landroidx/media3/common/g4$h$a;

    .line 153
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 155
    const/16 v5, 0x17

    .line 157
    invoke-interface {v2, v5}, Landroidx/media3/common/m1;->b0(I)Z

    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_5

    .line 163
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 165
    invoke-interface {v2}, Landroidx/media3/common/m1;->n0()I

    .line 168
    move-result v2

    .line 169
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 172
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 174
    invoke-interface {v2}, Landroidx/media3/common/m1;->S0()Z

    .line 177
    move-result v2

    .line 178
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->i0(Z)Landroidx/media3/common/g4$h$a;

    .line 181
    :cond_5
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 183
    invoke-interface {v2}, Landroidx/media3/common/m1;->a()Z

    .line 186
    move-result v2

    .line 187
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->j0(Z)Landroidx/media3/common/g4$h$a;

    .line 190
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 192
    invoke-interface {v2}, Landroidx/media3/common/m1;->t0()J

    .line 195
    move-result-wide v5

    .line 196
    invoke-virtual {v0, v5, v6}, Landroidx/media3/common/g4$h$a;->k0(J)Landroidx/media3/common/g4$h$a;

    .line 199
    iget-boolean v2, p0, Landroidx/media3/common/o0;->v1:Z

    .line 201
    if-eqz v2, :cond_6

    .line 203
    const/4 v2, 0x1

    .line 204
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->l0(Z)Landroidx/media3/common/g4$h$a;

    .line 207
    const/4 v2, 0x0

    .line 208
    iput-boolean v2, p0, Landroidx/media3/common/o0;->v1:Z

    .line 210
    :cond_6
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 212
    invoke-interface {v2}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->n0(Landroidx/media3/common/l1;)Landroidx/media3/common/g4$h$a;

    .line 219
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 221
    invoke-interface {v2}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 224
    move-result v2

    .line 225
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 228
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 230
    invoke-interface {v2}, Landroidx/media3/common/m1;->M1()I

    .line 233
    move-result v2

    .line 234
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->p0(I)Landroidx/media3/common/g4$h$a;

    .line 237
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 239
    invoke-interface {v2}, Landroidx/media3/common/m1;->e()Landroidx/media3/common/PlaybackException;

    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->q0(Landroidx/media3/common/PlaybackException;)Landroidx/media3/common/g4$h$a;

    .line 246
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 248
    invoke-interface {v2, v4}, Landroidx/media3/common/m1;->b0(I)Z

    .line 251
    move-result v2

    .line 252
    const/16 v4, 0x12

    .line 254
    if-eqz v2, :cond_9

    .line 256
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 258
    const/16 v5, 0x1e

    .line 260
    invoke-interface {v2, v5}, Landroidx/media3/common/m1;->b0(I)Z

    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_7

    .line 266
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 268
    invoke-interface {v2}, Landroidx/media3/common/m1;->W()Landroidx/media3/common/x4;

    .line 271
    move-result-object v2

    .line 272
    goto :goto_0

    .line 273
    :cond_7
    sget-object v2, Landroidx/media3/common/x4;->b:Landroidx/media3/common/x4;

    .line 275
    :goto_0
    iget-object v5, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 277
    invoke-interface {v5, v4}, Landroidx/media3/common/m1;->b0(I)Z

    .line 280
    move-result v5

    .line 281
    if-eqz v5, :cond_8

    .line 283
    iget-object v5, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 285
    invoke-interface {v5}, Landroidx/media3/common/m1;->E2()Landroidx/media3/common/f1;

    .line 288
    move-result-object v5

    .line 289
    goto :goto_1

    .line 290
    :cond_8
    const/4 v5, 0x0

    .line 291
    :goto_1
    iget-object v6, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 293
    invoke-interface {v6}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 296
    move-result-object v6

    .line 297
    invoke-virtual {v0, v6, v2, v5}, Landroidx/media3/common/g4$h$a;->r0(Landroidx/media3/common/o4;Landroidx/media3/common/x4;Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;

    .line 300
    :cond_9
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 302
    invoke-interface {v2, v4}, Landroidx/media3/common/m1;->b0(I)Z

    .line 305
    move-result v2

    .line 306
    if-eqz v2, :cond_a

    .line 308
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 310
    invoke-interface {v2}, Landroidx/media3/common/m1;->K0()Landroidx/media3/common/f1;

    .line 313
    move-result-object v2

    .line 314
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->t0(Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;

    .line 317
    :cond_a
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 319
    invoke-interface {v2}, Landroidx/media3/common/m1;->p0()Z

    .line 322
    move-result v2

    .line 323
    iget v4, p0, Landroidx/media3/common/o0;->s1:I

    .line 325
    invoke-virtual {v0, v2, v4}, Landroidx/media3/common/g4$h$a;->m0(ZI)Landroidx/media3/common/g4$h$a;

    .line 328
    iget-wide v4, p0, Landroidx/media3/common/o0;->u1:J

    .line 330
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 335
    cmp-long v2, v4, v6

    .line 337
    if-eqz v2, :cond_b

    .line 339
    iget v2, p0, Landroidx/media3/common/o0;->t1:I

    .line 341
    invoke-virtual {v0, v2, v4, v5}, Landroidx/media3/common/g4$h$a;->u0(IJ)Landroidx/media3/common/g4$h$a;

    .line 344
    iput-wide v6, p0, Landroidx/media3/common/o0;->u1:J

    .line 346
    :cond_b
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 348
    invoke-interface {v2}, Landroidx/media3/common/m1;->getRepeatMode()I

    .line 351
    move-result v2

    .line 352
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->v0(I)Landroidx/media3/common/g4$h$a;

    .line 355
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 357
    invoke-interface {v2}, Landroidx/media3/common/m1;->F2()J

    .line 360
    move-result-wide v4

    .line 361
    invoke-virtual {v0, v4, v5}, Landroidx/media3/common/g4$h$a;->w0(J)Landroidx/media3/common/g4$h$a;

    .line 364
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 366
    invoke-interface {v2}, Landroidx/media3/common/m1;->H0()J

    .line 369
    move-result-wide v4

    .line 370
    invoke-virtual {v0, v4, v5}, Landroidx/media3/common/g4$h$a;->x0(J)Landroidx/media3/common/g4$h$a;

    .line 373
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 375
    invoke-interface {v2}, Landroidx/media3/common/m1;->z2()Z

    .line 378
    move-result v2

    .line 379
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->y0(Z)Landroidx/media3/common/g4$h$a;

    .line 382
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 384
    invoke-interface {v2}, Landroidx/media3/common/m1;->q1()Landroidx/media3/common/util/v0;

    .line 387
    move-result-object v2

    .line 388
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;

    .line 391
    iget-object v2, p0, Landroidx/media3/common/o0;->r1:Landroidx/media3/common/g1;

    .line 393
    invoke-virtual {v0, v2}, Landroidx/media3/common/g4$h$a;->A0(Landroidx/media3/common/g1;)Landroidx/media3/common/g4$h$a;

    .line 396
    iget-object v2, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 398
    invoke-interface {v2, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 401
    move-result v2

    .line 402
    if-eqz v2, :cond_c

    .line 404
    iget-object v1, v1, Landroidx/media3/common/o0$b;->e:Landroidx/media3/common/g4$b;

    .line 406
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 409
    :cond_c
    iget-object v1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 411
    invoke-interface {v1}, Landroidx/media3/common/m1;->k0()Landroidx/media3/common/t4;

    .line 414
    move-result-object v1

    .line 415
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->C0(Landroidx/media3/common/t4;)Landroidx/media3/common/g4$h$a;

    .line 418
    iget-object v1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 420
    invoke-interface {v1}, Landroidx/media3/common/m1;->Y1()Landroidx/media3/common/b5;

    .line 423
    move-result-object v1

    .line 424
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->E0(Landroidx/media3/common/b5;)Landroidx/media3/common/g4$h$a;

    .line 427
    iget-object v1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 429
    const/16 v2, 0x16

    .line 431
    invoke-interface {v1, v2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 434
    move-result v1

    .line 435
    if-eqz v1, :cond_d

    .line 437
    iget-object v1, p0, Landroidx/media3/common/o0;->p1:Landroidx/media3/common/m1;

    .line 439
    invoke-interface {v1}, Landroidx/media3/common/m1;->a2()F

    .line 442
    move-result v1

    .line 443
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->F0(F)Landroidx/media3/common/g4$h$a;

    .line 446
    :cond_d
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 449
    move-result-object v0

    .line 450
    return-object v0
.end method
