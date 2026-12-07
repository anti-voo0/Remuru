.class public final Landroidx/compose/ui/semantics/c0;
.super Ljava/lang/Object;
.source "SemanticsNode.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/z;",
        "",
        "a",
        "(Landroidx/compose/ui/semantics/z;)Z",
        "isAccessibilityIgnoredLink",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/semantics/z;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/semantics/z;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->B()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result p0

    .line 15
    return p0
.end method
