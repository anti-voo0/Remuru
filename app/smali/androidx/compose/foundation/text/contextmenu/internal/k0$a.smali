.class final Landroidx/compose/foundation/text/contextmenu/internal/k0$a;
.super Ljava/lang/Object;
.source "DefaultTextContextMenuDropdownProvider.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/contextmenu/internal/k0;->m(La0/h;La0/d;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/graphics/h2;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:La0/b;


# direct methods
.method constructor <init>(La0/b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k0$a;->a:La0/b;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(JLandroidx/compose/runtime/h0;I)V
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x190e
        key = -0x731428a5
        startOffset = 0x18dc
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p3, p1, p2}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p4, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p4, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    if-eq v0, v1, :cond_2

    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    :goto_1
    and-int/lit8 v1, p4, 0x1

    .line 26
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_5

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 38
    const/4 v0, -0x1

    .line 39
    const-string v1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:150)"

    .line 41
    const v2, -0x731428a5

    .line 44
    invoke-static {v2, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 47
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k0$a;->a:La0/b;

    .line 49
    check-cast v0, La0/e;

    .line 51
    invoke-virtual {v0}, La0/e;->c()I

    .line 54
    move-result v0

    .line 55
    shl-int/lit8 p4, p4, 0x3

    .line 57
    and-int/lit8 p4, p4, 0x70

    .line 59
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/contextmenu/internal/k0;->E(IJLandroidx/compose/runtime/h0;I)V

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 68
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 71
    :cond_4
    return-void

    .line 72
    :cond_5
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 75
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/h2;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 6
    move-result-wide v0

    .line 7
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p3, Ljava/lang/Number;

    .line 11
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0, v0, v1, p2, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k0$a;->d(JLandroidx/compose/runtime/h0;I)V

    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method
