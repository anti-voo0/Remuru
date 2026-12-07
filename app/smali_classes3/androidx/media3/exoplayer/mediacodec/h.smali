.class public final synthetic Landroidx/media3/exoplayer/mediacodec/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/h;->a:I

    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/h;->a:I

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/f$b;->c(I)Landroid/os/HandlerThread;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
