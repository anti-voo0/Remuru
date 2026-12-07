.class public final synthetic Landroidx/media3/exoplayer/trackselection/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/k0;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/trackselection/o;

.field public final synthetic b:Landroidx/media3/exoplayer/trackselection/o$e;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/trackselection/o;Landroidx/media3/exoplayer/trackselection/o$e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/i;->a:Landroidx/media3/exoplayer/trackselection/o;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/trackselection/i;->b:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/i;->a:Landroidx/media3/exoplayer/trackselection/o;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/i;->b:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 5
    check-cast p1, Landroidx/media3/common/m0;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/trackselection/o;->v(Landroidx/media3/exoplayer/trackselection/o;Landroidx/media3/exoplayer/trackselection/o$e;Landroidx/media3/common/m0;)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method
