.class public final synthetic Landroidx/window/area/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/window/area/x;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/area/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/area/m;->a:Landroidx/window/area/x;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/m;->a:Landroidx/window/area/x;

    .line 3
    invoke-static {v0}, Landroidx/window/area/n;->l(Landroidx/window/area/x;)V

    .line 6
    return-void
.end method
