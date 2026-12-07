.class public final synthetic Landroidx/activity/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/activity/ComponentActivity;

.field public final synthetic b:Landroidx/activity/j1;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/ComponentActivity;Landroidx/activity/j1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/p;->a:Landroidx/activity/ComponentActivity;

    .line 6
    iput-object p2, p0, Landroidx/activity/p;->b:Landroidx/activity/j1;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/p;->a:Landroidx/activity/ComponentActivity;

    .line 3
    iget-object v1, p0, Landroidx/activity/p;->b:Landroidx/activity/j1;

    .line 5
    invoke-static {v0, v1}, Landroidx/activity/ComponentActivity;->c(Landroidx/activity/ComponentActivity;Landroidx/activity/j1;)V

    .line 8
    return-void
.end method
