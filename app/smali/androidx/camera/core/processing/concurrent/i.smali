.class public final synthetic Landroidx/camera/core/processing/concurrent/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/concurrent/n;

.field public final synthetic b:Landroidx/camera/core/g3;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/g3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/concurrent/i;->a:Landroidx/camera/core/processing/concurrent/n;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/processing/concurrent/i;->b:Landroidx/camera/core/g3;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/i;->a:Landroidx/camera/core/processing/concurrent/n;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/processing/concurrent/i;->b:Landroidx/camera/core/g3;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/processing/concurrent/n;->i(Landroidx/camera/core/processing/concurrent/n;Landroidx/camera/core/g3;)V

    .line 8
    return-void
.end method
