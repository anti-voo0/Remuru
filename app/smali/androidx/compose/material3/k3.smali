.class public final Landroidx/compose/material3/k3;
.super Ljava/lang/Object;
.source "BottomSheetScaffold.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/k3$e;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,495:1\n113#2:496\n70#3:497\n67#3,9:498\n77#3:537\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n165#4:596\n163#4,7:597\n79#4,6:610\n86#4,3:625\n89#4,2:634\n93#4:639\n171#4:640\n347#5,9:513\n356#5,3:533\n347#5,9:616\n356#5,3:636\n4206#6,6:525\n4206#6,6:628\n1282#7,6:538\n1282#7,6:544\n1282#7,6:550\n1282#7,6:556\n1282#7,3:569\n1285#7,3:573\n1282#7,6:578\n1282#7,6:584\n1282#7,6:590\n1247#7,6:604\n607#8:562\n604#8,6:563\n605#9:572\n75#10:576\n1#11:577\n59#12:641\n90#13:642\n70#13:644\n70#13:647\n61#14:643\n61#14:646\n22#15:645\n22#15:648\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n*L\n127#1:496\n137#1:497\n137#1:498,9\n137#1:537\n137#1:507,6\n137#1:522,3\n137#1:531,2\n137#1:536\n415#1:596\n415#1:597,7\n415#1:610,6\n415#1:625,3\n415#1:634,2\n415#1:639\n415#1:640\n137#1:513,9\n137#1:533,3\n415#1:616,9\n415#1:636,3\n137#1:525,6\n415#1:628,6\n191#1:538,6\n193#1:544,6\n213#1:550,6\n243#1:556,6\n249#1:569,3\n249#1:573,3\n255#1:578,6\n272#1:584,6\n417#1:590,6\n415#1:604,6\n249#1:562\n249#1:563,6\n249#1:572\n251#1:576\n276#1:641\n276#1:642\n474#1:644\n492#1:647\n474#1:643\n492#1:646\n474#1:645\n492#1:648\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0007\n\u0002\u0008\u0008\u001a\u0087\u0002\u0010\u001f\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\n2\u0015\u0008\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u00032\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u0015\u0008\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u00032\u0019\u0008\u0002\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u00032\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u000f2\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a#\u0010$\u001a\u00020\u00082\u0008\u0008\u0002\u0010\"\u001a\u00020!2\u0008\u0008\u0002\u0010#\u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008$\u0010%\u001a9\u0010*\u001a\u00020!2\u0008\u0008\u0002\u0010\'\u001a\u00020&2\u0014\u0008\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00160\u00002\u0008\u0008\u0002\u0010)\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008*\u0010+\u001a\u008a\u0001\u00102\u001a\u00020\u00022\u0006\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0013\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u00032\u001c\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0004H\u0003\u00a2\u0006\u0004\u00082\u00103\u001as\u00109\u001a\u00020\u00022\u0013\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u00032\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020\u00020\u0014\u00a2\u0006\u0002\u0008\u00032\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00020\u0014\u00a2\u0006\u0002\u0008\u00032\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00020\u0014\u00a2\u0006\u0002\u0008\u00032\u000c\u00107\u001a\u0008\u0012\u0004\u0012\u0002060\u00142\u0006\u00108\u001a\u00020!H\u0003\u00a2\u0006\u0004\u00089\u0010:\u001a\u001b\u0010;\u001a\u00020\u0006*\u00020\u00062\u0006\u0010,\u001a\u00020!H\u0000\u00a2\u0006\u0004\u0008;\u0010<\u001a\u001b\u0010=\u001a\u00020\u0006*\u00020\u00062\u0006\u0010,\u001a\u00020!H\u0000\u00a2\u0006\u0004\u0008=\u0010<\u00a8\u0006>"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "sheetContent",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/material3/r3;",
        "scaffoldState",
        "Landroidx/compose/ui/unit/i;",
        "sheetPeekHeight",
        "sheetMaxWidth",
        "Landroidx/compose/ui/graphics/j5;",
        "sheetShape",
        "Landroidx/compose/ui/graphics/h2;",
        "sheetContainerColor",
        "sheetContentColor",
        "sheetTonalElevation",
        "sheetShadowElevation",
        "Lkotlin/Function0;",
        "sheetDragHandle",
        "",
        "sheetSwipeEnabled",
        "topBar",
        "Landroidx/compose/material3/e10;",
        "snackbarHost",
        "containerColor",
        "contentColor",
        "Landroidx/compose/foundation/layout/g8;",
        "content",
        "k",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/material3/sx;",
        "bottomSheetState",
        "snackbarHostState",
        "w",
        "(Landroidx/compose/material3/sx;Landroidx/compose/material3/e10;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/r3;",
        "Landroidx/compose/material3/ux;",
        "initialValue",
        "confirmValueChange",
        "skipHiddenState",
        "x",
        "(Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;",
        "state",
        "peekHeight",
        "shape",
        "tonalElevation",
        "shadowElevation",
        "dragHandle",
        "o",
        "(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "body",
        "bottomSheet",
        "",
        "sheetOffset",
        "sheetState",
        "l",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/runtime/h0;I)V",
        "B",
        "(Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;)Landroidx/compose/ui/g0;",
        "z",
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
        "SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,495:1\n113#2:496\n70#3:497\n67#3,9:498\n77#3:537\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n165#4:596\n163#4,7:597\n79#4,6:610\n86#4,3:625\n89#4,2:634\n93#4:639\n171#4:640\n347#5,9:513\n356#5,3:533\n347#5,9:616\n356#5,3:636\n4206#6,6:525\n4206#6,6:628\n1282#7,6:538\n1282#7,6:544\n1282#7,6:550\n1282#7,6:556\n1282#7,3:569\n1285#7,3:573\n1282#7,6:578\n1282#7,6:584\n1282#7,6:590\n1247#7,6:604\n607#8:562\n604#8,6:563\n605#9:572\n75#10:576\n1#11:577\n59#12:641\n90#13:642\n70#13:644\n70#13:647\n61#14:643\n61#14:646\n22#15:645\n22#15:648\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material3/BottomSheetScaffoldKt\n*L\n127#1:496\n137#1:497\n137#1:498,9\n137#1:537\n137#1:507,6\n137#1:522,3\n137#1:531,2\n137#1:536\n415#1:596\n415#1:597,7\n415#1:610,6\n415#1:625,3\n415#1:634,2\n415#1:639\n415#1:640\n137#1:513,9\n137#1:533,3\n415#1:616,9\n415#1:636,3\n137#1:525,6\n415#1:628,6\n191#1:538,6\n193#1:544,6\n213#1:550,6\n243#1:556,6\n249#1:569,3\n249#1:573,3\n255#1:578,6\n272#1:584,6\n417#1:590,6\n415#1:604,6\n249#1:562\n249#1:563,6\n249#1:572\n251#1:576\n276#1:641\n276#1:642\n474#1:644\n492#1:647\n474#1:643\n492#1:646\n474#1:645\n492#1:648\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/material3/sx;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/material3/internal/a0;->C()F

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Landroidx/compose/material3/internal/z1;->e()F

    .line 20
    move-result p0

    .line 21
    cmpg-float v1, v0, p0

    .line 23
    const/4 v2, 0x0

    .line 24
    if-gez v1, :cond_0

    .line 26
    sub-float/2addr p0, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move p0, v2

    .line 29
    :goto_0
    cmpl-float v0, p0, v2

    .line 31
    if-lez v0, :cond_1

    .line 33
    const/4 v0, 0x1

    .line 34
    int-to-float v0, v0

    .line 35
    invoke-interface {p1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 38
    move-result-wide v3

    .line 39
    const-wide v5, 0xffffffffL

    .line 44
    and-long/2addr v3, v5

    .line 45
    long-to-int v1, v3

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    move-result v1

    .line 50
    add-float/2addr v1, p0

    .line 51
    invoke-interface {p1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 54
    move-result-wide v3

    .line 55
    and-long/2addr v3, v5

    .line 56
    long-to-int p0, v3

    .line 57
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 60
    move-result p0

    .line 61
    div-float/2addr v1, p0

    .line 62
    div-float/2addr v0, v1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 66
    :goto_1
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/j3;->D(F)V

    .line 69
    const/high16 p0, 0x3f000000    # 0.5f

    .line 71
    invoke-static {p0, v2}, Landroidx/compose/ui/graphics/t5;->a(FF)J

    .line 74
    move-result-wide v0

    .line 75
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/j3;->D2(J)V

    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    return-object p0
.end method

.method public static final B(Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material3/sx;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/e3;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/material3/e3;-><init>(Landroidx/compose/material3/sx;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final C(Landroidx/compose/material3/sx;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/material3/internal/a0;->C()F

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Landroidx/compose/material3/internal/z1;->e()F

    .line 20
    move-result p0

    .line 21
    cmpg-float v1, v0, p0

    .line 23
    const/4 v2, 0x0

    .line 24
    if-gez v1, :cond_0

    .line 26
    sub-float/2addr p0, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move p0, v2

    .line 29
    :goto_0
    cmpl-float v0, p0, v2

    .line 31
    if-lez v0, :cond_1

    .line 33
    invoke-interface {p1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 36
    move-result-wide v0

    .line 37
    const-wide v3, 0xffffffffL

    .line 42
    and-long/2addr v0, v3

    .line 43
    long-to-int v0, v0

    .line 44
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result v0

    .line 48
    add-float/2addr v0, p0

    .line 49
    invoke-interface {p1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 52
    move-result-wide v5

    .line 53
    and-long/2addr v3, v5

    .line 54
    long-to-int p0, v3

    .line 55
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 58
    move-result p0

    .line 59
    div-float/2addr v0, p0

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 63
    :goto_1
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/j3;->D(F)V

    .line 66
    const/high16 p0, 0x3f000000    # 0.5f

    .line 68
    invoke-static {p0, v2}, Landroidx/compose/ui/graphics/t5;->a(FF)J

    .line 71
    move-result-wide v0

    .line 72
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/j3;->D2(J)V

    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/k3;->s(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/sx;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/k3;->C(Landroidx/compose/material3/sx;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/k3;->t(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p25}, Landroidx/compose/material3/k3;->n(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/sx;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/k3;->A(Landroidx/compose/material3/sx;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/k3;->m(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/material3/ux;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic h(Landroidx/compose/material3/sx;FFFLandroidx/compose/material3/internal/a2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/k3;->r(Landroidx/compose/material3/sx;FFFLandroidx/compose/material3/internal/a2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/k3;->p(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/material3/sx;FLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/k3;->q(Landroidx/compose/material3/sx;FLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final k(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 40
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/r3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p20    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p21    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/material3/r3;",
            "FF",
            "Landroidx/compose/ui/graphics/j5;",
            "JJFF",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/e10;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;JJ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/g8;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p22

    .line 3
    move/from16 v1, p23

    .line 5
    move/from16 v2, p24

    .line 7
    const v3, 0x36d73cd8

    .line 10
    move-object/from16 v4, p21

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v2, 0x1

    .line 18
    if-eqz v5, :cond_0

    .line 20
    or-int/lit8 v5, v0, 0x6

    .line 22
    move v8, v5

    .line 23
    move-object/from16 v5, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v5, v0, 0x6

    .line 28
    if-nez v5, :cond_2

    .line 30
    move-object/from16 v5, p0

    .line 32
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 35
    move-result v8

    .line 36
    if-eqz v8, :cond_1

    .line 38
    const/4 v8, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v8, 0x2

    .line 41
    :goto_0
    or-int/2addr v8, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v5, p0

    .line 45
    move v8, v0

    .line 46
    :goto_1
    and-int/lit8 v9, v2, 0x2

    .line 48
    if-eqz v9, :cond_4

    .line 50
    or-int/lit8 v8, v8, 0x30

    .line 52
    :cond_3
    move-object/from16 v12, p1

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    and-int/lit8 v12, v0, 0x30

    .line 57
    if-nez v12, :cond_3

    .line 59
    move-object/from16 v12, p1

    .line 61
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 64
    move-result v13

    .line 65
    if-eqz v13, :cond_5

    .line 67
    const/16 v13, 0x20

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v13, 0x10

    .line 72
    :goto_2
    or-int/2addr v8, v13

    .line 73
    :goto_3
    and-int/lit16 v13, v0, 0x180

    .line 75
    if-nez v13, :cond_8

    .line 77
    and-int/lit8 v13, v2, 0x4

    .line 79
    if-nez v13, :cond_6

    .line 81
    move-object/from16 v13, p2

    .line 83
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v16

    .line 87
    if-eqz v16, :cond_7

    .line 89
    const/16 v16, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_6
    move-object/from16 v13, p2

    .line 94
    :cond_7
    const/16 v16, 0x80

    .line 96
    :goto_4
    or-int v8, v8, v16

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    move-object/from16 v13, p2

    .line 101
    :goto_5
    and-int/lit8 v16, v2, 0x8

    .line 103
    const/16 v17, 0x800

    .line 105
    const/16 v18, 0x400

    .line 107
    if-eqz v16, :cond_a

    .line 109
    or-int/lit16 v8, v8, 0xc00

    .line 111
    :cond_9
    move/from16 v6, p3

    .line 113
    goto :goto_7

    .line 114
    :cond_a
    and-int/lit16 v6, v0, 0xc00

    .line 116
    if-nez v6, :cond_9

    .line 118
    move/from16 v6, p3

    .line 120
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 123
    move-result v19

    .line 124
    if-eqz v19, :cond_b

    .line 126
    move/from16 v19, v17

    .line 128
    goto :goto_6

    .line 129
    :cond_b
    move/from16 v19, v18

    .line 131
    :goto_6
    or-int v8, v8, v19

    .line 133
    :goto_7
    and-int/lit8 v19, v2, 0x10

    .line 135
    const/16 v20, 0x2000

    .line 137
    const/16 v21, 0x4000

    .line 139
    if-eqz v19, :cond_d

    .line 141
    or-int/lit16 v8, v8, 0x6000

    .line 143
    :cond_c
    move/from16 v7, p4

    .line 145
    goto :goto_9

    .line 146
    :cond_d
    and-int/lit16 v7, v0, 0x6000

    .line 148
    if-nez v7, :cond_c

    .line 150
    move/from16 v7, p4

    .line 152
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 155
    move-result v23

    .line 156
    if-eqz v23, :cond_e

    .line 158
    move/from16 v23, v21

    .line 160
    goto :goto_8

    .line 161
    :cond_e
    move/from16 v23, v20

    .line 163
    :goto_8
    or-int v8, v8, v23

    .line 165
    :goto_9
    const/high16 v23, 0x30000

    .line 167
    and-int v24, v0, v23

    .line 169
    const/high16 v25, 0x20000

    .line 171
    const/high16 v26, 0x10000

    .line 173
    if-nez v24, :cond_10

    .line 175
    and-int/lit8 v24, v2, 0x20

    .line 177
    move-object/from16 v10, p5

    .line 179
    if-nez v24, :cond_f

    .line 181
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 184
    move-result v27

    .line 185
    if-eqz v27, :cond_f

    .line 187
    move/from16 v27, v25

    .line 189
    goto :goto_a

    .line 190
    :cond_f
    move/from16 v27, v26

    .line 192
    :goto_a
    or-int v8, v8, v27

    .line 194
    goto :goto_b

    .line 195
    :cond_10
    move-object/from16 v10, p5

    .line 197
    :goto_b
    const/high16 v27, 0x180000

    .line 199
    and-int v28, v0, v27

    .line 201
    const/high16 v29, 0x100000

    .line 203
    if-nez v28, :cond_12

    .line 205
    and-int/lit8 v28, v2, 0x40

    .line 207
    move-wide/from16 v11, p6

    .line 209
    if-nez v28, :cond_11

    .line 211
    invoke-interface {v4, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 214
    move-result v30

    .line 215
    if-eqz v30, :cond_11

    .line 217
    move/from16 v30, v29

    .line 219
    goto :goto_c

    .line 220
    :cond_11
    const/high16 v30, 0x80000

    .line 222
    :goto_c
    or-int v8, v8, v30

    .line 224
    goto :goto_d

    .line 225
    :cond_12
    move-wide/from16 v11, p6

    .line 227
    :goto_d
    const/high16 v30, 0xc00000

    .line 229
    and-int v30, v0, v30

    .line 231
    if-nez v30, :cond_14

    .line 233
    and-int/lit16 v14, v2, 0x80

    .line 235
    move-wide/from16 v5, p8

    .line 237
    if-nez v14, :cond_13

    .line 239
    invoke-interface {v4, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 242
    move-result v14

    .line 243
    if-eqz v14, :cond_13

    .line 245
    const/high16 v14, 0x800000

    .line 247
    goto :goto_e

    .line 248
    :cond_13
    const/high16 v14, 0x400000

    .line 250
    :goto_e
    or-int/2addr v8, v14

    .line 251
    goto :goto_f

    .line 252
    :cond_14
    move-wide/from16 v5, p8

    .line 254
    :goto_f
    and-int/lit16 v14, v2, 0x100

    .line 256
    const/high16 v31, 0x6000000

    .line 258
    if-eqz v14, :cond_15

    .line 260
    or-int v8, v8, v31

    .line 262
    move/from16 v15, p10

    .line 264
    goto :goto_11

    .line 265
    :cond_15
    and-int v31, v0, v31

    .line 267
    move/from16 v15, p10

    .line 269
    if-nez v31, :cond_17

    .line 271
    invoke-interface {v4, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 274
    move-result v32

    .line 275
    if-eqz v32, :cond_16

    .line 277
    const/high16 v32, 0x4000000

    .line 279
    goto :goto_10

    .line 280
    :cond_16
    const/high16 v32, 0x2000000

    .line 282
    :goto_10
    or-int v8, v8, v32

    .line 284
    :cond_17
    :goto_11
    and-int/lit16 v3, v2, 0x200

    .line 286
    const/high16 v33, 0x30000000

    .line 288
    if-eqz v3, :cond_18

    .line 290
    or-int v8, v8, v33

    .line 292
    move/from16 v0, p11

    .line 294
    goto :goto_13

    .line 295
    :cond_18
    and-int v33, v0, v33

    .line 297
    move/from16 v0, p11

    .line 299
    if-nez v33, :cond_1a

    .line 301
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 304
    move-result v33

    .line 305
    if-eqz v33, :cond_19

    .line 307
    const/high16 v33, 0x20000000

    .line 309
    goto :goto_12

    .line 310
    :cond_19
    const/high16 v33, 0x10000000

    .line 312
    :goto_12
    or-int v8, v8, v33

    .line 314
    :cond_1a
    :goto_13
    and-int/lit16 v0, v2, 0x400

    .line 316
    if-eqz v0, :cond_1b

    .line 318
    or-int/lit8 v22, v1, 0x6

    .line 320
    move/from16 v33, v0

    .line 322
    move-object/from16 v0, p12

    .line 324
    goto :goto_15

    .line 325
    :cond_1b
    and-int/lit8 v33, v1, 0x6

    .line 327
    if-nez v33, :cond_1d

    .line 329
    move/from16 v33, v0

    .line 331
    move-object/from16 v0, p12

    .line 333
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 336
    move-result v34

    .line 337
    if-eqz v34, :cond_1c

    .line 339
    const/16 v22, 0x4

    .line 341
    goto :goto_14

    .line 342
    :cond_1c
    const/16 v22, 0x2

    .line 344
    :goto_14
    or-int v22, v1, v22

    .line 346
    goto :goto_15

    .line 347
    :cond_1d
    move/from16 v33, v0

    .line 349
    move-object/from16 v0, p12

    .line 351
    move/from16 v22, v1

    .line 353
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 355
    if-eqz v0, :cond_1e

    .line 357
    or-int/lit8 v22, v22, 0x30

    .line 359
    move/from16 v34, v0

    .line 361
    :goto_16
    move/from16 v0, v22

    .line 363
    goto :goto_18

    .line 364
    :cond_1e
    and-int/lit8 v34, v1, 0x30

    .line 366
    if-nez v34, :cond_20

    .line 368
    move/from16 v34, v0

    .line 370
    move/from16 v0, p13

    .line 372
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 375
    move-result v35

    .line 376
    if-eqz v35, :cond_1f

    .line 378
    const/16 v24, 0x20

    .line 380
    goto :goto_17

    .line 381
    :cond_1f
    const/16 v24, 0x10

    .line 383
    :goto_17
    or-int v22, v22, v24

    .line 385
    goto :goto_16

    .line 386
    :cond_20
    move/from16 v34, v0

    .line 388
    move/from16 v0, p13

    .line 390
    goto :goto_16

    .line 391
    :goto_18
    move/from16 v22, v3

    .line 393
    and-int/lit16 v3, v2, 0x1000

    .line 395
    if-eqz v3, :cond_21

    .line 397
    or-int/lit16 v0, v0, 0x180

    .line 399
    goto :goto_1b

    .line 400
    :cond_21
    move/from16 v24, v0

    .line 402
    and-int/lit16 v0, v1, 0x180

    .line 404
    if-nez v0, :cond_23

    .line 406
    move-object/from16 v0, p14

    .line 408
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 411
    move-result v28

    .line 412
    if-eqz v28, :cond_22

    .line 414
    const/16 v30, 0x100

    .line 416
    goto :goto_19

    .line 417
    :cond_22
    const/16 v30, 0x80

    .line 419
    :goto_19
    or-int v24, v24, v30

    .line 421
    :goto_1a
    move/from16 v0, v24

    .line 423
    goto :goto_1b

    .line 424
    :cond_23
    move-object/from16 v0, p14

    .line 426
    goto :goto_1a

    .line 427
    :goto_1b
    move/from16 v24, v3

    .line 429
    and-int/lit16 v3, v2, 0x2000

    .line 431
    if-eqz v3, :cond_25

    .line 433
    or-int/lit16 v0, v0, 0xc00

    .line 435
    move/from16 v28, v0

    .line 437
    :cond_24
    move-object/from16 v0, p15

    .line 439
    goto :goto_1d

    .line 440
    :cond_25
    move/from16 v28, v0

    .line 442
    and-int/lit16 v0, v1, 0xc00

    .line 444
    if-nez v0, :cond_24

    .line 446
    move-object/from16 v0, p15

    .line 448
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 451
    move-result v30

    .line 452
    if-eqz v30, :cond_26

    .line 454
    goto :goto_1c

    .line 455
    :cond_26
    move/from16 v17, v18

    .line 457
    :goto_1c
    or-int v17, v28, v17

    .line 459
    move/from16 v28, v17

    .line 461
    :goto_1d
    and-int/lit16 v0, v1, 0x6000

    .line 463
    if-nez v0, :cond_29

    .line 465
    and-int/lit16 v0, v2, 0x4000

    .line 467
    if-nez v0, :cond_27

    .line 469
    move-wide/from16 v0, p16

    .line 471
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 474
    move-result v17

    .line 475
    if-eqz v17, :cond_28

    .line 477
    move/from16 v20, v21

    .line 479
    goto :goto_1e

    .line 480
    :cond_27
    move-wide/from16 v0, p16

    .line 482
    :cond_28
    :goto_1e
    or-int v28, v28, v20

    .line 484
    goto :goto_1f

    .line 485
    :cond_29
    move-wide/from16 v0, p16

    .line 487
    :goto_1f
    and-int v17, p23, v23

    .line 489
    const v18, 0x8000

    .line 492
    if-nez v17, :cond_2b

    .line 494
    and-int v17, v2, v18

    .line 496
    move-wide/from16 v0, p18

    .line 498
    if-nez v17, :cond_2a

    .line 500
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 503
    move-result v17

    .line 504
    if-eqz v17, :cond_2a

    .line 506
    goto :goto_20

    .line 507
    :cond_2a
    move/from16 v25, v26

    .line 509
    :goto_20
    or-int v28, v28, v25

    .line 511
    goto :goto_21

    .line 512
    :cond_2b
    move-wide/from16 v0, p18

    .line 514
    :goto_21
    and-int v17, v2, v26

    .line 516
    if-eqz v17, :cond_2c

    .line 518
    or-int v28, v28, v27

    .line 520
    move-object/from16 v0, p20

    .line 522
    goto :goto_23

    .line 523
    :cond_2c
    and-int v17, p23, v27

    .line 525
    move-object/from16 v0, p20

    .line 527
    if-nez v17, :cond_2e

    .line 529
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 532
    move-result v1

    .line 533
    if-eqz v1, :cond_2d

    .line 535
    goto :goto_22

    .line 536
    :cond_2d
    const/high16 v29, 0x80000

    .line 538
    :goto_22
    or-int v28, v28, v29

    .line 540
    :cond_2e
    :goto_23
    const v1, 0x12492493

    .line 543
    and-int/2addr v1, v8

    .line 544
    const v0, 0x12492492

    .line 547
    move/from16 v17, v3

    .line 549
    const/4 v3, 0x0

    .line 550
    if-ne v1, v0, :cond_30

    .line 552
    const v0, 0x92493

    .line 555
    and-int v0, v28, v0

    .line 557
    const v1, 0x92492

    .line 560
    if-eq v0, v1, :cond_2f

    .line 562
    goto :goto_24

    .line 563
    :cond_2f
    move v0, v3

    .line 564
    goto :goto_25

    .line 565
    :cond_30
    :goto_24
    const/4 v0, 0x1

    .line 566
    :goto_25
    and-int/lit8 v1, v8, 0x1

    .line 568
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 571
    move-result v0

    .line 572
    if-eqz v0, :cond_4e

    .line 574
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u0()V

    .line 577
    and-int/lit8 v0, p22, 0x1

    .line 579
    const v20, -0x70001

    .line 582
    const/4 v1, 0x0

    .line 583
    if-eqz v0, :cond_38

    .line 585
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->H()Z

    .line 588
    move-result v0

    .line 589
    if-eqz v0, :cond_31

    .line 591
    goto :goto_26

    .line 592
    :cond_31
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 595
    and-int/lit8 v0, v2, 0x4

    .line 597
    if-eqz v0, :cond_32

    .line 599
    and-int/lit16 v8, v8, -0x381

    .line 601
    :cond_32
    and-int/lit8 v0, v2, 0x20

    .line 603
    if-eqz v0, :cond_33

    .line 605
    and-int v8, v8, v20

    .line 607
    :cond_33
    and-int/lit8 v0, v2, 0x40

    .line 609
    if-eqz v0, :cond_34

    .line 611
    const v0, -0x380001

    .line 614
    and-int/2addr v8, v0

    .line 615
    :cond_34
    and-int/lit16 v0, v2, 0x80

    .line 617
    if-eqz v0, :cond_35

    .line 619
    const v0, -0x1c00001

    .line 622
    and-int/2addr v8, v0

    .line 623
    :cond_35
    and-int/lit16 v0, v2, 0x4000

    .line 625
    if-eqz v0, :cond_36

    .line 627
    const v0, -0xe001

    .line 630
    and-int v28, v28, v0

    .line 632
    :cond_36
    and-int v0, v2, v18

    .line 634
    if-eqz v0, :cond_37

    .line 636
    and-int v28, v28, v20

    .line 638
    :cond_37
    move-object/from16 v0, p1

    .line 640
    move/from16 v1, p11

    .line 642
    move-object/from16 v14, p12

    .line 644
    move/from16 v16, p13

    .line 646
    move-object/from16 v21, p14

    .line 648
    move-object/from16 v17, p15

    .line 650
    move-wide/from16 v23, p16

    .line 652
    move-wide/from16 v25, p18

    .line 654
    move-object v9, v13

    .line 655
    move/from16 v3, v28

    .line 657
    move/from16 v13, p3

    .line 659
    goto/16 :goto_30

    .line 661
    :cond_38
    :goto_26
    if-eqz v9, :cond_39

    .line 663
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 665
    goto :goto_27

    .line 666
    :cond_39
    move-object/from16 v0, p1

    .line 668
    :goto_27
    and-int/lit8 v9, v2, 0x4

    .line 670
    if-eqz v9, :cond_3a

    .line 672
    const/4 v9, 0x3

    .line 673
    invoke-static {v1, v1, v4, v3, v9}, Landroidx/compose/material3/k3;->w(Landroidx/compose/material3/sx;Landroidx/compose/material3/e10;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/r3;

    .line 676
    move-result-object v9

    .line 677
    and-int/lit16 v8, v8, -0x381

    .line 679
    goto :goto_28

    .line 680
    :cond_3a
    move-object v9, v13

    .line 681
    :goto_28
    if-eqz v16, :cond_3b

    .line 683
    sget-object v13, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 685
    invoke-virtual {v13}, Landroidx/compose/material3/y2;->m()F

    .line 688
    move-result v13

    .line 689
    goto :goto_29

    .line 690
    :cond_3b
    move/from16 v13, p3

    .line 692
    :goto_29
    if-eqz v19, :cond_3c

    .line 694
    sget-object v7, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 696
    invoke-virtual {v7}, Landroidx/compose/material3/y2;->l()F

    .line 699
    move-result v7

    .line 700
    :cond_3c
    and-int/lit8 v16, v2, 0x20

    .line 702
    const/4 v1, 0x6

    .line 703
    if-eqz v16, :cond_3d

    .line 705
    sget-object v10, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 707
    invoke-virtual {v10, v4, v1}, Landroidx/compose/material3/y2;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 710
    move-result-object v10

    .line 711
    and-int v8, v8, v20

    .line 713
    :cond_3d
    and-int/lit8 v16, v2, 0x40

    .line 715
    if-eqz v16, :cond_3e

    .line 717
    sget-object v11, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 719
    invoke-virtual {v11, v4, v1}, Landroidx/compose/material3/y2;->f(Landroidx/compose/runtime/h0;I)J

    .line 722
    move-result-wide v11

    .line 723
    const v16, -0x380001

    .line 726
    and-int v8, v8, v16

    .line 728
    :cond_3e
    and-int/lit16 v1, v2, 0x80

    .line 730
    if-eqz v1, :cond_3f

    .line 732
    shr-int/lit8 v1, v8, 0x12

    .line 734
    and-int/lit8 v1, v1, 0xe

    .line 736
    invoke-static {v11, v12, v4, v1}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 739
    move-result-wide v5

    .line 740
    const v1, -0x1c00001

    .line 743
    and-int/2addr v1, v8

    .line 744
    move v8, v1

    .line 745
    :cond_3f
    if-eqz v14, :cond_40

    .line 747
    int-to-float v1, v3

    .line 748
    move v15, v1

    .line 749
    :cond_40
    if-eqz v22, :cond_41

    .line 751
    sget-object v1, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 753
    invoke-virtual {v1}, Landroidx/compose/material3/y2;->g()F

    .line 756
    move-result v1

    .line 757
    goto :goto_2a

    .line 758
    :cond_41
    move/from16 v1, p11

    .line 760
    :goto_2a
    if-eqz v33, :cond_42

    .line 762
    sget-object v14, Landroidx/compose/material3/t6;->a:Landroidx/compose/material3/t6;

    .line 764
    invoke-virtual {v14}, Landroidx/compose/material3/t6;->b()Lkotlin/jvm/functions/Function2;

    .line 767
    move-result-object v14

    .line 768
    goto :goto_2b

    .line 769
    :cond_42
    move-object/from16 v14, p12

    .line 771
    :goto_2b
    if-eqz v34, :cond_43

    .line 773
    const/16 v16, 0x1

    .line 775
    goto :goto_2c

    .line 776
    :cond_43
    move/from16 v16, p13

    .line 778
    :goto_2c
    if-eqz v24, :cond_44

    .line 780
    const/16 v21, 0x0

    .line 782
    goto :goto_2d

    .line 783
    :cond_44
    move-object/from16 v21, p14

    .line 785
    :goto_2d
    if-eqz v17, :cond_45

    .line 787
    sget-object v17, Landroidx/compose/material3/t6;->a:Landroidx/compose/material3/t6;

    .line 789
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/material3/t6;->c()Lkotlin/jvm/functions/Function3;

    .line 792
    move-result-object v17

    .line 793
    goto :goto_2e

    .line 794
    :cond_45
    move-object/from16 v17, p15

    .line 796
    :goto_2e
    and-int/lit16 v3, v2, 0x4000

    .line 798
    if-eqz v3, :cond_46

    .line 800
    sget-object v3, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 802
    move-object/from16 v23, v0

    .line 804
    const/4 v0, 0x6

    .line 805
    invoke-virtual {v3, v4, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 808
    move-result-object v0

    .line 809
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->M0()J

    .line 812
    move-result-wide v24

    .line 813
    const v0, -0xe001

    .line 816
    and-int v28, v28, v0

    .line 818
    move/from16 p1, v1

    .line 820
    move-wide/from16 v0, v24

    .line 822
    goto :goto_2f

    .line 823
    :cond_46
    move-object/from16 v23, v0

    .line 825
    move/from16 p1, v1

    .line 827
    move-wide/from16 v0, p16

    .line 829
    :goto_2f
    and-int v3, v2, v18

    .line 831
    if-eqz v3, :cond_47

    .line 833
    shr-int/lit8 v3, v28, 0xc

    .line 835
    and-int/lit8 v3, v3, 0xe

    .line 837
    invoke-static {v0, v1, v4, v3}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 840
    move-result-wide v24

    .line 841
    and-int v28, v28, v20

    .line 843
    move-wide/from16 v25, v24

    .line 845
    move/from16 v3, v28

    .line 847
    move-wide/from16 v36, v0

    .line 849
    move/from16 v1, p1

    .line 851
    move-object/from16 v0, v23

    .line 853
    move-wide/from16 v23, v36

    .line 855
    goto :goto_30

    .line 856
    :cond_47
    move-wide/from16 v25, v0

    .line 858
    move-object/from16 v0, v23

    .line 860
    move-wide/from16 v23, v25

    .line 862
    move/from16 v1, p1

    .line 864
    move-wide/from16 v25, p18

    .line 866
    move/from16 v3, v28

    .line 868
    :goto_30
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->i0()V

    .line 871
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 874
    move-result v18

    .line 875
    move/from16 p14, v1

    .line 877
    if-eqz v18, :cond_48

    .line 879
    const-string v1, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)"

    .line 881
    const v2, 0x36d73cd8

    .line 884
    invoke-static {v2, v8, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 887
    :cond_48
    const/4 v1, 0x0

    .line 888
    const/4 v2, 0x1

    .line 889
    const/4 v3, 0x0

    .line 890
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/foundation/layout/u9;->f(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 893
    move-result-object v1

    .line 894
    const/4 v2, 0x0

    .line 895
    const/4 v3, 0x0

    .line 896
    const/4 v8, 0x2

    .line 897
    move-object/from16 p1, v1

    .line 899
    move-object/from16 p6, v2

    .line 901
    move-object/from16 p4, v3

    .line 903
    move/from16 p5, v8

    .line 905
    move-wide/from16 p2, v23

    .line 907
    invoke-static/range {p1 .. p6}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 910
    move-result-object v1

    .line 911
    move-wide/from16 v2, p2

    .line 913
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 915
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 918
    move-result-object v8

    .line 919
    move-object/from16 v18, v0

    .line 921
    const/4 v0, 0x0

    .line 922
    invoke-static {v8, v0}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 925
    move-result-object v8

    .line 926
    invoke-static {v4, v0}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 929
    move-result v0

    .line 930
    move-wide/from16 p18, v2

    .line 932
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 935
    move-result-object v2

    .line 936
    invoke-static {v4, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 939
    move-result-object v1

    .line 940
    sget-object v3, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 942
    move-wide/from16 p11, v5

    .line 944
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 947
    move-result-object v5

    .line 948
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 951
    move-result-object v6

    .line 952
    if-eqz v6, :cond_4d

    .line 954
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 957
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 960
    move-result v6

    .line 961
    if-eqz v6, :cond_49

    .line 963
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 966
    goto :goto_31

    .line 967
    :cond_49
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 970
    :goto_31
    invoke-static {v3, v4, v8, v4, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 973
    move-result-object v2

    .line 974
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 977
    move-result v5

    .line 978
    if-nez v5, :cond_4a

    .line 980
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 983
    move-result-object v5

    .line 984
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 987
    move-result-object v6

    .line 988
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 991
    move-result v5

    .line 992
    if-nez v5, :cond_4b

    .line 994
    :cond_4a
    invoke-static {v0, v4, v0, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 997
    :cond_4b
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 1000
    move-result-object v0

    .line 1001
    invoke-static {v4, v1, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1004
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 1007
    move-result-object v0

    .line 1008
    invoke-static/range {v25 .. v26}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 1011
    move-result-object v1

    .line 1012
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 1015
    move-result-object v0

    .line 1016
    new-instance v1, Landroidx/compose/material3/k3$a;

    .line 1018
    move-object/from16 p16, p0

    .line 1020
    move-object/from16 p4, p20

    .line 1022
    move-object/from16 p1, v1

    .line 1024
    move/from16 p6, v7

    .line 1026
    move-object/from16 p2, v9

    .line 1028
    move-object/from16 p8, v10

    .line 1030
    move-wide/from16 p9, v11

    .line 1032
    move/from16 p5, v13

    .line 1034
    move-object/from16 p15, v14

    .line 1036
    move/from16 p13, v15

    .line 1038
    move/from16 p7, v16

    .line 1040
    move-object/from16 p17, v17

    .line 1042
    move-object/from16 p3, v21

    .line 1044
    invoke-direct/range {p1 .. p17}, Landroidx/compose/material3/k3$a;-><init>(Landroidx/compose/material3/r3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V

    .line 1047
    move-object/from16 v2, p1

    .line 1049
    move-wide/from16 v5, p11

    .line 1051
    move/from16 v1, p14

    .line 1053
    const/16 v3, 0x36

    .line 1055
    const v8, 0x3b982e1e

    .line 1058
    const/4 v1, 0x1

    .line 1059
    invoke-static {v8, v1, v2, v4, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 1062
    move-result-object v1

    .line 1063
    sget v2, Landroidx/compose/runtime/h6;->i:I

    .line 1065
    or-int/lit8 v2, v2, 0x30

    .line 1067
    invoke-static {v0, v1, v4, v2}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 1070
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->y()V

    .line 1073
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1076
    move-result v0

    .line 1077
    if-eqz v0, :cond_4c

    .line 1079
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1082
    :cond_4c
    move-object v0, v4

    .line 1083
    move-object v3, v9

    .line 1084
    move v4, v13

    .line 1085
    move-object v13, v14

    .line 1086
    move/from16 v14, v16

    .line 1088
    move-object/from16 v16, v17

    .line 1090
    move-object/from16 v2, v18

    .line 1092
    move-wide/from16 v19, v25

    .line 1094
    move-wide/from16 v17, p18

    .line 1096
    move-wide/from16 v36, v11

    .line 1098
    move/from16 v12, p14

    .line 1100
    move v11, v15

    .line 1101
    move-object/from16 v15, v21

    .line 1103
    move-wide/from16 v38, v5

    .line 1105
    move v5, v7

    .line 1106
    move-object v6, v10

    .line 1107
    move-wide/from16 v7, v36

    .line 1109
    move-wide/from16 v9, v38

    .line 1111
    goto :goto_32

    .line 1112
    :cond_4d
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 1115
    const/4 v0, 0x0

    .line 1116
    throw v0

    .line 1117
    :cond_4e
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 1120
    move-wide v2, v5

    .line 1121
    move-object v6, v10

    .line 1122
    move-wide v9, v2

    .line 1123
    move-object/from16 v2, p1

    .line 1125
    move/from16 v14, p13

    .line 1127
    move-object/from16 v16, p15

    .line 1129
    move-wide/from16 v17, p16

    .line 1131
    move-wide/from16 v19, p18

    .line 1133
    move-object v0, v4

    .line 1134
    move v5, v7

    .line 1135
    move-wide v7, v11

    .line 1136
    move-object v3, v13

    .line 1137
    move v11, v15

    .line 1138
    move/from16 v4, p3

    .line 1140
    move/from16 v12, p11

    .line 1142
    move-object/from16 v13, p12

    .line 1144
    move-object/from16 v15, p14

    .line 1146
    :goto_32
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1149
    move-result-object v25

    .line 1150
    if-eqz v25, :cond_4f

    .line 1152
    new-instance v0, Landroidx/compose/material3/g3;

    .line 1154
    move-object/from16 v1, p0

    .line 1156
    move-object/from16 v21, p20

    .line 1158
    move/from16 v22, p22

    .line 1160
    move/from16 v23, p23

    .line 1162
    move/from16 v24, p24

    .line 1164
    invoke-direct/range {v0 .. v24}, Landroidx/compose/material3/g3;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;III)V

    .line 1167
    move-object/from16 v1, v25

    .line 1169
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1171
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1174
    :cond_4f
    return-void
.end method

.method private static final l(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/runtime/h0;I)V
    .locals 18
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_][_][_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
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
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/material3/sx;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-object/from16 v5, p4

    .line 11
    move-object/from16 v6, p5

    .line 13
    move/from16 v7, p7

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v9, 0x4

    .line 17
    const v11, -0x4894fcb7

    .line 20
    move-object/from16 v12, p6

    .line 22
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 25
    move-result-object v12

    .line 26
    and-int/lit8 v13, v7, 0x6

    .line 28
    if-nez v13, :cond_1

    .line 30
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 33
    move-result v13

    .line 34
    if-eqz v13, :cond_0

    .line 36
    move v13, v9

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v13, 0x2

    .line 39
    :goto_0
    or-int/2addr v13, v7

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v13, v7

    .line 42
    :goto_1
    and-int/lit8 v14, v7, 0x30

    .line 44
    if-nez v14, :cond_3

    .line 46
    invoke-interface {v12, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 49
    move-result v14

    .line 50
    if-eqz v14, :cond_2

    .line 52
    const/16 v14, 0x20

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v14, 0x10

    .line 57
    :goto_2
    or-int/2addr v13, v14

    .line 58
    :cond_3
    and-int/lit16 v14, v7, 0x180

    .line 60
    if-nez v14, :cond_5

    .line 62
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v14

    .line 66
    if-eqz v14, :cond_4

    .line 68
    const/16 v14, 0x100

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v14, 0x80

    .line 73
    :goto_3
    or-int/2addr v13, v14

    .line 74
    :cond_5
    and-int/lit16 v14, v7, 0xc00

    .line 76
    if-nez v14, :cond_7

    .line 78
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 81
    move-result v14

    .line 82
    if-eqz v14, :cond_6

    .line 84
    const/16 v14, 0x800

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v14, 0x400

    .line 89
    :goto_4
    or-int/2addr v13, v14

    .line 90
    :cond_7
    and-int/lit16 v14, v7, 0x6000

    .line 92
    const/16 v15, 0x4000

    .line 94
    if-nez v14, :cond_9

    .line 96
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 99
    move-result v14

    .line 100
    if-eqz v14, :cond_8

    .line 102
    move v14, v15

    .line 103
    goto :goto_5

    .line 104
    :cond_8
    const/16 v14, 0x2000

    .line 106
    :goto_5
    or-int/2addr v13, v14

    .line 107
    :cond_9
    const/high16 v14, 0x30000

    .line 109
    and-int/2addr v14, v7

    .line 110
    const/16 v16, 0x2

    .line 112
    const/high16 v8, 0x20000

    .line 114
    if-nez v14, :cond_b

    .line 116
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 119
    move-result v14

    .line 120
    if-eqz v14, :cond_a

    .line 122
    move v14, v8

    .line 123
    goto :goto_6

    .line 124
    :cond_a
    const/high16 v14, 0x10000

    .line 126
    :goto_6
    or-int/2addr v13, v14

    .line 127
    :cond_b
    const v14, 0x12493

    .line 130
    and-int/2addr v14, v13

    .line 131
    const/16 v17, 0x1

    .line 133
    const v10, 0x12492

    .line 136
    if-eq v14, v10, :cond_c

    .line 138
    move/from16 v10, v17

    .line 140
    goto :goto_7

    .line 141
    :cond_c
    move v10, v0

    .line 142
    :goto_7
    and-int/lit8 v14, v13, 0x1

    .line 144
    invoke-interface {v12, v10, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 147
    move-result v10

    .line 148
    if-eqz v10, :cond_19

    .line 150
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 153
    move-result v10

    .line 154
    if-eqz v10, :cond_d

    .line 156
    const/4 v10, -0x1

    .line 157
    const-string v14, "androidx.compose.material3.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:413)"

    .line 159
    invoke-static {v11, v13, v10, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 162
    :cond_d
    if-nez v1, :cond_e

    .line 164
    sget-object v10, Landroidx/compose/material3/t6;->a:Landroidx/compose/material3/t6;

    .line 166
    invoke-virtual {v10}, Landroidx/compose/material3/t6;->a()Lkotlin/jvm/functions/Function2;

    .line 169
    move-result-object v10

    .line 170
    goto :goto_8

    .line 171
    :cond_e
    move-object v10, v1

    .line 172
    :goto_8
    new-array v9, v9, [Lkotlin/jvm/functions/Function2;

    .line 174
    aput-object v10, v9, v0

    .line 176
    aput-object v2, v9, v17

    .line 178
    aput-object v3, v9, v16

    .line 180
    const/4 v10, 0x3

    .line 181
    aput-object v4, v9, v10

    .line 183
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 186
    move-result-object v9

    .line 187
    const/high16 v10, 0x70000

    .line 189
    and-int/2addr v10, v13

    .line 190
    if-ne v10, v8, :cond_f

    .line 192
    move/from16 v8, v17

    .line 194
    goto :goto_9

    .line 195
    :cond_f
    move v8, v0

    .line 196
    :goto_9
    const v10, 0xe000

    .line 199
    and-int/2addr v10, v13

    .line 200
    if-ne v10, v15, :cond_10

    .line 202
    move/from16 v10, v17

    .line 204
    goto :goto_a

    .line 205
    :cond_10
    move v10, v0

    .line 206
    :goto_a
    or-int/2addr v8, v10

    .line 207
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 210
    move-result-object v10

    .line 211
    if-nez v8, :cond_11

    .line 213
    sget-object v8, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 215
    invoke-virtual {v8}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 218
    move-result-object v8

    .line 219
    if-ne v10, v8, :cond_12

    .line 221
    :cond_11
    new-instance v10, Landroidx/compose/material3/k3$b;

    .line 223
    invoke-direct {v10, v6, v5}, Landroidx/compose/material3/k3$b;-><init>(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;)V

    .line 226
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 229
    :cond_12
    check-cast v10, Landroidx/compose/ui/layout/m1;

    .line 231
    sget-object v8, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 233
    invoke-static {v9}, Landroidx/compose/ui/layout/s0;->e(Ljava/util/List;)Lkotlin/jvm/functions/Function2;

    .line 236
    move-result-object v9

    .line 237
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 240
    move-result v11

    .line 241
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 244
    move-result-object v13

    .line 245
    if-nez v11, :cond_13

    .line 247
    sget-object v11, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 249
    invoke-virtual {v11}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 252
    move-result-object v11

    .line 253
    if-ne v13, v11, :cond_14

    .line 255
    :cond_13
    new-instance v13, Landroidx/compose/ui/layout/n1;

    .line 257
    invoke-direct {v13, v10}, Landroidx/compose/ui/layout/n1;-><init>(Landroidx/compose/ui/layout/m1;)V

    .line 260
    invoke-interface {v12, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 263
    :cond_14
    check-cast v13, Landroidx/compose/ui/layout/f1;

    .line 265
    invoke-static {v12, v0}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 268
    move-result v10

    .line 269
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 272
    move-result-object v11

    .line 273
    invoke-static {v12, v8}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 276
    move-result-object v8

    .line 277
    sget-object v14, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 279
    invoke-virtual {v14}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 282
    move-result-object v15

    .line 283
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 286
    move-result-object v16

    .line 287
    if-eqz v16, :cond_18

    .line 289
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->A()V

    .line 292
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 295
    move-result v16

    .line 296
    if-eqz v16, :cond_15

    .line 298
    invoke-interface {v12, v15}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 301
    goto :goto_b

    .line 302
    :cond_15
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->v()V

    .line 305
    :goto_b
    invoke-static {v14, v12, v13, v12, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 308
    move-result-object v11

    .line 309
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 312
    move-result v13

    .line 313
    if-nez v13, :cond_16

    .line 315
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 318
    move-result-object v13

    .line 319
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    move-result-object v15

    .line 323
    invoke-static {v13, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    move-result v13

    .line 327
    if-nez v13, :cond_17

    .line 329
    :cond_16
    invoke-static {v10, v12, v10, v11}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 332
    :cond_17
    invoke-static {v14, v12, v8, v0}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 335
    move-result-object v0

    .line 336
    check-cast v9, Landroidx/compose/runtime/internal/z;

    .line 338
    invoke-virtual {v9, v12, v0}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->y()V

    .line 344
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 347
    move-result v0

    .line 348
    if-eqz v0, :cond_1a

    .line 350
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 353
    goto :goto_c

    .line 354
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 357
    const/4 v0, 0x0

    .line 358
    throw v0

    .line 359
    :cond_19
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 362
    :cond_1a
    :goto_c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 365
    move-result-object v8

    .line 366
    if-eqz v8, :cond_1b

    .line 368
    new-instance v0, Landroidx/compose/material3/i3;

    .line 370
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/i3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;I)V

    .line 373
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 375
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 378
    :cond_1b
    return-void
.end method

.method private static final m(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p6, p6, 0x1

    .line 3
    invoke-static {p6}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v7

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
    move-object v5, p5

    .line 13
    move-object v6, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/k3;->l(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/runtime/h0;I)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 26

    .prologue
    .line 1
    or-int/lit8 v0, p21, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v23

    .line 7
    invoke-static/range {p22 .. p22}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v24

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-wide/from16 v7, p6

    .line 25
    move-wide/from16 v9, p8

    .line 27
    move/from16 v11, p10

    .line 29
    move/from16 v12, p11

    .line 31
    move-object/from16 v13, p12

    .line 33
    move/from16 v14, p13

    .line 35
    move-object/from16 v15, p14

    .line 37
    move-object/from16 v16, p15

    .line 39
    move-wide/from16 v17, p16

    .line 41
    move-wide/from16 v19, p18

    .line 43
    move-object/from16 v21, p20

    .line 45
    move/from16 v25, p23

    .line 47
    move-object/from16 v22, p24

    .line 49
    invoke-static/range {v1 .. v25}, Landroidx/compose/material3/k3;->k(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material3/r3;FFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 52
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object v0
.end method

.method private static final o(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/sx;",
            "FFZ",
            "Landroidx/compose/ui/graphics/j5;",
            "JJFF",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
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
    move-object/from16 v1, p0

    .line 3
    move/from16 v6, p1

    .line 5
    move/from16 v7, p2

    .line 7
    move/from16 v4, p3

    .line 9
    move/from16 v0, p14

    .line 11
    const v2, -0x7db27d14

    .line 14
    move-object/from16 v3, p13

    .line 16
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v3

    .line 20
    and-int/lit8 v5, v0, 0x6

    .line 22
    if-nez v5, :cond_1

    .line 24
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_0

    .line 30
    const/4 v5, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v5, 0x2

    .line 33
    :goto_0
    or-int/2addr v5, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v5, v0

    .line 36
    :goto_1
    and-int/lit8 v10, v0, 0x30

    .line 38
    if-nez v10, :cond_3

    .line 40
    invoke-interface {v3, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 43
    move-result v10

    .line 44
    if-eqz v10, :cond_2

    .line 46
    const/16 v10, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v10, 0x10

    .line 51
    :goto_2
    or-int/2addr v5, v10

    .line 52
    :cond_3
    and-int/lit16 v10, v0, 0x180

    .line 54
    if-nez v10, :cond_5

    .line 56
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 59
    move-result v10

    .line 60
    if-eqz v10, :cond_4

    .line 62
    const/16 v10, 0x100

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v10, 0x80

    .line 67
    :goto_3
    or-int/2addr v5, v10

    .line 68
    :cond_5
    and-int/lit16 v10, v0, 0xc00

    .line 70
    if-nez v10, :cond_7

    .line 72
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 75
    move-result v10

    .line 76
    if-eqz v10, :cond_6

    .line 78
    const/16 v10, 0x800

    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v10, 0x400

    .line 83
    :goto_4
    or-int/2addr v5, v10

    .line 84
    :cond_7
    and-int/lit16 v10, v0, 0x6000

    .line 86
    if-nez v10, :cond_9

    .line 88
    move-object/from16 v10, p4

    .line 90
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 93
    move-result v11

    .line 94
    if-eqz v11, :cond_8

    .line 96
    const/16 v11, 0x4000

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v11, 0x2000

    .line 101
    :goto_5
    or-int/2addr v5, v11

    .line 102
    goto :goto_6

    .line 103
    :cond_9
    move-object/from16 v10, p4

    .line 105
    :goto_6
    const/high16 v11, 0x30000

    .line 107
    and-int/2addr v11, v0

    .line 108
    if-nez v11, :cond_b

    .line 110
    move-wide/from16 v11, p5

    .line 112
    invoke-interface {v3, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 115
    move-result v13

    .line 116
    if-eqz v13, :cond_a

    .line 118
    const/high16 v13, 0x20000

    .line 120
    goto :goto_7

    .line 121
    :cond_a
    const/high16 v13, 0x10000

    .line 123
    :goto_7
    or-int/2addr v5, v13

    .line 124
    goto :goto_8

    .line 125
    :cond_b
    move-wide/from16 v11, p5

    .line 127
    :goto_8
    const/high16 v13, 0x180000

    .line 129
    and-int/2addr v13, v0

    .line 130
    if-nez v13, :cond_d

    .line 132
    move-wide/from16 v13, p7

    .line 134
    invoke-interface {v3, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 137
    move-result v15

    .line 138
    if-eqz v15, :cond_c

    .line 140
    const/high16 v15, 0x100000

    .line 142
    goto :goto_9

    .line 143
    :cond_c
    const/high16 v15, 0x80000

    .line 145
    :goto_9
    or-int/2addr v5, v15

    .line 146
    goto :goto_a

    .line 147
    :cond_d
    move-wide/from16 v13, p7

    .line 149
    :goto_a
    const/high16 v16, 0xc00000

    .line 151
    and-int v15, v0, v16

    .line 153
    if-nez v15, :cond_f

    .line 155
    move/from16 v15, p9

    .line 157
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 160
    move-result v17

    .line 161
    if-eqz v17, :cond_e

    .line 163
    const/high16 v17, 0x800000

    .line 165
    goto :goto_b

    .line 166
    :cond_e
    const/high16 v17, 0x400000

    .line 168
    :goto_b
    or-int v5, v5, v17

    .line 170
    goto :goto_c

    .line 171
    :cond_f
    move/from16 v15, p9

    .line 173
    :goto_c
    const/high16 v17, 0x6000000

    .line 175
    and-int v17, v0, v17

    .line 177
    move/from16 v12, p10

    .line 179
    if-nez v17, :cond_11

    .line 181
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 184
    move-result v11

    .line 185
    if-eqz v11, :cond_10

    .line 187
    const/high16 v11, 0x4000000

    .line 189
    goto :goto_d

    .line 190
    :cond_10
    const/high16 v11, 0x2000000

    .line 192
    :goto_d
    or-int/2addr v5, v11

    .line 193
    :cond_11
    const/high16 v11, 0x30000000

    .line 195
    and-int/2addr v11, v0

    .line 196
    if-nez v11, :cond_13

    .line 198
    move-object/from16 v11, p11

    .line 200
    invoke-interface {v3, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 203
    move-result v17

    .line 204
    if-eqz v17, :cond_12

    .line 206
    const/high16 v17, 0x20000000

    .line 208
    goto :goto_e

    .line 209
    :cond_12
    const/high16 v17, 0x10000000

    .line 211
    :goto_e
    or-int v5, v5, v17

    .line 213
    goto :goto_f

    .line 214
    :cond_13
    move-object/from16 v11, p11

    .line 216
    :goto_f
    and-int/lit8 v17, p15, 0x6

    .line 218
    move-object/from16 v12, p12

    .line 220
    if-nez v17, :cond_15

    .line 222
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 225
    move-result v17

    .line 226
    if-eqz v17, :cond_14

    .line 228
    const/16 v17, 0x4

    .line 230
    goto :goto_10

    .line 231
    :cond_14
    const/16 v17, 0x2

    .line 233
    :goto_10
    or-int v17, p15, v17

    .line 235
    move/from16 v8, v17

    .line 237
    goto :goto_11

    .line 238
    :cond_15
    move/from16 v8, p15

    .line 240
    :goto_11
    const v17, 0x12492493

    .line 243
    and-int v2, v5, v17

    .line 245
    const v12, 0x12492492

    .line 248
    if-ne v2, v12, :cond_17

    .line 250
    and-int/lit8 v2, v8, 0x3

    .line 252
    const/4 v12, 0x2

    .line 253
    if-eq v2, v12, :cond_16

    .line 255
    goto :goto_12

    .line 256
    :cond_16
    const/4 v2, 0x0

    .line 257
    goto :goto_13

    .line 258
    :cond_17
    :goto_12
    const/4 v2, 0x1

    .line 259
    :goto_13
    and-int/lit8 v12, v5, 0x1

    .line 261
    invoke-interface {v3, v2, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 264
    move-result v2

    .line 265
    if-eqz v2, :cond_23

    .line 267
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 270
    move-result v2

    .line 271
    if-eqz v2, :cond_18

    .line 273
    const-string v2, "androidx.compose.material3.StandardBottomSheet (BottomSheetScaffold.kt:235)"

    .line 275
    const v12, -0x7db27d14

    .line 278
    invoke-static {v12, v5, v8, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 281
    :cond_18
    sget-object v2, Lc0/h1;->DefaultSpatial:Lc0/h1;

    .line 283
    const/4 v8, 0x6

    .line 284
    invoke-static {v2, v3, v8}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 287
    move-result-object v12

    .line 288
    invoke-static {v2, v3, v8}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 291
    move-result-object v2

    .line 292
    sget-object v9, Lc0/h1;->FastEffects:Lc0/h1;

    .line 294
    invoke-static {v9, v3, v8}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 297
    move-result-object v8

    .line 298
    and-int/lit8 v9, v5, 0xe

    .line 300
    const/4 v0, 0x4

    .line 301
    if-ne v9, v0, :cond_19

    .line 303
    const/4 v0, 0x1

    .line 304
    goto :goto_14

    .line 305
    :cond_19
    const/4 v0, 0x0

    .line 306
    :goto_14
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 309
    move-result v20

    .line 310
    or-int v0, v0, v20

    .line 312
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 315
    move-result v20

    .line 316
    or-int v0, v0, v20

    .line 318
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 321
    move-result v20

    .line 322
    or-int v0, v0, v20

    .line 324
    move/from16 v20, v0

    .line 326
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 329
    move-result-object v0

    .line 330
    if-nez v20, :cond_1a

    .line 332
    sget-object v20, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 334
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 337
    move-result-object v4

    .line 338
    if-ne v0, v4, :cond_1b

    .line 340
    :cond_1a
    new-instance v0, Landroidx/compose/material3/a3;

    .line 342
    invoke-direct {v0, v1, v2, v8, v12}, Landroidx/compose/material3/a3;-><init>(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)V

    .line 345
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 348
    :cond_1b
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 350
    const/4 v2, 0x0

    .line 351
    invoke-static {v0, v3, v2}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 354
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 357
    move-result-object v0

    .line 358
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 360
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 363
    move-result-object v8

    .line 364
    if-ne v0, v8, :cond_1c

    .line 366
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 368
    invoke-static {v0, v3}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 371
    move-result-object v0

    .line 372
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 375
    :cond_1c
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 377
    sget-object v10, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 379
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 382
    move-result-object v8

    .line 383
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 386
    move-result-object v8

    .line 387
    check-cast v8, Landroidx/compose/ui/unit/e;

    .line 389
    invoke-interface {v8, v6}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 392
    move-result v8

    .line 393
    if-eqz p3, :cond_1f

    .line 395
    const v2, 0x7a2839e2

    .line 398
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 401
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 403
    invoke-virtual {v1}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 406
    move-result-object v12

    .line 407
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 410
    move-result v12

    .line 411
    move-object/from16 v21, v4

    .line 413
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 416
    move-result-object v4

    .line 417
    if-nez v12, :cond_1d

    .line 419
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 422
    move-result-object v12

    .line 423
    if-ne v4, v12, :cond_1e

    .line 425
    :cond_1d
    new-instance v4, Landroidx/compose/material3/b3;

    .line 427
    invoke-direct {v4, v0, v1}, Landroidx/compose/material3/b3;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;)V

    .line 430
    invoke-static {v1, v10, v4}, Landroidx/compose/material3/jx;->f(Landroidx/compose/material3/sx;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/input/nestedscroll/a;

    .line 433
    move-result-object v4

    .line 434
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 437
    :cond_1e
    check-cast v4, Landroidx/compose/ui/input/nestedscroll/a;

    .line 439
    move-object/from16 v20, v0

    .line 441
    const/4 v0, 0x0

    .line 442
    const/4 v12, 0x2

    .line 443
    invoke-static {v2, v4, v0, v12, v0}, Landroidx/compose/ui/input/nestedscroll/d;->b(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 446
    move-result-object v2

    .line 447
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 450
    goto :goto_15

    .line 451
    :cond_1f
    move-object/from16 v20, v0

    .line 453
    move-object/from16 v21, v4

    .line 455
    const/4 v0, 0x0

    .line 456
    const v2, 0x7a2e4196

    .line 459
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 462
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 465
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 467
    :goto_15
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 469
    const/4 v12, 0x0

    .line 470
    move/from16 v22, v5

    .line 472
    const/4 v5, 0x1

    .line 473
    invoke-static {v4, v12, v7, v5, v0}, Landroidx/compose/foundation/layout/u9;->D(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 476
    move-result-object v4

    .line 477
    invoke-static {v4, v12, v5, v0}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 480
    move-result-object v4

    .line 481
    const/4 v5, 0x2

    .line 482
    invoke-static {v4, v6, v12, v5, v0}, Landroidx/compose/foundation/layout/u9;->n(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 485
    move-result-object v0

    .line 486
    invoke-interface {v0, v2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 489
    move-result-object v0

    .line 490
    invoke-virtual {v1}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 493
    move-result-object v2

    .line 494
    const/4 v4, 0x4

    .line 495
    if-ne v9, v4, :cond_20

    .line 497
    const/4 v9, 0x1

    .line 498
    goto :goto_16

    .line 499
    :cond_20
    const/4 v9, 0x0

    .line 500
    :goto_16
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 503
    move-result v4

    .line 504
    or-int/2addr v4, v9

    .line 505
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 508
    move-result-object v5

    .line 509
    if-nez v4, :cond_21

    .line 511
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 514
    move-result-object v4

    .line 515
    if-ne v5, v4, :cond_22

    .line 517
    :cond_21
    new-instance v5, Landroidx/compose/material3/c3;

    .line 519
    invoke-direct {v5, v1, v8}, Landroidx/compose/material3/c3;-><init>(Landroidx/compose/material3/sx;F)V

    .line 522
    invoke-interface {v3, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 525
    :cond_22
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 527
    invoke-static {v0, v2, v10, v5}, Landroidx/compose/material3/internal/s;->h(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/a0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 530
    move-result-object v8

    .line 531
    invoke-virtual {v1}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 534
    move-result-object v9

    .line 535
    const/4 v12, 0x0

    .line 536
    const/4 v13, 0x0

    .line 537
    const/16 v14, 0x18

    .line 539
    const/4 v15, 0x0

    .line 540
    move/from16 v11, p3

    .line 542
    const/16 v17, 0x1

    .line 544
    invoke-static/range {v8 .. v15}, Landroidx/compose/material3/internal/s;->e(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/a0;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 547
    move-result-object v0

    .line 548
    invoke-static {v0, v1}, Landroidx/compose/material3/k3;->B(Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;)Landroidx/compose/ui/g0;

    .line 551
    move-result-object v8

    .line 552
    new-instance v0, Landroidx/compose/material3/k3$c;

    .line 554
    move/from16 v5, p3

    .line 556
    move-object/from16 v2, p11

    .line 558
    move-object v9, v3

    .line 559
    move/from16 v10, v17

    .line 561
    move-object/from16 v4, v20

    .line 563
    move-object/from16 v3, p12

    .line 565
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/k3$c;-><init>(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/r0;Z)V

    .line 568
    const/16 v1, 0x36

    .line 570
    const v2, 0x59e70371

    .line 573
    invoke-static {v2, v10, v0, v9, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 576
    move-result-object v17

    .line 577
    shr-int/lit8 v0, v22, 0x9

    .line 579
    and-int/lit8 v1, v0, 0x70

    .line 581
    or-int v1, v1, v16

    .line 583
    and-int/lit16 v2, v0, 0x380

    .line 585
    or-int/2addr v1, v2

    .line 586
    and-int/lit16 v2, v0, 0x1c00

    .line 588
    or-int/2addr v1, v2

    .line 589
    const v2, 0xe000

    .line 592
    and-int/2addr v2, v0

    .line 593
    or-int/2addr v1, v2

    .line 594
    const/high16 v2, 0x70000

    .line 596
    and-int/2addr v0, v2

    .line 597
    or-int v19, v1, v0

    .line 599
    const/16 v20, 0x40

    .line 601
    const/16 v16, 0x0

    .line 603
    move-wide/from16 v10, p5

    .line 605
    move-wide/from16 v12, p7

    .line 607
    move/from16 v14, p9

    .line 609
    move/from16 v15, p10

    .line 611
    move-object/from16 v18, v9

    .line 613
    move-object/from16 v9, p4

    .line 615
    invoke-static/range {v8 .. v20}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 618
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 621
    move-result v0

    .line 622
    if-eqz v0, :cond_24

    .line 624
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 627
    goto :goto_17

    .line 628
    :cond_23
    move-object/from16 v18, v3

    .line 630
    invoke-interface/range {v18 .. v18}, Landroidx/compose/runtime/h0;->E()V

    .line 633
    :cond_24
    :goto_17
    invoke-interface/range {v18 .. v18}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 636
    move-result-object v16

    .line 637
    if-eqz v16, :cond_25

    .line 639
    new-instance v0, Landroidx/compose/material3/d3;

    .line 641
    move-object/from16 v1, p0

    .line 643
    move/from16 v4, p3

    .line 645
    move-object/from16 v5, p4

    .line 647
    move-wide/from16 v8, p7

    .line 649
    move/from16 v10, p9

    .line 651
    move/from16 v11, p10

    .line 653
    move-object/from16 v12, p11

    .line 655
    move-object/from16 v13, p12

    .line 657
    move/from16 v14, p14

    .line 659
    move/from16 v15, p15

    .line 661
    move v2, v6

    .line 662
    move v3, v7

    .line 663
    move-wide/from16 v6, p5

    .line 665
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/d3;-><init>(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;II)V

    .line 668
    move-object/from16 v1, v16

    .line 670
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 672
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 675
    :cond_25
    return-void
.end method

.method private static final p(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;F)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/material3/k3$d;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p1, p2, v0}, Landroidx/compose/material3/k3$d;-><init>(Landroidx/compose/material3/sx;FLkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final q(Landroidx/compose/material3/sx;FLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 8
    move-result p3

    .line 9
    int-to-float p3, p3

    .line 10
    invoke-virtual {p2}, Landroidx/compose/ui/unit/v;->q()J

    .line 13
    move-result-wide v0

    .line 14
    const-wide v2, 0xffffffffL

    .line 19
    and-long/2addr v0, v2

    .line 20
    long-to-int p2, v0

    .line 21
    int-to-float p2, p2

    .line 22
    new-instance v0, Landroidx/compose/material3/h3;

    .line 24
    invoke-direct {v0, p0, p3, p1, p2}, Landroidx/compose/material3/h3;-><init>(Landroidx/compose/material3/sx;FFF)V

    .line 27
    invoke-static {v0}, Landroidx/compose/material3/internal/s;->a(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/internal/z1;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->F()Ljava/lang/Object;

    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Landroidx/compose/material3/ux;

    .line 41
    sget-object p2, Landroidx/compose/material3/k3$e;->a:[I

    .line 43
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 46
    move-result p3

    .line 47
    aget p2, p2, p3

    .line 49
    const/4 p3, 0x1

    .line 50
    if-eq p2, p3, :cond_6

    .line 52
    const/4 p3, 0x2

    .line 53
    if-eq p2, p3, :cond_3

    .line 55
    const/4 p3, 0x3

    .line 56
    if-ne p2, p3, :cond_2

    .line 58
    sget-object p2, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 60
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 63
    move-result p3

    .line 64
    if-eqz p3, :cond_0

    .line 66
    :goto_0
    move-object p0, p2

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    sget-object p2, Landroidx/compose/material3/ux;->PartiallyExpanded:Landroidx/compose/material3/ux;

    .line 70
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 73
    move-result p3

    .line 74
    if-eqz p3, :cond_1

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    sget-object p2, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 79
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 82
    move-result p3

    .line 83
    if-eqz p3, :cond_7

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 88
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 91
    throw p0

    .line 92
    :cond_3
    sget-object p2, Landroidx/compose/material3/ux;->PartiallyExpanded:Landroidx/compose/material3/ux;

    .line 94
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 97
    move-result p3

    .line 98
    if-eqz p3, :cond_4

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    sget-object p2, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 103
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 106
    move-result p3

    .line 107
    if-eqz p3, :cond_5

    .line 109
    goto :goto_0

    .line 110
    :cond_5
    sget-object p2, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 112
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 115
    move-result p3

    .line 116
    if-eqz p3, :cond_7

    .line 118
    goto :goto_0

    .line 119
    :cond_6
    sget-object p2, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 121
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 124
    move-result p3

    .line 125
    if-eqz p3, :cond_7

    .line 127
    goto :goto_0

    .line 128
    :cond_7
    :goto_1
    new-instance p2, Lkotlin/Pair;

    .line 130
    invoke-direct {p2, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 133
    return-object p2
.end method

.method private static final r(Landroidx/compose/material3/sx;FFFLandroidx/compose/material3/internal/a2;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/material3/ux;->PartiallyExpanded:Landroidx/compose/material3/ux;

    .line 9
    sub-float v1, p1, p2

    .line 11
    invoke-virtual {p4, v0, v1}, Landroidx/compose/material3/internal/a2;->a(Ljava/lang/Object;F)V

    .line 14
    :cond_0
    cmpg-float p2, p3, p2

    .line 16
    if-nez p2, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object p2, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 21
    sub-float p3, p1, p3

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-static {p3, v0}, Ljava/lang/Math;->max(FF)F

    .line 27
    move-result p3

    .line 28
    invoke-virtual {p4, p2, p3}, Landroidx/compose/material3/internal/a2;->a(Ljava/lang/Object;F)V

    .line 31
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->y()Z

    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_2

    .line 37
    sget-object p0, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 39
    invoke-virtual {p4, p0, p1}, Landroidx/compose/material3/internal/a2;->a(Ljava/lang/Object;F)V

    .line 42
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object p0
.end method

.method private static final s(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    or-int/lit8 v0, p13, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v15

    .line 7
    invoke-static/range {p14 .. p14}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v16

    .line 11
    move-object/from16 v1, p0

    .line 13
    move/from16 v2, p1

    .line 15
    move/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-wide/from16 v6, p5

    .line 23
    move-wide/from16 v8, p7

    .line 25
    move/from16 v10, p9

    .line 27
    move/from16 v11, p10

    .line 29
    move-object/from16 v12, p11

    .line 31
    move-object/from16 v13, p12

    .line 33
    move-object/from16 v14, p15

    .line 35
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/k3;->o(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 38
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object v0
.end method

.method private static final t(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/sx;->J(Landroidx/compose/animation/core/z0;)V

    .line 4
    invoke-virtual {p0, p2}, Landroidx/compose/material3/sx;->I(Landroidx/compose/animation/core/z0;)V

    .line 7
    invoke-virtual {p0, p3}, Landroidx/compose/material3/sx;->G(Landroidx/compose/animation/core/n;)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final synthetic u(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/k3;->l(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

.method public static final synthetic v(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/k3;->o(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 4
    return-void
.end method

.method public static final w(Landroidx/compose/material3/sx;Landroidx/compose/material3/e10;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/r3;
    .locals 7
    .param p0    # Landroidx/compose/material3/sx;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material3/e10;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x7

    .line 10
    move-object v4, p2

    .line 11
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/k3;->x(Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;

    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v4, p2

    .line 17
    :goto_0
    and-int/lit8 p2, p4, 0x2

    .line 19
    if-eqz p2, :cond_2

    .line 21
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 27
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    if-ne p1, p2, :cond_1

    .line 33
    new-instance p1, Landroidx/compose/material3/e10;

    .line 35
    invoke-direct {p1}, Landroidx/compose/material3/e10;-><init>()V

    .line 38
    invoke-interface {v4, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 41
    :cond_1
    check-cast p1, Landroidx/compose/material3/e10;

    .line 43
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_3

    .line 49
    const-string p2, "androidx.compose.material3.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:191)"

    .line 51
    const p4, -0x57e4b436

    .line 54
    const/4 v0, -0x1

    .line 55
    invoke-static {p4, p3, v0, p2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 58
    :cond_3
    and-int/lit8 p2, p3, 0xe

    .line 60
    xor-int/lit8 p2, p2, 0x6

    .line 62
    const/4 p4, 0x1

    .line 63
    const/4 v0, 0x0

    .line 64
    const/4 v1, 0x4

    .line 65
    if-le p2, v1, :cond_4

    .line 67
    invoke-interface {v4, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 70
    move-result p2

    .line 71
    if-nez p2, :cond_5

    .line 73
    :cond_4
    and-int/lit8 p2, p3, 0x6

    .line 75
    if-ne p2, v1, :cond_6

    .line 77
    :cond_5
    move p2, p4

    .line 78
    goto :goto_1

    .line 79
    :cond_6
    move p2, v0

    .line 80
    :goto_1
    and-int/lit8 v1, p3, 0x70

    .line 82
    xor-int/lit8 v1, v1, 0x30

    .line 84
    const/16 v2, 0x20

    .line 86
    if-le v1, v2, :cond_7

    .line 88
    invoke-interface {v4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_9

    .line 94
    :cond_7
    and-int/lit8 p3, p3, 0x30

    .line 96
    if-ne p3, v2, :cond_8

    .line 98
    goto :goto_2

    .line 99
    :cond_8
    move p4, v0

    .line 100
    :cond_9
    :goto_2
    or-int/2addr p2, p4

    .line 101
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 104
    move-result-object p3

    .line 105
    if-nez p2, :cond_a

    .line 107
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 109
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 112
    move-result-object p2

    .line 113
    if-ne p3, p2, :cond_b

    .line 115
    :cond_a
    new-instance p3, Landroidx/compose/material3/r3;

    .line 117
    invoke-direct {p3, p0, p1}, Landroidx/compose/material3/r3;-><init>(Landroidx/compose/material3/sx;Landroidx/compose/material3/e10;)V

    .line 120
    invoke-interface {v4, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 123
    :cond_b
    check-cast p3, Landroidx/compose/material3/r3;

    .line 125
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 128
    move-result p0

    .line 129
    if-eqz p0, :cond_c

    .line 131
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 134
    :cond_c
    return-object p3
.end method

.method public static final x(Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;
    .locals 9
    .param p0    # Landroidx/compose/material3/ux;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/ux;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/ux;",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material3/sx;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/material3/ux;->PartiallyExpanded:Landroidx/compose/material3/ux;

    .line 7
    :cond_0
    move-object v2, p0

    .line 8
    and-int/lit8 p0, p5, 0x2

    .line 10
    if-eqz p0, :cond_2

    .line 12
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 18
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    if-ne p0, p1, :cond_1

    .line 24
    new-instance p0, Landroidx/compose/material3/f3;

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 32
    :cond_1
    move-object p1, p0

    .line 33
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 35
    :cond_2
    move-object v1, p1

    .line 36
    and-int/lit8 p0, p5, 0x4

    .line 38
    if-eqz p0, :cond_3

    .line 40
    const/4 p2, 0x1

    .line 41
    :cond_3
    move v3, p2

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_4

    .line 48
    const-string p0, "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:215)"

    .line 50
    const p1, 0x287143dd

    .line 53
    const/4 p2, -0x1

    .line 54
    invoke-static {p1, p4, p2, p0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 57
    :cond_4
    and-int/lit8 p0, p4, 0x70

    .line 59
    shl-int/lit8 p1, p4, 0x6

    .line 61
    and-int/lit16 p1, p1, 0x380

    .line 63
    or-int/2addr p0, p1

    .line 64
    shl-int/lit8 p1, p4, 0x3

    .line 66
    and-int/lit16 p1, p1, 0x1c00

    .line 68
    or-int v7, p0, p1

    .line 70
    const/4 v4, 0x0

    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v0, 0x0

    .line 73
    const/16 v8, 0x31

    .line 75
    move-object v6, p3

    .line 76
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/jx;->k(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/ux;ZFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;

    .line 79
    move-result-object p0

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 89
    :cond_5
    return-object p0
.end method

.method private static final y(Landroidx/compose/material3/ux;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final z(Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material3/sx;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/z2;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/material3/z2;-><init>(Landroidx/compose/material3/sx;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
