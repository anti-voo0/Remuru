.class public final synthetic Landroidx/compose/material3/h2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Lkotlin/jvm/functions/Function3;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/h2;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/h2;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material3/h2;->c:J

    .line 10
    iput-object p6, p0, Landroidx/compose/material3/h2;->d:Lkotlin/jvm/functions/Function3;

    .line 12
    iput p7, p0, Landroidx/compose/material3/h2;->e:I

    .line 14
    iput p8, p0, Landroidx/compose/material3/h2;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/h2;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/h2;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material3/h2;->c:J

    .line 7
    iget-object v5, p0, Landroidx/compose/material3/h2;->d:Lkotlin/jvm/functions/Function3;

    .line 9
    iget v6, p0, Landroidx/compose/material3/h2;->e:I

    .line 11
    iget v7, p0, Landroidx/compose/material3/h2;->f:I

    .line 13
    move-object v8, p1

    .line 14
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v9

    .line 22
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/k2;->a(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
