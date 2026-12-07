.class final Landroidx/media3/exoplayer/v4;
.super Ljava/lang/Object;
.source "MediaSourceList.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/v4$c;,
        Landroidx/media3/exoplayer/v4$d;,
        Landroidx/media3/exoplayer/v4$b;,
        Landroidx/media3/exoplayer/v4$a;
    }
.end annotation


# static fields
.field private static final m:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/exoplayer/analytics/j4;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/v4$c;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/IdentityHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "Landroidx/media3/exoplayer/source/r0;",
            "Landroidx/media3/exoplayer/v4$c;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Landroidx/media3/exoplayer/v4$c;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Landroidx/media3/exoplayer/v4$d;

.field private final f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroidx/media3/exoplayer/v4$c;",
            "Landroidx/media3/exoplayer/v4$b;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/media3/exoplayer/v4$c;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Landroidx/media3/exoplayer/analytics/a;

.field private final i:Landroidx/media3/common/util/x;

.field private j:Landroidx/media3/exoplayer/source/s1;

.field private k:Z

.field private l:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MediaSourceList"

    sput-object v0, Landroidx/media3/exoplayer/v4;->m:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/v4$d;Landroidx/media3/exoplayer/analytics/a;Landroidx/media3/common/util/x;Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p4, p0, Landroidx/media3/exoplayer/v4;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->e:Landroidx/media3/exoplayer/v4$d;

    .line 8
    new-instance p1, Landroidx/media3/exoplayer/source/s1$a;

    .line 10
    const/4 p4, 0x0

    .line 11
    invoke-direct {p1, p4}, Landroidx/media3/exoplayer/source/s1$a;-><init>(I)V

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 16
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 18
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 21
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->c:Ljava/util/IdentityHashMap;

    .line 23
    new-instance p1, Ljava/util/HashMap;

    .line 25
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 28
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->d:Ljava/util/Map;

    .line 30
    new-instance p1, Ljava/util/ArrayList;

    .line 32
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 37
    iput-object p2, p0, Landroidx/media3/exoplayer/v4;->h:Landroidx/media3/exoplayer/analytics/a;

    .line 39
    iput-object p3, p0, Landroidx/media3/exoplayer/v4;->i:Landroidx/media3/common/util/x;

    .line 41
    new-instance p1, Ljava/util/HashMap;

    .line 43
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 46
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 48
    new-instance p1, Ljava/util/HashSet;

    .line 50
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 53
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 55
    return-void
.end method

.method private D(II)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    sub-int/2addr p2, v0

    .line 3
    :goto_0
    if-lt p2, p1, :cond_1

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 7
    invoke-interface {v1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroidx/media3/exoplayer/v4$c;

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->d:Ljava/util/Map;

    .line 15
    iget-object v3, v1, Landroidx/media3/exoplayer/v4$c;->b:Ljava/lang/Object;

    .line 17
    invoke-interface {v2, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget-object v2, v1, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 22
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/f0;->U0()Landroidx/media3/common/o4;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 29
    move-result v2

    .line 30
    neg-int v2, v2

    .line 31
    invoke-direct {p0, p2, v2}, Landroidx/media3/exoplayer/v4;->h(II)V

    .line 34
    iput-boolean v0, v1, Landroidx/media3/exoplayer/v4$c;->e:Z

    .line 36
    iget-boolean v2, p0, Landroidx/media3/exoplayer/v4;->k:Z

    .line 38
    if-eqz v2, :cond_0

    .line 40
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/v4;->v(Landroidx/media3/exoplayer/v4$c;)V

    .line 43
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/v4;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4;->e:Landroidx/media3/exoplayer/v4$d;

    .line 3
    invoke-interface {p0}, Landroidx/media3/exoplayer/v4$d;->c()V

    .line 6
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/v4;)Landroidx/media3/common/util/x;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4;->i:Landroidx/media3/common/util/x;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/v4$c;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/v4;->o(Landroidx/media3/exoplayer/v4$c;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static d(Landroidx/media3/exoplayer/v4$c;I)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 3
    add-int/2addr p1, p0

    .line 4
    return p1
.end method

.method static synthetic e(Landroidx/media3/exoplayer/v4;)Landroidx/media3/exoplayer/analytics/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4;->h:Landroidx/media3/exoplayer/analytics/a;

    .line 3
    return-object p0
.end method

.method private h(II)V
    .locals 2

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/exoplayer/v4$c;

    .line 17
    iget v1, v0, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 19
    add-int/2addr v1, p2

    .line 20
    iput v1, v0, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 22
    add-int/lit8 p1, p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private k(Landroidx/media3/exoplayer/v4$c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/v4$b;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object v0, p1, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 13
    iget-object p1, p1, Landroidx/media3/exoplayer/v4$b;->b:Landroidx/media3/exoplayer/source/s0$c;

    .line 15
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->P(Landroidx/media3/exoplayer/source/s0$c;)V

    .line 18
    :cond_0
    return-void
.end method

.method private l()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/media3/exoplayer/v4$c;

    .line 19
    iget-object v2, v1, Landroidx/media3/exoplayer/v4$c;->c:Ljava/util/List;

    .line 21
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 27
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/v4;->k(Landroidx/media3/exoplayer/v4$c;)V

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method private m(Landroidx/media3/exoplayer/v4$c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/media3/exoplayer/v4$b;

    .line 14
    if-eqz p1, :cond_0

    .line 16
    iget-object v0, p1, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 18
    iget-object p1, p1, Landroidx/media3/exoplayer/v4$b;->b:Landroidx/media3/exoplayer/source/s0$c;

    .line 20
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->L(Landroidx/media3/exoplayer/source/s0$c;)V

    .line 23
    :cond_0
    return-void
.end method

.method private static n(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/a;->G(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static o(Landroidx/media3/exoplayer/v4$c;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/v4$c;->c:Ljava/util/List;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/v4$c;->c:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/source/s0$b;

    .line 18
    iget-wide v1, v1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 20
    iget-wide v3, p1, Landroidx/media3/exoplayer/source/s0$b;->d:J

    .line 22
    cmp-long v1, v1, v3

    .line 24
    if-nez v1, :cond_0

    .line 26
    iget-object v0, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 28
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$c;->b:Ljava/lang/Object;

    .line 30
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/a;->J(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/source/s0$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/s0$b;

    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 p0, 0x0

    .line 43
    return-object p0
.end method

.method private static p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/a;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static q(Landroidx/media3/exoplayer/v4$c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/v4$c;->b:Ljava/lang/Object;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/a;->J(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static t(Landroidx/media3/exoplayer/v4$c;I)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 3
    add-int/2addr p1, p0

    .line 4
    return p1
.end method

.method private v(Landroidx/media3/exoplayer/v4$c;)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p1, Landroidx/media3/exoplayer/v4$c;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p1, Landroidx/media3/exoplayer/v4$c;->c:Ljava/util/List;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 15
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/media3/exoplayer/v4$b;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 26
    iget-object v2, v0, Landroidx/media3/exoplayer/v4$b;->b:Landroidx/media3/exoplayer/source/s0$c;

    .line 28
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/s0;->s(Landroidx/media3/exoplayer/source/s0$c;)V

    .line 31
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 33
    iget-object v2, v0, Landroidx/media3/exoplayer/v4$b;->c:Landroidx/media3/exoplayer/v4$a;

    .line 35
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/source/s0;->z(Landroidx/media3/exoplayer/source/a1;)V

    .line 38
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 40
    iget-object v0, v0, Landroidx/media3/exoplayer/v4$b;->c:Landroidx/media3/exoplayer/v4$a;

    .line 42
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/s0;->F(Landroidx/media3/exoplayer/drm/q;)V

    .line 45
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 47
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 50
    :cond_0
    return-void
.end method

.method private z(Landroidx/media3/exoplayer/v4$c;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/i4;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/i4;-><init>(Landroidx/media3/exoplayer/v4;)V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/v4$a;

    .line 10
    invoke-direct {v2, p0, p1}, Landroidx/media3/exoplayer/v4$a;-><init>(Landroidx/media3/exoplayer/v4;Landroidx/media3/exoplayer/v4$c;)V

    .line 13
    iget-object v3, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 15
    new-instance v4, Landroidx/media3/exoplayer/v4$b;

    .line 17
    invoke-direct {v4, v0, v1, v2}, Landroidx/media3/exoplayer/v4$b;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/s0$c;Landroidx/media3/exoplayer/v4$a;)V

    .line 20
    invoke-virtual {v3, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-static {}, Landroidx/media3/common/util/r1;->L()Landroid/os/Handler;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1, v2}, Landroidx/media3/exoplayer/source/a;->a(Landroid/os/Handler;Landroidx/media3/exoplayer/source/a1;)V

    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-static {p1}, Landroidx/media3/common/util/r1;->M(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1, v2}, Landroidx/media3/exoplayer/source/a;->e(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/q;)V

    .line 38
    iget-object p1, p0, Landroidx/media3/exoplayer/v4;->l:Landroidx/media3/datasource/m1;

    .line 40
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->a:Landroidx/media3/exoplayer/analytics/j4;

    .line 42
    invoke-virtual {v0, v1, p1, v2}, Landroidx/media3/exoplayer/source/a;->I(Landroidx/media3/exoplayer/source/s0$c;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 45
    return-void
.end method


# virtual methods
.method public A()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/v4$b;

    .line 23
    :try_start_0
    iget-object v2, v1, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 25
    iget-object v3, v1, Landroidx/media3/exoplayer/v4$b;->b:Landroidx/media3/exoplayer/source/s0$c;

    .line 27
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/source/s0;->s(Landroidx/media3/exoplayer/source/s0$c;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    goto :goto_1

    .line 31
    :catch_0
    move-exception v2

    .line 32
    const-string v3, "MediaSourceList"

    .line 34
    const-string v4, "Failed to release child source."

    .line 36
    invoke-static {v3, v4, v2}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    :goto_1
    iget-object v2, v1, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 41
    iget-object v3, v1, Landroidx/media3/exoplayer/v4$b;->c:Landroidx/media3/exoplayer/v4$a;

    .line 43
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/source/s0;->z(Landroidx/media3/exoplayer/source/a1;)V

    .line 46
    iget-object v2, v1, Landroidx/media3/exoplayer/v4$b;->a:Landroidx/media3/exoplayer/source/s0;

    .line 48
    iget-object v1, v1, Landroidx/media3/exoplayer/v4$b;->c:Landroidx/media3/exoplayer/v4$a;

    .line 50
    invoke-interface {v2, v1}, Landroidx/media3/exoplayer/source/s0;->F(Landroidx/media3/exoplayer/drm/q;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->f:Ljava/util/HashMap;

    .line 56
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 59
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 61
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 64
    const/4 v0, 0x0

    .line 65
    iput-boolean v0, p0, Landroidx/media3/exoplayer/v4;->k:Z

    .line 67
    return-void
.end method

.method public B(Landroidx/media3/exoplayer/source/r0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->c:Ljava/util/IdentityHashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/v4$c;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 14
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/source/f0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 17
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$c;->c:Ljava/util/List;

    .line 19
    check-cast p1, Landroidx/media3/exoplayer/source/e0;

    .line 21
    iget-object p1, p1, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 23
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 26
    iget-object p1, p0, Landroidx/media3/exoplayer/v4;->c:Ljava/util/IdentityHashMap;

    .line 28
    invoke-virtual {p1}, Ljava/util/IdentityHashMap;->isEmpty()Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 34
    invoke-direct {p0}, Landroidx/media3/exoplayer/v4;->l()V

    .line 37
    :cond_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/v4;->v(Landroidx/media3/exoplayer/v4$c;)V

    .line 40
    return-void
.end method

.method public C(IILandroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    if-gt p1, p2, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v0

    .line 11
    if-gt p2, v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 19
    iput-object p3, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 21
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v4;->D(II)V

    .line 24
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public E(Ljava/util/List;Landroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/v4$c;",
            ">;",
            "Landroidx/media3/exoplayer/source/s1;",
            ")",
            "Landroidx/media3/common/o4;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {p0, v1, v0}, Landroidx/media3/exoplayer/v4;->D(II)V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0, v0, p1, p2}, Landroidx/media3/exoplayer/v4;->f(ILjava/util/List;Landroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public F(Landroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s1;->getLength()I

    .line 10
    move-result v1

    .line 11
    if-eq v1, v0, :cond_0

    .line 13
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s1;->d()Landroidx/media3/exoplayer/source/s1;

    .line 16
    move-result-object p1

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-interface {p1, v1, v0}, Landroidx/media3/exoplayer/source/s1;->i(II)Landroidx/media3/exoplayer/source/s1;

    .line 21
    move-result-object p1

    .line 22
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 24
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public G(IILjava/util/List;)Landroidx/media3/common/o4;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)",
            "Landroidx/media3/common/o4;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ltz p1, :cond_0

    .line 5
    if-gt p1, p2, :cond_0

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    move-result v2

    .line 13
    if-gt p2, v2, :cond_0

    .line 15
    move v2, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v2, v0

    .line 18
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 24
    move-result v2

    .line 25
    sub-int v3, p2, p1

    .line 27
    if-ne v2, v3, :cond_1

    .line 29
    move v0, v1

    .line 30
    :cond_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 33
    move v0, p1

    .line 34
    :goto_1
    if-ge v0, p2, :cond_2

    .line 36
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 38
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/media3/exoplayer/v4$c;

    .line 44
    iget-object v1, v1, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 46
    sub-int v2, v0, p1

    .line 48
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Landroidx/media3/common/z0;

    .line 54
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/f0;->M(Landroidx/media3/common/z0;)V

    .line 57
    add-int/lit8 v0, v0, 0x1

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 63
    move-result-object p1

    .line 64
    return-object p1
.end method

.method public f(ILjava/util/List;Landroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/v4$c;",
            ">;",
            "Landroidx/media3/exoplayer/source/s1;",
            ")",
            "Landroidx/media3/common/o4;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 7
    iput-object p3, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 9
    move p3, p1

    .line 10
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 13
    move-result v0

    .line 14
    add-int/2addr v0, p1

    .line 15
    if-ge p3, v0, :cond_3

    .line 17
    sub-int v0, p3, p1

    .line 19
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/media3/exoplayer/v4$c;

    .line 25
    if-lez p3, :cond_0

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 29
    add-int/lit8 v2, p3, -0x1

    .line 31
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroidx/media3/exoplayer/v4$c;

    .line 37
    iget-object v2, v1, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 39
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/f0;->U0()Landroidx/media3/common/o4;

    .line 42
    move-result-object v2

    .line 43
    iget v1, v1, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 45
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 48
    move-result v2

    .line 49
    add-int/2addr v2, v1

    .line 50
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/v4$c;->c(I)V

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    const/4 v1, 0x0

    .line 55
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/v4$c;->c(I)V

    .line 58
    :goto_1
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 60
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/f0;->U0()Landroidx/media3/common/o4;

    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Landroidx/media3/common/o4;->y()I

    .line 67
    move-result v1

    .line 68
    invoke-direct {p0, p3, v1}, Landroidx/media3/exoplayer/v4;->h(II)V

    .line 71
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 73
    invoke-interface {v1, p3, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 76
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->d:Ljava/util/Map;

    .line 78
    iget-object v2, v0, Landroidx/media3/exoplayer/v4$c;->b:Ljava/lang/Object;

    .line 80
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    iget-boolean v1, p0, Landroidx/media3/exoplayer/v4;->k:Z

    .line 85
    if-eqz v1, :cond_2

    .line 87
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/v4;->z(Landroidx/media3/exoplayer/v4$c;)V

    .line 90
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->c:Ljava/util/IdentityHashMap;

    .line 92
    invoke-virtual {v1}, Ljava/util/IdentityHashMap;->isEmpty()Z

    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_1

    .line 98
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 100
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 103
    goto :goto_2

    .line 104
    :cond_1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/v4;->k(Landroidx/media3/exoplayer/v4$c;)V

    .line 107
    :cond_2
    :goto_2
    add-int/lit8 p3, p3, 0x1

    .line 109
    goto :goto_0

    .line 110
    :cond_3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 113
    move-result-object p1

    .line 114
    return-object p1
.end method

.method public g(Landroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/source/s1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 6
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s1;->d()Landroidx/media3/exoplayer/source/s1;

    .line 9
    move-result-object p1

    .line 10
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 12
    iget-object p1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/v4;->D(II)V

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public i(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/a;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 9
    invoke-static {v1}, Landroidx/media3/exoplayer/a;->G(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/s0$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/s0$b;

    .line 16
    move-result-object p1

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->d:Ljava/util/Map;

    .line 19
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/media3/exoplayer/v4$c;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/v4;->m(Landroidx/media3/exoplayer/v4$c;)V

    .line 31
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$c;->c:Ljava/util/List;

    .line 33
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    iget-object v1, v0, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 38
    invoke-virtual {v1, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/f0;->R0(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/e0;

    .line 41
    move-result-object p1

    .line 42
    iget-object p2, p0, Landroidx/media3/exoplayer/v4;->c:Ljava/util/IdentityHashMap;

    .line 44
    invoke-virtual {p2, p1, v0}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    invoke-direct {p0}, Landroidx/media3/exoplayer/v4;->l()V

    .line 50
    return-object p1
.end method

.method public j()Landroidx/media3/common/o4;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object v0, Landroidx/media3/common/o4;->a:Landroidx/media3/common/o4;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    move v1, v0

    .line 14
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 16
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 19
    move-result v2

    .line 20
    if-ge v0, v2, :cond_1

    .line 22
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 24
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/media3/exoplayer/v4$c;

    .line 30
    iput v1, v2, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 32
    iget-object v2, v2, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 34
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/f0;->U0()Landroidx/media3/common/o4;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/media3/common/o4;->y()I

    .line 41
    move-result v2

    .line 42
    add-int/2addr v1, v2

    .line 43
    add-int/lit8 v0, v0, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/f5;

    .line 48
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 50
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 52
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/f5;-><init>(Ljava/util/Collection;Landroidx/media3/exoplayer/source/s1;)V

    .line 55
    return-object v0
.end method

.method public r()Landroidx/media3/exoplayer/source/s1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 3
    return-object v0
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/v4;->k:Z

    .line 3
    return v0
.end method

.method public w(IILandroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 1

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    invoke-virtual {p0, p1, v0, p2, p3}, Landroidx/media3/exoplayer/v4;->x(IIILandroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public x(IIILandroidx/media3/exoplayer/source/s1;)Landroidx/media3/common/o4;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ltz p1, :cond_0

    .line 4
    if-gt p1, p2, :cond_0

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    move-result v1

    .line 12
    if-gt p2, v1, :cond_0

    .line 14
    if-ltz p3, :cond_0

    .line 16
    move v1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 22
    iput-object p4, p0, Landroidx/media3/exoplayer/v4;->j:Landroidx/media3/exoplayer/source/s1;

    .line 24
    if-eq p1, p2, :cond_3

    .line 26
    if-ne p1, p3, :cond_1

    .line 28
    goto :goto_2

    .line 29
    :cond_1
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    .line 32
    move-result p4

    .line 33
    sub-int v1, p2, p1

    .line 35
    add-int/2addr v1, p3

    .line 36
    sub-int/2addr v1, v0

    .line 37
    add-int/lit8 v0, p2, -0x1

    .line 39
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 42
    move-result v0

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 45
    invoke-interface {v1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Landroidx/media3/exoplayer/v4$c;

    .line 51
    iget v1, v1, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 53
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 55
    invoke-static {v2, p1, p2, p3}, Landroidx/media3/common/util/r1;->M1(Ljava/util/List;III)V

    .line 58
    :goto_1
    if-gt p4, v0, :cond_2

    .line 60
    iget-object p1, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 62
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Landroidx/media3/exoplayer/v4$c;

    .line 68
    iput v1, p1, Landroidx/media3/exoplayer/v4$c;->d:I

    .line 70
    iget-object p1, p1, Landroidx/media3/exoplayer/v4$c;->a:Landroidx/media3/exoplayer/source/f0;

    .line 72
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/f0;->U0()Landroidx/media3/common/o4;

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroidx/media3/common/o4;->y()I

    .line 79
    move-result p1

    .line 80
    add-int/2addr v1, p1

    .line 81
    add-int/lit8 p4, p4, 0x1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_3
    :goto_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/v4;->j()Landroidx/media3/common/o4;

    .line 92
    move-result-object p1

    .line 93
    return-object p1
.end method

.method public y(Landroidx/media3/datasource/m1;)V
    .locals 3
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/v4;->k:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/v4;->l:Landroidx/media3/datasource/m1;

    .line 10
    const/4 p1, 0x0

    .line 11
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    move-result v0

    .line 17
    if-ge p1, v0, :cond_0

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/v4;->b:Ljava/util/List;

    .line 21
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/media3/exoplayer/v4$c;

    .line 27
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/v4;->z(Landroidx/media3/exoplayer/v4$c;)V

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/v4;->g:Ljava/util/Set;

    .line 32
    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 35
    add-int/lit8 p1, p1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/v4;->k:Z

    .line 40
    return-void
.end method
