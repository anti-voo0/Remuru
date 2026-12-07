.class public final synthetic Landroidx/camera/core/processing/concurrent/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/concurrent/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/concurrent/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/concurrent/e;->a:Landroidx/camera/core/processing/concurrent/n;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/concurrent/e;->a:Landroidx/camera/core/processing/concurrent/n;

    .line 3
    invoke-static {v0}, Landroidx/camera/core/processing/concurrent/n;->g(Landroidx/camera/core/processing/concurrent/n;)V

    .line 6
    return-void
.end method
