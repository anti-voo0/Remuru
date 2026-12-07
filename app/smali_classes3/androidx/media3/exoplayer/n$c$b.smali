.class Landroidx/media3/exoplayer/n$c$b;
.super Landroid/media/MediaRouter2$ControllerCallback;
.source "DefaultSuitableOutputChecker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/n$c;->b(Landroidx/media3/exoplayer/h6$a;Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/n$c;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/n$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/n$c$b;->a:Landroidx/media3/exoplayer/n$c;

    .line 3
    invoke-direct {p0}, Landroid/media/MediaRouter2$ControllerCallback;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onControllerUpdated(Landroid/media/MediaRouter2$RoutingController;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/n$c$b;->a:Landroidx/media3/exoplayer/n$c;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/n$c;->i(Landroidx/media3/exoplayer/n$c;)Landroidx/media3/common/util/g;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/n$c$b;->a:Landroidx/media3/exoplayer/n$c;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/n$c;->g(Landroidx/media3/exoplayer/n$c;)Landroid/media/MediaRouter2;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/n$c;->h(Landroid/media/MediaRouter2;)Z

    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/g;->g(Ljava/lang/Object;)V

    .line 24
    return-void
.end method
