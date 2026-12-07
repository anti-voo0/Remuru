.class public final synthetic Landroidx/core/location/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/core/location/j$j;

.field public final synthetic b:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Landroidx/core/location/j$j;Ljava/util/concurrent/Executor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/location/q;->a:Landroidx/core/location/j$j;

    .line 6
    iput-object p2, p0, Landroidx/core/location/q;->b:Ljava/util/concurrent/Executor;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/location/q;->a:Landroidx/core/location/j$j;

    .line 3
    iget-object v1, p0, Landroidx/core/location/q;->b:Ljava/util/concurrent/Executor;

    .line 5
    invoke-static {v0, v1}, Landroidx/core/location/j$j;->a(Landroidx/core/location/j$j;Ljava/util/concurrent/Executor;)V

    .line 8
    return-void
.end method
