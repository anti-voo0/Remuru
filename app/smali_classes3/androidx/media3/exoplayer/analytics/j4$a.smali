.class final Landroidx/media3/exoplayer/analytics/j4$a;
.super Ljava/lang/Object;
.source "PlayerId.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/analytics/j4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/media/metrics/LogSessionId;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/media3/exoplayer/z3;->a()Landroid/media/metrics/LogSessionId;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/exoplayer/analytics/j4$a;->a:Landroid/media/metrics/LogSessionId;

    .line 10
    return-void
.end method


# virtual methods
.method public a(Landroid/media/metrics/LogSessionId;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/j4$a;->a:Landroid/media/metrics/LogSessionId;

    .line 3
    invoke-static {}, Landroidx/media3/exoplayer/z3;->a()Landroid/media/metrics/LogSessionId;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/a4;->a(Landroid/media/metrics/LogSessionId;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/j4$a;->a:Landroid/media/metrics/LogSessionId;

    .line 16
    return-void
.end method
