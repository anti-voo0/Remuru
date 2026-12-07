.class public final Landroidx/compose/ui/viewinterop/o;
.super Ljava/lang/Object;
.source "AndroidView.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,392:1\n75#2:393\n75#2:394\n75#2:395\n75#2:396\n75#2:419\n75#2:420\n75#2:421\n327#3,11:397\n293#3,11:408\n1047#4,6:422\n91#5,5:428\n*S KotlinDebug\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n*L\n203#1:393\n204#1:394\n211#1:395\n212#1:396\n255#1:419\n257#1:420\n258#1:421\n215#1:397,11\n233#1:408,11\n260#1:422,6\n300#1:428,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001aM\u0010\t\u001a\u00020\u0007\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0014\u0008\u0002\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0016\u0008\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\u0008\u0002\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a3\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a[\u0010 \u001a\u00020\u0007\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!\u001a#\u0010#\u001a\u0008\u0012\u0004\u0012\u00028\u00000\"\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008#\u0010$\"(\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0002\u00a2\u0006\u0002\u0008%8\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010&\u001a\u0004\u0008\'\u0010(\u00a8\u0006*"
    }
    d2 = {
        "Landroid/view/View;",
        "T",
        "Lkotlin/Function1;",
        "Landroid/content/Context;",
        "factory",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "update",
        "a",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "onReset",
        "onRelease",
        "b",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/node/l0;",
        "d",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;",
        "Landroidx/compose/runtime/q9;",
        "",
        "compositeKeyHash",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/lifecycle/o0;",
        "lifecycleOwner",
        "Landroidx/savedstate/m;",
        "savedStateRegistryOwner",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/runtime/z0;",
        "compositionLocalMap",
        "g",
        "(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;ILandroidx/compose/ui/unit/e;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/z0;)V",
        "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;",
        "f",
        "(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;",
        "Lkotlin/ExtensionFunctionType;",
        "Lkotlin/jvm/functions/Function1;",
        "e",
        "()Lkotlin/jvm/functions/Function1;",
        "NoOpUpdate",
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
        "SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,392:1\n75#2:393\n75#2:394\n75#2:395\n75#2:396\n75#2:419\n75#2:420\n75#2:421\n327#3,11:397\n293#3,11:408\n1047#4,6:422\n91#5,5:428\n*S KotlinDebug\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n*L\n203#1:393\n204#1:394\n211#1:395\n212#1:396\n255#1:419\n257#1:420\n258#1:421\n215#1:397,11\n233#1:408,11\n260#1:422,6\n300#1:428,5\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;"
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
    sget-object v0, Landroidx/compose/ui/viewinterop/o$h;->b:Landroidx/compose/ui/viewinterop/o$h;

    .line 3
    sput-object v0, Landroidx/compose/ui/viewinterop/o;->a:Lkotlin/jvm/functions/Function1;

    .line 5
    return-void
.end method

.method public static final a(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 13
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x15cb
        key = -0x6a521d79
        startOffset = 0x14e3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v4, p4

    .line 3
    const v0, -0x6a521d79

    .line 6
    move-object/from16 v1, p3

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v10

    .line 12
    and-int/lit8 v1, v4, 0x6

    .line 14
    if-nez v1, :cond_1

    .line 16
    invoke-interface {v10, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    const/4 v1, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x2

    .line 25
    :goto_0
    or-int/2addr v1, v4

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v1, v4

    .line 28
    :goto_1
    and-int/lit8 v2, p5, 0x2

    .line 30
    if-eqz v2, :cond_2

    .line 32
    or-int/lit8 v1, v1, 0x30

    .line 34
    goto :goto_3

    .line 35
    :cond_2
    and-int/lit8 v3, v4, 0x30

    .line 37
    if-nez v3, :cond_4

    .line 39
    invoke-interface {v10, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_3

    .line 45
    const/16 v3, 0x20

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/16 v3, 0x10

    .line 50
    :goto_2
    or-int/2addr v1, v3

    .line 51
    :cond_4
    :goto_3
    and-int/lit8 v3, p5, 0x4

    .line 53
    if-eqz v3, :cond_5

    .line 55
    or-int/lit16 v1, v1, 0x180

    .line 57
    goto :goto_5

    .line 58
    :cond_5
    and-int/lit16 v5, v4, 0x180

    .line 60
    if-nez v5, :cond_7

    .line 62
    invoke-interface {v10, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_6

    .line 68
    const/16 v6, 0x100

    .line 70
    goto :goto_4

    .line 71
    :cond_6
    const/16 v6, 0x80

    .line 73
    :goto_4
    or-int/2addr v1, v6

    .line 74
    :cond_7
    :goto_5
    and-int/lit16 v6, v1, 0x93

    .line 76
    const/16 v7, 0x92

    .line 78
    if-eq v6, v7, :cond_8

    .line 80
    const/4 v6, 0x1

    .line 81
    goto :goto_6

    .line 82
    :cond_8
    const/4 v6, 0x0

    .line 83
    :goto_6
    and-int/lit8 v7, v1, 0x1

    .line 85
    invoke-interface {v10, v6, v7}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_d

    .line 91
    if-eqz v2, :cond_9

    .line 93
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 95
    :cond_9
    move-object v6, p1

    .line 96
    if-eqz v3, :cond_a

    .line 98
    sget-object p1, Landroidx/compose/ui/viewinterop/o;->a:Lkotlin/jvm/functions/Function1;

    .line 100
    move-object v9, p1

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    move-object v9, p2

    .line 103
    :goto_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_b

    .line 109
    const/4 p1, -0x1

    .line 110
    const-string v2, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:104)"

    .line 112
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 115
    :cond_b
    sget-object v8, Landroidx/compose/ui/viewinterop/o;->a:Lkotlin/jvm/functions/Function1;

    .line 117
    and-int/lit8 p1, v1, 0xe

    .line 119
    or-int/lit16 p1, p1, 0xc00

    .line 121
    and-int/lit8 v0, v1, 0x70

    .line 123
    or-int/2addr p1, v0

    .line 124
    const v0, 0xe000

    .line 127
    shl-int/lit8 v1, v1, 0x6

    .line 129
    and-int/2addr v0, v1

    .line 130
    or-int v11, p1, v0

    .line 132
    const/4 v12, 0x4

    .line 133
    const/4 v7, 0x0

    .line 134
    move-object v5, p0

    .line 135
    invoke-static/range {v5 .. v12}, Landroidx/compose/ui/viewinterop/o;->b(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 138
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_c

    .line 144
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 147
    :cond_c
    move-object v2, v6

    .line 148
    move-object v3, v9

    .line 149
    goto :goto_8

    .line 150
    :cond_d
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 153
    move-object v2, p1

    .line 154
    move-object v3, p2

    .line 155
    :goto_8
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 158
    move-result-object p1

    .line 159
    if-eqz p1, :cond_e

    .line 161
    new-instance v0, Landroidx/compose/ui/viewinterop/o$a;

    .line 163
    move-object v1, p0

    .line 164
    move/from16 v5, p5

    .line 166
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/viewinterop/o$a;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;II)V

    .line 169
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 171
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 174
    :cond_e
    return-void
.end method

.method public static final b(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 16
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x37cf
        key = -0xabaf393
        startOffset = 0x2d6c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v6, p6

    .line 5
    const v0, -0xabaf393

    .line 8
    move-object/from16 v2, p5

    .line 10
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v2, v6, 0x6

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v6

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v6

    .line 30
    :goto_1
    and-int/lit8 v3, p7, 0x2

    .line 32
    if-eqz v3, :cond_3

    .line 34
    or-int/lit8 v2, v2, 0x30

    .line 36
    :cond_2
    move-object/from16 v4, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v4, v6, 0x30

    .line 41
    if-nez v4, :cond_2

    .line 43
    move-object/from16 v4, p1

    .line 45
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_4

    .line 51
    const/16 v5, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v5, 0x10

    .line 56
    :goto_2
    or-int/2addr v2, v5

    .line 57
    :goto_3
    and-int/lit8 v5, p7, 0x4

    .line 59
    if-eqz v5, :cond_6

    .line 61
    or-int/lit16 v2, v2, 0x180

    .line 63
    :cond_5
    move-object/from16 v8, p2

    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v8, v6, 0x180

    .line 68
    if-nez v8, :cond_5

    .line 70
    move-object/from16 v8, p2

    .line 72
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 75
    move-result v9

    .line 76
    if-eqz v9, :cond_7

    .line 78
    const/16 v9, 0x100

    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v9, 0x80

    .line 83
    :goto_4
    or-int/2addr v2, v9

    .line 84
    :goto_5
    and-int/lit8 v9, p7, 0x8

    .line 86
    if-eqz v9, :cond_9

    .line 88
    or-int/lit16 v2, v2, 0xc00

    .line 90
    :cond_8
    move-object/from16 v10, p3

    .line 92
    goto :goto_7

    .line 93
    :cond_9
    and-int/lit16 v10, v6, 0xc00

    .line 95
    if-nez v10, :cond_8

    .line 97
    move-object/from16 v10, p3

    .line 99
    invoke-interface {v7, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 102
    move-result v11

    .line 103
    if-eqz v11, :cond_a

    .line 105
    const/16 v11, 0x800

    .line 107
    goto :goto_6

    .line 108
    :cond_a
    const/16 v11, 0x400

    .line 110
    :goto_6
    or-int/2addr v2, v11

    .line 111
    :goto_7
    and-int/lit8 v11, p7, 0x10

    .line 113
    if-eqz v11, :cond_c

    .line 115
    or-int/lit16 v2, v2, 0x6000

    .line 117
    :cond_b
    move-object/from16 v12, p4

    .line 119
    goto :goto_9

    .line 120
    :cond_c
    and-int/lit16 v12, v6, 0x6000

    .line 122
    if-nez v12, :cond_b

    .line 124
    move-object/from16 v12, p4

    .line 126
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 129
    move-result v13

    .line 130
    if-eqz v13, :cond_d

    .line 132
    const/16 v13, 0x4000

    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const/16 v13, 0x2000

    .line 137
    :goto_8
    or-int/2addr v2, v13

    .line 138
    :goto_9
    and-int/lit16 v13, v2, 0x2493

    .line 140
    const/16 v14, 0x2492

    .line 142
    const/4 v15, 0x0

    .line 143
    if-eq v13, v14, :cond_e

    .line 145
    const/4 v13, 0x1

    .line 146
    goto :goto_a

    .line 147
    :cond_e
    move v13, v15

    .line 148
    :goto_a
    and-int/lit8 v14, v2, 0x1

    .line 150
    invoke-interface {v7, v13, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 153
    move-result v13

    .line 154
    if-eqz v13, :cond_1a

    .line 156
    if-eqz v3, :cond_f

    .line 158
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 160
    goto :goto_b

    .line 161
    :cond_f
    move-object v3, v4

    .line 162
    :goto_b
    if-eqz v5, :cond_10

    .line 164
    const/4 v5, 0x0

    .line 165
    goto :goto_c

    .line 166
    :cond_10
    move-object v5, v8

    .line 167
    :goto_c
    if-eqz v9, :cond_11

    .line 169
    sget-object v8, Landroidx/compose/ui/viewinterop/o;->a:Lkotlin/jvm/functions/Function1;

    .line 171
    goto :goto_d

    .line 172
    :cond_11
    move-object v8, v10

    .line 173
    :goto_d
    if-eqz v11, :cond_12

    .line 175
    sget-object v9, Landroidx/compose/ui/viewinterop/o;->a:Lkotlin/jvm/functions/Function1;

    .line 177
    goto :goto_e

    .line 178
    :cond_12
    move-object v9, v12

    .line 179
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 182
    move-result v10

    .line 183
    if-eqz v10, :cond_13

    .line 185
    const/4 v10, -0x1

    .line 186
    const-string v11, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:199)"

    .line 188
    invoke-static {v0, v2, v10, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 191
    :cond_13
    invoke-static {v7, v15}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 194
    move-result-wide v10

    .line 195
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 198
    move-result v0

    .line 199
    invoke-static {v3}, Landroidx/compose/ui/viewinterop/r;->e(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 202
    move-result-object v10

    .line 203
    invoke-static {v7, v10}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 206
    move-result-object v10

    .line 207
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 210
    move-result-object v11

    .line 211
    invoke-interface {v7, v11}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 214
    move-result-object v11

    .line 215
    check-cast v11, Landroidx/compose/ui/unit/e;

    .line 217
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 220
    move-result-object v12

    .line 221
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 224
    move-result-object v12

    .line 225
    move-object v13, v12

    .line 226
    check-cast v13, Landroidx/compose/ui/unit/x;

    .line 228
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 231
    move-result-object v14

    .line 232
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 235
    move-result-object v12

    .line 236
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 239
    move-result-object v12

    .line 240
    check-cast v12, Landroidx/lifecycle/o0;

    .line 242
    invoke-static {}, Lq3/b;->c()Landroidx/compose/runtime/g6;

    .line 245
    move-result-object v15

    .line 246
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 249
    move-result-object v15

    .line 250
    check-cast v15, Landroidx/savedstate/m;

    .line 252
    if-eqz v5, :cond_16

    .line 254
    const/16 p1, 0x0

    .line 256
    const v4, 0x4e50c9b8    # 8.757202E8f

    .line 259
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 262
    and-int/lit8 v2, v2, 0xe

    .line 264
    invoke-static {v1, v7, v2}, Landroidx/compose/ui/viewinterop/o;->d(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;

    .line 267
    move-result-object v2

    .line 268
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 271
    move-result-object v4

    .line 272
    instance-of v4, v4, Landroidx/compose/ui/node/t2;

    .line 274
    if-eqz v4, :cond_15

    .line 276
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->A()V

    .line 279
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 282
    move-result v4

    .line 283
    if-eqz v4, :cond_14

    .line 285
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 288
    :goto_f
    move-object v4, v9

    .line 289
    move v9, v0

    .line 290
    move-object v0, v8

    .line 291
    move-object v8, v10

    .line 292
    move-object v10, v11

    .line 293
    move-object v11, v12

    .line 294
    move-object v12, v15

    .line 295
    goto :goto_10

    .line 296
    :cond_14
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->v()V

    .line 299
    goto :goto_f

    .line 300
    :goto_10
    invoke-static/range {v7 .. v14}, Landroidx/compose/ui/viewinterop/o;->g(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;ILandroidx/compose/ui/unit/e;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/z0;)V

    .line 303
    sget-object v2, Landroidx/compose/ui/viewinterop/o$b;->b:Landroidx/compose/ui/viewinterop/o$b;

    .line 305
    invoke-static {v7, v5, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 308
    sget-object v2, Landroidx/compose/ui/viewinterop/o$c;->b:Landroidx/compose/ui/viewinterop/o$c;

    .line 310
    invoke-static {v7, v4, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 313
    sget-object v2, Landroidx/compose/ui/viewinterop/o$d;->b:Landroidx/compose/ui/viewinterop/o$d;

    .line 315
    invoke-static {v7, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 318
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->y()V

    .line 321
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 324
    goto :goto_12

    .line 325
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 328
    throw p1

    .line 329
    :cond_16
    move-object v4, v9

    .line 330
    const/16 p1, 0x0

    .line 332
    move v9, v0

    .line 333
    move-object v0, v8

    .line 334
    move-object v8, v10

    .line 335
    move-object v10, v11

    .line 336
    move-object v11, v12

    .line 337
    move-object v12, v15

    .line 338
    const v15, 0x4e5ddecf    # 9.305917E8f

    .line 341
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->N(I)V

    .line 344
    and-int/lit8 v2, v2, 0xe

    .line 346
    invoke-static {v1, v7, v2}, Landroidx/compose/ui/viewinterop/o;->d(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;

    .line 349
    move-result-object v2

    .line 350
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 353
    move-result-object v15

    .line 354
    instance-of v15, v15, Landroidx/compose/ui/node/t2;

    .line 356
    if-eqz v15, :cond_19

    .line 358
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->e0()V

    .line 361
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 364
    move-result v15

    .line 365
    if-eqz v15, :cond_17

    .line 367
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 370
    goto :goto_11

    .line 371
    :cond_17
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->v()V

    .line 374
    :goto_11
    invoke-static/range {v7 .. v14}, Landroidx/compose/ui/viewinterop/o;->g(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;ILandroidx/compose/ui/unit/e;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/z0;)V

    .line 377
    sget-object v2, Landroidx/compose/ui/viewinterop/o$e;->b:Landroidx/compose/ui/viewinterop/o$e;

    .line 379
    invoke-static {v7, v4, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 382
    sget-object v2, Landroidx/compose/ui/viewinterop/o$f;->b:Landroidx/compose/ui/viewinterop/o$f;

    .line 384
    invoke-static {v7, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 387
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->y()V

    .line 390
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 393
    :goto_12
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 396
    move-result v2

    .line 397
    if-eqz v2, :cond_18

    .line 399
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 402
    :cond_18
    move-object v2, v3

    .line 403
    move-object v3, v5

    .line 404
    move-object v5, v4

    .line 405
    move-object v4, v0

    .line 406
    goto :goto_13

    .line 407
    :cond_19
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 410
    throw p1

    .line 411
    :cond_1a
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 414
    move-object v2, v4

    .line 415
    move-object v3, v8

    .line 416
    move-object v4, v10

    .line 417
    move-object v5, v12

    .line 418
    :goto_13
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 421
    move-result-object v8

    .line 422
    if-eqz v8, :cond_1b

    .line 424
    new-instance v0, Landroidx/compose/ui/viewinterop/o$g;

    .line 426
    move/from16 v7, p7

    .line 428
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/viewinterop/o$g;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;II)V

    .line 431
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 433
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 436
    :cond_1b
    return-void
.end method

.method public static final synthetic c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/viewinterop/o;->f(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;
    .locals 10
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3aa0
        key = 0x7907de51
        startOffset = 0x37e5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/node/l0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:252)"

    .line 9
    const v1, 0x7907de51

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, v0}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 20
    move-result-wide v1

    .line 21
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 24
    move-result v8

    .line 25
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 28
    move-result-object v1

    .line 29
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    move-object v4, v1

    .line 34
    check-cast v4, Landroid/content/Context;

    .line 36
    invoke-static {p1, v0}, Landroidx/compose/runtime/a0;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/m0;

    .line 39
    move-result-object v6

    .line 40
    invoke-static {}, Landroidx/compose/runtime/saveable/z;->g()Landroidx/compose/runtime/g6;

    .line 43
    move-result-object v1

    .line 44
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    move-object v7, v1

    .line 49
    check-cast v7, Landroidx/compose/runtime/saveable/w;

    .line 51
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 54
    move-result-object v1

    .line 55
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 58
    move-result-object v1

    .line 59
    move-object v9, v1

    .line 60
    check-cast v9, Landroid/view/View;

    .line 62
    invoke-interface {p1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v1

    .line 66
    and-int/lit8 v2, p2, 0xe

    .line 68
    xor-int/lit8 v2, v2, 0x6

    .line 70
    const/4 v3, 0x4

    .line 71
    if-le v2, v3, :cond_1

    .line 73
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_2

    .line 79
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 81
    if-ne p2, v3, :cond_3

    .line 83
    :cond_2
    const/4 v0, 0x1

    .line 84
    :cond_3
    or-int p2, v1, v0

    .line 86
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 89
    move-result v0

    .line 90
    or-int/2addr p2, v0

    .line 91
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 94
    move-result v0

    .line 95
    or-int/2addr p2, v0

    .line 96
    invoke-interface {p1, v8}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 99
    move-result v0

    .line 100
    or-int/2addr p2, v0

    .line 101
    invoke-interface {p1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v0

    .line 105
    or-int/2addr p2, v0

    .line 106
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 109
    move-result-object v0

    .line 110
    if-nez p2, :cond_4

    .line 112
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 114
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 117
    move-result-object p2

    .line 118
    if-ne v0, p2, :cond_5

    .line 120
    :cond_4
    new-instance v3, Landroidx/compose/ui/viewinterop/o$i;

    .line 122
    move-object v5, p0

    .line 123
    invoke-direct/range {v3 .. v9}, Landroidx/compose/ui/viewinterop/o$i;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/saveable/w;ILandroid/view/View;)V

    .line 126
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 129
    move-object v0, v3

    .line 130
    :cond_5
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 132
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 135
    move-result p0

    .line 136
    if-eqz p0, :cond_6

    .line 138
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 141
    :cond_6
    return-object v0
.end method

.method public static final e()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/viewinterop/o;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method private static final f(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Landroidx/compose/ui/node/l0;",
            ")",
            "Landroidx/compose/ui/viewinterop/ViewFactoryHolder<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->l0()Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    check-cast p0, Landroidx/compose/ui/viewinterop/ViewFactoryHolder;

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "Required value was null."

    .line 12
    invoke-static {p0}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method

.method private static final g(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;ILandroidx/compose/ui/unit/e;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/z0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Landroidx/compose/runtime/h0;",
            "Landroidx/compose/ui/g0;",
            "I",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/lifecycle/o0;",
            "Landroidx/savedstate/m;",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/compose/runtime/z0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p0, p7, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 10
    sget-object p7, Landroidx/compose/ui/viewinterop/o$j;->b:Landroidx/compose/ui/viewinterop/o$j;

    .line 12
    invoke-static {p0, p1, p7}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 15
    sget-object p1, Landroidx/compose/ui/viewinterop/o$k;->b:Landroidx/compose/ui/viewinterop/o$k;

    .line 17
    invoke-static {p0, p3, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 20
    sget-object p1, Landroidx/compose/ui/viewinterop/o$l;->b:Landroidx/compose/ui/viewinterop/o$l;

    .line 22
    invoke-static {p0, p4, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 25
    sget-object p1, Landroidx/compose/ui/viewinterop/o$m;->b:Landroidx/compose/ui/viewinterop/o$m;

    .line 27
    invoke-static {p0, p5, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 30
    sget-object p1, Landroidx/compose/ui/viewinterop/o$n;->b:Landroidx/compose/ui/viewinterop/o$n;

    .line 32
    invoke-static {p0, p6, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 35
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 42
    move-result-object p2

    .line 43
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 46
    return-void
.end method
