.class public final synthetic Landroidx/compose/material3/r;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/foundation/m6;

.field public final synthetic f:Landroidx/compose/ui/window/w;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/m6;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/r;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/r;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/r;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/r;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/r;->e:Landroidx/compose/foundation/m6;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/r;->f:Landroidx/compose/ui/window/w;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/r;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput p9, p0, Landroidx/compose/material3/r;->h:I

    .line 20
    iput p10, p0, Landroidx/compose/material3/r;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/r;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/r;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/r;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/r;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/r;->e:Landroidx/compose/foundation/m6;

    .line 11
    iget-object v6, p0, Landroidx/compose/material3/r;->f:Landroidx/compose/ui/window/w;

    .line 13
    iget-object v7, p0, Landroidx/compose/material3/r;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget v8, p0, Landroidx/compose/material3/r;->h:I

    .line 17
    iget v9, p0, Landroidx/compose/material3/r;->i:I

    .line 19
    move-object v10, p1

    .line 20
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v11

    .line 28
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/s;->b(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/m6;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
