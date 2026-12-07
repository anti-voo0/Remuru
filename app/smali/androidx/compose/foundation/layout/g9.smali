.class public final synthetic Landroidx/compose/foundation/layout/g9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/foundation/layout/i;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/g9;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/j1;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/g9;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/foundation/layout/h9;->r(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/j1;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
