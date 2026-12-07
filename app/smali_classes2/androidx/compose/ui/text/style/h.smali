.class public final Landroidx/compose/ui/text/style/h;
.super Ljava/lang/Object;
.source "LineBreak.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\"\u001f\u0010\u0006\u001a\u00020\u0001*\u00020\u00008\u00c6\u0002X\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u0004\u0010\u0005\u001a\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/text/style/g;",
        "",
        "a",
        "(I)Z",
        "b",
        "(I)V",
        "isSpecified",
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
.method public static final a(I)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/g;->b:Landroidx/compose/ui/text/style/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/style/g;->d()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    move p0, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    xor-int/2addr p0, v1

    .line 17
    return p0
.end method

.method public static synthetic b(I)V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method
