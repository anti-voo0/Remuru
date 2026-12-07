.class public final synthetic Landroidx/window/area/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# instance fields
.field public final synthetic a:Landroidx/window/area/n;

.field public final synthetic b:Lkotlinx/coroutines/channels/j0;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/area/s;->a:Landroidx/window/area/n;

    .line 6
    iput-object p2, p0, Landroidx/window/area/s;->b:Lkotlinx/coroutines/channels/j0;

    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/s;->a:Landroidx/window/area/n;

    .line 3
    iget-object v1, p0, Landroidx/window/area/s;->b:Lkotlinx/coroutines/channels/j0;

    .line 5
    check-cast p1, Landroidx/window/extensions/area/ExtensionWindowAreaStatus;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/window/area/n$d;->j(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;Landroidx/window/extensions/area/ExtensionWindowAreaStatus;)V

    .line 10
    return-void
.end method
