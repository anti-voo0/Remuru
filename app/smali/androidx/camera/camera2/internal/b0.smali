.class public final synthetic Landroidx/camera/camera2/internal/b0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/x0;

.field public final synthetic b:Landroidx/concurrent/futures/d$a;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/x0;Landroidx/concurrent/futures/d$a;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/b0;->a:Landroidx/camera/camera2/internal/x0;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/b0;->b:Landroidx/concurrent/futures/d$a;

    .line 8
    iput-object p3, p0, Landroidx/camera/camera2/internal/b0;->c:Ljava/lang/String;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/b0;->a:Landroidx/camera/camera2/internal/x0;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/b0;->b:Landroidx/concurrent/futures/d$a;

    .line 5
    iget-object v2, p0, Landroidx/camera/camera2/internal/b0;->c:Ljava/lang/String;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/x0;->N(Landroidx/camera/camera2/internal/x0;Landroidx/concurrent/futures/d$a;Ljava/lang/String;)V

    .line 10
    return-void
.end method
