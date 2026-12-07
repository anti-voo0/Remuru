.class public final synthetic Landroidx/activity/compose/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/q;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/q;ZLkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/k;->a:Landroidx/activity/compose/q;

    .line 6
    iput-boolean p2, p0, Landroidx/activity/compose/k;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/activity/compose/k;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/k;->a:Landroidx/activity/compose/q;

    .line 3
    iget-boolean v1, p0, Landroidx/activity/compose/k;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/activity/compose/k;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/activity/compose/n;->c(Landroidx/activity/compose/q;ZLkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
