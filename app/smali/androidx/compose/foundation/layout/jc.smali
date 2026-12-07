.class public final Landroidx/compose/foundation/layout/jc;
.super Ljava/lang/Object;
.source "WindowInsets.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u00083\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\".\u0010\u0013\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u000c\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u0012\u0012\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010\".\u0010\u0013\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u000c\u001a\u00020\u000b8F@FX\u0087\u000e\u00a2\u0006\u0012\u0012\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018\"\u0015\u0010\u001f\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001e\"\u0015\u0010!\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010\u001e\"\u0015\u0010#\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010\u001e\"\u0015\u0010%\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010\u001e\"\u0015\u0010\'\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\u001e\"\u0015\u0010)\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010\u001e\"\u0015\u0010+\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008*\u0010\u001e\"\u0015\u0010-\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010\u001e\"\u0015\u0010/\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010\u001e\"\u0015\u00101\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u00080\u0010\u001e\"\u0017\u00105\u001a\u0004\u0018\u000102*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u00083\u00104\"\u0015\u00107\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u00086\u0010\u001e\"\u0015\u00109\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u00088\u0010\u001e\"\u0015\u0010;\u001a\u00020\u001c*\u00020\u001b8G\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010\u001e\"\u001e\u0010?\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008=\u0010>\u001a\u0004\u0008<\u0010\u001e\"\u001e\u0010B\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008A\u0010>\u001a\u0004\u0008@\u0010\u001e\"\u001e\u0010E\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008D\u0010>\u001a\u0004\u0008C\u0010\u001e\"\u001e\u0010H\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008G\u0010>\u001a\u0004\u0008F\u0010\u001e\"\u001e\u0010K\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008J\u0010>\u001a\u0004\u0008I\u0010\u001e\"\u001e\u0010O\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008N\u0010>\u001a\u0004\u0008L\u0010M\"\u001e\u0010R\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008Q\u0010>\u001a\u0004\u0008P\u0010M\"\u001e\u0010U\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008T\u0010>\u001a\u0004\u0008S\u0010M\"\u001e\u0010X\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008W\u0010>\u001a\u0004\u0008V\u0010M\"\u001e\u0010[\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008Z\u0010>\u001a\u0004\u0008Y\u0010M\"\u001e\u0010^\u001a\u00020\u000b*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008]\u0010>\u001a\u0004\u0008\\\u0010M\"\u001e\u0010a\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008`\u0010>\u001a\u0004\u0008_\u0010\u001e\"\u001e\u0010d\u001a\u00020\u001c*\u00020\u001b8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008c\u0010>\u001a\u0004\u0008b\u0010\u001e\u00a8\u0006e"
    }
    d2 = {
        "Landroidx/core/graphics/m;",
        "Landroidx/compose/foundation/layout/u6;",
        "V",
        "(Landroidx/core/graphics/m;)Landroidx/compose/foundation/layout/u6;",
        "insets",
        "",
        "name",
        "Landroidx/compose/foundation/layout/ja;",
        "a",
        "(Landroidx/core/graphics/m;Ljava/lang/String;)Landroidx/compose/foundation/layout/ja;",
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "",
        "value",
        "k",
        "(Landroidx/compose/ui/platform/AbstractComposeView;)Z",
        "T",
        "(Landroidx/compose/ui/platform/AbstractComposeView;Z)V",
        "m",
        "(Landroidx/compose/ui/platform/AbstractComposeView;)V",
        "consumeWindowInsets",
        "Landroidx/compose/ui/platform/ComposeView;",
        "l",
        "(Landroidx/compose/ui/platform/ComposeView;)Z",
        "U",
        "(Landroidx/compose/ui/platform/ComposeView;Z)V",
        "n",
        "(Landroidx/compose/ui/platform/ComposeView;)V",
        "Landroidx/compose/foundation/layout/qa$a;",
        "Landroidx/compose/foundation/layout/qa;",
        "h",
        "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;",
        "captionBar",
        "p",
        "displayCutout",
        "q",
        "ime",
        "v",
        "mandatorySystemGestures",
        "w",
        "navigationBars",
        "C",
        "statusBars",
        "F",
        "systemBars",
        "I",
        "systemGestures",
        "J",
        "tappableElement",
        "M",
        "waterfall",
        "Landroidx/compose/ui/graphics/d4;",
        "o",
        "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/d4;",
        "cutoutPath",
        "A",
        "safeDrawing",
        "B",
        "safeGestures",
        "z",
        "safeContent",
        "i",
        "j",
        "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V",
        "captionBarIgnoringVisibility",
        "x",
        "y",
        "navigationBarsIgnoringVisibility",
        "D",
        "E",
        "statusBarsIgnoringVisibility",
        "G",
        "H",
        "systemBarsIgnoringVisibility",
        "K",
        "L",
        "tappableElementIgnoringVisibility",
        "N",
        "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z",
        "O",
        "isCaptionBarVisible",
        "P",
        "Q",
        "isImeVisible",
        "d",
        "e",
        "areStatusBarsVisible",
        "b",
        "c",
        "areNavigationBarsVisible",
        "f",
        "g",
        "areSystemBarsVisible",
        "R",
        "S",
        "isTappableElementVisible",
        "r",
        "s",
        "imeAnimationSource",
        "t",
        "u",
        "imeAnimationTarget",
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


# direct methods
.method public static final A(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2140
        key = -0x2f269e4
        startOffset = 0x20ea
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSafeDrawing"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:211)"

    .line 10
    const v1, -0x2f269e4

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->q()Landroidx/compose/foundation/layout/qa;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final B(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x22e8
        key = -0x5f064a64
        startOffset = 0x2291
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSafeGestures"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-safeGestures> (WindowInsets.android.kt:219)"

    .line 10
    const v1, -0x5f064a64

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->r()Landroidx/compose/foundation/layout/qa;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final C(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1ba8
        key = -0x283d10ee
        startOffset = 0x1b53
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getStatusBars"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:180)"

    .line 10
    const v1, -0x283d10ee

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->s()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final D(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x28d3
        key = 0x23680994
        startOffset = 0x2864
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getStatusBarsIgnoringVisibility"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-statusBarsIgnoringVisibility> (WindowInsets.android.kt:257)"

    .line 10
    const v1, 0x23680994

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->t()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic E(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final F(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1c73
        key = -0x10dd45b4
        startOffset = 0x1c1e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSystemBars"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:184)"

    .line 10
    const v1, -0x10dd45b4

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->u()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final G(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2a3e
        key = 0x5d41650e
        startOffset = 0x29cf
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSystemBarsIgnoringVisibility"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-systemBarsIgnoringVisibility> (WindowInsets.android.kt:268)"

    .line 10
    const v1, 0x5d41650e

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->v()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic H(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final I(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1d4a
        key = 0x3af63de0
        startOffset = 0x1cf1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSystemGestures"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-systemGestures> (WindowInsets.android.kt:188)"

    .line 10
    const v1, 0x3af63de0

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->w()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final J(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1e24
        key = -0x76dd2864
        startOffset = 0x1dca
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getTappableElement"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-tappableElement> (WindowInsets.android.kt:192)"

    .line 10
    const v1, -0x76dd2864

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->x()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final K(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2bb6
        key = -0x58bd1b44
        startOffset = 0x2b42
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getTappableElementIgnoringVisibility"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-tappableElementIgnoringVisibility> (WindowInsets.android.kt:279)"

    .line 10
    const v1, -0x58bd1b44

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->y()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic L(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final M(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1ef7
        key = 0x73d3813c
        startOffset = 0x1ea3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getWaterfall"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-waterfall> (WindowInsets.android.kt:196)"

    .line 10
    const v1, 0x73d3813c

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->z()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final N(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2ced
        key = -0x1dddd28c
        startOffset = 0x2c8e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "isCaptionBarVisible"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-isCaptionBarVisible> (WindowInsets.android.kt:287)"

    .line 10
    const v1, -0x1dddd28c

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->d()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 30
    move-result p0

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return p0
.end method

.method public static synthetic O(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final P(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2e11
        key = -0x6fac6e60
        startOffset = 0x2db9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "isImeVisible"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-isImeVisible> (WindowInsets.android.kt:295)"

    .line 10
    const v1, -0x6fac6e60

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->j()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 30
    move-result p0

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return p0
.end method

.method public static synthetic Q(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final R(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x32f1
        key = -0x678b95e0
        startOffset = 0x3285
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "isTappableElementVisible"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-isTappableElementVisible> (WindowInsets.android.kt:330)"

    .line 10
    const v1, -0x678b95e0

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->x()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 30
    move-result p0

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return p0
.end method

.method public static synthetic S(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final T(Landroidx/compose/ui/platform/AbstractComposeView;Z)V
    .locals 1
    .param p0    # Landroidx/compose/ui/platform/AbstractComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->K:I

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static final synthetic U(Landroidx/compose/ui/platform/ComposeView;Z)V
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->K:I

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static final V(Landroidx/core/graphics/m;)Landroidx/compose/foundation/layout/u6;
    .locals 4
    .param p0    # Landroidx/core/graphics/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/u6;

    .line 3
    iget v1, p0, Landroidx/core/graphics/m;->a:I

    .line 5
    iget v2, p0, Landroidx/core/graphics/m;->b:I

    .line 7
    iget v3, p0, Landroidx/core/graphics/m;->c:I

    .line 9
    iget p0, p0, Landroidx/core/graphics/m;->d:I

    .line 11
    invoke-direct {v0, v1, v2, v3, p0}, Landroidx/compose/foundation/layout/u6;-><init>(IIII)V

    .line 14
    return-object v0
.end method

.method public static final a(Landroidx/core/graphics/m;Ljava/lang/String;)Landroidx/compose/foundation/layout/ja;
    .locals 1
    .param p0    # Landroidx/core/graphics/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/ja;

    .line 3
    invoke-static {p0}, Landroidx/compose/foundation/layout/jc;->V(Landroidx/core/graphics/m;)Landroidx/compose/foundation/layout/u6;

    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/layout/ja;-><init>(Landroidx/compose/foundation/layout/u6;Ljava/lang/String;)V

    .line 10
    return-object v0
.end method

.method public static final b(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3081
        key = 0x2a567a40
        startOffset = 0x3016
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getAreNavigationBarsVisible"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-areNavigationBarsVisible> (WindowInsets.android.kt:313)"

    .line 10
    const v1, 0x2a567a40

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->n()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 30
    move-result p0

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final d(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2f3f
        key = 0x6028c080
        startOffset = 0x2ee0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getAreStatusBarsVisible"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-areStatusBarsVisible> (WindowInsets.android.kt:303)"

    .line 10
    const v1, 0x6028c080

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->s()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 30
    move-result p0

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final f(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Z
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x31af
        key = 0x76582f20
        startOffset = 0x3150
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getAreSystemBarsVisible"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-areSystemBarsVisible> (WindowInsets.android.kt:321)"

    .line 10
    const v1, 0x76582f20

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->u()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/k;->g()Z

    .line 30
    move-result p0

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return p0
.end method

.method public static synthetic g(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final h(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1469
        key = -0x6d327db8
        startOffset = 0x1414
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCaptionBar"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-captionBar> (WindowInsets.android.kt:141)"

    .line 10
    const v1, -0x6d327db8

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->d()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final i(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x257b
        key = -0x6730cd76
        startOffset = 0x250c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCaptionBarIgnoringVisibility"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-captionBarIgnoringVisibility> (WindowInsets.android.kt:236)"

    .line 10
    const v1, -0x6730cd76

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->e()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final k(Landroidx/compose/ui/platform/AbstractComposeView;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/platform/AbstractComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->K:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, Ljava/lang/Boolean;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    if-eqz p0, :cond_1

    .line 17
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public static final synthetic l(Landroidx/compose/ui/platform/ComposeView;)Z
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->K:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, Ljava/lang/Boolean;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    if-eqz p0, :cond_1

    .line 17
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public static synthetic m(Landroidx/compose/ui/platform/AbstractComposeView;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic n(Landroidx/compose/ui/platform/ComposeView;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Please use AbstractComposeView.consumeWindowInsets"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final o(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/d4;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1fdf
        key = -0x1b13842f
        startOffset = 0x1f8a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCutoutPath"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-cutoutPath> (WindowInsets.android.kt:204)"

    .line 10
    const v1, -0x1b13842f

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->h()Landroidx/compose/ui/graphics/d4;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final p(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x15c0
        key = 0x4ef71d3c
        startOffset = 0x1568
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getDisplayCutout"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:148)"

    .line 10
    const v1, 0x4ef71d3c

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->i()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final q(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1828
        key = -0x576f63e4
        startOffset = 0x17da
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getIme"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-ime> (WindowInsets.android.kt:160)"

    .line 10
    const v1, -0x576f63e4

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->j()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final r(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3495
        key = -0x431e6316
        startOffset = 0x3438
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getImeAnimationSource"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-imeAnimationSource> (WindowInsets.android.kt:340)"

    .line 10
    const v1, -0x431e6316

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->k()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic s(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final t(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x365d
        key = -0x1bcb79aa
        startOffset = 0x3600
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getImeAnimationTarget"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-imeAnimationTarget> (WindowInsets.android.kt:350)"

    .line 10
    const v1, -0x1bcb79aa

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->l()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic u(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final v(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x198a
        key = 0x51a0cdfc
        startOffset = 0x1920
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getMandatorySystemGestures"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-mandatorySystemGestures> (WindowInsets.android.kt:169)"

    .line 10
    const v1, 0x51a0cdfc

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->m()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final w(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1add
        key = 0x5f23b556
        startOffset = 0x1a84
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getNavigationBars"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:176)"

    .line 10
    const v1, 0x5f23b556

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->n()Landroidx/compose/foundation/layout/k;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final x(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2768
        key = -0x76abf628
        startOffset = 0x26f5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getNavigationBarsIgnoringVisibility"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-navigationBarsIgnoringVisibility> (WindowInsets.android.kt:247)"

    .line 10
    const v1, -0x76abf628

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->o()Landroidx/compose/foundation/layout/ja;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static synthetic y(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)V
    .locals 0
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final z(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p0    # Landroidx/compose/foundation/layout/qa$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x241c
        key = -0x78cc6fc4
        startOffset = 0x23c6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getSafeContent"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    const-string v0, "androidx.compose.foundation.layout.<get-safeContent> (WindowInsets.android.kt:226)"

    .line 10
    const v1, -0x78cc6fc4

    .line 13
    invoke-static {v1, p2, p0, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p0, Landroidx/compose/foundation/layout/xa;->y:Landroidx/compose/foundation/layout/xa$a;

    .line 18
    const/4 p2, 0x6

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/layout/xa$a;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/xa;->p()Landroidx/compose/foundation/layout/qa;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method
