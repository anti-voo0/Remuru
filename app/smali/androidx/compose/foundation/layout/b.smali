.class public final synthetic Landroidx/compose/foundation/layout/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/a;

.field public final synthetic b:F

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Landroidx/compose/ui/layout/t2;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/a;FIIILandroidx/compose/ui/layout/t2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/ui/layout/a;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/b;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/b;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/b;->d:I

    .line 12
    iput p5, p0, Landroidx/compose/foundation/layout/b;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/layout/b;->f:Landroidx/compose/ui/layout/t2;

    .line 16
    iput p7, p0, Landroidx/compose/foundation/layout/b;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/ui/layout/a;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/b;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/b;->c:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/b;->d:I

    .line 9
    iget v4, p0, Landroidx/compose/foundation/layout/b;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/layout/b;->f:Landroidx/compose/ui/layout/t2;

    .line 13
    iget v6, p0, Landroidx/compose/foundation/layout/b;->g:I

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/ui/layout/t2$a;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/layout/c;->a(Landroidx/compose/ui/layout/a;FIIILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
