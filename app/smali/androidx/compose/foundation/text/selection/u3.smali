.class public final Landroidx/compose/foundation/text/selection/u3;
.super Ljava/lang/Object;
.source "SelectionManager.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,115:1\n30#2:116\n80#3:117\n85#4:118\n117#4,2:119\n75#5:121\n1047#6,6:122\n1047#6,6:128\n1047#6,6:134\n*S KotlinDebug\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt\n*L\n62#1:116\n62#1:117\n53#1:118\n53#1:119,2\n52#1:121\n53#1:122,6\n55#1:128,6\n56#1:134,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001b\u0010\u0008\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\n\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\t\u00a8\u0006\u000e\u00b2\u0006\u000e\u0010\r\u001a\u00020\u000c8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/input/key/c;",
        "keyEvent",
        "",
        "u",
        "(Landroid/view/KeyEvent;)Z",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/text/selection/e3;",
        "manager",
        "v",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/ui/g0;",
        "selectionManager",
        "l",
        "Landroidx/compose/ui/unit/v;",
        "magnifierSize",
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
        "SMAP\nSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,115:1\n30#2:116\n80#3:117\n85#4:118\n117#4,2:119\n75#5:121\n1047#6,6:122\n1047#6,6:128\n1047#6,6:134\n*S KotlinDebug\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt\n*L\n62#1:116\n62#1:117\n53#1:118\n53#1:119,2\n52#1:121\n53#1:122,6\n55#1:128,6\n56#1:134,6\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 14

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/t3;

    .line 5
    move-object/from16 v2, p2

    .line 7
    invoke-direct {v1, v2}, Landroidx/compose/foundation/text/selection/t3;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 10
    new-instance v3, Landroidx/compose/foundation/text/selection/k3;

    .line 12
    invoke-direct {v3, p0, p1}, Landroidx/compose/foundation/text/selection/k3;-><init>(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;)V

    .line 15
    sget-object p0, Landroidx/compose/foundation/m5;->a:Landroidx/compose/foundation/m5$a;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/foundation/m5$a;->a()Landroidx/compose/foundation/m5;

    .line 20
    move-result-object v11

    .line 21
    const/16 v12, 0x1ea

    .line 23
    const/4 v13, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    const-wide/16 v6, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    invoke-static/range {v0 .. v13}, Landroidx/compose/foundation/o4;->h(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private static final B(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lo0/g;

    .line 7
    return-object p0
.end method

.method private static final C(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/unit/m;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/m;->p(J)F

    .line 8
    move-result v0

    .line 9
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p2}, Landroidx/compose/ui/unit/m;->x()J

    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/m;->m(J)F

    .line 20
    move-result p2

    .line 21
    invoke-interface {p0, p2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 24
    move-result p0

    .line 25
    int-to-long v0, v0

    .line 26
    const/16 p2, 0x20

    .line 28
    shl-long/2addr v0, p2

    .line 29
    int-to-long v2, p0

    .line 30
    const-wide v4, 0xffffffffL

    .line 35
    and-long/2addr v2, v4

    .line 36
    or-long/2addr v0, v2

    .line 37
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/text/selection/u3;->y(Landroidx/compose/runtime/e5;J)V

    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object p0
.end method

.method public static a(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->H0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/u3;->C(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/selection/e3;Lz/a;Landroid/content/Context;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/u3;->m(Landroidx/compose/foundation/text/selection/e3;Lz/a;Landroid/content/Context;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/u3;->w(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lo0/g;

    .line 7
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/runtime/e5;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/u3;->z(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/runtime/e5;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/foundation/text/selection/e3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/u3;->p(Landroidx/compose/foundation/text/selection/e3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/text/selection/e3;Landroid/content/Context;Lz/a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/u3;->n(Landroidx/compose/foundation/text/selection/e3;Landroid/content/Context;Lz/a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/u3;->o(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/u3;->A(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/h;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/u3;->s(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/h;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final l(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/l3;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/selection/l3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/foundation/text/contextmenu/modifier/o;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final m(Landroidx/compose/foundation/text/selection/e3;Lz/a;Landroid/content/Context;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->T()Lkotlin/Pair;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroidx/compose/ui/text/f;

    .line 14
    move-object v6, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v6, v1

    .line 17
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    invoke-virtual {v0}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    move-object v1, v0

    .line 24
    check-cast v1, Landroidx/compose/ui/text/t4;

    .line 26
    :cond_1
    move-object v7, v1

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->i0()Landroidx/compose/foundation/text/selection/b0;

    .line 30
    move-result-object v8

    .line 31
    new-instance v9, Landroidx/compose/foundation/text/selection/m3;

    .line 33
    invoke-direct {v9, p0, p2}, Landroidx/compose/foundation/text/selection/m3;-><init>(Landroidx/compose/foundation/text/selection/e3;Landroid/content/Context;)V

    .line 36
    const/4 v5, 0x0

    .line 37
    move-object v3, p1

    .line 38
    move-object v4, p2

    .line 39
    invoke-static/range {v3 .. v9}, Landroidx/compose/foundation/text/selection/s0;->f(Lz/a;Landroid/content/Context;ZLjava/lang/CharSequence;Landroidx/compose/ui/text/t4;Landroidx/compose/foundation/text/selection/b0;Lkotlin/jvm/functions/Function1;)V

    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/selection/e3;Landroid/content/Context;Lz/a;)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    invoke-virtual/range {p2 .. p2}, Lz/a;->d()V

    .line 4
    sget-object v2, Landroidx/compose/foundation/text/o6;->Copy:Landroidx/compose/foundation/text/o6;

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->B0()Z

    .line 9
    move-result v3

    .line 10
    new-instance v5, Landroidx/compose/foundation/text/selection/q3;

    .line 12
    invoke-direct {v5, p0}, Landroidx/compose/foundation/text/selection/q3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 15
    const/16 v6, 0x8

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v1, p1

    .line 20
    move-object/from16 v0, p2

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/u3;->t(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 25
    sget-object v10, Landroidx/compose/foundation/text/o6;->SelectAll:Landroidx/compose/foundation/text/o6;

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->z0()Z

    .line 30
    move-result v0

    .line 31
    xor-int/lit8 v11, v0, 0x1

    .line 33
    new-instance v12, Landroidx/compose/foundation/text/selection/r3;

    .line 35
    invoke-direct {v12, p0}, Landroidx/compose/foundation/text/selection/r3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 38
    new-instance v13, Landroidx/compose/foundation/text/selection/s3;

    .line 40
    invoke-direct {v13, p0}, Landroidx/compose/foundation/text/selection/s3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 43
    move-object v9, p1

    .line 44
    move-object/from16 v8, p2

    .line 46
    invoke-static/range {v8 .. v13}, Landroidx/compose/foundation/text/selection/u3;->r(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 49
    invoke-virtual/range {p2 .. p2}, Lz/a;->d()V

    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object p0
.end method

.method private static final o(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->M()V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->E0()V

    .line 13
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final p(Landroidx/compose/foundation/text/selection/e3;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->r0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private static final q(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->H0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final r(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/a;",
            "Landroid/content/Context;",
            "Landroidx/compose/foundation/text/o6;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroidx/compose/foundation/text/selection/j3;

    .line 7
    invoke-direct {v0, p5, p4}, Landroidx/compose/foundation/text/selection/j3;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 10
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/compose/foundation/text/h3;->j(Lz/a;Landroid/content/res/Resources;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function1;)V

    .line 13
    return-void
.end method

.method private static final s(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/h;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    move-result p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    :goto_0
    if-eqz p0, :cond_1

    .line 20
    invoke-interface {p2}, La0/h;->close()V

    .line 23
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method static synthetic t(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x8

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/u3;->r(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 15
    return-void
.end method

.method public static final u(Landroid/view/KeyEvent;)Z
    .locals 1
    .param p0    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/f5;->a()Landroidx/compose/foundation/text/d5;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0}, Landroidx/compose/foundation/text/d5;->a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;

    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Landroidx/compose/foundation/text/b5;->COPY:Landroidx/compose/foundation/text/b5;

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final v(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/ui/g0;
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/o4;->d(IILjava/lang/Object;)Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/selection/n3;

    .line 13
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/selection/n3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 16
    invoke-static {p0, v2, v0, v1, v2}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static final w(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xc58
        key = -0x721d4498
        startOffset = 0x90f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, -0x721d4498

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.foundation.text.selection.selectionMagnifier.<anonymous> (SelectionManager.android.kt:51)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object p3

    .line 23
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object p3

    .line 27
    check-cast p3, Landroidx/compose/ui/unit/e;

    .line 29
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 35
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    if-ne v0, v2, :cond_1

    .line 41
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 49
    move-result-wide v2

    .line 50
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 53
    move-result-object v0

    .line 54
    const/4 v2, 0x2

    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-static {v0, v3, v2, v3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 59
    move-result-object v0

    .line 60
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 63
    :cond_1
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 65
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v2

    .line 69
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 72
    move-result-object v3

    .line 73
    if-nez v2, :cond_2

    .line 75
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 78
    move-result-object v2

    .line 79
    if-ne v3, v2, :cond_3

    .line 81
    :cond_2
    new-instance v3, Landroidx/compose/foundation/text/selection/o3;

    .line 83
    invoke-direct {v3, p0, v0}, Landroidx/compose/foundation/text/selection/o3;-><init>(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/runtime/e5;)V

    .line 86
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 89
    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 91
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 94
    move-result p0

    .line 95
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    if-nez p0, :cond_4

    .line 101
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 104
    move-result-object p0

    .line 105
    if-ne v2, p0, :cond_5

    .line 107
    :cond_4
    new-instance v2, Landroidx/compose/foundation/text/selection/p3;

    .line 109
    invoke-direct {v2, p3, v0}, Landroidx/compose/foundation/text/selection/p3;-><init>(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;)V

    .line 112
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 115
    :cond_5
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 117
    invoke-static {p1, v3, v2}, Landroidx/compose/foundation/text/selection/o2;->h(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 120
    move-result-object p0

    .line 121
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 124
    move-result p1

    .line 125
    if-eqz p1, :cond_6

    .line 127
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 130
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 133
    return-object p0
.end method

.method private static final x(Landroidx/compose/runtime/e5;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/unit/v;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/unit/v;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/unit/v;->q()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final y(Landroidx/compose/runtime/e5;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/unit/v;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method private static final z(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/runtime/e5;)Lo0/g;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/u3;->x(Landroidx/compose/runtime/e5;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/text/selection/i3;->f(Landroidx/compose/foundation/text/selection/e3;J)J

    .line 8
    move-result-wide p0

    .line 9
    invoke-static {p0, p1}, Lo0/g;->d(J)Lo0/g;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
