.class public final synthetic Lu9/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lu9/s;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lu9/s;ZLkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu9/z;->a:Lu9/s;

    .line 6
    iput-boolean p2, p0, Lu9/z;->b:Z

    .line 8
    iput-object p3, p0, Lu9/z;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lu9/z;->a:Lu9/s;

    .line 3
    iget-boolean v1, p0, Lu9/z;->b:Z

    .line 5
    iget-object v2, p0, Lu9/z;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, v1, v2, p1, p2}, Lu9/b0;->a(Lu9/s;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
