.class public abstract Landroidx/media3/common/g4;
.super Landroidx/media3/common/n;
.source "SimpleBasePlayer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/g4$h;,
        Landroidx/media3/common/g4$g;,
        Landroidx/media3/common/g4$c;,
        Landroidx/media3/common/g4$e;,
        Landroidx/media3/common/g4$f;,
        Landroidx/media3/common/g4$b;,
        Landroidx/media3/common/g4$d;
    }
.end annotation


# static fields
.field private static final n1:J = 0x3e8L


# instance fields
.field private final g1:Landroidx/media3/common/util/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b0<",
            "Landroidx/media3/common/m1$g;",
            ">;"
        }
    .end annotation
.end field

.field private final h1:Landroid/os/Looper;

.field private final i1:Landroidx/media3/common/util/x;

.field private final j1:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;>;"
        }
    .end annotation
.end field

.field private final k1:Landroidx/media3/common/o4$b;

.field private l1:Landroidx/media3/common/g4$h;

.field private m1:Z


# direct methods
.method protected constructor <init>(Landroid/os/Looper;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    invoke-direct {p0, p1, v0}, Landroidx/media3/common/g4;-><init>(Landroid/os/Looper;Landroidx/media3/common/util/k;)V

    return-void
.end method

.method protected constructor <init>(Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/common/n;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/common/g4;->h1:Landroid/os/Looper;

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, p1, v0}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/g4;->i1:Landroidx/media3/common/util/x;

    .line 5
    invoke-static {}, Lcom/google/common/collect/y9;->z()Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/g4;->j1:Ljava/util/Set;

    .line 6
    new-instance v0, Landroidx/media3/common/o4$b;

    invoke-direct {v0}, Landroidx/media3/common/o4$b;-><init>()V

    iput-object v0, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 7
    new-instance v0, Landroidx/media3/common/util/b0;

    new-instance v1, Landroidx/media3/common/f3;

    invoke-direct {v1, p0}, Landroidx/media3/common/f3;-><init>(Landroidx/media3/common/g4;)V

    invoke-direct {v0, p1, p2, v1}, Landroidx/media3/common/util/b0;-><init>(Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/common/util/b0$b;)V

    .line 8
    iput-object v0, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    return-void
.end method

.method public static synthetic A3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->r(Landroidx/media3/common/l1;)V

    .line 6
    return-void
.end method

.method private static A4(Landroidx/media3/common/g4$h;Ljava/util/List;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/g4$h;",
            "Ljava/util/List<",
            "Landroidx/media3/common/g4$c;",
            ">;",
            "Landroidx/media3/common/o4$b;",
            "Landroidx/media3/common/o4$d;",
            ")",
            "Landroidx/media3/common/g4$h;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    new-instance v4, Landroidx/media3/common/g4$f;

    .line 7
    invoke-direct {v4, p1}, Landroidx/media3/common/g4$f;-><init>(Ljava/util/List;)V

    .line 10
    iget-object p1, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 12
    iget-object v1, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 14
    invoke-interface {v1}, Landroidx/media3/common/g4$g;->get()J

    .line 17
    move-result-wide v2

    .line 18
    iget v1, p0, Landroidx/media3/common/g4$h;->E:I

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, -0x1

    .line 22
    if-eq v1, v6, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v1, v5

    .line 26
    :goto_0
    invoke-static {p1, v4, v1, p2, p3}, Landroidx/media3/common/g4;->q4(Landroidx/media3/common/o4;Landroidx/media3/common/o4;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)I

    .line 29
    move-result v7

    .line 30
    if-ne v7, v6, :cond_1

    .line 32
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-wide v8, v2

    .line 39
    :goto_1
    const/4 v10, 0x1

    .line 40
    add-int/2addr v1, v10

    .line 41
    :goto_2
    if-ne v7, v6, :cond_2

    .line 43
    invoke-virtual {p1}, Landroidx/media3/common/o4;->y()I

    .line 46
    move-result v11

    .line 47
    if-ge v1, v11, :cond_2

    .line 49
    invoke-static {p1, v4, v1, p2, p3}, Landroidx/media3/common/g4;->q4(Landroidx/media3/common/o4;Landroidx/media3/common/o4;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)I

    .line 52
    move-result v7

    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    iget p1, p0, Landroidx/media3/common/g4$h;->d:I

    .line 58
    if-eq p1, v10, :cond_3

    .line 60
    if-ne v7, v6, :cond_3

    .line 62
    const/4 p1, 0x4

    .line 63
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 66
    invoke-virtual {v0, v5}, Landroidx/media3/common/g4$h$a;->j0(Z)Landroidx/media3/common/g4$h$a;

    .line 69
    :cond_3
    move v5, v7

    .line 70
    move-wide v6, v8

    .line 71
    const/4 v8, 0x1

    .line 72
    move-object v1, p0

    .line 73
    move-object v9, p3

    .line 74
    invoke-static/range {v0 .. v9}, Landroidx/media3/common/g4;->i4(Landroidx/media3/common/g4$h$a;Landroidx/media3/common/g4$h;JLandroidx/media3/common/o4;IJZLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 77
    move-result-object p0

    .line 78
    return-object p0
.end method

.method public static synthetic B3(Landroidx/media3/common/g4$h;Landroidx/media3/common/t4;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->C0(Landroidx/media3/common/t4;)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static B4(Landroidx/media3/common/g4$h;Ljava/util/List;IJLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;
    .locals 10
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/g4$h;",
            "Ljava/util/List<",
            "Landroidx/media3/common/g4$c;",
            ">;IJ",
            "Landroidx/media3/common/o4$d;",
            ")",
            "Landroidx/media3/common/g4$h;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 9
    move-object v4, p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v1, Landroidx/media3/common/g4$f;

    .line 13
    invoke-direct {v1, p1}, Landroidx/media3/common/g4$f;-><init>(Ljava/util/List;)V

    .line 16
    move-object v4, v1

    .line 17
    :goto_0
    iget p1, p0, Landroidx/media3/common/g4$h;->d:I

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq p1, v1, :cond_3

    .line 22
    invoke-virtual {v4}, Landroidx/media3/common/o4;->z()Z

    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_2

    .line 28
    const/4 p1, -0x1

    .line 29
    if-eq p2, p1, :cond_1

    .line 31
    invoke-virtual {v4}, Landroidx/media3/common/o4;->y()I

    .line 34
    move-result p1

    .line 35
    if-lt p2, p1, :cond_1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 p1, 0x2

    .line 39
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    const/4 p1, 0x4

    .line 44
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$h$a;->j0(Z)Landroidx/media3/common/g4$h$a;

    .line 51
    :cond_3
    :goto_2
    iget-object p1, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 53
    invoke-interface {p1}, Landroidx/media3/common/g4$g;->get()J

    .line 56
    move-result-wide v2

    .line 57
    const/4 v8, 0x0

    .line 58
    move-object v1, p0

    .line 59
    move v5, p2

    .line 60
    move-wide v6, p3

    .line 61
    move-object v9, p5

    .line 62
    invoke-static/range {v0 .. v9}, Landroidx/media3/common/g4;->i4(Landroidx/media3/common/g4$h$a;Landroidx/media3/common/g4$h;JLandroidx/media3/common/o4;IJZLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public static synthetic C3(Landroidx/media3/common/g4$h;ILandroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 3
    invoke-interface {p2, p0, p1}, Landroidx/media3/common/m1$g;->P(Landroidx/media3/common/o4;I)V

    .line 6
    return-void
.end method

.method private static C4(Landroid/view/SurfaceHolder;)Landroidx/media3/common/util/v0;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object p0, Landroidx/media3/common/util/v0;->d:Landroidx/media3/common/util/v0;

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {p0}, Landroid/view/SurfaceHolder;->getSurfaceFrame()Landroid/graphics/Rect;

    .line 17
    move-result-object p0

    .line 18
    new-instance v0, Landroidx/media3/common/util/v0;

    .line 20
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 27
    move-result p0

    .line 28
    invoke-direct {v0, v1, p0}, Landroidx/media3/common/util/v0;-><init>(II)V

    .line 31
    return-object v0
.end method

.method public static synthetic D3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/g4;->d5(Landroidx/media3/common/g4$h;)Z

    .line 4
    move-result p0

    .line 5
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->Y(Z)V

    .line 8
    return-void
.end method

.method private static D4(Landroidx/media3/common/o4;Landroidx/media3/common/o4;Landroidx/media3/common/o4$d;)I
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/o4;->y()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/media3/common/o4;->y()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    return v2

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/o4;->y()I

    .line 17
    move-result v1

    .line 18
    const/4 v3, 0x1

    .line 19
    if-ge v0, v1, :cond_3

    .line 21
    const-wide/16 v4, 0x0

    .line 23
    invoke-virtual {p0, v0, p2, v4, v5}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 26
    move-result-object v1

    .line 27
    iget-object v1, v1, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 29
    invoke-virtual {p1, v0, p2, v4, v5}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 32
    move-result-object v4

    .line 33
    iget-object v4, v4, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 35
    instance-of v5, v1, Landroidx/media3/common/g4$e;

    .line 37
    if-eqz v5, :cond_1

    .line 39
    instance-of v5, v4, Landroidx/media3/common/g4$e;

    .line 41
    if-nez v5, :cond_1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v3, v2

    .line 45
    :goto_1
    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_2

    .line 51
    if-nez v3, :cond_2

    .line 53
    return v2

    .line 54
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    return v3
.end method

.method public static synthetic E3(Landroidx/media3/common/g4$h;I)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic F3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->r0(Landroidx/media3/common/h;)V

    .line 6
    return-void
.end method

.method public static synthetic G3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/g4$h;->b:Z

    .line 3
    iget p0, p0, Landroidx/media3/common/g4$h;->d:I

    .line 5
    invoke-interface {p1, v0, p0}, Landroidx/media3/common/m1$g;->w0(ZI)V

    .line 8
    return-void
.end method

.method public static H3(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 12
    sget-object v1, Landroidx/media3/common/g4$g;->a:Landroidx/media3/common/g4$g;

    .line 14
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 17
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 19
    iget-object v1, p1, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 21
    invoke-interface {v1}, Landroidx/media3/common/g4$g;->get()J

    .line 24
    move-result-wide v1

    .line 25
    invoke-static {v1, v2, p1, p0}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 28
    move-result-wide v1

    .line 29
    new-instance p0, Landroidx/media3/common/i4;

    .line 31
    invoke-direct {p0, v1, v2}, Landroidx/media3/common/i4;-><init>(J)V

    .line 34
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->a0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 37
    iget-object p0, p1, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 39
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->U(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 42
    const/4 p0, 0x0

    .line 43
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->j0(Z)Landroidx/media3/common/g4$h$a;

    .line 46
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public static synthetic I3(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    iget p0, p0, Landroidx/media3/common/g4$h;->v:I

    .line 7
    add-int/lit8 p0, p0, -0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 13
    move-result p0

    .line 14
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic J3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/v0;->c()I

    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/v0;->b()I

    .line 12
    move-result p0

    .line 13
    invoke-interface {p1, v0, p0}, Landroidx/media3/common/m1$g;->l0(II)V

    .line 16
    return-void
.end method

.method public static synthetic K3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->e0(Landroidx/media3/common/t4;)V

    .line 6
    return-void
.end method

.method public static synthetic L3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h;->k:J

    .line 3
    invoke-interface {p1, v0, v1}, Landroidx/media3/common/m1$g;->Q(J)V

    .line 6
    return-void
.end method

.method public static synthetic M3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->a(Landroidx/media3/common/b5;)V

    .line 6
    return-void
.end method

.method public static synthetic N3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->x0(Landroidx/media3/common/f1;)V

    .line 6
    return-void
.end method

.method public static synthetic O3(Landroidx/media3/common/g4$h;F)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->F0(F)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic P2(Landroidx/media3/common/g4;Ljava/util/List;Landroidx/media3/common/g4$h;IJ)Landroidx/media3/common/g4$h;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-object v0, p1

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_0

    .line 17
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/media3/common/z0;

    .line 23
    invoke-virtual {p0, v2}, Landroidx/media3/common/g4;->u4(Landroidx/media3/common/z0;)Landroidx/media3/common/g4$c;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 35
    move-wide v3, p4

    .line 36
    move-object p5, p0

    .line 37
    move-object p0, p2

    .line 38
    move p2, p3

    .line 39
    move-wide p3, v3

    .line 40
    invoke-static/range {p0 .. p5}, Landroidx/media3/common/g4;->B4(Landroidx/media3/common/g4$h;Ljava/util/List;IJLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static synthetic P3(Landroidx/media3/common/g4$h;Z)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->y0(Z)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic Q2(Landroidx/media3/common/g4$h;Landroid/view/SurfaceView;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Landroidx/media3/common/g4;->C4(Landroid/view/SurfaceHolder;)Landroidx/media3/common/util/v0;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static synthetic Q3(Landroidx/media3/common/g4$h;Z)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, p1, v0}, Landroidx/media3/common/g4$h$a;->m0(ZI)Landroidx/media3/common/g4$h$a;

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic R2(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h;->j:J

    .line 3
    invoke-interface {p1, v0, v1}, Landroidx/media3/common/m1$g;->d0(J)V

    .line 6
    return-void
.end method

.method public static synthetic R3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->I(Landroidx/media3/common/f1;)V

    .line 6
    return-void
.end method

.method public static synthetic S2(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;II)Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 5
    invoke-static {p1, v0, v1}, Landroidx/media3/common/g4;->h4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p2, p3}, Landroidx/media3/common/util/r1;->h2(Ljava/util/List;II)V

    .line 12
    iget-object p2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 14
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 16
    invoke-static {p1, v0, p2, p0}, Landroidx/media3/common/g4;->A4(Landroidx/media3/common/g4$h;Ljava/util/List;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static synthetic S3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 3
    iget-object v0, v0, Landroidx/media3/common/text/e;->a:Lcom/google/common/collect/k6;

    .line 5
    invoke-interface {p1, v0}, Landroidx/media3/common/m1$g;->s(Ljava/util/List;)V

    .line 8
    iget-object p0, p0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 10
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->x(Landroidx/media3/common/text/e;)V

    .line 13
    return-void
.end method

.method public static synthetic T2(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/common/g4$h$a;->F0(F)Landroidx/media3/common/g4$h$a;

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic T3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h;->l:J

    .line 3
    invoke-interface {p1, v0, v1}, Landroidx/media3/common/m1$g;->z0(J)V

    .line 6
    return-void
.end method

.method public static synthetic U2(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/g4$h;->v:I

    .line 3
    iget-boolean p0, p0, Landroidx/media3/common/g4$h;->w:Z

    .line 5
    invoke-interface {p1, v0, p0}, Landroidx/media3/common/m1$g;->G(IZ)V

    .line 8
    return-void
.end method

.method public static synthetic U3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h;->q:F

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->q0(F)V

    .line 6
    return-void
.end method

.method public static synthetic V2(Landroidx/media3/common/g4;ZLandroidx/media3/common/g4$h;IJ)Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-object p2

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 10
    move-wide v0, p4

    .line 11
    move-object p5, p0

    .line 12
    move-object p0, p2

    .line 13
    move p2, p3

    .line 14
    move-wide p3, v0

    .line 15
    invoke-static/range {p0 .. p5}, Landroidx/media3/common/g4;->B4(Landroidx/media3/common/g4$h;Ljava/util/List;IJLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static synthetic V3(Landroidx/media3/common/g4;Lcom/google/common/util/concurrent/t1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Landroidx/media3/common/g4;->j1:Ljava/util/Set;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 11
    iget-object p1, p0, Landroidx/media3/common/g4;->j1:Ljava/util/Set;

    .line 13
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iget-boolean p1, p0, Landroidx/media3/common/g4;->m1:Z

    .line 21
    if-nez p1, :cond_0

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/g4;->z4()Landroidx/media3/common/g4$h;

    .line 26
    move-result-object p1

    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-direct {p0, p1, v0, v0}, Landroidx/media3/common/g4;->h5(Landroidx/media3/common/g4$h;ZZ)V

    .line 31
    :cond_0
    return-void
.end method

.method public static synthetic W2(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    iget p0, p0, Landroidx/media3/common/g4$h;->v:I

    .line 7
    add-int/lit8 p0, p0, -0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 13
    move-result p0

    .line 14
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic W3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->L(Landroidx/media3/common/m1$c;)V

    .line 6
    return-void
.end method

.method public static synthetic X2(Landroidx/media3/common/g4$h;Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic X3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->J(Landroidx/media3/common/PlaybackException;)V

    .line 9
    return-void
.end method

.method public static synthetic Y2(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h;->d:I

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->b0(I)V

    .line 6
    return-void
.end method

.method public static synthetic Y3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/g4$h;->i:Z

    .line 3
    invoke-interface {p1, v0}, Landroidx/media3/common/m1$g;->D(Z)V

    .line 6
    iget-boolean p0, p0, Landroidx/media3/common/g4$h;->i:Z

    .line 8
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->p0(Z)V

    .line 11
    return-void
.end method

.method public static synthetic Z2(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/media3/common/util/v0;->d:Landroidx/media3/common/util/v0;

    .line 7
    invoke-virtual {p0, v0}, Landroidx/media3/common/g4$h$a;->z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic Z3(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    iget p0, p0, Landroidx/media3/common/g4$h;->v:I

    .line 7
    add-int/lit8 p0, p0, 0x1

    .line 9
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 12
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic a3(Landroidx/media3/common/z0;ILandroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p2, p0, p1}, Landroidx/media3/common/m1$g;->g0(Landroidx/media3/common/z0;I)V

    .line 4
    return-void
.end method

.method public static synthetic a4(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/media3/common/util/v0;->c:Landroidx/media3/common/util/v0;

    .line 7
    invoke-virtual {p0, v0}, Landroidx/media3/common/g4$h$a;->z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic b3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->S(Landroidx/media3/common/e0;)V

    .line 6
    return-void
.end method

.method public static synthetic b4(Landroidx/media3/common/g4$h;Z)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->i0(Z)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic c3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h;->h:Z

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->F(Z)V

    .line 6
    return-void
.end method

.method public static synthetic c4(Landroidx/media3/common/g4$h;Z)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->i0(Z)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic d3(Lcom/google/common/util/concurrent/t1;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static synthetic d4(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static d5(Landroidx/media3/common/g4$h;)Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/g4$h;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/media3/common/g4$h;->d:I

    .line 7
    const/4 v1, 0x3

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    iget p0, p0, Landroidx/media3/common/g4$h;->e:I

    .line 12
    if-nez p0, :cond_0

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public static synthetic e3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/g4$h;->b:Z

    .line 3
    iget p0, p0, Landroidx/media3/common/g4$h;->c:I

    .line 5
    invoke-interface {p1, v0, p0}, Landroidx/media3/common/m1$g;->U(ZI)V

    .line 8
    return-void
.end method

.method static synthetic e4(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/media3/common/g4;->s4(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private e5(Ljava/lang/Runnable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->i1:Landroidx/media3/common/util/x;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4;->i1:Landroidx/media3/common/util/x;

    .line 19
    invoke-interface {v0, p1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 22
    return-void
.end method

.method public static synthetic f3(Landroidx/media3/common/g4$h;Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->t0(Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method static synthetic f4(Landroidx/media3/common/z0;Landroidx/media3/common/x4;)Landroidx/media3/common/f1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/g4;->k4(Landroidx/media3/common/z0;Landroidx/media3/common/x4;)Landroidx/media3/common/f1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private f5(Ljava/util/List;IJ)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;IJ)V"
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "state"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eq p2, v0, :cond_1

    .line 6
    if-ltz p2, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    goto :goto_1

    .line 11
    :cond_1
    :goto_0
    move v0, v1

    .line 12
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    iget-object v6, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 17
    const/16 v0, 0x14

    .line 19
    invoke-direct {p0, v0}, Landroidx/media3/common/g4;->g5(I)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_3

    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    move-result v0

    .line 29
    if-ne v0, v1, :cond_2

    .line 31
    const/16 v0, 0x1f

    .line 33
    invoke-direct {p0, v0}, Landroidx/media3/common/g4;->g5(I)Z

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_3

    .line 39
    :cond_2
    return-void

    .line 40
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/common/g4;->R4(Ljava/util/List;IJ)Lcom/google/common/util/concurrent/t1;

    .line 43
    move-result-object v0

    .line 44
    new-instance v3, Landroidx/media3/common/v2;

    .line 46
    move-object v4, p0

    .line 47
    move-object v5, p1

    .line 48
    move v7, p2

    .line 49
    move-wide v8, p3

    .line 50
    invoke-direct/range {v3 .. v9}, Landroidx/media3/common/v2;-><init>(Landroidx/media3/common/g4;Ljava/util/List;Landroidx/media3/common/g4$h;IJ)V

    .line 53
    invoke-direct {p0, v0, v3, v2, v2}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 56
    return-void
.end method

.method public static synthetic g3(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    iget p0, p0, Landroidx/media3/common/g4$h;->r:F

    .line 7
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->F0(F)Landroidx/media3/common/g4$h$a;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method static synthetic g4(Landroidx/media3/common/g4$h;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/g4;->n4(Landroidx/media3/common/g4$h;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private g5(I)Z
    .locals 1
    .annotation runtime Lxc/m;
        value = {
            "state"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/g4;->m1:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 7
    iget-object v0, v0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public static synthetic h3(Landroidx/media3/common/g4;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->e5(Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method private static h4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/g4$h;",
            "Landroidx/media3/common/o4$b;",
            "Landroidx/media3/common/o4$d;",
            ")",
            "Ljava/util/List<",
            "Landroidx/media3/common/g4$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 3
    instance-of v0, v0, Landroidx/media3/common/g4$f;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    iget-object p0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 11
    check-cast p0, Landroidx/media3/common/g4$f;

    .line 13
    invoke-static {p0}, Landroidx/media3/common/g4$f;->D(Landroidx/media3/common/g4$f;)Lcom/google/common/collect/k6;

    .line 16
    move-result-object p0

    .line 17
    invoke-direct {p1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    iget-object v1, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 25
    invoke-virtual {v1}, Landroidx/media3/common/o4;->y()I

    .line 28
    move-result v1

    .line 29
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    const/4 v1, 0x0

    .line 33
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 35
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 38
    move-result v2

    .line 39
    if-ge v1, v2, :cond_1

    .line 41
    invoke-static {p0, v1, p1, p2}, Landroidx/media3/common/g4$c;->a(Landroidx/media3/common/g4$h;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$c;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-object v0
.end method

.method private h5(Landroidx/media3/common/g4$h;ZZ)V
    .locals 10
    .annotation runtime Lxc/m;
        value = {
            "state"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 2
    iput-object p1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 3
    iget-boolean v1, p1, Landroidx/media3/common/g4$h;->M:Z

    const/4 v2, 0x0

    if-nez v1, :cond_0

    iget-boolean v1, p1, Landroidx/media3/common/g4$h;->y:Z

    if-eqz v1, :cond_1

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Landroidx/media3/common/g4$h$a;->T()Landroidx/media3/common/g4$h$a;

    .line 6
    invoke-virtual {v1, v2}, Landroidx/media3/common/g4$h$a;->l0(Z)Landroidx/media3/common/g4$h$a;

    .line 7
    invoke-virtual {v1}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 8
    :cond_1
    iget-boolean v1, v0, Landroidx/media3/common/g4$h;->b:Z

    iget-boolean v3, p1, Landroidx/media3/common/g4$h;->b:Z

    const/4 v4, 0x1

    if-eq v1, v3, :cond_2

    move v1, v4

    goto :goto_0

    :cond_2
    move v1, v2

    .line 9
    :goto_0
    iget v3, v0, Landroidx/media3/common/g4$h;->d:I

    iget v5, p1, Landroidx/media3/common/g4$h;->d:I

    if-eq v3, v5, :cond_3

    move v3, v4

    goto :goto_1

    :cond_3
    move v3, v2

    .line 10
    :goto_1
    iget-object v5, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    iget-object v6, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 11
    invoke-static {v0, p1, p2, v5, v6}, Landroidx/media3/common/g4;->w4(Landroidx/media3/common/g4$h;Landroidx/media3/common/g4$h;ZLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    move-result p2

    .line 12
    iget-object v5, v0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    iget-object v6, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    invoke-virtual {v5, v6}, Landroidx/media3/common/o4;->equals(Ljava/lang/Object;)Z

    move-result v5

    .line 13
    iget-object v6, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 14
    invoke-static {v0, p1, p2, p3, v6}, Landroidx/media3/common/g4;->r4(Landroidx/media3/common/g4$h;Landroidx/media3/common/g4$h;IZLandroidx/media3/common/o4$d;)I

    move-result p3

    if-nez v5, :cond_4

    .line 15
    iget-object v5, v0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    iget-object v6, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    iget-object v7, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 16
    invoke-static {v5, v6, v7}, Landroidx/media3/common/g4;->D4(Landroidx/media3/common/o4;Landroidx/media3/common/o4;Landroidx/media3/common/o4$d;)I

    move-result v5

    .line 17
    iget-object v6, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance v7, Landroidx/media3/common/i3;

    invoke-direct {v7, p1, v5}, Landroidx/media3/common/i3;-><init>(Landroidx/media3/common/g4$h;I)V

    invoke-virtual {v6, v2, v7}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    :cond_4
    const/4 v5, -0x1

    if-eq p2, v5, :cond_5

    .line 18
    iget-object v6, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    iget-object v7, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 19
    invoke-static {v0, v2, v6, v7}, Landroidx/media3/common/g4;->x4(Landroidx/media3/common/g4$h;ZLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/common/m1$k;

    move-result-object v6

    .line 20
    iget-boolean v7, p1, Landroidx/media3/common/g4$h;->M:Z

    iget-object v8, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    iget-object v9, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 21
    invoke-static {p1, v7, v8, v9}, Landroidx/media3/common/g4;->x4(Landroidx/media3/common/g4$h;ZLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/common/m1$k;

    move-result-object v7

    .line 22
    iget-object v8, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance v9, Landroidx/media3/common/w1;

    invoke-direct {v9, p2, v6, v7}, Landroidx/media3/common/w1;-><init>(ILandroidx/media3/common/m1$k;Landroidx/media3/common/m1$k;)V

    const/16 p2, 0xb

    invoke-virtual {v8, p2, v9}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    :cond_5
    if-eq p3, v5, :cond_8

    .line 23
    iget-object p2, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    invoke-virtual {p2}, Landroidx/media3/common/o4;->z()Z

    move-result p2

    if-eqz p2, :cond_6

    const/4 p2, 0x0

    goto :goto_2

    .line 24
    :cond_6
    iget-object p2, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 25
    iget v6, p1, Landroidx/media3/common/g4$h;->E:I

    if-eq v6, v5, :cond_7

    move v2, v6

    .line 26
    :cond_7
    iget-object v6, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    const-wide/16 v7, 0x0

    .line 27
    invoke-virtual {p2, v2, v6, v7, v8}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    move-result-object p2

    .line 28
    iget-object p2, p2, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 29
    :goto_2
    iget-object v2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance v6, Landroidx/media3/common/i2;

    invoke-direct {v6, p2, p3}, Landroidx/media3/common/i2;-><init>(Landroidx/media3/common/z0;I)V

    invoke-virtual {v2, v4, v6}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 30
    :cond_8
    iget-object p2, v0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    invoke-static {p2, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_9

    .line 31
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/l2;

    invoke-direct {p3, p1}, Landroidx/media3/common/l2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v2, 0xa

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 32
    iget-object p2, p1, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    if-eqz p2, :cond_9

    .line 33
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/n2;

    invoke-direct {p3, p1}, Landroidx/media3/common/n2;-><init>(Landroidx/media3/common/g4$h;)V

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 34
    :cond_9
    iget-object p2, v0, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    invoke-virtual {p2, p3}, Landroidx/media3/common/t4;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_a

    .line 35
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/o2;

    invoke-direct {p3, p1}, Landroidx/media3/common/o2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v2, 0x13

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 36
    :cond_a
    iget-object p2, v0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    invoke-virtual {p2, p3}, Landroidx/media3/common/x4;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_b

    .line 37
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/p2;

    invoke-direct {p3, p1}, Landroidx/media3/common/p2;-><init>(Landroidx/media3/common/g4$h;)V

    const/4 v2, 0x2

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 38
    :cond_b
    iget-object p2, v0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    invoke-virtual {p2, p3}, Landroidx/media3/common/f1;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c

    .line 39
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/q2;

    invoke-direct {p3, p1}, Landroidx/media3/common/q2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v2, 0xe

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 40
    :cond_c
    iget-boolean p2, v0, Landroidx/media3/common/g4$h;->i:Z

    iget-boolean p3, p1, Landroidx/media3/common/g4$h;->i:Z

    if-eq p2, p3, :cond_d

    .line 41
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/r2;

    invoke-direct {p3, p1}, Landroidx/media3/common/r2;-><init>(Landroidx/media3/common/g4$h;)V

    const/4 v2, 0x3

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    :cond_d
    if-nez v1, :cond_e

    if-eqz v3, :cond_f

    .line 42
    :cond_e
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/s2;

    invoke-direct {p3, p1}, Landroidx/media3/common/s2;-><init>(Landroidx/media3/common/g4$h;)V

    invoke-virtual {p2, v5, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    :cond_f
    if-eqz v3, :cond_10

    .line 43
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/t3;

    invoke-direct {p3, p1}, Landroidx/media3/common/t3;-><init>(Landroidx/media3/common/g4$h;)V

    const/4 v2, 0x4

    invoke-virtual {p2, v2, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    :cond_10
    if-nez v1, :cond_11

    .line 44
    iget p2, v0, Landroidx/media3/common/g4$h;->c:I

    iget p3, p1, Landroidx/media3/common/g4$h;->c:I

    if-eq p2, p3, :cond_12

    .line 45
    :cond_11
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/c4;

    invoke-direct {p3, p1}, Landroidx/media3/common/c4;-><init>(Landroidx/media3/common/g4$h;)V

    const/4 v1, 0x5

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 46
    :cond_12
    iget p2, v0, Landroidx/media3/common/g4$h;->e:I

    iget p3, p1, Landroidx/media3/common/g4$h;->e:I

    if-eq p2, p3, :cond_13

    .line 47
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/d4;

    invoke-direct {p3, p1}, Landroidx/media3/common/d4;-><init>(Landroidx/media3/common/g4$h;)V

    const/4 v1, 0x6

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 48
    :cond_13
    invoke-static {v0}, Landroidx/media3/common/g4;->d5(Landroidx/media3/common/g4$h;)Z

    move-result p2

    invoke-static {p1}, Landroidx/media3/common/g4;->d5(Landroidx/media3/common/g4$h;)Z

    move-result p3

    if-eq p2, p3, :cond_14

    .line 49
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/e4;

    invoke-direct {p3, p1}, Landroidx/media3/common/e4;-><init>(Landroidx/media3/common/g4$h;)V

    const/4 v1, 0x7

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 50
    :cond_14
    iget-object p2, v0, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    invoke-virtual {p2, p3}, Landroidx/media3/common/l1;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_15

    .line 51
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/f4;

    invoke-direct {p3, p1}, Landroidx/media3/common/f4;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0xc

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 52
    :cond_15
    iget p2, v0, Landroidx/media3/common/g4$h;->g:I

    iget p3, p1, Landroidx/media3/common/g4$h;->g:I

    if-eq p2, p3, :cond_16

    .line 53
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/r1;

    invoke-direct {p3, p1}, Landroidx/media3/common/r1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x8

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 54
    :cond_16
    iget-boolean p2, v0, Landroidx/media3/common/g4$h;->h:Z

    iget-boolean p3, p1, Landroidx/media3/common/g4$h;->h:Z

    if-eq p2, p3, :cond_17

    .line 55
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/s1;

    invoke-direct {p3, p1}, Landroidx/media3/common/s1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x9

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 56
    :cond_17
    iget-wide p2, v0, Landroidx/media3/common/g4$h;->j:J

    iget-wide v1, p1, Landroidx/media3/common/g4$h;->j:J

    cmp-long p2, p2, v1

    if-eqz p2, :cond_18

    .line 57
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/t1;

    invoke-direct {p3, p1}, Landroidx/media3/common/t1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x10

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 58
    :cond_18
    iget-wide p2, v0, Landroidx/media3/common/g4$h;->k:J

    iget-wide v1, p1, Landroidx/media3/common/g4$h;->k:J

    cmp-long p2, p2, v1

    if-eqz p2, :cond_19

    .line 59
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/u1;

    invoke-direct {p3, p1}, Landroidx/media3/common/u1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x11

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 60
    :cond_19
    iget-wide p2, v0, Landroidx/media3/common/g4$h;->l:J

    iget-wide v1, p1, Landroidx/media3/common/g4$h;->l:J

    cmp-long p2, p2, v1

    if-eqz p2, :cond_1a

    .line 61
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/v1;

    invoke-direct {p3, p1}, Landroidx/media3/common/v1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x12

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 62
    :cond_1a
    iget-object p2, v0, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    invoke-virtual {p2, p3}, Landroidx/media3/common/h;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1b

    .line 63
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/x1;

    invoke-direct {p3, p1}, Landroidx/media3/common/x1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x14

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 64
    :cond_1b
    iget p2, v0, Landroidx/media3/common/g4$h;->p:I

    iget p3, p1, Landroidx/media3/common/g4$h;->p:I

    if-eq p2, p3, :cond_1c

    .line 65
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/y1;

    invoke-direct {p3, p1}, Landroidx/media3/common/y1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x15

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 66
    :cond_1c
    iget-object p2, v0, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    invoke-virtual {p2, p3}, Landroidx/media3/common/b5;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1d

    .line 67
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/z1;

    invoke-direct {p3, p1}, Landroidx/media3/common/z1;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x19

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 68
    :cond_1d
    iget-object p2, v0, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    invoke-virtual {p2, p3}, Landroidx/media3/common/e0;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1e

    .line 69
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/a2;

    invoke-direct {p3, p1}, Landroidx/media3/common/a2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x1d

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 70
    :cond_1e
    iget-object p2, v0, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    invoke-virtual {p2, p3}, Landroidx/media3/common/f1;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1f

    .line 71
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/c2;

    invoke-direct {p3, p1}, Landroidx/media3/common/c2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0xf

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 72
    :cond_1f
    iget-boolean p2, p1, Landroidx/media3/common/g4$h;->y:Z

    if-eqz p2, :cond_20

    .line 73
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/d2;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0x1a

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 74
    :cond_20
    iget-object p2, v0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    invoke-virtual {p2, p3}, Landroidx/media3/common/util/v0;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_21

    .line 75
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/e2;

    invoke-direct {p3, p1}, Landroidx/media3/common/e2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x18

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 76
    :cond_21
    iget p2, v0, Landroidx/media3/common/g4$h;->q:F

    iget p3, p1, Landroidx/media3/common/g4$h;->q:F

    cmpl-float p2, p2, p3

    if-eqz p2, :cond_22

    .line 77
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/f2;

    invoke-direct {p3, p1}, Landroidx/media3/common/f2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x16

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 78
    :cond_22
    iget p2, v0, Landroidx/media3/common/g4$h;->v:I

    iget p3, p1, Landroidx/media3/common/g4$h;->v:I

    if-ne p2, p3, :cond_23

    iget-boolean p2, v0, Landroidx/media3/common/g4$h;->w:Z

    iget-boolean p3, p1, Landroidx/media3/common/g4$h;->w:Z

    if-eq p2, p3, :cond_24

    .line 79
    :cond_23
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/g2;

    invoke-direct {p3, p1}, Landroidx/media3/common/g2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x1e

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 80
    :cond_24
    iget-object p2, v0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    invoke-virtual {p2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_25

    .line 81
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/h2;

    invoke-direct {p3, p1}, Landroidx/media3/common/h2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x1b

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 82
    :cond_25
    iget-object p2, v0, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    invoke-virtual {p2, p3}, Landroidx/media3/common/g1;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_26

    iget-object p2, p1, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    iget-wide p2, p2, Landroidx/media3/common/g1;->b:J

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, p2, v1

    if-eqz p2, :cond_26

    .line 83
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/j2;

    invoke-direct {p3, p1}, Landroidx/media3/common/j2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 v1, 0x1c

    invoke-virtual {p2, v1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 84
    :cond_26
    iget-object p2, v0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    iget-object p3, p1, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    invoke-virtual {p2, p3}, Landroidx/media3/common/m1$c;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_27

    .line 85
    iget-object p2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    new-instance p3, Landroidx/media3/common/k2;

    invoke-direct {p3, p1}, Landroidx/media3/common/k2;-><init>(Landroidx/media3/common/g4$h;)V

    const/16 p1, 0xd

    invoke-virtual {p2, p1, p3}, Landroidx/media3/common/util/b0;->l(ILandroidx/media3/common/util/b0$a;)V

    .line 86
    :cond_27
    iget-object p1, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    invoke-virtual {p1}, Landroidx/media3/common/util/b0;->i()V

    return-void
.end method

.method public static synthetic i3(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->q0(Landroidx/media3/common/PlaybackException;)Landroidx/media3/common/g4$h$a;

    .line 9
    iget-object p0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 11
    invoke-virtual {p0}, Landroidx/media3/common/o4;->z()Z

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 17
    const/4 p0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x2

    .line 20
    :goto_0
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 23
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method private static i4(Landroidx/media3/common/g4$h$a;Landroidx/media3/common/g4$h;JLandroidx/media3/common/o4;IJZLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p4

    .line 7
    move/from16 v3, p5

    .line 9
    move-wide/from16 v4, p2

    .line 11
    move-object/from16 v6, p9

    .line 13
    invoke-static {v4, v5, v1, v6}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 16
    move-result-wide v4

    .line 17
    invoke-virtual {v2}, Landroidx/media3/common/o4;->z()Z

    .line 20
    move-result v7

    .line 21
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    const/4 v11, -0x1

    .line 27
    if-nez v7, :cond_1

    .line 29
    if-eq v3, v11, :cond_0

    .line 31
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 34
    move-result v7

    .line 35
    if-lt v3, v7, :cond_1

    .line 37
    :cond_0
    move-wide v12, v8

    .line 38
    const/4 v3, 0x0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-wide/from16 v12, p6

    .line 42
    :goto_0
    invoke-virtual {v2}, Landroidx/media3/common/o4;->z()Z

    .line 45
    move-result v7

    .line 46
    const-wide/16 v14, 0x0

    .line 48
    if-nez v7, :cond_2

    .line 50
    cmp-long v7, v12, v8

    .line 52
    if-nez v7, :cond_2

    .line 54
    invoke-virtual {v2, v3, v6, v14, v15}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 57
    move-result-object v7

    .line 58
    iget-wide v7, v7, Landroidx/media3/common/o4$d;->l:J

    .line 60
    invoke-static {v7, v8}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 63
    move-result-wide v12

    .line 64
    :cond_2
    iget-object v7, v1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 66
    invoke-virtual {v7}, Landroidx/media3/common/o4;->z()Z

    .line 69
    move-result v7

    .line 70
    if-nez v7, :cond_4

    .line 72
    invoke-virtual {v2}, Landroidx/media3/common/o4;->z()Z

    .line 75
    move-result v7

    .line 76
    if-eqz v7, :cond_3

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    const/4 v7, 0x0

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    const/4 v7, 0x1

    .line 82
    :goto_2
    if-nez v7, :cond_6

    .line 84
    iget-object v9, v1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 86
    iget v8, v1, Landroidx/media3/common/g4$h;->E:I

    .line 88
    if-eq v8, v11, :cond_5

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    const/4 v8, 0x0

    .line 92
    :goto_3
    invoke-virtual {v9, v8, v6, v14, v15}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 95
    move-result-object v8

    .line 96
    iget-object v8, v8, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 98
    invoke-virtual {v2, v3, v6, v14, v15}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 101
    move-result-object v9

    .line 102
    iget-object v9, v9, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 104
    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    move-result v8

    .line 108
    if-nez v8, :cond_6

    .line 110
    const/4 v8, 0x1

    .line 111
    goto :goto_4

    .line 112
    :cond_6
    const/4 v8, 0x0

    .line 113
    :goto_4
    invoke-virtual {v2}, Landroidx/media3/common/o4;->z()Z

    .line 116
    move-result v9

    .line 117
    const/4 v10, 0x0

    .line 118
    if-eqz v9, :cond_7

    .line 120
    sget-object v9, Landroidx/media3/common/x4;->b:Landroidx/media3/common/x4;

    .line 122
    invoke-virtual {v0, v2, v9, v10}, Landroidx/media3/common/g4$h$a;->r0(Landroidx/media3/common/o4;Landroidx/media3/common/x4;Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;

    .line 125
    goto :goto_8

    .line 126
    :cond_7
    instance-of v9, v2, Landroidx/media3/common/g4$f;

    .line 128
    if-eqz v9, :cond_8

    .line 130
    move-object v9, v2

    .line 131
    check-cast v9, Landroidx/media3/common/g4$f;

    .line 133
    invoke-static {v9}, Landroidx/media3/common/g4$f;->D(Landroidx/media3/common/g4$f;)Lcom/google/common/collect/k6;

    .line 136
    move-result-object v9

    .line 137
    invoke-interface {v9, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 140
    move-result-object v9

    .line 141
    check-cast v9, Landroidx/media3/common/g4$c;

    .line 143
    iget-object v10, v9, Landroidx/media3/common/g4$c;->b:Landroidx/media3/common/x4;

    .line 145
    iget-object v9, v9, Landroidx/media3/common/g4$c;->d:Landroidx/media3/common/f1;

    .line 147
    invoke-virtual {v0, v2, v10, v9}, Landroidx/media3/common/g4$h$a;->r0(Landroidx/media3/common/o4;Landroidx/media3/common/x4;Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;

    .line 150
    goto :goto_8

    .line 151
    :cond_8
    if-nez v7, :cond_9

    .line 153
    if-nez v8, :cond_9

    .line 155
    const/4 v9, 0x1

    .line 156
    goto :goto_5

    .line 157
    :cond_9
    const/4 v9, 0x0

    .line 158
    :goto_5
    if-eqz v9, :cond_a

    .line 160
    iget-object v10, v1, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 162
    goto :goto_6

    .line 163
    :cond_a
    sget-object v10, Landroidx/media3/common/x4;->b:Landroidx/media3/common/x4;

    .line 165
    :goto_6
    if-eqz v9, :cond_b

    .line 167
    iget-object v9, v1, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 169
    goto :goto_7

    .line 170
    :cond_b
    const/4 v9, 0x0

    .line 171
    :goto_7
    invoke-virtual {v0, v2, v10, v9}, Landroidx/media3/common/g4$h$a;->r0(Landroidx/media3/common/o4;Landroidx/media3/common/x4;Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;

    .line 174
    :goto_8
    if-nez v7, :cond_f

    .line 176
    if-nez v8, :cond_f

    .line 178
    cmp-long v2, v12, v4

    .line 180
    if-gez v2, :cond_c

    .line 182
    goto :goto_9

    .line 183
    :cond_c
    if-nez v2, :cond_e

    .line 185
    invoke-virtual {v0, v3}, Landroidx/media3/common/g4$h$a;->f0(I)Landroidx/media3/common/g4$h$a;

    .line 188
    iget v2, v1, Landroidx/media3/common/g4$h;->F:I

    .line 190
    if-eq v2, v11, :cond_d

    .line 192
    if-eqz p8, :cond_d

    .line 194
    iget-object v2, v1, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    .line 196
    invoke-interface {v2}, Landroidx/media3/common/g4$g;->get()J

    .line 199
    move-result-wide v2

    .line 200
    iget-object v1, v1, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 202
    invoke-interface {v1}, Landroidx/media3/common/g4$g;->get()J

    .line 205
    move-result-wide v4

    .line 206
    sub-long/2addr v2, v4

    .line 207
    new-instance v1, Landroidx/media3/common/i4;

    .line 209
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/i4;-><init>(J)V

    .line 212
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 215
    goto :goto_a

    .line 216
    :cond_d
    invoke-virtual {v0, v11, v11}, Landroidx/media3/common/g4$h$a;->d0(II)Landroidx/media3/common/g4$h$a;

    .line 219
    iget-object v2, v1, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 221
    invoke-interface {v2}, Landroidx/media3/common/g4$g;->get()J

    .line 224
    move-result-wide v2

    .line 225
    invoke-static {v2, v3, v1, v6}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 228
    move-result-wide v1

    .line 229
    sub-long/2addr v1, v4

    .line 230
    new-instance v3, Landroidx/media3/common/i4;

    .line 232
    invoke-direct {v3, v1, v2}, Landroidx/media3/common/i4;-><init>(J)V

    .line 235
    invoke-virtual {v0, v3}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 238
    goto :goto_a

    .line 239
    :cond_e
    iget-object v2, v1, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 241
    invoke-interface {v2}, Landroidx/media3/common/g4$g;->get()J

    .line 244
    move-result-wide v7

    .line 245
    invoke-static {v7, v8, v1, v6}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 248
    move-result-wide v6

    .line 249
    invoke-static {v6, v7, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 252
    move-result-wide v6

    .line 253
    iget-object v1, v1, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    .line 255
    invoke-interface {v1}, Landroidx/media3/common/g4$g;->get()J

    .line 258
    move-result-wide v1

    .line 259
    sub-long v4, v12, v4

    .line 261
    sub-long/2addr v1, v4

    .line 262
    invoke-static {v14, v15, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 265
    move-result-wide v1

    .line 266
    invoke-virtual {v0, v3}, Landroidx/media3/common/g4$h$a;->f0(I)Landroidx/media3/common/g4$h$a;

    .line 269
    invoke-virtual {v0, v11, v11}, Landroidx/media3/common/g4$h$a;->d0(II)Landroidx/media3/common/g4$h$a;

    .line 272
    invoke-virtual {v0, v12, v13}, Landroidx/media3/common/g4$h$a;->b0(J)Landroidx/media3/common/g4$h$a;

    .line 275
    new-instance v3, Landroidx/media3/common/i4;

    .line 277
    invoke-direct {v3, v6, v7}, Landroidx/media3/common/i4;-><init>(J)V

    .line 280
    invoke-virtual {v0, v3}, Landroidx/media3/common/g4$h$a;->a0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 283
    new-instance v3, Landroidx/media3/common/i4;

    .line 285
    invoke-direct {v3, v1, v2}, Landroidx/media3/common/i4;-><init>(J)V

    .line 288
    invoke-virtual {v0, v3}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 291
    goto :goto_a

    .line 292
    :cond_f
    :goto_9
    invoke-virtual {v0, v3}, Landroidx/media3/common/g4$h$a;->f0(I)Landroidx/media3/common/g4$h$a;

    .line 295
    invoke-virtual {v0, v11, v11}, Landroidx/media3/common/g4$h$a;->d0(II)Landroidx/media3/common/g4$h$a;

    .line 298
    invoke-virtual {v0, v12, v13}, Landroidx/media3/common/g4$h$a;->b0(J)Landroidx/media3/common/g4$h$a;

    .line 301
    new-instance v1, Landroidx/media3/common/i4;

    .line 303
    invoke-direct {v1, v12, v13}, Landroidx/media3/common/i4;-><init>(J)V

    .line 306
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->a0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 309
    sget-object v1, Landroidx/media3/common/g4$g;->a:Landroidx/media3/common/g4$g;

    .line 311
    invoke-virtual {v0, v1}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 314
    :goto_a
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 317
    move-result-object v0

    .line 318
    return-object v0
.end method

.method private i5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/common/g4$h;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "state"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 5
    return-void
.end method

.method public static synthetic j3(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;Ljava/util/List;II)Landroidx/media3/common/g4$h;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 5
    invoke-static {p1, v0, v1}, Landroidx/media3/common/g4;->h4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Ljava/util/List;

    .line 8
    move-result-object v3

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    add-int v1, v0, p3

    .line 18
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroidx/media3/common/z0;

    .line 24
    invoke-virtual {p0, v2}, Landroidx/media3/common/g4;->u4(Landroidx/media3/common/z0;)Landroidx/media3/common/g4$c;

    .line 27
    move-result-object v2

    .line 28
    move-object v4, v3

    .line 29
    check-cast v4, Ljava/util/ArrayList;

    .line 31
    invoke-virtual {v4, v1, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p2, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 39
    invoke-virtual {p2}, Landroidx/media3/common/o4;->z()Z

    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_1

    .line 45
    iget-object p2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 47
    iget-object v0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 49
    invoke-static {p1, v3, p2, v0}, Landroidx/media3/common/g4;->A4(Landroidx/media3/common/g4$h;Ljava/util/List;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 52
    move-result-object p1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iget v4, p1, Landroidx/media3/common/g4$h;->E:I

    .line 56
    iget-object p2, p1, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 58
    invoke-interface {p2}, Landroidx/media3/common/g4$g;->get()J

    .line 61
    move-result-wide v5

    .line 62
    iget-object v7, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 64
    move-object v2, p1

    .line 65
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/g4;->B4(Landroidx/media3/common/g4$h;Ljava/util/List;IJLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 68
    move-result-object p1

    .line 69
    :goto_1
    if-ge p4, p3, :cond_2

    .line 71
    invoke-static {v3, p4, p3}, Landroidx/media3/common/util/r1;->h2(Ljava/util/List;II)V

    .line 74
    iget-object p2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 76
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 78
    invoke-static {p1, v3, p2, p0}, Landroidx/media3/common/g4;->A4(Landroidx/media3/common/g4$h;Ljava/util/List;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :cond_2
    return-object p1
.end method

.method private j4(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1b

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->F4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Landroidx/media3/common/o3;

    .line 21
    invoke-direct {v1, v0}, Landroidx/media3/common/o3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p0, p1, v1, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method private j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/common/g4$h;",
            ">;ZZ)V"
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "state"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/common/g4;->j1:Ljava/util/Set;

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/media3/common/g4;->z4()Landroidx/media3/common/g4$h;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p1, p3, p4}, Landroidx/media3/common/g4;->h5(Landroidx/media3/common/g4$h;ZZ)V

    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4;->j1:Ljava/util/Set;

    .line 25
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 28
    invoke-interface {p2}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Landroidx/media3/common/g4$h;

    .line 34
    invoke-virtual {p0, p2}, Landroidx/media3/common/g4;->v4(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;

    .line 37
    move-result-object p2

    .line 38
    invoke-direct {p0, p2, p3, p4}, Landroidx/media3/common/g4;->h5(Landroidx/media3/common/g4$h;ZZ)V

    .line 41
    new-instance p2, Landroidx/media3/common/y2;

    .line 43
    invoke-direct {p2, p0, p1}, Landroidx/media3/common/y2;-><init>(Landroidx/media3/common/g4;Lcom/google/common/util/concurrent/t1;)V

    .line 46
    new-instance p3, Landroidx/media3/common/z2;

    .line 48
    invoke-direct {p3, p0}, Landroidx/media3/common/z2;-><init>(Landroidx/media3/common/g4;)V

    .line 51
    invoke-interface {p1, p2, p3}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 54
    return-void
.end method

.method public static synthetic k3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h;->e:I

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->a0(I)V

    .line 6
    return-void
.end method

.method private static k4(Landroidx/media3/common/z0;Landroidx/media3/common/x4;)Landroidx/media3/common/f1;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/f1$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/f1$b;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroidx/media3/common/x4;->c()Lcom/google/common/collect/k6;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    move v3, v2

    .line 16
    :goto_0
    if-ge v3, v1, :cond_2

    .line 18
    invoke-virtual {p1}, Landroidx/media3/common/x4;->c()Lcom/google/common/collect/k6;

    .line 21
    move-result-object v4

    .line 22
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Landroidx/media3/common/x4$a;

    .line 28
    move v5, v2

    .line 29
    :goto_1
    iget v6, v4, Landroidx/media3/common/x4$a;->a:I

    .line 31
    if-ge v5, v6, :cond_1

    .line 33
    invoke-virtual {v4, v5}, Landroidx/media3/common/x4$a;->l(I)Z

    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_0

    .line 39
    invoke-virtual {v4, v5}, Landroidx/media3/common/x4$a;->e(I)Landroidx/media3/common/m0;

    .line 42
    move-result-object v6

    .line 43
    iget-object v7, v6, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 45
    if-eqz v7, :cond_0

    .line 47
    move v7, v2

    .line 48
    :goto_2
    iget-object v8, v6, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 50
    invoke-virtual {v8}, Landroidx/media3/common/g1;->j()I

    .line 53
    move-result v8

    .line 54
    if-ge v7, v8, :cond_0

    .line 56
    iget-object v8, v6, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 58
    invoke-virtual {v8, v7}, Landroidx/media3/common/g1;->e(I)Landroidx/media3/common/g1$a;

    .line 61
    move-result-object v8

    .line 62
    invoke-interface {v8, v0}, Landroidx/media3/common/g1$a;->c(Landroidx/media3/common/f1$b;)V

    .line 65
    add-int/lit8 v7, v7, 0x1

    .line 67
    goto :goto_2

    .line 68
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    iget-object p0, p0, Landroidx/media3/common/z0;->e:Landroidx/media3/common/f1;

    .line 76
    invoke-virtual {v0, p0}, Landroidx/media3/common/f1$b;->N(Landroidx/media3/common/f1;)Landroidx/media3/common/f1$b;

    .line 79
    invoke-virtual {v0}, Landroidx/media3/common/f1$b;->L()Landroidx/media3/common/f1;

    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method

.method public static synthetic l3(Landroidx/media3/common/g4$h;Landroidx/media3/common/h;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->X(Landroidx/media3/common/h;)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static l4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1, p0, p1}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private l5()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "state"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4;->k5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4;->z4()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 14
    :cond_0
    return-void
.end method

.method public static synthetic m3(Landroidx/media3/common/g4;Landroidx/media3/common/m1$g;Landroidx/media3/common/i0;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/common/m1$f;

    .line 6
    invoke-direct {v0, p2}, Landroidx/media3/common/m1$f;-><init>(Landroidx/media3/common/i0;)V

    .line 9
    invoke-interface {p1, p0, v0}, Landroidx/media3/common/m1$g;->M(Landroidx/media3/common/m1;Landroidx/media3/common/m1$f;)V

    .line 12
    return-void
.end method

.method private static m4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1, p0, p1}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public static synthetic n3(Landroidx/media3/common/g4$h;Landroidx/media3/common/l1;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->n0(Landroidx/media3/common/l1;)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static n4(Landroidx/media3/common/g4$h;)I
    .locals 1

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h;->E:I

    .line 3
    const/4 v0, -0x1

    .line 4
    if-eq p0, v0, :cond_0

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public static synthetic o3(Landroidx/media3/common/g4$h;I)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->v0(I)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static o4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I
    .locals 6

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/g4;->n4(Landroidx/media3/common/g4$h;)I

    .line 4
    move-result v1

    .line 5
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 16
    iget-object v2, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 18
    invoke-interface {v2}, Landroidx/media3/common/g4$g;->get()J

    .line 21
    move-result-wide v2

    .line 22
    invoke-static {v2, v3, p0, p1}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 25
    move-result-wide v2

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/g4;->s4(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public static synthetic p3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h;->p:I

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->b(I)V

    .line 6
    return-void
.end method

.method private static p4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)J
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/g4$h;->F:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iget-object p0, p0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 8
    invoke-interface {p0}, Landroidx/media3/common/g4$g;->get()J

    .line 11
    move-result-wide p0

    .line 12
    return-wide p0

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 15
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1, p0, p3}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 22
    move-result-wide v0

    .line 23
    iget-object p0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 25
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 28
    move-result-object p0

    .line 29
    iget-wide p0, p0, Landroidx/media3/common/o4$b;->e:J

    .line 31
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 34
    move-result-wide p0

    .line 35
    sub-long/2addr v0, p0

    .line 36
    return-wide v0
.end method

.method public static synthetic q3(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object v0

    .line 5
    iget p0, p0, Landroidx/media3/common/g4$h;->v:I

    .line 7
    add-int/lit8 p0, p0, 0x1

    .line 9
    invoke-virtual {v0, p0}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 12
    invoke-virtual {v0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static q4(Landroidx/media3/common/o4;Landroidx/media3/common/o4;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/o4;->z()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {p1}, Landroidx/media3/common/o4;->y()I

    .line 11
    move-result p0

    .line 12
    if-ge p2, p0, :cond_0

    .line 14
    return p2

    .line 15
    :cond_0
    return v1

    .line 16
    :cond_1
    const-wide/16 v2, 0x0

    .line 18
    invoke-virtual {p0, p2, p4, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 21
    move-result-object p2

    .line 22
    iget p2, p2, Landroidx/media3/common/o4$d;->n:I

    .line 24
    const/4 p4, 0x1

    .line 25
    invoke-virtual {p0, p2, p3, p4}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 28
    move-result-object p0

    .line 29
    iget-object p0, p0, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-virtual {p1, p0}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 37
    move-result p2

    .line 38
    if-ne p2, v1, :cond_2

    .line 40
    return v1

    .line 41
    :cond_2
    invoke-virtual {p1, p0, p3}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 44
    move-result-object p0

    .line 45
    iget p0, p0, Landroidx/media3/common/o4$b;->c:I

    .line 47
    return p0
.end method

.method public static synthetic r3(ILandroidx/media3/common/m1$k;Landroidx/media3/common/m1$k;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p3, p0}, Landroidx/media3/common/m1$g;->o0(I)V

    .line 4
    invoke-interface {p3, p1, p2, p0}, Landroidx/media3/common/m1$g;->X(Landroidx/media3/common/m1$k;Landroidx/media3/common/m1$k;I)V

    .line 7
    return-void
.end method

.method private static r4(Landroidx/media3/common/g4$h;Landroidx/media3/common/g4$h;IZLandroidx/media3/common/o4$d;)I
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 3
    iget-object v1, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 5
    invoke-virtual {v1}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v2

    .line 9
    const/4 v3, -0x1

    .line 10
    if-eqz v2, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    return v3

    .line 19
    :cond_0
    invoke-virtual {v1}, Landroidx/media3/common/o4;->z()Z

    .line 22
    move-result v1

    .line 23
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x3

    .line 28
    if-eq v1, v0, :cond_1

    .line 30
    return v2

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 33
    iget v1, p0, Landroidx/media3/common/g4$h;->E:I

    .line 35
    const/4 v4, 0x0

    .line 36
    if-eq v1, v3, :cond_2

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move v1, v4

    .line 40
    :goto_0
    const-wide/16 v5, 0x0

    .line 42
    invoke-virtual {v0, v1, p4, v5, v6}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 45
    move-result-object v0

    .line 46
    iget-object v0, v0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 48
    iget-object v1, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 50
    iget v7, p1, Landroidx/media3/common/g4$h;->E:I

    .line 52
    if-eq v7, v3, :cond_3

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move v7, v4

    .line 56
    :goto_1
    invoke-virtual {v1, v7, p4, v5, v6}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 59
    move-result-object v1

    .line 60
    iget-object v1, v1, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 62
    instance-of v5, v0, Landroidx/media3/common/g4$e;

    .line 64
    if-eqz v5, :cond_4

    .line 66
    instance-of v5, v1, Landroidx/media3/common/g4$e;

    .line 68
    if-nez v5, :cond_4

    .line 70
    return v3

    .line 71
    :cond_4
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    move-result v0

    .line 75
    const/4 v1, 0x2

    .line 76
    const/4 v5, 0x1

    .line 77
    if-nez v0, :cond_7

    .line 79
    if-nez p2, :cond_5

    .line 81
    return v5

    .line 82
    :cond_5
    if-ne p2, v5, :cond_6

    .line 84
    return v1

    .line 85
    :cond_6
    return v2

    .line 86
    :cond_7
    if-nez p2, :cond_8

    .line 88
    iget-object v0, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 90
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 93
    move-result-wide v6

    .line 94
    invoke-static {v6, v7, p0, p4}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 97
    move-result-wide v6

    .line 98
    iget-object p0, p1, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 100
    invoke-interface {p0}, Landroidx/media3/common/g4$g;->get()J

    .line 103
    move-result-wide v8

    .line 104
    invoke-static {v8, v9, p1, p4}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 107
    move-result-wide p0

    .line 108
    cmp-long p0, v6, p0

    .line 110
    if-lez p0, :cond_8

    .line 112
    return v4

    .line 113
    :cond_8
    if-ne p2, v5, :cond_9

    .line 115
    if-eqz p3, :cond_9

    .line 117
    return v1

    .line 118
    :cond_9
    return v3
.end method

.method public static synthetic s3(Landroidx/media3/common/g4$h;Landroid/view/SurfaceHolder;)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Landroidx/media3/common/g4;->C4(Landroid/view/SurfaceHolder;)Landroidx/media3/common/util/v0;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static s4(Landroidx/media3/common/o4;IJLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p2, p3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 4
    move-result-wide p2

    .line 5
    move-wide v0, p2

    .line 6
    move p3, p1

    .line 7
    move-object p1, p4

    .line 8
    move-object p2, p5

    .line 9
    move-wide p4, v0

    .line 10
    invoke-virtual/range {p0 .. p5}, Landroidx/media3/common/o4;->s(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJ)Landroid/util/Pair;

    .line 13
    move-result-object p1

    .line 14
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 16
    invoke-virtual {p0, p1}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static synthetic t3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->z(Landroidx/media3/common/g1;)V

    .line 6
    return-void
.end method

.method private static t4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 6
    iget p1, p0, Landroidx/media3/common/g4$h;->F:I

    .line 8
    const/4 v0, -0x1

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    iget-wide p0, p2, Landroidx/media3/common/o4$b;->d:J

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget p0, p0, Landroidx/media3/common/g4$h;->G:I

    .line 16
    invoke-virtual {p2, p1, p0}, Landroidx/media3/common/o4$b;->d(II)J

    .line 19
    move-result-wide p0

    .line 20
    :goto_0
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 23
    move-result-wide p0

    .line 24
    return-wide p0
.end method

.method public static synthetic u3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->R(Landroidx/media3/common/x4;)V

    .line 6
    return-void
.end method

.method public static synthetic v3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->y0(Landroidx/media3/common/PlaybackException;)V

    .line 6
    return-void
.end method

.method public static synthetic w3(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;Ljava/util/List;I)Landroidx/media3/common/g4$h;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 5
    invoke-static {p1, v0, v1}, Landroidx/media3/common/g4;->h4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Ljava/util/List;

    .line 8
    move-result-object v3

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    add-int v1, v0, p3

    .line 18
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroidx/media3/common/z0;

    .line 24
    invoke-virtual {p0, v2}, Landroidx/media3/common/g4;->u4(Landroidx/media3/common/z0;)Landroidx/media3/common/g4$c;

    .line 27
    move-result-object v2

    .line 28
    move-object v4, v3

    .line 29
    check-cast v4, Ljava/util/ArrayList;

    .line 31
    invoke-virtual {v4, v1, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p2, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 39
    invoke-virtual {p2}, Landroidx/media3/common/o4;->z()Z

    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_1

    .line 45
    iget-object p2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 47
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 49
    invoke-static {p1, v3, p2, p0}, Landroidx/media3/common/g4;->A4(Landroidx/media3/common/g4$h;Ljava/util/List;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_1
    iget v4, p1, Landroidx/media3/common/g4$h;->E:I

    .line 56
    iget-object p2, p1, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 58
    invoke-interface {p2}, Landroidx/media3/common/g4$g;->get()J

    .line 61
    move-result-wide v5

    .line 62
    iget-object v7, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 64
    move-object v2, p1

    .line 65
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/g4;->B4(Landroidx/media3/common/g4$h;Ljava/util/List;IJLandroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method private static w4(Landroidx/media3/common/g4$h;Landroidx/media3/common/g4$h;ZLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->M:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget p0, p1, Landroidx/media3/common/g4$h;->N:I

    .line 7
    return p0

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_1
    iget-object p2, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 14
    invoke-virtual {p2}, Landroidx/media3/common/o4;->z()Z

    .line 17
    move-result p2

    .line 18
    const/4 v0, -0x1

    .line 19
    if-eqz p2, :cond_2

    .line 21
    return v0

    .line 22
    :cond_2
    iget-object p2, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 24
    invoke-virtual {p2}, Landroidx/media3/common/o4;->z()Z

    .line 27
    move-result p2

    .line 28
    const/4 v1, 0x4

    .line 29
    if-eqz p2, :cond_3

    .line 31
    return v1

    .line 32
    :cond_3
    iget-object p2, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 34
    invoke-static {p0, p3, p4}, Landroidx/media3/common/g4;->o4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    .line 37
    move-result v2

    .line 38
    invoke-virtual {p2, v2}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    iget-object v2, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 44
    invoke-static {p1, p3, p4}, Landroidx/media3/common/g4;->o4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    .line 47
    move-result v3

    .line 48
    invoke-virtual {v2, v3}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    instance-of v3, p2, Landroidx/media3/common/g4$e;

    .line 54
    if-eqz v3, :cond_4

    .line 56
    instance-of v3, v2, Landroidx/media3/common/g4$e;

    .line 58
    if-nez v3, :cond_4

    .line 60
    return v0

    .line 61
    :cond_4
    invoke-virtual {v2, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result v3

    .line 65
    const/4 v4, 0x0

    .line 66
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 71
    if-eqz v3, :cond_8

    .line 73
    iget v3, p0, Landroidx/media3/common/g4$h;->F:I

    .line 75
    iget v7, p1, Landroidx/media3/common/g4$h;->F:I

    .line 77
    if-ne v3, v7, :cond_8

    .line 79
    iget v3, p0, Landroidx/media3/common/g4$h;->G:I

    .line 81
    iget v7, p1, Landroidx/media3/common/g4$h;->G:I

    .line 83
    if-eq v3, v7, :cond_5

    .line 85
    goto :goto_0

    .line 86
    :cond_5
    invoke-static {p0, p2, p4, p3}, Landroidx/media3/common/g4;->p4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)J

    .line 89
    move-result-wide v7

    .line 90
    invoke-static {p1, v2, p4, p3}, Landroidx/media3/common/g4;->p4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)J

    .line 93
    move-result-wide v1

    .line 94
    sub-long v1, v7, v1

    .line 96
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(J)J

    .line 99
    move-result-wide v1

    .line 100
    const-wide/16 v9, 0x3e8

    .line 102
    cmp-long p1, v1, v9

    .line 104
    if-gez p1, :cond_6

    .line 106
    return v0

    .line 107
    :cond_6
    invoke-static {p0, p2, p4}, Landroidx/media3/common/g4;->t4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;)J

    .line 110
    move-result-wide p0

    .line 111
    cmp-long p2, p0, v5

    .line 113
    if-eqz p2, :cond_7

    .line 115
    cmp-long p0, v7, p0

    .line 117
    if-ltz p0, :cond_7

    .line 119
    return v4

    .line 120
    :cond_7
    const/4 p0, 0x5

    .line 121
    return p0

    .line 122
    :cond_8
    :goto_0
    iget-object p1, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 124
    invoke-virtual {p1, p2}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 127
    move-result p1

    .line 128
    if-ne p1, v0, :cond_9

    .line 130
    return v1

    .line 131
    :cond_9
    invoke-static {p0, p2, p4, p3}, Landroidx/media3/common/g4;->p4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)J

    .line 134
    move-result-wide v0

    .line 135
    invoke-static {p0, p2, p4}, Landroidx/media3/common/g4;->t4(Landroidx/media3/common/g4$h;Ljava/lang/Object;Landroidx/media3/common/o4$b;)J

    .line 138
    move-result-wide p0

    .line 139
    cmp-long p2, p0, v5

    .line 141
    if-eqz p2, :cond_a

    .line 143
    cmp-long p0, v0, p0

    .line 145
    if-ltz p0, :cond_a

    .line 147
    return v4

    .line 148
    :cond_a
    const/4 p0, 0x3

    .line 149
    return p0
.end method

.method public static synthetic x3(Landroidx/media3/common/g4$h;Landroidx/media3/common/m1$g;)V
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h;->g:I

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/common/m1$g;->onRepeatModeChanged(I)V

    .line 6
    return-void
.end method

.method private static x4(Landroidx/media3/common/g4$h;ZLandroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)Landroidx/media3/common/m1$k;
    .locals 12

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/g4;->n4(Landroidx/media3/common/g4$h;)I

    .line 4
    move-result v2

    .line 5
    invoke-static {p0, p2, p3}, Landroidx/media3/common/g4;->o4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    .line 8
    move-result v5

    .line 9
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v5, p3, v1}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 23
    move-result-object p3

    .line 24
    iget-object p3, p3, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 26
    iget-object v0, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 28
    const-wide/16 v3, 0x0

    .line 30
    invoke-virtual {v0, v2, p2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 33
    move-result-object v0

    .line 34
    iget-object v0, v0, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 36
    iget-object v1, p2, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 38
    move-object v4, p3

    .line 39
    move-object v3, v1

    .line 40
    move-object v1, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p3, 0x0

    .line 43
    move-object v1, p3

    .line 44
    move-object v3, v1

    .line 45
    move-object v4, v3

    .line 46
    :goto_0
    const/4 p3, -0x1

    .line 47
    if-eqz p1, :cond_2

    .line 49
    iget-wide v6, p0, Landroidx/media3/common/g4$h;->O:J

    .line 51
    iget p1, p0, Landroidx/media3/common/g4$h;->F:I

    .line 53
    if-ne p1, p3, :cond_1

    .line 55
    move-wide p1, v6

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    iget-object p1, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 59
    invoke-interface {p1}, Landroidx/media3/common/g4$g;->get()J

    .line 62
    move-result-wide v8

    .line 63
    invoke-static {v8, v9, p0, p2}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 66
    move-result-wide p1

    .line 67
    :goto_1
    move-wide v8, p1

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    iget-object p1, p0, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 71
    invoke-interface {p1}, Landroidx/media3/common/g4$g;->get()J

    .line 74
    move-result-wide v6

    .line 75
    invoke-static {v6, v7, p0, p2}, Landroidx/media3/common/g4;->y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 78
    move-result-wide p1

    .line 79
    iget v0, p0, Landroidx/media3/common/g4$h;->F:I

    .line 81
    if-eq v0, p3, :cond_3

    .line 83
    iget-object p3, p0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 85
    invoke-interface {p3}, Landroidx/media3/common/g4$g;->get()J

    .line 88
    move-result-wide v6

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    move-wide v6, p1

    .line 91
    goto :goto_1

    .line 92
    :goto_2
    new-instance v0, Landroidx/media3/common/m1$k;

    .line 94
    iget v10, p0, Landroidx/media3/common/g4$h;->F:I

    .line 96
    iget v11, p0, Landroidx/media3/common/g4$h;->G:I

    .line 98
    invoke-direct/range {v0 .. v11}, Landroidx/media3/common/m1$k;-><init>(Ljava/lang/Object;ILandroidx/media3/common/z0;Ljava/lang/Object;IJJII)V

    .line 101
    return-object v0
.end method

.method public static synthetic y3(Landroidx/media3/common/g4$h;I)Landroidx/media3/common/g4$h;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4$h$a;->h0(I)Landroidx/media3/common/g4$h$a;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static y4(JLandroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p0, v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return-wide p0

    .line 11
    :cond_0
    iget-object p0, p2, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 13
    invoke-virtual {p0}, Landroidx/media3/common/o4;->z()Z

    .line 16
    move-result p0

    .line 17
    const-wide/16 v0, 0x0

    .line 19
    if-eqz p0, :cond_1

    .line 21
    return-wide v0

    .line 22
    :cond_1
    iget-object p0, p2, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 24
    iget p1, p2, Landroidx/media3/common/g4$h;->E:I

    .line 26
    const/4 p2, -0x1

    .line 27
    if-eq p1, p2, :cond_2

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const/4 p1, 0x0

    .line 31
    :goto_0
    invoke-virtual {p0, p1, p3, v0, v1}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 34
    move-result-object p0

    .line 35
    iget-wide p0, p0, Landroidx/media3/common/o4$d;->l:J

    .line 37
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 40
    move-result-wide p0

    .line 41
    return-wide p0
.end method

.method public static synthetic z3(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;III)Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 5
    invoke-static {p1, v0, v1}, Landroidx/media3/common/g4;->h4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p2, p3, p4}, Landroidx/media3/common/util/r1;->M1(Ljava/util/List;III)V

    .line 12
    iget-object p2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 14
    iget-object p0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 16
    invoke-static {p1, v0, p2, p0}, Landroidx/media3/common/g4;->A4(Landroidx/media3/common/g4$h;Ljava/util/List;Landroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$h;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public final A0()Landroidx/media3/common/e0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    .line 8
    return-object v0
.end method

.method public final B2(I)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x19

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p0, p1, v1}, Landroidx/media3/common/g4;->Q4(II)Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Landroidx/media3/common/m2;

    .line 22
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/m2;-><init>(Landroidx/media3/common/g4$h;I)V

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 29
    return-void
.end method

.method public final C0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->G:I

    .line 8
    return v0
.end method

.method public final C1(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x22

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->G4(I)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Landroidx/media3/common/y3;

    .line 21
    invoke-direct {v1, v0}, Landroidx/media3/common/y3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p0, p1, v1, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final E(Ljava/util/List;Z)V
    .locals 3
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
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    if-eqz p2, :cond_0

    .line 6
    const/4 v0, -0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 10
    iget v0, v0, Landroidx/media3/common/g4$h;->E:I

    .line 12
    :goto_0
    if-eqz p2, :cond_1

    .line 14
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget-object p2, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 22
    iget-object p2, p2, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 24
    invoke-interface {p2}, Landroidx/media3/common/g4$g;->get()J

    .line 27
    move-result-wide v1

    .line 28
    :goto_1
    invoke-direct {p0, p1, v0, v1, v2}, Landroidx/media3/common/g4;->f5(Ljava/util/List;IJ)V

    .line 31
    return-void
.end method

.method public final E2()Landroidx/media3/common/f1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 8
    return-object v0
.end method

.method protected E4(ILjava/util/List;)Lcom/google/common/util/concurrent/t1;
    .locals 0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final F0(Ljava/util/List;IJ)V
    .locals 2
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
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    const/4 v0, -0x1

    .line 5
    if-ne p2, v0, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 9
    iget p3, p2, Landroidx/media3/common/g4$h;->E:I

    .line 11
    iget-object p2, p2, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    .line 13
    invoke-interface {p2}, Landroidx/media3/common/g4$g;->get()J

    .line 16
    move-result-wide v0

    .line 17
    move p2, p3

    .line 18
    move-wide p3, v0

    .line 19
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/common/g4;->f5(Ljava/util/List;IJ)V

    .line 22
    return-void
.end method

.method public final F1()Landroidx/media3/common/text/e;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    .line 8
    return-object v0
.end method

.method public final F2()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-wide v0, v0, Landroidx/media3/common/g4$h;->j:J

    .line 8
    return-wide v0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_VIDEO_SURFACE"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method protected G4(I)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final H0()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-wide v0, v0, Landroidx/media3/common/g4$h;->k:J

    .line 8
    return-wide v0
.end method

.method public final H1(Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->o(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method protected H4(I)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final I(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x22

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->H4(I)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Landroidx/media3/common/a3;

    .line 21
    invoke-direct {v1, v0}, Landroidx/media3/common/a3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p0, p1, v1, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method protected I4(III)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final J(Landroid/view/SurfaceView;)V
    .locals 3
    .param p1    # Landroid/view/SurfaceView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1b

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    if-nez p1, :cond_1

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->Y4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Landroidx/media3/common/m3;

    .line 28
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/m3;-><init>(Landroidx/media3/common/g4$h;Landroid/view/SurfaceView;)V

    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 35
    return-void
.end method

.method protected final J2(IJIZ)V
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v7, 0x1

    .line 6
    const/4 v2, -0x1

    .line 7
    if-eq p1, v2, :cond_1

    .line 9
    if-ltz p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v3, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    move v3, v7

    .line 15
    :goto_1
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    iget-object v3, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 20
    invoke-direct {p0, p4}, Landroidx/media3/common/g4;->g5(I)Z

    .line 23
    move-result v6

    .line 24
    if-nez v6, :cond_2

    .line 26
    return-void

    .line 27
    :cond_2
    if-eq p1, v2, :cond_4

    .line 29
    invoke-virtual {p0}, Landroidx/media3/common/g4;->w()Z

    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_4

    .line 35
    iget-object v2, v3, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 37
    invoke-virtual {v2}, Landroidx/media3/common/o4;->z()Z

    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_3

    .line 43
    iget-object v2, v3, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 45
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 48
    move-result v2

    .line 49
    if-lt p1, v2, :cond_3

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    move v2, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    :goto_2
    move v2, v7

    .line 55
    :goto_3
    invoke-virtual/range {p0 .. p4}, Landroidx/media3/common/g4;->N4(IJI)Lcom/google/common/util/concurrent/t1;

    .line 58
    move-result-object v8

    .line 59
    new-instance v0, Landroidx/media3/common/s3;

    .line 61
    move-object v1, p0

    .line 62
    move v4, p1

    .line 63
    move-wide v5, p2

    .line 64
    invoke-direct/range {v0 .. v6}, Landroidx/media3/common/s3;-><init>(Landroidx/media3/common/g4;ZLandroidx/media3/common/g4$h;IJ)V

    .line 67
    xor-int/2addr v2, v7

    .line 68
    invoke-direct {p0, v8, v0, v2, p5}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 71
    return-void
.end method

.method protected J4()Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "Missing implementation to handle COMMAND_PREPARE"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public final K0()Landroidx/media3/common/f1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    .line 8
    return-object v0
.end method

.method protected K4()Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "Missing implementation to handle COMMAND_RELEASE"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public final L(Landroidx/media3/common/f1;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x13

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->U4(Landroidx/media3/common/f1;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroidx/media3/common/g3;

    .line 21
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/g3;-><init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/f1;)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final L1(Landroidx/media3/common/m1$g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->c(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method protected L4(II)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final M1()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->e:I

    .line 8
    return v0
.end method

.method protected M4(IILjava/util/List;)Lcom/google/common/util/concurrent/t1;
    .locals 0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/media3/common/g4;->E4(ILjava/util/List;)Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object p3

    .line 5
    if-ne p1, p2, :cond_0

    .line 7
    return-object p3

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/g4;->L4(II)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p1

    .line 12
    new-instance p2, Landroidx/media3/common/v3;

    .line 14
    invoke-direct {p2, p1}, Landroidx/media3/common/v3;-><init>(Lcom/google/common/util/concurrent/t1;)V

    .line 17
    invoke-static {p3, p2}, Landroidx/media3/common/util/r1;->O2(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/x;)Lcom/google/common/util/concurrent/t1;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final N1()Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 8
    return-object v0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle one of the COMMAND_SEEK_*"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final O(II)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    const/4 v0, 0x0

    .line 5
    if-ltz p1, :cond_0

    .line 7
    if-lt p2, p1, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    iget-object v1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 17
    iget-object v2, v1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 19
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x14

    .line 25
    invoke-direct {p0, v3}, Landroidx/media3/common/g4;->g5(I)Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_3

    .line 31
    if-eqz v2, :cond_3

    .line 33
    if-lt p1, v2, :cond_1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-static {p2, v2}, Ljava/lang/Math;->min(II)I

    .line 39
    move-result p2

    .line 40
    if-ne p1, p2, :cond_2

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/g4;->L4(II)Lcom/google/common/util/concurrent/t1;

    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Landroidx/media3/common/u3;

    .line 49
    invoke-direct {v3, p0, v1, p1, p2}, Landroidx/media3/common/u3;-><init>(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;II)V

    .line 52
    invoke-direct {p0, v2, v3, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 55
    :cond_3
    :goto_1
    return-void
.end method

.method public final O0(Landroidx/media3/common/t4;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1d

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->X4(Landroidx/media3/common/t4;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroidx/media3/common/b4;

    .line 21
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/b4;-><init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/t4;)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final O1()Landroid/os/Looper;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4;->h1:Landroid/os/Looper;

    .line 3
    return-object v0
.end method

.method protected O4(Landroidx/media3/common/h;Z)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/h;",
            "Z)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_SET_AUDIO_ATTRIBUTES"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final P(Landroid/view/SurfaceHolder;)V
    .locals 3
    .param p1    # Landroid/view/SurfaceHolder;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1b

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    if-nez p1, :cond_1

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->Y4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Landroidx/media3/common/k3;

    .line 28
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/k3;-><init>(Landroidx/media3/common/g4$h;Landroid/view/SurfaceHolder;)V

    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 35
    return-void
.end method

.method protected P4(ZI)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZI)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method protected Q4(II)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_SET_DEVICE_VOLUME or COMMAND_SET_DEVICE_VOLUME_WITH_FLAGS"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final R()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x18

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 17
    iget v1, v1, Landroidx/media3/common/g4$h;->q:F

    .line 19
    const/4 v2, 0x0

    .line 20
    cmpl-float v1, v1, v2

    .line 22
    if-nez v1, :cond_1

    .line 24
    iget v1, v0, Landroidx/media3/common/g4$h;->r:F

    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-virtual {p0, v1, v2}, Landroidx/media3/common/g4;->a5(FI)Lcom/google/common/util/concurrent/t1;

    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Landroidx/media3/common/q1;

    .line 33
    invoke-direct {v2, v0}, Landroidx/media3/common/q1;-><init>(Landroidx/media3/common/g4$h;)V

    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-direct {p0, v1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public final R1(Landroid/view/TextureView;)V
    .locals 4
    .param p1    # Landroid/view/TextureView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1b

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    if-nez p1, :cond_1

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {p1}, Landroid/view/TextureView;->isAvailable()Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 28
    new-instance v1, Landroidx/media3/common/util/v0;

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 33
    move-result v2

    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 37
    move-result v3

    .line 38
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/util/v0;-><init>(II)V

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    sget-object v1, Landroidx/media3/common/util/v0;->d:Landroidx/media3/common/util/v0;

    .line 44
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->Y4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 47
    move-result-object p1

    .line 48
    new-instance v2, Landroidx/media3/common/x2;

    .line 50
    invoke-direct {v2, v0, v1}, Landroidx/media3/common/x2;-><init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/util/v0;)V

    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-direct {p0, p1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 57
    return-void
.end method

.method protected R4(Ljava/util/List;IJ)Lcom/google/common/util/concurrent/t1;
    .locals 0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string p2, "Missing implementation to handle COMMAND_SET_MEDIA_ITEM(S)"

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final S0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-boolean v0, v0, Landroidx/media3/common/g4$h;->w:Z

    .line 8
    return v0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_PLAY_PAUSE"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_SPEED_AND_PITCH"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_PLAYLIST_METADATA"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_REPEAT_MODE"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final W()Landroidx/media3/common/x4;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 8
    return-object v0
.end method

.method public final W0()J
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/common/g4;->l4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 11
    move-result-wide v0

    .line 12
    iget-object v2, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 14
    iget-object v3, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 16
    invoke-static {v2, v3}, Landroidx/media3/common/g4;->m4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 19
    move-result-wide v2

    .line 20
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 23
    move-result-wide v0

    .line 24
    return-wide v0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_SHUFFLE_MODE"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final X1()Landroidx/media3/common/m1$c;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    .line 8
    return-object v0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_TRACK_SELECTION_PARAMETERS"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final Y1()Landroidx/media3/common/b5;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    .line 8
    return-object v0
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

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_VIDEO_SURFACE"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method protected Z4(F)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    const-string v0, "Missing implementation to handle COMMAND_SET_VOLUME"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final a()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-boolean v0, v0, Landroidx/media3/common/g4$h;->i:Z

    .line 8
    return v0
.end method

.method public final a0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->F:I

    .line 8
    return v0
.end method

.method public final a2()F
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->q:F

    .line 8
    return v0
.end method

.method protected a5(FI)Lcom/google/common/util/concurrent/t1;
    .locals 0
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FI)",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->Z4(F)Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final b()J
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/common/g4;->w()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 12
    iget-object v0, v0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 14
    invoke-virtual {p0}, Landroidx/media3/common/g4;->x0()I

    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 24
    iget-object v0, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 26
    iget-object v1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 28
    iget v2, v1, Landroidx/media3/common/g4$h;->F:I

    .line 30
    iget v1, v1, Landroidx/media3/common/g4$h;->G:I

    .line 32
    invoke-virtual {v0, v2, v1}, Landroidx/media3/common/o4$b;->d(II)J

    .line 35
    move-result-wide v0

    .line 36
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 39
    move-result-wide v0

    .line 40
    return-wide v0

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/n;->w0()J

    .line 44
    move-result-wide v0

    .line 45
    return-wide v0
.end method

.method public final b1()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/common/g4;->w()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 12
    iget-object v0, v0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 14
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/g4;->h2()J

    .line 22
    move-result-wide v0

    .line 23
    return-wide v0
.end method

.method public final b2(II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x21

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/g4;->Q4(II)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p2

    .line 19
    new-instance v1, Landroidx/media3/common/d3;

    .line 21
    invoke-direct {v1, v0, p1}, Landroidx/media3/common/d3;-><init>(Landroidx/media3/common/g4$h;I)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, p2, v1, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method protected b5()Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation

    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "Missing implementation to handle COMMAND_STOP"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method public final c(Landroidx/media3/common/l1;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0xd

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->T4(Landroidx/media3/common/l1;)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroidx/media3/common/z3;

    .line 21
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/z3;-><init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/l1;)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method protected final c5()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->j1:Ljava/util/Set;

    .line 6
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-boolean v0, p0, Landroidx/media3/common/g4;->m1:Z

    .line 14
    if-eqz v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/g4;->z4()Landroidx/media3/common/g4$h;

    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {p0, v0, v1, v1}, Landroidx/media3/common/g4;->h5(Landroidx/media3/common/g4$h;ZZ)V

    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public final d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    .line 8
    return-object v0
.end method

.method public final d0(Z)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1a

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p0, p1, v1}, Landroidx/media3/common/g4;->P4(ZI)Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Landroidx/media3/common/n3;

    .line 22
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/n3;-><init>(Landroidx/media3/common/g4$h;Z)V

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 29
    return-void
.end method

.method public final e()Landroidx/media3/common/PlaybackException;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    .line 8
    return-object v0
.end method

.method public final e1(ZI)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x22

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/g4;->P4(ZI)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p2

    .line 19
    new-instance v1, Landroidx/media3/common/a4;

    .line 21
    invoke-direct {v1, v0, p1}, Landroidx/media3/common/a4;-><init>(Landroidx/media3/common/g4$h;Z)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, p2, v1, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final f()Landroidx/media3/common/h;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    .line 8
    return-object v0
.end method

.method public final g(F)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x18

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, p1, v1}, Landroidx/media3/common/g4;->a5(FI)Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object v2

    .line 20
    new-instance v3, Landroidx/media3/common/j3;

    .line 22
    invoke-direct {v3, v0, p1}, Landroidx/media3/common/j3;-><init>(Landroidx/media3/common/g4$h;F)V

    .line 25
    invoke-direct {p0, v2, v3, v1, v1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final g0()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x18

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 17
    iget v1, v1, Landroidx/media3/common/g4$h;->q:F

    .line 19
    const/4 v2, 0x0

    .line 20
    cmpl-float v1, v1, v2

    .line 22
    if-eqz v1, :cond_1

    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {p0, v2, v1}, Landroidx/media3/common/g4;->a5(FI)Lcom/google/common/util/concurrent/t1;

    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Landroidx/media3/common/u2;

    .line 31
    invoke-direct {v2, v0}, Landroidx/media3/common/u2;-><init>(Landroidx/media3/common/g4$h;)V

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-direct {p0, v1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public final g1(Landroid/view/Surface;)V
    .locals 0
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public final g2()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 5
    return-void
.end method

.method public final getPlaybackState()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->d:I

    .line 8
    return v0
.end method

.method public final getRepeatMode()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->g:I

    .line 8
    return v0
.end method

.method public final h2()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/common/g4;->m4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public final i0()V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1a

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p0, v1}, Landroidx/media3/common/g4;->H4(I)Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Landroidx/media3/common/q3;

    .line 22
    invoke-direct {v2, v0}, Landroidx/media3/common/q3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p0, v1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 29
    return-void
.end method

.method public final j2(ILjava/util/List;)V
    .locals 4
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
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    const/4 v0, 0x0

    .line 5
    if-ltz p1, :cond_0

    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iget-object v1, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 15
    iget-object v2, v1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 17
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x14

    .line 23
    invoke-direct {p0, v3}, Landroidx/media3/common/g4;->g5(I)Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_2

    .line 29
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/g4;->E4(ILjava/util/List;)Lcom/google/common/util/concurrent/t1;

    .line 43
    move-result-object v2

    .line 44
    new-instance v3, Landroidx/media3/common/b3;

    .line 46
    invoke-direct {v3, p0, v1, p2, p1}, Landroidx/media3/common/b3;-><init>(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;Ljava/util/List;I)V

    .line 49
    invoke-direct {p0, v2, v3, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 52
    :cond_2
    :goto_1
    return-void
.end method

.method public final k0()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    .line 8
    return-object v0
.end method

.method protected final k5()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/g4;->h1:Landroid/os/Looper;

    .line 7
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/media3/common/g4;->h1:Landroid/os/Looper;

    .line 24
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 31
    move-result-object v1

    .line 32
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    const-string v1, "Player is accessed on the wrong thread.\nCurrent thread: \'%s\'\nExpected thread: \'%s\'\n"

    .line 38
    invoke-static {v1, v0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 44
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw v1
.end method

.method public final l0(Landroid/view/SurfaceHolder;)V
    .locals 0
    .param p1    # Landroid/view/SurfaceHolder;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public final m2()J
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/common/g4;->w()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 12
    iget-object v0, v0, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    .line 14
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 17
    move-result-wide v0

    .line 18
    iget-object v2, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 20
    iget-object v2, v2, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 22
    invoke-interface {v2}, Landroidx/media3/common/g4$g;->get()J

    .line 25
    move-result-wide v2

    .line 26
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 29
    move-result-wide v0

    .line 30
    return-wide v0

    .line 31
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/g4;->W0()J

    .line 34
    move-result-wide v0

    .line 35
    return-wide v0
.end method

.method public final n0()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->v:I

    .line 8
    return v0
.end method

.method public final n1()V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1a

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p0, v1}, Landroidx/media3/common/g4;->G4(I)Lcom/google/common/util/concurrent/t1;

    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Landroidx/media3/common/e3;

    .line 22
    invoke-direct {v2, v0}, Landroidx/media3/common/e3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p0, v1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 29
    return-void
.end method

.method public final p(IILjava/util/List;)V
    .locals 8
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
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    const/4 v0, 0x0

    .line 5
    if-ltz p1, :cond_0

    .line 7
    if-gt p1, p2, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    iget-object v4, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 17
    iget-object v1, v4, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 19
    invoke-virtual {v1}, Landroidx/media3/common/o4;->y()I

    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x14

    .line 25
    invoke-direct {p0, v2}, Landroidx/media3/common/g4;->g5(I)Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 31
    if-le p1, v1, :cond_2

    .line 33
    :cond_1
    move-object v3, p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 38
    move-result v6

    .line 39
    invoke-virtual {p0, p1, v6, p3}, Landroidx/media3/common/g4;->M4(IILjava/util/List;)Lcom/google/common/util/concurrent/t1;

    .line 42
    move-result-object p2

    .line 43
    new-instance v2, Landroidx/media3/common/t2;

    .line 45
    move-object v3, p0

    .line 46
    move v7, p1

    .line 47
    move-object v5, p3

    .line 48
    invoke-direct/range {v2 .. v7}, Landroidx/media3/common/t2;-><init>(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;Ljava/util/List;II)V

    .line 51
    invoke-direct {p0, p2, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 54
    :goto_1
    return-void
.end method

.method public final p0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-boolean v0, v0, Landroidx/media3/common/g4$h;->b:Z

    .line 8
    return v0
.end method

.method public final prepare()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/g4;->J4()Lcom/google/common/util/concurrent/t1;

    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Landroidx/media3/common/x3;

    .line 20
    invoke-direct {v2, v0}, Landroidx/media3/common/x3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p0, v1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 27
    return-void
.end method

.method public final q0(Z)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0xe

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->W4(Z)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroidx/media3/common/c3;

    .line 21
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/c3;-><init>(Landroidx/media3/common/g4$h;Z)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final q1()Landroidx/media3/common/util/v0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    .line 8
    return-object v0
.end method

.method public final release()V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x20

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/g4;->K4()Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroidx/media3/common/l3;

    .line 21
    invoke-direct {v2, v0}, Landroidx/media3/common/l3;-><init>(Landroidx/media3/common/g4$h;)V

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct {p0, v1, v2, v3, v3}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    const/4 v1, 0x1

    .line 29
    iput-boolean v1, p0, Landroidx/media3/common/g4;->m1:Z

    .line 31
    iget-object v2, p0, Landroidx/media3/common/g4;->g1:Landroidx/media3/common/util/b0;

    .line 33
    invoke-virtual {v2}, Landroidx/media3/common/util/b0;->n()V

    .line 36
    iget-object v2, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 38
    invoke-virtual {v2}, Landroidx/media3/common/g4$h;->b()Landroidx/media3/common/g4$h$a;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2, v1}, Landroidx/media3/common/g4$h$a;->o0(I)Landroidx/media3/common/g4$h$a;

    .line 45
    sget-object v1, Landroidx/media3/common/g4$g;->a:Landroidx/media3/common/g4$g;

    .line 47
    invoke-virtual {v2, v1}, Landroidx/media3/common/g4$h$a;->B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 50
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 52
    invoke-static {v0, v1}, Landroidx/media3/common/g4;->m4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;)J

    .line 55
    move-result-wide v4

    .line 56
    new-instance v1, Landroidx/media3/common/i4;

    .line 58
    invoke-direct {v1, v4, v5}, Landroidx/media3/common/i4;-><init>(J)V

    .line 61
    invoke-virtual {v2, v1}, Landroidx/media3/common/g4$h$a;->a0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 64
    iget-object v0, v0, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    .line 66
    invoke-virtual {v2, v0}, Landroidx/media3/common/g4$h$a;->U(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;

    .line 69
    invoke-virtual {v2, v3}, Landroidx/media3/common/g4$h$a;->j0(Z)Landroidx/media3/common/g4$h$a;

    .line 72
    invoke-virtual {v2}, Landroidx/media3/common/g4$h$a;->S()Landroidx/media3/common/g4$h;

    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 78
    return-void
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->p:I

    .line 8
    return v0
.end method

.method public final s2()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    invoke-static {v0}, Landroidx/media3/common/g4;->n4(Landroidx/media3/common/g4$h;)I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public final setRepeatMode(I)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0xf

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->V4(I)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroidx/media3/common/h3;

    .line 21
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/h3;-><init>(Landroidx/media3/common/g4$h;I)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final stop()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/g4;->b5()Lcom/google/common/util/concurrent/t1;

    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Landroidx/media3/common/w3;

    .line 20
    invoke-direct {v2, p0, v0}, Landroidx/media3/common/w3;-><init>(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;)V

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p0, v1, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 27
    return-void
.end method

.method public final t0()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-wide v0, v0, Landroidx/media3/common/g4$h;->l:J

    .line 8
    return-wide v0
.end method

.method protected u4(Landroidx/media3/common/z0;)Landroidx/media3/common/g4$c;
    .locals 2
    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/g4$c$a;

    .line 3
    new-instance v1, Landroidx/media3/common/g4$e;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-direct {v0, v1}, Landroidx/media3/common/g4$c$a;-><init>(Ljava/lang/Object;)V

    .line 11
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$c$a;->z(Landroidx/media3/common/z0;)Landroidx/media3/common/g4$c$a;

    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$c$a;->u(Z)Landroidx/media3/common/g4$c$a;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/media3/common/g4$c$a;->v(Z)Landroidx/media3/common/g4$c$a;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/common/g4$c$a;->q()Landroidx/media3/common/g4$c;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final v(Landroid/view/Surface;)V
    .locals 2
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x1b

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    if-nez p1, :cond_1

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->Y4(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 25
    move-result-object p1

    .line 26
    new-instance v1, Landroidx/media3/common/w2;

    .line 28
    invoke-direct {v1, v0}, Landroidx/media3/common/w2;-><init>(Landroidx/media3/common/g4$h;)V

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p0, p1, v1, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 35
    return-void
.end method

.method public final v2(Landroid/view/SurfaceView;)V
    .locals 0
    .param p1    # Landroid/view/SurfaceView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method protected v4(Landroidx/media3/common/g4$h;)Landroidx/media3/common/g4$h;
    .locals 0
    .annotation build Ly5/g;
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method

.method public final w()Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget v0, v0, Landroidx/media3/common/g4$h;->F:I

    .line 8
    const/4 v1, -0x1

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final x()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v0, v0, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    .line 8
    invoke-interface {v0}, Landroidx/media3/common/g4$g;->get()J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public final x0()I
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 8
    iget-object v2, p0, Landroidx/media3/common/g4;->k1:Landroidx/media3/common/o4$b;

    .line 10
    invoke-static {v0, v1, v2}, Landroidx/media3/common/g4;->o4(Landroidx/media3/common/g4$h;Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final x2(III)V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    const/4 v0, 0x0

    .line 5
    if-ltz p1, :cond_0

    .line 7
    if-lt p2, p1, :cond_0

    .line 9
    if-ltz p3, :cond_0

    .line 11
    const/4 v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v0

    .line 14
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 17
    iget-object v4, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 19
    iget-object v1, v4, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 21
    invoke-virtual {v1}, Landroidx/media3/common/o4;->y()I

    .line 24
    move-result v1

    .line 25
    const/16 v2, 0x14

    .line 27
    invoke-direct {p0, v2}, Landroidx/media3/common/g4;->g5(I)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    if-eqz v1, :cond_1

    .line 35
    if-lt p1, v1, :cond_2

    .line 37
    :cond_1
    :goto_1
    move-object v3, p0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 42
    move-result v6

    .line 43
    sub-int p2, v6, p1

    .line 45
    sub-int/2addr v1, p2

    .line 46
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    .line 49
    move-result v7

    .line 50
    if-eq p1, v6, :cond_1

    .line 52
    if-ne v7, p1, :cond_3

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-virtual {p0, p1, v6, v7}, Landroidx/media3/common/g4;->I4(III)Lcom/google/common/util/concurrent/t1;

    .line 58
    move-result-object p2

    .line 59
    new-instance v2, Landroidx/media3/common/p3;

    .line 61
    move-object v3, p0

    .line 62
    move v5, p1

    .line 63
    invoke-direct/range {v2 .. v7}, Landroidx/media3/common/p3;-><init>(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;III)V

    .line 66
    invoke-direct {p0, p2, v2, v0, v0}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 69
    :goto_2
    return-void
.end method

.method public final y0(Landroid/view/TextureView;)V
    .locals 0
    .param p1    # Landroid/view/TextureView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4;->j4(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public final z0(Landroidx/media3/common/h;Z)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/16 v1, 0x23

    .line 8
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/media3/common/g4;->O4(Landroidx/media3/common/h;Z)Lcom/google/common/util/concurrent/t1;

    .line 18
    move-result-object p2

    .line 19
    new-instance v1, Landroidx/media3/common/r3;

    .line 21
    invoke-direct {v1, v0, p1}, Landroidx/media3/common/r3;-><init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/h;)V

    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-direct {p0, p2, v1, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 28
    return-void
.end method

.method public final z1(Z)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {p0, v1}, Landroidx/media3/common/g4;->g5(I)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/g4;->S4(Z)Lcom/google/common/util/concurrent/t1;

    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Landroidx/media3/common/b2;

    .line 20
    invoke-direct {v2, v0, p1}, Landroidx/media3/common/b2;-><init>(Landroidx/media3/common/g4$h;Z)V

    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-direct {p0, v1, v2, p1, p1}, Landroidx/media3/common/g4;->j5(Lcom/google/common/util/concurrent/t1;Lcom/google/common/base/s0;ZZ)V

    .line 27
    return-void
.end method

.method public final z2()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/g4;->l5()V

    .line 4
    iget-object v0, p0, Landroidx/media3/common/g4;->l1:Landroidx/media3/common/g4$h;

    .line 6
    iget-boolean v0, v0, Landroidx/media3/common/g4$h;->h:Z

    .line 8
    return v0
.end method

.method protected abstract z4()Landroidx/media3/common/g4$h;
    .annotation build Ly5/g;
    .end annotation
.end method
