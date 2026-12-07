.class public final synthetic Landroidx/media3/exoplayer/z4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/a5$e$b;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/a5;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/a5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/z4;->a:Landroidx/media3/exoplayer/a5;

    .line 6
    return-void
.end method


# virtual methods
.method public final onFailure(Ljava/lang/Exception;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/z4;->a:Landroidx/media3/exoplayer/a5;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/a5;->b(Landroidx/media3/exoplayer/a5;Ljava/lang/Exception;)V

    .line 6
    return-void
.end method
