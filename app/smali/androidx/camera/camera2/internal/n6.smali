.class public final synthetic Landroidx/camera/camera2/internal/n6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/o6;

.field public final synthetic b:Landroidx/camera/core/w3;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/o6;Landroidx/camera/core/w3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/n6;->a:Landroidx/camera/camera2/internal/o6;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/n6;->b:Landroidx/camera/core/w3;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/n6;->a:Landroidx/camera/camera2/internal/o6;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/n6;->b:Landroidx/camera/core/w3;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/camera/camera2/internal/o6;->c(Landroidx/camera/camera2/internal/o6;Landroidx/camera/core/w3;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 8
    const-string p1, "setLinearZoom"

    .line 10
    return-object p1
.end method
