.class public final Landroidx/compose/runtime/saveable/v;
.super Ljava/lang/Object;
.source "SaveableStateHolder.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,129:1\n1047#2,6:130\n1#3:136\n75#4:137\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n*L\n58#1:130,6\n59#1:137\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/runtime/saveable/n;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/saveable/n;",
        "runtime-saveable"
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
        "SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,129:1\n1047#2,6:130\n1#3:136\n75#4:137\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n*L\n58#1:130,6\n59#1:137\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a()Landroidx/compose/runtime/saveable/t;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/saveable/v;->c()Landroidx/compose/runtime/saveable/t;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/saveable/n;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xaa4
        key = 0xebd1ab
        startOffset = 0x9be
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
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
    const-string v0, "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:57)"

    .line 9
    const v1, 0xebd1ab

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const p1, 0x753e26b5

    .line 19
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 22
    const/4 p1, 0x0

    .line 23
    new-array p1, p1, [Ljava/lang/Object;

    .line 25
    sget-object v0, Landroidx/compose/runtime/saveable/t;->e:Landroidx/compose/runtime/saveable/t$a;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/runtime/saveable/t;->n()Landroidx/compose/runtime/saveable/d0;

    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 40
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    if-ne v1, v2, :cond_1

    .line 46
    new-instance v1, Landroidx/compose/runtime/saveable/u;

    .line 48
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 51
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 54
    :cond_1
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 56
    const/16 v2, 0x180

    .line 58
    invoke-static {p1, v0, v1, p0, v2}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Landroidx/compose/runtime/saveable/t;

    .line 64
    invoke-static {}, Landroidx/compose/runtime/saveable/z;->g()Landroidx/compose/runtime/g6;

    .line 67
    move-result-object v0

    .line 68
    invoke-interface {p0, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroidx/compose/runtime/saveable/w;

    .line 74
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/saveable/t;->t(Landroidx/compose/runtime/saveable/w;)V

    .line 77
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_2

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 89
    :cond_2
    return-object p1
.end method

.method private static final c()Landroidx/compose/runtime/saveable/t;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/saveable/t;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Landroidx/compose/runtime/saveable/t;-><init>(Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    return-object v0
.end method
