.class public final synthetic Landroidx/activity/compose/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/r;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/r;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/d0;->a:Landroidx/activity/compose/r;

    .line 6
    iput-boolean p2, p0, Landroidx/activity/compose/d0;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/d0;->a:Landroidx/activity/compose/r;

    .line 3
    iget-boolean v1, p0, Landroidx/activity/compose/d0;->b:Z

    .line 5
    check-cast p1, Landroidx/lifecycle/compose/a0;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/i0;->c(Landroidx/activity/compose/r;ZLandroidx/lifecycle/compose/a0;)Landroidx/lifecycle/compose/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
