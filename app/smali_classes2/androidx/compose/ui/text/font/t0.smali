.class public final Landroidx/compose/ui/text/font/t0;
.super Ljava/lang/Object;
.source "FontSynthesis.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/r0;",
        "",
        "typeface",
        "Landroidx/compose/ui/text/font/x;",
        "font",
        "Landroidx/compose/ui/text/font/v0;",
        "requestedWeight",
        "Landroidx/compose/ui/text/font/q0;",
        "requestedStyle",
        "a",
        "(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;",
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
.method public static final a(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/graphics/Typeface;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/text/font/r0;->l(I)Z

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-interface {p2}, Landroidx/compose/ui/text/font/x;->b()Landroidx/compose/ui/text/font/v0;

    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 24
    sget-object v0, Landroidx/compose/ui/text/font/v0;->b:Landroidx/compose/ui/text/font/v0$a;

    .line 26
    invoke-static {v0}, Landroidx/compose/ui/text/font/j;->a(Landroidx/compose/ui/text/font/v0$a;)Landroidx/compose/ui/text/font/v0;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p3, v0}, Landroidx/compose/ui/text/font/v0;->t(Landroidx/compose/ui/text/font/v0;)I

    .line 33
    move-result v0

    .line 34
    if-ltz v0, :cond_1

    .line 36
    invoke-interface {p2}, Landroidx/compose/ui/text/font/x;->b()Landroidx/compose/ui/text/font/v0;

    .line 39
    move-result-object v0

    .line 40
    invoke-static {}, Landroidx/compose/ui/text/font/v0;->p()Landroidx/compose/ui/text/font/v0;

    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v0, v3}, Landroidx/compose/ui/text/font/v0;->t(Landroidx/compose/ui/text/font/v0;)I

    .line 47
    move-result v0

    .line 48
    if-gez v0, :cond_1

    .line 50
    move v0, v2

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    move v0, v1

    .line 53
    :goto_0
    invoke-static {p0}, Landroidx/compose/ui/text/font/r0;->k(I)Z

    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_3

    .line 59
    invoke-interface {p2}, Landroidx/compose/ui/text/font/x;->d()I

    .line 62
    move-result p0

    .line 63
    if-ne p4, p0, :cond_2

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move p0, v2

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    :goto_1
    move p0, v1

    .line 69
    :goto_2
    if-nez p0, :cond_4

    .line 71
    if-nez v0, :cond_4

    .line 73
    return-object p1

    .line 74
    :cond_4
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    const/16 v4, 0x1c

    .line 78
    if-ge v3, v4, :cond_6

    .line 80
    if-eqz p0, :cond_5

    .line 82
    sget-object p0, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 84
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->a()I

    .line 90
    move-result p0

    .line 91
    if-ne p4, p0, :cond_5

    .line 93
    move v1, v2

    .line 94
    :cond_5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/font/j;->b(ZZ)I

    .line 97
    move-result p0

    .line 98
    check-cast p1, Landroid/graphics/Typeface;

    .line 100
    invoke-static {p1, p0}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_6
    if-eqz v0, :cond_7

    .line 107
    invoke-virtual {p3}, Landroidx/compose/ui/text/font/v0;->u()I

    .line 110
    move-result p3

    .line 111
    goto :goto_3

    .line 112
    :cond_7
    invoke-interface {p2}, Landroidx/compose/ui/text/font/x;->b()Landroidx/compose/ui/text/font/v0;

    .line 115
    move-result-object p3

    .line 116
    invoke-virtual {p3}, Landroidx/compose/ui/text/font/v0;->u()I

    .line 119
    move-result p3

    .line 120
    :goto_3
    if-eqz p0, :cond_8

    .line 122
    sget-object p0, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 124
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->a()I

    .line 130
    move-result p0

    .line 131
    if-ne p4, p0, :cond_9

    .line 133
    :goto_4
    move v1, v2

    .line 134
    goto :goto_5

    .line 135
    :cond_8
    invoke-interface {p2}, Landroidx/compose/ui/text/font/x;->d()I

    .line 138
    move-result p0

    .line 139
    sget-object p2, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 141
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->a()I

    .line 147
    move-result p2

    .line 148
    if-ne p0, p2, :cond_9

    .line 150
    goto :goto_4

    .line 151
    :cond_9
    :goto_5
    sget-object p0, Landroidx/compose/ui/text/font/r1;->a:Landroidx/compose/ui/text/font/r1;

    .line 153
    check-cast p1, Landroid/graphics/Typeface;

    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    invoke-static {p1, p3, v1}, Landroidx/compose/ui/text/font/i1;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 161
    move-result-object p0

    .line 162
    return-object p0
.end method
