.class public final Landroidx/compose/foundation/layout/c0;
.super Ljava/lang/Object;
.source "Box.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,333:1\n81#2,6:334\n88#2,6:349\n96#2:358\n124#2,6:369\n131#2,6:384\n138#2:392\n402#3,9:340\n411#3,3:355\n327#3,9:375\n336#3,2:390\n1047#4,6:359\n30#5:365\n30#5:367\n80#6:366\n80#6:368\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n72#1:334,6\n72#1:349,6\n72#1:358\n234#1:369,6\n234#1:384,6\n234#1:392\n72#1:340,9\n72#1:355,3\n234#1:375,9\n234#1:390,2\n113#1:359,6\n216#1:365\n217#1:367\n216#1:366\n217#1:368\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001aL\u0010\u000c\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0002\u0008\nH\u0087\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001aC\u0010\"\u001a\u00020\u0008*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u0017\u0010$\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008$\u0010%\" \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'\" \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010\'\"\u0014\u0010+\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010*\"\u001a\u0010/\u001a\u00020\u00108\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010*\u001a\u0004\u0008-\u0010.\"\u001a\u00103\u001a\u0004\u0018\u000100*\u00020\u001b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u00102\"\u0018\u00106\u001a\u00020\u0004*\u00020\u001b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u00105\u00a8\u00067"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/e;",
        "contentAlignment",
        "",
        "propagateMinConstraints",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/h0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "c",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "propagate",
        "Landroidx/collection/r2;",
        "Landroidx/compose/ui/layout/f1;",
        "g",
        "(Z)Landroidx/collection/r2;",
        "alignment",
        "k",
        "(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;",
        "m",
        "(Landroidx/compose/ui/e;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;",
        "Landroidx/compose/ui/layout/t2$a;",
        "Landroidx/compose/ui/layout/t2;",
        "placeable",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "",
        "boxWidth",
        "boxHeight",
        "l",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/x;IILandroidx/compose/ui/e;)V",
        "b",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V",
        "a",
        "Landroidx/collection/r2;",
        "Cache1",
        "Cache2",
        "Landroidx/compose/ui/layout/f1;",
        "DefaultBoxMeasurePolicy",
        "d",
        "i",
        "()Landroidx/compose/ui/layout/f1;",
        "EmptyBoxMeasurePolicy",
        "Landroidx/compose/foundation/layout/z;",
        "h",
        "(Landroidx/compose/ui/layout/e1;)Landroidx/compose/foundation/layout/z;",
        "boxChildDataNode",
        "j",
        "(Landroidx/compose/ui/layout/e1;)Z",
        "matchesParentSize",
        "foundation-layout"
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
        "SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,333:1\n81#2,6:334\n88#2,6:349\n96#2:358\n124#2,6:369\n131#2,6:384\n138#2:392\n402#3,9:340\n411#3,3:355\n327#3,9:375\n336#3,2:390\n1047#4,6:359\n30#5:365\n30#5:367\n80#6:366\n80#6:368\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n72#1:334,6\n72#1:349,6\n72#1:358\n234#1:369,6\n234#1:384,6\n234#1:392\n72#1:340,9\n72#1:355,3\n234#1:375,9\n234#1:390,2\n113#1:359,6\n216#1:365\n217#1:367\n216#1:366\n217#1:368\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/e;",
            "Landroidx/compose/ui/layout/f1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/e;",
            "Landroidx/compose/ui/layout/f1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/ui/layout/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/ui/layout/f1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Landroidx/compose/foundation/layout/c0;->g(Z)Landroidx/collection/r2;

    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Landroidx/compose/foundation/layout/c0;->a:Landroidx/collection/r2;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, Landroidx/compose/foundation/layout/c0;->g(Z)Landroidx/collection/r2;

    .line 12
    move-result-object v1

    .line 13
    sput-object v1, Landroidx/compose/foundation/layout/c0;->b:Landroidx/collection/r2;

    .line 15
    new-instance v1, Landroidx/compose/foundation/layout/g0;

    .line 17
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, v2, v0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 26
    sput-object v1, Landroidx/compose/foundation/layout/c0;->c:Landroidx/compose/ui/layout/f1;

    .line 28
    sget-object v0, Landroidx/compose/foundation/layout/c0$a;->a:Landroidx/compose/foundation/layout/c0$a;

    .line 30
    sput-object v0, Landroidx/compose/foundation/layout/c0;->d:Landroidx/compose/ui/layout/f1;

    .line 32
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/g0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/c0;->d(Landroidx/compose/ui/g0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2589
        key = -0xc96ce69
        startOffset = 0x2523
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    const v0, -0xc96ce69

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 13
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 27
    const/4 v4, 0x0

    .line 28
    if-eq v3, v2, :cond_2

    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v2, v4

    .line 33
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 35
    invoke-interface {p1, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_6

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/4 v2, -0x1

    .line 48
    const-string v3, "androidx.compose.foundation.layout.Box (Box.kt:232)"

    .line 50
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    sget-object v0, Landroidx/compose/foundation/layout/c0;->d:Landroidx/compose/ui/layout/f1;

    .line 55
    invoke-static {p1, v4}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 58
    move-result-wide v1

    .line 59
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 62
    move-result v1

    .line 63
    invoke-static {p1, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 66
    move-result-object v2

    .line 67
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 70
    move-result-object v3

    .line 71
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 73
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 76
    move-result-object v5

    .line 77
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 80
    move-result-object v6

    .line 81
    if-eqz v6, :cond_5

    .line 83
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 86
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_4

    .line 92
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 99
    :goto_3
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 102
    move-result-object v5

    .line 103
    invoke-static {p1, v0, v5}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 106
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 109
    move-result-object v0

    .line 110
    invoke-static {p1, v3, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 113
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->a()Lkotlin/jvm/functions/Function1;

    .line 116
    move-result-object v0

    .line 117
    invoke-static {p1, v0}, Landroidx/compose/runtime/q9;->l(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 120
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 123
    move-result-object v0

    .line 124
    invoke-static {p1, v2, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 127
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 134
    move-result-object v1

    .line 135
    invoke-static {p1, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 138
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 141
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_7

    .line 147
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 150
    goto :goto_4

    .line 151
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 154
    const/4 p0, 0x0

    .line 155
    throw p0

    .line 156
    :cond_6
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 159
    :cond_7
    :goto_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 162
    move-result-object p1

    .line 163
    if-eqz p1, :cond_8

    .line 165
    new-instance v0, Landroidx/compose/foundation/layout/a0;

    .line 167
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/layout/a0;-><init>(Landroidx/compose/ui/g0;I)V

    .line 170
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 172
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 175
    :cond_8
    return-void
.end method

.method public static final c(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xde5
        key = 0x3e277f0a
        startOffset = 0xc3b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/e;",
            "Z",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/h0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 7
    :cond_0
    and-int/lit8 v0, p6, 0x2

    .line 9
    if-eqz v0, :cond_1

    .line 11
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 16
    move-result-object p1

    .line 17
    :cond_1
    and-int/lit8 p6, p6, 0x4

    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p6, :cond_2

    .line 22
    move p2, v0

    .line 23
    :cond_2
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p4, v0}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 34
    move-result p2

    .line 35
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 38
    move-result-object p6

    .line 39
    invoke-static {p4, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 42
    move-result-object p0

    .line 43
    sget-object v0, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 45
    invoke-virtual {v0}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 48
    move-result-object v1

    .line 49
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_4

    .line 55
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->A()V

    .line 58
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_3

    .line 64
    invoke-interface {p4, v1}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->v()V

    .line 71
    :goto_0
    invoke-static {v0, p4, p1, p4, p6}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 74
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object p1

    .line 78
    invoke-static {v0, p4, p1, p4}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 81
    move-result-object p1

    .line 82
    invoke-static {p4, p0, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 85
    sget-object p0, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 87
    shr-int/lit8 p1, p5, 0x6

    .line 89
    and-int/lit8 p1, p1, 0x70

    .line 91
    or-int/lit8 p1, p1, 0x6

    .line 93
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p3, p0, p4, p1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->y()V

    .line 103
    return-void

    .line 104
    :cond_4
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 107
    const/4 p0, 0x0

    .line 108
    throw p0
.end method

.method private static final d(Landroidx/compose/ui/g0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p2, p1}, Landroidx/compose/foundation/layout/c0;->b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/layout/e1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/layout/c0;->j(Landroidx/compose/ui/layout/e1;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/x;IILandroidx/compose/ui/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/layout/c0;->l(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/x;IILandroidx/compose/ui/e;)V

    .line 4
    return-void
.end method

.method private static final g(Z)Landroidx/collection/r2;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/e;",
            "Landroidx/compose/ui/layout/f1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/collection/r2;

    .line 3
    const/16 v1, 0x9

    .line 5
    invoke-direct {v0, v1}, Landroidx/collection/r2;-><init>(I)V

    .line 8
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 10
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 13
    move-result-object v2

    .line 14
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 16
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 19
    move-result-object v4

    .line 20
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 23
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->y()Landroidx/compose/ui/e;

    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 32
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->y()Landroidx/compose/ui/e;

    .line 35
    move-result-object v4

    .line 36
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 39
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->A()Landroidx/compose/ui/e;

    .line 45
    move-result-object v2

    .line 46
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 48
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->A()Landroidx/compose/ui/e;

    .line 51
    move-result-object v4

    .line 52
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 55
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 61
    move-result-object v2

    .line 62
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 64
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 67
    move-result-object v4

    .line 68
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 71
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 77
    move-result-object v2

    .line 78
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 80
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 83
    move-result-object v4

    .line 84
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 87
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->k()Landroidx/compose/ui/e;

    .line 93
    move-result-object v2

    .line 94
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 96
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->k()Landroidx/compose/ui/e;

    .line 99
    move-result-object v4

    .line 100
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 103
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->g()Landroidx/compose/ui/e;

    .line 109
    move-result-object v2

    .line 110
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 112
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->g()Landroidx/compose/ui/e;

    .line 115
    move-result-object v4

    .line 116
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 119
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 122
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->c()Landroidx/compose/ui/e;

    .line 125
    move-result-object v2

    .line 126
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 128
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->c()Landroidx/compose/ui/e;

    .line 131
    move-result-object v4

    .line 132
    invoke-direct {v3, v4, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 135
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->e()Landroidx/compose/ui/e;

    .line 141
    move-result-object v2

    .line 142
    new-instance v3, Landroidx/compose/foundation/layout/g0;

    .line 144
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->e()Landroidx/compose/ui/e;

    .line 147
    move-result-object v1

    .line 148
    invoke-direct {v3, v1, p0}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 151
    invoke-virtual {v0, v2, v3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    return-object v0
.end method

.method private static final h(Landroidx/compose/ui/layout/e1;)Landroidx/compose/foundation/layout/z;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/layout/a0;->i()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Landroidx/compose/foundation/layout/z;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    check-cast p0, Landroidx/compose/foundation/layout/z;

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public static final i()Landroidx/compose/ui/layout/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/c0;->d:Landroidx/compose/ui/layout/f1;

    .line 3
    return-object v0
.end method

.method private static final j(Landroidx/compose/ui/layout/e1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/layout/c0;->h(Landroidx/compose/ui/layout/e1;)Landroidx/compose/foundation/layout/z;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/z;->hc()Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public static final k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;
    .locals 1
    .param p0    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object v0, Landroidx/compose/foundation/layout/c0;->a:Landroidx/collection/r2;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Landroidx/compose/foundation/layout/c0;->b:Landroidx/collection/r2;

    .line 8
    :goto_0
    invoke-virtual {v0, p0}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/compose/ui/layout/f1;

    .line 14
    if-nez v0, :cond_1

    .line 16
    new-instance v0, Landroidx/compose/foundation/layout/g0;

    .line 18
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 21
    :cond_1
    return-object v0
.end method

.method private static final l(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/x;IILandroidx/compose/ui/e;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/compose/foundation/layout/c0;->h(Landroidx/compose/ui/layout/e1;)Landroidx/compose/foundation/layout/z;

    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_1

    .line 7
    invoke-virtual {p2}, Landroidx/compose/foundation/layout/z;->gc()Landroidx/compose/ui/e;

    .line 10
    move-result-object p2

    .line 11
    if-nez p2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v0, p2

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move-object v0, p6

    .line 17
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 20
    move-result p2

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 24
    move-result p6

    .line 25
    int-to-long v1, p2

    .line 26
    const/16 p2, 0x20

    .line 28
    shl-long/2addr v1, p2

    .line 29
    int-to-long v3, p6

    .line 30
    const-wide v5, 0xffffffffL

    .line 35
    and-long/2addr v3, v5

    .line 36
    or-long/2addr v1, v3

    .line 37
    int-to-long v3, p4

    .line 38
    shl-long/2addr v3, p2

    .line 39
    int-to-long p4, p5

    .line 40
    and-long/2addr p4, v5

    .line 41
    or-long/2addr v3, p4

    .line 42
    move-object v5, p3

    .line 43
    invoke-interface/range {v0 .. v5}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 46
    move-result-wide p2

    .line 47
    const/4 p5, 0x2

    .line 48
    const/4 p6, 0x0

    .line 49
    const/4 p4, 0x0

    .line 50
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/t2$a;->T(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V

    .line 53
    return-void
.end method

.method public static final m(Landroidx/compose/ui/e;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;
    .locals 5
    .param p0    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x144c
        key = 0x35e7844
        startOffset = 0x12e0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/PublishedApi;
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
    const-string v0, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)"

    .line 9
    const v1, 0x35e7844

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 28
    if-nez p1, :cond_1

    .line 30
    const p0, 0xe903737

    .line 33
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 36
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 39
    sget-object p0, Landroidx/compose/foundation/layout/c0;->c:Landroidx/compose/ui/layout/f1;

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const v0, 0xe90f175

    .line 45
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 48
    and-int/lit8 v0, p3, 0xe

    .line 50
    xor-int/lit8 v0, v0, 0x6

    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v2, 0x1

    .line 54
    const/4 v3, 0x4

    .line 55
    if-le v0, v3, :cond_2

    .line 57
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 63
    :cond_2
    and-int/lit8 v0, p3, 0x6

    .line 65
    if-ne v0, v3, :cond_4

    .line 67
    :cond_3
    move v0, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    move v0, v1

    .line 70
    :goto_0
    and-int/lit8 v3, p3, 0x70

    .line 72
    xor-int/lit8 v3, v3, 0x30

    .line 74
    const/16 v4, 0x20

    .line 76
    if-le v3, v4, :cond_5

    .line 78
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_6

    .line 84
    :cond_5
    and-int/lit8 p3, p3, 0x30

    .line 86
    if-ne p3, v4, :cond_7

    .line 88
    :cond_6
    move v1, v2

    .line 89
    :cond_7
    or-int p3, v0, v1

    .line 91
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    if-nez p3, :cond_8

    .line 97
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 99
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 102
    move-result-object p3

    .line 103
    if-ne v0, p3, :cond_9

    .line 105
    :cond_8
    new-instance v0, Landroidx/compose/foundation/layout/g0;

    .line 107
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/layout/g0;-><init>(Landroidx/compose/ui/e;Z)V

    .line 110
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 113
    :cond_9
    move-object p0, v0

    .line 114
    check-cast p0, Landroidx/compose/foundation/layout/g0;

    .line 116
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 119
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_a

    .line 125
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 128
    :cond_a
    return-object p0
.end method
