.class public final synthetic Landroidx/camera/camera2/internal/h1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/y;

.field public final synthetic b:Landroidx/camera/camera2/internal/l1$f;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/y;Landroidx/camera/camera2/internal/l1$f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/h1;->a:Landroidx/camera/camera2/internal/y;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/h1;->b:Landroidx/camera/camera2/internal/l1$f;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/h1;->a:Landroidx/camera/camera2/internal/y;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/h1;->b:Landroidx/camera/camera2/internal/l1$f;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/y;->j0(Landroidx/camera/camera2/internal/y$c;)V

    .line 8
    return-void
.end method
