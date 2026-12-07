.class public final Landroidx/compose/foundation/selection/j;
.super Ljava/lang/Object;
.source "Toggleable.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,658:1\n110#2:659\n110#2:677\n621#3,17:660\n621#3,17:678\n75#4:695\n75#4:702\n1047#5,6:696\n1047#5,6:703\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n79#1:659\n386#1:677\n198#1:660,17\n512#1:678,17\n87#1:695\n394#1:702\n96#1:696,6\n403#1:703,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001aE\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001aO\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001aW\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a?\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0015H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001aI\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001aQ\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0015\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "",
        "value",
        "enabled",
        "Landroidx/compose/ui/semantics/n;",
        "role",
        "Lkotlin/Function1;",
        "",
        "onValueChange",
        "e",
        "(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "g",
        "(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/w3;",
        "indication",
        "c",
        "(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "Lx0/a;",
        "state",
        "Lkotlin/Function0;",
        "onClick",
        "l",
        "(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "n",
        "(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "j",
        "(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,658:1\n110#2:659\n110#2:677\n621#3,17:660\n621#3,17:678\n75#4:695\n75#4:702\n1047#5,6:696\n1047#5,6:703\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n79#1:659\n386#1:677\n198#1:660,17\n512#1:678,17\n87#1:695\n394#1:702\n96#1:696,6\n403#1:703,6\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/selection/j;->p(Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/selection/j;->i(ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 10
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/w3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/w3;",
            "Z",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/e4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v3, p3

    .line 6
    check-cast v3, Landroidx/compose/foundation/e4;

    .line 8
    new-instance v0, Landroidx/compose/foundation/selection/g;

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v8, 0x0

    .line 12
    move v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move v5, p4

    .line 15
    move-object v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/g;-><init>(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    if-nez p3, :cond_1

    .line 24
    new-instance v0, Landroidx/compose/foundation/selection/g;

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    move v1, p1

    .line 30
    move-object v2, p2

    .line 31
    move v5, p4

    .line 32
    move-object v6, p5

    .line 33
    move-object/from16 v7, p6

    .line 35
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/g;-><init>(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-eqz p2, :cond_2

    .line 41
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 43
    invoke-static {v0, p2, p3}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 46
    move-result-object v9

    .line 47
    new-instance v0, Landroidx/compose/foundation/selection/g;

    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    move v1, p1

    .line 53
    move-object v2, p2

    .line 54
    move v5, p4

    .line 55
    move-object v6, p5

    .line 56
    move-object/from16 v7, p6

    .line 58
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/g;-><init>(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    invoke-interface {v9, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 64
    move-result-object v0

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 68
    new-instance v0, Landroidx/compose/foundation/selection/j$a;

    .line 70
    move v2, p1

    .line 71
    move-object v1, p3

    .line 72
    move v3, p4

    .line 73
    move-object v4, p5

    .line 74
    move-object/from16 v5, p6

    .line 76
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/selection/j$a;-><init>(Landroidx/compose/foundation/w3;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)V

    .line 79
    const/4 v1, 0x1

    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-static {v6, v2, v0, v1, v2}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 84
    move-result-object v0

    .line 85
    :goto_0
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 88
    move-result-object v0

    .line 89
    return-object v0
.end method

.method public static synthetic d(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x8

    .line 3
    if-eqz p8, :cond_0

    .line 5
    const/4 p4, 0x1

    .line 6
    :cond_0
    move v4, p4

    .line 7
    and-int/lit8 p4, p7, 0x10

    .line 9
    if-eqz p4, :cond_1

    .line 11
    const/4 p5, 0x0

    .line 12
    :cond_1
    move-object v0, p0

    .line 13
    move v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move-object v5, p5

    .line 17
    move-object v6, p6

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Landroidx/compose/foundation/selection/j$b;

    .line 9
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/selection/j$b;-><init>(ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/l2;->b()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object v0

    .line 17
    :goto_0
    new-instance v1, Landroidx/compose/foundation/selection/h;

    .line 19
    invoke-direct {v1, p1, p2, p3, p4}, Landroidx/compose/foundation/selection/h;-><init>(ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)V

    .line 22
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/n;->f(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 8
    if-eqz p5, :cond_1

    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/selection/j;->e(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final g(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "ZZ",
            "Landroidx/compose/ui/semantics/n;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/selection/g;

    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    move v1, p1

    .line 7
    move v5, p2

    .line 8
    move-object v6, p3

    .line 9
    move-object v2, p4

    .line 10
    move-object v7, p5

    .line 11
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/g;-><init>(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p6, 0x4

    .line 9
    const/4 p7, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 12
    move-object v3, p7

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    :goto_0
    and-int/lit8 p2, p6, 0x8

    .line 17
    if-eqz p2, :cond_2

    .line 19
    move-object v4, p7

    .line 20
    :goto_1
    move-object v0, p0

    .line 21
    move v1, p1

    .line 22
    move-object v5, p5

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    move-object v4, p4

    .line 25
    goto :goto_1

    .line 26
    :goto_2
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/selection/j;->g(Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method private static final i(ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x11f3
        key = 0x114e1e09
        startOffset = 0xec7
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const p4, 0x114e1e09

    .line 4
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, -0x1

    .line 14
    const-string v1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:86)"

    .line 16
    invoke-static {p4, p6, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/a4;->d()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object p4

    .line 23
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object p4

    .line 27
    move-object v3, p4

    .line 28
    check-cast v3, Landroidx/compose/foundation/w3;

    .line 30
    instance-of p4, v3, Landroidx/compose/foundation/e4;

    .line 32
    if-eqz p4, :cond_1

    .line 34
    const p4, -0x2e648202

    .line 37
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 40
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V

    .line 43
    const/4 p4, 0x0

    .line 44
    :goto_0
    move-object v2, p4

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const p4, -0x2e627bf8

    .line 49
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 52
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 55
    move-result-object p4

    .line 56
    sget-object p6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 58
    invoke-virtual {p6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 61
    move-result-object p6

    .line 62
    if-ne p4, p6, :cond_2

    .line 64
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 67
    move-result-object p4

    .line 68
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 71
    :cond_2
    check-cast p4, Landroidx/compose/foundation/interaction/j;

    .line 73
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 79
    move v1, p0

    .line 80
    move v4, p1

    .line 81
    move-object v5, p2

    .line 82
    move-object v6, p3

    .line 83
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 86
    move-result-object p0

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_3

    .line 93
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 96
    :cond_3
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V

    .line 99
    return-object p0
.end method

.method public static final j(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 10
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/w3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lx0/a;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/w3;",
            "Z",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/e4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v3, p3

    .line 6
    check-cast v3, Landroidx/compose/foundation/e4;

    .line 8
    new-instance v0, Landroidx/compose/foundation/selection/o;

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v8, 0x0

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move v5, p4

    .line 15
    move-object v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/o;-><init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    if-nez p3, :cond_1

    .line 24
    new-instance v0, Landroidx/compose/foundation/selection/o;

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    move-object v1, p1

    .line 30
    move-object v2, p2

    .line 31
    move v5, p4

    .line 32
    move-object v6, p5

    .line 33
    move-object/from16 v7, p6

    .line 35
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/o;-><init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-eqz p2, :cond_2

    .line 41
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 43
    invoke-static {v0, p2, p3}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 46
    move-result-object v9

    .line 47
    new-instance v0, Landroidx/compose/foundation/selection/o;

    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    move-object v1, p1

    .line 53
    move-object v2, p2

    .line 54
    move v5, p4

    .line 55
    move-object v6, p5

    .line 56
    move-object/from16 v7, p6

    .line 58
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/o;-><init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    invoke-interface {v9, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 64
    move-result-object v0

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 68
    new-instance v0, Landroidx/compose/foundation/selection/j$c;

    .line 70
    move-object v2, p1

    .line 71
    move-object v1, p3

    .line 72
    move v3, p4

    .line 73
    move-object v4, p5

    .line 74
    move-object/from16 v5, p6

    .line 76
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/selection/j$c;-><init>(Landroidx/compose/foundation/w3;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    .line 79
    const/4 v1, 0x1

    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-static {v6, v2, v0, v1, v2}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 84
    move-result-object v0

    .line 85
    :goto_0
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 88
    move-result-object v0

    .line 89
    return-object v0
.end method

.method public static synthetic k(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x8

    .line 3
    if-eqz p8, :cond_0

    .line 5
    const/4 p4, 0x1

    .line 6
    :cond_0
    move v4, p4

    .line 7
    and-int/lit8 p4, p7, 0x10

    .line 9
    if-eqz p4, :cond_1

    .line 11
    const/4 p5, 0x0

    .line 12
    :cond_1
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move-object v5, p5

    .line 17
    move-object v6, p6

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->j(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Landroidx/compose/foundation/selection/j$d;

    .line 9
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/selection/j$d;-><init>(Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/l2;->b()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object v0

    .line 17
    :goto_0
    new-instance v1, Landroidx/compose/foundation/selection/i;

    .line 19
    invoke-direct {v1, p1, p2, p3, p4}, Landroidx/compose/foundation/selection/i;-><init>(Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    .line 22
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/n;->f(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 8
    if-eqz p5, :cond_1

    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/selection/j;->l(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final n(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lx0/a;",
            "Z",
            "Landroidx/compose/ui/semantics/n;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/selection/o;

    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    move-object v1, p1

    .line 7
    move v5, p2

    .line 8
    move-object v6, p3

    .line 9
    move-object v2, p4

    .line 10
    move-object v7, p5

    .line 11
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/selection/o;-><init>(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p6, 0x4

    .line 9
    const/4 p7, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 12
    move-object v3, p7

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    :goto_0
    and-int/lit8 p2, p6, 0x8

    .line 17
    if-eqz p2, :cond_2

    .line 19
    move-object v4, p7

    .line 20
    :goto_1
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v5, p5

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    move-object v4, p4

    .line 25
    goto :goto_1

    .line 26
    :goto_2
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/selection/j;->n(Landroidx/compose/ui/g0;Lx0/a;ZLandroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method private static final p(Lx0/a;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4573
        key = -0x6bc5b239
        startOffset = 0x424b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const p4, -0x6bc5b239

    .line 4
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, -0x1

    .line 14
    const-string v1, "androidx.compose.foundation.selection.triStateToggleable.<anonymous> (Toggleable.kt:393)"

    .line 16
    invoke-static {p4, p6, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/a4;->d()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object p4

    .line 23
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object p4

    .line 27
    move-object v3, p4

    .line 28
    check-cast v3, Landroidx/compose/foundation/w3;

    .line 30
    instance-of p4, v3, Landroidx/compose/foundation/e4;

    .line 32
    if-eqz p4, :cond_1

    .line 34
    const p4, 0x6ce34d80

    .line 37
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 40
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V

    .line 43
    const/4 p4, 0x0

    .line 44
    :goto_0
    move-object v2, p4

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const p4, 0x6ce5538a

    .line 49
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 52
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 55
    move-result-object p4

    .line 56
    sget-object p6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 58
    invoke-virtual {p6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 61
    move-result-object p6

    .line 62
    if-ne p4, p6, :cond_2

    .line 64
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 67
    move-result-object p4

    .line 68
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 71
    :cond_2
    check-cast p4, Landroidx/compose/foundation/interaction/j;

    .line 73
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 79
    move-object v1, p0

    .line 80
    move v4, p1

    .line 81
    move-object v5, p2

    .line 82
    move-object v6, p3

    .line 83
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->j(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 86
    move-result-object p0

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_3

    .line 93
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 96
    :cond_3
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V

    .line 99
    return-object p0
.end method
