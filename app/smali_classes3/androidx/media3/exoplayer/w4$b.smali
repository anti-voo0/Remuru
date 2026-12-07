.class public final Landroidx/media3/exoplayer/w4$b;
.super Ljava/lang/Object;
.source "MetadataRetriever.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/w4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Landroidx/media3/common/z0;

.field private c:Landroidx/media3/exoplayer/source/s0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/common/util/k;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/common/z0;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/w4$b;->a:Landroid/content/Context;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iput-object p2, p0, Landroidx/media3/exoplayer/w4$b;->b:Landroidx/media3/common/z0;

    .line 19
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 21
    iput-object p1, p0, Landroidx/media3/exoplayer/w4$b;->d:Landroidx/media3/common/util/k;

    .line 23
    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/w4;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/w4$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/w4$b;->a:Landroid/content/Context;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    const-string v1, "Context must be provided if MediaSource.Factory is not set."

    .line 14
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 17
    new-instance v0, Landroidx/media3/extractor/n;

    .line 19
    invoke-direct {v0}, Landroidx/media3/extractor/n;-><init>()V

    .line 22
    const/16 v1, 0x104

    .line 24
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/n;->x(I)Landroidx/media3/extractor/n;

    .line 27
    new-instance v1, Landroidx/media3/exoplayer/source/o;

    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/w4$b;->a:Landroid/content/Context;

    .line 31
    invoke-direct {v1, v2, v0}, Landroidx/media3/exoplayer/source/o;-><init>(Landroid/content/Context;Landroidx/media3/extractor/x;)V

    .line 34
    iput-object v1, p0, Landroidx/media3/exoplayer/w4$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 36
    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/a5;

    .line 38
    iget-object v1, p0, Landroidx/media3/exoplayer/w4$b;->b:Landroidx/media3/common/z0;

    .line 40
    iget-object v2, p0, Landroidx/media3/exoplayer/w4$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 42
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    iget-object v3, p0, Landroidx/media3/exoplayer/w4$b;->d:Landroidx/media3/common/util/k;

    .line 47
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/exoplayer/a5;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/common/util/k;)V

    .line 50
    new-instance v1, Landroidx/media3/exoplayer/w4;

    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v1, v0, v2}, Landroidx/media3/exoplayer/w4;-><init>(Landroidx/media3/exoplayer/a5;Landroidx/media3/exoplayer/w4$a;)V

    .line 56
    return-object v1
.end method

.method public b(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/w4$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/w4$b;->d:Landroidx/media3/common/util/k;

    .line 6
    return-object p0
.end method

.method public c(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/w4$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/w4$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method
