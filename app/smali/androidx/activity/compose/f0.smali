.class public final synthetic Landroidx/activity/compose/f0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/r;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/r;ZLkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/f0;->a:Landroidx/activity/compose/r;

    .line 6
    iput-boolean p2, p0, Landroidx/activity/compose/f0;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/activity/compose/f0;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/f0;->a:Landroidx/activity/compose/r;

    .line 3
    iget-boolean v1, p0, Landroidx/activity/compose/f0;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/activity/compose/f0;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/activity/compose/i0;->e(Landroidx/activity/compose/r;ZLkotlin/jvm/functions/Function2;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
