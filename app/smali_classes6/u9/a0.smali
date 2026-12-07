.class public final synthetic Lu9/a0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lu9/s;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Ljava/lang/Boolean;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lu9/s;Landroidx/compose/ui/g0;Ljava/lang/Boolean;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu9/a0;->a:Lu9/s;

    .line 6
    iput-object p2, p0, Lu9/a0;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Lu9/a0;->c:Ljava/lang/Boolean;

    .line 10
    iput-boolean p4, p0, Lu9/a0;->d:Z

    .line 12
    iput-object p5, p0, Lu9/a0;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-object p6, p0, Lu9/a0;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput p7, p0, Lu9/a0;->g:I

    .line 18
    iput p8, p0, Lu9/a0;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lu9/a0;->a:Lu9/s;

    .line 3
    iget-object v1, p0, Lu9/a0;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Lu9/a0;->c:Ljava/lang/Boolean;

    .line 7
    iget-boolean v3, p0, Lu9/a0;->d:Z

    .line 9
    iget-object v4, p0, Lu9/a0;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-object v5, p0, Lu9/a0;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget v6, p0, Lu9/a0;->g:I

    .line 15
    iget v7, p0, Lu9/a0;->h:I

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
    invoke-static/range {v0 .. v9}, Lu9/b0;->f(Lu9/s;Landroidx/compose/ui/g0;Ljava/lang/Boolean;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
