.class final synthetic Landroidx/navigation/compose/z;
.super Ljava/lang/Object;
.source "NavHostController.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavHostController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n77#2:60\n1225#3,6:61\n1#4:67\n*S KotlinDebug\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n*L\n35#1:60\n36#1:61,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a3\u0010\u0005\u001a\u00020\u00042\"\u0010\u0003\u001a\u0012\u0012\u000e\u0008\u0001\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00020\u00010\u0000\"\n\u0012\u0006\u0008\u0001\u0012\u00020\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u001a!\u0010\u000c\u001a\u000c\u0012\u0004\u0012\u00020\u0004\u0012\u0002\u0008\u00030\u000b2\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "",
        "Landroidx/navigation/t3;",
        "Landroidx/navigation/a2;",
        "navigators",
        "Landroidx/navigation/t2;",
        "h",
        "([Landroidx/navigation/t3;Landroidx/compose/runtime/h0;I)Landroidx/navigation/t2;",
        "Landroid/content/Context;",
        "context",
        "g",
        "(Landroid/content/Context;)Landroidx/navigation/t2;",
        "Landroidx/compose/runtime/saveable/d0;",
        "d",
        "(Landroid/content/Context;)Landroidx/compose/runtime/saveable/d0;",
        "navigation-compose_release"
    }
    k = 0x5
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
    xs = "androidx/navigation/compose/NavHostControllerKt"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNavHostController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n77#2:60\n1225#3,6:61\n1#4:67\n*S KotlinDebug\n*F\n+ 1 NavHostController.android.kt\nandroidx/navigation/compose/NavHostControllerKt__NavHostController_androidKt\n*L\n35#1:60\n36#1:61,6\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Landroid/content/Context;)Landroidx/navigation/t2;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/compose/z;->g(Landroid/content/Context;)Landroidx/navigation/t2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroid/content/Context;Landroid/os/Bundle;)Landroidx/navigation/t2;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/navigation/compose/z;->f(Landroid/content/Context;Landroid/os/Bundle;)Landroidx/navigation/t2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/runtime/saveable/h0;Landroidx/navigation/t2;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/navigation/y0;->T0()Landroid/os/Bundle;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroid/content/Context;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/navigation/t2;",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/x;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/navigation/compose/y;

    .line 8
    invoke-direct {v1, p0}, Landroidx/navigation/compose/y;-><init>(Landroid/content/Context;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final e(Landroidx/compose/runtime/saveable/h0;Landroidx/navigation/t2;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/navigation/y0;->T0()Landroid/os/Bundle;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(Landroid/content/Context;Landroid/os/Bundle;)Landroidx/navigation/t2;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/compose/z;->g(Landroid/content/Context;)Landroidx/navigation/t2;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/navigation/y0;->S0(Landroid/os/Bundle;)V

    .line 8
    return-object p0
.end method

.method private static final g(Landroid/content/Context;)Landroidx/navigation/t2;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/t2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigation/t2;-><init>(Landroid/content/Context;)V

    .line 6
    invoke-virtual {v0}, Landroidx/navigation/y0;->P()Landroidx/navigation/u3;

    .line 9
    move-result-object p0

    .line 10
    new-instance v1, Landroidx/navigation/compose/d;

    .line 12
    invoke-virtual {v0}, Landroidx/navigation/y0;->P()Landroidx/navigation/u3;

    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v2}, Landroidx/navigation/q2;-><init>(Landroidx/navigation/u3;)V

    .line 19
    invoke-virtual {p0, v1}, Landroidx/navigation/u3;->b(Landroidx/navigation/t3;)Landroidx/navigation/t3;

    .line 22
    invoke-virtual {v0}, Landroidx/navigation/y0;->P()Landroidx/navigation/u3;

    .line 25
    move-result-object p0

    .line 26
    new-instance v1, Landroidx/navigation/compose/e;

    .line 28
    invoke-direct {v1}, Landroidx/navigation/compose/e;-><init>()V

    .line 31
    invoke-virtual {p0, v1}, Landroidx/navigation/u3;->b(Landroidx/navigation/t3;)Landroidx/navigation/t3;

    .line 34
    invoke-virtual {v0}, Landroidx/navigation/y0;->P()Landroidx/navigation/u3;

    .line 37
    move-result-object p0

    .line 38
    new-instance v1, Landroidx/navigation/compose/n;

    .line 40
    invoke-direct {v1}, Landroidx/navigation/compose/n;-><init>()V

    .line 43
    invoke-virtual {p0, v1}, Landroidx/navigation/u3;->b(Landroidx/navigation/t3;)Landroidx/navigation/t3;

    .line 46
    return-object v0
.end method

.method public static final h([Landroidx/navigation/t3;Landroidx/compose/runtime/h0;I)Landroidx/navigation/t2;
    .locals 8
    .param p0    # [Landroidx/navigation/t3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/navigation/t2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.navigation.compose.rememberNavController (NavHostController.android.kt:33)"

    .line 9
    const v1, -0x146f752f

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Landroid/content/Context;

    .line 26
    array-length v0, p0

    .line 27
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {p2}, Landroidx/navigation/compose/z;->d(Landroid/content/Context;)Landroidx/compose/runtime/saveable/d0;

    .line 34
    move-result-object v2

    .line 35
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    if-nez v0, :cond_1

    .line 45
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 47
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 50
    move-result-object v0

    .line 51
    if-ne v3, v0, :cond_2

    .line 53
    :cond_1
    new-instance v3, Landroidx/navigation/compose/w;

    .line 55
    invoke-direct {v3, p2}, Landroidx/navigation/compose/w;-><init>(Landroid/content/Context;)V

    .line 58
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 61
    :cond_2
    move-object v4, v3

    .line 62
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 64
    const/4 v7, 0x4

    .line 65
    const/4 v3, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    move-object v5, p1

    .line 68
    invoke-static/range {v1 .. v7}, Landroidx/compose/runtime/saveable/j;->k([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Landroidx/navigation/t2;

    .line 74
    array-length p2, p0

    .line 75
    const/4 v0, 0x0

    .line 76
    :goto_0
    if-ge v0, p2, :cond_3

    .line 78
    aget-object v1, p0, v0

    .line 80
    invoke-virtual {p1}, Landroidx/navigation/y0;->P()Landroidx/navigation/u3;

    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v2, v1}, Landroidx/navigation/u3;->b(Landroidx/navigation/t3;)Landroidx/navigation/t3;

    .line 87
    add-int/lit8 v0, v0, 0x1

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 93
    move-result p0

    .line 94
    if-eqz p0, :cond_4

    .line 96
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 99
    :cond_4
    return-object p1
.end method

.method private static final i(Landroid/content/Context;)Landroidx/navigation/t2;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/compose/z;->g(Landroid/content/Context;)Landroidx/navigation/t2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
