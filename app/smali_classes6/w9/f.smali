.class public final Lw9/f;
.super Ljava/lang/Object;
.source "TabletUtils.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTabletUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabletUtils.kt\ncom/sand/airdroidkid/common/ui/chatui/util/TabletUtilsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,61:1\n75#2:62\n75#2:63\n75#2:64\n75#2:65\n118#3:66\n118#3:68\n118#3:69\n66#4:67\n*S KotlinDebug\n*F\n+ 1 TabletUtils.kt\ncom/sand/airdroidkid/common/ui/chatui/util/TabletUtilsKt\n*L\n18#1:62\n24#1:63\n30#1:64\n37#1:65\n38#1:66\n50#1:68\n54#1:69\n39#1:67\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0002\u001a\u001d\u0010\u0008\u001a\u00020\u0005*\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001d\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0008\u0008\u0002\u0010\r\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\t\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0010\u00a8\u0006\u0013"
    }
    d2 = {
        "",
        "b",
        "(Landroidx/compose/runtime/h0;I)Z",
        "c",
        "a",
        "Landroidx/compose/ui/g0;",
        "",
        "marginPercentage",
        "d",
        "(Landroidx/compose/ui/g0;FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/unit/i;",
        "e",
        "(Landroidx/compose/runtime/h0;I)F",
        "maxWidthDp",
        "f",
        "",
        "I",
        "TABLET_MIN_WIDTH_DP",
        "SMALL_SCREEN_MAX_WIDTH_DP",
        "common_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTabletUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabletUtils.kt\ncom/sand/airdroidkid/common/ui/chatui/util/TabletUtilsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,61:1\n75#2:62\n75#2:63\n75#2:64\n75#2:65\n118#3:66\n118#3:68\n118#3:69\n66#4:67\n*S KotlinDebug\n*F\n+ 1 TabletUtils.kt\ncom/sand/airdroidkid/common/ui/chatui/util/TabletUtilsKt\n*L\n18#1:62\n24#1:63\n30#1:64\n37#1:65\n38#1:66\n50#1:68\n54#1:69\n39#1:67\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x258

.field private static final b:I = 0x170


# direct methods
.method public static final a(Landroidx/compose/runtime/h0;I)Z
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x432
        key = -0x6fa97258
        startOffset = 0x39b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.util.isSmallScreen (TabletUtils.kt:28)"

    .line 10
    const v2, -0x6fa97258

    .line 13
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroid/content/res/Configuration;

    .line 26
    iget p0, p0, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 28
    const/16 p1, 0x170

    .line 30
    if-gt p0, p1, :cond_1

    .line 32
    const/4 p0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 44
    :cond_2
    return p0
.end method

.method public static final b(Landroidx/compose/runtime/h0;I)Z
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2ce
        key = -0x38f6315
        startOffset = 0x23a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.util.isTablet (TabletUtils.kt:16)"

    .line 10
    const v2, -0x38f6315

    .line 13
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroid/content/res/Configuration;

    .line 26
    iget p0, p0, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 28
    const/16 p1, 0x258

    .line 30
    if-lt p0, p1, :cond_1

    .line 32
    const/4 p0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 44
    :cond_2
    return p0
.end method

.method public static final c(Landroidx/compose/runtime/h0;I)Z
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x38d
        key = -0x420172b6
        startOffset = 0x2dc
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.util.isTabletLandscape (TabletUtils.kt:22)"

    .line 10
    const v2, -0x420172b6

    .line 13
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/content/res/Configuration;

    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-static {p0, v0}, Lw9/f;->b(Landroidx/compose/runtime/h0;I)Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 33
    iget p0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 35
    const/4 p1, 0x2

    .line 36
    if-ne p0, p1, :cond_1

    .line 38
    const/4 v0, 0x1

    .line 39
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_2

    .line 45
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 48
    :cond_2
    return v0
.end method

.method public static final d(Landroidx/compose/ui/g0;FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5ed
        key = -0x36dc3251
        startOffset = 0x440
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    and-int/2addr p4, v0

    .line 8
    if-eqz p4, :cond_0

    .line 10
    const p1, 0x3d4ccccd    # 0.05f

    .line 13
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 16
    move-result p4

    .line 17
    if-eqz p4, :cond_1

    .line 19
    const-string p4, "com.sand.airdroidkid.common.ui.chatui.util.screenHorizontalMargin (TabletUtils.kt:34)"

    .line 21
    const v1, -0x36dc3251

    .line 24
    const/4 v2, -0x1

    .line 25
    invoke-static {v1, p3, v2, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 28
    :cond_1
    const/4 p3, 0x0

    .line 29
    invoke-static {p2, p3}, Lw9/f;->b(Landroidx/compose/runtime/h0;I)Z

    .line 32
    move-result p3

    .line 33
    const/4 p4, 0x0

    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz p3, :cond_2

    .line 37
    const p3, -0x22819be3

    .line 40
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 43
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b()Landroidx/compose/runtime/g6;

    .line 46
    move-result-object p3

    .line 47
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 50
    move-result-object p3

    .line 51
    check-cast p3, Landroid/content/res/Configuration;

    .line 53
    iget p3, p3, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 55
    int-to-float p3, p3

    .line 56
    mul-float/2addr p3, p1

    .line 57
    invoke-static {p0, v1, v0, p4}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 60
    move-result-object p0

    .line 61
    const/4 p1, 0x2

    .line 62
    invoke-static {p0, p3, v1, p1, p4}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 65
    move-result-object p0

    .line 66
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    const p1, -0x227d6cd0

    .line 73
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 76
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 79
    invoke-static {p0, v1, v0, p4}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 82
    move-result-object p0

    .line 83
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_3

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 92
    :cond_3
    return-object p0
.end method

.method public static final e(Landroidx/compose/runtime/h0;I)F
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x64d
        key = -0x1e16182f
        startOffset = 0x5fb
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.util.tabletMaxWidth (TabletUtils.kt:48)"

    .line 10
    const v2, -0x1e16182f

    .line 13
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    invoke-static {p0, p1}, Lw9/f;->b(Landroidx/compose/runtime/h0;I)Z

    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 23
    const/16 p0, 0x2d0

    .line 25
    int-to-float p0, p0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    sget-object p0, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 35
    move-result p0

    .line 36
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 45
    :cond_2
    return p0
.end method

.method public static final f(Landroidx/compose/ui/g0;FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;
    .locals 3
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x701
        key = 0x2a611c37
        startOffset = 0x65b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "$this$tabletMaxWidth"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    and-int/2addr p4, v0

    .line 8
    if-eqz p4, :cond_0

    .line 10
    const/16 p1, 0x294

    .line 12
    int-to-float p1, p1

    .line 13
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 16
    move-result p4

    .line 17
    if-eqz p4, :cond_1

    .line 19
    const/4 p4, -0x1

    .line 20
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.util.tabletMaxWidth (TabletUtils.kt:53)"

    .line 22
    const v2, 0x2a611c37    # 1.9993803E-13f

    .line 25
    invoke-static {v2, p3, p4, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 28
    :cond_1
    const/4 p3, 0x0

    .line 29
    invoke-static {p2, p3}, Lw9/f;->b(Landroidx/compose/runtime/h0;I)Z

    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_2

    .line 35
    const/4 p2, 0x0

    .line 36
    const/4 p3, 0x0

    .line 37
    invoke-static {p0, p2, p1, v0, p3}, Landroidx/compose/foundation/layout/u9;->D(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 40
    move-result-object p0

    .line 41
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_3

    .line 47
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 50
    :cond_3
    return-object p0
.end method
