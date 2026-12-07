.class public final synthetic Landroidx/compose/material/to;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/to;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material/to;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/to;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material/to;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p2

    .line 13
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/material/yo$a;->i(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
