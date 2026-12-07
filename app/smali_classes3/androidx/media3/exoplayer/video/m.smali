.class public final Landroidx/media3/exoplayer/video/m;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"

# interfaces
.implements Landroidx/media3/common/a5$b;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/m$b;,
        Landroidx/media3/exoplayer/video/m$d;,
        Landroidx/media3/exoplayer/video/m$e;,
        Landroidx/media3/exoplayer/video/m$i;,
        Landroidx/media3/exoplayer/video/m$c;,
        Landroidx/media3/exoplayer/video/m$f;,
        Landroidx/media3/exoplayer/video/m$g;,
        Landroidx/media3/exoplayer/video/m$h;
    }
.end annotation


# static fields
.field public static final D:J = 0x3a98L

.field private static final E:Ljava/lang/String;

.field private static final F:I = 0x0

.field private static final G:I = 0x1

.field private static final H:I = 0x2

.field private static final I:I

.field private static final J:Ljava/util/concurrent/Executor;


# instance fields
.field private A:Z

.field private B:I

.field private C:I

.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/common/a5$a;

.field private final c:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/exoplayer/video/m$d;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Z

.field private final e:Landroidx/media3/exoplayer/video/VideoSink;

.field private final f:Landroidx/media3/exoplayer/video/VideoSink$d;

.field private final g:Landroidx/media3/common/util/k;

.field private final h:Ljava/util/concurrent/CopyOnWriteArraySet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArraySet<",
            "Landroidx/media3/exoplayer/video/m$e;",
            ">;"
        }
    .end annotation
.end field

.field private final i:J

.field private final j:Landroidx/media3/exoplayer/video/w;

.field private k:Landroidx/media3/common/util/b1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b1<",
            "Landroidx/media3/exoplayer/video/m$i;",
            ">;"
        }
    .end annotation
.end field

.field private l:Landroidx/media3/common/m0;

.field private m:Landroidx/media3/common/y4;

.field private n:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/f0;",
            ">;"
        }
    .end annotation
.end field

.field private o:Landroidx/media3/common/util/x;

.field private p:Landroidx/media3/common/a5;

.field private q:Landroidx/media3/exoplayer/video/u;

.field private r:Z

.field private s:Z

.field private t:J

.field private u:I

.field private v:Landroid/util/Pair;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Landroid/view/Surface;",
            "Landroidx/media3/common/util/v0;",
            ">;"
        }
    .end annotation
.end field

.field private w:I

.field private x:I

.field private y:J

.field private z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "PlaybackVidGraphWrapper"

    sput-object v0, Landroidx/media3/exoplayer/video/m;->E:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/video/c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/video/m;->J:Ljava/util/concurrent/Executor;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/video/m$b;)V
    .locals 5

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->a(Landroidx/media3/exoplayer/video/m$b;)Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->a:Landroid/content/Context;

    .line 4
    new-instance v0, Landroidx/media3/common/util/b1;

    invoke-direct {v0}, Landroidx/media3/common/util/b1;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->b(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/common/a5$a;

    move-result-object v0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->b:Landroidx/media3/common/a5$a;

    .line 8
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->c:Landroid/util/SparseArray;

    .line 9
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->n:Lcom/google/common/collect/k6;

    .line 10
    sget-object v0, Landroidx/media3/common/y4;->a:Landroidx/media3/common/y4;

    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->m:Landroidx/media3/common/y4;

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->c(Landroidx/media3/exoplayer/video/m$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/m;->d:Z

    .line 12
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->d(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/common/util/k;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->g:Landroidx/media3/common/util/k;

    .line 13
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->e(Landroidx/media3/exoplayer/video/m$b;)J

    move-result-wide v1

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, v1, v3

    if-eqz v1, :cond_0

    .line 14
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->e(Landroidx/media3/exoplayer/video/m$b;)J

    move-result-wide v1

    neg-long v1, v1

    goto :goto_0

    :cond_0
    move-wide v1, v3

    .line 15
    :goto_0
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/m;->i:J

    .line 16
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->f(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/exoplayer/video/w;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/video/m;->j:Landroidx/media3/exoplayer/video/w;

    .line 17
    new-instance v2, Landroidx/media3/exoplayer/video/f;

    .line 18
    invoke-static {p1}, Landroidx/media3/exoplayer/video/m$b;->g(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/exoplayer/video/v;

    move-result-object p1

    invoke-direct {v2, p1, v1, v0}, Landroidx/media3/exoplayer/video/f;-><init>(Landroidx/media3/exoplayer/video/v;Landroidx/media3/exoplayer/video/w;Landroidx/media3/common/util/k;)V

    iput-object v2, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 19
    new-instance p1, Landroidx/media3/exoplayer/video/m$a;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/video/m$a;-><init>(Landroidx/media3/exoplayer/video/m;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->f:Landroidx/media3/exoplayer/video/VideoSink$d;

    .line 20
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 21
    new-instance p1, Landroidx/media3/common/m0$b;

    invoke-direct {p1}, Landroidx/media3/common/m0$b;-><init>()V

    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 22
    iput-wide v3, p0, Landroidx/media3/exoplayer/video/m;->t:J

    .line 23
    iput-wide v3, p0, Landroidx/media3/exoplayer/video/m;->y:J

    .line 24
    iput-wide v3, p0, Landroidx/media3/exoplayer/video/m;->z:J

    const/4 p1, -0x1

    .line 25
    iput p1, p0, Landroidx/media3/exoplayer/video/m;->B:I

    const/4 p1, 0x0

    .line 26
    iput p1, p0, Landroidx/media3/exoplayer/video/m;->x:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/video/m$b;Landroidx/media3/exoplayer/video/m$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;-><init>(Landroidx/media3/exoplayer/video/m$b;)V

    return-void
.end method

.method static synthetic A(Landroidx/media3/exoplayer/video/m;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/m;->i:J

    .line 3
    return-wide v0
.end method

.method static synthetic B(Landroidx/media3/exoplayer/video/m;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->h0()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic C(Landroidx/media3/exoplayer/video/m;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/m;->X(JJ)V

    .line 4
    return-void
.end method

.method static synthetic D(Landroidx/media3/exoplayer/video/m;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->Q(Z)V

    .line 4
    return-void
.end method

.method static synthetic E(Landroidx/media3/exoplayer/video/m;Landroidx/media3/common/a0;)Landroidx/media3/common/a0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->L(Landroidx/media3/common/a0;)Landroidx/media3/common/a0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic F(Landroidx/media3/exoplayer/video/m;)Ljava/util/concurrent/CopyOnWriteArraySet;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 3
    return-object p0
.end method

.method static synthetic G(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/a5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 3
    return-object p0
.end method

.method private I()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->n()V

    .line 6
    return-void
.end method

.method private K(Z)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->O()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 10
    const/4 v1, 0x1

    .line 11
    add-int/2addr v0, v1

    .line 12
    iput v0, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 16
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->B(Z)V

    .line 19
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->l()I

    .line 24
    move-result v0

    .line 25
    if-le v0, v1, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 29
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 35
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->l()I

    .line 38
    move-result v0

    .line 39
    if-ne v0, v1, :cond_2

    .line 41
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 43
    invoke-virtual {v0}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroidx/media3/exoplayer/video/m$i;

    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    iget-wide v1, v0, Landroidx/media3/exoplayer/video/m$i;->a:J

    .line 54
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/m;->t:J

    .line 56
    iget v0, v0, Landroidx/media3/exoplayer/video/m$i;->b:I

    .line 58
    iput v0, p0, Landroidx/media3/exoplayer/video/m;->u:I

    .line 60
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->T()V

    .line 63
    :cond_2
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 68
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/m;->y:J

    .line 70
    if-eqz p1, :cond_3

    .line 72
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/m;->z:J

    .line 74
    const/4 p1, 0x0

    .line 75
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m;->A:Z

    .line 77
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m;->o:Landroidx/media3/common/util/x;

    .line 79
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    new-instance v0, Landroidx/media3/exoplayer/video/l;

    .line 84
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/video/l;-><init>(Landroidx/media3/exoplayer/video/m;)V

    .line 87
    invoke-interface {p1, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 90
    return-void
.end method

.method private L(Landroidx/media3/common/a0;)Landroidx/media3/common/a0;
    .locals 1
    .param p1    # Landroidx/media3/common/a0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Landroidx/media3/common/a0;->k()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m;->s:Z

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object p1

    .line 15
    :cond_1
    :goto_0
    sget-object p1, Landroidx/media3/common/a0;->h:Landroidx/media3/common/a0;

    .line 17
    return-object p1
.end method

.method private N()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m;->A:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 11
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->b()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method private O()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->x:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private P(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget p1, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 7
    if-nez p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->z(Z)Z

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method private Q(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->C(Z)V

    .line 6
    return-void
.end method

.method private static synthetic R(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private S(Landroid/view/Surface;II)V
    .locals 2
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    new-instance v1, Landroidx/media3/common/k4;

    .line 10
    invoke-direct {v1, p1, p2, p3}, Landroidx/media3/common/k4;-><init>(Landroid/view/Surface;II)V

    .line 13
    invoke-interface {v0, v1}, Landroidx/media3/common/a5;->f(Landroidx/media3/common/k4;)V

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 18
    new-instance v1, Landroidx/media3/common/util/v0;

    .line 20
    invoke-direct {v1, p2, p3}, Landroidx/media3/common/util/v0;-><init>(II)V

    .line 23
    invoke-interface {v0, p1, v1}, Landroidx/media3/exoplayer/video/VideoSink;->o(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V

    .line 26
    return-void

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    invoke-interface {v0, p1}, Landroidx/media3/common/a5;->f(Landroidx/media3/common/k4;)V

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 33
    invoke-interface {p1}, Landroidx/media3/exoplayer/video/VideoSink;->A()V

    .line 36
    return-void
.end method

.method private T()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 5
    iget-wide v3, p0, Landroidx/media3/exoplayer/video/m;->t:J

    .line 7
    iget v5, p0, Landroidx/media3/exoplayer/video/m;->u:I

    .line 9
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 12
    move-result-object v6

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/video/VideoSink;->w(ILandroidx/media3/common/m0;JILjava/util/List;)V

    .line 17
    return-void
.end method

.method private U(Landroidx/media3/common/m0;I)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p2, :cond_7

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/video/m;->x:I

    .line 7
    if-nez v2, :cond_0

    .line 9
    move v0, v1

    .line 10
    :cond_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    iget-object v0, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 15
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/m;->L(Landroidx/media3/common/a0;)Landroidx/media3/common/a0;

    .line 18
    move-result-object v0

    .line 19
    :try_start_0
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/m;->r:Z
    :try_end_0
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_0 .. :try_end_0} :catch_3

    .line 21
    if-eqz v2, :cond_2

    .line 23
    :try_start_1
    sget-object v0, Landroidx/media3/common/a0;->h:Landroidx/media3/common/a0;
    :try_end_1
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_1 .. :try_end_1} :catch_0

    .line 25
    :cond_1
    :goto_0
    move-object v4, v0

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception v0

    .line 28
    move-object p2, v0

    .line 29
    move-object v6, p0

    .line 30
    goto/16 :goto_4

    .line 32
    :cond_2
    :try_start_2
    iget v2, v0, Landroidx/media3/common/a0;->c:I
    :try_end_2
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_2 .. :try_end_2} :catch_3

    .line 34
    const/4 v3, 0x7

    .line 35
    if-ne v2, v3, :cond_3

    .line 37
    :try_start_3
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 39
    const/16 v3, 0x22

    .line 41
    if-ge v2, v3, :cond_3

    .line 43
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->T()Z

    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_3

    .line 49
    invoke-virtual {v0}, Landroidx/media3/common/a0;->a()Landroidx/media3/common/a0$b;

    .line 52
    move-result-object v0

    .line 53
    const/4 v2, 0x6

    .line 54
    invoke-virtual {v0, v2}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 57
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 60
    move-result-object v0
    :try_end_3
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_3 .. :try_end_3} :catch_0

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    :try_start_4
    iget v2, v0, Landroidx/media3/common/a0;->c:I

    .line 64
    invoke-static {v2}, Landroidx/media3/common/util/GlUtil;->U(I)Z

    .line 67
    move-result v2
    :try_end_4
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_4 .. :try_end_4} :catch_3

    .line 68
    if-nez v2, :cond_4

    .line 70
    :try_start_5
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 72
    const/16 v3, 0x1d

    .line 74
    if-lt v2, v3, :cond_4

    .line 76
    const-string v2, "PlaybackVidGraphWrapper"

    .line 78
    const-string v3, "Color transfer %d is not supported. Falling back to OpenGl tone mapping."

    .line 80
    iget v0, v0, Landroidx/media3/common/a0;->c:I

    .line 82
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object v0

    .line 86
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 89
    move-result-object v0

    .line 90
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 92
    invoke-static {v4, v3, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    invoke-static {v2, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    sget-object v0, Landroidx/media3/common/a0;->h:Landroidx/media3/common/a0;
    :try_end_5
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_5 .. :try_end_5} :catch_0

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    :try_start_6
    iget v2, v0, Landroidx/media3/common/a0;->c:I

    .line 104
    const/4 v3, 0x2

    .line 105
    if-eq v2, v3, :cond_5

    .line 107
    const/16 v3, 0xa

    .line 109
    if-ne v2, v3, :cond_1

    .line 111
    :cond_5
    sget-object v0, Landroidx/media3/common/a0;->h:Landroidx/media3/common/a0;
    :try_end_6
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_6 .. :try_end_6} :catch_3

    .line 113
    goto :goto_0

    .line 114
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->g:Landroidx/media3/common/util/k;

    .line 116
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    const/4 v11, 0x0

    .line 124
    invoke-interface {v0, v2, v11}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 127
    move-result-object v0

    .line 128
    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->o:Landroidx/media3/common/util/x;

    .line 130
    :try_start_7
    iget-object v2, p0, Landroidx/media3/exoplayer/video/m;->b:Landroidx/media3/common/a5$a;

    .line 132
    iget-object v3, p0, Landroidx/media3/exoplayer/video/m;->a:Landroid/content/Context;

    .line 134
    sget-object v5, Landroidx/media3/common/d0;->a:Landroidx/media3/common/d0;

    .line 136
    new-instance v7, Landroidx/media3/exoplayer/k3;

    .line 138
    invoke-direct {v7, v0}, Landroidx/media3/exoplayer/k3;-><init>(Landroidx/media3/common/util/x;)V
    :try_end_7
    .catch Landroidx/media3/common/VideoFrameProcessingException; {:try_start_7 .. :try_end_7} :catch_2

    .line 141
    const-wide/16 v8, 0x0

    .line 143
    const/4 v10, 0x0

    .line 144
    move-object v6, p0

    .line 145
    :try_start_8
    invoke-interface/range {v2 .. v10}, Landroidx/media3/common/a5$a;->a(Landroid/content/Context;Landroidx/media3/common/a0;Landroidx/media3/common/d0;Landroidx/media3/common/a5$b;Ljava/util/concurrent/Executor;JZ)Landroidx/media3/common/a5;

    .line 148
    move-result-object v0

    .line 149
    iput-object v0, v6, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 151
    iget-object v2, v6, Landroidx/media3/exoplayer/video/m;->n:Lcom/google/common/collect/k6;

    .line 153
    invoke-interface {v0, v2}, Landroidx/media3/common/a5;->n(Ljava/util/List;)V

    .line 156
    iget-object v0, v6, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 158
    iget-object v2, v6, Landroidx/media3/exoplayer/video/m;->m:Landroidx/media3/common/y4;

    .line 160
    invoke-interface {v0, v2}, Landroidx/media3/common/a5;->j(Landroidx/media3/common/y4;)V

    .line 163
    iget-object v0, v6, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 165
    invoke-interface {v0}, Landroidx/media3/common/a5;->b()V
    :try_end_8
    .catch Landroidx/media3/common/VideoFrameProcessingException; {:try_start_8 .. :try_end_8} :catch_1

    .line 168
    iget-object v0, v6, Landroidx/media3/exoplayer/video/m;->v:Landroid/util/Pair;

    .line 170
    if-eqz v0, :cond_6

    .line 172
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 174
    check-cast v2, Landroid/view/Surface;

    .line 176
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 178
    check-cast v0, Landroidx/media3/common/util/v0;

    .line 180
    invoke-virtual {v0}, Landroidx/media3/common/util/v0;->c()I

    .line 183
    move-result v3

    .line 184
    invoke-virtual {v0}, Landroidx/media3/common/util/v0;->b()I

    .line 187
    move-result v0

    .line 188
    invoke-direct {p0, v2, v3, v0}, Landroidx/media3/exoplayer/video/m;->S(Landroid/view/Surface;II)V

    .line 191
    :cond_6
    iget-object v0, v6, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 193
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->m(Landroidx/media3/common/m0;)Z

    .line 196
    iget-object v0, v6, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 198
    new-instance v2, Landroidx/media3/exoplayer/video/m$c;

    .line 200
    invoke-direct {v2, p0, v11}, Landroidx/media3/exoplayer/video/m$c;-><init>(Landroidx/media3/exoplayer/video/m;Landroidx/media3/exoplayer/video/m$a;)V

    .line 203
    iget-object v3, v6, Landroidx/media3/exoplayer/video/m;->o:Landroidx/media3/common/util/x;

    .line 205
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    new-instance v4, Landroidx/media3/exoplayer/k3;

    .line 210
    invoke-direct {v4, v3}, Landroidx/media3/exoplayer/k3;-><init>(Landroidx/media3/common/util/x;)V

    .line 213
    invoke-interface {v0, v2, v4}, Landroidx/media3/exoplayer/video/VideoSink;->v(Landroidx/media3/exoplayer/video/VideoSink$c;Ljava/util/concurrent/Executor;)V

    .line 216
    iput v1, v6, Landroidx/media3/exoplayer/video/m;->x:I

    .line 218
    goto :goto_5

    .line 219
    :catch_1
    move-exception v0

    .line 220
    :goto_2
    move-object p2, v0

    .line 221
    goto :goto_3

    .line 222
    :catch_2
    move-exception v0

    .line 223
    move-object v6, p0

    .line 224
    goto :goto_2

    .line 225
    :goto_3
    new-instance v0, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    .line 227
    invoke-direct {v0, p2, p1}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 230
    throw v0

    .line 231
    :catch_3
    move-exception v0

    .line 232
    move-object v6, p0

    .line 233
    move-object p2, v0

    .line 234
    :goto_4
    new-instance v0, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    .line 236
    invoke-direct {v0, p2, p1}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 239
    throw v0

    .line 240
    :cond_7
    move-object v6, p0

    .line 241
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->O()Z

    .line 244
    move-result v2

    .line 245
    if-nez v2, :cond_8

    .line 247
    return v0

    .line 248
    :cond_8
    :goto_5
    :try_start_9
    iget-object v0, v6, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 250
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    invoke-interface {v0, p2}, Landroidx/media3/common/a5;->q(I)V
    :try_end_9
    .catch Landroidx/media3/common/VideoFrameProcessingException; {:try_start_9 .. :try_end_9} :catch_4

    .line 256
    iget p1, v6, Landroidx/media3/exoplayer/video/m;->C:I

    .line 258
    add-int/2addr p1, v1

    .line 259
    iput p1, v6, Landroidx/media3/exoplayer/video/m;->C:I

    .line 261
    return v1

    .line 262
    :catch_4
    move-exception v0

    .line 263
    move-object p2, v0

    .line 264
    new-instance v0, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    .line 266
    invoke-direct {v0, p2, p1}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/m0;)V

    .line 269
    throw v0
.end method

.method private X(JJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/VideoSink;->f(JJ)V

    .line 6
    return-void
.end method

.method private Y(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->t(I)V

    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/video/m;)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 7
    return-void
.end method

.method static synthetic c()Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/video/m;->J:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method

.method private d0(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->j:Landroidx/media3/exoplayer/video/w;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/w;->e(F)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 8
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->r(F)V

    .line 11
    return-void
.end method

.method private g0(Landroidx/media3/exoplayer/video/u;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->q:Landroidx/media3/exoplayer/video/u;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 5
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/VideoSink;->h(Landroidx/media3/exoplayer/video/u;)V

    .line 8
    return-void
.end method

.method static synthetic h(Landroidx/media3/exoplayer/video/m;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/video/m;->d:Z

    .line 3
    return p0
.end method

.method private h0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->B:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iget v1, p0, Landroidx/media3/exoplayer/video/m;->C:I

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method private i0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->l()V

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/m;->A:Z

    .line 9
    return-void
.end method

.method static synthetic j(Landroidx/media3/exoplayer/video/m;Landroidx/media3/common/m0;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/video/m;->U(Landroidx/media3/common/m0;I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/video/m;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/m;->y:J

    .line 3
    return-wide v0
.end method

.method static synthetic l(Landroidx/media3/exoplayer/video/m;J)J
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m;->y:J

    .line 3
    return-wide p1
.end method

.method static synthetic m(Landroidx/media3/exoplayer/video/m;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->K(Z)V

    .line 4
    return-void
.end method

.method static synthetic n(Landroidx/media3/exoplayer/video/m;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->P(Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic o(Landroidx/media3/exoplayer/video/m;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/m;->z:J

    .line 3
    return-wide v0
.end method

.method static synthetic p(Landroidx/media3/exoplayer/video/m;J)J
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m;->z:J

    .line 3
    return-wide p1
.end method

.method static synthetic q(Landroidx/media3/exoplayer/video/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->i0()V

    .line 4
    return-void
.end method

.method static synthetic r(Landroidx/media3/exoplayer/video/m;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->N()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic s(Landroidx/media3/exoplayer/video/m;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m;->A:Z

    .line 3
    return p1
.end method

.method static synthetic t(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/common/util/b1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 3
    return-object p0
.end method

.method static synthetic u(Landroidx/media3/exoplayer/video/m;Landroidx/media3/common/util/b1;)Landroidx/media3/common/util/b1;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 3
    return-object p1
.end method

.method static synthetic v(Landroidx/media3/exoplayer/video/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->I()V

    .line 4
    return-void
.end method

.method static synthetic w(Landroidx/media3/exoplayer/video/m;Landroidx/media3/exoplayer/video/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->g0(Landroidx/media3/exoplayer/video/u;)V

    .line 4
    return-void
.end method

.method static synthetic x(Landroidx/media3/exoplayer/video/m;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->d0(F)V

    .line 4
    return-void
.end method

.method static synthetic y(Landroidx/media3/exoplayer/video/m;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/m;->Y(I)V

    .line 4
    return-void
.end method

.method static synthetic z(Landroidx/media3/exoplayer/video/m;)Landroidx/media3/exoplayer/video/w;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m;->j:Landroidx/media3/exoplayer/video/w;

    .line 3
    return-object p0
.end method


# virtual methods
.method public H(Landroidx/media3/exoplayer/video/m$e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public J()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/v0;->c:Landroidx/media3/common/util/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/v0;->c()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/util/v0;->b()I

    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {p0, v2, v1, v0}, Landroidx/media3/exoplayer/video/m;->S(Landroid/view/Surface;II)V

    .line 15
    iput-object v2, p0, Landroidx/media3/exoplayer/video/m;->v:Landroid/util/Pair;

    .line 17
    return-void
.end method

.method public M(I)Landroidx/media3/exoplayer/video/VideoSink;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->c:Landroid/util/SparseArray;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->c:Landroid/util/SparseArray;

    .line 11
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/media3/exoplayer/video/VideoSink;

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/video/m$d;

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m;->a:Landroid/content/Context;

    .line 22
    invoke-direct {v0, p0, v1, p1}, Landroidx/media3/exoplayer/video/m$d;-><init>(Landroidx/media3/exoplayer/video/m;Landroid/content/Context;I)V

    .line 25
    if-nez p1, :cond_1

    .line 27
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/video/m;->H(Landroidx/media3/exoplayer/video/m$e;)V

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m;->c:Landroid/util/SparseArray;

    .line 32
    invoke-virtual {v1, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 35
    return-object v0
.end method

.method public V()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->x:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->o:Landroidx/media3/common/util/x;

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {v0, v2}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 17
    if-eqz v0, :cond_2

    .line 19
    invoke-interface {v0}, Landroidx/media3/common/a5;->release()V

    .line 22
    :cond_2
    iput-object v2, p0, Landroidx/media3/exoplayer/video/m;->v:Landroid/util/Pair;

    .line 24
    iput v1, p0, Landroidx/media3/exoplayer/video/m;->x:I

    .line 26
    return-void
.end method

.method public W(Landroidx/media3/exoplayer/video/m$e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public Z(Ljava/util/List;)V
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
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->n:Lcom/google/common/collect/k6;

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0, p1}, Landroidx/media3/common/a5;->n(Ljava/util/List;)V

    .line 14
    :cond_0
    return-void
.end method

.method public a0(Landroidx/media3/common/y4;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->m:Landroidx/media3/common/y4;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->p:Landroidx/media3/common/a5;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {v0, p1}, Landroidx/media3/common/a5;->j(Landroidx/media3/common/y4;)V

    .line 10
    :cond_0
    return-void
.end method

.method public b0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m;->s:Z

    .line 3
    return-void
.end method

.method public c0(Landroid/view/Surface;Landroidx/media3/common/util/v0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->v:Landroid/util/Pair;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 7
    check-cast v0, Landroid/view/Surface;

    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->v:Landroid/util/Pair;

    .line 17
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 19
    check-cast v0, Landroidx/media3/common/util/v0;

    .line 21
    invoke-virtual {v0, p2}, Landroidx/media3/common/util/v0;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    return-void

    .line 28
    :cond_0
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Landroidx/media3/exoplayer/video/m;->v:Landroid/util/Pair;

    .line 34
    invoke-virtual {p2}, Landroidx/media3/common/util/v0;->c()I

    .line 37
    move-result v0

    .line 38
    invoke-virtual {p2}, Landroidx/media3/common/util/v0;->b()I

    .line 41
    move-result p2

    .line 42
    invoke-direct {p0, p1, v0, p2}, Landroidx/media3/exoplayer/video/m;->S(Landroid/view/Surface;II)V

    .line 45
    return-void
.end method

.method public d(Landroidx/media3/common/VideoFrameProcessingException;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/media3/exoplayer/video/m$e;

    .line 19
    invoke-interface {v1, p1}, Landroidx/media3/exoplayer/video/m$e;->d(Landroidx/media3/common/VideoFrameProcessingException;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public e(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->g0(F)Landroidx/media3/common/m0$b;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 16
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->T()V

    .line 19
    return-void
.end method

.method public e0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m;->r:Z

    .line 3
    return-void
.end method

.method public f(JZ)V
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->w:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroidx/media3/exoplayer/video/m$e;

    .line 24
    invoke-interface {v1}, Landroidx/media3/exoplayer/video/m$e;->k()V

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    if-eqz p3, :cond_3

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/video/m;->q:Landroidx/media3/exoplayer/video/u;

    .line 32
    if-eqz v2, :cond_2

    .line 34
    iget-object v7, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 36
    const/4 v8, 0x0

    .line 37
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    move-wide v3, p1

    .line 43
    invoke-interface/range {v2 .. v8}, Landroidx/media3/exoplayer/video/u;->j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 46
    :cond_2
    :goto_1
    return-void

    .line 47
    :cond_3
    move-wide v3, p1

    .line 48
    iput-wide v3, p0, Landroidx/media3/exoplayer/video/m;->y:J

    .line 50
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m;->k:Landroidx/media3/common/util/b1;

    .line 52
    invoke-virtual {p1, v3, v4}, Landroidx/media3/common/util/b1;->j(J)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroidx/media3/exoplayer/video/m$i;

    .line 58
    if-eqz p1, :cond_4

    .line 60
    iget-wide p2, p1, Landroidx/media3/exoplayer/video/m$i;->a:J

    .line 62
    iput-wide p2, p0, Landroidx/media3/exoplayer/video/m;->t:J

    .line 64
    iget p1, p1, Landroidx/media3/exoplayer/video/m$i;->b:I

    .line 66
    iput p1, p0, Landroidx/media3/exoplayer/video/m;->u:I

    .line 68
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->T()V

    .line 71
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 73
    iget-object p2, p0, Landroidx/media3/exoplayer/video/m;->f:Landroidx/media3/exoplayer/video/VideoSink$d;

    .line 75
    invoke-interface {p1, v3, v4, p2}, Landroidx/media3/exoplayer/video/VideoSink;->x(JLandroidx/media3/exoplayer/video/VideoSink$d;)Z

    .line 78
    iget-wide p1, p0, Landroidx/media3/exoplayer/video/m;->z:J

    .line 80
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 85
    cmp-long p3, p1, v0

    .line 87
    if-eqz p3, :cond_5

    .line 89
    cmp-long p1, v3, p1

    .line 91
    if-ltz p1, :cond_5

    .line 93
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->i0()V

    .line 96
    :cond_5
    return-void
.end method

.method public f0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/m;->B:I

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/media3/exoplayer/video/m;->B:I

    .line 8
    return-void
.end method

.method public g(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 10
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m;->l:Landroidx/media3/common/m0;

    .line 19
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/m;->T()V

    .line 22
    return-void
.end method

.method public i(J)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/m;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object p1

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Landroidx/media3/exoplayer/video/m$e;

    .line 19
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public j0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->s()V

    .line 6
    return-void
.end method

.method public k0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m;->e:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/video/VideoSink;->p()V

    .line 6
    return-void
.end method
