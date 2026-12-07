.class public final synthetic Landroidx/compose/material3/internal/a4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/ui/text/v4;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material3/internal/a4;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material3/internal/a4;->b:Landroidx/compose/ui/text/v4;

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/internal/a4;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput p5, p0, Landroidx/compose/material3/internal/a4;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/internal/a4;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/internal/a4;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iget-object v3, p0, Landroidx/compose/material3/internal/a4;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget v4, p0, Landroidx/compose/material3/internal/a4;->d:I

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v6

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/internal/b4;->e(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
