.class public final synthetic Landroidx/activity/compose/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/internal/b;

.field public final synthetic b:Landroidx/activity/compose/q;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/j;->a:Landroidx/activity/compose/internal/b;

    .line 6
    iput-object p2, p0, Landroidx/activity/compose/j;->b:Landroidx/activity/compose/q;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/j;->a:Landroidx/activity/compose/internal/b;

    .line 3
    iget-object v1, p0, Landroidx/activity/compose/j;->b:Landroidx/activity/compose/q;

    .line 5
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/n;->b(Landroidx/activity/compose/internal/b;Landroidx/activity/compose/q;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
