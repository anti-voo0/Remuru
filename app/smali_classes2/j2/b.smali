.class public final synthetic Lj2/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/savedstate/j$b;


# instance fields
.field public final synthetic a:Lj2/c;


# direct methods
.method public synthetic constructor <init>(Lj2/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lj2/b;->a:Lj2/c;

    .line 6
    return-void
.end method


# virtual methods
.method public final saveState()Landroid/os/Bundle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lj2/b;->a:Lj2/c;

    .line 3
    invoke-static {v0}, Lj2/c;->a(Lj2/c;)Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
