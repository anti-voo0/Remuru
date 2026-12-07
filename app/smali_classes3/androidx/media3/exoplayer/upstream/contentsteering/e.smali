.class public final Landroidx/media3/exoplayer/upstream/contentsteering/e;
.super Ljava/lang/Object;
.source "SteeringManifestTracker.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/contentsteering/e$b;,
        Landroidx/media3/exoplayer/upstream/contentsteering/e$c;
    }
.end annotation


# static fields
.field static final l:J = 0x493e0L
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/datasource/o$a;

.field private final b:Lcom/google/common/base/s0;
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

.field private final c:Landroidx/media3/common/util/k;

.field private final d:Landroidx/media3/exoplayer/upstream/contentsteering/e$c;

.field private e:Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Landroidx/media3/exoplayer/upstream/contentsteering/e$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroidx/media3/exoplayer/source/a1$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroidx/media3/exoplayer/upstream/contentsteering/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Landroidx/media3/common/util/x;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroidx/media3/exoplayer/upstream/Loader;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SteeringManifestTracker"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->m:Ljava/lang/String;

    const-string v0, "Retry-After"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->n:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;Lcom/google/common/base/s0;)V
    .locals 1
    .param p2    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o$a;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;-><init>(Landroidx/media3/datasource/o$a;Lcom/google/common/base/s0;Landroidx/media3/common/util/k;)V

    return-void
.end method

.method constructor <init>(Landroidx/media3/datasource/o$a;Lcom/google/common/base/s0;Landroidx/media3/common/util/k;)V
    .locals 0
    .param p2    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o$a;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;",
            "Landroidx/media3/common/util/k;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->a:Landroidx/media3/datasource/o$a;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->b:Lcom/google/common/base/s0;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->c:Landroidx/media3/common/util/k;

    .line 6
    new-instance p1, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;-><init>(Landroidx/media3/exoplayer/upstream/contentsteering/e;Landroidx/media3/exoplayer/upstream/contentsteering/e$a;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->d:Landroidx/media3/exoplayer/upstream/contentsteering/e$c;

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k:Z

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->o()V

    .line 4
    return-void
.end method

.method static synthetic c(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->m(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/contentsteering/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->h:Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/upstream/contentsteering/e;Landroidx/media3/exoplayer/upstream/contentsteering/a;)Landroidx/media3/exoplayer/upstream/contentsteering/a;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->h:Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 3
    return-object p1
.end method

.method static synthetic g(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/contentsteering/e$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->f:Landroidx/media3/exoplayer/upstream/contentsteering/e$b;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroid/net/Uri;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e:Landroid/net/Uri;

    .line 3
    return-object p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/upstream/contentsteering/e;Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e:Landroid/net/Uri;

    .line 3
    return-object p1
.end method

.method static synthetic j(Landroid/net/Uri;Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->n(Landroid/net/Uri;Landroid/net/Uri;)Landroid/net/Uri;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/common/util/x;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->i:Landroidx/media3/common/util/x;

    .line 3
    return-object p0
.end method

.method static synthetic l(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/Loader;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->j:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    return-object p0
.end method

.method private static m(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
            ">;JJ)",
            "Landroidx/media3/exoplayer/source/c0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/c0;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 5
    iget-object v3, p0, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {p0}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 18
    move-result-wide v10

    .line 19
    move-wide v6, p1

    .line 20
    move-wide v8, p3

    .line 21
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 24
    return-object v0
.end method

.method private static n(Landroid/net/Uri;Landroid/net/Uri;)Landroid/net/Uri;
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Landroidx/media3/common/util/i1;->c(Ljava/lang/String;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p0, p1}, Landroidx/media3/common/util/i1;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method private o()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e:Landroid/net/Uri;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->f:Landroidx/media3/exoplayer/upstream/contentsteering/e$b;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-interface {v1}, Landroidx/media3/exoplayer/upstream/contentsteering/e$b;->b()Lcom/google/common/collect/m6;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/google/common/collect/m6;->m()Lcom/google/common/collect/y6;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/util/Map$Entry;

    .line 44
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/lang/String;

    .line 50
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/lang/String;

    .line 56
    invoke-virtual {v0, v3, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    new-instance v1, Landroidx/media3/datasource/v$b;

    .line 62
    invoke-direct {v1}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 65
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    invoke-virtual {v1, v0}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 75
    invoke-virtual {v1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Landroidx/media3/exoplayer/upstream/p;

    .line 81
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->a:Landroidx/media3/datasource/o$a;

    .line 83
    invoke-interface {v2}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 86
    move-result-object v2

    .line 87
    new-instance v3, Landroidx/media3/exoplayer/upstream/contentsteering/d;

    .line 89
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 92
    const/16 v4, 0x8

    .line 94
    invoke-direct {v1, v2, v0, v4, v3}, Landroidx/media3/exoplayer/upstream/p;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;ILandroidx/media3/exoplayer/upstream/p$a;)V

    .line 97
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->j:Landroidx/media3/exoplayer/upstream/Loader;

    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->d:Landroidx/media3/exoplayer/upstream/contentsteering/e$c;

    .line 104
    const/4 v3, 0x0

    .line 105
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    .line 108
    return-void
.end method


# virtual methods
.method public p(Landroid/net/Uri;Landroidx/media3/exoplayer/upstream/contentsteering/e$b;Landroidx/media3/exoplayer/source/a1$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e:Landroid/net/Uri;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->f:Landroidx/media3/exoplayer/upstream/contentsteering/e$b;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->c:Landroidx/media3/common/util/k;

    .line 9
    invoke-static {}, Landroidx/media3/common/util/r1;->s0()Landroid/os/Looper;

    .line 12
    move-result-object p2

    .line 13
    const/4 p3, 0x0

    .line 14
    invoke-interface {p1, p2, p3}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->i:Landroidx/media3/common/util/x;

    .line 20
    iget-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->b:Lcom/google/common/base/s0;

    .line 22
    if-eqz p1, :cond_0

    .line 24
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 26
    iget-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->b:Lcom/google/common/base/s0;

    .line 28
    invoke-interface {p2}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Landroidx/media3/exoplayer/util/c;

    .line 34
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Landroidx/media3/exoplayer/util/c;)V

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 40
    const-string p2, "SteeringManifestTracker"

    .line 42
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 45
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->j:Landroidx/media3/exoplayer/upstream/Loader;

    .line 47
    const/4 p1, 0x1

    .line 48
    iput-boolean p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k:Z

    .line 50
    invoke-direct {p0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->o()V

    .line 53
    return-void
.end method

.method public q()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->h:Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 4
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->j:Landroidx/media3/exoplayer/upstream/Loader;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    .line 11
    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->j:Landroidx/media3/exoplayer/upstream/Loader;

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->i:Landroidx/media3/common/util/x;

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-interface {v1, v0}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->i:Landroidx/media3/common/util/x;

    .line 22
    :cond_1
    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->f:Landroidx/media3/exoplayer/upstream/contentsteering/e$b;

    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 26
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k:Z

    .line 29
    return-void
.end method
