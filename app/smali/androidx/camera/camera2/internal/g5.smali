.class public final synthetic Landroidx/camera/camera2/internal/g5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/i5;

.field public final synthetic b:Landroidx/camera/core/impl/DeferrableSurface;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/i5;Landroidx/camera/core/impl/DeferrableSurface;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/g5;->a:Landroidx/camera/camera2/internal/i5;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/g5;->b:Landroidx/camera/core/impl/DeferrableSurface;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/g5;->a:Landroidx/camera/camera2/internal/i5;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/g5;->b:Landroidx/camera/core/impl/DeferrableSurface;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/camera2/internal/i5;->l(Landroidx/camera/camera2/internal/i5;Landroidx/camera/core/impl/DeferrableSurface;)V

    .line 8
    return-void
.end method
