.class public final Landroidx/compose/ui/text/d4;
.super Ljava/lang/Object;
.source "StringAnnotation.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a!\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0000*\n\u0012\u0006\u0008\u0001\u0012\u00020\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "",
        "a",
        "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;",
        "ui-text"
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
.method public static final a(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;
    .locals 4
    .param p0    # Landroidx/compose/ui/text/f$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;)",
            "Landroidx/compose/ui/text/f$e<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$e;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation"

    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    check-cast v1, Landroidx/compose/ui/text/c4;

    .line 14
    invoke-virtual {v1}, Landroidx/compose/ui/text/c4;->h()Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->i()I

    .line 21
    move-result v2

    .line 22
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->g()I

    .line 25
    move-result v3

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->j()Ljava/lang/String;

    .line 29
    move-result-object p0

    .line 30
    invoke-direct {v0, v1, v2, v3, p0}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 33
    return-object v0
.end method
