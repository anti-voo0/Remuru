.class public final synthetic Landroidx/compose/material3/dq;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/dq;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/dq;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/dq;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/dq;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/gq;->b(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
