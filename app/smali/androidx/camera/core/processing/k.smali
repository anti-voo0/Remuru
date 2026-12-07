.class public final synthetic Landroidx/camera/core/processing/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/camera/core/r3$i;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/s;

.field public final synthetic b:Landroidx/camera/core/r3;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/k;->a:Landroidx/camera/core/processing/s;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/processing/k;->b:Landroidx/camera/core/r3;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/camera/core/r3$h;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/k;->a:Landroidx/camera/core/processing/s;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/processing/k;->b:Landroidx/camera/core/r3;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/camera/core/processing/s;->i(Landroidx/camera/core/processing/s;Landroidx/camera/core/r3;Landroidx/camera/core/r3$h;)V

    .line 8
    return-void
.end method
