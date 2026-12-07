.class public final synthetic Landroidx/compose/material3/y70;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/y70;->a:Landroidx/compose/runtime/e5;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/y70;->a:Landroidx/compose/runtime/e5;

    .line 3
    check-cast p1, Landroidx/compose/ui/text/input/y0;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/material3/t70;->k1(Landroidx/compose/runtime/e5;Landroidx/compose/ui/text/input/y0;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p1
.end method
