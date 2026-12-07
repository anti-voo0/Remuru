.class final Landroidx/compose/foundation/text/contextmenu/internal/k1$b;
.super Ljava/lang/Object;
.source "DefaultTextContextMenuDropdownProvider.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/contextmenu/internal/k1;->q(Landroidx/compose/foundation/contextmenu/s;Landroid/content/Context;La0/i;)V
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
.field final synthetic a:Landroid/app/RemoteAction;


# direct methods
.method constructor <init>(Landroid/app/RemoteAction;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k1$b;->a:Landroid/app/RemoteAction;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(JLandroidx/compose/runtime/h0;I)V
    .locals 1
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x286f
        key = -0x4b2bf918
        startOffset = 0x2857
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p1, p4, 0x11

    .line 3
    const/16 p2, 0x10

    .line 5
    if-eq p1, p2, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    and-int/lit8 p2, p4, 0x1

    .line 12
    invoke-interface {p3, p1, p2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 24
    const/4 p1, -0x1

    .line 25
    const-string p2, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)"

    .line 27
    const v0, -0x4b2bf918

    .line 30
    invoke-static {v0, p4, p1, p2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object p1, Landroidx/compose/foundation/text/contextmenu/internal/k1;->a:Landroidx/compose/foundation/text/contextmenu/internal/k1;

    .line 35
    iget-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k1$b;->a:Landroid/app/RemoteAction;

    .line 37
    invoke-virtual {p2}, Landroid/app/RemoteAction;->getIcon()Landroid/graphics/drawable/Icon;

    .line 40
    move-result-object p2

    .line 41
    const/16 p4, 0x30

    .line 43
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/foundation/text/contextmenu/internal/k1;->p(Landroidx/compose/foundation/text/contextmenu/internal/k1;Landroid/graphics/drawable/Icon;Landroidx/compose/runtime/h0;I)V

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_2

    .line 52
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 55
    :cond_2
    return-void

    .line 56
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 59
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
    invoke-virtual {p0, v0, v1, p2, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k1$b;->d(JLandroidx/compose/runtime/h0;I)V

    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method
