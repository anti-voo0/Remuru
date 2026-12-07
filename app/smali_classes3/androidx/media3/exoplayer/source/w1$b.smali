.class public final Landroidx/media3/exoplayer/source/w1$b;
.super Ljava/lang/Object;
.source "SingleSampleMediaSource.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/w1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroidx/media3/datasource/o$a;

.field private b:Landroidx/media3/exoplayer/upstream/m;

.field private c:Z

.field private d:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Lcom/google/common/base/s0;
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


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/o$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1$b;->a:Landroidx/media3/datasource/o$a;

    .line 9
    new-instance p1, Landroidx/media3/exoplayer/upstream/l;

    .line 11
    const/4 v0, -0x1

    .line 12
    invoke-direct {p1, v0}, Landroidx/media3/exoplayer/upstream/l;-><init>(I)V

    .line 15
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1$b;->b:Landroidx/media3/exoplayer/upstream/m;

    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/w1$b;->c:Z

    .line 20
    return-void
.end method

.method public static synthetic a(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/concurrent/Executor;

    .line 7
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/util/c;->Q3(Ljava/util/concurrent/Executor;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public b(Landroidx/media3/common/z0$k;J)Landroidx/media3/exoplayer/source/w1;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/w1;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/w1$b;->e:Ljava/lang/String;

    .line 5
    iget-object v3, p0, Landroidx/media3/exoplayer/source/w1$b;->a:Landroidx/media3/datasource/o$a;

    .line 7
    iget-object v6, p0, Landroidx/media3/exoplayer/source/w1$b;->b:Landroidx/media3/exoplayer/upstream/m;

    .line 9
    iget-boolean v7, p0, Landroidx/media3/exoplayer/source/w1$b;->c:Z

    .line 11
    iget-object v8, p0, Landroidx/media3/exoplayer/source/w1$b;->d:Ljava/lang/Object;

    .line 13
    iget-object v9, p0, Landroidx/media3/exoplayer/source/w1$b;->f:Lcom/google/common/base/s0;

    .line 15
    const/4 v10, 0x0

    .line 16
    move-object v2, p1

    .line 17
    move-wide v4, p2

    .line 18
    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/source/w1;-><init>(Ljava/lang/String;Landroidx/media3/common/z0$k;Landroidx/media3/datasource/o$a;JLandroidx/media3/exoplayer/upstream/m;ZLjava/lang/Object;Lcom/google/common/base/s0;Landroidx/media3/exoplayer/source/w1$a;)V

    .line 21
    return-object v0
.end method

.method public c(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/source/w1$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/util/concurrent/Executor;",
            ">(",
            "Lcom/google/common/base/s0<",
            "TT;>;",
            "Landroidx/media3/common/util/r<",
            "TT;>;)",
            "Landroidx/media3/exoplayer/source/w1$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/x1;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/source/x1;-><init>(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)V

    .line 6
    iput-object v0, p0, Landroidx/media3/exoplayer/source/w1$b;->f:Lcom/google/common/base/s0;

    .line 8
    return-object p0
.end method

.method public d(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/w1$b;
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/upstream/m;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/upstream/l;

    .line 6
    const/4 v0, -0x1

    .line 7
    invoke-direct {p1, v0}, Landroidx/media3/exoplayer/upstream/l;-><init>(I)V

    .line 10
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1$b;->b:Landroidx/media3/exoplayer/upstream/m;

    .line 12
    return-object p0
.end method

.method public e(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/w1$b;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1$b;->d:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method public f(Ljava/lang/String;)Landroidx/media3/exoplayer/source/w1$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w1$b;->e:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public g(Z)Landroidx/media3/exoplayer/source/w1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/w1$b;->c:Z

    .line 3
    return-object p0
.end method
