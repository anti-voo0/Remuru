.class public final synthetic Landroidx/media3/common/util/x0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Landroidx/media3/common/util/y0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/util/y0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/x0;->a:Landroidx/media3/common/util/y0;

    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/x0;->a:Landroidx/media3/common/util/y0;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/util/y0;->a(Landroidx/media3/common/util/y0;Landroid/os/Message;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
