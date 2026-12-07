.class public final synthetic Landroidx/media3/exoplayer/analytics/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/b0$a;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/analytics/b$b;

.field public final synthetic b:Landroidx/media3/exoplayer/drm/n0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/drm/n0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/z;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/z;->b:Landroidx/media3/exoplayer/drm/n0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/z;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/z;->b:Landroidx/media3/exoplayer/drm/n0;

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/analytics/b;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/analytics/w1;->D1(Landroidx/media3/exoplayer/analytics/b$b;Landroidx/media3/exoplayer/drm/n0;Landroidx/media3/exoplayer/analytics/b;)V

    .line 10
    return-void
.end method
