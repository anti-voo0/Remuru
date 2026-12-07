.class public final Landroidx/media3/exoplayer/source/w1;
.super Landroidx/media3/exoplayer/source/a;
.source "SingleSampleMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/w1$b;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final h:Landroidx/media3/datasource/v;

.field private final i:Landroidx/media3/datasource/o$a;

.field private final j:Landroidx/media3/common/m0;

.field private final k:J

.field private final l:Landroidx/media3/exoplayer/upstream/m;

.field private final m:Z

.field private final n:Landroidx/media3/common/o4;

.field private final o:Landroidx/media3/common/z0;

.field private final p:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;"
        }
    .end annotation
.end field

.field private q:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/lang/String;Landroidx/media3/common/z0$k;Landroidx/media3/datasource/o$a;JLandroidx/media3/exoplayer/upstream/m;ZLjava/lang/Object;Lcom/google/common/base/s0;)V
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/media3/common/z0$k;",
            "Landroidx/media3/datasource/o$a;",
            "J",
            "Landroidx/media3/exoplayer/upstream/m;",
            "Z",
            "Ljava/lang/Object;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    .line 3
    iput-object p3, p0, Landroidx/media3/exoplayer/source/w1;->i:Landroidx/media3/datasource/o$a;

    .line 4
    iput-wide p4, p0, Landroidx/media3/exoplayer/source/w1;->k:J

    .line 5
    iput-object p6, p0, Landroidx/media3/exoplayer/source/w1;->l:Landroidx/media3/exoplayer/upstream/m;

    .line 6
    iput-boolean p7, p0, Landroidx/media3/exoplayer/source/w1;->m:Z

    .line 7
    new-instance p3, Landroidx/media3/common/z0$c;

    invoke-direct {p3}, Landroidx/media3/common/z0$c;-><init>()V

    sget-object p6, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 8
    invoke-virtual {p3, p6}, Landroidx/media3/common/z0$c;->M(Landroid/net/Uri;)Landroidx/media3/common/z0$c;

    iget-object p6, p2, Landroidx/media3/common/z0$k;->a:Landroid/net/Uri;

    .line 9
    invoke-virtual {p6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p3, p6}, Landroidx/media3/common/z0$c;->E(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 10
    invoke-static {p2}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object p6

    invoke-virtual {p3, p6}, Landroidx/media3/common/z0$c;->J(Ljava/util/List;)Landroidx/media3/common/z0$c;

    move-object/from16 p6, p8

    .line 11
    invoke-virtual {p3, p6}, Landroidx/media3/common/z0$c;->L(Ljava/lang/Object;)Landroidx/media3/common/z0$c;

    .line 12
    invoke-virtual {p3}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    move-result-object v7

    iput-object v7, p0, Landroidx/media3/exoplayer/source/w1;->o:Landroidx/media3/common/z0;

    .line 13
    new-instance p3, Landroidx/media3/common/m0$b;

    invoke-direct {p3}, Landroidx/media3/common/m0$b;-><init>()V

    iget-object p6, p2, Landroidx/media3/common/z0$k;->b:Ljava/lang/String;

    const-string p7, "text/x-unknown"

    .line 14
    invoke-static {p6, p7}, Lcom/google/common/base/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Ljava/lang/String;

    invoke-virtual {p3, p6}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    iget-object p6, p2, Landroidx/media3/common/z0$k;->c:Ljava/lang/String;

    .line 15
    invoke-virtual {p3, p6}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    iget p6, p2, Landroidx/media3/common/z0$k;->d:I

    .line 16
    invoke-virtual {p3, p6}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    iget p6, p2, Landroidx/media3/common/z0$k;->e:I

    .line 17
    invoke-virtual {p3, p6}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    iget-object p6, p2, Landroidx/media3/common/z0$k;->f:Ljava/lang/String;

    .line 18
    invoke-virtual {p3, p6}, Landroidx/media3/common/m0$b;->m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 19
    iget-object p6, p2, Landroidx/media3/common/z0$k;->g:Ljava/lang/String;

    if-eqz p6, :cond_0

    move-object p1, p6

    :cond_0
    invoke-virtual {p3, p1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 20
    invoke-virtual {p3}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1;->j:Landroidx/media3/common/m0;

    .line 21
    new-instance p1, Landroidx/media3/datasource/v$b;

    invoke-direct {p1}, Landroidx/media3/datasource/v$b;-><init>()V

    iget-object p2, p2, Landroidx/media3/common/z0$k;->a:Landroid/net/Uri;

    .line 22
    invoke-virtual {p1, p2}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    const/4 p2, 0x1

    .line 23
    invoke-virtual {p1, p2}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 24
    invoke-virtual {p1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1;->h:Landroidx/media3/datasource/v;

    .line 25
    new-instance v0, Landroidx/media3/exoplayer/source/u1;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    move-wide v1, p4

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/u1;-><init>(JZZZLjava/lang/Object;Landroidx/media3/common/z0;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/w1;->n:Landroidx/media3/common/o4;

    move-object/from16 p1, p9

    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1;->p:Lcom/google/common/base/s0;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Landroidx/media3/common/z0$k;Landroidx/media3/datasource/o$a;JLandroidx/media3/exoplayer/upstream/m;ZLjava/lang/Object;Lcom/google/common/base/s0;Landroidx/media3/exoplayer/source/w1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Landroidx/media3/exoplayer/source/w1;-><init>(Ljava/lang/String;Landroidx/media3/common/z0$k;Landroidx/media3/datasource/o$a;JLandroidx/media3/exoplayer/upstream/m;ZLjava/lang/Object;Lcom/google/common/base/s0;)V

    return-void
.end method


# virtual methods
.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/v1;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/w1;->h:Landroidx/media3/datasource/v;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/w1;->i:Landroidx/media3/datasource/o$a;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/source/w1;->q:Landroidx/media3/datasource/m1;

    .line 9
    iget-object v4, p0, Landroidx/media3/exoplayer/source/w1;->j:Landroidx/media3/common/m0;

    .line 11
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/w1;->k:J

    .line 13
    iget-object v7, p0, Landroidx/media3/exoplayer/source/w1;->l:Landroidx/media3/exoplayer/upstream/m;

    .line 15
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 18
    move-result-object v8

    .line 19
    iget-boolean v9, p0, Landroidx/media3/exoplayer/source/w1;->m:Z

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/source/w1;->p:Lcom/google/common/base/s0;

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-interface {p1}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroidx/media3/exoplayer/util/c;

    .line 31
    :goto_0
    move-object v10, p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/source/v1;-><init>(Landroidx/media3/datasource/v;Landroidx/media3/datasource/o$a;Landroidx/media3/datasource/m1;Landroidx/media3/common/m0;JLandroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;ZLandroidx/media3/exoplayer/util/c;)V

    .line 38
    return-object v0
.end method

.method public b()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/w1;->o:Landroidx/media3/common/z0;

    .line 3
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
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1;->q:Landroidx/media3/datasource/m1;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/w1;->n:Landroidx/media3/common/o4;

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 8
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
    check-cast p1, Landroidx/media3/exoplayer/source/v1;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/v1;->y()V

    .line 6
    return-void
.end method

.method public v()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
