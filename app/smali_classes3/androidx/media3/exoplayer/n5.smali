.class public final Landroidx/media3/exoplayer/n5;
.super Ljava/lang/Object;
.source "ScrubbingModeParameters.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/n5$b;
    }
.end annotation


# static fields
.field public static final j:Landroidx/media3/exoplayer/n5;


# instance fields
.field public final a:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Double;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field public final c:Ljava/lang/Double;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field public final d:Z

.field public final e:Z
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/n5$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/n5$b;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/n5$b;->i()Landroidx/media3/exoplayer/n5;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/media3/exoplayer/n5;->j:Landroidx/media3/exoplayer/n5;

    .line 12
    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/n5$b;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->a(Landroidx/media3/exoplayer/n5$b;)Lcom/google/common/collect/y6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/n5;->a:Lcom/google/common/collect/y6;

    .line 4
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->b(Landroidx/media3/exoplayer/n5$b;)Ljava/lang/Double;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/n5;->b:Ljava/lang/Double;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->c(Landroidx/media3/exoplayer/n5$b;)Ljava/lang/Double;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/n5;->c:Ljava/lang/Double;

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->d(Landroidx/media3/exoplayer/n5$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5;->d:Z

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->e(Landroidx/media3/exoplayer/n5$b;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5;->e:Z

    .line 8
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->e(Landroidx/media3/exoplayer/n5$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5;->f:Z

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->f(Landroidx/media3/exoplayer/n5$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5;->i:Z

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->g(Landroidx/media3/exoplayer/n5$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/n5;->g:Z

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/n5$b;->h(Landroidx/media3/exoplayer/n5$b;)Z

    move-result p1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/n5;->h:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/n5$b;Landroidx/media3/exoplayer/n5$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/n5;-><init>(Landroidx/media3/exoplayer/n5$b;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/n5$b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/n5$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/n5$b;-><init>(Landroidx/media3/exoplayer/n5;Landroidx/media3/exoplayer/n5$a;)V

    .line 7
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/exoplayer/n5;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/media3/exoplayer/n5;

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/n5;->a:Lcom/google/common/collect/y6;

    .line 11
    iget-object v2, p1, Landroidx/media3/exoplayer/n5;->a:Lcom/google/common/collect/y6;

    .line 13
    invoke-virtual {v0, v2}, Lcom/google/common/collect/y6;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-boolean v0, p0, Landroidx/media3/exoplayer/n5;->f:Z

    .line 21
    iget-boolean v2, p1, Landroidx/media3/exoplayer/n5;->f:Z

    .line 23
    if-ne v0, v2, :cond_1

    .line 25
    iget-boolean v0, p0, Landroidx/media3/exoplayer/n5;->i:Z

    .line 27
    iget-boolean v2, p1, Landroidx/media3/exoplayer/n5;->i:Z

    .line 29
    if-ne v0, v2, :cond_1

    .line 31
    iget-object v0, p0, Landroidx/media3/exoplayer/n5;->b:Ljava/lang/Double;

    .line 33
    iget-object v2, p1, Landroidx/media3/exoplayer/n5;->b:Ljava/lang/Double;

    .line 35
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    iget-object v0, p0, Landroidx/media3/exoplayer/n5;->c:Ljava/lang/Double;

    .line 43
    iget-object v2, p1, Landroidx/media3/exoplayer/n5;->c:Ljava/lang/Double;

    .line 45
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 51
    iget-boolean v0, p0, Landroidx/media3/exoplayer/n5;->d:Z

    .line 53
    iget-boolean v2, p1, Landroidx/media3/exoplayer/n5;->d:Z

    .line 55
    if-ne v0, v2, :cond_1

    .line 57
    iget-boolean v0, p0, Landroidx/media3/exoplayer/n5;->g:Z

    .line 59
    iget-boolean v2, p1, Landroidx/media3/exoplayer/n5;->g:Z

    .line 61
    if-ne v0, v2, :cond_1

    .line 63
    iget-boolean v0, p0, Landroidx/media3/exoplayer/n5;->h:Z

    .line 65
    iget-boolean p1, p1, Landroidx/media3/exoplayer/n5;->h:Z

    .line 67
    if-ne v0, p1, :cond_1

    .line 69
    const/4 p1, 0x1

    .line 70
    return p1

    .line 71
    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n5;->a:Lcom/google/common/collect/y6;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/n5;->b:Ljava/lang/Double;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/n5;->c:Ljava/lang/Double;

    .line 7
    iget-boolean v3, p0, Landroidx/media3/exoplayer/n5;->d:Z

    .line 9
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object v3

    .line 13
    iget-boolean v4, p0, Landroidx/media3/exoplayer/n5;->f:Z

    .line 15
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    move-result-object v4

    .line 19
    iget-boolean v5, p0, Landroidx/media3/exoplayer/n5;->i:Z

    .line 21
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    move-result-object v5

    .line 25
    iget-boolean v6, p0, Landroidx/media3/exoplayer/n5;->g:Z

    .line 27
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    move-result-object v6

    .line 31
    iget-boolean v7, p0, Landroidx/media3/exoplayer/n5;->h:Z

    .line 33
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    move-result-object v7

    .line 37
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 44
    move-result v0

    .line 45
    return v0
.end method
