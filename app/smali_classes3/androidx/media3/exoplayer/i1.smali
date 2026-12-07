.class public final synthetic Landroidx/media3/exoplayer/i1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/s0$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/s0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/i1;->a:Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/i1;->a:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/ExoPlayer$b;->c(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object v0
.end method
