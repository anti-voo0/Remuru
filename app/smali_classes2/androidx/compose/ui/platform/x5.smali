.class public final Landroidx/compose/ui/platform/x5;
.super Ljava/lang/Object;
.source "WindowRecomposer.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,450:1\n32#2:451\n683#3:452\n1#4:453\n1#4:458\n57#5,4:454\n78#5,5:459\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n*L\n102#1:451\n103#1:452\n103#1:453\n288#1:454,4\n346#1:459,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0008\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\'\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\"&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\t0\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\",\u0010\u001b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0003\"\u0004\u0008\u0019\u0010\u001a\"\u0018\u0010\u001e\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001d\"\u001e\u0010#\u001a\u00020\u0010*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u000c\u0012\u0004\u0008!\u0010\"\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006$"
    }
    d2 = {
        "Landroid/view/View;",
        "Landroidx/compose/runtime/m0;",
        "e",
        "(Landroid/view/View;)Landroidx/compose/runtime/m0;",
        "Landroid/content/Context;",
        "",
        "k",
        "(Landroid/content/Context;)F",
        "applicationContext",
        "Lkotlinx/coroutines/flow/x0;",
        "f",
        "(Landroid/content/Context;)Lkotlinx/coroutines/flow/x0;",
        "Lkotlin/coroutines/CoroutineContext;",
        "coroutineContext",
        "Landroidx/lifecycle/d0;",
        "lifecycle",
        "Landroidx/compose/runtime/w6;",
        "c",
        "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/d0;)Landroidx/compose/runtime/w6;",
        "Landroidx/collection/r2;",
        "a",
        "Landroidx/collection/r2;",
        "animationScale",
        "value",
        "g",
        "l",
        "(Landroid/view/View;Landroidx/compose/runtime/m0;)V",
        "compositionContext",
        "h",
        "(Landroid/view/View;)Landroid/view/View;",
        "contentChild",
        "i",
        "(Landroid/view/View;)Landroidx/compose/runtime/w6;",
        "j",
        "(Landroid/view/View;)V",
        "windowRecomposer",
        "ui"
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
        "SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,450:1\n32#2:451\n683#3:452\n1#4:453\n1#4:458\n57#5,4:454\n78#5,5:459\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n*L\n102#1:451\n103#1:452\n103#1:453\n288#1:454,4\n346#1:459,5\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroid/content/Context;",
            "Lkotlinx/coroutines/flow/x0<",
            "Ljava/lang/Float;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Landroidx/compose/ui/platform/x5;->a:Landroidx/collection/r2;

    .line 7
    return-void
.end method

.method public static final synthetic a(Landroid/content/Context;)Lkotlinx/coroutines/flow/x0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->f(Landroid/content/Context;)Lkotlinx/coroutines/flow/x0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroid/content/Context;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->k(Landroid/content/Context;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final c(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/d0;)Landroidx/compose/runtime/w6;
    .locals 5
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/d0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/ContinuationInterceptor;->X1:Lkotlin/coroutines/ContinuationInterceptor$Key;

    .line 3
    invoke-interface {p1, v0}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object v0, Landroidx/compose/runtime/a4;->K:Landroidx/compose/runtime/a4$b;

    .line 11
    invoke-interface {p1, v0}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/k0;->m:Landroidx/compose/ui/platform/k0$c;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/platform/k0$c;->a()Lkotlin/coroutines/CoroutineContext;

    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0, p1}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 26
    move-result-object p1

    .line 27
    :cond_1
    sget-object v0, Landroidx/compose/runtime/a4;->K:Landroidx/compose/runtime/a4$b;

    .line 29
    invoke-interface {p1, v0}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroidx/compose/runtime/a4;

    .line 35
    const/4 v1, 0x0

    .line 36
    if-eqz v0, :cond_2

    .line 38
    new-instance v2, Landroidx/compose/runtime/u5;

    .line 40
    invoke-direct {v2, v0}, Landroidx/compose/runtime/u5;-><init>(Landroidx/compose/runtime/a4;)V

    .line 43
    invoke-virtual {v2}, Landroidx/compose/runtime/u5;->j()V

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object v2, v1

    .line 48
    :goto_0
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 50
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 53
    sget-object v3, Landroidx/compose/ui/h0;->P:Landroidx/compose/ui/h0$b;

    .line 55
    invoke-interface {p1, v3}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Landroidx/compose/ui/h0;

    .line 61
    if-nez v3, :cond_3

    .line 63
    new-instance v3, Landroidx/compose/ui/platform/v2;

    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 72
    move-result-object v4

    .line 73
    invoke-direct {v3, v4}, Landroidx/compose/ui/platform/v2;-><init>(Landroid/content/Context;)V

    .line 76
    iput-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 78
    :cond_3
    if-eqz v2, :cond_4

    .line 80
    move-object v4, v2

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    sget-object v4, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 84
    :goto_1
    invoke-interface {p1, v4}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p1, v3}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 91
    move-result-object p1

    .line 92
    new-instance v3, Landroidx/compose/runtime/w6;

    .line 94
    invoke-direct {v3, p1}, Landroidx/compose/runtime/w6;-><init>(Lkotlin/coroutines/CoroutineContext;)V

    .line 97
    invoke-virtual {v3}, Landroidx/compose/runtime/w6;->X0()V

    .line 100
    invoke-static {p1}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 103
    move-result-object p1

    .line 104
    if-nez p2, :cond_6

    .line 106
    invoke-static {p0}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    .line 109
    move-result-object p2

    .line 110
    if-eqz p2, :cond_5

    .line 112
    invoke-interface {p2}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 115
    move-result-object p2

    .line 116
    goto :goto_2

    .line 117
    :cond_5
    move-object p2, v1

    .line 118
    :cond_6
    :goto_2
    if-eqz p2, :cond_7

    .line 120
    new-instance v1, Landroidx/compose/ui/platform/x5$a;

    .line 122
    invoke-direct {v1, p0, v3}, Landroidx/compose/ui/platform/x5$a;-><init>(Landroid/view/View;Landroidx/compose/runtime/w6;)V

    .line 125
    invoke-virtual {p0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 128
    new-instance p0, Landroidx/compose/ui/platform/x5$b;

    .line 130
    invoke-direct {p0, p1, v2, v3, v0}, Landroidx/compose/ui/platform/x5$b;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/u5;Landroidx/compose/runtime/w6;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 133
    invoke-virtual {p2, p0}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 136
    return-object v3

    .line 137
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 139
    const-string p2, "ViewTreeLifecycleOwner not found from "

    .line 141
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    move-result-object p0

    .line 151
    invoke-static {p0}, Lu0/a;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 154
    new-instance p0, Lkotlin/KotlinNothingValueException;

    .line 156
    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 159
    throw p0
.end method

.method public static synthetic d(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/d0;ILjava/lang/Object;)Landroidx/compose/runtime/w6;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 9
    if-eqz p3, :cond_1

    .line 11
    const/4 p2, 0x0

    .line 12
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/platform/x5;->c(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/d0;)Landroidx/compose/runtime/w6;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final e(Landroid/view/View;)Landroidx/compose/runtime/m0;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->g(Landroid/view/View;)Landroidx/compose/runtime/m0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    move-result-object p0

    .line 12
    :goto_0
    if-nez v0, :cond_1

    .line 14
    instance-of v1, p0, Landroid/view/View;

    .line 16
    if-eqz v1, :cond_1

    .line 18
    check-cast p0, Landroid/view/View;

    .line 20
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->g(Landroid/view/View;)Landroidx/compose/runtime/m0;

    .line 23
    move-result-object v0

    .line 24
    invoke-static {p0}, Lr1/b;->a(Landroid/view/View;)Landroid/view/ViewParent;

    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-object v0
.end method

.method private static final f(Landroid/content/Context;)Lkotlinx/coroutines/flow/x0;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlinx/coroutines/flow/x0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v1, Landroidx/compose/ui/platform/x5;->a:Landroidx/collection/r2;

    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    invoke-virtual {v1, p0}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 13
    move-result-object v3

    .line 14
    const-string v0, "animator_duration_scale"

    .line 16
    invoke-static {v0}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 19
    move-result-object v4

    .line 20
    const/4 v0, -0x1

    .line 21
    const/4 v2, 0x6

    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-static {v0, v5, v5, v2, v5}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 26
    move-result-object v6

    .line 27
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Landroidx/core/os/k;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 34
    move-result-object v0

    .line 35
    new-instance v5, Landroidx/compose/ui/platform/x5$d;

    .line 37
    invoke-direct {v5, v6, v0}, Landroidx/compose/ui/platform/x5$d;-><init>(Lkotlinx/coroutines/channels/p;Landroid/os/Handler;)V

    .line 40
    new-instance v2, Landroidx/compose/ui/platform/x5$c;

    .line 42
    const/4 v8, 0x0

    .line 43
    move-object v7, p0

    .line 44
    invoke-direct/range {v2 .. v8}, Landroidx/compose/ui/platform/x5$c;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;Landroidx/compose/ui/platform/x5$d;Lkotlinx/coroutines/channels/p;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 47
    invoke-static {v2}, Lkotlinx/coroutines/flow/k;->I0(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 50
    move-result-object p0

    .line 51
    invoke-static {}, Lkotlinx/coroutines/s0;->b()Lkotlinx/coroutines/r0;

    .line 54
    move-result-object v0

    .line 55
    sget-object v8, Lkotlinx/coroutines/flow/s0;->a:Lkotlinx/coroutines/flow/s0$a;

    .line 57
    const/4 v13, 0x3

    .line 58
    const/4 v14, 0x0

    .line 59
    const-wide/16 v9, 0x0

    .line 61
    const-wide/16 v11, 0x0

    .line 63
    invoke-static/range {v8 .. v14}, Lkotlinx/coroutines/flow/s0$a;->b(Lkotlinx/coroutines/flow/s0$a;JJILjava/lang/Object;)Lkotlinx/coroutines/flow/s0;

    .line 66
    move-result-object v2

    .line 67
    invoke-static {v7}, Landroidx/compose/ui/platform/x5;->k(Landroid/content/Context;)F

    .line 70
    move-result v3

    .line 71
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 74
    move-result-object v3

    .line 75
    invoke-static {p0, v0, v2, v3}, Lkotlinx/coroutines/flow/k;->N1(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/flow/s0;Ljava/lang/Object;)Lkotlinx/coroutines/flow/x0;

    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v1, v7, v0}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    move-object p0, v0

    .line 85
    goto :goto_1

    .line 86
    :cond_0
    :goto_0
    check-cast v0, Lkotlinx/coroutines/flow/x0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    monitor-exit v1

    .line 89
    return-object v0

    .line 90
    :goto_1
    monitor-exit v1

    .line 91
    throw p0
.end method

.method public static final g(Landroid/view/View;)Landroidx/compose/runtime/m0;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->H:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, Landroidx/compose/runtime/m0;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p0, Landroidx/compose/runtime/m0;

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public static final h(Landroid/view/View;)Landroid/view/View;
    .locals 4
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lr1/b;->a(Landroid/view/View;)Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    instance-of v1, v0, Landroid/view/View;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    check-cast v0, Landroid/view/View;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 14
    move-result v1

    .line 15
    const v2, 0x1020002

    .line 18
    if-ne v1, v2, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 24
    move-result-object p0

    .line 25
    move-object v3, v0

    .line 26
    move-object v0, p0

    .line 27
    move-object p0, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    return-object p0
.end method

.method public static final i(Landroid/view/View;)Landroidx/compose/runtime/w6;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    const-string v1, "Cannot locate windowRecomposer; View "

    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, " is not attached to a window"

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 29
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->h(Landroid/view/View;)Landroid/view/View;

    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Landroidx/compose/ui/platform/x5;->g(Landroid/view/View;)Landroidx/compose/runtime/m0;

    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_1

    .line 39
    sget-object v0, Landroidx/compose/ui/platform/w5;->a:Landroidx/compose/ui/platform/w5;

    .line 41
    invoke-virtual {v0, p0}, Landroidx/compose/ui/platform/w5;->b(Landroid/view/View;)Landroidx/compose/runtime/w6;

    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_1
    instance-of p0, v0, Landroidx/compose/runtime/w6;

    .line 48
    if-eqz p0, :cond_2

    .line 50
    check-cast v0, Landroidx/compose/runtime/w6;

    .line 52
    return-object v0

    .line 53
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    const-string v0, "root viewTreeParentCompositionContext is not a Recomposer"

    .line 57
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p0
.end method

.method public static synthetic j(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final k(Landroid/content/Context;)F
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "animator_duration_scale"

    .line 7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    invoke-static {p0, v0, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final l(Landroid/view/View;Landroidx/compose/runtime/m0;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->H:I

    .line 3
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 6
    return-void
.end method
