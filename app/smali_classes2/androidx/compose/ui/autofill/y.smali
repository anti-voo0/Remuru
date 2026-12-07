.class public final Landroidx/compose/ui/autofill/y;
.super Ljava/lang/Object;
.source "ContentDataType.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0015\u0010\u0001\u001a\u00020\u0000*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "",
        "dataType",
        "Landroidx/compose/ui/autofill/x;",
        "a",
        "(I)Landroidx/compose/ui/autofill/x;",
        "b",
        "(Landroidx/compose/ui/autofill/x;)I",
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
.method public static final a(I)Landroidx/compose/ui/autofill/x;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/autofill/g;->a(I)Landroidx/compose/ui/autofill/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/autofill/x;)I
    .locals 1
    .param p0    # Landroidx/compose/ui/autofill/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentDataType"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p0, Landroidx/compose/ui/autofill/g;

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/g;->h()I

    .line 11
    move-result p0

    .line 12
    return p0
.end method
