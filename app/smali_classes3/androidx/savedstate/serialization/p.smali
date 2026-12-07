.class public final synthetic Landroidx/savedstate/serialization/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/savedstate/j$b;


# instance fields
.field public final synthetic a:Landroidx/savedstate/serialization/q;


# direct methods
.method public synthetic constructor <init>(Landroidx/savedstate/serialization/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/savedstate/serialization/p;->a:Landroidx/savedstate/serialization/q;

    .line 6
    return-void
.end method


# virtual methods
.method public final saveState()Landroid/os/Bundle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/p;->a:Landroidx/savedstate/serialization/q;

    .line 3
    invoke-static {v0}, Landroidx/savedstate/serialization/q;->c(Landroidx/savedstate/serialization/q;)Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
