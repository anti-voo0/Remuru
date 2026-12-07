.class public final Landroidx/camera/core/u2;
.super Landroidx/camera/core/t3;
.source "Preview.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/u2$c;,
        Landroidx/camera/core/u2$b;,
        Landroidx/camera/core/u2$a;
    }
.end annotation


# static fields
.field private static final A:Ljava/util/concurrent/Executor;

.field public static final y:Landroidx/camera/core/u2$b;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field private static final z:Ljava/lang/String;


# instance fields
.field private q:Landroidx/camera/core/u2$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private r:Ljava/util/concurrent/Executor;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field s:Landroidx/camera/core/impl/z2$b;

.field private t:Landroidx/camera/core/impl/DeferrableSurface;

.field private u:Landroidx/camera/core/processing/n0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field v:Landroidx/camera/core/r3;
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Landroidx/camera/core/processing/v0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x:Landroidx/camera/core/impl/z2$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "Preview"

    sput-object v0, Landroidx/camera/core/u2;->z:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/camera/core/u2$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/camera/core/u2;->y:Landroidx/camera/core/u2$b;

    .line 8
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->f()Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/camera/core/u2;->A:Ljava/util/concurrent/Executor;

    .line 14
    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/p2;)V
    .locals 0
    .param p1    # Landroidx/camera/core/impl/p2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/core/t3;-><init>(Landroidx/camera/core/impl/s3;)V

    .line 4
    sget-object p1, Landroidx/camera/core/u2;->A:Ljava/util/concurrent/Executor;

    .line 6
    iput-object p1, p0, Landroidx/camera/core/u2;->r:Ljava/util/concurrent/Executor;

    .line 8
    return-void
.end method

.method private B0(Landroidx/camera/core/impl/i0;)Z
    .locals 1
    .param p1    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/camera/core/impl/i0;->s()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/camera/core/t3;->F(Landroidx/camera/core/impl/i0;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private C0(Landroidx/camera/core/impl/p2;Landroidx/camera/core/impl/f3;)V
    .locals 0
    .param p1    # Landroidx/camera/core/impl/p2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/f3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/u2;->k0(Landroidx/camera/core/impl/p2;Landroidx/camera/core/impl/f3;)Landroidx/camera/core/impl/z2$b;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/camera/core/u2;->s:Landroidx/camera/core/impl/z2$b;

    .line 7
    invoke-virtual {p1}, Landroidx/camera/core/impl/z2$b;->p()Landroidx/camera/core/impl/z2;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroidx/camera/core/a1;->a(Ljava/lang/Object;)Ljava/util/List;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/camera/core/t3;->c0(Ljava/util/List;)V

    .line 18
    return-void
.end method

.method public static synthetic f0(Landroidx/camera/core/u2;Landroidx/camera/core/impl/z2;Landroidx/camera/core/impl/z2$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->g()Landroidx/camera/core/impl/i0;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/camera/core/impl/p2;

    .line 14
    invoke-virtual {p0}, Landroidx/camera/core/t3;->e()Landroidx/camera/core/impl/f3;

    .line 17
    move-result-object p2

    .line 18
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/u2;->C0(Landroidx/camera/core/impl/p2;Landroidx/camera/core/impl/f3;)V

    .line 21
    invoke-virtual {p0}, Landroidx/camera/core/t3;->J()V

    .line 24
    return-void
.end method

.method public static synthetic g0(Landroidx/camera/core/u2;Landroidx/camera/core/impl/i0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 3
    invoke-direct {p0, v0, p1}, Landroidx/camera/core/u2;->v0(Landroidx/camera/core/processing/n0;Landroidx/camera/core/impl/i0;)V

    .line 6
    return-void
.end method

.method public static synthetic h0(Landroidx/camera/core/u2$c;Landroidx/camera/core/r3;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/camera/core/u2$c;->a(Landroidx/camera/core/r3;)V

    .line 4
    return-void
.end method

.method private i0(Landroidx/camera/core/impl/z2$b;Landroidx/camera/core/impl/f3;)V
    .locals 3
    .param p1    # Landroidx/camera/core/impl/z2$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/f3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/u2;->q:Landroidx/camera/core/u2$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/camera/core/u2;->t:Landroidx/camera/core/impl/DeferrableSurface;

    .line 7
    invoke-virtual {p2}, Landroidx/camera/core/impl/f3;->b()Landroidx/camera/core/m0;

    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p0}, Landroidx/camera/core/t3;->p()Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Landroidx/camera/core/t3;->n()I

    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1, v0, p2, v1, v2}, Landroidx/camera/core/impl/z2$b;->n(Landroidx/camera/core/impl/DeferrableSurface;Landroidx/camera/core/m0;Ljava/lang/String;I)Landroidx/camera/core/impl/z2$b;

    .line 22
    :cond_0
    iget-object p2, p0, Landroidx/camera/core/u2;->x:Landroidx/camera/core/impl/z2$c;

    .line 24
    if-eqz p2, :cond_1

    .line 26
    invoke-virtual {p2}, Landroidx/camera/core/impl/z2$c;->b()V

    .line 29
    :cond_1
    new-instance p2, Landroidx/camera/core/impl/z2$c;

    .line 31
    new-instance v0, Landroidx/camera/core/t2;

    .line 33
    invoke-direct {v0, p0}, Landroidx/camera/core/t2;-><init>(Landroidx/camera/core/u2;)V

    .line 36
    invoke-direct {p2, v0}, Landroidx/camera/core/impl/z2$c;-><init>(Landroidx/camera/core/impl/z2$d;)V

    .line 39
    iput-object p2, p0, Landroidx/camera/core/u2;->x:Landroidx/camera/core/impl/z2$c;

    .line 41
    invoke-virtual {p1, p2}, Landroidx/camera/core/impl/z2$b;->v(Landroidx/camera/core/impl/z2$d;)Landroidx/camera/core/impl/z2$b;

    .line 44
    return-void
.end method

.method private j0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/u2;->x:Landroidx/camera/core/impl/z2$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/camera/core/impl/z2$c;->b()V

    .line 9
    iput-object v1, p0, Landroidx/camera/core/u2;->x:Landroidx/camera/core/impl/z2$c;

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/u2;->t:Landroidx/camera/core/impl/DeferrableSurface;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {v0}, Landroidx/camera/core/impl/DeferrableSurface;->d()V

    .line 18
    iput-object v1, p0, Landroidx/camera/core/u2;->t:Landroidx/camera/core/impl/DeferrableSurface;

    .line 20
    :cond_1
    iget-object v0, p0, Landroidx/camera/core/u2;->w:Landroidx/camera/core/processing/v0;

    .line 22
    if-eqz v0, :cond_2

    .line 24
    invoke-virtual {v0}, Landroidx/camera/core/processing/v0;->release()V

    .line 27
    iput-object v1, p0, Landroidx/camera/core/u2;->w:Landroidx/camera/core/processing/v0;

    .line 29
    :cond_2
    iget-object v0, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 31
    if-eqz v0, :cond_3

    .line 33
    invoke-virtual {v0}, Landroidx/camera/core/processing/n0;->i()V

    .line 36
    iput-object v1, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 38
    :cond_3
    iput-object v1, p0, Landroidx/camera/core/u2;->v:Landroidx/camera/core/r3;

    .line 40
    return-void
.end method

.method private k0(Landroidx/camera/core/impl/p2;Landroidx/camera/core/impl/f3;)Landroidx/camera/core/impl/z2$b;
    .locals 13
    .param p1    # Landroidx/camera/core/impl/p2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/f3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-virtual {p0}, Landroidx/camera/core/t3;->g()Landroidx/camera/core/impl/i0;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    invoke-direct {p0}, Landroidx/camera/core/u2;->j0()V

    .line 14
    iget-object v1, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 16
    if-nez v1, :cond_0

    .line 18
    const/4 v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    const/4 v2, 0x0

    .line 22
    invoke-static {v1, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 25
    new-instance v3, Landroidx/camera/core/processing/n0;

    .line 27
    invoke-virtual {p0}, Landroidx/camera/core/t3;->w()Landroid/graphics/Matrix;

    .line 30
    move-result-object v7

    .line 31
    invoke-interface {v0}, Landroidx/camera/core/impl/i0;->s()Z

    .line 34
    move-result v8

    .line 35
    invoke-virtual {p2}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 38
    move-result-object v1

    .line 39
    invoke-direct {p0, v1}, Landroidx/camera/core/u2;->m0(Landroid/util/Size;)Landroid/graphics/Rect;

    .line 42
    move-result-object v9

    .line 43
    invoke-static {v9}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    invoke-virtual {p0, v0}, Landroidx/camera/core/t3;->F(Landroidx/camera/core/impl/i0;)Z

    .line 49
    move-result v1

    .line 50
    invoke-virtual {p0, v0, v1}, Landroidx/camera/core/t3;->r(Landroidx/camera/core/impl/i0;Z)I

    .line 53
    move-result v10

    .line 54
    invoke-virtual {p0}, Landroidx/camera/core/t3;->d()I

    .line 57
    move-result v11

    .line 58
    invoke-direct {p0, v0}, Landroidx/camera/core/u2;->B0(Landroidx/camera/core/impl/i0;)Z

    .line 61
    move-result v12

    .line 62
    const/4 v4, 0x1

    .line 63
    const/16 v5, 0x22

    .line 65
    move-object v6, p2

    .line 66
    invoke-direct/range {v3 .. v12}, Landroidx/camera/core/processing/n0;-><init>(IILandroidx/camera/core/impl/f3;Landroid/graphics/Matrix;ZLandroid/graphics/Rect;IIZ)V

    .line 69
    iput-object v3, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 71
    invoke-virtual {p0}, Landroidx/camera/core/t3;->l()Landroidx/camera/core/r;

    .line 74
    move-result-object p2

    .line 75
    if-eqz p2, :cond_1

    .line 77
    new-instance v1, Landroidx/camera/core/processing/v0;

    .line 79
    invoke-virtual {p2}, Landroidx/camera/core/r;->a()Landroidx/camera/core/processing/r0;

    .line 82
    move-result-object p2

    .line 83
    invoke-direct {v1, v0, p2}, Landroidx/camera/core/processing/v0;-><init>(Landroidx/camera/core/impl/i0;Landroidx/camera/core/processing/r0;)V

    .line 86
    iput-object v1, p0, Landroidx/camera/core/u2;->w:Landroidx/camera/core/processing/v0;

    .line 88
    iget-object p2, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 90
    new-instance v1, Landroidx/camera/core/r2;

    .line 92
    invoke-direct {v1, p0}, Landroidx/camera/core/r2;-><init>(Landroidx/camera/core/u2;)V

    .line 95
    invoke-virtual {p2, v1}, Landroidx/camera/core/processing/n0;->e(Ljava/lang/Runnable;)V

    .line 98
    iget-object p2, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 100
    invoke-static {p2}, Landroidx/camera/core/processing/util/h;->j(Landroidx/camera/core/processing/n0;)Landroidx/camera/core/processing/util/h;

    .line 103
    move-result-object p2

    .line 104
    iget-object v1, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 106
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 109
    move-result-object v2

    .line 110
    invoke-static {v1, v2}, Landroidx/camera/core/processing/v0$b;->c(Landroidx/camera/core/processing/n0;Ljava/util/List;)Landroidx/camera/core/processing/v0$b;

    .line 113
    move-result-object v1

    .line 114
    iget-object v2, p0, Landroidx/camera/core/u2;->w:Landroidx/camera/core/processing/v0;

    .line 116
    invoke-virtual {v2, v1}, Landroidx/camera/core/processing/v0;->j(Landroidx/camera/core/processing/v0$b;)Landroidx/camera/core/processing/v0$c;

    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v1, p2}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    move-result-object p2

    .line 124
    check-cast p2, Landroidx/camera/core/processing/n0;

    .line 126
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    new-instance v1, Landroidx/camera/core/s2;

    .line 131
    invoke-direct {v1, p0, v0}, Landroidx/camera/core/s2;-><init>(Landroidx/camera/core/u2;Landroidx/camera/core/impl/i0;)V

    .line 134
    invoke-virtual {p2, v1}, Landroidx/camera/core/processing/n0;->e(Ljava/lang/Runnable;)V

    .line 137
    invoke-virtual {p2, v0}, Landroidx/camera/core/processing/n0;->k(Landroidx/camera/core/impl/i0;)Landroidx/camera/core/r3;

    .line 140
    move-result-object p2

    .line 141
    iput-object p2, p0, Landroidx/camera/core/u2;->v:Landroidx/camera/core/r3;

    .line 143
    iget-object p2, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 145
    invoke-virtual {p2}, Landroidx/camera/core/processing/n0;->o()Landroidx/camera/core/impl/DeferrableSurface;

    .line 148
    move-result-object p2

    .line 149
    iput-object p2, p0, Landroidx/camera/core/u2;->t:Landroidx/camera/core/impl/DeferrableSurface;

    .line 151
    goto :goto_1

    .line 152
    :cond_1
    iget-object p2, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 154
    new-instance v1, Landroidx/camera/core/r2;

    .line 156
    invoke-direct {v1, p0}, Landroidx/camera/core/r2;-><init>(Landroidx/camera/core/u2;)V

    .line 159
    invoke-virtual {p2, v1}, Landroidx/camera/core/processing/n0;->e(Ljava/lang/Runnable;)V

    .line 162
    iget-object p2, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 164
    invoke-virtual {p2, v0}, Landroidx/camera/core/processing/n0;->k(Landroidx/camera/core/impl/i0;)Landroidx/camera/core/r3;

    .line 167
    move-result-object p2

    .line 168
    iput-object p2, p0, Landroidx/camera/core/u2;->v:Landroidx/camera/core/r3;

    .line 170
    invoke-virtual {p2}, Landroidx/camera/core/r3;->m()Landroidx/camera/core/impl/DeferrableSurface;

    .line 173
    move-result-object p2

    .line 174
    iput-object p2, p0, Landroidx/camera/core/u2;->t:Landroidx/camera/core/impl/DeferrableSurface;

    .line 176
    :goto_1
    iget-object p2, p0, Landroidx/camera/core/u2;->q:Landroidx/camera/core/u2$c;

    .line 178
    if-eqz p2, :cond_2

    .line 180
    invoke-direct {p0}, Landroidx/camera/core/u2;->w0()V

    .line 183
    :cond_2
    invoke-virtual {v6}, Landroidx/camera/core/impl/f3;->e()Landroid/util/Size;

    .line 186
    move-result-object p2

    .line 187
    invoke-static {p1, p2}, Landroidx/camera/core/impl/z2$b;->r(Landroidx/camera/core/impl/s3;Landroid/util/Size;)Landroidx/camera/core/impl/z2$b;

    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {v6}, Landroidx/camera/core/impl/f3;->c()Landroid/util/Range;

    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {p2, v0}, Landroidx/camera/core/impl/z2$b;->w(Landroid/util/Range;)Landroidx/camera/core/impl/z2$b;

    .line 198
    invoke-interface {p1}, Landroidx/camera/core/impl/s3;->x()I

    .line 201
    move-result p1

    .line 202
    invoke-virtual {p2, p1}, Landroidx/camera/core/impl/z2$b;->A(I)Landroidx/camera/core/impl/z2$b;

    .line 205
    invoke-virtual {v6}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 208
    move-result-object p1

    .line 209
    if-eqz p1, :cond_3

    .line 211
    invoke-virtual {v6}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 214
    move-result-object p1

    .line 215
    invoke-virtual {p2, p1}, Landroidx/camera/core/impl/z2$b;->g(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/z2$b;

    .line 218
    :cond_3
    invoke-direct {p0, p2, v6}, Landroidx/camera/core/u2;->i0(Landroidx/camera/core/impl/z2$b;Landroidx/camera/core/impl/f3;)V

    .line 221
    return-object p2
.end method

.method private m0(Landroid/util/Size;)Landroid/graphics/Rect;
    .locals 3
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->C()Landroid/graphics/Rect;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/camera/core/t3;->C()Landroid/graphics/Rect;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    new-instance v0, Landroid/graphics/Rect;

    .line 16
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 23
    move-result p1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v0, v2, v2, v1, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 28
    return-object v0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public static o0(Landroidx/camera/core/v;)Landroidx/camera/core/v2;
    .locals 0
    .param p0    # Landroidx/camera/core/v;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/camera/core/impl/capability/a;->b(Landroidx/camera/core/v;)Landroidx/camera/core/v2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private v0(Landroidx/camera/core/processing/n0;Landroidx/camera/core/impl/i0;)V
    .locals 1
    .param p1    # Landroidx/camera/core/processing/n0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    invoke-virtual {p0}, Landroidx/camera/core/t3;->g()Landroidx/camera/core/impl/i0;

    .line 7
    move-result-object v0

    .line 8
    if-ne p2, v0, :cond_0

    .line 10
    invoke-virtual {p1}, Landroidx/camera/core/processing/n0;->x()V

    .line 13
    :cond_0
    return-void
.end method

.method private w0()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/core/u2;->x0()V

    .line 4
    iget-object v0, p0, Landroidx/camera/core/u2;->q:Landroidx/camera/core/u2$c;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    iget-object v1, p0, Landroidx/camera/core/u2;->v:Landroidx/camera/core/r3;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object v2, p0, Landroidx/camera/core/u2;->r:Ljava/util/concurrent/Executor;

    .line 16
    new-instance v3, Landroidx/camera/core/q2;

    .line 18
    invoke-direct {v3, v0, v1}, Landroidx/camera/core/q2;-><init>(Landroidx/camera/core/u2$c;Landroidx/camera/core/r3;)V

    .line 21
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 24
    return-void
.end method

.method private x0()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->g()Landroidx/camera/core/impl/i0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/camera/core/t3;->F(Landroidx/camera/core/impl/i0;)Z

    .line 14
    move-result v2

    .line 15
    invoke-virtual {p0, v0, v2}, Landroidx/camera/core/t3;->r(Landroidx/camera/core/impl/i0;Z)I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Landroidx/camera/core/t3;->d()I

    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1, v0, v2}, Landroidx/camera/core/processing/n0;->E(II)V

    .line 26
    :cond_0
    return-void
.end method


# virtual methods
.method public A0(I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/camera/core/t3;->Y(I)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/camera/core/u2;->x0()V

    .line 10
    :cond_0
    return-void
.end method

.method public B(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/s3$a;
    .locals 0
    .param p1    # Landroidx/camera/core/impl/w0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/w0;",
            ")",
            "Landroidx/camera/core/impl/s3$a<",
            "***>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/camera/core/u2$a;->y(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/u2$a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected O(Landroidx/camera/core/impl/h0;Landroidx/camera/core/impl/s3$a;)Landroidx/camera/core/impl/s3;
    .locals 2
    .param p1    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/s3$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/h0;",
            "Landroidx/camera/core/impl/s3$a<",
            "***>;)",
            "Landroidx/camera/core/impl/s3<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/camera/core/w0;->j()Landroidx/camera/core/impl/g2;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Landroidx/camera/core/impl/t1;->j:Landroidx/camera/core/impl/w0$a;

    .line 7
    const/16 v1, 0x22

    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v1

    .line 13
    check-cast p1, Landroidx/camera/core/impl/h2;

    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/camera/core/impl/h2;->U(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)V

    .line 18
    invoke-interface {p2}, Landroidx/camera/core/impl/s3$a;->u()Landroidx/camera/core/impl/s3;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method protected R(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3;
    .locals 1
    .param p1    # Landroidx/camera/core/impl/w0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/u2;->s:Landroidx/camera/core/impl/z2$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/z2$b;->g(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/z2$b;

    .line 6
    iget-object v0, p0, Landroidx/camera/core/u2;->s:Landroidx/camera/core/impl/z2$b;

    .line 8
    invoke-virtual {v0}, Landroidx/camera/core/impl/z2$b;->p()Landroidx/camera/core/impl/z2;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Landroidx/camera/core/a1;->a(Ljava/lang/Object;)Ljava/util/List;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, v0}, Landroidx/camera/core/t3;->c0(Ljava/util/List;)V

    .line 19
    invoke-virtual {p0}, Landroidx/camera/core/t3;->e()Landroidx/camera/core/impl/f3;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroidx/camera/core/impl/f3;->g()Landroidx/camera/core/impl/f3$a;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/f3$a;->d(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3$a;

    .line 30
    invoke-virtual {v0}, Landroidx/camera/core/impl/f3$a;->a()Landroidx/camera/core/impl/f3;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method protected S(Landroidx/camera/core/impl/f3;Landroidx/camera/core/impl/f3;)Landroidx/camera/core/impl/f3;
    .locals 0
    .param p1    # Landroidx/camera/core/impl/f3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/f3;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Landroidx/camera/core/impl/p2;

    .line 7
    invoke-direct {p0, p2, p1}, Landroidx/camera/core/u2;->C0(Landroidx/camera/core/impl/p2;Landroidx/camera/core/impl/f3;)V

    .line 10
    return-object p1
.end method

.method public T()V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/core/u2;->j0()V

    .line 4
    return-void
.end method

.method public Z(Landroid/graphics/Rect;)V
    .locals 0
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/camera/core/t3;->Z(Landroid/graphics/Rect;)V

    .line 4
    invoke-direct {p0}, Landroidx/camera/core/u2;->x0()V

    .line 7
    return-void
.end method

.method public k(ZLandroidx/camera/core/impl/t3;)Landroidx/camera/core/impl/s3;
    .locals 3
    .param p2    # Landroidx/camera/core/impl/t3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/camera/core/impl/t3;",
            ")",
            "Landroidx/camera/core/impl/s3<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/u2;->y:Landroidx/camera/core/u2$b;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/core/u2$b;->b()Landroidx/camera/core/impl/p2;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-interface {p2, v1, v2}, Landroidx/camera/core/impl/t3;->a(Landroidx/camera/core/impl/t3$b;I)Landroidx/camera/core/impl/w0;

    .line 15
    move-result-object p2

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {v0}, Landroidx/camera/core/u2$b;->b()Landroidx/camera/core/impl/p2;

    .line 21
    move-result-object p1

    .line 22
    invoke-static {p2, p1}, Landroidx/camera/core/impl/w0;->m0(Landroidx/camera/core/impl/w0;Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/w0;

    .line 25
    move-result-object p2

    .line 26
    :cond_0
    if-nez p2, :cond_1

    .line 28
    const/4 p1, 0x0

    .line 29
    return-object p1

    .line 30
    :cond_1
    invoke-static {p2}, Landroidx/camera/core/u2$a;->y(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/u2$a;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroidx/camera/core/u2$a;->A()Landroidx/camera/core/impl/p2;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public l0()Landroidx/camera/core/processing/n0;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/u2;->u:Landroidx/camera/core/processing/n0;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    return-object v0
.end method

.method public n0()Landroidx/camera/core/m0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/camera/core/impl/t1;->D()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Landroidx/camera/core/impl/t1;->B()Landroidx/camera/core/m0;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-static {}, Landroidx/camera/core/u2$b;->a()Landroidx/camera/core/m0;

    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public p0()Landroidx/camera/core/x2;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->s()Landroidx/camera/core/x2;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q0()Landroidx/camera/core/resolutionselector/c;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/camera/core/impl/u1;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/u1;->a0(Landroidx/camera/core/resolutionselector/c;)Landroidx/camera/core/resolutionselector/c;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public r0()Landroidx/camera/core/u2$c;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/l1;
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    iget-object v0, p0, Landroidx/camera/core/u2;->q:Landroidx/camera/core/u2$c;

    .line 6
    return-object v0
.end method

.method public s0()Landroid/util/Range;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->z()Landroid/util/Range;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->A()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->o()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Preview:"

    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public u0()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/camera/core/impl/s3;->x()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x2

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public y()Ljava/util/Set;
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 14
    return-object v0
.end method

.method public y0(Landroidx/camera/core/u2$c;)V
    .locals 1
    .param p1    # Landroidx/camera/core/u2$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/u2;->A:Ljava/util/concurrent/Executor;

    .line 3
    invoke-virtual {p0, v0, p1}, Landroidx/camera/core/u2;->z0(Ljava/util/concurrent/Executor;Landroidx/camera/core/u2$c;)V

    .line 6
    return-void
.end method

.method public z0(Ljava/util/concurrent/Executor;Landroidx/camera/core/u2$c;)V
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/u2$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/x;->c()V

    .line 4
    if-nez p2, :cond_0

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Landroidx/camera/core/u2;->q:Landroidx/camera/core/u2$c;

    .line 9
    invoke-virtual {p0}, Landroidx/camera/core/t3;->I()V

    .line 12
    return-void

    .line 13
    :cond_0
    iput-object p2, p0, Landroidx/camera/core/u2;->q:Landroidx/camera/core/u2$c;

    .line 15
    iput-object p1, p0, Landroidx/camera/core/u2;->r:Ljava/util/concurrent/Executor;

    .line 17
    invoke-virtual {p0}, Landroidx/camera/core/t3;->f()Landroid/util/Size;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    invoke-virtual {p0}, Landroidx/camera/core/t3;->j()Landroidx/camera/core/impl/s3;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroidx/camera/core/impl/p2;

    .line 29
    invoke-virtual {p0}, Landroidx/camera/core/t3;->e()Landroidx/camera/core/impl/f3;

    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/u2;->C0(Landroidx/camera/core/impl/p2;Landroidx/camera/core/impl/f3;)V

    .line 36
    invoke-virtual {p0}, Landroidx/camera/core/t3;->J()V

    .line 39
    :cond_1
    invoke-virtual {p0}, Landroidx/camera/core/t3;->H()V

    .line 42
    return-void
.end method
