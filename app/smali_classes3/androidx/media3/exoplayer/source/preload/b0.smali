.class public final synthetic Landroidx/media3/exoplayer/source/preload/b0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/k0;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/p$g;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/p$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/b0;->a:Landroidx/media3/exoplayer/source/preload/p$g;

    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/b0;->a:Landroidx/media3/exoplayer/source/preload/p$g;

    .line 3
    check-cast p1, Landroidx/media3/exoplayer/source/preload/p$g;

    .line 5
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/preload/p$g;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
