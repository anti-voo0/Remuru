.class public final Landroidx/compose/ui/graphics/colorspace/l$a;
.super Ljava/lang/Object;
.source "Connector.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/graphics/colorspace/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/colorspace/l$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/colorspace/c;",
        "source",
        "destination",
        "Landroidx/compose/ui/graphics/colorspace/r;",
        "intent",
        "",
        "b",
        "(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)[F",
        "Landroidx/compose/ui/graphics/colorspace/l;",
        "c",
        "(Landroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/ui/graphics/colorspace/l;",
        "ui-graphics"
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

.method public static final synthetic a(Landroidx/compose/ui/graphics/colorspace/l$a;Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)[F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/graphics/colorspace/l$a;->b(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)[F

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final b(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;I)[F
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    sget-object v3, Landroidx/compose/ui/graphics/colorspace/r;->b:Landroidx/compose/ui/graphics/colorspace/r$a;

    .line 6
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/r;->a()I

    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x0

    .line 14
    if-ne p3, v3, :cond_6

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 19
    move-result-wide v5

    .line 20
    sget-object p3, Landroidx/compose/ui/graphics/colorspace/b;->b:Landroidx/compose/ui/graphics/colorspace/b$a;

    .line 22
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/b;->c()J

    .line 28
    move-result-wide v7

    .line 29
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/graphics/colorspace/b;->h(JJ)Z

    .line 32
    move-result v3

    .line 33
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 36
    move-result-wide v5

    .line 37
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/b;->c()J

    .line 43
    move-result-wide v7

    .line 44
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/graphics/colorspace/b;->h(JJ)Z

    .line 47
    move-result p3

    .line 48
    if-eqz v3, :cond_0

    .line 50
    if-eqz p3, :cond_0

    .line 52
    return-object v4

    .line 53
    :cond_0
    if-nez v3, :cond_2

    .line 55
    if-eqz p3, :cond_1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-object v4

    .line 59
    :cond_2
    :goto_0
    if-eqz v3, :cond_3

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    move-object p1, p2

    .line 63
    :goto_1
    check-cast p1, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 65
    if-eqz v3, :cond_4

    .line 67
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/j0;->a0()Landroidx/compose/ui/graphics/colorspace/o0;

    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/colorspace/o0;->g()[F

    .line 74
    move-result-object p2

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    sget-object p2, Landroidx/compose/ui/graphics/colorspace/o;->a:Landroidx/compose/ui/graphics/colorspace/o;

    .line 78
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/colorspace/o;->e()[F

    .line 81
    move-result-object p2

    .line 82
    :goto_2
    if-eqz p3, :cond_5

    .line 84
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/j0;->a0()Landroidx/compose/ui/graphics/colorspace/o0;

    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/o0;->g()[F

    .line 91
    move-result-object p1

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    sget-object p1, Landroidx/compose/ui/graphics/colorspace/o;->a:Landroidx/compose/ui/graphics/colorspace/o;

    .line 95
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/colorspace/o;->e()[F

    .line 98
    move-result-object p1

    .line 99
    :goto_3
    aget p3, p2, v2

    .line 101
    aget v3, p1, v2

    .line 103
    div-float/2addr p3, v3

    .line 104
    aget v3, p2, v1

    .line 106
    aget v4, p1, v1

    .line 108
    div-float/2addr v3, v4

    .line 109
    aget p2, p2, v0

    .line 111
    aget p1, p1, v0

    .line 113
    div-float/2addr p2, p1

    .line 114
    const/4 p1, 0x3

    .line 115
    new-array p1, p1, [F

    .line 117
    aput p3, p1, v2

    .line 119
    aput v3, p1, v1

    .line 121
    aput p2, p1, v0

    .line 123
    return-object p1

    .line 124
    :cond_6
    return-object v4
.end method


# virtual methods
.method public final c(Landroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/ui/graphics/colorspace/l;
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/r;->b:Landroidx/compose/ui/graphics/colorspace/r$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/r;->c()I

    .line 9
    move-result v0

    .line 10
    new-instance v1, Landroidx/compose/ui/graphics/colorspace/l$a$a;

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, p1, v0, v2}, Landroidx/compose/ui/graphics/colorspace/l;-><init>(Landroidx/compose/ui/graphics/colorspace/c;Landroidx/compose/ui/graphics/colorspace/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    return-object v1
.end method
