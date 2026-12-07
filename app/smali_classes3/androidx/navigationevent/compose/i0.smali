.class public final Landroidx/navigationevent/compose/i0;
.super Ljava/lang/Object;
.source "RememberNavigationEventState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRememberNavigationEventState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberNavigationEventState.kt\nandroidx/navigationevent/compose/RememberNavigationEventStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,54:1\n1282#2,6:55\n1282#2,6:61\n*S KotlinDebug\n*F\n+ 1 RememberNavigationEventState.kt\nandroidx/navigationevent/compose/RememberNavigationEventStateKt\n*L\n46#1:55,6\n47#1:61,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001aG\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/navigationevent/g;",
        "T",
        "currentInfo",
        "",
        "backInfo",
        "forwardInfo",
        "Landroidx/navigationevent/compose/d0;",
        "b",
        "(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/h0;II)Landroidx/navigationevent/compose/d0;",
        "navigationevent-compose"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRememberNavigationEventState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberNavigationEventState.kt\nandroidx/navigationevent/compose/RememberNavigationEventStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,54:1\n1282#2,6:55\n1282#2,6:61\n*S KotlinDebug\n*F\n+ 1 RememberNavigationEventState.kt\nandroidx/navigationevent/compose/RememberNavigationEventStateKt\n*L\n46#1:55,6\n47#1:61,6\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/navigationevent/compose/i0;->c(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/h0;II)Landroidx/navigationevent/compose/d0;
    .locals 4
    .param p0    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/navigationevent/g;",
            ">(TT;",
            "Ljava/util/List<",
            "+TT;>;",
            "Ljava/util/List<",
            "+TT;>;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/navigationevent/compose/d0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    const/4 v0, 0x4

    .line 8
    and-int/2addr p5, v0

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 13
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 16
    move-result p5

    .line 17
    if-eqz p5, :cond_2

    .line 19
    const-string p5, "androidx.navigationevent.compose.rememberNavigationEventState (RememberNavigationEventState.kt:44)"

    .line 21
    const v1, 0x6f3602a

    .line 24
    const/4 v2, -0x1

    .line 25
    invoke-static {v1, p4, v2, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 28
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 31
    move-result-object p5

    .line 32
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 34
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    if-ne p5, v2, :cond_3

    .line 40
    new-instance p5, Landroidx/navigationevent/compose/d0;

    .line 42
    invoke-direct {p5, p0, p1, p2}, Landroidx/navigationevent/compose/d0;-><init>(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V

    .line 45
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 48
    :cond_3
    check-cast p5, Landroidx/navigationevent/compose/d0;

    .line 50
    and-int/lit8 v2, p4, 0xe

    .line 52
    xor-int/lit8 v2, v2, 0x6

    .line 54
    const/4 v3, 0x0

    .line 55
    if-le v2, v0, :cond_4

    .line 57
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_5

    .line 63
    :cond_4
    and-int/lit8 p4, p4, 0x6

    .line 65
    if-ne p4, v0, :cond_6

    .line 67
    :cond_5
    const/4 p4, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_6
    move p4, v3

    .line 70
    :goto_0
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 73
    move-result v0

    .line 74
    or-int/2addr p4, v0

    .line 75
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    or-int/2addr p4, v0

    .line 80
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 83
    move-result-object v0

    .line 84
    if-nez p4, :cond_7

    .line 86
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 89
    move-result-object p4

    .line 90
    if-ne v0, p4, :cond_8

    .line 92
    :cond_7
    new-instance v0, Landroidx/navigationevent/compose/h0;

    .line 94
    invoke-direct {v0, p5, p0, p1, p2}, Landroidx/navigationevent/compose/h0;-><init>(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V

    .line 97
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 100
    :cond_8
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 102
    invoke-static {v0, p3, v3}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 105
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 108
    move-result p0

    .line 109
    if-eqz p0, :cond_9

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 114
    :cond_9
    return-object p5
.end method

.method private static final c(Landroidx/navigationevent/compose/d0;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/navigationevent/compose/d0;->g(Landroidx/navigationevent/g;)V

    .line 4
    invoke-virtual {p0, p2}, Landroidx/navigationevent/compose/d0;->f(Ljava/util/List;)V

    .line 7
    invoke-virtual {p0, p3}, Landroidx/navigationevent/compose/d0;->h(Ljava/util/List;)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method
