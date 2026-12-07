.class public final synthetic Landroidx/media3/exoplayer/w2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/media3/exoplayer/v2;

.field public final synthetic d:Landroidx/media3/exoplayer/analytics/j4;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ZLandroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/w2;->a:Landroid/content/Context;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/w2;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/w2;->c:Landroidx/media3/exoplayer/v2;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/w2;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/w2;->a:Landroid/content/Context;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/w2;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/w2;->c:Landroidx/media3/exoplayer/v2;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/w2;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/v2$b;->a(Landroid/content/Context;ZLandroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 12
    return-void
.end method
