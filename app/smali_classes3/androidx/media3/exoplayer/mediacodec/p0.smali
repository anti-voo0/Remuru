.class public final synthetic Landroidx/media3/exoplayer/mediacodec/p0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$f;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroidx/media3/common/m0;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/p0;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/mediacodec/p0;->b:Landroidx/media3/common/m0;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/p0;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/p0;->b:Landroidx/media3/common/m0;

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/mediacodec/w;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->d(Landroid/content/Context;Landroidx/media3/common/m0;Landroidx/media3/exoplayer/mediacodec/w;)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method
