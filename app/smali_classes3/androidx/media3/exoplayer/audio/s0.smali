.class public final synthetic Landroidx/media3/exoplayer/audio/s0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/b0$a;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/s0;->a:J

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/s0;->a:J

    .line 3
    check-cast p1, Landroidx/media3/exoplayer/audio/AudioOutput$a;

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/audio/AudioOutput$a;->a(J)V

    .line 8
    return-void
.end method
