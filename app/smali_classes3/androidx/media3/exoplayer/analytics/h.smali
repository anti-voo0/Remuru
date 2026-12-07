.class public final synthetic Landroidx/media3/exoplayer/analytics/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/b0$a;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/analytics/b$b;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/analytics/b$b;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/h;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/analytics/h;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/h;->a:Landroidx/media3/exoplayer/analytics/b$b;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/analytics/h;->b:Z

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/analytics/b;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/analytics/w1;->e1(Landroidx/media3/exoplayer/analytics/b$b;ZLandroidx/media3/exoplayer/analytics/b;)V

    .line 10
    return-void
.end method
