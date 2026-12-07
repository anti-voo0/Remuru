.class public final Landroidx/media3/exoplayer/drm/n0;
.super Ljava/lang/Object;
.source "KeyRequestInfo.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/n0$b;
    }
.end annotation


# instance fields
.field public final a:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/source/c0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lcom/google/common/collect/k6;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/drm/n0$b;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/drm/n0$b;->a(Landroidx/media3/exoplayer/drm/n0$b;)Lcom/google/common/collect/k6$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/drm/n0;->a:Lcom/google/common/collect/k6;

    .line 4
    invoke-static {p1}, Landroidx/media3/exoplayer/drm/n0$b;->b(Landroidx/media3/exoplayer/drm/n0$b;)Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/drm/n0;->b:Lcom/google/common/collect/k6;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/drm/n0$b;Landroidx/media3/exoplayer/drm/n0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/n0;-><init>(Landroidx/media3/exoplayer/drm/n0$b;)V

    return-void
.end method
