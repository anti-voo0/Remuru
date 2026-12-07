.class public final synthetic Landroidx/compose/material3/if;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/if;->a:Landroidx/compose/runtime/e5;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/if;->a:Landroidx/compose/runtime/e5;

    .line 3
    check-cast p1, Landroidx/compose/ui/unit/t;

    .line 5
    check-cast p2, Landroidx/compose/ui/unit/t;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/material3/kf;->e(Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
