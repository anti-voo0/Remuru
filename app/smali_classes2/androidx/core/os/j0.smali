.class public final synthetic Landroidx/core/os/j0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/channels/j0;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/channels/j0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/os/j0;->a:Lkotlinx/coroutines/channels/j0;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/os/j0;->a:Lkotlinx/coroutines/channels/j0;

    .line 3
    check-cast p1, Landroid/os/ProfilingResult;

    .line 5
    invoke-static {v0, p1}, Landroidx/core/os/l0$a;->l(Lkotlinx/coroutines/channels/j0;Landroid/os/ProfilingResult;)V

    .line 8
    return-void
.end method
