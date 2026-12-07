.class public final synthetic Landroidx/media3/exoplayer/source/preload/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/p;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/m;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/m;->a:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/source/preload/p;->X(Landroidx/media3/exoplayer/source/preload/p;)V

    .line 6
    return-void
.end method
