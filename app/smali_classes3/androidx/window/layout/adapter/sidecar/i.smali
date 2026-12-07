.class public final synthetic Landroidx/window/layout/adapter/sidecar/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/window/layout/adapter/sidecar/h$c;

.field public final synthetic b:Landroidx/window/layout/v;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/layout/adapter/sidecar/h$c;Landroidx/window/layout/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/layout/adapter/sidecar/i;->a:Landroidx/window/layout/adapter/sidecar/h$c;

    .line 6
    iput-object p2, p0, Landroidx/window/layout/adapter/sidecar/i;->b:Landroidx/window/layout/v;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/layout/adapter/sidecar/i;->a:Landroidx/window/layout/adapter/sidecar/h$c;

    .line 3
    iget-object v1, p0, Landroidx/window/layout/adapter/sidecar/i;->b:Landroidx/window/layout/v;

    .line 5
    invoke-static {v0, v1}, Landroidx/window/layout/adapter/sidecar/h$c;->a(Landroidx/window/layout/adapter/sidecar/h$c;Landroidx/window/layout/v;)V

    .line 8
    return-void
.end method
