.class public final synthetic Landroidx/media3/exoplayer/source/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/l;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/l;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/k;->a:Landroidx/media3/exoplayer/source/l;

    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/k;->a:Landroidx/media3/exoplayer/source/l;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/l;->E0(Landroidx/media3/exoplayer/source/l;Landroid/os/Message;)Z

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
