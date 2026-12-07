.class public final synthetic Landroidx/navigation/compose/n0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/navigation/t2;

.field public final synthetic b:Landroidx/navigation/g2;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/ui/e;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Lkotlin/jvm/functions/Function1;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/n0;->a:Landroidx/navigation/t2;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/n0;->b:Landroidx/navigation/g2;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/n0;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/navigation/compose/n0;->d:Landroidx/compose/ui/e;

    .line 12
    iput-object p5, p0, Landroidx/navigation/compose/n0;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/navigation/compose/n0;->f:Lkotlin/jvm/functions/Function1;

    .line 16
    iput-object p7, p0, Landroidx/navigation/compose/n0;->g:Lkotlin/jvm/functions/Function1;

    .line 18
    iput-object p8, p0, Landroidx/navigation/compose/n0;->h:Lkotlin/jvm/functions/Function1;

    .line 20
    iput p9, p0, Landroidx/navigation/compose/n0;->i:I

    .line 22
    iput p10, p0, Landroidx/navigation/compose/n0;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/n0;->a:Landroidx/navigation/t2;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/n0;->b:Landroidx/navigation/g2;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/n0;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/navigation/compose/n0;->d:Landroidx/compose/ui/e;

    .line 9
    iget-object v4, p0, Landroidx/navigation/compose/n0;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/navigation/compose/n0;->f:Lkotlin/jvm/functions/Function1;

    .line 13
    iget-object v6, p0, Landroidx/navigation/compose/n0;->g:Lkotlin/jvm/functions/Function1;

    .line 15
    iget-object v7, p0, Landroidx/navigation/compose/n0;->h:Lkotlin/jvm/functions/Function1;

    .line 17
    iget v8, p0, Landroidx/navigation/compose/n0;->i:I

    .line 19
    iget v9, p0, Landroidx/navigation/compose/n0;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/navigation/compose/e1;->l(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
