.class public final Landroidx/compose/material3/internal/h;
.super Ljava/lang/Object;
.source "AccessibilityServiceStateProvider.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAccessibilityServiceStateProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,208:1\n75#2:209\n75#2:216\n1282#3,6:210\n1282#3,6:217\n1282#3,6:223\n1282#3,6:229\n1282#3,6:235\n1282#3,6:241\n66#4,5:247\n*S KotlinDebug\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n48#1:209\n66#1:216\n53#1:210,6\n67#1:217,6\n72#1:223,6\n81#1:229,6\n82#1:235,6\n84#1:241,6\n87#1:247,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u001a3\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00042\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a=\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u00072\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\u0008\u0002\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\rH\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0013\u00a8\u0006\u0017"
    }
    d2 = {
        "",
        "listenToTouchExplorationState",
        "listenToSwitchAccessState",
        "listenToVoiceAccessState",
        "Landroidx/compose/runtime/d9;",
        "n",
        "(ZZZLandroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;",
        "Landroidx/lifecycle/o0;",
        "lifecycleOwner",
        "Lkotlin/Function1;",
        "Landroidx/lifecycle/d0$a;",
        "",
        "handleEvent",
        "Lkotlin/Function0;",
        "onDispose",
        "h",
        "(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V",
        "",
        "a",
        "Ljava/lang/String;",
        "SwitchAccessActivityName",
        "b",
        "VoiceAccessActivityName",
        "material3"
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
        "SMAP\nAccessibilityServiceStateProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,208:1\n75#2:209\n75#2:216\n1282#3,6:210\n1282#3,6:217\n1282#3,6:223\n1282#3,6:229\n1282#3,6:235\n1282#3,6:241\n66#4,5:247\n*S KotlinDebug\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n48#1:209\n66#1:216\n53#1:210,6\n67#1:217,6\n72#1:223,6\n81#1:229,6\n82#1:235,6\n84#1:241,6\n87#1:247,5\n*E\n"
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

    const-string v0, "SwitchAccess"

    sput-object v0, Landroidx/compose/material3/internal/h;->a:Ljava/lang/String;

    const-string v0, "VoiceAccess"

    sput-object v0, Landroidx/compose/material3/internal/h;->b:Ljava/lang/String;

    return-void
.end method

.method public static synthetic a(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/internal/h;->k(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/internal/h;->i(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/lifecycle/d0$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static d()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static synthetic e(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;Landroidx/lifecycle/d0$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/internal/h;->o(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;Landroidx/lifecycle/d0$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method public static g(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/internal/x2;->c0(Landroid/view/accessibility/AccessibilityManager;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final h(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/o0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/lifecycle/d0$a;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x6f5c694d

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
    and-int/lit8 v2, p5, 0x2

    .line 33
    const/16 v3, 0x20

    .line 35
    if-eqz v2, :cond_3

    .line 37
    or-int/lit8 v1, v1, 0x30

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    and-int/lit8 v4, p4, 0x30

    .line 42
    if-nez v4, :cond_5

    .line 44
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_4

    .line 50
    move v4, v3

    .line 51
    goto :goto_2

    .line 52
    :cond_4
    const/16 v4, 0x10

    .line 54
    :goto_2
    or-int/2addr v1, v4

    .line 55
    :cond_5
    :goto_3
    and-int/lit8 v4, p5, 0x4

    .line 57
    const/16 v5, 0x100

    .line 59
    if-eqz v4, :cond_6

    .line 61
    or-int/lit16 v1, v1, 0x180

    .line 63
    goto :goto_5

    .line 64
    :cond_6
    and-int/lit16 v6, p4, 0x180

    .line 66
    if-nez v6, :cond_8

    .line 68
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_7

    .line 74
    move v6, v5

    .line 75
    goto :goto_4

    .line 76
    :cond_7
    const/16 v6, 0x80

    .line 78
    :goto_4
    or-int/2addr v1, v6

    .line 79
    :cond_8
    :goto_5
    and-int/lit16 v6, v1, 0x93

    .line 81
    const/4 v7, 0x1

    .line 82
    const/16 v8, 0x92

    .line 84
    const/4 v9, 0x0

    .line 85
    if-eq v6, v8, :cond_9

    .line 87
    move v6, v7

    .line 88
    goto :goto_6

    .line 89
    :cond_9
    move v6, v9

    .line 90
    :goto_6
    and-int/lit8 v8, v1, 0x1

    .line 92
    invoke-interface {p3, v6, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 95
    move-result v6

    .line 96
    if-eqz v6, :cond_14

    .line 98
    if-eqz v2, :cond_b

    .line 100
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 103
    move-result-object p1

    .line 104
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 106
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 109
    move-result-object v2

    .line 110
    if-ne p1, v2, :cond_a

    .line 112
    new-instance p1, Landroidx/compose/material3/internal/b;

    .line 114
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 117
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 120
    :cond_a
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 122
    :cond_b
    if-eqz v4, :cond_d

    .line 124
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 127
    move-result-object p2

    .line 128
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 130
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 133
    move-result-object v2

    .line 134
    if-ne p2, v2, :cond_c

    .line 136
    new-instance p2, Landroidx/compose/material3/internal/c;

    .line 138
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 141
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 144
    :cond_c
    check-cast p2, Lkotlin/jvm/functions/Function0;

    .line 146
    :cond_d
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_e

    .line 152
    const/4 v2, -0x1

    .line 153
    const-string v4, "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)"

    .line 155
    invoke-static {v0, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 158
    :cond_e
    and-int/lit8 v0, v1, 0x70

    .line 160
    if-ne v0, v3, :cond_f

    .line 162
    move v0, v7

    .line 163
    goto :goto_7

    .line 164
    :cond_f
    move v0, v9

    .line 165
    :goto_7
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 168
    move-result v2

    .line 169
    or-int/2addr v0, v2

    .line 170
    and-int/lit16 v2, v1, 0x380

    .line 172
    if-ne v2, v5, :cond_10

    .line 174
    goto :goto_8

    .line 175
    :cond_10
    move v7, v9

    .line 176
    :goto_8
    or-int/2addr v0, v7

    .line 177
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 180
    move-result-object v2

    .line 181
    if-nez v0, :cond_11

    .line 183
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 185
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 188
    move-result-object v0

    .line 189
    if-ne v2, v0, :cond_12

    .line 191
    :cond_11
    new-instance v2, Landroidx/compose/material3/internal/d;

    .line 193
    invoke-direct {v2, p0, p1, p2}, Landroidx/compose/material3/internal/d;-><init>(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 196
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 199
    :cond_12
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 201
    and-int/lit8 v0, v1, 0xe

    .line 203
    invoke-static {p0, v2, p3, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 206
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_13

    .line 212
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 215
    :cond_13
    :goto_9
    move-object v3, p1

    .line 216
    move-object v4, p2

    .line 217
    goto :goto_a

    .line 218
    :cond_14
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 221
    goto :goto_9

    .line 222
    :goto_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 225
    move-result-object p1

    .line 226
    if-eqz p1, :cond_15

    .line 228
    new-instance v1, Landroidx/compose/material3/internal/e;

    .line 230
    move-object v2, p0

    .line 231
    move v5, p4

    .line 232
    move v6, p5

    .line 233
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material3/internal/e;-><init>(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;II)V

    .line 236
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 238
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 241
    :cond_15
    return-void
.end method

.method private static final i(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p3, Landroidx/compose/material3/internal/a;

    .line 3
    invoke-direct {p3, p1}, Landroidx/compose/material3/internal/a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-interface {p0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p3}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 13
    new-instance p1, Landroidx/compose/material3/internal/h$a;

    .line 15
    invoke-direct {p1, p2, p0, p3}, Landroidx/compose/material3/internal/h$a;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/o0;Landroidx/lifecycle/j0;)V

    .line 18
    return-object p1
.end method

.method private static final j(Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method private static final k(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/internal/h;->h(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final l(Landroidx/lifecycle/d0$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final m()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static final n(ZZZLandroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;
    .locals 7
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZZ",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    if-eqz v0, :cond_1

    .line 11
    move p1, v1

    .line 12
    :cond_1
    const/4 v0, 0x4

    .line 13
    and-int/2addr p5, v0

    .line 14
    if-eqz p5, :cond_2

    .line 16
    move p2, v1

    .line 17
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result p5

    .line 21
    if-eqz p5, :cond_3

    .line 23
    const-string p5, "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)"

    .line 25
    const v2, 0x19c37c1c

    .line 28
    const/4 v3, -0x1

    .line 29
    invoke-static {v2, p4, v3, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_3
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 35
    move-result-object p5

    .line 36
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 39
    move-result-object p5

    .line 40
    check-cast p5, Landroid/content/Context;

    .line 42
    const-string v2, "accessibility"

    .line 44
    invoke-virtual {p5, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    move-result-object p5

    .line 48
    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 50
    invoke-static {p5, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    check-cast p5, Landroid/view/accessibility/AccessibilityManager;

    .line 55
    and-int/lit8 v2, p4, 0xe

    .line 57
    xor-int/lit8 v2, v2, 0x6

    .line 59
    const/4 v3, 0x0

    .line 60
    if-le v2, v0, :cond_4

    .line 62
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_5

    .line 68
    :cond_4
    and-int/lit8 v2, p4, 0x6

    .line 70
    if-ne v2, v0, :cond_6

    .line 72
    :cond_5
    move v0, v1

    .line 73
    goto :goto_0

    .line 74
    :cond_6
    move v0, v3

    .line 75
    :goto_0
    and-int/lit8 v2, p4, 0x70

    .line 77
    xor-int/lit8 v2, v2, 0x30

    .line 79
    const/16 v4, 0x20

    .line 81
    if-le v2, v4, :cond_7

    .line 83
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_8

    .line 89
    :cond_7
    and-int/lit8 v2, p4, 0x30

    .line 91
    if-ne v2, v4, :cond_9

    .line 93
    :cond_8
    move v2, v1

    .line 94
    goto :goto_1

    .line 95
    :cond_9
    move v2, v3

    .line 96
    :goto_1
    or-int/2addr v0, v2

    .line 97
    and-int/lit16 v2, p4, 0x380

    .line 99
    xor-int/lit16 v2, v2, 0x180

    .line 101
    const/16 v4, 0x100

    .line 103
    if-le v2, v4, :cond_a

    .line 105
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 108
    move-result v2

    .line 109
    if-nez v2, :cond_c

    .line 111
    :cond_a
    and-int/lit16 p4, p4, 0x180

    .line 113
    if-ne p4, v4, :cond_b

    .line 115
    goto :goto_2

    .line 116
    :cond_b
    move v1, v3

    .line 117
    :cond_c
    :goto_2
    or-int p4, v0, v1

    .line 119
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    if-nez p4, :cond_d

    .line 125
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 127
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 130
    move-result-object p4

    .line 131
    if-ne v0, p4, :cond_e

    .line 133
    :cond_d
    new-instance v0, Landroidx/compose/material3/internal/x2;

    .line 135
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/material3/internal/x2;-><init>(ZZZ)V

    .line 138
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 141
    :cond_e
    check-cast v0, Landroidx/compose/material3/internal/x2;

    .line 143
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 146
    move-result-object p0

    .line 147
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 150
    move-result-object p0

    .line 151
    move-object v1, p0

    .line 152
    check-cast v1, Landroidx/lifecycle/o0;

    .line 154
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 157
    move-result p0

    .line 158
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 161
    move-result p1

    .line 162
    or-int/2addr p0, p1

    .line 163
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 166
    move-result-object p1

    .line 167
    if-nez p0, :cond_f

    .line 169
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 171
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 174
    move-result-object p0

    .line 175
    if-ne p1, p0, :cond_10

    .line 177
    :cond_f
    new-instance p1, Landroidx/compose/material3/internal/f;

    .line 179
    invoke-direct {p1, v0, p5}, Landroidx/compose/material3/internal/f;-><init>(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;)V

    .line 182
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 185
    :cond_10
    move-object v2, p1

    .line 186
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 188
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 191
    move-result p0

    .line 192
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 195
    move-result p1

    .line 196
    or-int/2addr p0, p1

    .line 197
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 200
    move-result-object p1

    .line 201
    if-nez p0, :cond_11

    .line 203
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 205
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 208
    move-result-object p0

    .line 209
    if-ne p1, p0, :cond_12

    .line 211
    :cond_11
    new-instance p1, Landroidx/compose/material3/internal/g;

    .line 213
    invoke-direct {p1, v0, p5}, Landroidx/compose/material3/internal/g;-><init>(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;)V

    .line 216
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 219
    :cond_12
    move-object v3, p1

    .line 220
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 222
    const/4 v5, 0x0

    .line 223
    const/4 v6, 0x0

    .line 224
    move-object v4, p3

    .line 225
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/internal/h;->h(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 228
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 231
    move-result p0

    .line 232
    if-eqz p0, :cond_13

    .line 234
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 237
    :cond_13
    return-object v0
.end method

.method private static final o(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;Landroidx/lifecycle/d0$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/lifecycle/d0$a;->ON_RESUME:Landroidx/lifecycle/d0$a;

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/material3/internal/x2;->a0(Landroid/view/accessibility/AccessibilityManager;)V

    .line 8
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private static final p(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/internal/x2;->c0(Landroid/view/accessibility/AccessibilityManager;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method
