.class public final synthetic Landroidx/camera/camera2/internal/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/impl/r;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/camera/core/impl/t;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/impl/r;ILandroidx/camera/core/impl/t;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/v;->a:Landroidx/camera/core/impl/r;

    .line 6
    iput p2, p0, Landroidx/camera/camera2/internal/v;->b:I

    .line 8
    iput-object p3, p0, Landroidx/camera/camera2/internal/v;->c:Landroidx/camera/core/impl/t;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/v;->a:Landroidx/camera/core/impl/r;

    .line 3
    iget v1, p0, Landroidx/camera/camera2/internal/v;->b:I

    .line 5
    iget-object v2, p0, Landroidx/camera/camera2/internal/v;->c:Landroidx/camera/core/impl/t;

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/r;->c(ILandroidx/camera/core/impl/t;)V

    .line 10
    return-void
.end method
