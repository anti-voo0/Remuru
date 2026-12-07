.class public final Landroidx/media3/exoplayer/drm/n0$b;
.super Ljava/lang/Object;
.source "KeyRequestInfo.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lcom/google/common/collect/k6$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6$a<",
            "Landroidx/media3/exoplayer/source/c0;",
            ">;"
        }
    .end annotation
.end field

.field private b:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/n0$b;->a:Lcom/google/common/collect/k6$a;

    .line 10
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/drm/n0$b;)Lcom/google/common/collect/k6$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/n0$b;->a:Lcom/google/common/collect/k6$a;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/drm/n0$b;)Lcom/google/common/collect/k6;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/n0$b;->b:Lcom/google/common/collect/k6;

    .line 3
    return-object p0
.end method


# virtual methods
.method public c(Landroidx/media3/exoplayer/source/c0;)Landroidx/media3/exoplayer/drm/n0$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/n0$b;->a:Lcom/google/common/collect/k6$a;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 6
    return-object p0
.end method

.method public d()Landroidx/media3/exoplayer/drm/n0;
    .locals 2
    .annotation runtime Lmd/e;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/n0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/drm/n0;-><init>(Landroidx/media3/exoplayer/drm/n0$b;Landroidx/media3/exoplayer/drm/n0$a;)V

    .line 7
    return-object v0
.end method

.method public e(Ljava/util/List;)Landroidx/media3/exoplayer/drm/n0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;)",
            "Landroidx/media3/exoplayer/drm/n0$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/n0$b;->b:Lcom/google/common/collect/k6;

    .line 7
    return-object p0
.end method
