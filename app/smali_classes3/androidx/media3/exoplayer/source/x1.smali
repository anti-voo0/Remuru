.class public final synthetic Landroidx/media3/exoplayer/source/x1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Lcom/google/common/base/s0;

.field public final synthetic b:Landroidx/media3/common/util/r;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/x1;->a:Lcom/google/common/base/s0;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/x1;->b:Landroidx/media3/common/util/r;

    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/x1;->a:Lcom/google/common/base/s0;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/x1;->b:Landroidx/media3/common/util/r;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/w1$b;->a(Lcom/google/common/base/s0;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
