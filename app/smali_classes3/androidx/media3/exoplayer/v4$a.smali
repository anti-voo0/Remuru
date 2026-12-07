.class final Landroidx/media3/exoplayer/v4$a;
.super Ljava/lang/Object;
.source "MediaSourceList.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/a1;
.implements Landroidx/media3/exoplayer/drm/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/v4$c;

.field final synthetic b:Landroidx/media3/exoplayer/v4;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/v4;Landroidx/media3/exoplayer/v4$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/v4$a;->a:Landroidx/media3/exoplayer/v4$c;

    .line 8
    return-void
.end method

.method public static synthetic D(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1, p2}, Landroidx/media3/exoplayer/drm/q;->n0(ILandroidx/media3/exoplayer/source/s0$b;Ljava/lang/Exception;)V

    .line 22
    return-void
.end method

.method public static synthetic F(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1, p2}, Landroidx/media3/exoplayer/source/a1;->N(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V

    .line 22
    return-void
.end method

.method public static synthetic G(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/drm/n0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1, p2}, Landroidx/media3/exoplayer/drm/q;->i0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/drm/n0;)V

    .line 22
    return-void
.end method

.method public static synthetic I(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V
    .locals 6

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v1

    .line 15
    iget-object p0, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    move-object v2, p0

    .line 18
    check-cast v2, Landroidx/media3/exoplayer/source/s0$b;

    .line 20
    move-object v3, p2

    .line 21
    move-object v4, p3

    .line 22
    move v5, p4

    .line 23
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/source/a1;->h0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 26
    return-void
.end method

.method private J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;
    .locals 2
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/exoplayer/source/s0$b;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/exoplayer/source/s0$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_1

    .line 4
    iget-object v1, p0, Landroidx/media3/exoplayer/v4$a;->a:Landroidx/media3/exoplayer/v4$c;

    .line 6
    invoke-static {v1, p2}, Landroidx/media3/exoplayer/v4;->c(Landroidx/media3/exoplayer/v4$c;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 9
    move-result-object p2

    .line 10
    if-nez p2, :cond_0

    .line 12
    return-object v0

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->a:Landroidx/media3/exoplayer/v4$c;

    .line 16
    iget p2, p2, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 18
    add-int/2addr p1, p2

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;I)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1, p2}, Landroidx/media3/exoplayer/drm/q;->k0(ILandroidx/media3/exoplayer/source/s0$b;I)V

    .line 22
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/media3/exoplayer/drm/q;->m0(ILandroidx/media3/exoplayer/source/s0$b;)V

    .line 22
    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/a1;->K(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 22
    return-void
.end method

.method public static synthetic r(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/media3/exoplayer/drm/q;->V(ILandroidx/media3/exoplayer/source/s0$b;)V

    .line 22
    return-void
.end method

.method public static s(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-interface {p0, v0, p1, p2}, Landroidx/media3/exoplayer/source/a1;->Z(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V

    .line 25
    return-void
.end method

.method public static synthetic v(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/a1;->s0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 22
    return-void
.end method

.method public static synthetic x(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V
    .locals 7

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v1

    .line 15
    iget-object p0, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    move-object v2, p0

    .line 18
    check-cast v2, Landroidx/media3/exoplayer/source/s0$b;

    .line 20
    move-object v3, p2

    .line 21
    move-object v4, p3

    .line 22
    move-object v5, p4

    .line 23
    move v6, p5

    .line 24
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/source/a1;->H(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V

    .line 27
    return-void
.end method

.method public static synthetic z(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 3
    invoke-static {p0}, Landroidx/media3/exoplayer/v4;->e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;

    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v0

    .line 15
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 17
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/media3/exoplayer/drm/q;->t0(ILandroidx/media3/exoplayer/source/s0$b;)V

    .line 22
    return-void
.end method


# virtual methods
.method public H(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V
    .locals 7
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object v2

    .line 5
    if-eqz v2, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/k4;

    .line 15
    move-object v1, p0

    .line 16
    move-object v3, p3

    .line 17
    move-object v4, p4

    .line 18
    move-object v5, p5

    .line 19
    move v6, p6

    .line 20
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/k4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;Z)V

    .line 23
    invoke-interface {p1, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 26
    :cond_0
    return-void
.end method

.method public K(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/m4;

    .line 15
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/media3/exoplayer/m4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public N(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/p4;

    .line 15
    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/p4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/g0;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public V(ILandroidx/media3/exoplayer/source/s0$b;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/r4;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/r4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public Z(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/j4;

    .line 15
    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/j4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/g0;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public h0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V
    .locals 6
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object v2

    .line 5
    if-eqz v2, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/u4;

    .line 15
    move-object v1, p0

    .line 16
    move-object v3, p3

    .line 17
    move-object v4, p4

    .line 18
    move v5, p5

    .line 19
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/u4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;I)V

    .line 22
    invoke-interface {p1, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 25
    :cond_0
    return-void
.end method

.method public i0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/drm/n0;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/l4;

    .line 15
    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/l4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/drm/n0;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public k0(ILandroidx/media3/exoplayer/source/s0$b;I)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/t4;

    .line 15
    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/t4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;I)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public m0(ILandroidx/media3/exoplayer/source/s0$b;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/n4;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/n4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public n0(ILandroidx/media3/exoplayer/source/s0$b;Ljava/lang/Exception;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/o4;

    .line 15
    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/o4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Ljava/lang/Exception;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public s0(ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/s4;

    .line 15
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/media3/exoplayer/s4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method

.method public t0(ILandroidx/media3/exoplayer/source/s0$b;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/source/s0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4$a;->J(ILandroidx/media3/exoplayer/source/s0$b;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/v4$a;->b:Landroidx/media3/exoplayer/v4;

    .line 9
    invoke-static {p2}, Landroidx/media3/exoplayer/v4;->b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;

    .line 12
    move-result-object p2

    .line 13
    new-instance v0, Landroidx/media3/exoplayer/q4;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/q4;-><init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;)V

    .line 18
    invoke-interface {p2, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 21
    :cond_0
    return-void
.end method
