.class public final synthetic Landroidx/camera/core/l3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/core/util/e;

.field public final synthetic b:Landroid/view/Surface;


# direct methods
.method public synthetic constructor <init>(Landroidx/core/util/e;Landroid/view/Surface;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/l3;->a:Landroidx/core/util/e;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/l3;->b:Landroid/view/Surface;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/l3;->a:Landroidx/core/util/e;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/l3;->b:Landroid/view/Surface;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/r3;->e(Landroidx/core/util/e;Landroid/view/Surface;)V

    .line 8
    return-void
.end method
