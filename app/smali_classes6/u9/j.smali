.class public final synthetic Lu9/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/graphics/j5;

.field public final synthetic b:J

.field public final synthetic c:Lu9/g;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/j5;JLu9/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu9/j;->a:Landroidx/compose/ui/graphics/j5;

    .line 6
    iput-wide p2, p0, Lu9/j;->b:J

    .line 8
    iput-object p4, p0, Lu9/j;->c:Lu9/g;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lu9/j;->a:Landroidx/compose/ui/graphics/j5;

    .line 3
    iget-wide v1, p0, Lu9/j;->b:J

    .line 5
    iget-object v3, p0, Lu9/j;->c:Lu9/g;

    .line 7
    move-object v4, p1

    .line 8
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 12
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result v5

    .line 16
    invoke-static/range {v0 .. v5}, Lu9/r;->j(Landroidx/compose/ui/graphics/j5;JLu9/g;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
