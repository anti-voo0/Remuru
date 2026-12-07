.class public final synthetic Landroidx/media3/exoplayer/c6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/f6;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/f6;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/c6;->a:Landroidx/media3/exoplayer/f6;

    .line 6
    iput p2, p0, Landroidx/media3/exoplayer/c6;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c6;->a:Landroidx/media3/exoplayer/f6;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/c6;->b:I

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/f6$c;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/exoplayer/f6;->h(Landroidx/media3/exoplayer/f6;ILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
