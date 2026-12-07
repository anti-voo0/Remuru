.class public final synthetic Landroidx/camera/camera2/internal/j4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/r4;

.field public final synthetic b:Landroidx/concurrent/futures/d$a;

.field public final synthetic c:Landroidx/camera/core/x0;

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/r4;Landroidx/concurrent/futures/d$a;Landroidx/camera/core/x0;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/j4;->a:Landroidx/camera/camera2/internal/r4;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/j4;->b:Landroidx/concurrent/futures/d$a;

    .line 8
    iput-object p3, p0, Landroidx/camera/camera2/internal/j4;->c:Landroidx/camera/core/x0;

    .line 10
    iput-wide p4, p0, Landroidx/camera/camera2/internal/j4;->d:J

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/j4;->a:Landroidx/camera/camera2/internal/r4;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/j4;->b:Landroidx/concurrent/futures/d$a;

    .line 5
    iget-object v2, p0, Landroidx/camera/camera2/internal/j4;->c:Landroidx/camera/core/x0;

    .line 7
    iget-wide v3, p0, Landroidx/camera/camera2/internal/j4;->d:J

    .line 9
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/camera/camera2/internal/r4;->T(Landroidx/concurrent/futures/d$a;Landroidx/camera/core/x0;J)V

    .line 12
    return-void
.end method
