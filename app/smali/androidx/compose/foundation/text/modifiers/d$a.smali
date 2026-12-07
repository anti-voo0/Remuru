.class public final Landroidx/compose/foundation/text/modifiers/d$a;
.super Ljava/lang/Object;
.source "MinLinesConstrainer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/modifiers/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/d$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/text/modifiers/d;",
        "minMaxUtil",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/text/v4;",
        "paramStyle",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "a",
        "(Landroidx/compose/foundation/text/modifiers/d;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/foundation/text/modifiers/d;",
        "last",
        "Landroidx/compose/foundation/text/modifiers/d;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/text/modifiers/d;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/foundation/text/modifiers/d;
    .locals 2
    .param p1    # Landroidx/compose/foundation/text/modifiers/d;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->g()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v0

    .line 7
    if-ne p2, v0, :cond_0

    .line 9
    invoke-static {p3, p2}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->f()Landroidx/compose/ui/text/v4;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/v4;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-interface {p4}, Landroidx/compose/ui/unit/e;->a()F

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->d()Landroidx/compose/ui/unit/e;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Landroidx/compose/ui/unit/e;->a()F

    .line 34
    move-result v1

    .line 35
    cmpg-float v0, v0, v1

    .line 37
    if-nez v0, :cond_0

    .line 39
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->e()Landroidx/compose/ui/text/font/y$b;

    .line 42
    move-result-object v0

    .line 43
    if-ne p5, v0, :cond_0

    .line 45
    return-object p1

    .line 46
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/d;->a()Landroidx/compose/foundation/text/modifiers/d;

    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_1

    .line 52
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->g()Landroidx/compose/ui/unit/x;

    .line 55
    move-result-object v0

    .line 56
    if-ne p2, v0, :cond_1

    .line 58
    invoke-static {p3, p2}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->f()Landroidx/compose/ui/text/v4;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/v4;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_1

    .line 72
    invoke-interface {p4}, Landroidx/compose/ui/unit/e;->a()F

    .line 75
    move-result v0

    .line 76
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->d()Landroidx/compose/ui/unit/e;

    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v1}, Landroidx/compose/ui/unit/e;->a()F

    .line 83
    move-result v1

    .line 84
    cmpg-float v0, v0, v1

    .line 86
    if-nez v0, :cond_1

    .line 88
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/d;->e()Landroidx/compose/ui/text/font/y$b;

    .line 91
    move-result-object v0

    .line 92
    if-ne p5, v0, :cond_1

    .line 94
    return-object p1

    .line 95
    :cond_1
    new-instance p1, Landroidx/compose/foundation/text/modifiers/d;

    .line 97
    invoke-static {p3, p2}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 100
    move-result-object p3

    .line 101
    invoke-interface {p4}, Landroidx/compose/ui/unit/e;->a()F

    .line 104
    move-result v0

    .line 105
    invoke-interface {p4}, Landroidx/compose/ui/unit/o;->s0()F

    .line 108
    move-result p4

    .line 109
    invoke-static {v0, p4}, Landroidx/compose/ui/unit/g;->a(FF)Landroidx/compose/ui/unit/e;

    .line 112
    move-result-object p4

    .line 113
    invoke-direct {p1, p2, p3, p4, p5}, Landroidx/compose/foundation/text/modifiers/d;-><init>(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 116
    invoke-static {p1}, Landroidx/compose/foundation/text/modifiers/d;->b(Landroidx/compose/foundation/text/modifiers/d;)V

    .line 119
    return-object p1
.end method
