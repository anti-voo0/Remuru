.class public final synthetic Landroidx/compose/material3/internal/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/o0;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/e;->a:Landroidx/lifecycle/o0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/e;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/e;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput p4, p0, Landroidx/compose/material3/internal/e;->d:I

    .line 12
    iput p5, p0, Landroidx/compose/material3/internal/e;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/e;->a:Landroidx/lifecycle/o0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/e;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/e;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget v3, p0, Landroidx/compose/material3/internal/e;->d:I

    .line 9
    iget v4, p0, Landroidx/compose/material3/internal/e;->e:I

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/internal/h;->a(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
