.class public final Landroidx/lifecycle/compose/w;
.super Ljava/lang/Object;
.source "LifecycleEffect.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/compose/w$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,719:1\n75#2:720\n75#2:727\n75#2:734\n75#2:741\n75#2:748\n75#2:759\n75#2:766\n75#2:773\n75#2:780\n75#2:787\n75#2:798\n1282#3,6:721\n1282#3,6:728\n1282#3,6:735\n1282#3,6:742\n1282#3,6:753\n1282#3,6:760\n1282#3,6:767\n1282#3,6:774\n1282#3,6:781\n1282#3,6:792\n1282#3,6:799\n85#4,4:749\n85#4,4:788\n85#5:805\n66#6,5:806\n66#6,5:812\n66#6,5:817\n1#7:811\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n54#1:720\n128#1:727\n186#1:734\n249#1:741\n307#1:748\n332#1:759\n446#1:766\n505#1:773\n569#1:780\n628#1:787\n655#1:798\n67#1:721,6\n132#1:728,6\n190#1:735,6\n253#1:742,6\n311#1:753,6\n342#1:760,6\n450#1:767,6\n509#1:774,6\n573#1:781,6\n632#1:792,6\n665#1:799,6\n311#1:749,4\n632#1:788,4\n66#1:805\n76#1:806,5\n357#1:812,5\n680#1:817,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0011\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a<\u0010\u0010\u001a\u00020\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001aF\u0010\u0013\u001a\u00020\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001aP\u0010\u0016\u001a\u00020\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001aJ\u0010\u001a\u001a\u00020\u00052\u0016\u0010\u0019\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\t0\u0018\"\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a2\u0010\u001c\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a8\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000c2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a<\u0010#\u001a\u00020\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008#\u0010\u0011\u001aF\u0010$\u001a\u00020\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008$\u0010\u0014\u001aP\u0010%\u001a\u00020\u00052\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008%\u0010\u0017\u001aJ\u0010&\u001a\u00020\u00052\u0016\u0010\u0019\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\t0\u0018\"\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008&\u0010\u001b\u001a2\u0010\'\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\'\u0010\u001d\u001a8\u0010(\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020!2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b\u00a2\u0006\u0002\u0008\u000eH\u0003\u00a2\u0006\u0004\u0008(\u0010)\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008+\u0010,\"\u0014\u0010/\u001a\u00020*8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008.\u0010,\u00a8\u00061\u00b2\u0006\u0012\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/lifecycle/d0$a;",
        "event",
        "Landroidx/lifecycle/o0;",
        "lifecycleOwner",
        "Lkotlin/Function0;",
        "",
        "onEvent",
        "t",
        "(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V",
        "",
        "key1",
        "Lkotlin/Function1;",
        "Landroidx/lifecycle/compose/a0;",
        "Landroidx/lifecycle/compose/b0;",
        "Lkotlin/ExtensionFunctionType;",
        "effects",
        "N",
        "(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "key2",
        "O",
        "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "key3",
        "P",
        "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "",
        "keys",
        "Q",
        "([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "M",
        "(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "scope",
        "W",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/lifecycle/compose/z;",
        "Landroidx/lifecycle/compose/y;",
        "z",
        "A",
        "B",
        "C",
        "y",
        "I",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V",
        "",
        "a",
        "Ljava/lang/String;",
        "LifecycleStartEffectNoParamError",
        "b",
        "LifecycleResumeEffectNoParamError",
        "currentOnEvent",
        "lifecycle-runtime-compose_release"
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
        "SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,719:1\n75#2:720\n75#2:727\n75#2:734\n75#2:741\n75#2:748\n75#2:759\n75#2:766\n75#2:773\n75#2:780\n75#2:787\n75#2:798\n1282#3,6:721\n1282#3,6:728\n1282#3,6:735\n1282#3,6:742\n1282#3,6:753\n1282#3,6:760\n1282#3,6:767\n1282#3,6:774\n1282#3,6:781\n1282#3,6:792\n1282#3,6:799\n85#4,4:749\n85#4,4:788\n85#5:805\n66#6,5:806\n66#6,5:812\n66#6,5:817\n1#7:811\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n54#1:720\n128#1:727\n186#1:734\n249#1:741\n307#1:748\n332#1:759\n446#1:766\n505#1:773\n569#1:780\n628#1:787\n655#1:798\n67#1:721,6\n132#1:728,6\n190#1:735,6\n253#1:742,6\n311#1:753,6\n342#1:760,6\n450#1:767,6\n509#1:774,6\n573#1:781,6\n632#1:792,6\n665#1:799,6\n311#1:749,4\n632#1:788,4\n66#1:805\n76#1:806,5\n357#1:812,5\n680#1:817,5\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "LifecycleStartEffect must provide one or more \'key\' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."

    sput-object v0, Landroidx/lifecycle/compose/w;->a:Ljava/lang/String;

    const-string v0, "LifecycleResumeEffect must provide one or more \'key\' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."

    sput-object v0, Landroidx/lifecycle/compose/w;->b:Ljava/lang/String;

    return-void
.end method

.method public static final A(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/z;",
            "+",
            "Landroidx/lifecycle/compose/y;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x2cdcfcce

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v1, p6, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v1, p5, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v1, p5, 0x6

    .line 17
    if-nez v1, :cond_2

    .line 19
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, p5

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v1, p5

    .line 31
    :goto_1
    and-int/lit8 v2, p6, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 35
    or-int/lit8 v1, v1, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v2, p5, 0x30

    .line 40
    if-nez v2, :cond_5

    .line 42
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_4

    .line 48
    const/16 v2, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v2, 0x10

    .line 53
    :goto_2
    or-int/2addr v1, v2

    .line 54
    :cond_5
    :goto_3
    and-int/lit16 v2, p5, 0x180

    .line 56
    if-nez v2, :cond_7

    .line 58
    and-int/lit8 v2, p6, 0x4

    .line 60
    if-nez v2, :cond_6

    .line 62
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_6

    .line 68
    const/16 v2, 0x100

    .line 70
    goto :goto_4

    .line 71
    :cond_6
    const/16 v2, 0x80

    .line 73
    :goto_4
    or-int/2addr v1, v2

    .line 74
    :cond_7
    and-int/lit8 v2, p6, 0x8

    .line 76
    if-eqz v2, :cond_8

    .line 78
    or-int/lit16 v1, v1, 0xc00

    .line 80
    goto :goto_6

    .line 81
    :cond_8
    and-int/lit16 v2, p5, 0xc00

    .line 83
    if-nez v2, :cond_a

    .line 85
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_9

    .line 91
    const/16 v2, 0x800

    .line 93
    goto :goto_5

    .line 94
    :cond_9
    const/16 v2, 0x400

    .line 96
    :goto_5
    or-int/2addr v1, v2

    .line 97
    :cond_a
    :goto_6
    and-int/lit16 v2, v1, 0x493

    .line 99
    const/16 v3, 0x492

    .line 101
    if-eq v2, v3, :cond_b

    .line 103
    const/4 v2, 0x1

    .line 104
    goto :goto_7

    .line 105
    :cond_b
    const/4 v2, 0x0

    .line 106
    :goto_7
    and-int/lit8 v3, v1, 0x1

    .line 108
    invoke-interface {p4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_13

    .line 114
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->u0()V

    .line 117
    and-int/lit8 v2, p5, 0x1

    .line 119
    if-eqz v2, :cond_d

    .line 121
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->H()Z

    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_c

    .line 127
    goto :goto_9

    .line 128
    :cond_c
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 131
    and-int/lit8 v2, p6, 0x4

    .line 133
    if-eqz v2, :cond_e

    .line 135
    :goto_8
    and-int/lit16 v1, v1, -0x381

    .line 137
    goto :goto_a

    .line 138
    :cond_d
    :goto_9
    and-int/lit8 v2, p6, 0x4

    .line 140
    if-eqz v2, :cond_e

    .line 142
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 145
    move-result-object p2

    .line 146
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Landroidx/lifecycle/o0;

    .line 152
    goto :goto_8

    .line 153
    :cond_e
    :goto_a
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->i0()V

    .line 156
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_f

    .line 162
    const/4 v2, -0x1

    .line 163
    const-string v3, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:506)"

    .line 165
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 168
    :cond_f
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 171
    move-result v0

    .line 172
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 175
    move-result v2

    .line 176
    or-int/2addr v0, v2

    .line 177
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 180
    move-result v2

    .line 181
    or-int/2addr v0, v2

    .line 182
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 185
    move-result-object v2

    .line 186
    if-nez v0, :cond_10

    .line 188
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 190
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 193
    move-result-object v0

    .line 194
    if-ne v2, v0, :cond_11

    .line 196
    :cond_10
    new-instance v2, Landroidx/lifecycle/compose/z;

    .line 198
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 201
    move-result-object v0

    .line 202
    invoke-direct {v2, v0}, Landroidx/lifecycle/compose/z;-><init>(Landroidx/lifecycle/d0;)V

    .line 205
    invoke-interface {p4, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 208
    :cond_11
    check-cast v2, Landroidx/lifecycle/compose/z;

    .line 210
    shr-int/lit8 v0, v1, 0x6

    .line 212
    and-int/lit8 v0, v0, 0xe

    .line 214
    shr-int/lit8 v1, v1, 0x3

    .line 216
    and-int/lit16 v1, v1, 0x380

    .line 218
    or-int/2addr v0, v1

    .line 219
    invoke-static {p2, v2, p3, p4, v0}, Landroidx/lifecycle/compose/w;->I(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 222
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_12

    .line 228
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 231
    :cond_12
    :goto_b
    move-object v4, p2

    .line 232
    goto :goto_c

    .line 233
    :cond_13
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 236
    goto :goto_b

    .line 237
    :goto_c
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 240
    move-result-object p2

    .line 241
    if-eqz p2, :cond_14

    .line 243
    new-instance v1, Landroidx/lifecycle/compose/q;

    .line 245
    move-object v2, p0

    .line 246
    move-object v3, p1

    .line 247
    move-object v5, p3

    .line 248
    move v6, p5

    .line 249
    move v7, p6

    .line 250
    invoke-direct/range {v1 .. v7}, Landroidx/lifecycle/compose/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 253
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 255
    invoke-virtual {p2, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 258
    :cond_14
    return-void
.end method

.method public static final B(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/z;",
            "+",
            "Landroidx/lifecycle/compose/y;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x1cf6e252

    .line 4
    invoke-interface {p5, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v1

    .line 8
    and-int/lit8 v2, p7, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 12
    or-int/lit8 v2, p6, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p6, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {v1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p6

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p6

    .line 31
    :goto_1
    and-int/lit8 v3, p7, 0x2

    .line 33
    if-eqz v3, :cond_3

    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v3, p6, 0x30

    .line 40
    if-nez v3, :cond_5

    .line 42
    invoke-interface {v1, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_4

    .line 48
    const/16 v3, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v3, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v3

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v3, p7, 0x4

    .line 56
    if-eqz v3, :cond_6

    .line 58
    or-int/lit16 v2, v2, 0x180

    .line 60
    goto :goto_5

    .line 61
    :cond_6
    and-int/lit16 v3, p6, 0x180

    .line 63
    if-nez v3, :cond_8

    .line 65
    invoke-interface {v1, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_7

    .line 71
    const/16 v3, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_7
    const/16 v3, 0x80

    .line 76
    :goto_4
    or-int/2addr v2, v3

    .line 77
    :cond_8
    :goto_5
    and-int/lit16 v3, p6, 0xc00

    .line 79
    if-nez v3, :cond_a

    .line 81
    and-int/lit8 v3, p7, 0x8

    .line 83
    if-nez v3, :cond_9

    .line 85
    invoke-interface {v1, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_9

    .line 91
    const/16 v3, 0x800

    .line 93
    goto :goto_6

    .line 94
    :cond_9
    const/16 v3, 0x400

    .line 96
    :goto_6
    or-int/2addr v2, v3

    .line 97
    :cond_a
    and-int/lit8 v3, p7, 0x10

    .line 99
    if-eqz v3, :cond_b

    .line 101
    or-int/lit16 v2, v2, 0x6000

    .line 103
    goto :goto_8

    .line 104
    :cond_b
    and-int/lit16 v3, p6, 0x6000

    .line 106
    if-nez v3, :cond_d

    .line 108
    invoke-interface {v1, p4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_c

    .line 114
    const/16 v3, 0x4000

    .line 116
    goto :goto_7

    .line 117
    :cond_c
    const/16 v3, 0x2000

    .line 119
    :goto_7
    or-int/2addr v2, v3

    .line 120
    :cond_d
    :goto_8
    and-int/lit16 v3, v2, 0x2493

    .line 122
    const/16 v4, 0x2492

    .line 124
    if-eq v3, v4, :cond_e

    .line 126
    const/4 v3, 0x1

    .line 127
    goto :goto_9

    .line 128
    :cond_e
    const/4 v3, 0x0

    .line 129
    :goto_9
    and-int/lit8 v4, v2, 0x1

    .line 131
    invoke-interface {v1, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_16

    .line 137
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 140
    and-int/lit8 v3, p6, 0x1

    .line 142
    if-eqz v3, :cond_10

    .line 144
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_f

    .line 150
    goto :goto_b

    .line 151
    :cond_f
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 154
    and-int/lit8 v3, p7, 0x8

    .line 156
    if-eqz v3, :cond_11

    .line 158
    :goto_a
    and-int/lit16 v2, v2, -0x1c01

    .line 160
    goto :goto_c

    .line 161
    :cond_10
    :goto_b
    and-int/lit8 v3, p7, 0x8

    .line 163
    if-eqz v3, :cond_11

    .line 165
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 168
    move-result-object p3

    .line 169
    invoke-interface {v1, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 172
    move-result-object p3

    .line 173
    check-cast p3, Landroidx/lifecycle/o0;

    .line 175
    goto :goto_a

    .line 176
    :cond_11
    :goto_c
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 179
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 182
    move-result v3

    .line 183
    if-eqz v3, :cond_12

    .line 185
    const/4 v3, -0x1

    .line 186
    const-string v4, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:570)"

    .line 188
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 191
    :cond_12
    invoke-interface {v1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 194
    move-result v0

    .line 195
    invoke-interface {v1, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 198
    move-result v3

    .line 199
    or-int/2addr v0, v3

    .line 200
    invoke-interface {v1, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 203
    move-result v3

    .line 204
    or-int/2addr v0, v3

    .line 205
    invoke-interface {v1, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 208
    move-result v3

    .line 209
    or-int/2addr v0, v3

    .line 210
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 213
    move-result-object v3

    .line 214
    if-nez v0, :cond_13

    .line 216
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 218
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 221
    move-result-object v0

    .line 222
    if-ne v3, v0, :cond_14

    .line 224
    :cond_13
    new-instance v3, Landroidx/lifecycle/compose/z;

    .line 226
    invoke-interface {p3}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 229
    move-result-object v0

    .line 230
    invoke-direct {v3, v0}, Landroidx/lifecycle/compose/z;-><init>(Landroidx/lifecycle/d0;)V

    .line 233
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 236
    :cond_14
    check-cast v3, Landroidx/lifecycle/compose/z;

    .line 238
    shr-int/lit8 v0, v2, 0x9

    .line 240
    and-int/lit8 v0, v0, 0xe

    .line 242
    shr-int/lit8 v2, v2, 0x6

    .line 244
    and-int/lit16 v2, v2, 0x380

    .line 246
    or-int/2addr v0, v2

    .line 247
    invoke-static {p3, v3, p4, v1, v0}, Landroidx/lifecycle/compose/w;->I(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 250
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_15

    .line 256
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 259
    :cond_15
    :goto_d
    move-object v4, p3

    .line 260
    goto :goto_e

    .line 261
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 264
    goto :goto_d

    .line 265
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 268
    move-result-object p3

    .line 269
    if-eqz p3, :cond_17

    .line 271
    new-instance v0, Landroidx/lifecycle/compose/o;

    .line 273
    move-object v1, p0

    .line 274
    move-object v2, p1

    .line 275
    move-object v3, p2

    .line 276
    move-object v5, p4

    .line 277
    move v6, p6

    .line 278
    move v7, p7

    .line 279
    invoke-direct/range {v0 .. v7}, Landroidx/lifecycle/compose/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 282
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 284
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 287
    :cond_17
    return-void
.end method

.method public static final C([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p0    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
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
            "([",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/z;",
            "+",
            "Landroidx/lifecycle/compose/y;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x2e98a9df

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x30

    .line 10
    if-nez v1, :cond_1

    .line 12
    and-int/lit8 v1, p5, 0x2

    .line 14
    if-nez v1, :cond_0

    .line 16
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    const/16 v1, 0x20

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v1, 0x10

    .line 27
    :goto_0
    or-int/2addr v1, p4

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, p4

    .line 30
    :goto_1
    and-int/lit8 v2, p5, 0x4

    .line 32
    if-eqz v2, :cond_2

    .line 34
    or-int/lit16 v1, v1, 0x180

    .line 36
    goto :goto_3

    .line 37
    :cond_2
    and-int/lit16 v2, p4, 0x180

    .line 39
    if-nez v2, :cond_4

    .line 41
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/16 v2, 0x100

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/16 v2, 0x80

    .line 52
    :goto_2
    or-int/2addr v1, v2

    .line 53
    :cond_4
    :goto_3
    array-length v2, p0

    .line 54
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    move-result-object v2

    .line 58
    const v3, 0x14ea5832

    .line 61
    invoke-interface {p3, v3, v2}, Landroidx/compose/runtime/h0;->v0(ILjava/lang/Object;)V

    .line 64
    array-length v2, p0

    .line 65
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 68
    move-result v2

    .line 69
    const/4 v3, 0x4

    .line 70
    const/4 v4, 0x0

    .line 71
    if-eqz v2, :cond_5

    .line 73
    move v2, v3

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move v2, v4

    .line 76
    :goto_4
    or-int/2addr v1, v2

    .line 77
    array-length v2, p0

    .line 78
    move v5, v4

    .line 79
    :goto_5
    if-ge v5, v2, :cond_7

    .line 81
    aget-object v6, p0, v5

    .line 83
    invoke-interface {p3, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_6

    .line 89
    move v6, v3

    .line 90
    goto :goto_6

    .line 91
    :cond_6
    move v6, v4

    .line 92
    :goto_6
    or-int/2addr v1, v6

    .line 93
    add-int/lit8 v5, v5, 0x1

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E0()V

    .line 99
    and-int/lit8 v2, v1, 0xe

    .line 101
    if-nez v2, :cond_8

    .line 103
    or-int/lit8 v1, v1, 0x2

    .line 105
    :cond_8
    and-int/lit16 v2, v1, 0x93

    .line 107
    const/16 v3, 0x92

    .line 109
    if-eq v2, v3, :cond_9

    .line 111
    const/4 v2, 0x1

    .line 112
    goto :goto_7

    .line 113
    :cond_9
    move v2, v4

    .line 114
    :goto_7
    and-int/lit8 v3, v1, 0x1

    .line 116
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_12

    .line 122
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u0()V

    .line 125
    and-int/lit8 v2, p4, 0x1

    .line 127
    if-eqz v2, :cond_b

    .line 129
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->H()Z

    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_a

    .line 135
    goto :goto_9

    .line 136
    :cond_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 139
    and-int/lit8 v2, p5, 0x2

    .line 141
    if-eqz v2, :cond_c

    .line 143
    :goto_8
    and-int/lit8 v1, v1, -0x71

    .line 145
    goto :goto_a

    .line 146
    :cond_b
    :goto_9
    and-int/lit8 v2, p5, 0x2

    .line 148
    if-eqz v2, :cond_c

    .line 150
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 153
    move-result-object p1

    .line 154
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Landroidx/lifecycle/o0;

    .line 160
    goto :goto_8

    .line 161
    :cond_c
    :goto_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->i0()V

    .line 164
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_d

    .line 170
    const/4 v2, -0x1

    .line 171
    const-string v3, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:629)"

    .line 173
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 176
    :cond_d
    new-instance v0, Lkotlin/jvm/internal/SpreadBuilder;

    .line 178
    const/4 v2, 0x2

    .line 179
    invoke-direct {v0, v2}, Lkotlin/jvm/internal/SpreadBuilder;-><init>(I)V

    .line 182
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/SpreadBuilder;->b(Ljava/lang/Object;)V

    .line 185
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/SpreadBuilder;->a(Ljava/lang/Object;)V

    .line 188
    invoke-virtual {v0}, Lkotlin/jvm/internal/SpreadBuilder;->c()I

    .line 191
    move-result v2

    .line 192
    new-array v2, v2, [Ljava/lang/Object;

    .line 194
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/SpreadBuilder;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 197
    move-result-object v0

    .line 198
    array-length v2, v0

    .line 199
    move v3, v4

    .line 200
    :goto_b
    if-ge v4, v2, :cond_e

    .line 202
    aget-object v5, v0, v4

    .line 204
    invoke-interface {p3, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 207
    move-result v5

    .line 208
    or-int/2addr v3, v5

    .line 209
    add-int/lit8 v4, v4, 0x1

    .line 211
    goto :goto_b

    .line 212
    :cond_e
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 215
    move-result-object v0

    .line 216
    if-nez v3, :cond_f

    .line 218
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 220
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 223
    move-result-object v2

    .line 224
    if-ne v0, v2, :cond_10

    .line 226
    :cond_f
    new-instance v0, Landroidx/lifecycle/compose/z;

    .line 228
    invoke-interface {p1}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 231
    move-result-object v2

    .line 232
    invoke-direct {v0, v2}, Landroidx/lifecycle/compose/z;-><init>(Landroidx/lifecycle/d0;)V

    .line 235
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 238
    :cond_10
    check-cast v0, Landroidx/lifecycle/compose/z;

    .line 240
    shr-int/lit8 v2, v1, 0x3

    .line 242
    and-int/lit8 v2, v2, 0xe

    .line 244
    and-int/lit16 v1, v1, 0x380

    .line 246
    or-int/2addr v1, v2

    .line 247
    invoke-static {p1, v0, p2, p3, v1}, Landroidx/lifecycle/compose/w;->I(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 250
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_11

    .line 256
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 259
    :cond_11
    :goto_c
    move-object v3, p1

    .line 260
    goto :goto_d

    .line 261
    :cond_12
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 264
    goto :goto_c

    .line 265
    :goto_d
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 268
    move-result-object p1

    .line 269
    if-eqz p1, :cond_13

    .line 271
    new-instance v1, Landroidx/lifecycle/compose/j;

    .line 273
    move-object v2, p0

    .line 274
    move-object v4, p2

    .line 275
    move v5, p4

    .line 276
    move v6, p5

    .line 277
    invoke-direct/range {v1 .. v6}, Landroidx/lifecycle/compose/j;-><init>([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 280
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 282
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 285
    :cond_13
    return-void
.end method

.method private static final D(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/lifecycle/compose/w;->z(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final E(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/lifecycle/compose/w;->A(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final F(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/lifecycle/compose/w;->B(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private static final G([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/lifecycle/compose/w;->C([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final H(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/lifecycle/compose/w;->y(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final I(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Landroidx/lifecycle/compose/z;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/z;",
            "+",
            "Landroidx/lifecycle/compose/y;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x366893c6

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    const/16 v3, 0x100

    .line 44
    if-nez v2, :cond_5

    .line 46
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_4

    .line 52
    move v2, v3

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v2, 0x80

    .line 56
    :goto_3
    or-int/2addr v1, v2

    .line 57
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 59
    const/4 v4, 0x1

    .line 60
    const/16 v5, 0x92

    .line 62
    const/4 v6, 0x0

    .line 63
    if-eq v2, v5, :cond_6

    .line 65
    move v2, v4

    .line 66
    goto :goto_4

    .line 67
    :cond_6
    move v2, v6

    .line 68
    :goto_4
    and-int/lit8 v5, v1, 0x1

    .line 70
    invoke-interface {p3, v2, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_b

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_7

    .line 82
    const/4 v2, -0x1

    .line 83
    const-string v5, "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:663)"

    .line 85
    invoke-static {v0, v1, v2, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 88
    :cond_7
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result v0

    .line 92
    and-int/lit16 v2, v1, 0x380

    .line 94
    if-ne v2, v3, :cond_8

    .line 96
    goto :goto_5

    .line 97
    :cond_8
    move v4, v6

    .line 98
    :goto_5
    or-int/2addr v0, v4

    .line 99
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 102
    move-result v2

    .line 103
    or-int/2addr v0, v2

    .line 104
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    if-nez v0, :cond_9

    .line 110
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 112
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 115
    move-result-object v0

    .line 116
    if-ne v2, v0, :cond_a

    .line 118
    :cond_9
    new-instance v2, Landroidx/lifecycle/compose/u;

    .line 120
    invoke-direct {v2, p0, p1, p2}, Landroidx/lifecycle/compose/u;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;)V

    .line 123
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 126
    :cond_a
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 128
    and-int/lit8 v0, v1, 0x7e

    .line 130
    invoke-static {p0, p1, v2, p3, v0}, Landroidx/compose/runtime/y1;->c(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 133
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_c

    .line 139
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 142
    goto :goto_6

    .line 143
    :cond_b
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 146
    :cond_c
    :goto_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 149
    move-result-object p3

    .line 150
    if-eqz p3, :cond_d

    .line 152
    new-instance v0, Landroidx/lifecycle/compose/v;

    .line 154
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/lifecycle/compose/v;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;I)V

    .line 157
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 159
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 162
    :cond_d
    return-void
.end method

.method private static final J(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 1

    .prologue
    .line 1
    new-instance p3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {p3}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    new-instance v0, Landroidx/lifecycle/compose/p;

    .line 8
    invoke-direct {v0, p1, p3, p2}, Landroidx/lifecycle/compose/p;-><init>(Landroidx/lifecycle/compose/z;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-interface {p0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, v0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 18
    new-instance p1, Landroidx/lifecycle/compose/w$b;

    .line 20
    invoke-direct {p1, p0, v0, p3}, Landroidx/lifecycle/compose/w$b;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/j0;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 23
    return-object p1
.end method

.method private static final K(Landroidx/lifecycle/compose/z;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    sget-object p3, Landroidx/lifecycle/compose/w$d;->a:[I

    .line 3
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p4

    .line 7
    aget p3, p3, p4

    .line 9
    const/4 p4, 0x3

    .line 10
    if-eq p3, p4, :cond_2

    .line 12
    const/4 p0, 0x4

    .line 13
    if-eq p3, p0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 18
    check-cast p0, Landroidx/lifecycle/compose/y;

    .line 20
    if-eqz p0, :cond_1

    .line 22
    invoke-interface {p0}, Landroidx/lifecycle/compose/y;->a()V

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 28
    return-void

    .line 29
    :cond_2
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object p0

    .line 33
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 35
    return-void
.end method

.method private static final L(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/lifecycle/compose/w;->I(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final M(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 4
    .param p0    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/a0;",
            "+",
            "Landroidx/lifecycle/compose/b0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "LifecycleStartEffect must provide one or more \'key\' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."
    .end annotation

    .prologue
    .line 1
    const v0, -0x307448f

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p3, 0x1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    move v3, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    invoke-interface {p2, v3, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_5

    .line 22
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u0()V

    .line 25
    if-eqz v1, :cond_2

    .line 27
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->H()Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 37
    and-int/lit8 p0, p4, 0x1

    .line 39
    if-eqz p0, :cond_3

    .line 41
    :goto_1
    and-int/lit8 p3, p3, -0xf

    .line 43
    goto :goto_3

    .line 44
    :cond_2
    :goto_2
    and-int/lit8 p0, p4, 0x1

    .line 46
    if-eqz p0, :cond_3

    .line 48
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Landroidx/lifecycle/o0;

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    :goto_3
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->i0()V

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_4

    .line 68
    const/4 p0, -0x1

    .line 69
    const-string p1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:333)"

    .line 71
    invoke-static {v0, p3, p0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 74
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 76
    const-string p1, "LifecycleStartEffect must provide one or more \'key\' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."

    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    throw p0

    .line 82
    :cond_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 85
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 88
    move-result-object p2

    .line 89
    if-eqz p2, :cond_6

    .line 91
    new-instance v0, Landroidx/lifecycle/compose/e;

    .line 93
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/lifecycle/compose/e;-><init>(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 96
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 98
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 101
    :cond_6
    return-void
.end method

.method public static final N(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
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
            "(",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/a0;",
            "+",
            "Landroidx/lifecycle/compose/b0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x53f12d2f

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v1, p4, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v1, p4, 0x6

    .line 17
    if-nez v1, :cond_2

    .line 19
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, p4

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v1, p4

    .line 31
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 33
    if-nez v2, :cond_4

    .line 35
    and-int/lit8 v2, p5, 0x2

    .line 37
    if-nez v2, :cond_3

    .line 39
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 45
    const/16 v2, 0x20

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/16 v2, 0x10

    .line 50
    :goto_2
    or-int/2addr v1, v2

    .line 51
    :cond_4
    and-int/lit8 v2, p5, 0x4

    .line 53
    if-eqz v2, :cond_5

    .line 55
    or-int/lit16 v1, v1, 0x180

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit16 v2, p4, 0x180

    .line 60
    if-nez v2, :cond_7

    .line 62
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_6

    .line 68
    const/16 v2, 0x100

    .line 70
    goto :goto_3

    .line 71
    :cond_6
    const/16 v2, 0x80

    .line 73
    :goto_3
    or-int/2addr v1, v2

    .line 74
    :cond_7
    :goto_4
    and-int/lit16 v2, v1, 0x93

    .line 76
    const/16 v3, 0x92

    .line 78
    if-eq v2, v3, :cond_8

    .line 80
    const/4 v2, 0x1

    .line 81
    goto :goto_5

    .line 82
    :cond_8
    const/4 v2, 0x0

    .line 83
    :goto_5
    and-int/lit8 v3, v1, 0x1

    .line 85
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_10

    .line 91
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u0()V

    .line 94
    and-int/lit8 v2, p4, 0x1

    .line 96
    if-eqz v2, :cond_a

    .line 98
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->H()Z

    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_9

    .line 104
    goto :goto_7

    .line 105
    :cond_9
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 108
    and-int/lit8 v2, p5, 0x2

    .line 110
    if-eqz v2, :cond_b

    .line 112
    :goto_6
    and-int/lit8 v1, v1, -0x71

    .line 114
    goto :goto_8

    .line 115
    :cond_a
    :goto_7
    and-int/lit8 v2, p5, 0x2

    .line 117
    if-eqz v2, :cond_b

    .line 119
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 122
    move-result-object p1

    .line 123
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Landroidx/lifecycle/o0;

    .line 129
    goto :goto_6

    .line 130
    :cond_b
    :goto_8
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->i0()V

    .line 133
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_c

    .line 139
    const/4 v2, -0x1

    .line 140
    const-string v3, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:129)"

    .line 142
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 145
    :cond_c
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 148
    move-result v0

    .line 149
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 152
    move-result v2

    .line 153
    or-int/2addr v0, v2

    .line 154
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 157
    move-result-object v2

    .line 158
    if-nez v0, :cond_d

    .line 160
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 162
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 165
    move-result-object v0

    .line 166
    if-ne v2, v0, :cond_e

    .line 168
    :cond_d
    new-instance v2, Landroidx/lifecycle/compose/a0;

    .line 170
    invoke-interface {p1}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 173
    move-result-object v0

    .line 174
    invoke-direct {v2, v0}, Landroidx/lifecycle/compose/a0;-><init>(Landroidx/lifecycle/d0;)V

    .line 177
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 180
    :cond_e
    check-cast v2, Landroidx/lifecycle/compose/a0;

    .line 182
    shr-int/lit8 v0, v1, 0x3

    .line 184
    and-int/lit8 v0, v0, 0xe

    .line 186
    and-int/lit16 v1, v1, 0x380

    .line 188
    or-int/2addr v0, v1

    .line 189
    invoke-static {p1, v2, p2, p3, v0}, Landroidx/lifecycle/compose/w;->W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 192
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_f

    .line 198
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 201
    :cond_f
    :goto_9
    move-object v3, p1

    .line 202
    goto :goto_a

    .line 203
    :cond_10
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 206
    goto :goto_9

    .line 207
    :goto_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 210
    move-result-object p1

    .line 211
    if-eqz p1, :cond_11

    .line 213
    new-instance v1, Landroidx/lifecycle/compose/d;

    .line 215
    move-object v2, p0

    .line 216
    move-object v4, p2

    .line 217
    move v5, p4

    .line 218
    move v6, p5

    .line 219
    invoke-direct/range {v1 .. v6}, Landroidx/lifecycle/compose/d;-><init>(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 222
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 224
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 227
    :cond_11
    return-void
.end method

.method public static final O(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/a0;",
            "+",
            "Landroidx/lifecycle/compose/b0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x298a3a31

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v1, p6, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v1, p5, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v1, p5, 0x6

    .line 17
    if-nez v1, :cond_2

    .line 19
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, p5

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v1, p5

    .line 31
    :goto_1
    and-int/lit8 v2, p6, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 35
    or-int/lit8 v1, v1, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v2, p5, 0x30

    .line 40
    if-nez v2, :cond_5

    .line 42
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_4

    .line 48
    const/16 v2, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v2, 0x10

    .line 53
    :goto_2
    or-int/2addr v1, v2

    .line 54
    :cond_5
    :goto_3
    and-int/lit16 v2, p5, 0x180

    .line 56
    if-nez v2, :cond_7

    .line 58
    and-int/lit8 v2, p6, 0x4

    .line 60
    if-nez v2, :cond_6

    .line 62
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_6

    .line 68
    const/16 v2, 0x100

    .line 70
    goto :goto_4

    .line 71
    :cond_6
    const/16 v2, 0x80

    .line 73
    :goto_4
    or-int/2addr v1, v2

    .line 74
    :cond_7
    and-int/lit8 v2, p6, 0x8

    .line 76
    if-eqz v2, :cond_8

    .line 78
    or-int/lit16 v1, v1, 0xc00

    .line 80
    goto :goto_6

    .line 81
    :cond_8
    and-int/lit16 v2, p5, 0xc00

    .line 83
    if-nez v2, :cond_a

    .line 85
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_9

    .line 91
    const/16 v2, 0x800

    .line 93
    goto :goto_5

    .line 94
    :cond_9
    const/16 v2, 0x400

    .line 96
    :goto_5
    or-int/2addr v1, v2

    .line 97
    :cond_a
    :goto_6
    and-int/lit16 v2, v1, 0x493

    .line 99
    const/16 v3, 0x492

    .line 101
    if-eq v2, v3, :cond_b

    .line 103
    const/4 v2, 0x1

    .line 104
    goto :goto_7

    .line 105
    :cond_b
    const/4 v2, 0x0

    .line 106
    :goto_7
    and-int/lit8 v3, v1, 0x1

    .line 108
    invoke-interface {p4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_13

    .line 114
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->u0()V

    .line 117
    and-int/lit8 v2, p5, 0x1

    .line 119
    if-eqz v2, :cond_d

    .line 121
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->H()Z

    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_c

    .line 127
    goto :goto_9

    .line 128
    :cond_c
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 131
    and-int/lit8 v2, p6, 0x4

    .line 133
    if-eqz v2, :cond_e

    .line 135
    :goto_8
    and-int/lit16 v1, v1, -0x381

    .line 137
    goto :goto_a

    .line 138
    :cond_d
    :goto_9
    and-int/lit8 v2, p6, 0x4

    .line 140
    if-eqz v2, :cond_e

    .line 142
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 145
    move-result-object p2

    .line 146
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Landroidx/lifecycle/o0;

    .line 152
    goto :goto_8

    .line 153
    :cond_e
    :goto_a
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->i0()V

    .line 156
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_f

    .line 162
    const/4 v2, -0x1

    .line 163
    const-string v3, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:187)"

    .line 165
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 168
    :cond_f
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 171
    move-result v0

    .line 172
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 175
    move-result v2

    .line 176
    or-int/2addr v0, v2

    .line 177
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 180
    move-result v2

    .line 181
    or-int/2addr v0, v2

    .line 182
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 185
    move-result-object v2

    .line 186
    if-nez v0, :cond_10

    .line 188
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 190
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 193
    move-result-object v0

    .line 194
    if-ne v2, v0, :cond_11

    .line 196
    :cond_10
    new-instance v2, Landroidx/lifecycle/compose/a0;

    .line 198
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 201
    move-result-object v0

    .line 202
    invoke-direct {v2, v0}, Landroidx/lifecycle/compose/a0;-><init>(Landroidx/lifecycle/d0;)V

    .line 205
    invoke-interface {p4, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 208
    :cond_11
    check-cast v2, Landroidx/lifecycle/compose/a0;

    .line 210
    shr-int/lit8 v0, v1, 0x6

    .line 212
    and-int/lit8 v0, v0, 0xe

    .line 214
    shr-int/lit8 v1, v1, 0x3

    .line 216
    and-int/lit16 v1, v1, 0x380

    .line 218
    or-int/2addr v0, v1

    .line 219
    invoke-static {p2, v2, p3, p4, v0}, Landroidx/lifecycle/compose/w;->W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 222
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_12

    .line 228
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 231
    :cond_12
    :goto_b
    move-object v4, p2

    .line 232
    goto :goto_c

    .line 233
    :cond_13
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 236
    goto :goto_b

    .line 237
    :goto_c
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 240
    move-result-object p2

    .line 241
    if-eqz p2, :cond_14

    .line 243
    new-instance v1, Landroidx/lifecycle/compose/n;

    .line 245
    move-object v2, p0

    .line 246
    move-object v3, p1

    .line 247
    move-object v5, p3

    .line 248
    move v6, p5

    .line 249
    move v7, p6

    .line 250
    invoke-direct/range {v1 .. v7}, Landroidx/lifecycle/compose/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 253
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 255
    invoke-virtual {p2, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 258
    :cond_14
    return-void
.end method

.method public static final P(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/a0;",
            "+",
            "Landroidx/lifecycle/compose/b0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x2242f191

    .line 4
    invoke-interface {p5, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v1

    .line 8
    and-int/lit8 v2, p7, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 12
    or-int/lit8 v2, p6, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p6, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {v1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p6

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p6

    .line 31
    :goto_1
    and-int/lit8 v3, p7, 0x2

    .line 33
    if-eqz v3, :cond_3

    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v3, p6, 0x30

    .line 40
    if-nez v3, :cond_5

    .line 42
    invoke-interface {v1, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_4

    .line 48
    const/16 v3, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v3, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v3

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v3, p7, 0x4

    .line 56
    if-eqz v3, :cond_6

    .line 58
    or-int/lit16 v2, v2, 0x180

    .line 60
    goto :goto_5

    .line 61
    :cond_6
    and-int/lit16 v3, p6, 0x180

    .line 63
    if-nez v3, :cond_8

    .line 65
    invoke-interface {v1, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_7

    .line 71
    const/16 v3, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_7
    const/16 v3, 0x80

    .line 76
    :goto_4
    or-int/2addr v2, v3

    .line 77
    :cond_8
    :goto_5
    and-int/lit16 v3, p6, 0xc00

    .line 79
    if-nez v3, :cond_a

    .line 81
    and-int/lit8 v3, p7, 0x8

    .line 83
    if-nez v3, :cond_9

    .line 85
    invoke-interface {v1, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_9

    .line 91
    const/16 v3, 0x800

    .line 93
    goto :goto_6

    .line 94
    :cond_9
    const/16 v3, 0x400

    .line 96
    :goto_6
    or-int/2addr v2, v3

    .line 97
    :cond_a
    and-int/lit8 v3, p7, 0x10

    .line 99
    if-eqz v3, :cond_b

    .line 101
    or-int/lit16 v2, v2, 0x6000

    .line 103
    goto :goto_8

    .line 104
    :cond_b
    and-int/lit16 v3, p6, 0x6000

    .line 106
    if-nez v3, :cond_d

    .line 108
    invoke-interface {v1, p4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_c

    .line 114
    const/16 v3, 0x4000

    .line 116
    goto :goto_7

    .line 117
    :cond_c
    const/16 v3, 0x2000

    .line 119
    :goto_7
    or-int/2addr v2, v3

    .line 120
    :cond_d
    :goto_8
    and-int/lit16 v3, v2, 0x2493

    .line 122
    const/16 v4, 0x2492

    .line 124
    if-eq v3, v4, :cond_e

    .line 126
    const/4 v3, 0x1

    .line 127
    goto :goto_9

    .line 128
    :cond_e
    const/4 v3, 0x0

    .line 129
    :goto_9
    and-int/lit8 v4, v2, 0x1

    .line 131
    invoke-interface {v1, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_16

    .line 137
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 140
    and-int/lit8 v3, p6, 0x1

    .line 142
    if-eqz v3, :cond_10

    .line 144
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_f

    .line 150
    goto :goto_b

    .line 151
    :cond_f
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 154
    and-int/lit8 v3, p7, 0x8

    .line 156
    if-eqz v3, :cond_11

    .line 158
    :goto_a
    and-int/lit16 v2, v2, -0x1c01

    .line 160
    goto :goto_c

    .line 161
    :cond_10
    :goto_b
    and-int/lit8 v3, p7, 0x8

    .line 163
    if-eqz v3, :cond_11

    .line 165
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 168
    move-result-object p3

    .line 169
    invoke-interface {v1, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 172
    move-result-object p3

    .line 173
    check-cast p3, Landroidx/lifecycle/o0;

    .line 175
    goto :goto_a

    .line 176
    :cond_11
    :goto_c
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 179
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 182
    move-result v3

    .line 183
    if-eqz v3, :cond_12

    .line 185
    const/4 v3, -0x1

    .line 186
    const-string v4, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:250)"

    .line 188
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 191
    :cond_12
    invoke-interface {v1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 194
    move-result v0

    .line 195
    invoke-interface {v1, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 198
    move-result v3

    .line 199
    or-int/2addr v0, v3

    .line 200
    invoke-interface {v1, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 203
    move-result v3

    .line 204
    or-int/2addr v0, v3

    .line 205
    invoke-interface {v1, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 208
    move-result v3

    .line 209
    or-int/2addr v0, v3

    .line 210
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 213
    move-result-object v3

    .line 214
    if-nez v0, :cond_13

    .line 216
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 218
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 221
    move-result-object v0

    .line 222
    if-ne v3, v0, :cond_14

    .line 224
    :cond_13
    new-instance v3, Landroidx/lifecycle/compose/a0;

    .line 226
    invoke-interface {p3}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 229
    move-result-object v0

    .line 230
    invoke-direct {v3, v0}, Landroidx/lifecycle/compose/a0;-><init>(Landroidx/lifecycle/d0;)V

    .line 233
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 236
    :cond_14
    check-cast v3, Landroidx/lifecycle/compose/a0;

    .line 238
    shr-int/lit8 v0, v2, 0x9

    .line 240
    and-int/lit8 v0, v0, 0xe

    .line 242
    shr-int/lit8 v2, v2, 0x6

    .line 244
    and-int/lit16 v2, v2, 0x380

    .line 246
    or-int/2addr v0, v2

    .line 247
    invoke-static {p3, v3, p4, v1, v0}, Landroidx/lifecycle/compose/w;->W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 250
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_15

    .line 256
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 259
    :cond_15
    :goto_d
    move-object v4, p3

    .line 260
    goto :goto_e

    .line 261
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 264
    goto :goto_d

    .line 265
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 268
    move-result-object p3

    .line 269
    if-eqz p3, :cond_17

    .line 271
    new-instance v0, Landroidx/lifecycle/compose/s;

    .line 273
    move-object v1, p0

    .line 274
    move-object v2, p1

    .line 275
    move-object v3, p2

    .line 276
    move-object v5, p4

    .line 277
    move v6, p6

    .line 278
    move v7, p7

    .line 279
    invoke-direct/range {v0 .. v7}, Landroidx/lifecycle/compose/s;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 282
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 284
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 287
    :cond_17
    return-void
.end method

.method public static final Q([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p0    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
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
            "([",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/a0;",
            "+",
            "Landroidx/lifecycle/compose/b0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x5a056fbc

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x30

    .line 10
    if-nez v1, :cond_1

    .line 12
    and-int/lit8 v1, p5, 0x2

    .line 14
    if-nez v1, :cond_0

    .line 16
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    const/16 v1, 0x20

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v1, 0x10

    .line 27
    :goto_0
    or-int/2addr v1, p4

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, p4

    .line 30
    :goto_1
    and-int/lit8 v2, p5, 0x4

    .line 32
    if-eqz v2, :cond_2

    .line 34
    or-int/lit16 v1, v1, 0x180

    .line 36
    goto :goto_3

    .line 37
    :cond_2
    and-int/lit16 v2, p4, 0x180

    .line 39
    if-nez v2, :cond_4

    .line 41
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/16 v2, 0x100

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/16 v2, 0x80

    .line 52
    :goto_2
    or-int/2addr v1, v2

    .line 53
    :cond_4
    :goto_3
    array-length v2, p0

    .line 54
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    move-result-object v2

    .line 58
    const v3, 0x11979575

    .line 61
    invoke-interface {p3, v3, v2}, Landroidx/compose/runtime/h0;->v0(ILjava/lang/Object;)V

    .line 64
    array-length v2, p0

    .line 65
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 68
    move-result v2

    .line 69
    const/4 v3, 0x4

    .line 70
    const/4 v4, 0x0

    .line 71
    if-eqz v2, :cond_5

    .line 73
    move v2, v3

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move v2, v4

    .line 76
    :goto_4
    or-int/2addr v1, v2

    .line 77
    array-length v2, p0

    .line 78
    move v5, v4

    .line 79
    :goto_5
    if-ge v5, v2, :cond_7

    .line 81
    aget-object v6, p0, v5

    .line 83
    invoke-interface {p3, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_6

    .line 89
    move v6, v3

    .line 90
    goto :goto_6

    .line 91
    :cond_6
    move v6, v4

    .line 92
    :goto_6
    or-int/2addr v1, v6

    .line 93
    add-int/lit8 v5, v5, 0x1

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E0()V

    .line 99
    and-int/lit8 v2, v1, 0xe

    .line 101
    if-nez v2, :cond_8

    .line 103
    or-int/lit8 v1, v1, 0x2

    .line 105
    :cond_8
    and-int/lit16 v2, v1, 0x93

    .line 107
    const/16 v3, 0x92

    .line 109
    if-eq v2, v3, :cond_9

    .line 111
    const/4 v2, 0x1

    .line 112
    goto :goto_7

    .line 113
    :cond_9
    move v2, v4

    .line 114
    :goto_7
    and-int/lit8 v3, v1, 0x1

    .line 116
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_12

    .line 122
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u0()V

    .line 125
    and-int/lit8 v2, p4, 0x1

    .line 127
    if-eqz v2, :cond_b

    .line 129
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->H()Z

    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_a

    .line 135
    goto :goto_9

    .line 136
    :cond_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 139
    and-int/lit8 v2, p5, 0x2

    .line 141
    if-eqz v2, :cond_c

    .line 143
    :goto_8
    and-int/lit8 v1, v1, -0x71

    .line 145
    goto :goto_a

    .line 146
    :cond_b
    :goto_9
    and-int/lit8 v2, p5, 0x2

    .line 148
    if-eqz v2, :cond_c

    .line 150
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 153
    move-result-object p1

    .line 154
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Landroidx/lifecycle/o0;

    .line 160
    goto :goto_8

    .line 161
    :cond_c
    :goto_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->i0()V

    .line 164
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_d

    .line 170
    const/4 v2, -0x1

    .line 171
    const-string v3, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:308)"

    .line 173
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 176
    :cond_d
    new-instance v0, Lkotlin/jvm/internal/SpreadBuilder;

    .line 178
    const/4 v2, 0x2

    .line 179
    invoke-direct {v0, v2}, Lkotlin/jvm/internal/SpreadBuilder;-><init>(I)V

    .line 182
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/SpreadBuilder;->b(Ljava/lang/Object;)V

    .line 185
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/SpreadBuilder;->a(Ljava/lang/Object;)V

    .line 188
    invoke-virtual {v0}, Lkotlin/jvm/internal/SpreadBuilder;->c()I

    .line 191
    move-result v2

    .line 192
    new-array v2, v2, [Ljava/lang/Object;

    .line 194
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/SpreadBuilder;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 197
    move-result-object v0

    .line 198
    array-length v2, v0

    .line 199
    move v3, v4

    .line 200
    :goto_b
    if-ge v4, v2, :cond_e

    .line 202
    aget-object v5, v0, v4

    .line 204
    invoke-interface {p3, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 207
    move-result v5

    .line 208
    or-int/2addr v3, v5

    .line 209
    add-int/lit8 v4, v4, 0x1

    .line 211
    goto :goto_b

    .line 212
    :cond_e
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 215
    move-result-object v0

    .line 216
    if-nez v3, :cond_f

    .line 218
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 220
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 223
    move-result-object v2

    .line 224
    if-ne v0, v2, :cond_10

    .line 226
    :cond_f
    new-instance v0, Landroidx/lifecycle/compose/a0;

    .line 228
    invoke-interface {p1}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 231
    move-result-object v2

    .line 232
    invoke-direct {v0, v2}, Landroidx/lifecycle/compose/a0;-><init>(Landroidx/lifecycle/d0;)V

    .line 235
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 238
    :cond_10
    check-cast v0, Landroidx/lifecycle/compose/a0;

    .line 240
    shr-int/lit8 v2, v1, 0x3

    .line 242
    and-int/lit8 v2, v2, 0xe

    .line 244
    and-int/lit16 v1, v1, 0x380

    .line 246
    or-int/2addr v1, v2

    .line 247
    invoke-static {p1, v0, p2, p3, v1}, Landroidx/lifecycle/compose/w;->W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 250
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_11

    .line 256
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 259
    :cond_11
    :goto_c
    move-object v3, p1

    .line 260
    goto :goto_d

    .line 261
    :cond_12
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 264
    goto :goto_c

    .line 265
    :goto_d
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 268
    move-result-object p1

    .line 269
    if-eqz p1, :cond_13

    .line 271
    new-instance v1, Landroidx/lifecycle/compose/t;

    .line 273
    move-object v2, p0

    .line 274
    move-object v4, p2

    .line 275
    move v5, p4

    .line 276
    move v6, p5

    .line 277
    invoke-direct/range {v1 .. v6}, Landroidx/lifecycle/compose/t;-><init>([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 280
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 282
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 285
    :cond_13
    return-void
.end method

.method private static final R(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/lifecycle/compose/w;->P(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private static final S([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/lifecycle/compose/w;->Q([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final T(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p4, p2, p3}, Landroidx/lifecycle/compose/w;->M(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final U(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/lifecycle/compose/w;->N(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final V(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/lifecycle/compose/w;->O(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Landroidx/lifecycle/compose/a0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/a0;",
            "+",
            "Landroidx/lifecycle/compose/b0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0xd9cac4e

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    const/16 v3, 0x100

    .line 44
    if-nez v2, :cond_5

    .line 46
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_4

    .line 52
    move v2, v3

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v2, 0x80

    .line 56
    :goto_3
    or-int/2addr v1, v2

    .line 57
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 59
    const/4 v4, 0x1

    .line 60
    const/16 v5, 0x92

    .line 62
    const/4 v6, 0x0

    .line 63
    if-eq v2, v5, :cond_6

    .line 65
    move v2, v4

    .line 66
    goto :goto_4

    .line 67
    :cond_6
    move v2, v6

    .line 68
    :goto_4
    and-int/lit8 v5, v1, 0x1

    .line 70
    invoke-interface {p3, v2, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_b

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_7

    .line 82
    const/4 v2, -0x1

    .line 83
    const-string v5, "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:340)"

    .line 85
    invoke-static {v0, v1, v2, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 88
    :cond_7
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result v0

    .line 92
    and-int/lit16 v2, v1, 0x380

    .line 94
    if-ne v2, v3, :cond_8

    .line 96
    goto :goto_5

    .line 97
    :cond_8
    move v4, v6

    .line 98
    :goto_5
    or-int/2addr v0, v4

    .line 99
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 102
    move-result v2

    .line 103
    or-int/2addr v0, v2

    .line 104
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    if-nez v0, :cond_9

    .line 110
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 112
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 115
    move-result-object v0

    .line 116
    if-ne v2, v0, :cond_a

    .line 118
    :cond_9
    new-instance v2, Landroidx/lifecycle/compose/l;

    .line 120
    invoke-direct {v2, p0, p1, p2}, Landroidx/lifecycle/compose/l;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;)V

    .line 123
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 126
    :cond_a
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 128
    and-int/lit8 v0, v1, 0x7e

    .line 130
    invoke-static {p0, p1, v2, p3, v0}, Landroidx/compose/runtime/y1;->c(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 133
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_c

    .line 139
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 142
    goto :goto_6

    .line 143
    :cond_b
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 146
    :cond_c
    :goto_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 149
    move-result-object p3

    .line 150
    if-eqz p3, :cond_d

    .line 152
    new-instance v0, Landroidx/lifecycle/compose/m;

    .line 154
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/lifecycle/compose/m;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;I)V

    .line 157
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 159
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 162
    :cond_d
    return-void
.end method

.method private static final X(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 1

    .prologue
    .line 1
    new-instance p3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {p3}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    new-instance v0, Landroidx/lifecycle/compose/i;

    .line 8
    invoke-direct {v0, p1, p3, p2}, Landroidx/lifecycle/compose/i;-><init>(Landroidx/lifecycle/compose/a0;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-interface {p0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, v0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 18
    new-instance p1, Landroidx/lifecycle/compose/w$c;

    .line 20
    invoke-direct {p1, p0, v0, p3}, Landroidx/lifecycle/compose/w$c;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/j0;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 23
    return-object p1
.end method

.method private static final Y(Landroidx/lifecycle/compose/a0;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    sget-object p3, Landroidx/lifecycle/compose/w$d;->a:[I

    .line 3
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p4

    .line 7
    aget p3, p3, p4

    .line 9
    const/4 p4, 0x1

    .line 10
    if-eq p3, p4, :cond_2

    .line 12
    const/4 p0, 0x2

    .line 13
    if-eq p3, p0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 18
    check-cast p0, Landroidx/lifecycle/compose/b0;

    .line 20
    if-eqz p0, :cond_1

    .line 22
    invoke-interface {p0}, Landroidx/lifecycle/compose/b0;->a()V

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 28
    return-void

    .line 29
    :cond_2
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object p0

    .line 33
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 35
    return-void
.end method

.method private static final Z(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/lifecycle/compose/w;->W(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static synthetic a(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/lifecycle/compose/w;->U(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/lifecycle/compose/w;->E(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/lifecycle/compose/w;->v(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/lifecycle/compose/w;->D(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/lifecycle/compose/w;->X(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/lifecycle/compose/w;->L(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/lifecycle/compose/z;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/lifecycle/compose/w;->K(Landroidx/lifecycle/compose/z;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 4
    return-void
.end method

.method public static synthetic h([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/lifecycle/compose/w;->S([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/lifecycle/compose/w;->x(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/lifecycle/compose/w;->F(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/lifecycle/compose/w;->V(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/lifecycle/compose/w;->R(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/lifecycle/compose/w;->Z(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/lifecycle/compose/w;->H(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/lifecycle/compose/w;->T(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Landroidx/lifecycle/compose/a0;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/lifecycle/compose/w;->Y(Landroidx/lifecycle/compose/a0;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 4
    return-void
.end method

.method public static synthetic q(Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/lifecycle/compose/w;->w(Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 4
    return-void
.end method

.method public static synthetic r([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/lifecycle/compose/w;->G([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/lifecycle/compose/w;->J(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final t(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p0    # Landroidx/lifecycle/d0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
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
            "(",
            "Landroidx/lifecycle/d0$a;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x2a486d16

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    const/4 v2, 0x4

    .line 11
    if-eqz v1, :cond_0

    .line 13
    or-int/lit8 v1, p4, 0x6

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    and-int/lit8 v1, p4, 0x6

    .line 18
    if-nez v1, :cond_2

    .line 20
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 23
    move-result v1

    .line 24
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    move v1, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, 0x2

    .line 33
    :goto_0
    or-int/2addr v1, p4

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move v1, p4

    .line 36
    :goto_1
    and-int/lit8 v3, p4, 0x30

    .line 38
    if-nez v3, :cond_4

    .line 40
    and-int/lit8 v3, p5, 0x2

    .line 42
    if-nez v3, :cond_3

    .line 44
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_3

    .line 50
    const/16 v3, 0x20

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    const/16 v3, 0x10

    .line 55
    :goto_2
    or-int/2addr v1, v3

    .line 56
    :cond_4
    and-int/lit8 v3, p5, 0x4

    .line 58
    if-eqz v3, :cond_5

    .line 60
    or-int/lit16 v1, v1, 0x180

    .line 62
    goto :goto_4

    .line 63
    :cond_5
    and-int/lit16 v3, p4, 0x180

    .line 65
    if-nez v3, :cond_7

    .line 67
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_6

    .line 73
    const/16 v3, 0x100

    .line 75
    goto :goto_3

    .line 76
    :cond_6
    const/16 v3, 0x80

    .line 78
    :goto_3
    or-int/2addr v1, v3

    .line 79
    :cond_7
    :goto_4
    and-int/lit16 v3, v1, 0x93

    .line 81
    const/4 v4, 0x1

    .line 82
    const/16 v5, 0x92

    .line 84
    const/4 v6, 0x0

    .line 85
    if-eq v3, v5, :cond_8

    .line 87
    move v3, v4

    .line 88
    goto :goto_5

    .line 89
    :cond_8
    move v3, v6

    .line 90
    :goto_5
    and-int/lit8 v5, v1, 0x1

    .line 92
    invoke-interface {p3, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_12

    .line 98
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u0()V

    .line 101
    and-int/lit8 v3, p4, 0x1

    .line 103
    if-eqz v3, :cond_a

    .line 105
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->H()Z

    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_9

    .line 111
    goto :goto_7

    .line 112
    :cond_9
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 115
    and-int/lit8 v3, p5, 0x2

    .line 117
    if-eqz v3, :cond_b

    .line 119
    :goto_6
    and-int/lit8 v1, v1, -0x71

    .line 121
    goto :goto_8

    .line 122
    :cond_a
    :goto_7
    and-int/lit8 v3, p5, 0x2

    .line 124
    if-eqz v3, :cond_b

    .line 126
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 129
    move-result-object p1

    .line 130
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Landroidx/lifecycle/o0;

    .line 136
    goto :goto_6

    .line 137
    :cond_b
    :goto_8
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->i0()V

    .line 140
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 143
    move-result v3

    .line 144
    if-eqz v3, :cond_c

    .line 146
    const/4 v3, -0x1

    .line 147
    const-string v5, "androidx.lifecycle.compose.LifecycleEventEffect (LifecycleEffect.kt:55)"

    .line 149
    invoke-static {v0, v1, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 152
    :cond_c
    sget-object v0, Landroidx/lifecycle/d0$a;->ON_DESTROY:Landroidx/lifecycle/d0$a;

    .line 154
    if-eq p0, v0, :cond_11

    .line 156
    shr-int/lit8 v0, v1, 0x6

    .line 158
    and-int/lit8 v0, v0, 0xe

    .line 160
    invoke-static {p2, p3, v0}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 163
    move-result-object v0

    .line 164
    and-int/lit8 v3, v1, 0xe

    .line 166
    if-ne v3, v2, :cond_d

    .line 168
    goto :goto_9

    .line 169
    :cond_d
    move v4, v6

    .line 170
    :goto_9
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 173
    move-result v2

    .line 174
    or-int/2addr v2, v4

    .line 175
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 178
    move-result v3

    .line 179
    or-int/2addr v2, v3

    .line 180
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 183
    move-result-object v3

    .line 184
    if-nez v2, :cond_e

    .line 186
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 188
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 191
    move-result-object v2

    .line 192
    if-ne v3, v2, :cond_f

    .line 194
    :cond_e
    new-instance v3, Landroidx/lifecycle/compose/g;

    .line 196
    invoke-direct {v3, p1, p0, v0}, Landroidx/lifecycle/compose/g;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;)V

    .line 199
    invoke-interface {p3, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 202
    :cond_f
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 204
    shr-int/lit8 v0, v1, 0x3

    .line 206
    and-int/lit8 v0, v0, 0xe

    .line 208
    invoke-static {p1, v3, p3, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 211
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_10

    .line 217
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 220
    :cond_10
    :goto_a
    move-object v2, p1

    .line 221
    goto :goto_b

    .line 222
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 224
    const-string p1, "LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked."

    .line 226
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 229
    throw p0

    .line 230
    :cond_12
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 233
    goto :goto_a

    .line 234
    :goto_b
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 237
    move-result-object p1

    .line 238
    if-eqz p1, :cond_13

    .line 240
    new-instance v0, Landroidx/lifecycle/compose/h;

    .line 242
    move-object v1, p0

    .line 243
    move-object v3, p2

    .line 244
    move v4, p4

    .line 245
    move v5, p5

    .line 246
    invoke-direct/range {v0 .. v5}, Landroidx/lifecycle/compose/h;-><init>(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;II)V

    .line 249
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 251
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 254
    :cond_13
    return-void
.end method

.method private static final u(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function0;

    .line 7
    return-object p0
.end method

.method private static final v(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p3, Landroidx/lifecycle/compose/k;

    .line 3
    invoke-direct {p3, p1, p2}, Landroidx/lifecycle/compose/k;-><init>(Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;)V

    .line 6
    invoke-interface {p0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p3}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 13
    new-instance p1, Landroidx/lifecycle/compose/w$a;

    .line 15
    invoke-direct {p1, p0, p3}, Landroidx/lifecycle/compose/w$a;-><init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/j0;)V

    .line 18
    return-object p1
.end method

.method private static final w(Landroidx/lifecycle/d0$a;Landroidx/compose/runtime/d9;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    if-ne p3, p0, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lkotlin/jvm/functions/Function0;

    .line 9
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    :cond_0
    return-void
.end method

.method private static final x(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/lifecycle/compose/w;->t(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final y(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 4
    .param p0    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/z;",
            "+",
            "Landroidx/lifecycle/compose/y;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "LifecycleResumeEffect must provide one or more \'key\' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."
    .end annotation

    .prologue
    .line 1
    const v0, -0x2c8d94f2

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p3, 0x1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    move v3, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    invoke-interface {p2, v3, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_5

    .line 22
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u0()V

    .line 25
    if-eqz v1, :cond_2

    .line 27
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->H()Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 37
    and-int/lit8 p0, p4, 0x1

    .line 39
    if-eqz p0, :cond_3

    .line 41
    :goto_1
    and-int/lit8 p3, p3, -0xf

    .line 43
    goto :goto_3

    .line 44
    :cond_2
    :goto_2
    and-int/lit8 p0, p4, 0x1

    .line 46
    if-eqz p0, :cond_3

    .line 48
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Landroidx/lifecycle/o0;

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    :goto_3
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->i0()V

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_4

    .line 68
    const/4 p0, -0x1

    .line 69
    const-string p1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:656)"

    .line 71
    invoke-static {v0, p3, p0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 74
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 76
    const-string p1, "LifecycleResumeEffect must provide one or more \'key\' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."

    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    throw p0

    .line 82
    :cond_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 85
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 88
    move-result-object p2

    .line 89
    if-eqz p2, :cond_6

    .line 91
    new-instance v0, Landroidx/lifecycle/compose/r;

    .line 93
    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/lifecycle/compose/r;-><init>(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 96
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 98
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 101
    :cond_6
    return-void
.end method

.method public static final z(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 7
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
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
            "(",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/compose/z;",
            "+",
            "Landroidx/lifecycle/compose/y;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x48bd6bee

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v1, p4, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v1, p4, 0x6

    .line 17
    if-nez v1, :cond_2

    .line 19
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, p4

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v1, p4

    .line 31
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 33
    if-nez v2, :cond_4

    .line 35
    and-int/lit8 v2, p5, 0x2

    .line 37
    if-nez v2, :cond_3

    .line 39
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 45
    const/16 v2, 0x20

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/16 v2, 0x10

    .line 50
    :goto_2
    or-int/2addr v1, v2

    .line 51
    :cond_4
    and-int/lit8 v2, p5, 0x4

    .line 53
    if-eqz v2, :cond_5

    .line 55
    or-int/lit16 v1, v1, 0x180

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit16 v2, p4, 0x180

    .line 60
    if-nez v2, :cond_7

    .line 62
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_6

    .line 68
    const/16 v2, 0x100

    .line 70
    goto :goto_3

    .line 71
    :cond_6
    const/16 v2, 0x80

    .line 73
    :goto_3
    or-int/2addr v1, v2

    .line 74
    :cond_7
    :goto_4
    and-int/lit16 v2, v1, 0x93

    .line 76
    const/16 v3, 0x92

    .line 78
    if-eq v2, v3, :cond_8

    .line 80
    const/4 v2, 0x1

    .line 81
    goto :goto_5

    .line 82
    :cond_8
    const/4 v2, 0x0

    .line 83
    :goto_5
    and-int/lit8 v3, v1, 0x1

    .line 85
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_10

    .line 91
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u0()V

    .line 94
    and-int/lit8 v2, p4, 0x1

    .line 96
    if-eqz v2, :cond_a

    .line 98
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->H()Z

    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_9

    .line 104
    goto :goto_7

    .line 105
    :cond_9
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 108
    and-int/lit8 v2, p5, 0x2

    .line 110
    if-eqz v2, :cond_b

    .line 112
    :goto_6
    and-int/lit8 v1, v1, -0x71

    .line 114
    goto :goto_8

    .line 115
    :cond_a
    :goto_7
    and-int/lit8 v2, p5, 0x2

    .line 117
    if-eqz v2, :cond_b

    .line 119
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 122
    move-result-object p1

    .line 123
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Landroidx/lifecycle/o0;

    .line 129
    goto :goto_6

    .line 130
    :cond_b
    :goto_8
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->i0()V

    .line 133
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_c

    .line 139
    const/4 v2, -0x1

    .line 140
    const-string v3, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:447)"

    .line 142
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 145
    :cond_c
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 148
    move-result v0

    .line 149
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 152
    move-result v2

    .line 153
    or-int/2addr v0, v2

    .line 154
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 157
    move-result-object v2

    .line 158
    if-nez v0, :cond_d

    .line 160
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 162
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 165
    move-result-object v0

    .line 166
    if-ne v2, v0, :cond_e

    .line 168
    :cond_d
    new-instance v2, Landroidx/lifecycle/compose/z;

    .line 170
    invoke-interface {p1}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 173
    move-result-object v0

    .line 174
    invoke-direct {v2, v0}, Landroidx/lifecycle/compose/z;-><init>(Landroidx/lifecycle/d0;)V

    .line 177
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 180
    :cond_e
    check-cast v2, Landroidx/lifecycle/compose/z;

    .line 182
    shr-int/lit8 v0, v1, 0x3

    .line 184
    and-int/lit8 v0, v0, 0xe

    .line 186
    and-int/lit16 v1, v1, 0x380

    .line 188
    or-int/2addr v0, v1

    .line 189
    invoke-static {p1, v2, p2, p3, v0}, Landroidx/lifecycle/compose/w;->I(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 192
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_f

    .line 198
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 201
    :cond_f
    :goto_9
    move-object v3, p1

    .line 202
    goto :goto_a

    .line 203
    :cond_10
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 206
    goto :goto_9

    .line 207
    :goto_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 210
    move-result-object p1

    .line 211
    if-eqz p1, :cond_11

    .line 213
    new-instance v1, Landroidx/lifecycle/compose/f;

    .line 215
    move-object v2, p0

    .line 216
    move-object v4, p2

    .line 217
    move v5, p4

    .line 218
    move v6, p5

    .line 219
    invoke-direct/range {v1 .. v6}, Landroidx/lifecycle/compose/f;-><init>(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V

    .line 222
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 224
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 227
    :cond_11
    return-void
.end method
