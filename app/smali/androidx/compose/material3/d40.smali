.class public final synthetic Landroidx/compose/material3/d40;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/d40;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/d40;->b:Ljava/util/List;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/d40;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/d40;->d:Lkotlin/jvm/internal/Ref$IntRef;

    .line 12
    iput p5, p0, Landroidx/compose/material3/d40;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/d40;->a:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/d40;->b:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/d40;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/d40;->d:Lkotlin/jvm/internal/Ref$IntRef;

    .line 9
    iget v4, p0, Landroidx/compose/material3/d40;->e:I

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/layout/t2$a;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/y30$k$b;->f(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
