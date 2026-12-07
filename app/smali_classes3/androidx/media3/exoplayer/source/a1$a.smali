.class public Landroidx/media3/exoplayer/source/a1$a;
.super Ljava/lang/Object;
.source "MediaSourceEventListener.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/a1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/a1$a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Landroidx/media3/exoplayer/source/s0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/media3/exoplayer/source/a1$a$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/source/a1$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/s0$b;)V

    return-void
.end method

.method private constructor <init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/s0$b;)V
    .locals 0
    .param p3    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/media3/exoplayer/source/a1$a$a;",
            ">;I",
            "Landroidx/media3/exoplayer/source/s0$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    iput p2, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/util/r;Landroidx/media3/exoplayer/source/a1;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;ZLandroidx/media3/exoplayer/source/a1;)V
    .locals 7

    .prologue
    .line 1
    iget v1, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    move-object v3, p1

    .line 6
    move-object v4, p2

    .line 7
    move-object v5, p3

    .line 8
    move v6, p4

    .line 9
    move-object v0, p5

    .line 10
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/source/a1;->H(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V

    .line 13
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;ILandroidx/media3/exoplayer/source/a1;)V
    .locals 6

    .prologue
    .line 1
    iget v1, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    move-object v3, p1

    .line 6
    move-object v4, p2

    .line 7
    move v5, p3

    .line 8
    move-object v0, p4

    .line 9
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/source/a1;->h0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 12
    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/exoplayer/source/a1;)V
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 3
    invoke-interface {p3, p0, p1, p2}, Landroidx/media3/exoplayer/source/a1;->Z(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V

    .line 6
    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/exoplayer/source/a1;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    invoke-interface {p2, v0, p0, p1}, Landroidx/media3/exoplayer/source/a1;->N(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V

    .line 8
    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/exoplayer/source/a1;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    invoke-interface {p3, v0, p0, p1, p2}, Landroidx/media3/exoplayer/source/a1;->s0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 8
    return-void
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Landroidx/media3/exoplayer/source/a1;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/a1$a;->a:I

    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 5
    invoke-interface {p3, v0, p0, p1, p2}, Landroidx/media3/exoplayer/source/a1;->K(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 8
    return-void
.end method


# virtual methods
.method public A(Landroidx/media3/exoplayer/source/a1;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/media3/exoplayer/source/a1$a$a;

    .line 19
    iget-object v2, v1, Landroidx/media3/exoplayer/source/a1$a$a;->b:Landroidx/media3/exoplayer/source/a1;

    .line 21
    if-ne v2, p1, :cond_0

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 25
    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public B(IJJ)V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static {p2, p3}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    invoke-static {p4, p5}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 10
    move-result-wide v8

    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x3

    .line 14
    const/4 v5, 0x0

    .line 15
    move v2, p1

    .line 16
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 19
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->C(Landroidx/media3/exoplayer/source/g0;)V

    .line 22
    return-void
.end method

.method public C(Landroidx/media3/exoplayer/source/g0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a1$a;->b:Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/source/y0;

    .line 8
    invoke-direct {v1, p0, v0, p1}, Landroidx/media3/exoplayer/source/y0;-><init>(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V

    .line 11
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/source/a1$a;->i(Landroidx/media3/common/util/r;)V

    .line 14
    return-void
.end method

.method public D(ILandroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 2
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    invoke-direct {v0, v1, p1, p2}, Landroidx/media3/exoplayer/source/a1$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/s0$b;)V

    .line 8
    return-object v0
.end method

.method public E(ILandroidx/media3/exoplayer/source/s0$b;J)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance p3, Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    iget-object p4, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    invoke-direct {p3, p4, p1, p2}, Landroidx/media3/exoplayer/source/a1$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILandroidx/media3/exoplayer/source/s0$b;)V

    .line 8
    return-object p3
.end method

.method public h(Landroid/os/Handler;Landroidx/media3/exoplayer/source/a1;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 9
    new-instance v1, Landroidx/media3/exoplayer/source/a1$a$a;

    .line 11
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/source/a1$a$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/source/a1;)V

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method public i(Landroidx/media3/common/util/r;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/r<",
            "Landroidx/media3/exoplayer/source/a1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a1$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/media3/exoplayer/source/a1$a$a;

    .line 19
    iget-object v2, v1, Landroidx/media3/exoplayer/source/a1$a$a;->b:Landroidx/media3/exoplayer/source/a1;

    .line 21
    iget-object v1, v1, Landroidx/media3/exoplayer/source/a1$a$a;->a:Landroid/os/Handler;

    .line 23
    new-instance v3, Landroidx/media3/exoplayer/source/z0;

    .line 25
    invoke-direct {v3, p1, v2}, Landroidx/media3/exoplayer/source/z0;-><init>(Landroidx/media3/common/util/r;Landroidx/media3/exoplayer/source/a1;)V

    .line 28
    invoke-static {v1, v3}, Landroidx/media3/common/util/r1;->a2(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public j(ILandroidx/media3/common/m0;ILjava/lang/Object;J)V
    .locals 10
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static/range {p5 .. p6}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    const/4 v1, 0x1

    .line 13
    move v2, p1

    .line 14
    move-object v3, p2

    .line 15
    move v4, p3

    .line 16
    move-object v5, p4

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 20
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->k(Landroidx/media3/exoplayer/source/g0;)V

    .line 23
    return-void
.end method

.method public k(Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/t0;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/source/t0;-><init>(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/g0;)V

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->i(Landroidx/media3/common/util/r;)V

    .line 9
    return-void
.end method

.method public l(Landroidx/media3/exoplayer/source/c0;I)V
    .locals 11

    .prologue
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    const/4 v3, -0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move v2, p2

    .line 18
    invoke-virtual/range {v0 .. v10}, Landroidx/media3/exoplayer/source/a1$a;->m(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 21
    return-void
.end method

.method public m(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V
    .locals 10
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static/range {p7 .. p8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 20
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/source/a1$a;->n(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 23
    return-void
.end method

.method public n(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/x0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/source/x0;-><init>(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->i(Landroidx/media3/common/util/r;)V

    .line 9
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/source/c0;I)V
    .locals 11

    .prologue
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    const/4 v3, -0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move v2, p2

    .line 18
    invoke-virtual/range {v0 .. v10}, Landroidx/media3/exoplayer/source/a1$a;->p(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 21
    return-void
.end method

.method public p(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V
    .locals 10
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static/range {p7 .. p8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 20
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/source/a1$a;->q(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 23
    return-void
.end method

.method public q(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/v0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/exoplayer/source/v0;-><init>(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->i(Landroidx/media3/common/util/r;)V

    .line 9
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJLjava/io/IOException;Z)V
    .locals 10
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static/range {p7 .. p8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 20
    move-object/from16 p2, p11

    .line 22
    move/from16 p3, p12

    .line 24
    invoke-virtual {p0, p1, v0, p2, p3}, Landroidx/media3/exoplayer/source/a1$a;->t(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V

    .line 27
    return-void
.end method

.method public s(Landroidx/media3/exoplayer/source/c0;ILjava/io/IOException;Z)V
    .locals 13

    .prologue
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    const/4 v3, -0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move v2, p2

    .line 18
    move-object/from16 v11, p3

    .line 20
    move/from16 v12, p4

    .line 22
    invoke-virtual/range {v0 .. v12}, Landroidx/media3/exoplayer/source/a1$a;->r(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 25
    return-void
.end method

.method public t(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/w0;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/w0;-><init>(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->i(Landroidx/media3/common/util/r;)V

    .line 14
    return-void
.end method

.method public u(Landroidx/media3/exoplayer/source/c0;I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/source/a1$a;->v(Landroidx/media3/exoplayer/source/c0;II)V

    .line 5
    return-void
.end method

.method public v(Landroidx/media3/exoplayer/source/c0;II)V
    .locals 12

    .prologue
    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    const/4 v3, -0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move v2, p2

    .line 18
    move v11, p3

    .line 19
    invoke-virtual/range {v0 .. v11}, Landroidx/media3/exoplayer/source/a1$a;->x(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJI)V

    .line 22
    return-void
.end method

.method public w(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V
    .locals 10
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static/range {p7 .. p8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 20
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/source/a1$a;->y(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 23
    return-void
.end method

.method public x(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJI)V
    .locals 10
    .param p4    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/g0;

    .line 3
    invoke-static/range {p7 .. p8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 20
    move/from16 p2, p11

    .line 22
    invoke-virtual {p0, p1, v0, p2}, Landroidx/media3/exoplayer/source/a1$a;->z(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 25
    return-void
.end method

.method public y(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/source/a1$a;->z(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 5
    return-void
.end method

.method public z(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/u0;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/u0;-><init>(Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a1$a;->i(Landroidx/media3/common/util/r;)V

    .line 9
    return-void
.end method
