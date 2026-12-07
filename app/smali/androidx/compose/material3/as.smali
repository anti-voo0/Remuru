.class public final synthetic Landroidx/compose/material3/as;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/as;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/as;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material3/as;->c:J

    .line 10
    iput p6, p0, Landroidx/compose/material3/as;->d:I

    .line 12
    iput p7, p0, Landroidx/compose/material3/as;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/as;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/as;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material3/as;->c:J

    .line 7
    iget v5, p0, Landroidx/compose/material3/as;->d:I

    .line 9
    iget v6, p0, Landroidx/compose/material3/as;->e:I

    .line 11
    move-object v7, p1

    .line 12
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v8

    .line 20
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/ps;->A(Landroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
