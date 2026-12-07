.class public final Landroidx/compose/foundation/text/input/internal/u6$b$a;
.super Ljava/lang/Object;
.source "TextFieldLayoutStateCache.kt"

# interfaces
.implements Landroidx/compose/runtime/r8;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/input/internal/u6$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/r8<",
        "Landroidx/compose/foundation/text/input/internal/u6$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "androidx/compose/foundation/text/input/internal/u6$b$a",
        "Landroidx/compose/runtime/r8;",
        "Landroidx/compose/foundation/text/input/internal/u6$b;",
        "a",
        "b",
        "",
        "d",
        "(Landroidx/compose/foundation/text/input/internal/u6$b;Landroidx/compose/foundation/text/input/internal/u6$b;)Z",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/text/input/internal/u6$b;

    .line 3
    check-cast p2, Landroidx/compose/foundation/text/input/internal/u6$b;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/u6$b$a;->d(Landroidx/compose/foundation/text/input/internal/u6$b;Landroidx/compose/foundation/text/input/internal/u6$b;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public d(Landroidx/compose/foundation/text/input/internal/u6$b;Landroidx/compose/foundation/text/input/internal/u6$b;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_1

    .line 5
    if-eqz p2, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->d()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->d()F

    .line 14
    move-result v3

    .line 15
    cmpg-float v2, v2, v3

    .line 17
    if-nez v2, :cond_0

    .line 19
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->f()F

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->f()F

    .line 26
    move-result v3

    .line 27
    cmpg-float v2, v2, v3

    .line 29
    if-nez v2, :cond_0

    .line 31
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->g()Landroidx/compose/ui/unit/x;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->g()Landroidx/compose/ui/unit/x;

    .line 38
    move-result-object v3

    .line 39
    if-ne v2, v3, :cond_0

    .line 41
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->e()Landroidx/compose/ui/text/font/y$b;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->e()Landroidx/compose/ui/text/font/y$b;

    .line 48
    move-result-object v3

    .line 49
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_0

    .line 55
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->b()J

    .line 58
    move-result-wide v2

    .line 59
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->b()J

    .line 62
    move-result-wide p1

    .line 63
    invoke-static {v2, v3, p1, p2}, Landroidx/compose/ui/unit/c;->g(JJ)Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_0

    .line 69
    return v1

    .line 70
    :cond_0
    return v0

    .line 71
    :cond_1
    if-nez p1, :cond_2

    .line 73
    move p1, v1

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    move p1, v0

    .line 76
    :goto_0
    if-nez p2, :cond_3

    .line 78
    move p2, v1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move p2, v0

    .line 81
    :goto_1
    xor-int/2addr p1, p2

    .line 82
    if-nez p1, :cond_4

    .line 84
    return v1

    .line 85
    :cond_4
    return v0
.end method
