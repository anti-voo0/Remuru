.class public final synthetic Landroidx/compose/material3/kz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material3/s00;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material3/s00;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/kz;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/kz;->b:Landroidx/compose/material3/s00;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/kz;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/kz;->b:Landroidx/compose/material3/s00;

    .line 5
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/i00;->b(ZLandroidx/compose/material3/s00;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
