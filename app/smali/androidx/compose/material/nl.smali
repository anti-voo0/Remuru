.class public final synthetic Landroidx/compose/material/nl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Ljava/util/Set;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/material/y7;

.field public final synthetic d:Lkotlin/jvm/functions/Function3;

.field public final synthetic e:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/y7;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/nl;->a:Ljava/util/Set;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/nl;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/nl;->c:Landroidx/compose/material/y7;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/nl;->d:Lkotlin/jvm/functions/Function3;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/nl;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/nl;->a:Ljava/util/Set;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/nl;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/nl;->c:Landroidx/compose/material/y7;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/nl;->d:Lkotlin/jvm/functions/Function3;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/nl;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/foundation/layout/n0;

    .line 14
    move-object v6, p2

    .line 15
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 17
    check-cast p3, Ljava/lang/Integer;

    .line 19
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 22
    move-result v7

    .line 23
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/rl;->a(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/y7;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
