.class public final Landroidx/compose/material/z5;
.super Ljava/lang/Object;
.source "Chip.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,728:1\n1047#2,6:729\n1047#2,6:735\n85#3:741\n85#3:780\n113#4:742\n113#4:781\n113#4:782\n113#4:939\n113#4:940\n113#4:941\n113#4:942\n113#4:943\n99#5,6:743\n106#5:779\n99#5,6:783\n99#5,6:898\n106#5:934\n106#5:938\n79#6,6:749\n86#6,3:764\n89#6,2:773\n93#6:778\n79#6,6:789\n86#6,3:804\n89#6,2:813\n79#6,6:827\n86#6,3:842\n89#6,2:851\n79#6,6:863\n86#6,3:878\n89#6,2:887\n93#6:892\n93#6:896\n79#6,6:904\n86#6,3:919\n89#6,2:928\n93#6:933\n93#6:937\n347#7,9:755\n356#7,3:775\n347#7,9:795\n356#7:815\n347#7,9:833\n356#7:853\n347#7,9:869\n356#7,3:889\n357#7,2:894\n347#7,9:910\n356#7,3:930\n357#7,2:935\n4206#8,6:767\n4206#8,6:807\n4206#8,6:845\n4206#8,6:881\n4206#8,6:922\n70#9:816\n66#9,10:817\n70#9:854\n68#9,8:855\n77#9:893\n77#9:897\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipKt\n*L\n104#1:729,6\n201#1:735,6\n128#1:741\n101#1:780\n120#1:742\n217#1:781\n225#1:782\n707#1:939\n710#1:940\n713#1:941\n716#1:942\n727#1:943\n114#1:743,6\n114#1:779\n211#1:783,6\n269#1:898,6\n269#1:934\n211#1:938\n114#1:749,6\n114#1:764,3\n114#1:773,2\n114#1:778\n211#1:789,6\n211#1:804,3\n211#1:813,2\n233#1:827,6\n233#1:842,3\n233#1:851,2\n256#1:863,6\n256#1:878,3\n256#1:887,2\n256#1:892\n233#1:896\n269#1:904,6\n269#1:919,3\n269#1:928,2\n269#1:933\n211#1:937\n114#1:755,9\n114#1:775,3\n211#1:795,9\n211#1:815\n233#1:833,9\n233#1:853\n256#1:869,9\n256#1:889,3\n233#1:894,2\n269#1:910,9\n269#1:930,3\n211#1:935,2\n114#1:767,6\n211#1:807,6\n233#1:845,6\n256#1:881,6\n269#1:922,6\n233#1:816\n233#1:817,10\n256#1:854\n256#1:855,8\n256#1:893\n233#1:897\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0092\u0001\u0010\u0015\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0015\u0008\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u000f2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011\u00a2\u0006\u0002\u0008\u000f\u00a2\u0006\u0002\u0008\u0013H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a\u00c8\u0001\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00052\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00182\u0015\u0008\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u000f2\u0015\u0008\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u000f2\u0015\u0008\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u000f2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011\u00a2\u0006\u0002\u0008\u000f\u00a2\u0006\u0002\u0008\u0013H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001f\"\u0014\u0010$\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u001f\"\u0014\u0010&\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010\u001f\"\u0014\u0010)\u001a\u00020\'8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008(\u0010\u001f\"\u0014\u0010+\u001a\u00020\'8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008*\u0010\u001f\"\u0014\u0010-\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010\u001f\u00a8\u00061\u00b2\u0006\u000c\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u00100\u001a\u00020.8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onClick",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/foundation/l1;",
        "border",
        "Landroidx/compose/material/n5;",
        "colors",
        "Landroidx/compose/runtime/q;",
        "leadingIcon",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/f9;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "k",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "selected",
        "Landroidx/compose/material/ki;",
        "selectedIcon",
        "trailingIcon",
        "s",
        "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "HorizontalPadding",
        "b",
        "LeadingIconStartSpacing",
        "c",
        "LeadingIconEndSpacing",
        "d",
        "TrailingIconSpacing",
        "",
        "e",
        "SurfaceOverlayOpacity",
        "f",
        "SelectedOverlayOpacity",
        "g",
        "SelectedIconContainerSize",
        "Landroidx/compose/ui/graphics/h2;",
        "contentColor",
        "leadingIconContentColor",
        "material"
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
        "SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,728:1\n1047#2,6:729\n1047#2,6:735\n85#3:741\n85#3:780\n113#4:742\n113#4:781\n113#4:782\n113#4:939\n113#4:940\n113#4:941\n113#4:942\n113#4:943\n99#5,6:743\n106#5:779\n99#5,6:783\n99#5,6:898\n106#5:934\n106#5:938\n79#6,6:749\n86#6,3:764\n89#6,2:773\n93#6:778\n79#6,6:789\n86#6,3:804\n89#6,2:813\n79#6,6:827\n86#6,3:842\n89#6,2:851\n79#6,6:863\n86#6,3:878\n89#6,2:887\n93#6:892\n93#6:896\n79#6,6:904\n86#6,3:919\n89#6,2:928\n93#6:933\n93#6:937\n347#7,9:755\n356#7,3:775\n347#7,9:795\n356#7:815\n347#7,9:833\n356#7:853\n347#7,9:869\n356#7,3:889\n357#7,2:894\n347#7,9:910\n356#7,3:930\n357#7,2:935\n4206#8,6:767\n4206#8,6:807\n4206#8,6:845\n4206#8,6:881\n4206#8,6:922\n70#9:816\n66#9,10:817\n70#9:854\n68#9,8:855\n77#9:893\n77#9:897\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipKt\n*L\n104#1:729,6\n201#1:735,6\n128#1:741\n101#1:780\n120#1:742\n217#1:781\n225#1:782\n707#1:939\n710#1:940\n713#1:941\n716#1:942\n727#1:943\n114#1:743,6\n114#1:779\n211#1:783,6\n269#1:898,6\n269#1:934\n211#1:938\n114#1:749,6\n114#1:764,3\n114#1:773,2\n114#1:778\n211#1:789,6\n211#1:804,3\n211#1:813,2\n233#1:827,6\n233#1:842,3\n233#1:851,2\n256#1:863,6\n256#1:878,3\n256#1:887,2\n256#1:892\n233#1:896\n269#1:904,6\n269#1:919,3\n269#1:928,2\n269#1:933\n211#1:937\n114#1:755,9\n114#1:775,3\n211#1:795,9\n211#1:815\n233#1:833,9\n233#1:853\n256#1:869,9\n256#1:889,3\n233#1:894,2\n269#1:910,9\n269#1:930,3\n211#1:935,2\n114#1:767,6\n211#1:807,6\n233#1:845,6\n256#1:881,6\n269#1:922,6\n233#1:816\n233#1:817,10\n256#1:854\n256#1:855,8\n256#1:893\n233#1:897\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F = 0.12f

.field private static final f:F = 0.16f

.field private static final g:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/z5;->a:F

    .line 6
    const/4 v0, 0x4

    .line 7
    int-to-float v0, v0

    .line 8
    sput v0, Landroidx/compose/material/z5;->b:F

    .line 10
    const/16 v0, 0x8

    .line 12
    int-to-float v0, v0

    .line 13
    sput v0, Landroidx/compose/material/z5;->c:F

    .line 15
    sput v0, Landroidx/compose/material/z5;->d:F

    .line 17
    const/16 v0, 0x18

    .line 19
    int-to-float v0, v0

    .line 20
    sput v0, Landroidx/compose/material/z5;->g:F

    .line 22
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/z5;->w(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/z5;->o(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/z5;->r(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material/z5;->x(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/z5;->v(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/z5;->t(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/z5;->n(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/z5;->p(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/z5;->u(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/z5;->m(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 32
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material/n5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x18a5
        key = -0x4970bd92
        startOffset = 0x100d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/material/n5;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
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
    move/from16 v10, p10

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, -0x4970bd92

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x6

    .line 16
    if-nez v2, :cond_1

    .line 18
    move-object/from16 v2, p0

    .line 20
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v2, p0

    .line 33
    move v3, v10

    .line 34
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 36
    if-eqz v4, :cond_3

    .line 38
    or-int/lit8 v3, v3, 0x30

    .line 40
    :cond_2
    move-object/from16 v5, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v5, v10, 0x30

    .line 45
    if-nez v5, :cond_2

    .line 47
    move-object/from16 v5, p1

    .line 49
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_4

    .line 55
    const/16 v6, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v6, 0x10

    .line 60
    :goto_2
    or-int/2addr v3, v6

    .line 61
    :goto_3
    and-int/lit8 v6, v11, 0x4

    .line 63
    if-eqz v6, :cond_6

    .line 65
    or-int/lit16 v3, v3, 0x180

    .line 67
    :cond_5
    move/from16 v7, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v7, v10, 0x180

    .line 72
    if-nez v7, :cond_5

    .line 74
    move/from16 v7, p2

    .line 76
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_7

    .line 82
    const/16 v8, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v8, 0x80

    .line 87
    :goto_4
    or-int/2addr v3, v8

    .line 88
    :goto_5
    and-int/lit8 v8, v11, 0x8

    .line 90
    if-eqz v8, :cond_9

    .line 92
    or-int/lit16 v3, v3, 0xc00

    .line 94
    :cond_8
    move-object/from16 v9, p3

    .line 96
    goto :goto_7

    .line 97
    :cond_9
    and-int/lit16 v9, v10, 0xc00

    .line 99
    if-nez v9, :cond_8

    .line 101
    move-object/from16 v9, p3

    .line 103
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v12

    .line 107
    if-eqz v12, :cond_a

    .line 109
    const/16 v12, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    const/16 v12, 0x400

    .line 114
    :goto_6
    or-int/2addr v3, v12

    .line 115
    :goto_7
    and-int/lit16 v12, v10, 0x6000

    .line 117
    if-nez v12, :cond_d

    .line 119
    and-int/lit8 v12, v11, 0x10

    .line 121
    if-nez v12, :cond_b

    .line 123
    move-object/from16 v12, p4

    .line 125
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 128
    move-result v13

    .line 129
    if-eqz v13, :cond_c

    .line 131
    const/16 v13, 0x4000

    .line 133
    goto :goto_8

    .line 134
    :cond_b
    move-object/from16 v12, p4

    .line 136
    :cond_c
    const/16 v13, 0x2000

    .line 138
    :goto_8
    or-int/2addr v3, v13

    .line 139
    goto :goto_9

    .line 140
    :cond_d
    move-object/from16 v12, p4

    .line 142
    :goto_9
    and-int/lit8 v13, v11, 0x20

    .line 144
    const/high16 v14, 0x30000

    .line 146
    if-eqz v13, :cond_f

    .line 148
    or-int/2addr v3, v14

    .line 149
    :cond_e
    move-object/from16 v14, p5

    .line 151
    goto :goto_b

    .line 152
    :cond_f
    and-int/2addr v14, v10

    .line 153
    if-nez v14, :cond_e

    .line 155
    move-object/from16 v14, p5

    .line 157
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 160
    move-result v15

    .line 161
    if-eqz v15, :cond_10

    .line 163
    const/high16 v15, 0x20000

    .line 165
    goto :goto_a

    .line 166
    :cond_10
    const/high16 v15, 0x10000

    .line 168
    :goto_a
    or-int/2addr v3, v15

    .line 169
    :goto_b
    const/high16 v15, 0x180000

    .line 171
    and-int/2addr v15, v10

    .line 172
    if-nez v15, :cond_13

    .line 174
    and-int/lit8 v15, v11, 0x40

    .line 176
    if-nez v15, :cond_11

    .line 178
    move-object/from16 v15, p6

    .line 180
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 183
    move-result v16

    .line 184
    if-eqz v16, :cond_12

    .line 186
    const/high16 v16, 0x100000

    .line 188
    goto :goto_c

    .line 189
    :cond_11
    move-object/from16 v15, p6

    .line 191
    :cond_12
    const/high16 v16, 0x80000

    .line 193
    :goto_c
    or-int v3, v3, v16

    .line 195
    goto :goto_d

    .line 196
    :cond_13
    move-object/from16 v15, p6

    .line 198
    :goto_d
    and-int/lit16 v0, v11, 0x80

    .line 200
    const/high16 v16, 0xc00000

    .line 202
    if-eqz v0, :cond_14

    .line 204
    or-int v3, v3, v16

    .line 206
    move/from16 p9, v13

    .line 208
    move-object/from16 v13, p7

    .line 210
    goto :goto_f

    .line 211
    :cond_14
    and-int v16, v10, v16

    .line 213
    move/from16 p9, v13

    .line 215
    move-object/from16 v13, p7

    .line 217
    if-nez v16, :cond_16

    .line 219
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 222
    move-result v16

    .line 223
    if-eqz v16, :cond_15

    .line 225
    const/high16 v16, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_15
    const/high16 v16, 0x400000

    .line 230
    :goto_e
    or-int v3, v3, v16

    .line 232
    :cond_16
    :goto_f
    const/high16 v16, 0x6000000

    .line 234
    and-int v16, v10, v16

    .line 236
    move-object/from16 v13, p8

    .line 238
    if-nez v16, :cond_18

    .line 240
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 243
    move-result v16

    .line 244
    if-eqz v16, :cond_17

    .line 246
    const/high16 v16, 0x4000000

    .line 248
    goto :goto_10

    .line 249
    :cond_17
    const/high16 v16, 0x2000000

    .line 251
    :goto_10
    or-int v3, v3, v16

    .line 253
    :cond_18
    const v16, 0x2492493

    .line 256
    move/from16 v29, v0

    .line 258
    and-int v0, v3, v16

    .line 260
    const v13, 0x2492492

    .line 263
    const/4 v14, 0x0

    .line 264
    if-eq v0, v13, :cond_19

    .line 266
    const/4 v0, 0x1

    .line 267
    goto :goto_11

    .line 268
    :cond_19
    move v0, v14

    .line 269
    :goto_11
    and-int/lit8 v13, v3, 0x1

    .line 271
    invoke-interface {v1, v0, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_28

    .line 277
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 280
    and-int/lit8 v0, v10, 0x1

    .line 282
    const v30, -0x380001

    .line 285
    const v17, -0xe001

    .line 288
    const/4 v13, 0x0

    .line 289
    if-eqz v0, :cond_1d

    .line 291
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_1a

    .line 297
    goto :goto_12

    .line 298
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 301
    and-int/lit8 v0, v11, 0x10

    .line 303
    if-eqz v0, :cond_1b

    .line 305
    and-int v3, v3, v17

    .line 307
    :cond_1b
    and-int/lit8 v0, v11, 0x40

    .line 309
    if-eqz v0, :cond_1c

    .line 311
    and-int v3, v3, v30

    .line 313
    :cond_1c
    move-object v0, v15

    .line 314
    move-object v15, v12

    .line 315
    move-object v12, v0

    .line 316
    move-object/from16 v20, p5

    .line 318
    move-object/from16 v0, p7

    .line 320
    move-object/from16 v22, v9

    .line 322
    move-object v8, v13

    .line 323
    move v6, v14

    .line 324
    move-object v13, v1

    .line 325
    move v14, v7

    .line 326
    const/4 v1, 0x1

    .line 327
    goto/16 :goto_16

    .line 329
    :cond_1d
    :goto_12
    if-eqz v4, :cond_1e

    .line 331
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 333
    move-object v5, v0

    .line 334
    :cond_1e
    if-eqz v6, :cond_1f

    .line 336
    const/4 v7, 0x1

    .line 337
    :cond_1f
    if-eqz v8, :cond_20

    .line 339
    move-object v9, v13

    .line 340
    :cond_20
    and-int/lit8 v0, v11, 0x10

    .line 342
    if-eqz v0, :cond_21

    .line 344
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 346
    const/4 v4, 0x6

    .line 347
    invoke-virtual {v0, v1, v4}, Landroidx/compose/material/sc;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/li;

    .line 350
    move-result-object v0

    .line 351
    invoke-virtual {v0}, Landroidx/compose/material/li;->e()Landroidx/compose/foundation/shape/e;

    .line 354
    move-result-object v0

    .line 355
    const/16 v4, 0x32

    .line 357
    invoke-static {v4}, Landroidx/compose/foundation/shape/g;->b(I)Landroidx/compose/foundation/shape/f;

    .line 360
    move-result-object v4

    .line 361
    invoke-virtual {v0, v4, v4, v4, v4}, Landroidx/compose/foundation/shape/e;->d(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;

    .line 364
    move-result-object v0

    .line 365
    and-int v3, v3, v17

    .line 367
    goto :goto_13

    .line 368
    :cond_21
    move-object v0, v12

    .line 369
    :goto_13
    if-eqz p9, :cond_22

    .line 371
    move-object v4, v13

    .line 372
    goto :goto_14

    .line 373
    :cond_22
    move-object/from16 v4, p5

    .line 375
    :goto_14
    and-int/lit8 v6, v11, 0x40

    .line 377
    if-eqz v6, :cond_23

    .line 379
    sget-object v12, Landroidx/compose/material/o5;->a:Landroidx/compose/material/o5;

    .line 381
    const-wide/16 v21, 0x0

    .line 383
    const-wide/16 v23, 0x0

    .line 385
    move-object v8, v13

    .line 386
    move v6, v14

    .line 387
    const-wide/16 v13, 0x0

    .line 389
    const/16 v17, 0x1

    .line 391
    const-wide/16 v15, 0x0

    .line 393
    move/from16 v19, v17

    .line 395
    const-wide/16 v17, 0x0

    .line 397
    move/from16 v25, v19

    .line 399
    const-wide/16 v19, 0x0

    .line 401
    const/high16 v26, 0x180000

    .line 403
    const/16 v27, 0x3f

    .line 405
    move/from16 v31, v25

    .line 407
    move-object/from16 v25, v1

    .line 409
    move/from16 v1, v31

    .line 411
    invoke-virtual/range {v12 .. v27}, Landroidx/compose/material/o5;->a(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/n5;

    .line 414
    move-result-object v12

    .line 415
    move-object/from16 v13, v25

    .line 417
    and-int v3, v3, v30

    .line 419
    goto :goto_15

    .line 420
    :cond_23
    move-object v8, v13

    .line 421
    move v6, v14

    .line 422
    move-object v13, v1

    .line 423
    const/4 v1, 0x1

    .line 424
    move-object v12, v15

    .line 425
    :goto_15
    move-object v15, v0

    .line 426
    move-object/from16 v20, v4

    .line 428
    move v14, v7

    .line 429
    if-eqz v29, :cond_24

    .line 431
    move-object v0, v8

    .line 432
    move-object/from16 v22, v9

    .line 434
    goto :goto_16

    .line 435
    :cond_24
    move-object/from16 v22, v9

    .line 437
    move-object/from16 v0, p7

    .line 439
    :goto_16
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->i0()V

    .line 442
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 445
    move-result v4

    .line 446
    if-eqz v4, :cond_25

    .line 448
    const/4 v4, -0x1

    .line 449
    const-string v7, "androidx.compose.material.Chip (Chip.kt:99)"

    .line 451
    const v9, -0x4970bd92

    .line 454
    invoke-static {v9, v3, v4, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 457
    :cond_25
    shr-int/lit8 v4, v3, 0x6

    .line 459
    and-int/lit8 v4, v4, 0xe

    .line 461
    shr-int/lit8 v7, v3, 0xf

    .line 463
    and-int/lit8 v7, v7, 0x70

    .line 465
    or-int/2addr v4, v7

    .line 466
    invoke-interface {v12, v14, v13, v4}, Landroidx/compose/material/n5;->b(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 469
    move-result-object v7

    .line 470
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 473
    move-result-object v9

    .line 474
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 476
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 479
    move-result-object v1

    .line 480
    if-ne v9, v1, :cond_26

    .line 482
    new-instance v9, Landroidx/compose/material/w5;

    .line 484
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 487
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 490
    :cond_26
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 492
    const/4 v1, 0x1

    .line 493
    invoke-static {v5, v6, v9, v1, v8}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 496
    move-result-object v6

    .line 497
    invoke-interface {v12, v14, v13, v4}, Landroidx/compose/material/n5;->a(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 500
    move-result-object v1

    .line 501
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 504
    move-result-object v1

    .line 505
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 507
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 510
    move-result-wide v8

    .line 511
    invoke-interface {v7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 514
    move-result-object v1

    .line 515
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 517
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 520
    move-result-wide v23

    .line 521
    const/16 v27, 0x0

    .line 523
    const/16 v28, 0x0

    .line 525
    const/high16 v25, 0x3f800000    # 1.0f

    .line 527
    const/16 v26, 0x0

    .line 529
    const/16 v29, 0xe

    .line 531
    const/16 v30, 0x0

    .line 533
    invoke-static/range {v23 .. v30}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 536
    move-result-wide v18

    .line 537
    new-instance v1, Landroidx/compose/material/x5;

    .line 539
    move-object/from16 p6, p8

    .line 541
    move-object/from16 p3, v0

    .line 543
    move-object/from16 p1, v1

    .line 545
    move-object/from16 p2, v7

    .line 547
    move-object/from16 p4, v12

    .line 549
    move/from16 p5, v14

    .line 551
    invoke-direct/range {p1 .. p6}, Landroidx/compose/material/x5;-><init>(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;)V

    .line 554
    move-object/from16 v4, p1

    .line 556
    move-object/from16 v1, p3

    .line 558
    move-object/from16 v0, p4

    .line 560
    const/16 v7, 0x36

    .line 562
    const v12, -0x6e387a4b

    .line 565
    const/4 v0, 0x1

    .line 566
    invoke-static {v12, v0, v4, v13, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 569
    move-result-object v23

    .line 570
    and-int/lit8 v0, v3, 0xe

    .line 572
    const/high16 v4, 0x30000000

    .line 574
    or-int/2addr v0, v4

    .line 575
    and-int/lit16 v4, v3, 0x380

    .line 577
    or-int/2addr v0, v4

    .line 578
    shr-int/lit8 v4, v3, 0x3

    .line 580
    and-int/lit16 v4, v4, 0x1c00

    .line 582
    or-int/2addr v0, v4

    .line 583
    const/high16 v4, 0x380000

    .line 585
    shl-int/lit8 v7, v3, 0x3

    .line 587
    and-int/2addr v4, v7

    .line 588
    or-int/2addr v0, v4

    .line 589
    const/high16 v4, 0xe000000

    .line 591
    shl-int/lit8 v3, v3, 0xf

    .line 593
    and-int/2addr v3, v4

    .line 594
    or-int v25, v0, v3

    .line 596
    const/16 v26, 0x80

    .line 598
    const/16 v21, 0x0

    .line 600
    move-object v12, v2

    .line 601
    move-wide/from16 v16, v8

    .line 603
    move-object/from16 v24, v13

    .line 605
    move-object v13, v6

    .line 606
    invoke-static/range {v12 .. v26}, Landroidx/compose/material/il;->k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 609
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 612
    move-result v0

    .line 613
    if-eqz v0, :cond_27

    .line 615
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 618
    :cond_27
    move-object/from16 v7, p4

    .line 620
    move-object v8, v1

    .line 621
    move-object v2, v5

    .line 622
    move v3, v14

    .line 623
    move-object v5, v15

    .line 624
    move-object/from16 v6, v20

    .line 626
    move-object/from16 v4, v22

    .line 628
    goto :goto_17

    .line 629
    :cond_28
    move-object/from16 v24, v1

    .line 631
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 634
    move-object/from16 v6, p5

    .line 636
    move-object/from16 v8, p7

    .line 638
    move-object v2, v5

    .line 639
    move v3, v7

    .line 640
    move-object v4, v9

    .line 641
    move-object v5, v12

    .line 642
    move-object v7, v15

    .line 643
    :goto_17
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 646
    move-result-object v12

    .line 647
    if-eqz v12, :cond_29

    .line 649
    new-instance v0, Landroidx/compose/material/y5;

    .line 651
    move-object/from16 v1, p0

    .line 653
    move-object/from16 v9, p8

    .line 655
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/y5;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;II)V

    .line 658
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 660
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 663
    :cond_29
    return-void
.end method

.method private static final l(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final m(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/n;->a()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final n(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x18a3
        key = -0x6e387a4b
        startOffset = 0x1334
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v1, p6, 0x1

    .line 12
    invoke-interface {p5, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material.Chip.<anonymous> (Chip.kt:111)"

    .line 26
    const v1, -0x6e387a4b

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p6, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 36
    move-result-object p6

    .line 37
    invoke-static {p0}, Landroidx/compose/material/z5;->l(Landroidx/compose/runtime/d9;)J

    .line 40
    move-result-wide v0

    .line 41
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p6, p0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 52
    move-result-object p0

    .line 53
    new-instance p6, Landroidx/compose/material/u5;

    .line 55
    invoke-direct {p6, p1, p2, p3, p4}, Landroidx/compose/material/u5;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;)V

    .line 58
    const/16 p1, 0x36

    .line 60
    const p2, 0x6bc54a75    # 4.7702E26f

    .line 63
    invoke-static {p2, v2, p6, p5, p1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 66
    move-result-object p1

    .line 67
    sget p2, Landroidx/compose/runtime/h6;->i:I

    .line 69
    or-int/lit8 p2, p2, 0x30

    .line 71
    invoke-static {p0, p1, p5, p2}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_3

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->E()V

    .line 87
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    return-object p0
.end method

.method private static final o(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x189d
        key = 0x6bc54a75
        startOffset = 0x1386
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
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v1, p5, 0x1

    .line 12
    invoke-interface {p4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material.Chip.<anonymous>.<anonymous> (Chip.kt:112)"

    .line 27
    const v3, 0x6bc54a75    # 4.7702E26f

    .line 30
    invoke-static {v3, p5, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object p5, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 35
    const/4 v0, 0x6

    .line 36
    invoke-virtual {p5, p4, v0}, Landroidx/compose/material/sc;->c(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/rq;

    .line 39
    move-result-object p5

    .line 40
    invoke-virtual {p5}, Landroidx/compose/material/rq;->d()Landroidx/compose/ui/text/v4;

    .line 43
    move-result-object p5

    .line 44
    new-instance v0, Landroidx/compose/material/t5;

    .line 46
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/compose/material/t5;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;)V

    .line 49
    const/16 p0, 0x36

    .line 51
    const p1, 0x59d36b66

    .line 54
    invoke-static {p1, v2, v0, p4, p0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 57
    move-result-object p0

    .line 58
    const/16 p1, 0x30

    .line 60
    invoke-static {p5, p0, p4, p1}, Landroidx/compose/material/hq;->l(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_3

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 76
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    return-object p0
.end method

.method private static final p(Lkotlin/jvm/functions/Function2;Landroidx/compose/material/n5;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1893
        key = 0x59d36b66
        startOffset = 0x13cd
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    move/from16 v1, p5

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eq v2, v3, :cond_0

    .line 12
    move v2, v4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v5

    .line 15
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 17
    invoke-interface {v0, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_8

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    const-string v2, "androidx.compose.material.Chip.<anonymous>.<anonymous>.<anonymous> (Chip.kt:113)"

    .line 31
    const v3, 0x59d36b66

    .line 34
    const/4 v6, -0x1

    .line 35
    invoke-static {v3, v1, v6, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 40
    sget-object v2, Landroidx/compose/material/o5;->a:Landroidx/compose/material/o5;

    .line 42
    invoke-virtual {v2}, Landroidx/compose/material/o5;->d()F

    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-static {v1, v3, v2, v4, v6}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object v7

    .line 52
    if-nez p0, :cond_2

    .line 54
    sget v2, Landroidx/compose/material/z5;->a:F

    .line 56
    :goto_1
    move v8, v2

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    int-to-float v2, v5

    .line 59
    goto :goto_1

    .line 60
    :goto_2
    sget v10, Landroidx/compose/material/z5;->a:F

    .line 62
    const/4 v9, 0x0

    .line 63
    const/4 v11, 0x0

    .line 64
    const/16 v12, 0xa

    .line 66
    const/4 v13, 0x0

    .line 67
    invoke-static/range {v7 .. v13}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 70
    move-result-object v2

    .line 71
    sget-object v3, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 73
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 76
    move-result-object v3

    .line 77
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 79
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 82
    move-result-object v4

    .line 83
    const/16 v7, 0x36

    .line 85
    invoke-static {v3, v4, v0, v7}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 88
    move-result-object v3

    .line 89
    invoke-static {v0, v5}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 92
    move-result v4

    .line 93
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 96
    move-result-object v7

    .line 97
    invoke-static {v0, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 100
    move-result-object v2

    .line 101
    sget-object v8, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 103
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 106
    move-result-object v9

    .line 107
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 110
    move-result-object v10

    .line 111
    if-eqz v10, :cond_7

    .line 113
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->A()V

    .line 116
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->Y()Z

    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_3

    .line 122
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 125
    goto :goto_3

    .line 126
    :cond_3
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->v()V

    .line 129
    :goto_3
    invoke-static {v8, v0, v3, v0, v7}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 132
    move-result-object v3

    .line 133
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->Y()Z

    .line 136
    move-result v6

    .line 137
    if-nez v6, :cond_4

    .line 139
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 142
    move-result-object v6

    .line 143
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    move-result-object v7

    .line 147
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    move-result v6

    .line 151
    if-nez v6, :cond_5

    .line 153
    :cond_4
    invoke-static {v4, v0, v4, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 156
    :cond_5
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 159
    move-result-object v3

    .line 160
    invoke-static {v0, v2, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 163
    sget-object v2, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 165
    const/4 v3, 0x6

    .line 166
    if-eqz p0, :cond_6

    .line 168
    const v4, 0x6eaf480f

    .line 171
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 174
    sget v4, Landroidx/compose/material/z5;->b:F

    .line 176
    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 179
    move-result-object v4

    .line 180
    invoke-static {v4, v0, v3}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 183
    move/from16 v6, p2

    .line 185
    invoke-interface {p1, v6, v0, v5}, Landroidx/compose/material/n5;->c(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 188
    move-result-object v4

    .line 189
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 192
    move-result-object v5

    .line 193
    invoke-interface {v4}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 196
    move-result-object v6

    .line 197
    check-cast v6, Landroidx/compose/ui/graphics/h2;

    .line 199
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 202
    move-result-wide v6

    .line 203
    invoke-static {v6, v7}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 206
    move-result-object v6

    .line 207
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 210
    move-result-object v5

    .line 211
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 214
    move-result-object v6

    .line 215
    invoke-interface {v4}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 218
    move-result-object v4

    .line 219
    check-cast v4, Landroidx/compose/ui/graphics/h2;

    .line 221
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 224
    move-result-wide v7

    .line 225
    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 228
    move-result v4

    .line 229
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 232
    move-result-object v4

    .line 233
    invoke-virtual {v6, v4}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 236
    move-result-object v4

    .line 237
    filled-new-array {v5, v4}, [Landroidx/compose/runtime/h6;

    .line 240
    move-result-object v4

    .line 241
    sget v5, Landroidx/compose/runtime/h6;->i:I

    .line 243
    invoke-static {v4, p0, v0, v5}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 246
    sget p0, Landroidx/compose/material/z5;->c:F

    .line 248
    invoke-static {v1, p0}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 251
    move-result-object p0

    .line 252
    invoke-static {p0, v0, v3}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 255
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 258
    goto :goto_4

    .line 259
    :cond_6
    const p0, 0x6eb763f8

    .line 262
    invoke-interface {v0, p0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 265
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 268
    :goto_4
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 271
    move-result-object p0

    .line 272
    move-object/from16 v1, p3

    .line 274
    invoke-interface {v1, v2, v0, p0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 280
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 283
    move-result p0

    .line 284
    if-eqz p0, :cond_9

    .line 286
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 289
    goto :goto_5

    .line 290
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 293
    throw v6

    .line 294
    :cond_8
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 297
    :cond_9
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 299
    return-object p0
.end method

.method private static final q(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final r(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move-object/from16 v5, p4

    .line 14
    move-object/from16 v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    move-object/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/z5;->k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static final s(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 39
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/material/ki;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3495
        key = 0x4260b96
        startOffset = 0x2141
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/material/ki;",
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
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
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
    move/from16 v0, p0

    .line 3
    move-object/from16 v1, p7

    .line 5
    move/from16 v2, p13

    .line 7
    move/from16 v3, p15

    .line 9
    const v4, 0x4260b96

    .line 12
    move-object/from16 v5, p12

    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v13

    .line 18
    and-int/lit8 v5, v2, 0x6

    .line 20
    if-nez v5, :cond_1

    .line 22
    invoke-interface {v13, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_0

    .line 28
    const/4 v5, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v5, 0x2

    .line 31
    :goto_0
    or-int/2addr v5, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v5, v2

    .line 34
    :goto_1
    and-int/lit8 v8, v2, 0x30

    .line 36
    if-nez v8, :cond_3

    .line 38
    move-object/from16 v8, p1

    .line 40
    invoke-interface {v13, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v11

    .line 44
    if-eqz v11, :cond_2

    .line 46
    const/16 v11, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v11, 0x10

    .line 51
    :goto_2
    or-int/2addr v5, v11

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v8, p1

    .line 55
    :goto_3
    and-int/lit8 v11, v3, 0x4

    .line 57
    if-eqz v11, :cond_5

    .line 59
    or-int/lit16 v5, v5, 0x180

    .line 61
    :cond_4
    move-object/from16 v12, p2

    .line 63
    goto :goto_5

    .line 64
    :cond_5
    and-int/lit16 v12, v2, 0x180

    .line 66
    if-nez v12, :cond_4

    .line 68
    move-object/from16 v12, p2

    .line 70
    invoke-interface {v13, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 73
    move-result v14

    .line 74
    if-eqz v14, :cond_6

    .line 76
    const/16 v14, 0x100

    .line 78
    goto :goto_4

    .line 79
    :cond_6
    const/16 v14, 0x80

    .line 81
    :goto_4
    or-int/2addr v5, v14

    .line 82
    :goto_5
    and-int/lit8 v14, v3, 0x8

    .line 84
    if-eqz v14, :cond_8

    .line 86
    or-int/lit16 v5, v5, 0xc00

    .line 88
    :cond_7
    move/from16 v15, p3

    .line 90
    goto :goto_7

    .line 91
    :cond_8
    and-int/lit16 v15, v2, 0xc00

    .line 93
    if-nez v15, :cond_7

    .line 95
    move/from16 v15, p3

    .line 97
    invoke-interface {v13, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 100
    move-result v16

    .line 101
    if-eqz v16, :cond_9

    .line 103
    const/16 v16, 0x800

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    const/16 v16, 0x400

    .line 108
    :goto_6
    or-int v5, v5, v16

    .line 110
    :goto_7
    and-int/lit8 v16, v3, 0x10

    .line 112
    if-eqz v16, :cond_b

    .line 114
    or-int/lit16 v5, v5, 0x6000

    .line 116
    :cond_a
    move-object/from16 v6, p4

    .line 118
    goto :goto_9

    .line 119
    :cond_b
    and-int/lit16 v6, v2, 0x6000

    .line 121
    if-nez v6, :cond_a

    .line 123
    move-object/from16 v6, p4

    .line 125
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 128
    move-result v17

    .line 129
    if-eqz v17, :cond_c

    .line 131
    const/16 v17, 0x4000

    .line 133
    goto :goto_8

    .line 134
    :cond_c
    const/16 v17, 0x2000

    .line 136
    :goto_8
    or-int v5, v5, v17

    .line 138
    :goto_9
    const/high16 v17, 0x30000

    .line 140
    and-int v17, v2, v17

    .line 142
    if-nez v17, :cond_e

    .line 144
    and-int/lit8 v17, v3, 0x20

    .line 146
    move-object/from16 v7, p5

    .line 148
    if-nez v17, :cond_d

    .line 150
    invoke-interface {v13, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 153
    move-result v18

    .line 154
    if-eqz v18, :cond_d

    .line 156
    const/high16 v18, 0x20000

    .line 158
    goto :goto_a

    .line 159
    :cond_d
    const/high16 v18, 0x10000

    .line 161
    :goto_a
    or-int v5, v5, v18

    .line 163
    goto :goto_b

    .line 164
    :cond_e
    move-object/from16 v7, p5

    .line 166
    :goto_b
    and-int/lit8 v18, v3, 0x40

    .line 168
    const/high16 v19, 0x180000

    .line 170
    if-eqz v18, :cond_f

    .line 172
    or-int v5, v5, v19

    .line 174
    move-object/from16 v9, p6

    .line 176
    goto :goto_d

    .line 177
    :cond_f
    and-int v19, v2, v19

    .line 179
    move-object/from16 v9, p6

    .line 181
    if-nez v19, :cond_11

    .line 183
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 186
    move-result v20

    .line 187
    if-eqz v20, :cond_10

    .line 189
    const/high16 v20, 0x100000

    .line 191
    goto :goto_c

    .line 192
    :cond_10
    const/high16 v20, 0x80000

    .line 194
    :goto_c
    or-int v5, v5, v20

    .line 196
    :cond_11
    :goto_d
    const/high16 v20, 0xc00000

    .line 198
    and-int v20, v2, v20

    .line 200
    if-nez v20, :cond_14

    .line 202
    and-int/lit16 v10, v3, 0x80

    .line 204
    if-nez v10, :cond_13

    .line 206
    const/high16 v10, 0x1000000

    .line 208
    and-int/2addr v10, v2

    .line 209
    if-nez v10, :cond_12

    .line 211
    invoke-interface {v13, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 214
    move-result v10

    .line 215
    goto :goto_e

    .line 216
    :cond_12
    invoke-interface {v13, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 219
    move-result v10

    .line 220
    :goto_e
    if-eqz v10, :cond_13

    .line 222
    const/high16 v10, 0x800000

    .line 224
    goto :goto_f

    .line 225
    :cond_13
    const/high16 v10, 0x400000

    .line 227
    :goto_f
    or-int/2addr v5, v10

    .line 228
    :cond_14
    and-int/lit16 v10, v3, 0x100

    .line 230
    const/high16 v21, 0x6000000

    .line 232
    if-eqz v10, :cond_15

    .line 234
    or-int v5, v5, v21

    .line 236
    move-object/from16 v4, p8

    .line 238
    goto :goto_11

    .line 239
    :cond_15
    and-int v21, v2, v21

    .line 241
    move-object/from16 v4, p8

    .line 243
    if-nez v21, :cond_17

    .line 245
    invoke-interface {v13, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 248
    move-result v21

    .line 249
    if-eqz v21, :cond_16

    .line 251
    const/high16 v21, 0x4000000

    .line 253
    goto :goto_10

    .line 254
    :cond_16
    const/high16 v21, 0x2000000

    .line 256
    :goto_10
    or-int v5, v5, v21

    .line 258
    :cond_17
    :goto_11
    and-int/lit16 v6, v3, 0x200

    .line 260
    const/high16 v21, 0x30000000

    .line 262
    if-eqz v6, :cond_19

    .line 264
    or-int v5, v5, v21

    .line 266
    :cond_18
    move/from16 v21, v6

    .line 268
    move-object/from16 v6, p9

    .line 270
    goto :goto_13

    .line 271
    :cond_19
    and-int v21, v2, v21

    .line 273
    if-nez v21, :cond_18

    .line 275
    move/from16 v21, v6

    .line 277
    move-object/from16 v6, p9

    .line 279
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 282
    move-result v22

    .line 283
    if-eqz v22, :cond_1a

    .line 285
    const/high16 v22, 0x20000000

    .line 287
    goto :goto_12

    .line 288
    :cond_1a
    const/high16 v22, 0x10000000

    .line 290
    :goto_12
    or-int v5, v5, v22

    .line 292
    :goto_13
    and-int/lit16 v6, v3, 0x400

    .line 294
    if-eqz v6, :cond_1b

    .line 296
    or-int/lit8 v17, p14, 0x6

    .line 298
    move/from16 v22, v6

    .line 300
    move-object/from16 v6, p10

    .line 302
    goto :goto_15

    .line 303
    :cond_1b
    and-int/lit8 v22, p14, 0x6

    .line 305
    if-nez v22, :cond_1d

    .line 307
    move/from16 v22, v6

    .line 309
    move-object/from16 v6, p10

    .line 311
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 314
    move-result v23

    .line 315
    if-eqz v23, :cond_1c

    .line 317
    const/16 v17, 0x4

    .line 319
    goto :goto_14

    .line 320
    :cond_1c
    const/16 v17, 0x2

    .line 322
    :goto_14
    or-int v17, p14, v17

    .line 324
    goto :goto_15

    .line 325
    :cond_1d
    move/from16 v22, v6

    .line 327
    move-object/from16 v6, p10

    .line 329
    move/from16 v17, p14

    .line 331
    :goto_15
    and-int/lit8 v23, p14, 0x30

    .line 333
    move-object/from16 v6, p11

    .line 335
    if-nez v23, :cond_1f

    .line 337
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 340
    move-result v23

    .line 341
    if-eqz v23, :cond_1e

    .line 343
    const/16 v19, 0x20

    .line 345
    goto :goto_16

    .line 346
    :cond_1e
    const/16 v19, 0x10

    .line 348
    :goto_16
    or-int v17, v17, v19

    .line 350
    :cond_1f
    move/from16 v6, v17

    .line 352
    const v17, 0x12492493

    .line 355
    and-int v1, v5, v17

    .line 357
    move/from16 p12, v6

    .line 359
    const v6, 0x12492492

    .line 362
    const/4 v7, 0x0

    .line 363
    if-ne v1, v6, :cond_21

    .line 365
    and-int/lit8 v1, p12, 0x13

    .line 367
    const/16 v6, 0x12

    .line 369
    if-eq v1, v6, :cond_20

    .line 371
    goto :goto_17

    .line 372
    :cond_20
    move v1, v7

    .line 373
    goto :goto_18

    .line 374
    :cond_21
    :goto_17
    const/4 v1, 0x1

    .line 375
    :goto_18
    and-int/lit8 v6, v5, 0x1

    .line 377
    invoke-interface {v13, v1, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 380
    move-result v1

    .line 381
    if-eqz v1, :cond_32

    .line 383
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->u0()V

    .line 386
    and-int/lit8 v1, v2, 0x1

    .line 388
    const v27, -0x1c00001

    .line 391
    const v19, -0x70001

    .line 394
    const/4 v6, 0x0

    .line 395
    if-eqz v1, :cond_25

    .line 397
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->H()Z

    .line 400
    move-result v1

    .line 401
    if-eqz v1, :cond_22

    .line 403
    goto :goto_19

    .line 404
    :cond_22
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 407
    and-int/lit8 v1, v3, 0x20

    .line 409
    if-eqz v1, :cond_23

    .line 411
    and-int v5, v5, v19

    .line 413
    :cond_23
    and-int/lit16 v1, v3, 0x80

    .line 415
    if-eqz v1, :cond_24

    .line 417
    and-int v5, v5, v27

    .line 419
    :cond_24
    move-object v1, v12

    .line 420
    move v12, v5

    .line 421
    move-object v5, v1

    .line 422
    move-object/from16 v11, p4

    .line 424
    move-object/from16 v30, p5

    .line 426
    move-object/from16 v8, p9

    .line 428
    move-object/from16 v10, p10

    .line 430
    move/from16 v1, p12

    .line 432
    move v3, v7

    .line 433
    const/4 v2, 0x1

    .line 434
    move-object v7, v4

    .line 435
    move-object v4, v6

    .line 436
    move-object/from16 v6, p7

    .line 438
    goto/16 :goto_24

    .line 440
    :cond_25
    :goto_19
    if-eqz v11, :cond_26

    .line 442
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 444
    goto :goto_1a

    .line 445
    :cond_26
    move-object v1, v12

    .line 446
    :goto_1a
    if-eqz v14, :cond_27

    .line 448
    const/16 v28, 0x1

    .line 450
    goto :goto_1b

    .line 451
    :cond_27
    move/from16 v28, v15

    .line 453
    :goto_1b
    if-eqz v16, :cond_28

    .line 455
    move-object/from16 v29, v6

    .line 457
    goto :goto_1c

    .line 458
    :cond_28
    move-object/from16 v29, p4

    .line 460
    :goto_1c
    and-int/lit8 v11, v3, 0x20

    .line 462
    if-eqz v11, :cond_29

    .line 464
    sget-object v11, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 466
    const/4 v12, 0x6

    .line 467
    invoke-virtual {v11, v13, v12}, Landroidx/compose/material/sc;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/li;

    .line 470
    move-result-object v11

    .line 471
    invoke-virtual {v11}, Landroidx/compose/material/li;->e()Landroidx/compose/foundation/shape/e;

    .line 474
    move-result-object v11

    .line 475
    const/16 v12, 0x32

    .line 477
    invoke-static {v12}, Landroidx/compose/foundation/shape/g;->b(I)Landroidx/compose/foundation/shape/f;

    .line 480
    move-result-object v12

    .line 481
    invoke-virtual {v11, v12, v12, v12, v12}, Landroidx/compose/foundation/shape/e;->d(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;

    .line 484
    move-result-object v11

    .line 485
    and-int v5, v5, v19

    .line 487
    move-object/from16 v30, v11

    .line 489
    :goto_1d
    move/from16 v31, v5

    .line 491
    goto :goto_1e

    .line 492
    :cond_29
    move-object/from16 v30, p5

    .line 494
    goto :goto_1d

    .line 495
    :goto_1e
    if-eqz v18, :cond_2a

    .line 497
    move-object/from16 v32, v6

    .line 499
    goto :goto_1f

    .line 500
    :cond_2a
    move-object/from16 v32, v9

    .line 502
    :goto_1f
    and-int/lit16 v5, v3, 0x80

    .line 504
    if-eqz v5, :cond_2b

    .line 506
    sget-object v5, Landroidx/compose/material/o5;->a:Landroidx/compose/material/o5;

    .line 508
    move/from16 v9, v21

    .line 510
    const-wide/16 v20, 0x0

    .line 512
    move/from16 v11, v22

    .line 514
    const-wide/16 v22, 0x0

    .line 516
    move-object v14, v6

    .line 517
    move v12, v7

    .line 518
    const-wide/16 v6, 0x0

    .line 520
    move v15, v9

    .line 521
    const-wide/16 v8, 0x0

    .line 523
    move/from16 v16, v10

    .line 525
    move/from16 v18, v11

    .line 527
    const-wide/16 v10, 0x0

    .line 529
    move/from16 v19, v12

    .line 531
    move-object/from16 v24, v13

    .line 533
    const-wide/16 v12, 0x0

    .line 535
    move-object/from16 v26, v14

    .line 537
    move/from16 v25, v15

    .line 539
    const-wide/16 v14, 0x0

    .line 541
    move/from16 v33, v16

    .line 543
    const/16 v34, 0x1

    .line 545
    const-wide/16 v16, 0x0

    .line 547
    move/from16 v35, v18

    .line 549
    move/from16 v36, v19

    .line 551
    const-wide/16 v18, 0x0

    .line 553
    move/from16 v37, v25

    .line 555
    const/high16 v25, 0x30000000

    .line 557
    move-object/from16 v38, v26

    .line 559
    const/16 v26, 0x1ff

    .line 561
    move-object/from16 p2, v1

    .line 563
    move/from16 v2, v34

    .line 565
    move/from16 v3, v36

    .line 567
    move-object/from16 v4, v38

    .line 569
    move/from16 v1, p12

    .line 571
    invoke-virtual/range {v5 .. v26}, Landroidx/compose/material/o5;->b(JJJJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/ki;

    .line 574
    move-result-object v5

    .line 575
    move-object/from16 v13, v24

    .line 577
    and-int v6, v31, v27

    .line 579
    move/from16 v31, v6

    .line 581
    goto :goto_20

    .line 582
    :cond_2b
    move-object/from16 p2, v1

    .line 584
    move-object v4, v6

    .line 585
    move v3, v7

    .line 586
    move/from16 v33, v10

    .line 588
    move/from16 v37, v21

    .line 590
    move/from16 v35, v22

    .line 592
    const/4 v2, 0x1

    .line 593
    move/from16 v1, p12

    .line 595
    move-object/from16 v5, p7

    .line 597
    :goto_20
    if-eqz v33, :cond_2c

    .line 599
    move-object v6, v4

    .line 600
    goto :goto_21

    .line 601
    :cond_2c
    move-object/from16 v6, p8

    .line 603
    :goto_21
    if-eqz v37, :cond_2d

    .line 605
    move-object v7, v4

    .line 606
    goto :goto_22

    .line 607
    :cond_2d
    move-object/from16 v7, p9

    .line 609
    :goto_22
    if-eqz v35, :cond_2e

    .line 611
    move-object v10, v4

    .line 612
    :goto_23
    move-object v8, v7

    .line 613
    move/from16 v15, v28

    .line 615
    move-object/from16 v11, v29

    .line 617
    move/from16 v12, v31

    .line 619
    move-object/from16 v9, v32

    .line 621
    move-object v7, v6

    .line 622
    move-object v6, v5

    .line 623
    move-object/from16 v5, p2

    .line 625
    goto :goto_24

    .line 626
    :cond_2e
    move-object/from16 v10, p10

    .line 628
    goto :goto_23

    .line 629
    :goto_24
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->i0()V

    .line 632
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 635
    move-result v14

    .line 636
    if-eqz v14, :cond_2f

    .line 638
    const-string v14, "androidx.compose.material.FilterChip (Chip.kt:194)"

    .line 640
    const v2, 0x4260b96

    .line 643
    invoke-static {v2, v12, v1, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 646
    :cond_2f
    shr-int/lit8 v1, v12, 0x9

    .line 648
    and-int/lit8 v1, v1, 0xe

    .line 650
    shl-int/lit8 v2, v12, 0x3

    .line 652
    and-int/lit8 v14, v2, 0x70

    .line 654
    or-int/2addr v1, v14

    .line 655
    shr-int/lit8 v14, v12, 0xf

    .line 657
    and-int/lit16 v14, v14, 0x380

    .line 659
    or-int/2addr v1, v14

    .line 660
    invoke-interface {v6, v15, v0, v13, v1}, Landroidx/compose/material/ki;->c(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 663
    move-result-object v14

    .line 664
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 667
    move-result-object v3

    .line 668
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 670
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 673
    move-result-object v4

    .line 674
    if-ne v3, v4, :cond_30

    .line 676
    new-instance v3, Landroidx/compose/material/p5;

    .line 678
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 681
    invoke-interface {v13, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 684
    :cond_30
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 686
    move/from16 p12, v2

    .line 688
    move-object/from16 p4, v7

    .line 690
    const/4 v2, 0x0

    .line 691
    const/4 v4, 0x1

    .line 692
    const/4 v7, 0x0

    .line 693
    invoke-static {v5, v2, v3, v4, v7}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 696
    move-result-object v2

    .line 697
    invoke-interface {v6, v15, v0, v13, v1}, Landroidx/compose/material/ki;->d(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 700
    move-result-object v1

    .line 701
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 704
    move-result-object v1

    .line 705
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 707
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 710
    move-result-wide v3

    .line 711
    invoke-interface {v14}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 714
    move-result-object v1

    .line 715
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 717
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 720
    move-result-wide v18

    .line 721
    const/16 v22, 0x0

    .line 723
    const/16 v23, 0x0

    .line 725
    const/high16 v20, 0x3f800000    # 1.0f

    .line 727
    const/16 v21, 0x0

    .line 729
    const/16 v24, 0xe

    .line 731
    const/16 v25, 0x0

    .line 733
    invoke-static/range {v18 .. v25}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 736
    move-result-wide v18

    .line 737
    new-instance v1, Landroidx/compose/material/q5;

    .line 739
    move-object/from16 p8, p11

    .line 741
    move/from16 p5, v0

    .line 743
    move-object/from16 p2, v1

    .line 745
    move-object/from16 p9, v6

    .line 747
    move-object/from16 p6, v8

    .line 749
    move-object/from16 p7, v10

    .line 751
    move-object/from16 p3, v14

    .line 753
    move/from16 p10, v15

    .line 755
    invoke-direct/range {p2 .. p10}, Landroidx/compose/material/q5;-><init>(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;Z)V

    .line 758
    move-object/from16 v21, p4

    .line 760
    move-object/from16 v22, p6

    .line 762
    move-object/from16 v23, p7

    .line 764
    move-object/from16 v20, p9

    .line 766
    move-object v0, v5

    .line 767
    move-wide v5, v3

    .line 768
    move/from16 v3, p10

    .line 770
    const/16 v4, 0x36

    .line 772
    const v7, -0x39c28d5

    .line 775
    const/4 v8, 0x1

    .line 776
    invoke-static {v7, v8, v1, v13, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 779
    move-result-object v1

    .line 780
    and-int/lit16 v4, v12, 0x1c7e

    .line 782
    const v7, 0xe000

    .line 785
    shr-int/lit8 v8, v12, 0x3

    .line 787
    and-int/2addr v7, v8

    .line 788
    or-int/2addr v4, v7

    .line 789
    const/high16 v7, 0x1c00000

    .line 791
    and-int v7, p12, v7

    .line 793
    or-int/2addr v4, v7

    .line 794
    shl-int/lit8 v7, v12, 0xf

    .line 796
    const/high16 v8, 0x70000000

    .line 798
    and-int/2addr v7, v8

    .line 799
    or-int v14, v4, v7

    .line 801
    const/16 v16, 0x100

    .line 803
    const/4 v10, 0x0

    .line 804
    const/4 v15, 0x6

    .line 805
    move-object/from16 v17, v0

    .line 807
    move-object v12, v1

    .line 808
    move-wide/from16 v7, v18

    .line 810
    move-object/from16 v4, v30

    .line 812
    move/from16 v0, p0

    .line 814
    move-object/from16 v1, p1

    .line 816
    invoke-static/range {v0 .. v16}, Landroidx/compose/material/il;->l(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 819
    move-object/from16 v24, v13

    .line 821
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 824
    move-result v0

    .line 825
    if-eqz v0, :cond_31

    .line 827
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 830
    :cond_31
    move-object v6, v4

    .line 831
    move-object v7, v9

    .line 832
    move-object v5, v11

    .line 833
    move-object/from16 v8, v20

    .line 835
    move-object/from16 v9, v21

    .line 837
    move-object/from16 v10, v22

    .line 839
    move-object/from16 v11, v23

    .line 841
    move v4, v3

    .line 842
    move-object/from16 v3, v17

    .line 844
    goto :goto_25

    .line 845
    :cond_32
    move-object/from16 v24, v13

    .line 847
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 850
    move-object/from16 v5, p4

    .line 852
    move-object/from16 v6, p5

    .line 854
    move-object/from16 v8, p7

    .line 856
    move-object/from16 v10, p9

    .line 858
    move-object/from16 v11, p10

    .line 860
    move-object v7, v9

    .line 861
    move-object v3, v12

    .line 862
    move v4, v15

    .line 863
    move-object/from16 v9, p8

    .line 865
    :goto_25
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 868
    move-result-object v16

    .line 869
    if-eqz v16, :cond_33

    .line 871
    new-instance v0, Landroidx/compose/material/r5;

    .line 873
    move/from16 v1, p0

    .line 875
    move-object/from16 v2, p1

    .line 877
    move-object/from16 v12, p11

    .line 879
    move/from16 v13, p13

    .line 881
    move/from16 v14, p14

    .line 883
    move/from16 v15, p15

    .line 885
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material/r5;-><init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;III)V

    .line 888
    move-object/from16 v1, v16

    .line 890
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 892
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 895
    :cond_33
    return-void
.end method

.method private static final t(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/n;->c()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final u(Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3493
        key = -0x39c28d5
        startOffset = 0x2582
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p8

    .line 3
    move/from16 v1, p9

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eq v2, v3, :cond_0

    .line 11
    move v2, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 16
    invoke-interface {v0, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    const-string v2, "androidx.compose.material.FilterChip.<anonymous> (Chip.kt:208)"

    .line 30
    const v3, -0x39c28d5

    .line 33
    const/4 v5, -0x1

    .line 34
    invoke-static {v3, v1, v5, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 40
    move-result-object v1

    .line 41
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroidx/compose/ui/graphics/h2;

    .line 47
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 50
    move-result-wide v2

    .line 51
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 54
    move-result v2

    .line 55
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 62
    move-result-object v1

    .line 63
    new-instance v5, Landroidx/compose/material/s5;

    .line 65
    move-object v13, p0

    .line 66
    move-object v6, p1

    .line 67
    move/from16 v7, p2

    .line 69
    move-object/from16 v8, p3

    .line 71
    move-object/from16 v9, p4

    .line 73
    move-object/from16 v10, p5

    .line 75
    move-object/from16 v11, p6

    .line 77
    move/from16 v12, p7

    .line 79
    invoke-direct/range {v5 .. v13}, Landroidx/compose/material/s5;-><init>(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;)V

    .line 82
    const/16 p0, 0x36

    .line 84
    const p1, -0x2e1b5595

    .line 87
    invoke-static {p1, v4, v5, v0, p0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 90
    move-result-object p0

    .line 91
    sget p1, Landroidx/compose/runtime/h6;->i:I

    .line 93
    or-int/lit8 p1, p1, 0x30

    .line 95
    invoke-static {v1, p0, v0, p1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 98
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_3

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 107
    goto :goto_1

    .line 108
    :cond_2
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 111
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    return-object p0
.end method

.method private static final v(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x348d
        key = -0x2e1b5595
        startOffset = 0x25da
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p8

    .line 3
    move/from16 v1, p9

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eq v2, v3, :cond_0

    .line 11
    move v2, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 16
    invoke-interface {v0, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    const/4 v2, -0x1

    .line 29
    const-string v3, "androidx.compose.material.FilterChip.<anonymous>.<anonymous> (Chip.kt:209)"

    .line 31
    const v5, -0x2e1b5595

    .line 34
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 39
    const/4 v2, 0x6

    .line 40
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->c(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/rq;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroidx/compose/material/rq;->d()Landroidx/compose/ui/text/v4;

    .line 47
    move-result-object v1

    .line 48
    new-instance v5, Landroidx/compose/material/v5;

    .line 50
    move-object v6, p0

    .line 51
    move v7, p1

    .line 52
    move-object/from16 v8, p2

    .line 54
    move-object/from16 v9, p3

    .line 56
    move-object/from16 v10, p4

    .line 58
    move-object/from16 v11, p5

    .line 60
    move/from16 v12, p6

    .line 62
    move-object/from16 v13, p7

    .line 64
    invoke-direct/range {v5 .. v13}, Landroidx/compose/material/v5;-><init>(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;)V

    .line 67
    const/16 p0, 0x36

    .line 69
    const p1, -0x2a65066

    .line 72
    invoke-static {p1, v4, v5, v0, p0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 75
    move-result-object p0

    .line 76
    const/16 p1, 0x30

    .line 78
    invoke-static {v1, p0, v0, p1}, Landroidx/compose/material/hq;->l(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 84
    move-result p0

    .line 85
    if-eqz p0, :cond_3

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 94
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    return-object p0
.end method

.method private static final w(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/ki;ZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 22
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3483
        key = -0x2a65066
        startOffset = 0x2621
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    move/from16 v5, p6

    move-object/from16 v6, p8

    move/from16 v7, p9

    and-int/lit8 v8, v7, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eq v8, v9, :cond_0

    move v8, v10

    goto :goto_0

    :cond_0
    move v8, v11

    :goto_0
    and-int/lit8 v9, v7, 0x1

    invoke-interface {v6, v8, v9}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v8

    if-eqz v8, :cond_1b

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v8

    if-eqz v8, :cond_1

    const-string v8, "androidx.compose.material.FilterChip.<anonymous>.<anonymous>.<anonymous> (Chip.kt:210)"

    const v9, -0x2a65066

    const/4 v12, -0x1

    invoke-static {v9, v7, v12, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 1
    :cond_1
    sget-object v14, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    sget-object v7, Landroidx/compose/foundation/layout/z6;->Max:Landroidx/compose/foundation/layout/z6;

    invoke-static {v14, v7}, Landroidx/compose/foundation/layout/x6;->d(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/z6;)Landroidx/compose/ui/g0;

    move-result-object v7

    .line 2
    sget-object v8, Landroidx/compose/material/o5;->a:Landroidx/compose/material/o5;

    invoke-virtual {v8}, Landroidx/compose/material/o5;->d()F

    move-result v8

    const/4 v9, 0x0

    const/4 v12, 0x0

    invoke-static {v7, v9, v8, v10, v12}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v15

    if-nez v0, :cond_3

    if-eqz v1, :cond_2

    if-eqz v2, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    sget v7, Landroidx/compose/material/z5;->a:F

    :goto_1
    move/from16 v16, v7

    goto :goto_3

    :cond_3
    :goto_2
    int-to-float v7, v11

    goto :goto_1

    :goto_3
    if-nez v3, :cond_4

    .line 4
    sget v7, Landroidx/compose/material/z5;->a:F

    :goto_4
    move/from16 v18, v7

    goto :goto_5

    :cond_4
    int-to-float v7, v11

    goto :goto_4

    :goto_5
    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0xa

    const/16 v21, 0x0

    .line 5
    invoke-static/range {v15 .. v21}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v7

    .line 6
    sget-object v8, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    invoke-virtual {v8}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    move-result-object v9

    .line 7
    sget-object v10, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    invoke-virtual {v10}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    move-result-object v13

    const/16 v15, 0x36

    .line 8
    invoke-static {v9, v13, v6, v15}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    move-result-object v9

    .line 9
    invoke-static {v6, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v13

    move-object/from16 p9, v12

    .line 10
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v12

    .line 11
    invoke-static {v6, v7}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v7

    .line 12
    sget-object v15, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v11

    .line 13
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v17

    if-eqz v17, :cond_1a

    .line 14
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->A()V

    .line 15
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v17

    if-eqz v17, :cond_5

    .line 16
    invoke-interface {v6, v11}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_6

    .line 17
    :cond_5
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->v()V

    .line 18
    :goto_6
    invoke-static {v15, v6, v9, v6, v12}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v9

    .line 19
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v11

    if-nez v11, :cond_6

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_7

    .line 20
    :cond_6
    invoke-static {v13, v6, v13, v9}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 21
    :cond_7
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v9

    invoke-static {v6, v7, v9}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 22
    sget-object v13, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    const/4 v7, 0x6

    if-nez v0, :cond_9

    if-eqz v1, :cond_8

    if-eqz v2, :cond_8

    goto :goto_8

    :cond_8
    const v0, -0x5999c7f4

    .line 23
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v21, v8

    :goto_7
    move-object v0, v15

    goto/16 :goto_e

    :cond_9
    :goto_8
    const v9, -0x59b89e6b

    .line 24
    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 25
    sget v9, Landroidx/compose/material/z5;->b:F

    invoke-static {v14, v9}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    move-result-object v9

    invoke-static {v9, v6, v7}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 26
    invoke-virtual {v10}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    move-result-object v9

    const/4 v11, 0x0

    .line 27
    invoke-static {v9, v11}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    move-result-object v9

    .line 28
    invoke-static {v6, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v12

    .line 29
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v11

    .line 30
    invoke-static {v6, v14}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v7

    move-object/from16 v21, v8

    .line 31
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v8

    .line 32
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v17

    if-eqz v17, :cond_19

    .line 33
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->A()V

    .line 34
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v17

    if-eqz v17, :cond_a

    .line 35
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_9

    .line 36
    :cond_a
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->v()V

    .line 37
    :goto_9
    invoke-static {v15, v6, v9, v6, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v8

    .line 38
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v9

    if-nez v9, :cond_b

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_c

    .line 39
    :cond_b
    invoke-static {v12, v6, v12, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 40
    :cond_c
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v8

    invoke-static {v6, v7, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-eqz v0, :cond_d

    const v7, -0x7bd1b13f

    .line 41
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->N(I)V

    const/4 v11, 0x0

    .line 42
    invoke-interface {v4, v5, v1, v6, v11}, Landroidx/compose/material/ki;->b(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v7

    .line 43
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    move-result-object v8

    invoke-interface {v7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v9

    .line 44
    invoke-virtual {v8, v9}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    move-result-object v8

    .line 45
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    move-result-object v9

    invoke-interface {v7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/graphics/h2;

    invoke-virtual {v7}, Landroidx/compose/ui/graphics/h2;->M()J

    move-result-wide v11

    invoke-static {v11, v12}, Landroidx/compose/ui/graphics/h2;->A(J)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    .line 46
    invoke-virtual {v9, v7}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    move-result-object v7

    .line 47
    filled-new-array {v8, v7}, [Landroidx/compose/runtime/h6;

    move-result-object v7

    .line 48
    sget v8, Landroidx/compose/runtime/h6;->i:I

    .line 49
    invoke-static {v7, v0, v6, v8}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 50
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_a

    :cond_d
    const v7, -0x7bcaf273

    .line 51
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    :goto_a
    if-eqz v1, :cond_13

    if-eqz v2, :cond_13

    const v7, -0x7bc95148

    .line 52
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 53
    invoke-interface/range {p7 .. p7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/graphics/h2;

    invoke-virtual {v7}, Landroidx/compose/ui/graphics/h2;->M()J

    move-result-wide v7

    if-eqz v0, :cond_e

    const v0, -0x7bc6a4bd

    .line 54
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 55
    sget v0, Landroidx/compose/material/z5;->g:F

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/u9;->o(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    move-result-object v0

    .line 56
    invoke-interface/range {p7 .. p7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/graphics/h2;

    invoke-virtual {v7}, Landroidx/compose/ui/graphics/h2;->M()J

    move-result-wide v7

    .line 57
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    move-result-object v9

    .line 58
    invoke-static {v0, v7, v8, v9}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    move-result-object v0

    .line 59
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    move-result-object v7

    invoke-static {v0, v7}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    move-result-object v0

    const/4 v11, 0x0

    .line 60
    invoke-interface {v4, v5, v1, v6, v11}, Landroidx/compose/material/ki;->d(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v1

    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/graphics/h2;

    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    move-result-wide v7

    .line 61
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_b

    :cond_e
    const/4 v11, 0x0

    const v0, -0x7bbe0cf3

    .line 62
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    move-object v0, v14

    .line 63
    :goto_b
    invoke-virtual {v10}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    move-result-object v1

    .line 64
    invoke-static {v1, v11}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    move-result-object v1

    .line 65
    invoke-static {v6, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v4

    .line 66
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v5

    .line 67
    invoke-static {v6, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v0

    .line 68
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v9

    .line 69
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v11

    if-eqz v11, :cond_12

    .line 70
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->A()V

    .line 71
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v11

    if-eqz v11, :cond_f

    .line 72
    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_c

    .line 73
    :cond_f
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->v()V

    .line 74
    :goto_c
    invoke-static {v15, v6, v1, v6, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v1

    .line 75
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v5

    if-nez v5, :cond_10

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    .line 76
    :cond_10
    invoke-static {v4, v6, v4, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 77
    :cond_11
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v1

    invoke-static {v6, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 78
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    move-result-object v0

    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    move-result-object v0

    .line 80
    sget v1, Landroidx/compose/runtime/h6;->i:I

    .line 81
    invoke-static {v0, v2, v6, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 82
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->y()V

    .line 83
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_d

    .line 84
    :cond_12
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    throw p9

    :cond_13
    const v0, -0x7bb63d73

    .line 85
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 86
    :goto_d
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->y()V

    .line 87
    sget v0, Landroidx/compose/material/z5;->c:F

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v0, v6, v1}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 88
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto/16 :goto_7

    :goto_e
    const/high16 v15, 0x3f800000    # 1.0f

    const/16 v1, 0x36

    const/16 v16, 0x0

    const/16 v17, 0x2

    const/16 v18, 0x0

    .line 89
    invoke-static/range {v13 .. v18}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v2

    .line 90
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    move-result-object v4

    .line 91
    invoke-virtual {v10}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    move-result-object v5

    .line 92
    invoke-static {v4, v5, v6, v1}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    move-result-object v1

    const/4 v11, 0x0

    .line 93
    invoke-static {v6, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v4

    .line 94
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v5

    .line 95
    invoke-static {v6, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v2

    .line 96
    invoke-virtual {v0}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v7

    .line 97
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v8

    if-eqz v8, :cond_18

    .line 98
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->A()V

    .line 99
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v8

    if-eqz v8, :cond_14

    .line 100
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_f

    .line 101
    :cond_14
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->v()V

    .line 102
    :goto_f
    invoke-static {v0, v6, v1, v6, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v1

    .line 103
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v5

    if-nez v5, :cond_16

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    goto :goto_11

    :cond_15
    :goto_10
    const/4 v1, 0x6

    goto :goto_12

    .line 104
    :cond_16
    :goto_11
    invoke-static {v4, v6, v4, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    goto :goto_10

    .line 105
    :goto_12
    invoke-static {v0, v6, v2, v1}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, p4

    .line 106
    invoke-interface {v2, v13, v6, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->y()V

    if-eqz v3, :cond_17

    const v0, -0x5994a97a

    .line 108
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 109
    sget v0, Landroidx/compose/material/z5;->d:F

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    move-result-object v2

    invoke-static {v2, v6, v1}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    const/16 v19, 0x0

    .line 110
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v3, v6, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    move-result-object v0

    invoke-static {v0, v6, v1}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 112
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_13

    :cond_17
    const v0, -0x5991c234

    .line 113
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 114
    :goto_13
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->y()V

    .line 115
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    goto :goto_14

    .line 116
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    throw p9

    .line 117
    :cond_19
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    throw p9

    .line 118
    :cond_1a
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    throw p9

    .line 119
    :cond_1b
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 120
    :cond_1c
    :goto_14
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object v0
.end method

.method private static final x(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    or-int/lit8 v0, p12, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v14

    .line 7
    invoke-static/range {p13 .. p13}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v15

    .line 11
    move/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move/from16 v16, p14

    .line 37
    move-object/from16 v13, p15

    .line 39
    invoke-static/range {v1 .. v16}, Landroidx/compose/material/z5;->s(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 42
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object v0
.end method
