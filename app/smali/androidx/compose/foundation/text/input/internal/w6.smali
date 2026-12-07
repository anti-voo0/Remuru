.class public final Landroidx/compose/foundation/text/input/internal/w6;
.super Ljava/lang/Object;
.source "TextFieldLayoutStateCache.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "La1/d;",
        "locale",
        "Landroidx/compose/ui/text/style/o;",
        "a",
        "(La1/d;)I",
        "foundation"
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
.method public static final a(La1/d;)I
    .locals 2
    .param p0    # La1/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/foundation/text/input/internal/i1;->a:Landroidx/compose/foundation/text/input/internal/i1;

    .line 9
    invoke-virtual {v0, p0}, Landroidx/compose/foundation/text/input/internal/i1;->a(La1/d;)B

    .line 12
    move-result p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Landroidx/compose/foundation/text/input/internal/g1;->a:Landroidx/compose/foundation/text/input/internal/g1;

    .line 16
    invoke-virtual {v0, p0}, Landroidx/compose/foundation/text/input/internal/g1;->a(La1/d;)B

    .line 19
    move-result p0

    .line 20
    :goto_0
    const/4 v0, 0x1

    .line 21
    if-eq p0, v0, :cond_2

    .line 23
    const/4 v0, 0x2

    .line 24
    if-ne p0, v0, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    sget-object p0, Landroidx/compose/ui/text/style/o;->b:Landroidx/compose/ui/text/style/o$a;

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/text/style/o;->d()I

    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_2
    :goto_1
    sget-object p0, Landroidx/compose/ui/text/style/o;->b:Landroidx/compose/ui/text/style/o$a;

    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/ui/text/style/o;->e()I

    .line 45
    move-result p0

    .line 46
    return p0
.end method
