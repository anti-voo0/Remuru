.class public final synthetic Landroidx/camera/core/processing/concurrent/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/concurrent/n;

.field public final synthetic b:Landroidx/camera/core/m0;

.field public final synthetic c:Ljava/util/Map;

.field public final synthetic d:Landroidx/concurrent/futures/d$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/concurrent/h;->a:Landroidx/camera/core/processing/concurrent/n;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/processing/concurrent/h;->b:Landroidx/camera/core/m0;

    .line 8
    iput-object p3, p0, Landroidx/camera/core/processing/concurrent/h;->c:Ljava/util/Map;

    .line 10
    iput-object p4, p0, Landroidx/camera/core/processing/concurrent/h;->d:Landroidx/concurrent/futures/d$a;

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/h;->a:Landroidx/camera/core/processing/concurrent/n;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/processing/concurrent/h;->b:Landroidx/camera/core/m0;

    .line 5
    iget-object v2, p0, Landroidx/camera/core/processing/concurrent/h;->c:Ljava/util/Map;

    .line 7
    iget-object v3, p0, Landroidx/camera/core/processing/concurrent/h;->d:Landroidx/concurrent/futures/d$a;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/camera/core/processing/concurrent/n;->k(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/m0;Ljava/util/Map;Landroidx/concurrent/futures/d$a;)V

    .line 12
    return-void
.end method
