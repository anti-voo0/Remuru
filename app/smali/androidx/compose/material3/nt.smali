.class public final synthetic Landroidx/compose/material3/nt;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/qa;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Landroidx/compose/material3/qt$d;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Landroidx/compose/material3/qt$d;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/nt;->a:Landroidx/compose/foundation/layout/qa;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/nt;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/nt;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/nt;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput p5, p0, Landroidx/compose/material3/nt;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/nt;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/nt;->g:Landroidx/compose/material3/qt$d;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/nt;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/nt;->a:Landroidx/compose/foundation/layout/qa;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/nt;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/nt;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/nt;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget v4, p0, Landroidx/compose/material3/nt;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/nt;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/nt;->g:Landroidx/compose/material3/qt$d;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/nt;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/ui/layout/n3;

    .line 20
    move-object v9, p2

    .line 21
    check-cast v9, Landroidx/compose/ui/unit/c;

    .line 23
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/qt;->e(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Landroidx/compose/material3/qt$d;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
