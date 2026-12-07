.class public final Landroidx/compose/foundation/text/contextmenu/provider/j;
.super Ljava/lang/Object;
.source "BasicTextContextMenuProvider.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,160:1\n1047#2,6:161\n1047#2,6:167\n1047#2,6:173\n1047#2,6:187\n1047#2,6:225\n85#3,5:179\n85#4:184\n117#4,2:185\n70#5:193\n67#5,9:194\n77#5:234\n81#6,6:203\n88#6,6:218\n96#6:233\n402#7,9:209\n411#7:224\n412#7,2:231\n68#8,5:235\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n82#1:161,6\n108#1:167,6\n109#1:173,6\n90#1:187,6\n93#1:225,6\n93#1:179,5\n82#1:184\n82#1:185,2\n88#1:193\n88#1:194,9\n88#1:234\n88#1:203,6\n88#1:218,6\n88#1:233\n88#1:209,9\n88#1:224\n88#1:231,2\n109#1:235,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u008a\u0001\u0010\u0011\u001a\u00020\r2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002V\u0010\u000f\u001aR\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\u0003\u00a2\u0006\u0002\u0008\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\n\u00a2\u0006\u0002\u0008\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0092\u0001\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002V\u0010\u000f\u001aR\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\u0003\u00a2\u0006\u0002\u0008\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\n\u00a2\u0006\u0002\u0008\u000eH\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001ag\u0010\u0018\u001a\u00020\u00172V\u0010\u000f\u001aR\u0012\u0013\u0012\u00110\u0004\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\u0003\u00a2\u0006\u0002\u0008\u000eH\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b\u00b2\u0006\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/foundation/text/contextmenu/provider/l;",
        "providableCompositionLocal",
        "Lkotlin/Function3;",
        "La0/h;",
        "Lkotlin/ParameterName;",
        "name",
        "session",
        "Landroidx/compose/foundation/text/contextmenu/provider/k;",
        "dataProvider",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/j0;",
        "anchorLayoutCoordinates",
        "",
        "Landroidx/compose/runtime/q;",
        "contextMenu",
        "content",
        "g",
        "(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "h",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/foundation/text/contextmenu/provider/c;",
        "p",
        "(Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/contextmenu/provider/c;",
        "layoutCoordinates",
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
        "SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,160:1\n1047#2,6:161\n1047#2,6:167\n1047#2,6:173\n1047#2,6:187\n1047#2,6:225\n85#3,5:179\n85#4:184\n117#4,2:185\n70#5:193\n67#5,9:194\n77#5:234\n81#6,6:203\n88#6,6:218\n96#6:233\n402#7,9:209\n411#7:224\n412#7,2:231\n68#8,5:235\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n82#1:161,6\n108#1:167,6\n109#1:173,6\n90#1:187,6\n93#1:225,6\n93#1:179,5\n82#1:184\n82#1:185,2\n88#1:193\n88#1:194,9\n88#1:234\n88#1:203,6\n88#1:218,6\n88#1:233\n88#1:209,9\n88#1:224\n88#1:231,2\n109#1:235,5\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/text/contextmenu/provider/j;->o(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static c(Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/provider/j$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/contextmenu/provider/j$a;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;)V

    .line 6
    return-object p1
.end method

.method public static synthetic d(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/provider/j;->n(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/contextmenu/provider/j;->l(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/contextmenu/provider/j;->i(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .param p0    # Landroidx/compose/runtime/g6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xbf8
        key = 0x7b8a9d9e
        startOffset = 0xa17
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/text/contextmenu/provider/l;",
            ">;",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "La0/h;",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x7b8a9d9e

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 10
    if-nez p3, :cond_1

    .line 12
    invoke-interface {v5, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 18
    const/4 p3, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x2

    .line 21
    :goto_0
    or-int/2addr p3, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p3, p4

    .line 24
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 26
    if-nez v1, :cond_3

    .line 28
    invoke-interface {v5, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    const/16 v1, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 39
    :goto_2
    or-int/2addr p3, v1

    .line 40
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 42
    if-nez v1, :cond_5

    .line 44
    invoke-interface {v5, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 50
    const/16 v1, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v1, 0x80

    .line 55
    :goto_3
    or-int/2addr p3, v1

    .line 56
    :cond_5
    and-int/lit16 v1, p3, 0x93

    .line 58
    const/16 v2, 0x92

    .line 60
    if-eq v1, v2, :cond_6

    .line 62
    const/4 v1, 0x1

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    const/4 v1, 0x0

    .line 65
    :goto_4
    and-int/lit8 v2, p3, 0x1

    .line 67
    invoke-interface {v5, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_8

    .line 73
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_7

    .line 79
    const/4 v1, -0x1

    .line 80
    const-string v2, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:64)"

    .line 82
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 85
    :cond_7
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 87
    shl-int/lit8 p3, p3, 0x3

    .line 89
    and-int/lit8 v0, p3, 0x70

    .line 91
    or-int/lit8 v0, v0, 0x6

    .line 93
    and-int/lit16 v2, p3, 0x380

    .line 95
    or-int/2addr v0, v2

    .line 96
    and-int/lit16 p3, p3, 0x1c00

    .line 98
    or-int v6, v0, p3

    .line 100
    move-object v2, p0

    .line 101
    move-object v3, p1

    .line 102
    move-object v4, p2

    .line 103
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/text/contextmenu/provider/j;->h(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 106
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 109
    move-result p0

    .line 110
    if-eqz p0, :cond_9

    .line 112
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 115
    goto :goto_5

    .line 116
    :cond_8
    move-object v2, p0

    .line 117
    move-object v3, p1

    .line 118
    move-object v4, p2

    .line 119
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 122
    :cond_9
    :goto_5
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_a

    .line 128
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/provider/d;

    .line 130
    invoke-direct {p1, v2, v3, v4, p4}, Landroidx/compose/foundation/text/contextmenu/provider/d;-><init>(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;I)V

    .line 133
    check-cast p0, Landroidx/compose/runtime/m6;

    .line 135
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 138
    :cond_a
    return-void
.end method

.method public static final h(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 6
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/g6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xfb7
        key = -0x2a95dc91
        startOffset = 0xc0f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/text/contextmenu/provider/l;",
            ">;",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "La0/h;",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x2a95dc91

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p4

    .line 8
    and-int/lit8 v1, p5, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int/2addr v1, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p5

    .line 24
    :goto_1
    and-int/lit8 v2, p5, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    and-int/lit16 v2, p5, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit16 v2, p5, 0xc00

    .line 58
    if-nez v2, :cond_7

    .line 60
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_6

    .line 66
    const/16 v2, 0x800

    .line 68
    goto :goto_4

    .line 69
    :cond_6
    const/16 v2, 0x400

    .line 71
    :goto_4
    or-int/2addr v1, v2

    .line 72
    :cond_7
    and-int/lit16 v2, v1, 0x493

    .line 74
    const/16 v3, 0x492

    .line 76
    const/4 v4, 0x1

    .line 77
    if-eq v2, v3, :cond_8

    .line 79
    move v2, v4

    .line 80
    goto :goto_5

    .line 81
    :cond_8
    const/4 v2, 0x0

    .line 82
    :goto_5
    and-int/lit8 v3, v1, 0x1

    .line 84
    invoke-interface {p4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_b

    .line 90
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_9

    .line 96
    const/4 v2, -0x1

    .line 97
    const-string v3, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)"

    .line 99
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 102
    :cond_9
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 105
    move-result-object v0

    .line 106
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 108
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 111
    move-result-object v2

    .line 112
    if-ne v0, v2, :cond_a

    .line 114
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    .line 117
    move-result-object v0

    .line 118
    const/4 v2, 0x0

    .line 119
    invoke-static {v2, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 122
    move-result-object v0

    .line 123
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 126
    :cond_a
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 128
    shr-int/lit8 v1, v1, 0x6

    .line 130
    and-int/lit8 v1, v1, 0xe

    .line 132
    invoke-static {p2, p4, v1}, Landroidx/compose/foundation/text/contextmenu/provider/j;->p(Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/contextmenu/provider/c;

    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 139
    move-result-object v2

    .line 140
    new-instance v3, Landroidx/compose/foundation/text/contextmenu/provider/h;

    .line 142
    invoke-direct {v3, p0, v0, p3, v1}, Landroidx/compose/foundation/text/contextmenu/provider/h;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/contextmenu/provider/c;)V

    .line 145
    const/16 v0, 0x36

    .line 147
    const v1, 0x1059082f

    .line 150
    invoke-static {v1, v4, v3, p4, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 153
    move-result-object v0

    .line 154
    sget v1, Landroidx/compose/runtime/h6;->i:I

    .line 156
    or-int/lit8 v1, v1, 0x30

    .line 158
    invoke-static {v2, v0, p4, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 161
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_c

    .line 167
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 170
    goto :goto_6

    .line 171
    :cond_b
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 174
    :cond_c
    :goto_6
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 177
    move-result-object p4

    .line 178
    if-eqz p4, :cond_d

    .line 180
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/provider/i;

    .line 182
    move-object v1, p0

    .line 183
    move-object v2, p1

    .line 184
    move-object v3, p2

    .line 185
    move-object v4, p3

    .line 186
    move v5, p5

    .line 187
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/contextmenu/provider/i;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;I)V

    .line 190
    check-cast p4, Landroidx/compose/runtime/m6;

    .line 192
    invoke-virtual {p4, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 195
    :cond_d
    return-void
.end method

.method private static final i(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/foundation/text/contextmenu/provider/j;->g(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final j(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/layout/j0;",
            ">;)",
            "Landroidx/compose/ui/layout/j0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/layout/j0;

    .line 7
    return-object p0
.end method

.method private static final k(Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/ui/layout/j0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method private static final l(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xfb5
        key = 0x1059082f
        startOffset = 0xea7
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p5, 0x1

    .line 13
    invoke-interface {p4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)"

    .line 27
    const v1, 0x1059082f

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p5, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 37
    move-result-object p5

    .line 38
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 40
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    if-ne p5, v1, :cond_2

    .line 46
    new-instance p5, Landroidx/compose/foundation/text/contextmenu/provider/f;

    .line 48
    invoke-direct {p5, p1}, Landroidx/compose/foundation/text/contextmenu/provider/f;-><init>(Landroidx/compose/runtime/e5;)V

    .line 51
    invoke-interface {p4, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 54
    :cond_2
    check-cast p5, Lkotlin/jvm/functions/Function1;

    .line 56
    invoke-static {p0, p5}, Landroidx/compose/ui/layout/x1;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 59
    move-result-object p0

    .line 60
    sget-object p5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 62
    invoke-virtual {p5}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 65
    move-result-object p5

    .line 66
    invoke-static {p5, v3}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 69
    move-result-object p5

    .line 70
    invoke-static {p4, v2}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 73
    move-result-wide v3

    .line 74
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 77
    move-result v1

    .line 78
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 81
    move-result-object v3

    .line 82
    invoke-static {p4, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 85
    move-result-object p0

    .line 86
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 88
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 91
    move-result-object v5

    .line 92
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 95
    move-result-object v6

    .line 96
    if-eqz v6, :cond_5

    .line 98
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->A()V

    .line 101
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 104
    move-result v6

    .line 105
    if-eqz v6, :cond_3

    .line 107
    invoke-interface {p4, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 110
    goto :goto_1

    .line 111
    :cond_3
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->v()V

    .line 114
    :goto_1
    invoke-static {v4, p4, p5, p4, v3}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 117
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object p5

    .line 121
    invoke-static {v4, p4, p5, p4}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 124
    move-result-object p5

    .line 125
    invoke-static {p4, p0, p5}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 128
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    move-result-object p0

    .line 132
    invoke-interface {p2, p4, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 142
    move-result-object p2

    .line 143
    if-ne p0, p2, :cond_4

    .line 145
    new-instance p0, Landroidx/compose/foundation/text/contextmenu/provider/g;

    .line 147
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/contextmenu/provider/g;-><init>(Landroidx/compose/runtime/e5;)V

    .line 150
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 153
    :cond_4
    check-cast p0, Lkotlin/jvm/functions/Function0;

    .line 155
    const/4 p1, 0x6

    .line 156
    invoke-virtual {p3, p0, p4, p1}, Landroidx/compose/foundation/text/contextmenu/provider/c;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 159
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->y()V

    .line 162
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_7

    .line 168
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 171
    goto :goto_2

    .line 172
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 175
    const/4 p0, 0x0

    .line 176
    throw p0

    .line 177
    :cond_6
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 180
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    return-object p0
.end method

.method private static final m(Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final n(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/layout/j0;

    .line 7
    if-eqz p0, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "Required value was null."

    .line 12
    invoke-static {p0}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 15
    new-instance p0, Lkotlin/KotlinNothingValueException;

    .line 17
    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 20
    throw p0
.end method

.method private static final o(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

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
    move-object v4, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/contextmenu/provider/j;->h(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final p(Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/contextmenu/provider/c;
    .locals 3
    .param p0    # Lkotlin/jvm/functions/Function5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x11a4
        key = 0x6030614
        startOffset = 0xfce
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "La0/h;",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/foundation/text/contextmenu/provider/c;"
        }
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
    const-string v0, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)"

    .line 9
    const v1, 0x6030614

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p2, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x4

    .line 22
    if-le v0, v2, :cond_1

    .line 24
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 30
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 32
    if-ne p2, v2, :cond_3

    .line 34
    :cond_2
    const/4 p2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_3
    move p2, v1

    .line 37
    :goto_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    if-nez p2, :cond_4

    .line 43
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 45
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 48
    move-result-object p2

    .line 49
    if-ne v0, p2, :cond_5

    .line 51
    :cond_4
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/provider/c;

    .line 53
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/contextmenu/provider/c;-><init>(Lkotlin/jvm/functions/Function5;)V

    .line 56
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 59
    :cond_5
    check-cast v0, Landroidx/compose/foundation/text/contextmenu/provider/c;

    .line 61
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 64
    move-result p0

    .line 65
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 68
    move-result-object p2

    .line 69
    if-nez p0, :cond_6

    .line 71
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 73
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 76
    move-result-object p0

    .line 77
    if-ne p2, p0, :cond_7

    .line 79
    :cond_6
    new-instance p2, Landroidx/compose/foundation/text/contextmenu/provider/e;

    .line 81
    invoke-direct {p2, v0}, Landroidx/compose/foundation/text/contextmenu/provider/e;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;)V

    .line 84
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 87
    :cond_7
    check-cast p2, Lkotlin/jvm/functions/Function1;

    .line 89
    invoke-static {v0, p2, p1, v1}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_8

    .line 98
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 101
    :cond_8
    return-object v0
.end method

.method private static final q(Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/provider/j$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/contextmenu/provider/j$a;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;)V

    .line 6
    return-object p1
.end method
