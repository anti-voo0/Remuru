.class public final synthetic Landroidx/compose/ui/platform/y5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/z5;

.field public final synthetic b:Landroidx/lifecycle/d0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/y5;->a:Landroidx/compose/ui/platform/z5;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/y5;->b:Landroidx/lifecycle/d0;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/y5;->a:Landroidx/compose/ui/platform/z5;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/y5;->b:Landroidx/lifecycle/d0;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/z5$a;->d(Landroidx/compose/ui/platform/z5;Landroidx/lifecycle/d0;)V

    .line 8
    return-void
.end method
