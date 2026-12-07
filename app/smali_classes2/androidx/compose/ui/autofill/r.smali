.class public final Landroidx/compose/ui/autofill/r;
.super Ljava/lang/Object;
.source "AutofillModifier.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/autofill/z;",
        "contentType",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/autofill/z;)Landroidx/compose/ui/g0;",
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
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/ui/autofill/z;)Landroidx/compose/ui/g0;
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/autofill/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/autofill/r$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/autofill/r$a;-><init>(Landroidx/compose/ui/autofill/z;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, v2, v0, p1, v1}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
