.class public final synthetic Landroidx/compose/material3/r00;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/r00;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/r00;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/r00;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/r00;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 5
    check-cast p1, Ljava/util/List;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/s00$a;->a(Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;)Landroidx/compose/material3/s00;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
