.class public final synthetic Landroidx/activity/compose/c0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/activity/compose/r;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/r;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/c0;->a:Landroidx/activity/compose/r;

    .line 6
    iput-object p2, p0, Landroidx/activity/compose/c0;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/c0;->a:Landroidx/activity/compose/r;

    .line 3
    iget-object v1, p0, Landroidx/activity/compose/c0;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/activity/compose/r;->n(Lkotlin/jvm/functions/Function2;)V

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0
.end method
