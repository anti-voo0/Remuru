.class public final Landroidx/compose/foundation/text/selection/s5;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,144:1\n1#2:145\n30#3:146\n80#4:147\n85#5:148\n117#5,2:149\n75#6:151\n1047#7,6:152\n1047#7,6:158\n1047#7,6:164\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n*L\n65#1:146\n65#1:147\n56#1:148\n56#1:149,2\n55#1:151\n56#1:152,6\n58#1:158,6\n59#1:164,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0001H\u0080@\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\u00012\u0006\u0010\u000c\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0011\u00b2\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/text/selection/s4;",
        "manager",
        "z",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "m",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;",
        "",
        "x",
        "(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isStartHandle",
        "y",
        "(Landroidx/compose/foundation/text/selection/s4;Z)Z",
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
        "SMAP\nTextFieldSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,144:1\n1#2:145\n30#3:146\n80#4:147\n85#5:148\n117#5,2:149\n75#6:151\n1047#7,6:152\n1047#7,6:158\n1047#7,6:164\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n*L\n65#1:146\n65#1:147\n56#1:148\n56#1:149,2\n55#1:151\n56#1:152,6\n58#1:158,6\n59#1:164,6\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xcff
        key = 0x760d4197
        startOffset = 0x9b6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x760d4197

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
    const-string v2, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:54)"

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
    new-instance v3, Landroidx/compose/foundation/text/selection/m5;

    .line 83
    invoke-direct {v3, p0, v0}, Landroidx/compose/foundation/text/selection/m5;-><init>(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/e5;)V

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
    new-instance v2, Landroidx/compose/foundation/text/selection/n5;

    .line 109
    invoke-direct {v2, p3, v0}, Landroidx/compose/foundation/text/selection/n5;-><init>(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;)V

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

.method private static final B(Landroidx/compose/runtime/e5;)J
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

.method private static final C(Landroidx/compose/runtime/e5;J)V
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

.method private static final D(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/e5;)Lo0/g;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s5;->B(Landroidx/compose/runtime/e5;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/text/selection/f5;->j(Landroidx/compose/foundation/text/selection/s4;J)J

    .line 8
    move-result-wide p0

    .line 9
    invoke-static {p0, p1}, Lo0/g;->d(J)Lo0/g;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final E(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 14

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/q5;

    .line 5
    move-object/from16 v2, p2

    .line 7
    invoke-direct {v1, v2}, Landroidx/compose/foundation/text/selection/q5;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 10
    new-instance v3, Landroidx/compose/foundation/text/selection/r5;

    .line 12
    invoke-direct {v3, p0, p1}, Landroidx/compose/foundation/text/selection/r5;-><init>(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;)V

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

.method private static final F(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Lo0/g;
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

.method private static final G(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;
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
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/text/selection/s5;->C(Landroidx/compose/runtime/e5;J)V

    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object p0
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/h;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s5;->t(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/h;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/s5;->A(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Lo0/g;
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

.method public static e(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->I0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s5;->G(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/s5;->w(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/text/selection/s4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/s5;->p(Landroidx/compose/foundation/text/selection/s4;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Landroid/content/Context;Lz/a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/s5;->o(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Landroid/content/Context;Lz/a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s5;->E(Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/e5;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/s5;->D(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/e5;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Lz/a;Landroid/content/Context;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/s5;->n(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Lz/a;Landroid/content/Context;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/h5;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/text/selection/h5;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/foundation/text/contextmenu/modifier/o;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Lz/a;Landroid/content/Context;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 4
    move-result v2

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->t0()Landroidx/compose/ui/text/f;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    move-object v3, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v3, v1

    .line 19
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->f0()Landroidx/compose/ui/text/t4;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 28
    move-result-wide v0

    .line 29
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 32
    move-result-object v4

    .line 33
    const/16 v5, 0x20

    .line 35
    shr-long v5, v0, v5

    .line 37
    long-to-int v5, v5

    .line 38
    invoke-interface {v4, v5}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 41
    move-result v5

    .line 42
    const-wide v6, 0xffffffffL

    .line 47
    and-long/2addr v0, v6

    .line 48
    long-to-int v0, v0

    .line 49
    invoke-interface {v4, v0}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 52
    move-result v0

    .line 53
    invoke-static {v5, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 56
    move-result-wide v0

    .line 57
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 60
    move-result-object v1

    .line 61
    :cond_1
    move-object v4, v1

    .line 62
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->j0()Landroidx/compose/foundation/text/selection/b0;

    .line 65
    move-result-object v5

    .line 66
    new-instance v6, Landroidx/compose/foundation/text/selection/l5;

    .line 68
    invoke-direct {v6, p0, p1, p3}, Landroidx/compose/foundation/text/selection/l5;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Landroid/content/Context;)V

    .line 71
    move-object v0, p2

    .line 72
    move-object v1, p3

    .line 73
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/selection/s0;->f(Lz/a;Landroid/content/Context;ZLjava/lang/CharSequence;Landroidx/compose/ui/text/t4;Landroidx/compose/foundation/text/selection/b0;Lkotlin/jvm/functions/Function1;)V

    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    return-object p0
.end method

.method private static final o(Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;Landroid/content/Context;Lz/a;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual/range {p3 .. p3}, Lz/a;->d()V

    .line 6
    sget-object v4, Landroidx/compose/foundation/text/o6;->Cut:Landroidx/compose/foundation/text/o6;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->y()Z

    .line 11
    move-result v5

    .line 12
    new-instance v6, Landroidx/compose/foundation/text/selection/s5$a;

    .line 14
    const/4 v7, 0x0

    .line 15
    invoke-direct {v6, v0, v7}, Landroidx/compose/foundation/text/selection/s5$a;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 18
    move-object/from16 v2, p1

    .line 20
    move-object/from16 v3, p2

    .line 22
    move-object/from16 v1, p3

    .line 24
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/text/selection/s5;->v(Lz/a;Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function1;)V

    .line 27
    sget-object v11, Landroidx/compose/foundation/text/o6;->Copy:Landroidx/compose/foundation/text/o6;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->x()Z

    .line 32
    move-result v12

    .line 33
    new-instance v13, Landroidx/compose/foundation/text/selection/s5$b;

    .line 35
    invoke-direct {v13, v0, v7}, Landroidx/compose/foundation/text/selection/s5$b;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 38
    move-object/from16 v9, p1

    .line 40
    move-object/from16 v10, p2

    .line 42
    move-object/from16 v8, p3

    .line 44
    invoke-static/range {v8 .. v13}, Landroidx/compose/foundation/text/selection/s5;->v(Lz/a;Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function1;)V

    .line 47
    sget-object v11, Landroidx/compose/foundation/text/o6;->Paste:Landroidx/compose/foundation/text/o6;

    .line 49
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->z()Z

    .line 52
    move-result v12

    .line 53
    new-instance v13, Landroidx/compose/foundation/text/selection/s5$c;

    .line 55
    invoke-direct {v13, v0, v7}, Landroidx/compose/foundation/text/selection/s5$c;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 58
    invoke-static/range {v8 .. v13}, Landroidx/compose/foundation/text/selection/s5;->v(Lz/a;Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function1;)V

    .line 61
    sget-object v3, Landroidx/compose/foundation/text/o6;->SelectAll:Landroidx/compose/foundation/text/o6;

    .line 63
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->A()Z

    .line 66
    move-result v4

    .line 67
    new-instance v5, Landroidx/compose/foundation/text/selection/g5;

    .line 69
    invoke-direct {v5, v0}, Landroidx/compose/foundation/text/selection/g5;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 72
    new-instance v6, Landroidx/compose/foundation/text/selection/j5;

    .line 74
    invoke-direct {v6, v0}, Landroidx/compose/foundation/text/selection/j5;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 77
    move-object/from16 v2, p2

    .line 79
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/text/selection/s5;->s(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 82
    sget-object v10, Landroidx/compose/foundation/text/o6;->Autofill:Landroidx/compose/foundation/text/o6;

    .line 84
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->w()Z

    .line 87
    move-result v11

    .line 88
    new-instance v13, Landroidx/compose/foundation/text/selection/k5;

    .line 90
    invoke-direct {v13, v0}, Landroidx/compose/foundation/text/selection/k5;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 93
    const/16 v14, 0x8

    .line 95
    const/4 v15, 0x0

    .line 96
    const/4 v12, 0x0

    .line 97
    move-object/from16 v9, p2

    .line 99
    move-object/from16 v8, p3

    .line 101
    invoke-static/range {v8 .. v15}, Landroidx/compose/foundation/text/selection/s5;->u(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 104
    invoke-virtual/range {p3 .. p3}, Lz/a;->d()V

    .line 107
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    return-object v0
.end method

.method private static final p(Landroidx/compose/foundation/text/selection/s4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->n0()Z

    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 7
    return p0
.end method

.method private static final q(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->I0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final r(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final s(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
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
    new-instance v0, Landroidx/compose/foundation/text/selection/o5;

    .line 7
    invoke-direct {v0, p5, p4}, Landroidx/compose/foundation/text/selection/o5;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 10
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/compose/foundation/text/h3;->j(Lz/a;Landroid/content/res/Resources;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function1;)V

    .line 13
    return-void
.end method

.method private static final t(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/h;)Lkotlin/Unit;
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

.method static synthetic u(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/s5;->s(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 15
    return-void
.end method

.method private static final v(Lz/a;Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function1;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/a;",
            "Lkotlinx/coroutines/r0;",
            "Landroid/content/Context;",
            "Landroidx/compose/foundation/text/o6;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v5, Landroidx/compose/foundation/text/selection/i5;

    .line 3
    invoke-direct {v5, p1, p5}, Landroidx/compose/foundation/text/selection/i5;-><init>(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function1;)V

    .line 6
    const/16 v6, 0x8

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p2

    .line 12
    move-object v2, p3

    .line 13
    move v3, p4

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/s5;->u(Lz/a;Landroid/content/Context;Landroidx/compose/foundation/text/o6;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 17
    return-void
.end method

.method private static final w(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 3
    new-instance v3, Landroidx/compose/foundation/text/selection/s5$d;

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {v3, p1, v0}, Landroidx/compose/foundation/text/selection/s5$d;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    move-object v0, p0

    .line 13
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method public static final x(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p0    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/s4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->P()Landroidx/compose/ui/platform/h1;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/foundation/internal/a;->b(Landroidx/compose/ui/platform/h1;)Z

    .line 10
    move-result p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final y(Landroidx/compose/foundation/text/selection/s4;Z)Z
    .locals 0
    .param p0    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final z(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/selection/s4;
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
    new-instance v0, Landroidx/compose/foundation/text/selection/p5;

    .line 13
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/selection/p5;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 16
    invoke-static {p0, v2, v0, v1, v2}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
