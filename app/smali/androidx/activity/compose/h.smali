.class public final synthetic Landroidx/activity/compose/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/q;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/q;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/h;->a:Landroidx/activity/compose/q;

    .line 6
    iput-object p2, p0, Landroidx/activity/compose/h;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/h;->a:Landroidx/activity/compose/q;

    .line 3
    iget-object v1, p0, Landroidx/activity/compose/h;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/activity/compose/q;->m(Lkotlin/jvm/functions/Function0;)V

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0
.end method
