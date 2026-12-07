.class public final synthetic Landroidx/navigationevent/compose/u;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/navigationevent/compose/d0;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Lkotlin/jvm/functions/Function0;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/d0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/u;->a:Landroidx/navigationevent/compose/d0;

    .line 6
    iput-boolean p2, p0, Landroidx/navigationevent/compose/u;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/navigationevent/compose/u;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/navigationevent/compose/u;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    iput p5, p0, Landroidx/navigationevent/compose/u;->e:I

    .line 14
    iput p6, p0, Landroidx/navigationevent/compose/u;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/u;->a:Landroidx/navigationevent/compose/d0;

    .line 3
    iget-boolean v1, p0, Landroidx/navigationevent/compose/u;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/navigationevent/compose/u;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/navigationevent/compose/u;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget v4, p0, Landroidx/navigationevent/compose/u;->e:I

    .line 11
    iget v5, p0, Landroidx/navigationevent/compose/u;->f:I

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v7

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/navigationevent/compose/b0;->c(Landroidx/navigationevent/compose/d0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
