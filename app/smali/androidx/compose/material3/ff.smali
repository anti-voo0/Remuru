.class public final synthetic Landroidx/compose/material3/ff;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/kf;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Landroidx/compose/foundation/m6;

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/kf;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ff;->a:Landroidx/compose/material3/kf;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/ff;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ff;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/ff;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ff;->e:Landroidx/compose/foundation/m6;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/ff;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput p7, p0, Landroidx/compose/material3/ff;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/material3/ff;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ff;->a:Landroidx/compose/material3/kf;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/ff;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ff;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ff;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ff;->e:Landroidx/compose/foundation/m6;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ff;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget v6, p0, Landroidx/compose/material3/ff;->g:I

    .line 15
    iget v7, p0, Landroidx/compose/material3/ff;->h:I

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v9

    .line 26
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/kf;->a(Landroidx/compose/material3/kf;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
