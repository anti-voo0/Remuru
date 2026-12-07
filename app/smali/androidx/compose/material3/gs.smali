.class public final synthetic Landroidx/compose/material3/gs;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JJIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/gs;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/gs;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/gs;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/gs;->d:J

    .line 12
    iput p7, p0, Landroidx/compose/material3/gs;->e:I

    .line 14
    iput p8, p0, Landroidx/compose/material3/gs;->f:I

    .line 16
    iput p9, p0, Landroidx/compose/material3/gs;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/gs;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/gs;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/gs;->c:J

    .line 7
    iget-wide v4, p0, Landroidx/compose/material3/gs;->d:J

    .line 9
    iget v6, p0, Landroidx/compose/material3/gs;->e:I

    .line 11
    iget v7, p0, Landroidx/compose/material3/gs;->f:I

    .line 13
    iget v8, p0, Landroidx/compose/material3/gs;->g:I

    .line 15
    move-object v9, p1

    .line 16
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v10

    .line 24
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ps;->B(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
