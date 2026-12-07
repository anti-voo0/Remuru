.class public final Landroidx/compose/ui/graphics/shadow/c;
.super Ljava/lang/Object;
.source "Blur.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0008\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/a4;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "Landroid/graphics/BlurMaskFilter;",
        "Landroidx/compose/ui/graphics/shadow/BlurFilter;",
        "blurFilter",
        "Landroidx/compose/ui/graphics/c4;",
        "style",
        "a",
        "(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;I)Landroidx/compose/ui/graphics/a4;",
        "ui-graphics"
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
.method public static final a(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;I)Landroidx/compose/ui/graphics/a4;
    .locals 0
    .param p0    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/BlurMaskFilter;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/graphics/a4;->R(J)V

    .line 4
    invoke-interface {p0, p3}, Landroidx/compose/ui/graphics/a4;->f(I)V

    .line 7
    invoke-interface {p0, p5}, Landroidx/compose/ui/graphics/a4;->q(I)V

    .line 10
    invoke-static {p0, p4}, Landroidx/compose/ui/graphics/shadow/d;->b(Landroidx/compose/ui/graphics/a4;Landroid/graphics/BlurMaskFilter;)V

    .line 13
    return-object p0
.end method

.method public static b(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;IILjava/lang/Object;)Landroidx/compose/ui/graphics/a4;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    move-wide v1, p1

    .line 15
    and-int/lit8 p1, p6, 0x2

    .line 17
    if-eqz p1, :cond_1

    .line 19
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 27
    move-result p3

    .line 28
    :cond_1
    move v3, p3

    .line 29
    and-int/lit8 p1, p6, 0x4

    .line 31
    if-eqz p1, :cond_2

    .line 33
    const/4 p4, 0x0

    .line 34
    :cond_2
    move-object v4, p4

    .line 35
    and-int/lit8 p1, p6, 0x8

    .line 37
    if-eqz p1, :cond_3

    .line 39
    sget-object p1, Landroidx/compose/ui/graphics/c4;->b:Landroidx/compose/ui/graphics/c4$a;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/c4;->a()I

    .line 47
    move-result p5

    .line 48
    :cond_3
    move-object v0, p0

    .line 49
    move v5, p5

    .line 50
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/shadow/c;->a(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;I)Landroidx/compose/ui/graphics/a4;

    .line 53
    return-object v0
.end method
