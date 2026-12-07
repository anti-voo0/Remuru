.class public final synthetic Landroidx/camera/camera2/internal/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/impl/z2$d;

.field public final synthetic b:Landroidx/camera/core/impl/z2;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/impl/z2$d;Landroidx/camera/core/impl/z2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/d0;->a:Landroidx/camera/core/impl/z2$d;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/d0;->b:Landroidx/camera/core/impl/z2;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/d0;->a:Landroidx/camera/core/impl/z2$d;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/d0;->b:Landroidx/camera/core/impl/z2;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/camera2/internal/x0;->C(Landroidx/camera/core/impl/z2$d;Landroidx/camera/core/impl/z2;)V

    .line 8
    return-void
.end method
