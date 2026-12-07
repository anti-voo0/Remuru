.class public interface abstract Landroidx/compose/ui/text/style/t;
.super Ljava/lang/Object;
.source "TextForegroundStyle.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/style/t$a;,
        Landroidx/compose/ui/text/style/t$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0005\u0008`\u0018\u0000 \u00142\u00020\u0001:\u0002\u0006\u0014J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\u0006\u001a\u00020\u00002\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00088&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0015\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/text/style/t;",
        "",
        "other",
        "c",
        "(Landroidx/compose/ui/text/style/t;)Landroidx/compose/ui/text/style/t;",
        "Lkotlin/Function0;",
        "b",
        "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/text/style/t;",
        "Landroidx/compose/ui/graphics/h2;",
        "l",
        "()J",
        "color",
        "Landroidx/compose/ui/graphics/x1;",
        "u0",
        "()Landroidx/compose/ui/graphics/x1;",
        "brush",
        "",
        "getAlpha",
        "()F",
        "alpha",
        "a",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/text/style/t$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/t$a;->a:Landroidx/compose/ui/text/style/t$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/text/style/t;->a:Landroidx/compose/ui/text/style/t$a;

    .line 5
    return-void
.end method

.method private static a(Landroidx/compose/ui/text/style/t;)F
    .locals 0

    .prologue
    .line 1
    check-cast p0, Landroidx/compose/ui/text/style/c;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/style/c;->getAlpha()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static d(Landroidx/compose/ui/text/style/t;)F
    .locals 0

    .prologue
    .line 1
    check-cast p0, Landroidx/compose/ui/text/style/c;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/style/c;->getAlpha()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static e(Landroidx/compose/ui/text/style/t;)Landroidx/compose/ui/text/style/t;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static f(Landroidx/compose/ui/text/style/t;)Landroidx/compose/ui/text/style/t;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method


# virtual methods
.method public b(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/text/style/t;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/text/style/t;",
            ">;)",
            "Landroidx/compose/ui/text/style/t;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/t$b;->b:Landroidx/compose/ui/text/style/t$b;

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/compose/ui/text/style/t;

    .line 16
    return-object p1
.end method

.method public c(Landroidx/compose/ui/text/style/t;)Landroidx/compose/ui/text/style/t;
    .locals 3
    .param p1    # Landroidx/compose/ui/text/style/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/text/style/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    instance-of v1, p0, Landroidx/compose/ui/text/style/c;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v0, Landroidx/compose/ui/text/style/c;

    .line 11
    check-cast p1, Landroidx/compose/ui/text/style/c;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/text/style/c;->k()Landroidx/compose/ui/graphics/f5;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/text/style/c;->getAlpha()F

    .line 20
    move-result p1

    .line 21
    new-instance v2, Landroidx/compose/ui/text/style/r;

    .line 23
    invoke-direct {v2, p0}, Landroidx/compose/ui/text/style/r;-><init>(Landroidx/compose/ui/text/style/t;)V

    .line 26
    invoke-static {p1, v2}, Landroidx/compose/ui/text/style/q;->a(FLkotlin/jvm/functions/Function0;)F

    .line 29
    move-result p1

    .line 30
    invoke-direct {v0, v1, p1}, Landroidx/compose/ui/text/style/c;-><init>(Landroidx/compose/ui/graphics/f5;F)V

    .line 33
    return-object v0

    .line 34
    :cond_0
    if-eqz v0, :cond_1

    .line 36
    instance-of v1, p0, Landroidx/compose/ui/text/style/c;

    .line 38
    if-nez v1, :cond_1

    .line 40
    return-object p1

    .line 41
    :cond_1
    if-nez v0, :cond_2

    .line 43
    instance-of v0, p0, Landroidx/compose/ui/text/style/c;

    .line 45
    if-eqz v0, :cond_2

    .line 47
    return-object p0

    .line 48
    :cond_2
    new-instance v0, Landroidx/compose/ui/text/style/s;

    .line 50
    invoke-direct {v0, p0}, Landroidx/compose/ui/text/style/s;-><init>(Landroidx/compose/ui/text/style/t;)V

    .line 53
    invoke-interface {p1, v0}, Landroidx/compose/ui/text/style/t;->b(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/text/style/t;

    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method

.method public abstract getAlpha()F
.end method

.method public abstract l()J
.end method

.method public abstract u0()Landroidx/compose/ui/graphics/x1;
    .annotation build Lqd/m;
    .end annotation
.end method
