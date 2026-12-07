.class public final synthetic Landroidx/media3/exoplayer/c1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/analytics/a;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/analytics/a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/c1;->a:Landroidx/media3/exoplayer/analytics/a;

    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c1;->a:Landroidx/media3/exoplayer/analytics/a;

    .line 3
    check-cast p1, Landroidx/media3/common/util/k;

    .line 5
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->o(Landroidx/media3/exoplayer/analytics/a;Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/analytics/a;

    .line 8
    return-object v0
.end method
