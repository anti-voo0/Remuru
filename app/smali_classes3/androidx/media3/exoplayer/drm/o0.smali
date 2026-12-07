.class public final Landroidx/media3/exoplayer/drm/o0;
.super Ljava/lang/Object;
.source "LocalMediaDrmCallback.java"

# interfaces
.implements Landroidx/media3/exoplayer/drm/p0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/drm/p0$b;


# direct methods
.method public constructor <init>([B)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/drm/p0$b;

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/drm/p0$b;-><init>([B)V

    .line 12
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/o0;->a:Landroidx/media3/exoplayer/drm/p0$b;

    .line 14
    return-void
.end method


# virtual methods
.method public a(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$b;)Landroidx/media3/exoplayer/drm/p0$b;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/o0;->a:Landroidx/media3/exoplayer/drm/p0$b;

    .line 3
    return-object p1
.end method

.method public b(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$h;)Landroidx/media3/exoplayer/drm/p0$b;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method
