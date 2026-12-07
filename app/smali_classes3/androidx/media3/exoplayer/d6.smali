.class public final synthetic Landroidx/media3/exoplayer/d6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/f6;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/f6;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/d6;->a:Landroidx/media3/exoplayer/f6;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/d6;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/d6;->a:Landroidx/media3/exoplayer/f6;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/d6;->b:Z

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/f6$c;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/f6;->a(Landroidx/media3/exoplayer/f6;ZLandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
