.class public final synthetic Landroidx/compose/runtime/n2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Le0/e;

.field public final synthetic b:Landroidx/compose/runtime/composer/gapbuffer/q;


# direct methods
.method public synthetic constructor <init>(Le0/e;Landroidx/compose/runtime/composer/gapbuffer/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/n2;->a:Le0/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/n2;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/n2;->a:Le0/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/n2;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p1

    .line 11
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/runtime/p2;->b(Le0/e;Landroidx/compose/runtime/composer/gapbuffer/q;ILjava/lang/Object;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
