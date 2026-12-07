.class public final Landroidx/compose/foundation/lazy/layout/i3;
.super Ljava/lang/Object;
.source "PrefetchScheduler.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,302:1\n75#2:303\n1047#3,6:304\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n*L\n41#1:303\n42#1:304,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0006*\u0001\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0005\u0012\u0004\u0008\u0004\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/h3;",
        "androidx/compose/foundation/lazy/layout/i3$a",
        "a",
        "Landroidx/compose/foundation/lazy/layout/i3$a;",
        "()V",
        "RobolectricImpl",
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
        "SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,302:1\n75#2:303\n1047#3,6:304\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt\n*L\n41#1:303\n42#1:304,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/lazy/layout/i3$a;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "toLowerCase(...)"

    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v1, "robolectric"

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    new-instance v0, Landroidx/compose/foundation/lazy/layout/i3$a;

    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    sput-object v0, Landroidx/compose/foundation/lazy/layout/i3;->a:Landroidx/compose/foundation/lazy/layout/i3$a;

    .line 33
    return-void
.end method

.method private static synthetic a()V
    .locals 0
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/h3;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x732
        key = 0x440f9293
        startOffset = 0x4f9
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
    const-string v0, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:36)"

    .line 9
    const v1, 0x440f9293

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p1, Landroidx/compose/foundation/lazy/layout/i3;->a:Landroidx/compose/foundation/lazy/layout/i3$a;

    .line 18
    if-eqz p1, :cond_1

    .line 20
    const v0, 0x503387d0

    .line 23
    invoke-interface {p0, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 26
    :goto_0
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    const p1, 0x50344781

    .line 33
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 36
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroid/view/View;

    .line 46
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result v0

    .line 50
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 53
    move-result-object v1

    .line 54
    if-nez v0, :cond_2

    .line 56
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    if-ne v1, v0, :cond_5

    .line 64
    :cond_2
    sget v0, Landroidx/compose/foundation/x5$a;->a:I

    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 69
    move-result-object v0

    .line 70
    instance-of v1, v0, Landroidx/compose/foundation/lazy/layout/h3;

    .line 72
    if-eqz v1, :cond_3

    .line 74
    check-cast v0, Landroidx/compose/foundation/lazy/layout/h3;

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const/4 v0, 0x0

    .line 78
    :goto_1
    if-nez v0, :cond_4

    .line 80
    new-instance v0, Landroidx/compose/foundation/lazy/layout/b;

    .line 82
    invoke-direct {v0, p1}, Landroidx/compose/foundation/lazy/layout/b;-><init>(Landroid/view/View;)V

    .line 85
    sget v1, Landroidx/compose/foundation/x5$a;->a:I

    .line 87
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 90
    :cond_4
    move-object v1, v0

    .line 91
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 94
    :cond_5
    move-object p1, v1

    .line 95
    check-cast p1, Landroidx/compose/foundation/lazy/layout/h3;

    .line 97
    goto :goto_0

    .line 98
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_6

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 107
    :cond_6
    return-object p1
.end method
