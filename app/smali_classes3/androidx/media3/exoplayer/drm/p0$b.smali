.class public final Landroidx/media3/exoplayer/drm/p0$b;
.super Ljava/lang/Object;
.source "MediaDrmCallback.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/p0$b$a;
    }
.end annotation


# instance fields
.field public final a:[B

.field public final b:Landroidx/media3/exoplayer/source/c0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/drm/p0$b$a;)V
    .locals 1

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/drm/p0$b$a;->a(Landroidx/media3/exoplayer/drm/p0$b$a;)[B

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/drm/p0$b;->a:[B

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/drm/p0$b$a;->b(Landroidx/media3/exoplayer/drm/p0$b$a;)Landroidx/media3/exoplayer/source/c0;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/drm/p0$b;->b:Landroidx/media3/exoplayer/source/c0;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/drm/p0$b$a;Landroidx/media3/exoplayer/drm/p0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/p0$b;-><init>(Landroidx/media3/exoplayer/drm/p0$b$a;)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/p0$b;->a:[B

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/p0$b;->b:Landroidx/media3/exoplayer/source/c0;

    return-void
.end method
