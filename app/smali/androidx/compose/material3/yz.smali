.class public final synthetic Landroidx/compose/material3/yz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/s00;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/s00;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/yz;->a:Landroidx/compose/material3/s00;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/yz;->a:Landroidx/compose/material3/s00;

    .line 3
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/material3/i00;->r(Landroidx/compose/material3/s00;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
