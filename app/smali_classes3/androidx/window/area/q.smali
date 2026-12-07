.class public final synthetic Landroidx/window/area/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/window/area/n$c;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/area/n$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/area/q;->a:Landroidx/window/area/n$c;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/q;->a:Landroidx/window/area/n$c;

    .line 3
    invoke-static {v0}, Landroidx/window/area/n$c;->b(Landroidx/window/area/n$c;)V

    .line 6
    return-void
.end method
