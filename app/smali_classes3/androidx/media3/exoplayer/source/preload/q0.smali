.class public final synthetic Landroidx/media3/exoplayer/source/preload/q0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/r;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/l0$b;

.field public final synthetic b:Ljava/io/IOException;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/l0$b;Ljava/io/IOException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/q0;->a:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/q0;->b:Ljava/io/IOException;

    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/q0;->a:Landroidx/media3/exoplayer/source/preload/l0$b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/q0;->b:Ljava/io/IOException;

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/source/preload/l0$d;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/source/preload/l0$b;->h(Landroidx/media3/exoplayer/source/preload/l0$b;Ljava/io/IOException;Landroidx/media3/exoplayer/source/preload/l0$d;)V

    .line 10
    return-void
.end method
