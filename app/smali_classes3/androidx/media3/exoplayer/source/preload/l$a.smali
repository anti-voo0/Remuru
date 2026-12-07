.class public abstract Landroidx/media3/exoplayer/source/preload/l$a;
.super Ljava/lang/Object;
.source "BasePreloadManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40c
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "PreloadStatusT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field protected final a:Landroidx/media3/exoplayer/source/preload/h1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/preload/h1<",
            "TT;TPreloadStatusT;>;"
        }
    .end annotation
.end field

.field protected b:Landroidx/media3/exoplayer/source/preload/g1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/preload/g1<",
            "TT;>;"
        }
    .end annotation
.end field

.field protected c:Landroidx/media3/exoplayer/source/preload/h0;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/preload/g1;Landroidx/media3/exoplayer/source/preload/h1;Landroidx/media3/exoplayer/source/preload/h0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/g1<",
            "TT;>;",
            "Landroidx/media3/exoplayer/source/preload/h1<",
            "TT;TPreloadStatusT;>;",
            "Landroidx/media3/exoplayer/source/preload/h0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l$a;->b:Landroidx/media3/exoplayer/source/preload/g1;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l$a;->a:Landroidx/media3/exoplayer/source/preload/h1;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l$a;->c:Landroidx/media3/exoplayer/source/preload/h0;

    .line 10
    return-void
.end method


# virtual methods
.method public abstract a()Landroidx/media3/exoplayer/source/preload/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>;"
        }
    .end annotation
.end method
