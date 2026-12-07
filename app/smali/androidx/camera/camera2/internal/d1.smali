.class public final synthetic Landroidx/camera/camera2/internal/d1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/c1;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/e1$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/e1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/d1;->a:Landroidx/camera/camera2/internal/e1$a;

    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/d1;->a:Landroidx/camera/camera2/internal/e1$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/b1;->r(Ljava/lang/Object;)V

    .line 6
    return-void
.end method
