.class public final synthetic Landroidx/compose/foundation/contextmenu/b0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/foundation/contextmenu/j;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/contextmenu/b0;->a:Ljava/lang/String;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/contextmenu/b0;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/contextmenu/b0;->c:Landroidx/compose/foundation/contextmenu/j;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/contextmenu/b0;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/contextmenu/b0;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/contextmenu/b0;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput p7, p0, Landroidx/compose/foundation/contextmenu/b0;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/foundation/contextmenu/b0;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/contextmenu/b0;->a:Ljava/lang/String;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/contextmenu/b0;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/contextmenu/b0;->c:Landroidx/compose/foundation/contextmenu/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/contextmenu/b0;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/contextmenu/b0;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/contextmenu/b0;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget v6, p0, Landroidx/compose/foundation/contextmenu/b0;->g:I

    .line 15
    iget v7, p0, Landroidx/compose/foundation/contextmenu/b0;->h:I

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
    invoke-static/range {v0 .. v9}, Landroidx/compose/foundation/contextmenu/f0;->h(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
