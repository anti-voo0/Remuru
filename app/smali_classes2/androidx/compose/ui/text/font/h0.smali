.class public final Landroidx/compose/ui/text/font/h0;
.super Ljava/lang/Object;
.source "FontFamilyResolver.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\t\u0010\u0004\u001aA\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00022\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroid/content/Context;",
        "context",
        "Landroidx/compose/ui/text/font/y$b;",
        "a",
        "(Landroid/content/Context;)Landroidx/compose/ui/text/font/y$b;",
        "Lkotlin/coroutines/CoroutineContext;",
        "coroutineContext",
        "b",
        "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/ui/text/font/y$b;",
        "c",
        "Landroidx/compose/ui/text/font/y;",
        "fontFamily",
        "Landroidx/compose/ui/text/font/v0;",
        "fontWeight",
        "Landroidx/compose/ui/text/font/q0;",
        "fontStyle",
        "Landroidx/compose/ui/text/font/r0;",
        "fontSynthesis",
        "Landroidx/compose/runtime/d9;",
        "Landroid/graphics/Typeface;",
        "d",
        "(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;",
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
.method public static final a(Landroid/content/Context;)Landroidx/compose/ui/text/font/y$b;
    .locals 8
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/f0;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/font/f;

    .line 5
    invoke-direct {v1, p0}, Landroidx/compose/ui/text/font/f;-><init>(Landroid/content/Context;)V

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/text/font/i;->a(Landroid/content/Context;)Landroidx/compose/ui/text/font/h;

    .line 11
    move-result-object v2

    .line 12
    const/16 v6, 0x1c

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/font/f0;-><init>(Landroidx/compose/ui/text/font/d1;Landroidx/compose/ui/text/font/g1;Landroidx/compose/ui/text/font/u1;Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/c1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    return-object v0
.end method

.method public static final b(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/ui/text/font/y$b;
    .locals 8
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/f0;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/font/f;

    .line 5
    invoke-direct {v1, p0}, Landroidx/compose/ui/text/font/f;-><init>(Landroid/content/Context;)V

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/text/font/i;->a(Landroid/content/Context;)Landroidx/compose/ui/text/font/h;

    .line 11
    move-result-object v2

    .line 12
    invoke-static {}, Landroidx/compose/ui/text/font/g0;->b()Landroidx/compose/ui/text/font/u1;

    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Landroidx/compose/ui/text/font/m0;

    .line 18
    invoke-static {}, Landroidx/compose/ui/text/font/g0;->a()Landroidx/compose/ui/text/font/o;

    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v4, p0, p1}, Landroidx/compose/ui/text/font/m0;-><init>(Landroidx/compose/ui/text/font/o;Lkotlin/coroutines/CoroutineContext;)V

    .line 25
    const/16 v6, 0x10

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/font/f0;-><init>(Landroidx/compose/ui/text/font/d1;Landroidx/compose/ui/text/font/g1;Landroidx/compose/ui/text/font/u1;Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/c1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    return-object v0
.end method

.method public static final c(Landroid/content/Context;)Landroidx/compose/ui/text/font/y$b;
    .locals 8
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/compose/ui/text/z;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/f0;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/font/f;

    .line 5
    invoke-direct {v1, p0}, Landroidx/compose/ui/text/font/f;-><init>(Landroid/content/Context;)V

    .line 8
    new-instance v3, Landroidx/compose/ui/text/font/u1;

    .line 10
    invoke-direct {v3}, Landroidx/compose/ui/text/font/u1;-><init>()V

    .line 13
    new-instance v4, Landroidx/compose/ui/text/font/m0;

    .line 15
    new-instance p0, Landroidx/compose/ui/text/font/o;

    .line 17
    invoke-direct {p0}, Landroidx/compose/ui/text/font/o;-><init>()V

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v5, 0x2

    .line 22
    invoke-direct {v4, p0, v2, v5, v2}, Landroidx/compose/ui/text/font/m0;-><init>(Landroidx/compose/ui/text/font/o;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    const/16 v6, 0x12

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/text/font/f0;-><init>(Landroidx/compose/ui/text/font/d1;Landroidx/compose/ui/text/font/g1;Landroidx/compose/ui/text/font/u1;Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/c1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;
    .locals 0
    .param p0    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/font/y;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/font/y$b;",
            "Landroidx/compose/ui/text/font/y;",
            "Landroidx/compose/ui/text/font/v0;",
            "II)",
            "Landroidx/compose/runtime/d9<",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/font/y$b;->b(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.State<android.graphics.Typeface>"

    .line 7
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    return-object p0
.end method

.method public static e(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;IIILjava/lang/Object;)Landroidx/compose/runtime/d9;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    if-eqz p6, :cond_1

    .line 10
    sget-object p2, Landroidx/compose/ui/text/font/v0;->b:Landroidx/compose/ui/text/font/v0$a;

    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/text/font/v0;->g()Landroidx/compose/ui/text/font/v0;

    .line 18
    move-result-object p2

    .line 19
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 21
    if-eqz p6, :cond_2

    .line 23
    sget-object p3, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 25
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->b()I

    .line 31
    move-result p3

    .line 32
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 34
    if-eqz p5, :cond_3

    .line 36
    sget-object p4, Landroidx/compose/ui/text/font/r0;->b:Landroidx/compose/ui/text/font/r0$a;

    .line 38
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->a()I

    .line 44
    move-result p4

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/font/h0;->d(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
