.class public final synthetic Landroidx/compose/material/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/ui/layout/t2;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/k;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput p2, p0, Landroidx/compose/material/k;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/material/k;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    iput p4, p0, Landroidx/compose/material/k;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/k;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget v1, p0, Landroidx/compose/material/k;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/material/k;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    iget v3, p0, Landroidx/compose/material/k;->d:I

    .line 9
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/material/l$a;->f(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
