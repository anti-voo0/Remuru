.class public final synthetic Landroidx/camera/camera2/internal/p5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/t5;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/t5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/p5;->a:Landroidx/camera/camera2/internal/t5;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/p5;->a:Landroidx/camera/camera2/internal/t5;

    .line 3
    invoke-virtual {v0, v0}, Landroidx/camera/camera2/internal/t5;->B(Landroidx/camera/camera2/internal/n5;)V

    .line 6
    return-void
.end method
