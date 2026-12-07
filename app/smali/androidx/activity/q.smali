.class public final synthetic Landroidx/activity/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/j0;


# instance fields
.field public final synthetic a:Landroidx/activity/j1;

.field public final synthetic b:Landroidx/activity/ComponentActivity;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/j1;Landroidx/activity/ComponentActivity;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/q;->a:Landroidx/activity/j1;

    .line 6
    iput-object p2, p0, Landroidx/activity/q;->b:Landroidx/activity/ComponentActivity;

    .line 8
    return-void
.end method


# virtual methods
.method public final k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/q;->a:Landroidx/activity/j1;

    .line 3
    iget-object v1, p0, Landroidx/activity/q;->b:Landroidx/activity/ComponentActivity;

    .line 5
    invoke-static {v0, v1, p1, p2}, Landroidx/activity/ComponentActivity;->g(Landroidx/activity/j1;Landroidx/activity/ComponentActivity;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 8
    return-void
.end method
