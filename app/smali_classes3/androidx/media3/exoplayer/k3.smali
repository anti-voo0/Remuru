.class public final synthetic Landroidx/media3/exoplayer/k3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:Landroidx/media3/common/util/x;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/util/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/k3;->a:Landroidx/media3/common/util/x;

    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/k3;->a:Landroidx/media3/common/util/x;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 6
    return-void
.end method
