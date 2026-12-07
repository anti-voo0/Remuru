.class public final Landroidx/media3/exoplayer/n5$b;
.super Ljava/lang/Object;
.source "ScrubbingModeParameters.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/n5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/lang/Double;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Ljava/lang/Double;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:Z

.field private h:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x5

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/google/common/collect/y6;->O(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/n5$b;->a:Lcom/google/common/collect/y6;

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->d:Z

    .line 5
    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->e:Z

    .line 6
    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->f:Z

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->g:Z

    .line 8
    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->h:Z

    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/n5;)V
    .locals 1

    .prologue
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iget-object v0, p1, Landroidx/media3/exoplayer/n5;->a:Lcom/google/common/collect/y6;

    iput-object v0, p0, Landroidx/media3/exoplayer/n5$b;->a:Lcom/google/common/collect/y6;

    .line 11
    iget-object v0, p1, Landroidx/media3/exoplayer/n5;->b:Ljava/lang/Double;

    iput-object v0, p0, Landroidx/media3/exoplayer/n5$b;->b:Ljava/lang/Double;

    .line 12
    iget-object v0, p1, Landroidx/media3/exoplayer/n5;->c:Ljava/lang/Double;

    iput-object v0, p0, Landroidx/media3/exoplayer/n5$b;->c:Ljava/lang/Double;

    .line 13
    iget-boolean v0, p1, Landroidx/media3/exoplayer/n5;->d:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->d:Z

    .line 14
    iget-boolean v0, p1, Landroidx/media3/exoplayer/n5;->f:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->e:Z

    .line 15
    iget-boolean v0, p1, Landroidx/media3/exoplayer/n5;->i:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->f:Z

    .line 16
    iget-boolean v0, p1, Landroidx/media3/exoplayer/n5;->g:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5$b;->g:Z

    .line 17
    iget-boolean p1, p1, Landroidx/media3/exoplayer/n5;->h:Z

    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->h:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/n5;Landroidx/media3/exoplayer/n5$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/n5$b;-><init>(Landroidx/media3/exoplayer/n5;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/n5$b;)Lcom/google/common/collect/y6;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/n5$b;->a:Lcom/google/common/collect/y6;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/n5$b;)Ljava/lang/Double;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/n5$b;->b:Ljava/lang/Double;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/n5$b;)Ljava/lang/Double;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/n5$b;->c:Ljava/lang/Double;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/n5$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/n5$b;->d:Z

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/n5$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/n5$b;->e:Z

    .line 3
    return p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/n5$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/n5$b;->f:Z

    .line 3
    return p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/n5$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/n5$b;->g:Z

    .line 3
    return p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/n5$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/n5$b;->h:Z

    .line 3
    return p0
.end method


# virtual methods
.method public i()Landroidx/media3/exoplayer/n5;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/n5;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/n5;-><init>(Landroidx/media3/exoplayer/n5$b;Landroidx/media3/exoplayer/n5$a;)V

    .line 7
    return-object v0
.end method

.method public j(Z)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->f:Z

    .line 3
    return-object p0
.end method

.method public k(Z)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->e:Z

    .line 3
    return-object p0
.end method

.method public l(Ljava/util/Set;)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/media3/exoplayer/n5$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/y6;->B(Ljava/util/Collection;)Lcom/google/common/collect/y6;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/n5$b;->a:Lcom/google/common/collect/y6;

    .line 7
    return-object p0
.end method

.method public m(Ljava/lang/Double;Ljava/lang/Double;)Landroidx/media3/exoplayer/n5$b;
    .locals 8
    .param p1    # Ljava/lang/Double;
        .annotation build Landroidx/annotation/q0;
        .end annotation

        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p2    # Ljava/lang/Double;
        .annotation build Landroidx/annotation/q0;
        .end annotation

        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    if-nez p2, :cond_1

    .line 10
    move v3, v1

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    move v3, v0

    .line 13
    :goto_1
    if-ne v2, v3, :cond_2

    .line 15
    move v2, v1

    .line 16
    goto :goto_2

    .line 17
    :cond_2
    move v2, v0

    .line 18
    :goto_2
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 23
    const-wide/16 v4, 0x0

    .line 25
    if-eqz p1, :cond_4

    .line 27
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 30
    move-result-wide v6

    .line 31
    cmpl-double v6, v6, v4

    .line 33
    if-ltz v6, :cond_3

    .line 35
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 38
    move-result-wide v6

    .line 39
    cmpg-double v6, v6, v2

    .line 41
    if-gtz v6, :cond_3

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move v6, v0

    .line 45
    goto :goto_4

    .line 46
    :cond_4
    :goto_3
    move v6, v1

    .line 47
    :goto_4
    invoke-static {v6}, Lcom/google/common/base/j0;->d(Z)V

    .line 50
    if-eqz p2, :cond_5

    .line 52
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 55
    move-result-wide v6

    .line 56
    cmpl-double v4, v6, v4

    .line 58
    if-ltz v4, :cond_6

    .line 60
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 63
    move-result-wide v4

    .line 64
    cmpg-double v2, v4, v2

    .line 66
    if-gtz v2, :cond_6

    .line 68
    :cond_5
    move v0, v1

    .line 69
    :cond_6
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 72
    iput-object p1, p0, Landroidx/media3/exoplayer/n5$b;->b:Ljava/lang/Double;

    .line 74
    iput-object p2, p0, Landroidx/media3/exoplayer/n5$b;->c:Ljava/lang/Double;

    .line 76
    return-object p0
.end method

.method public n(Z)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->e:Z

    .line 5
    return-object p0
.end method

.method public o(Z)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->g:Z

    .line 3
    return-object p0
.end method

.method public p(Z)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->d:Z

    .line 3
    return-object p0
.end method

.method public q(Z)Landroidx/media3/exoplayer/n5$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5$b;->h:Z

    .line 3
    return-object p0
.end method
