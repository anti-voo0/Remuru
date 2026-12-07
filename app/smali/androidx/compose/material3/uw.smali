.class public final Landroidx/compose/material3/uw;
.super Ljava/lang/Object;
.source "SegmentedButton.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,848:1\n1282#2,6:849\n1282#2,6:855\n1282#2,6:861\n1282#2,6:901\n1282#2,6:945\n1282#2,6:995\n1282#2,6:1001\n55#3:867\n55#3:911\n99#4,6:868\n106#4:910\n99#4,6:912\n106#4:954\n79#5,6:874\n86#5,3:889\n89#5,2:898\n93#5:909\n79#5,6:918\n86#5,3:933\n89#5,2:942\n93#5:953\n79#5,6:964\n86#5,3:979\n89#5,2:988\n93#5:993\n347#6,9:880\n356#6:900\n357#6,2:907\n347#6,9:924\n356#6:944\n357#6,2:951\n347#6,9:970\n356#6,3:990\n4206#7,6:892\n4206#7,6:936\n4206#7,6:982\n70#8:955\n68#8,8:956\n77#8:994\n113#9:1007\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n*L\n145#1:849,6\n225#1:855,6\n239#1:861,6\n342#1:901,6\n377#1:945,6\n461#1:995,6\n462#1:1001,6\n339#1:867\n374#1:911\n333#1:868,6\n333#1:910\n369#1:912,6\n369#1:954\n333#1:874,6\n333#1:889,3\n333#1:898,2\n333#1:909\n369#1:918,6\n369#1:933,3\n369#1:942,2\n369#1:953\n388#1:964,6\n388#1:979,3\n388#1:988,2\n388#1:993\n333#1:880,9\n333#1:900\n333#1:907,2\n369#1:924,9\n369#1:944\n369#1:951,2\n388#1:970,9\n388#1:990,3\n333#1:892,6\n369#1:936,6\n388#1:982,6\n388#1:955\n388#1:956,8\n388#1:994\n841#1:1007\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u001a\u009d\u0001\u0010\u0017\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u0014H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u0097\u0001\u0010\u001c\u001a\u00020\u0004*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u0014H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\u0093\u0001\u0010\u001e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u0014H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\u008d\u0001\u0010 \u001a\u00020\u0004*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u0014H\u0007\u00a2\u0006\u0004\u0008 \u0010!\u001aA\u0010&\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010#\u001a\u00020\"2\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008$H\u0007\u00a2\u0006\u0004\u0008&\u0010\'\u001aA\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010#\u001a\u00020\"2\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008$H\u0007\u00a2\u0006\u0004\u0008(\u0010\'\u001a=\u0010)\u001a\u00020\u00042\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u00142\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00040\u0013\u00a2\u0006\u0002\u0008\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0003\u00a2\u0006\u0004\u0008)\u0010*\u001a\u0019\u0010.\u001a\u0008\u0012\u0004\u0012\u00020-0,*\u00020+H\u0003\u00a2\u0006\u0004\u0008.\u0010/\u001a)\u00101\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\u0002\u001a\u00020\u00012\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020-0,H\u0002\u00a2\u0006\u0004\u00081\u00102\"\u0014\u00106\u001a\u0002038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00084\u00105\"\u0014\u00108\u001a\u00020\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00105\u00a8\u00069"
    }
    d2 = {
        "Landroidx/compose/material3/km;",
        "",
        "checked",
        "Lkotlin/Function1;",
        "",
        "onCheckedChange",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enabled",
        "Landroidx/compose/material3/ew;",
        "colors",
        "Landroidx/compose/foundation/l1;",
        "border",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "icon",
        "label",
        "n",
        "(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/material3/fy;",
        "selected",
        "onClick",
        "p",
        "(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "m",
        "(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "o",
        "(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/ui/unit/i;",
        "space",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "x",
        "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "k",
        "v",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/foundation/interaction/h;",
        "Landroidx/compose/runtime/d9;",
        "",
        "B",
        "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "interactionCount",
        "C",
        "(Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;",
        "",
        "a",
        "F",
        "CheckedZIndexFactor",
        "b",
        "IconSpacing",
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
        "SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,848:1\n1282#2,6:849\n1282#2,6:855\n1282#2,6:861\n1282#2,6:901\n1282#2,6:945\n1282#2,6:995\n1282#2,6:1001\n55#3:867\n55#3:911\n99#4,6:868\n106#4:910\n99#4,6:912\n106#4:954\n79#5,6:874\n86#5,3:889\n89#5,2:898\n93#5:909\n79#5,6:918\n86#5,3:933\n89#5,2:942\n93#5:953\n79#5,6:964\n86#5,3:979\n89#5,2:988\n93#5:993\n347#6,9:880\n356#6:900\n357#6,2:907\n347#6,9:924\n356#6:944\n357#6,2:951\n347#6,9:970\n356#6,3:990\n4206#7,6:892\n4206#7,6:936\n4206#7,6:982\n70#8:955\n68#8,8:956\n77#8:994\n113#9:1007\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n*L\n145#1:849,6\n225#1:855,6\n239#1:861,6\n342#1:901,6\n377#1:945,6\n461#1:995,6\n462#1:1001,6\n339#1:867\n374#1:911\n333#1:868,6\n333#1:910\n369#1:912,6\n369#1:954\n333#1:874,6\n333#1:889,3\n333#1:898,2\n333#1:909\n369#1:918,6\n369#1:933,3\n369#1:942,2\n369#1:953\n388#1:964,6\n388#1:979,3\n388#1:988,2\n388#1:993\n333#1:880,9\n333#1:900\n333#1:907,2\n369#1:924,9\n369#1:944\n369#1:951,2\n388#1:970,9\n388#1:990,3\n333#1:892,6\n369#1:936,6\n388#1:982,6\n388#1:955\n388#1:956,8\n388#1:994\n841#1:1007\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 5.0f

.field private static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/uw;->b:F

    .line 6
    return-void
.end method

.method public static final synthetic A()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/uw;->b:F

    .line 3
    return v0
.end method

.method private static final B(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 6
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/h;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Integer;",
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
    const-string v0, "androidx.compose.material3.interactionCountAsState (SegmentedButton.kt:459)"

    .line 9
    const v1, 0x10cd4d53

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    const/4 v3, 0x0

    .line 27
    if-ne v0, v2, :cond_1

    .line 29
    invoke-static {v3}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 36
    :cond_1
    check-cast v0, Landroidx/compose/runtime/c5;

    .line 38
    and-int/lit8 v2, p2, 0xe

    .line 40
    xor-int/lit8 v4, v2, 0x6

    .line 42
    const/4 v5, 0x4

    .line 43
    if-le v4, v5, :cond_2

    .line 45
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_3

    .line 51
    :cond_2
    and-int/lit8 p2, p2, 0x6

    .line 53
    if-ne p2, v5, :cond_4

    .line 55
    :cond_3
    const/4 v3, 0x1

    .line 56
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 59
    move-result-object p2

    .line 60
    if-nez v3, :cond_5

    .line 62
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 65
    move-result-object v1

    .line 66
    if-ne p2, v1, :cond_6

    .line 68
    :cond_5
    new-instance p2, Landroidx/compose/material3/uw$h;

    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-direct {p2, p0, v0, v1}, Landroidx/compose/material3/uw$h;-><init>(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/c5;Lkotlin/coroutines/Continuation;)V

    .line 74
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 77
    :cond_6
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 79
    invoke-static {p0, p2, p1, v2}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 85
    move-result p0

    .line 86
    if-eqz p0, :cond_7

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 91
    :cond_7
    return-object v0
.end method

.method private static final C(Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/qw;

    .line 3
    invoke-direct {v0, p2, p1}, Landroidx/compose/material3/qw;-><init>(Landroidx/compose/runtime/d9;Z)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final D(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p3, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 16
    move-result v2

    .line 17
    new-instance v4, Landroidx/compose/material3/rw;

    .line 19
    invoke-direct {v4, p0, p1, p3}, Landroidx/compose/material3/rw;-><init>(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/t2;)V

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v5, 0x4

    .line 25
    move-object v0, p2

    .line 26
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method private static final E(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/high16 p1, 0x40a00000    # 5.0f

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    add-float/2addr p0, p1

    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p3, p2, p1, p1, p0}, Landroidx/compose/ui/layout/t2$a;->O(Landroidx/compose/ui/layout/t2;IIF)V

    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/uw;->t(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/uw;->y(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/uw;->q(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/uw;->D(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/uw;->E(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/uw;->u(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/uw;->l(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/uw;->s(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/uw;->w(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/uw;->r(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final k(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "F",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/km;",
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
    const v0, 0x6df527be

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v2, p4, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p4, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p4

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p4

    .line 31
    :goto_1
    and-int/lit8 v3, p5, 0x2

    .line 33
    if-eqz v3, :cond_3

    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v4, p4, 0x30

    .line 40
    if-nez v4, :cond_5

    .line 42
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_4

    .line 48
    const/16 v4, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v4, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v4

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v4, p5, 0x4

    .line 56
    if-eqz v4, :cond_6

    .line 58
    or-int/lit16 v2, v2, 0x180

    .line 60
    goto :goto_5

    .line 61
    :cond_6
    and-int/lit16 v4, p4, 0x180

    .line 63
    if-nez v4, :cond_8

    .line 65
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_7

    .line 71
    const/16 v4, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_7
    const/16 v4, 0x80

    .line 76
    :goto_4
    or-int/2addr v2, v4

    .line 77
    :cond_8
    :goto_5
    and-int/lit16 v4, v2, 0x93

    .line 79
    const/4 v5, 0x1

    .line 80
    const/16 v6, 0x92

    .line 82
    const/4 v7, 0x0

    .line 83
    if-eq v4, v6, :cond_9

    .line 85
    move v4, v5

    .line 86
    goto :goto_6

    .line 87
    :cond_9
    move v4, v7

    .line 88
    :goto_6
    and-int/lit8 v6, v2, 0x1

    .line 90
    invoke-interface {p3, v4, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_13

    .line 96
    if-eqz v1, :cond_a

    .line 98
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 100
    :cond_a
    if-eqz v3, :cond_b

    .line 102
    sget-object p1, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 104
    invoke-virtual {p1}, Landroidx/compose/material3/jw;->l()F

    .line 107
    move-result p1

    .line 108
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_c

    .line 114
    const/4 v1, -0x1

    .line 115
    const-string v3, "androidx.compose.material3.MultiChoiceSegmentedButtonRow (SegmentedButton.kt:367)"

    .line 117
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 120
    :cond_c
    sget-object v0, Lc0/x1;->a:Lc0/x1;

    .line 122
    invoke-virtual {v0}, Lc0/x1;->a()F

    .line 125
    move-result v0

    .line 126
    const/4 v1, 0x0

    .line 127
    const/4 v3, 0x0

    .line 128
    invoke-static {p0, v1, v0, v5, v3}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 131
    move-result-object v0

    .line 132
    sget-object v1, Landroidx/compose/foundation/layout/z6;->Min:Landroidx/compose/foundation/layout/z6;

    .line 134
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/x6;->d(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/z6;)Landroidx/compose/ui/g0;

    .line 137
    move-result-object v0

    .line 138
    sget-object v1, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 140
    neg-float v4, p1

    .line 141
    invoke-virtual {v1, v4}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 144
    move-result-object v1

    .line 145
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 147
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 150
    move-result-object v4

    .line 151
    const/16 v5, 0x30

    .line 153
    invoke-static {v1, v4, p3, v5}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 156
    move-result-object v1

    .line 157
    invoke-static {p3, v7}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 160
    move-result v4

    .line 161
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 164
    move-result-object v5

    .line 165
    invoke-static {p3, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 168
    move-result-object v0

    .line 169
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 171
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 174
    move-result-object v7

    .line 175
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 178
    move-result-object v8

    .line 179
    if-eqz v8, :cond_12

    .line 181
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 184
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 187
    move-result v3

    .line 188
    if-eqz v3, :cond_d

    .line 190
    invoke-interface {p3, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 193
    goto :goto_7

    .line 194
    :cond_d
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 197
    :goto_7
    invoke-static {v6, p3, v1, p3, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 200
    move-result-object v1

    .line 201
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 204
    move-result v3

    .line 205
    if-nez v3, :cond_e

    .line 207
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 210
    move-result-object v3

    .line 211
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    move-result-object v5

    .line 215
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 218
    move-result v3

    .line 219
    if-nez v3, :cond_f

    .line 221
    :cond_e
    invoke-static {v4, p3, v4, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 224
    :cond_f
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 227
    move-result-object v1

    .line 228
    invoke-static {p3, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 231
    sget-object v0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 233
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 236
    move-result-object v1

    .line 237
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 239
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 242
    move-result-object v3

    .line 243
    if-ne v1, v3, :cond_10

    .line 245
    new-instance v1, Landroidx/compose/material3/lm;

    .line 247
    invoke-direct {v1, v0}, Landroidx/compose/material3/lm;-><init>(Landroidx/compose/foundation/layout/f9;)V

    .line 250
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 253
    :cond_10
    check-cast v1, Landroidx/compose/material3/lm;

    .line 255
    shr-int/lit8 v0, v2, 0x3

    .line 257
    and-int/lit8 v0, v0, 0x70

    .line 259
    or-int/lit8 v0, v0, 0x6

    .line 261
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 264
    move-result-object v0

    .line 265
    invoke-interface {p2, v1, p3, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->y()V

    .line 271
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_11

    .line 277
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 280
    :cond_11
    :goto_8
    move-object v2, p0

    .line 281
    move v3, p1

    .line 282
    goto :goto_9

    .line 283
    :cond_12
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 286
    throw v3

    .line 287
    :cond_13
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 290
    goto :goto_8

    .line 291
    :goto_9
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 294
    move-result-object p0

    .line 295
    if-eqz p0, :cond_14

    .line 297
    new-instance v1, Landroidx/compose/material3/nw;

    .line 299
    move-object v4, p2

    .line 300
    move v5, p4

    .line 301
    move v6, p5

    .line 302
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material3/nw;-><init>(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;II)V

    .line 305
    check-cast p0, Landroidx/compose/runtime/m6;

    .line 307
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 310
    :cond_14
    return-void
.end method

.method private static final l(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/uw;->k(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 27
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "kept for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p1

    .line 3
    move/from16 v0, p12

    .line 5
    move/from16 v2, p14

    .line 7
    const v3, 0x7b2279c1

    .line 10
    move-object/from16 v4, p11

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v12

    .line 16
    const/high16 v4, -0x80000000

    .line 18
    and-int/2addr v4, v2

    .line 19
    if-eqz v4, :cond_0

    .line 21
    or-int/lit8 v4, v0, 0x6

    .line 23
    move v7, v4

    .line 24
    move-object/from16 v4, p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    and-int/lit8 v4, v0, 0x6

    .line 29
    if-nez v4, :cond_2

    .line 31
    move-object/from16 v4, p0

    .line 33
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 39
    const/4 v7, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v7, 0x2

    .line 42
    :goto_0
    or-int/2addr v7, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object/from16 v4, p0

    .line 46
    move v7, v0

    .line 47
    :goto_1
    and-int/lit8 v8, v2, 0x1

    .line 49
    if-eqz v8, :cond_3

    .line 51
    or-int/lit8 v7, v7, 0x30

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    and-int/lit8 v8, v0, 0x30

    .line 56
    if-nez v8, :cond_5

    .line 58
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_4

    .line 64
    const/16 v8, 0x20

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v8, 0x10

    .line 69
    :goto_2
    or-int/2addr v7, v8

    .line 70
    :cond_5
    :goto_3
    and-int/lit8 v8, v2, 0x2

    .line 72
    if-eqz v8, :cond_7

    .line 74
    or-int/lit16 v7, v7, 0x180

    .line 76
    :cond_6
    move-object/from16 v8, p2

    .line 78
    goto :goto_5

    .line 79
    :cond_7
    and-int/lit16 v8, v0, 0x180

    .line 81
    if-nez v8, :cond_6

    .line 83
    move-object/from16 v8, p2

    .line 85
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_8

    .line 91
    const/16 v9, 0x100

    .line 93
    goto :goto_4

    .line 94
    :cond_8
    const/16 v9, 0x80

    .line 96
    :goto_4
    or-int/2addr v7, v9

    .line 97
    :goto_5
    and-int/lit8 v9, v2, 0x4

    .line 99
    if-eqz v9, :cond_a

    .line 101
    or-int/lit16 v7, v7, 0xc00

    .line 103
    :cond_9
    move-object/from16 v9, p3

    .line 105
    goto :goto_7

    .line 106
    :cond_a
    and-int/lit16 v9, v0, 0xc00

    .line 108
    if-nez v9, :cond_9

    .line 110
    move-object/from16 v9, p3

    .line 112
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 115
    move-result v10

    .line 116
    if-eqz v10, :cond_b

    .line 118
    const/16 v10, 0x800

    .line 120
    goto :goto_6

    .line 121
    :cond_b
    const/16 v10, 0x400

    .line 123
    :goto_6
    or-int/2addr v7, v10

    .line 124
    :goto_7
    and-int/lit8 v10, v2, 0x8

    .line 126
    if-eqz v10, :cond_d

    .line 128
    or-int/lit16 v7, v7, 0x6000

    .line 130
    :cond_c
    move-object/from16 v11, p4

    .line 132
    goto :goto_9

    .line 133
    :cond_d
    and-int/lit16 v11, v0, 0x6000

    .line 135
    if-nez v11, :cond_c

    .line 137
    move-object/from16 v11, p4

    .line 139
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 142
    move-result v13

    .line 143
    if-eqz v13, :cond_e

    .line 145
    const/16 v13, 0x4000

    .line 147
    goto :goto_8

    .line 148
    :cond_e
    const/16 v13, 0x2000

    .line 150
    :goto_8
    or-int/2addr v7, v13

    .line 151
    :goto_9
    and-int/lit8 v13, v2, 0x10

    .line 153
    const/high16 v14, 0x30000

    .line 155
    if-eqz v13, :cond_10

    .line 157
    or-int/2addr v7, v14

    .line 158
    :cond_f
    move/from16 v14, p5

    .line 160
    goto :goto_b

    .line 161
    :cond_10
    and-int/2addr v14, v0

    .line 162
    if-nez v14, :cond_f

    .line 164
    move/from16 v14, p5

    .line 166
    invoke-interface {v12, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 169
    move-result v15

    .line 170
    if-eqz v15, :cond_11

    .line 172
    const/high16 v15, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_11
    const/high16 v15, 0x10000

    .line 177
    :goto_a
    or-int/2addr v7, v15

    .line 178
    :goto_b
    const/high16 v15, 0x180000

    .line 180
    and-int/2addr v15, v0

    .line 181
    if-nez v15, :cond_14

    .line 183
    and-int/lit8 v15, v2, 0x20

    .line 185
    if-nez v15, :cond_12

    .line 187
    move-object/from16 v15, p6

    .line 189
    invoke-interface {v12, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 192
    move-result v16

    .line 193
    if-eqz v16, :cond_13

    .line 195
    const/high16 v16, 0x100000

    .line 197
    goto :goto_c

    .line 198
    :cond_12
    move-object/from16 v15, p6

    .line 200
    :cond_13
    const/high16 v16, 0x80000

    .line 202
    :goto_c
    or-int v7, v7, v16

    .line 204
    goto :goto_d

    .line 205
    :cond_14
    move-object/from16 v15, p6

    .line 207
    :goto_d
    const/high16 v16, 0xc00000

    .line 209
    and-int v16, v0, v16

    .line 211
    if-nez v16, :cond_16

    .line 213
    and-int/lit8 v16, v2, 0x40

    .line 215
    move-object/from16 v5, p7

    .line 217
    if-nez v16, :cond_15

    .line 219
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int v7, v7, v16

    .line 232
    goto :goto_f

    .line 233
    :cond_16
    move-object/from16 v5, p7

    .line 235
    :goto_f
    and-int/lit16 v3, v2, 0x80

    .line 237
    const/high16 v17, 0x6000000

    .line 239
    if-eqz v3, :cond_17

    .line 241
    or-int v7, v7, v17

    .line 243
    move-object/from16 v6, p8

    .line 245
    goto :goto_11

    .line 246
    :cond_17
    and-int v18, v0, v17

    .line 248
    move-object/from16 v6, p8

    .line 250
    if-nez v18, :cond_19

    .line 252
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 255
    move-result v19

    .line 256
    if-eqz v19, :cond_18

    .line 258
    const/high16 v19, 0x4000000

    .line 260
    goto :goto_10

    .line 261
    :cond_18
    const/high16 v19, 0x2000000

    .line 263
    :goto_10
    or-int v7, v7, v19

    .line 265
    :cond_19
    :goto_11
    and-int/lit16 v0, v2, 0x100

    .line 267
    const/high16 v19, 0x30000000

    .line 269
    if-eqz v0, :cond_1b

    .line 271
    or-int v7, v7, v19

    .line 273
    :cond_1a
    move/from16 v19, v0

    .line 275
    move-object/from16 v0, p9

    .line 277
    goto :goto_13

    .line 278
    :cond_1b
    and-int v19, p12, v19

    .line 280
    if-nez v19, :cond_1a

    .line 282
    move/from16 v19, v0

    .line 284
    move-object/from16 v0, p9

    .line 286
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 289
    move-result v20

    .line 290
    if-eqz v20, :cond_1c

    .line 292
    const/high16 v20, 0x20000000

    .line 294
    goto :goto_12

    .line 295
    :cond_1c
    const/high16 v20, 0x10000000

    .line 297
    :goto_12
    or-int v7, v7, v20

    .line 299
    :goto_13
    and-int/lit16 v0, v2, 0x200

    .line 301
    if-eqz v0, :cond_1d

    .line 303
    or-int/lit8 v0, p13, 0x6

    .line 305
    goto :goto_15

    .line 306
    :cond_1d
    and-int/lit8 v0, p13, 0x6

    .line 308
    if-nez v0, :cond_1f

    .line 310
    move-object/from16 v0, p10

    .line 312
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 315
    move-result v20

    .line 316
    if-eqz v20, :cond_1e

    .line 318
    const/16 v20, 0x4

    .line 320
    goto :goto_14

    .line 321
    :cond_1e
    const/16 v20, 0x2

    .line 323
    :goto_14
    or-int v20, p13, v20

    .line 325
    move/from16 v0, v20

    .line 327
    goto :goto_15

    .line 328
    :cond_1f
    move-object/from16 v0, p10

    .line 330
    move/from16 v0, p13

    .line 332
    :goto_15
    const v20, 0x12492493

    .line 335
    and-int v2, v7, v20

    .line 337
    move/from16 v20, v3

    .line 339
    const v3, 0x12492492

    .line 342
    const/4 v4, 0x1

    .line 343
    if-ne v2, v3, :cond_21

    .line 345
    and-int/lit8 v2, v0, 0x3

    .line 347
    const/4 v3, 0x2

    .line 348
    if-eq v2, v3, :cond_20

    .line 350
    goto :goto_16

    .line 351
    :cond_20
    const/4 v2, 0x0

    .line 352
    goto :goto_17

    .line 353
    :cond_21
    :goto_16
    move v2, v4

    .line 354
    :goto_17
    and-int/lit8 v3, v7, 0x1

    .line 356
    invoke-interface {v12, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_2e

    .line 362
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u0()V

    .line 365
    and-int/lit8 v2, p12, 0x1

    .line 367
    const v3, -0x1c00001

    .line 370
    const v18, -0x380001

    .line 373
    if-eqz v2, :cond_25

    .line 375
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->H()Z

    .line 378
    move-result v2

    .line 379
    if-eqz v2, :cond_22

    .line 381
    goto :goto_19

    .line 382
    :cond_22
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 385
    and-int/lit8 v2, p14, 0x20

    .line 387
    if-eqz v2, :cond_23

    .line 389
    and-int v7, v7, v18

    .line 391
    :cond_23
    and-int/lit8 v2, p14, 0x40

    .line 393
    if-eqz v2, :cond_24

    .line 395
    and-int/2addr v7, v3

    .line 396
    :cond_24
    move-object/from16 v10, p9

    .line 398
    move-object v9, v6

    .line 399
    move v2, v7

    .line 400
    move-object v4, v11

    .line 401
    move-object v6, v15

    .line 402
    :goto_18
    move-object v7, v5

    .line 403
    move v5, v14

    .line 404
    goto/16 :goto_1d

    .line 406
    :cond_25
    :goto_19
    if-eqz v10, :cond_26

    .line 408
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 410
    goto :goto_1a

    .line 411
    :cond_26
    move-object v2, v11

    .line 412
    :goto_1a
    if-eqz v13, :cond_27

    .line 414
    move v14, v4

    .line 415
    :cond_27
    and-int/lit8 v10, p14, 0x20

    .line 417
    if-eqz v10, :cond_28

    .line 419
    sget-object v10, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 421
    const/4 v11, 0x6

    .line 422
    invoke-virtual {v10, v12, v11}, Landroidx/compose/material3/jw;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ew;

    .line 425
    move-result-object v10

    .line 426
    and-int v7, v7, v18

    .line 428
    goto :goto_1b

    .line 429
    :cond_28
    move-object v10, v15

    .line 430
    :goto_1b
    and-int/lit8 v11, p14, 0x40

    .line 432
    if-eqz v11, :cond_29

    .line 434
    sget-object v21, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 436
    invoke-virtual {v10, v14, v1}, Landroidx/compose/material3/ew;->a(ZZ)J

    .line 439
    move-result-wide v22

    .line 440
    const/16 v26, 0x0

    .line 442
    const/16 v24, 0x0

    .line 444
    const/16 v25, 0x2

    .line 446
    invoke-static/range {v21 .. v26}, Landroidx/compose/material3/jw;->h(Landroidx/compose/material3/jw;JFILjava/lang/Object;)Landroidx/compose/foundation/l1;

    .line 449
    move-result-object v5

    .line 450
    and-int/2addr v3, v7

    .line 451
    move v7, v3

    .line 452
    :cond_29
    if-eqz v20, :cond_2a

    .line 454
    const/4 v3, 0x0

    .line 455
    goto :goto_1c

    .line 456
    :cond_2a
    move-object v3, v6

    .line 457
    :goto_1c
    if-eqz v19, :cond_2b

    .line 459
    new-instance v6, Landroidx/compose/material3/uw$f;

    .line 461
    invoke-direct {v6, v1}, Landroidx/compose/material3/uw$f;-><init>(Z)V

    .line 464
    const/16 v11, 0x36

    .line 466
    const v13, -0x6f49b9f8

    .line 469
    invoke-static {v13, v4, v6, v12, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 472
    move-result-object v4

    .line 473
    move-object v9, v3

    .line 474
    move-object v6, v10

    .line 475
    move-object v10, v4

    .line 476
    move-object v4, v2

    .line 477
    move v2, v7

    .line 478
    goto :goto_18

    .line 479
    :cond_2b
    move-object v4, v2

    .line 480
    move-object v9, v3

    .line 481
    move v2, v7

    .line 482
    move-object v6, v10

    .line 483
    move-object/from16 v10, p9

    .line 485
    goto :goto_18

    .line 486
    :goto_1d
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->i0()V

    .line 489
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 492
    move-result v3

    .line 493
    if-eqz v3, :cond_2c

    .line 495
    const-string v3, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:266)"

    .line 497
    const v11, 0x7b2279c1

    .line 500
    invoke-static {v11, v2, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 503
    :cond_2c
    sget-object v3, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 505
    invoke-virtual {v3}, Landroidx/compose/material3/jw;->m()Landroidx/compose/foundation/layout/g8;

    .line 508
    move-result-object v3

    .line 509
    and-int/lit8 v11, v2, 0xe

    .line 511
    or-int v11, v11, v17

    .line 513
    and-int/lit8 v13, v2, 0x70

    .line 515
    or-int/2addr v11, v13

    .line 516
    and-int/lit16 v13, v2, 0x380

    .line 518
    or-int/2addr v11, v13

    .line 519
    and-int/lit16 v13, v2, 0x1c00

    .line 521
    or-int/2addr v11, v13

    .line 522
    const v13, 0xe000

    .line 525
    and-int/2addr v13, v2

    .line 526
    or-int/2addr v11, v13

    .line 527
    const/high16 v13, 0x70000

    .line 529
    and-int/2addr v13, v2

    .line 530
    or-int/2addr v11, v13

    .line 531
    const/high16 v13, 0x380000

    .line 533
    and-int/2addr v13, v2

    .line 534
    or-int/2addr v11, v13

    .line 535
    const/high16 v13, 0x1c00000

    .line 537
    and-int/2addr v13, v2

    .line 538
    or-int/2addr v11, v13

    .line 539
    shl-int/lit8 v13, v2, 0x3

    .line 541
    const/high16 v14, 0x70000000

    .line 543
    and-int/2addr v13, v14

    .line 544
    or-int/2addr v13, v11

    .line 545
    shr-int/lit8 v2, v2, 0x1b

    .line 547
    and-int/lit8 v2, v2, 0xe

    .line 549
    shl-int/lit8 v0, v0, 0x3

    .line 551
    and-int/lit8 v0, v0, 0x70

    .line 553
    or-int v14, v2, v0

    .line 555
    const/4 v15, 0x0

    .line 556
    move-object/from16 v0, p0

    .line 558
    move-object/from16 v11, p10

    .line 560
    move-object v2, v8

    .line 561
    move-object v8, v3

    .line 562
    move-object/from16 v3, p3

    .line 564
    invoke-static/range {v0 .. v15}, Landroidx/compose/material3/uw;->n(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 567
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_2d

    .line 573
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 576
    :cond_2d
    move-object v8, v7

    .line 577
    move-object v7, v6

    .line 578
    move v6, v5

    .line 579
    move-object v5, v4

    .line 580
    goto :goto_1e

    .line 581
    :cond_2e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 584
    move-object/from16 v10, p9

    .line 586
    move-object v8, v5

    .line 587
    move-object v9, v6

    .line 588
    move-object v5, v11

    .line 589
    move v6, v14

    .line 590
    move-object v7, v15

    .line 591
    :goto_1e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 594
    move-result-object v15

    .line 595
    if-eqz v15, :cond_2f

    .line 597
    new-instance v0, Landroidx/compose/material3/sw;

    .line 599
    move-object/from16 v1, p0

    .line 601
    move/from16 v2, p1

    .line 603
    move-object/from16 v3, p2

    .line 605
    move-object/from16 v4, p3

    .line 607
    move-object/from16 v11, p10

    .line 609
    move/from16 v12, p12

    .line 611
    move/from16 v13, p13

    .line 613
    move/from16 v14, p14

    .line 615
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/sw;-><init>(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;III)V

    .line 618
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 620
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 623
    :cond_2f
    return-void
.end method

.method public static final n(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 29
    .param p0    # Landroidx/compose/material3/km;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/ew;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/km;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/ew;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/interaction/j;",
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
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move-object/from16 v1, p11

    .line 5
    move/from16 v2, p13

    .line 7
    move/from16 v3, p15

    .line 9
    const v4, 0x2998b09a

    .line 12
    move-object/from16 v5, p12

    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v14

    .line 18
    const/high16 v5, -0x80000000

    .line 20
    and-int/2addr v5, v3

    .line 21
    if-eqz v5, :cond_0

    .line 23
    or-int/lit8 v5, v2, 0x6

    .line 25
    move v8, v5

    .line 26
    move-object/from16 v5, p0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    and-int/lit8 v5, v2, 0x6

    .line 31
    if-nez v5, :cond_2

    .line 33
    move-object/from16 v5, p0

    .line 35
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 38
    move-result v8

    .line 39
    if-eqz v8, :cond_1

    .line 41
    const/4 v8, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v8, 0x2

    .line 44
    :goto_0
    or-int/2addr v8, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object/from16 v5, p0

    .line 48
    move v8, v2

    .line 49
    :goto_1
    and-int/lit8 v9, v3, 0x1

    .line 51
    if-eqz v9, :cond_3

    .line 53
    or-int/lit8 v8, v8, 0x30

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    and-int/lit8 v9, v2, 0x30

    .line 58
    if-nez v9, :cond_5

    .line 60
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_4

    .line 66
    const/16 v9, 0x20

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    const/16 v9, 0x10

    .line 71
    :goto_2
    or-int/2addr v8, v9

    .line 72
    :cond_5
    :goto_3
    and-int/lit8 v9, v3, 0x2

    .line 74
    if-eqz v9, :cond_7

    .line 76
    or-int/lit16 v8, v8, 0x180

    .line 78
    :cond_6
    move-object/from16 v9, p2

    .line 80
    goto :goto_5

    .line 81
    :cond_7
    and-int/lit16 v9, v2, 0x180

    .line 83
    if-nez v9, :cond_6

    .line 85
    move-object/from16 v9, p2

    .line 87
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 90
    move-result v12

    .line 91
    if-eqz v12, :cond_8

    .line 93
    const/16 v12, 0x100

    .line 95
    goto :goto_4

    .line 96
    :cond_8
    const/16 v12, 0x80

    .line 98
    :goto_4
    or-int/2addr v8, v12

    .line 99
    :goto_5
    and-int/lit8 v12, v3, 0x4

    .line 101
    if-eqz v12, :cond_a

    .line 103
    or-int/lit16 v8, v8, 0xc00

    .line 105
    :cond_9
    move-object/from16 v12, p3

    .line 107
    goto :goto_7

    .line 108
    :cond_a
    and-int/lit16 v12, v2, 0xc00

    .line 110
    if-nez v12, :cond_9

    .line 112
    move-object/from16 v12, p3

    .line 114
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 117
    move-result v13

    .line 118
    if-eqz v13, :cond_b

    .line 120
    const/16 v13, 0x800

    .line 122
    goto :goto_6

    .line 123
    :cond_b
    const/16 v13, 0x400

    .line 125
    :goto_6
    or-int/2addr v8, v13

    .line 126
    :goto_7
    and-int/lit8 v13, v3, 0x8

    .line 128
    if-eqz v13, :cond_d

    .line 130
    or-int/lit16 v8, v8, 0x6000

    .line 132
    :cond_c
    move-object/from16 v15, p4

    .line 134
    goto :goto_9

    .line 135
    :cond_d
    and-int/lit16 v15, v2, 0x6000

    .line 137
    if-nez v15, :cond_c

    .line 139
    move-object/from16 v15, p4

    .line 141
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_e

    .line 147
    const/16 v16, 0x4000

    .line 149
    goto :goto_8

    .line 150
    :cond_e
    const/16 v16, 0x2000

    .line 152
    :goto_8
    or-int v8, v8, v16

    .line 154
    :goto_9
    and-int/lit8 v16, v3, 0x10

    .line 156
    const/high16 v17, 0x30000

    .line 158
    if-eqz v16, :cond_f

    .line 160
    or-int v8, v8, v17

    .line 162
    move/from16 v6, p5

    .line 164
    goto :goto_b

    .line 165
    :cond_f
    and-int v17, v2, v17

    .line 167
    move/from16 v6, p5

    .line 169
    if-nez v17, :cond_11

    .line 171
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 174
    move-result v17

    .line 175
    if-eqz v17, :cond_10

    .line 177
    const/high16 v17, 0x20000

    .line 179
    goto :goto_a

    .line 180
    :cond_10
    const/high16 v17, 0x10000

    .line 182
    :goto_a
    or-int v8, v8, v17

    .line 184
    :cond_11
    :goto_b
    const/high16 v17, 0x180000

    .line 186
    and-int v17, v2, v17

    .line 188
    if-nez v17, :cond_13

    .line 190
    and-int/lit8 v17, v3, 0x20

    .line 192
    move-object/from16 v7, p6

    .line 194
    if-nez v17, :cond_12

    .line 196
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 199
    move-result v18

    .line 200
    if-eqz v18, :cond_12

    .line 202
    const/high16 v18, 0x100000

    .line 204
    goto :goto_c

    .line 205
    :cond_12
    const/high16 v18, 0x80000

    .line 207
    :goto_c
    or-int v8, v8, v18

    .line 209
    goto :goto_d

    .line 210
    :cond_13
    move-object/from16 v7, p6

    .line 212
    :goto_d
    const/high16 v18, 0xc00000

    .line 214
    and-int v18, v2, v18

    .line 216
    if-nez v18, :cond_15

    .line 218
    and-int/lit8 v18, v3, 0x40

    .line 220
    move-object/from16 v10, p7

    .line 222
    if-nez v18, :cond_14

    .line 224
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 227
    move-result v19

    .line 228
    if-eqz v19, :cond_14

    .line 230
    const/high16 v19, 0x800000

    .line 232
    goto :goto_e

    .line 233
    :cond_14
    const/high16 v19, 0x400000

    .line 235
    :goto_e
    or-int v8, v8, v19

    .line 237
    goto :goto_f

    .line 238
    :cond_15
    move-object/from16 v10, p7

    .line 240
    :goto_f
    and-int/lit16 v11, v3, 0x80

    .line 242
    const/high16 v20, 0x6000000

    .line 244
    if-eqz v11, :cond_16

    .line 246
    or-int v8, v8, v20

    .line 248
    move-object/from16 v4, p8

    .line 250
    goto :goto_11

    .line 251
    :cond_16
    and-int v20, v2, v20

    .line 253
    move-object/from16 v4, p8

    .line 255
    if-nez v20, :cond_18

    .line 257
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 260
    move-result v21

    .line 261
    if-eqz v21, :cond_17

    .line 263
    const/high16 v21, 0x4000000

    .line 265
    goto :goto_10

    .line 266
    :cond_17
    const/high16 v21, 0x2000000

    .line 268
    :goto_10
    or-int v8, v8, v21

    .line 270
    :cond_18
    :goto_11
    and-int/lit16 v2, v3, 0x100

    .line 272
    const/high16 v21, 0x30000000

    .line 274
    if-eqz v2, :cond_1a

    .line 276
    or-int v8, v8, v21

    .line 278
    :cond_19
    move/from16 v21, v2

    .line 280
    move-object/from16 v2, p9

    .line 282
    goto :goto_13

    .line 283
    :cond_1a
    and-int v21, p13, v21

    .line 285
    if-nez v21, :cond_19

    .line 287
    move/from16 v21, v2

    .line 289
    move-object/from16 v2, p9

    .line 291
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 294
    move-result v22

    .line 295
    if-eqz v22, :cond_1b

    .line 297
    const/high16 v22, 0x20000000

    .line 299
    goto :goto_12

    .line 300
    :cond_1b
    const/high16 v22, 0x10000000

    .line 302
    :goto_12
    or-int v8, v8, v22

    .line 304
    :goto_13
    and-int/lit16 v2, v3, 0x200

    .line 306
    if-eqz v2, :cond_1c

    .line 308
    or-int/lit8 v17, p14, 0x6

    .line 310
    move/from16 v22, v2

    .line 312
    move-object/from16 v2, p10

    .line 314
    goto :goto_15

    .line 315
    :cond_1c
    and-int/lit8 v22, p14, 0x6

    .line 317
    if-nez v22, :cond_1e

    .line 319
    move/from16 v22, v2

    .line 321
    move-object/from16 v2, p10

    .line 323
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 326
    move-result v23

    .line 327
    if-eqz v23, :cond_1d

    .line 329
    const/16 v17, 0x4

    .line 331
    goto :goto_14

    .line 332
    :cond_1d
    const/16 v17, 0x2

    .line 334
    :goto_14
    or-int v17, p14, v17

    .line 336
    goto :goto_15

    .line 337
    :cond_1e
    move/from16 v22, v2

    .line 339
    move-object/from16 v2, p10

    .line 341
    move/from16 v17, p14

    .line 343
    :goto_15
    and-int/lit16 v2, v3, 0x400

    .line 345
    if-eqz v2, :cond_20

    .line 347
    or-int/lit8 v17, v17, 0x30

    .line 349
    :cond_1f
    :goto_16
    move/from16 v2, v17

    .line 351
    goto :goto_18

    .line 352
    :cond_20
    and-int/lit8 v2, p14, 0x30

    .line 354
    if-nez v2, :cond_1f

    .line 356
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_21

    .line 362
    const/16 v18, 0x20

    .line 364
    goto :goto_17

    .line 365
    :cond_21
    const/16 v18, 0x10

    .line 367
    :goto_17
    or-int v17, v17, v18

    .line 369
    goto :goto_16

    .line 370
    :goto_18
    const v17, 0x12492493

    .line 373
    and-int v3, v8, v17

    .line 375
    const v4, 0x12492492

    .line 378
    if-ne v3, v4, :cond_23

    .line 380
    and-int/lit8 v3, v2, 0x13

    .line 382
    const/16 v4, 0x12

    .line 384
    if-eq v3, v4, :cond_22

    .line 386
    goto :goto_19

    .line 387
    :cond_22
    const/4 v3, 0x0

    .line 388
    goto :goto_1a

    .line 389
    :cond_23
    :goto_19
    const/4 v3, 0x1

    .line 390
    :goto_1a
    and-int/lit8 v4, v8, 0x1

    .line 392
    invoke-interface {v14, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 395
    move-result v3

    .line 396
    if-eqz v3, :cond_33

    .line 398
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u0()V

    .line 401
    and-int/lit8 v3, p13, 0x1

    .line 403
    const/4 v4, 0x6

    .line 404
    const/16 v5, 0x36

    .line 406
    const v18, -0x1c00001

    .line 409
    const v19, -0x380001

    .line 412
    if-eqz v3, :cond_27

    .line 414
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->H()Z

    .line 417
    move-result v3

    .line 418
    if-eqz v3, :cond_24

    .line 420
    goto :goto_1b

    .line 421
    :cond_24
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 424
    and-int/lit8 v3, p15, 0x20

    .line 426
    if-eqz v3, :cond_25

    .line 428
    and-int v8, v8, v19

    .line 430
    :cond_25
    and-int/lit8 v3, p15, 0x40

    .line 432
    if-eqz v3, :cond_26

    .line 434
    and-int v8, v8, v18

    .line 436
    :cond_26
    move-object/from16 v18, p9

    .line 438
    move/from16 v16, v4

    .line 440
    move v3, v6

    .line 441
    move-object v4, v7

    .line 442
    move-object v11, v10

    .line 443
    move-object/from16 v6, p8

    .line 445
    move-object/from16 v7, p10

    .line 447
    goto/16 :goto_20

    .line 449
    :cond_27
    :goto_1b
    if-eqz v13, :cond_28

    .line 451
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 453
    goto :goto_1c

    .line 454
    :cond_28
    move-object v3, v15

    .line 455
    :goto_1c
    if-eqz v16, :cond_29

    .line 457
    const/4 v6, 0x1

    .line 458
    :cond_29
    and-int/lit8 v13, p15, 0x20

    .line 460
    if-eqz v13, :cond_2a

    .line 462
    sget-object v7, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 464
    invoke-virtual {v7, v14, v4}, Landroidx/compose/material3/jw;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ew;

    .line 467
    move-result-object v7

    .line 468
    and-int v8, v8, v19

    .line 470
    :cond_2a
    and-int/lit8 v13, p15, 0x40

    .line 472
    if-eqz v13, :cond_2b

    .line 474
    sget-object v23, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 476
    invoke-virtual {v7, v6, v0}, Landroidx/compose/material3/ew;->a(ZZ)J

    .line 479
    move-result-wide v24

    .line 480
    const/16 v28, 0x0

    .line 482
    const/16 v26, 0x0

    .line 484
    const/16 v27, 0x2

    .line 486
    invoke-static/range {v23 .. v28}, Landroidx/compose/material3/jw;->h(Landroidx/compose/material3/jw;JFILjava/lang/Object;)Landroidx/compose/foundation/l1;

    .line 489
    move-result-object v10

    .line 490
    and-int v8, v8, v18

    .line 492
    :cond_2b
    if-eqz v11, :cond_2c

    .line 494
    sget-object v11, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 496
    invoke-virtual {v11}, Landroidx/compose/material3/jw;->m()Landroidx/compose/foundation/layout/g8;

    .line 499
    move-result-object v11

    .line 500
    goto :goto_1d

    .line 501
    :cond_2c
    move-object/from16 v11, p8

    .line 503
    :goto_1d
    if-eqz v21, :cond_2d

    .line 505
    const/4 v13, 0x0

    .line 506
    goto :goto_1e

    .line 507
    :cond_2d
    move-object/from16 v13, p9

    .line 509
    :goto_1e
    if-eqz v22, :cond_2e

    .line 511
    new-instance v15, Landroidx/compose/material3/uw$b;

    .line 513
    invoke-direct {v15, v0}, Landroidx/compose/material3/uw$b;-><init>(Z)V

    .line 516
    move/from16 v16, v4

    .line 518
    const v4, 0x4671f4a1

    .line 521
    move-object/from16 p4, v3

    .line 523
    const/4 v3, 0x1

    .line 524
    invoke-static {v4, v3, v15, v14, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 527
    move-result-object v4

    .line 528
    move-object v3, v7

    .line 529
    move-object v7, v4

    .line 530
    move-object v4, v3

    .line 531
    move-object/from16 v15, p4

    .line 533
    move v3, v6

    .line 534
    move-object v6, v11

    .line 535
    move-object/from16 v18, v13

    .line 537
    :goto_1f
    move-object v11, v10

    .line 538
    goto :goto_20

    .line 539
    :cond_2e
    move-object/from16 p4, v3

    .line 541
    move/from16 v16, v4

    .line 543
    move-object/from16 v15, p4

    .line 545
    move v3, v6

    .line 546
    move-object v4, v7

    .line 547
    move-object v6, v11

    .line 548
    move-object/from16 v18, v13

    .line 550
    move-object/from16 v7, p10

    .line 552
    goto :goto_1f

    .line 553
    :goto_20
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->i0()V

    .line 556
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 559
    move-result v10

    .line 560
    if-eqz v10, :cond_2f

    .line 562
    const-string v10, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:142)"

    .line 564
    const v13, 0x2998b09a

    .line 567
    invoke-static {v13, v8, v2, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 570
    :cond_2f
    if-nez v18, :cond_31

    .line 572
    const v2, -0x6045b49f

    .line 575
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 578
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 581
    move-result-object v2

    .line 582
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 584
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 587
    move-result-object v10

    .line 588
    if-ne v2, v10, :cond_30

    .line 590
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 593
    move-result-object v2

    .line 594
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 597
    :cond_30
    check-cast v2, Landroidx/compose/foundation/interaction/j;

    .line 599
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 602
    goto :goto_21

    .line 603
    :cond_31
    const v2, 0x262f4a36

    .line 606
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 609
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 612
    move-object/from16 v2, v18

    .line 614
    :goto_21
    invoke-virtual {v4, v3, v0}, Landroidx/compose/material3/ew;->b(ZZ)J

    .line 617
    move-result-wide v19

    .line 618
    invoke-virtual {v4, v3, v0}, Landroidx/compose/material3/ew;->c(ZZ)J

    .line 621
    move-result-wide v21

    .line 622
    const/4 v10, 0x0

    .line 623
    invoke-static {v2, v14, v10}, Landroidx/compose/material3/uw;->B(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 626
    move-result-object v10

    .line 627
    const/high16 v13, 0x3f800000    # 1.0f

    .line 629
    const/16 v17, 0x0

    .line 631
    const/16 v23, 0x2

    .line 633
    const/16 v24, 0x0

    .line 635
    move-object/from16 p4, p0

    .line 637
    move/from16 p6, v13

    .line 639
    move-object/from16 p5, v15

    .line 641
    move/from16 p7, v17

    .line 643
    move/from16 p8, v23

    .line 645
    move-object/from16 p9, v24

    .line 647
    invoke-static/range {p4 .. p9}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 650
    move-result-object v13

    .line 651
    move-object/from16 v23, p5

    .line 653
    invoke-static {v13, v0, v10}, Landroidx/compose/material3/uw;->C(Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;

    .line 656
    move-result-object v10

    .line 657
    sget-object v13, Landroidx/compose/material3/t3;->a:Landroidx/compose/material3/t3;

    .line 659
    invoke-virtual {v13}, Landroidx/compose/material3/t3;->v()F

    .line 662
    move-result v15

    .line 663
    invoke-virtual {v13}, Landroidx/compose/material3/t3;->u()F

    .line 666
    move-result v13

    .line 667
    invoke-static {v10, v15, v13}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 670
    move-result-object v10

    .line 671
    new-instance v13, Landroidx/compose/material3/uw$c;

    .line 673
    invoke-direct {v13, v7, v1, v6}, Landroidx/compose/material3/uw$c;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;)V

    .line 676
    const v15, 0x66647744

    .line 679
    const/4 v0, 0x1

    .line 680
    invoke-static {v15, v0, v13, v14, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 683
    move-result-object v13

    .line 684
    shr-int/lit8 v0, v8, 0x3

    .line 686
    and-int/lit8 v0, v0, 0x7e

    .line 688
    shr-int/lit8 v5, v8, 0x6

    .line 690
    and-int/lit16 v5, v5, 0x1c00

    .line 692
    or-int/2addr v0, v5

    .line 693
    shl-int/lit8 v5, v8, 0x3

    .line 695
    const v15, 0xe000

    .line 698
    and-int/2addr v5, v15

    .line 699
    or-int/2addr v0, v5

    .line 700
    const/high16 v5, 0x70000000

    .line 702
    shl-int/lit8 v8, v8, 0x6

    .line 704
    and-int/2addr v5, v8

    .line 705
    or-int v15, v0, v5

    .line 707
    const/4 v9, 0x0

    .line 708
    move-object v12, v2

    .line 709
    move-object v2, v10

    .line 710
    const/4 v10, 0x0

    .line 711
    const/16 v16, 0x30

    .line 713
    const/16 v17, 0x180

    .line 715
    move-wide/from16 v0, v19

    .line 717
    move-object/from16 v20, v6

    .line 719
    move-wide v5, v0

    .line 720
    move-wide/from16 v0, v21

    .line 722
    move-object/from16 v21, v7

    .line 724
    move-wide v7, v0

    .line 725
    move/from16 v0, p1

    .line 727
    move-object/from16 v1, p2

    .line 729
    move-object/from16 v19, v4

    .line 731
    move-object/from16 v4, p3

    .line 733
    invoke-static/range {v0 .. v17}, Landroidx/compose/material3/t10;->e(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 736
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 739
    move-result v0

    .line 740
    if-eqz v0, :cond_32

    .line 742
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 745
    :cond_32
    move v6, v3

    .line 746
    move-object v8, v11

    .line 747
    move-object/from16 v10, v18

    .line 749
    move-object/from16 v7, v19

    .line 751
    move-object/from16 v9, v20

    .line 753
    move-object/from16 v11, v21

    .line 755
    move-object/from16 v5, v23

    .line 757
    goto :goto_22

    .line 758
    :cond_33
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 761
    move-object/from16 v9, p8

    .line 763
    move-object/from16 v11, p10

    .line 765
    move-object v8, v10

    .line 766
    move-object v5, v15

    .line 767
    move-object/from16 v10, p9

    .line 769
    :goto_22
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 772
    move-result-object v16

    .line 773
    if-eqz v16, :cond_34

    .line 775
    new-instance v0, Landroidx/compose/material3/lw;

    .line 777
    move-object/from16 v1, p0

    .line 779
    move/from16 v2, p1

    .line 781
    move-object/from16 v3, p2

    .line 783
    move-object/from16 v4, p3

    .line 785
    move-object/from16 v12, p11

    .line 787
    move/from16 v13, p13

    .line 789
    move/from16 v14, p14

    .line 791
    move/from16 v15, p15

    .line 793
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/lw;-><init>(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;III)V

    .line 796
    move-object/from16 v1, v16

    .line 798
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 800
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 803
    :cond_34
    return-void
.end method

.method public static final synthetic o(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 27
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "kept for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p1

    .line 3
    move/from16 v0, p12

    .line 5
    move/from16 v2, p14

    .line 7
    const v3, 0x66bee5cd

    .line 10
    move-object/from16 v4, p11

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v12

    .line 16
    const/high16 v4, -0x80000000

    .line 18
    and-int/2addr v4, v2

    .line 19
    if-eqz v4, :cond_0

    .line 21
    or-int/lit8 v4, v0, 0x6

    .line 23
    move v7, v4

    .line 24
    move-object/from16 v4, p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    and-int/lit8 v4, v0, 0x6

    .line 29
    if-nez v4, :cond_2

    .line 31
    move-object/from16 v4, p0

    .line 33
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 39
    const/4 v7, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v7, 0x2

    .line 42
    :goto_0
    or-int/2addr v7, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object/from16 v4, p0

    .line 46
    move v7, v0

    .line 47
    :goto_1
    and-int/lit8 v8, v2, 0x1

    .line 49
    if-eqz v8, :cond_3

    .line 51
    or-int/lit8 v7, v7, 0x30

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    and-int/lit8 v8, v0, 0x30

    .line 56
    if-nez v8, :cond_5

    .line 58
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_4

    .line 64
    const/16 v8, 0x20

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v8, 0x10

    .line 69
    :goto_2
    or-int/2addr v7, v8

    .line 70
    :cond_5
    :goto_3
    and-int/lit8 v8, v2, 0x2

    .line 72
    if-eqz v8, :cond_7

    .line 74
    or-int/lit16 v7, v7, 0x180

    .line 76
    :cond_6
    move-object/from16 v8, p2

    .line 78
    goto :goto_5

    .line 79
    :cond_7
    and-int/lit16 v8, v0, 0x180

    .line 81
    if-nez v8, :cond_6

    .line 83
    move-object/from16 v8, p2

    .line 85
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_8

    .line 91
    const/16 v9, 0x100

    .line 93
    goto :goto_4

    .line 94
    :cond_8
    const/16 v9, 0x80

    .line 96
    :goto_4
    or-int/2addr v7, v9

    .line 97
    :goto_5
    and-int/lit8 v9, v2, 0x4

    .line 99
    if-eqz v9, :cond_a

    .line 101
    or-int/lit16 v7, v7, 0xc00

    .line 103
    :cond_9
    move-object/from16 v9, p3

    .line 105
    goto :goto_7

    .line 106
    :cond_a
    and-int/lit16 v9, v0, 0xc00

    .line 108
    if-nez v9, :cond_9

    .line 110
    move-object/from16 v9, p3

    .line 112
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 115
    move-result v10

    .line 116
    if-eqz v10, :cond_b

    .line 118
    const/16 v10, 0x800

    .line 120
    goto :goto_6

    .line 121
    :cond_b
    const/16 v10, 0x400

    .line 123
    :goto_6
    or-int/2addr v7, v10

    .line 124
    :goto_7
    and-int/lit8 v10, v2, 0x8

    .line 126
    if-eqz v10, :cond_d

    .line 128
    or-int/lit16 v7, v7, 0x6000

    .line 130
    :cond_c
    move-object/from16 v11, p4

    .line 132
    goto :goto_9

    .line 133
    :cond_d
    and-int/lit16 v11, v0, 0x6000

    .line 135
    if-nez v11, :cond_c

    .line 137
    move-object/from16 v11, p4

    .line 139
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 142
    move-result v13

    .line 143
    if-eqz v13, :cond_e

    .line 145
    const/16 v13, 0x4000

    .line 147
    goto :goto_8

    .line 148
    :cond_e
    const/16 v13, 0x2000

    .line 150
    :goto_8
    or-int/2addr v7, v13

    .line 151
    :goto_9
    and-int/lit8 v13, v2, 0x10

    .line 153
    const/high16 v14, 0x30000

    .line 155
    if-eqz v13, :cond_10

    .line 157
    or-int/2addr v7, v14

    .line 158
    :cond_f
    move/from16 v14, p5

    .line 160
    goto :goto_b

    .line 161
    :cond_10
    and-int/2addr v14, v0

    .line 162
    if-nez v14, :cond_f

    .line 164
    move/from16 v14, p5

    .line 166
    invoke-interface {v12, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 169
    move-result v15

    .line 170
    if-eqz v15, :cond_11

    .line 172
    const/high16 v15, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_11
    const/high16 v15, 0x10000

    .line 177
    :goto_a
    or-int/2addr v7, v15

    .line 178
    :goto_b
    const/high16 v15, 0x180000

    .line 180
    and-int/2addr v15, v0

    .line 181
    if-nez v15, :cond_14

    .line 183
    and-int/lit8 v15, v2, 0x20

    .line 185
    if-nez v15, :cond_12

    .line 187
    move-object/from16 v15, p6

    .line 189
    invoke-interface {v12, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 192
    move-result v16

    .line 193
    if-eqz v16, :cond_13

    .line 195
    const/high16 v16, 0x100000

    .line 197
    goto :goto_c

    .line 198
    :cond_12
    move-object/from16 v15, p6

    .line 200
    :cond_13
    const/high16 v16, 0x80000

    .line 202
    :goto_c
    or-int v7, v7, v16

    .line 204
    goto :goto_d

    .line 205
    :cond_14
    move-object/from16 v15, p6

    .line 207
    :goto_d
    const/high16 v16, 0xc00000

    .line 209
    and-int v16, v0, v16

    .line 211
    if-nez v16, :cond_16

    .line 213
    and-int/lit8 v16, v2, 0x40

    .line 215
    move-object/from16 v5, p7

    .line 217
    if-nez v16, :cond_15

    .line 219
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int v7, v7, v16

    .line 232
    goto :goto_f

    .line 233
    :cond_16
    move-object/from16 v5, p7

    .line 235
    :goto_f
    and-int/lit16 v3, v2, 0x80

    .line 237
    const/high16 v17, 0x6000000

    .line 239
    if-eqz v3, :cond_17

    .line 241
    or-int v7, v7, v17

    .line 243
    move-object/from16 v6, p8

    .line 245
    goto :goto_11

    .line 246
    :cond_17
    and-int v18, v0, v17

    .line 248
    move-object/from16 v6, p8

    .line 250
    if-nez v18, :cond_19

    .line 252
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 255
    move-result v19

    .line 256
    if-eqz v19, :cond_18

    .line 258
    const/high16 v19, 0x4000000

    .line 260
    goto :goto_10

    .line 261
    :cond_18
    const/high16 v19, 0x2000000

    .line 263
    :goto_10
    or-int v7, v7, v19

    .line 265
    :cond_19
    :goto_11
    and-int/lit16 v0, v2, 0x100

    .line 267
    const/high16 v19, 0x30000000

    .line 269
    if-eqz v0, :cond_1b

    .line 271
    or-int v7, v7, v19

    .line 273
    :cond_1a
    move/from16 v19, v0

    .line 275
    move-object/from16 v0, p9

    .line 277
    goto :goto_13

    .line 278
    :cond_1b
    and-int v19, p12, v19

    .line 280
    if-nez v19, :cond_1a

    .line 282
    move/from16 v19, v0

    .line 284
    move-object/from16 v0, p9

    .line 286
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 289
    move-result v20

    .line 290
    if-eqz v20, :cond_1c

    .line 292
    const/high16 v20, 0x20000000

    .line 294
    goto :goto_12

    .line 295
    :cond_1c
    const/high16 v20, 0x10000000

    .line 297
    :goto_12
    or-int v7, v7, v20

    .line 299
    :goto_13
    and-int/lit16 v0, v2, 0x200

    .line 301
    if-eqz v0, :cond_1d

    .line 303
    or-int/lit8 v0, p13, 0x6

    .line 305
    goto :goto_15

    .line 306
    :cond_1d
    and-int/lit8 v0, p13, 0x6

    .line 308
    if-nez v0, :cond_1f

    .line 310
    move-object/from16 v0, p10

    .line 312
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 315
    move-result v20

    .line 316
    if-eqz v20, :cond_1e

    .line 318
    const/16 v20, 0x4

    .line 320
    goto :goto_14

    .line 321
    :cond_1e
    const/16 v20, 0x2

    .line 323
    :goto_14
    or-int v20, p13, v20

    .line 325
    move/from16 v0, v20

    .line 327
    goto :goto_15

    .line 328
    :cond_1f
    move-object/from16 v0, p10

    .line 330
    move/from16 v0, p13

    .line 332
    :goto_15
    const v20, 0x12492493

    .line 335
    and-int v2, v7, v20

    .line 337
    move/from16 v20, v3

    .line 339
    const v3, 0x12492492

    .line 342
    const/4 v4, 0x1

    .line 343
    if-ne v2, v3, :cond_21

    .line 345
    and-int/lit8 v2, v0, 0x3

    .line 347
    const/4 v3, 0x2

    .line 348
    if-eq v2, v3, :cond_20

    .line 350
    goto :goto_16

    .line 351
    :cond_20
    const/4 v2, 0x0

    .line 352
    goto :goto_17

    .line 353
    :cond_21
    :goto_16
    move v2, v4

    .line 354
    :goto_17
    and-int/lit8 v3, v7, 0x1

    .line 356
    invoke-interface {v12, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_2e

    .line 362
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u0()V

    .line 365
    and-int/lit8 v2, p12, 0x1

    .line 367
    const v3, -0x1c00001

    .line 370
    const v18, -0x380001

    .line 373
    if-eqz v2, :cond_25

    .line 375
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->H()Z

    .line 378
    move-result v2

    .line 379
    if-eqz v2, :cond_22

    .line 381
    goto :goto_19

    .line 382
    :cond_22
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 385
    and-int/lit8 v2, p14, 0x20

    .line 387
    if-eqz v2, :cond_23

    .line 389
    and-int v7, v7, v18

    .line 391
    :cond_23
    and-int/lit8 v2, p14, 0x40

    .line 393
    if-eqz v2, :cond_24

    .line 395
    and-int/2addr v7, v3

    .line 396
    :cond_24
    move-object/from16 v10, p9

    .line 398
    move-object v9, v6

    .line 399
    move v2, v7

    .line 400
    move-object v4, v11

    .line 401
    move-object v6, v15

    .line 402
    :goto_18
    move-object v7, v5

    .line 403
    move v5, v14

    .line 404
    goto/16 :goto_1d

    .line 406
    :cond_25
    :goto_19
    if-eqz v10, :cond_26

    .line 408
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 410
    goto :goto_1a

    .line 411
    :cond_26
    move-object v2, v11

    .line 412
    :goto_1a
    if-eqz v13, :cond_27

    .line 414
    move v14, v4

    .line 415
    :cond_27
    and-int/lit8 v10, p14, 0x20

    .line 417
    if-eqz v10, :cond_28

    .line 419
    sget-object v10, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 421
    const/4 v11, 0x6

    .line 422
    invoke-virtual {v10, v12, v11}, Landroidx/compose/material3/jw;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ew;

    .line 425
    move-result-object v10

    .line 426
    and-int v7, v7, v18

    .line 428
    goto :goto_1b

    .line 429
    :cond_28
    move-object v10, v15

    .line 430
    :goto_1b
    and-int/lit8 v11, p14, 0x40

    .line 432
    if-eqz v11, :cond_29

    .line 434
    sget-object v21, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 436
    invoke-virtual {v10, v14, v1}, Landroidx/compose/material3/ew;->a(ZZ)J

    .line 439
    move-result-wide v22

    .line 440
    const/16 v26, 0x0

    .line 442
    const/16 v24, 0x0

    .line 444
    const/16 v25, 0x2

    .line 446
    invoke-static/range {v21 .. v26}, Landroidx/compose/material3/jw;->h(Landroidx/compose/material3/jw;JFILjava/lang/Object;)Landroidx/compose/foundation/l1;

    .line 449
    move-result-object v5

    .line 450
    and-int/2addr v3, v7

    .line 451
    move v7, v3

    .line 452
    :cond_29
    if-eqz v20, :cond_2a

    .line 454
    const/4 v3, 0x0

    .line 455
    goto :goto_1c

    .line 456
    :cond_2a
    move-object v3, v6

    .line 457
    :goto_1c
    if-eqz v19, :cond_2b

    .line 459
    new-instance v6, Landroidx/compose/material3/uw$a;

    .line 461
    invoke-direct {v6, v1}, Landroidx/compose/material3/uw$a;-><init>(Z)V

    .line 464
    const/16 v11, 0x36

    .line 466
    const v13, 0x3a4a266

    .line 469
    invoke-static {v13, v4, v6, v12, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 472
    move-result-object v4

    .line 473
    move-object v9, v3

    .line 474
    move-object v6, v10

    .line 475
    move-object v10, v4

    .line 476
    move-object v4, v2

    .line 477
    move v2, v7

    .line 478
    goto :goto_18

    .line 479
    :cond_2b
    move-object v4, v2

    .line 480
    move-object v9, v3

    .line 481
    move v2, v7

    .line 482
    move-object v6, v10

    .line 483
    move-object/from16 v10, p9

    .line 485
    goto :goto_18

    .line 486
    :goto_1d
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->i0()V

    .line 489
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 492
    move-result v3

    .line 493
    if-eqz v3, :cond_2c

    .line 495
    const-string v3, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:296)"

    .line 497
    const v11, 0x66bee5cd

    .line 500
    invoke-static {v11, v2, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 503
    :cond_2c
    sget-object v3, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 505
    invoke-virtual {v3}, Landroidx/compose/material3/jw;->m()Landroidx/compose/foundation/layout/g8;

    .line 508
    move-result-object v3

    .line 509
    and-int/lit8 v11, v2, 0xe

    .line 511
    or-int v11, v11, v17

    .line 513
    and-int/lit8 v13, v2, 0x70

    .line 515
    or-int/2addr v11, v13

    .line 516
    and-int/lit16 v13, v2, 0x380

    .line 518
    or-int/2addr v11, v13

    .line 519
    and-int/lit16 v13, v2, 0x1c00

    .line 521
    or-int/2addr v11, v13

    .line 522
    const v13, 0xe000

    .line 525
    and-int/2addr v13, v2

    .line 526
    or-int/2addr v11, v13

    .line 527
    const/high16 v13, 0x70000

    .line 529
    and-int/2addr v13, v2

    .line 530
    or-int/2addr v11, v13

    .line 531
    const/high16 v13, 0x380000

    .line 533
    and-int/2addr v13, v2

    .line 534
    or-int/2addr v11, v13

    .line 535
    const/high16 v13, 0x1c00000

    .line 537
    and-int/2addr v13, v2

    .line 538
    or-int/2addr v11, v13

    .line 539
    shl-int/lit8 v13, v2, 0x3

    .line 541
    const/high16 v14, 0x70000000

    .line 543
    and-int/2addr v13, v14

    .line 544
    or-int/2addr v13, v11

    .line 545
    shr-int/lit8 v2, v2, 0x1b

    .line 547
    and-int/lit8 v2, v2, 0xe

    .line 549
    shl-int/lit8 v0, v0, 0x3

    .line 551
    and-int/lit8 v0, v0, 0x70

    .line 553
    or-int v14, v2, v0

    .line 555
    const/4 v15, 0x0

    .line 556
    move-object/from16 v0, p0

    .line 558
    move-object/from16 v11, p10

    .line 560
    move-object v2, v8

    .line 561
    move-object v8, v3

    .line 562
    move-object/from16 v3, p3

    .line 564
    invoke-static/range {v0 .. v15}, Landroidx/compose/material3/uw;->p(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 567
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_2d

    .line 573
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 576
    :cond_2d
    move-object v8, v7

    .line 577
    move-object v7, v6

    .line 578
    move v6, v5

    .line 579
    move-object v5, v4

    .line 580
    goto :goto_1e

    .line 581
    :cond_2e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 584
    move-object/from16 v10, p9

    .line 586
    move-object v8, v5

    .line 587
    move-object v9, v6

    .line 588
    move-object v5, v11

    .line 589
    move v6, v14

    .line 590
    move-object v7, v15

    .line 591
    :goto_1e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 594
    move-result-object v15

    .line 595
    if-eqz v15, :cond_2f

    .line 597
    new-instance v0, Landroidx/compose/material3/mw;

    .line 599
    move-object/from16 v1, p0

    .line 601
    move/from16 v2, p1

    .line 603
    move-object/from16 v3, p2

    .line 605
    move-object/from16 v4, p3

    .line 607
    move-object/from16 v11, p10

    .line 609
    move/from16 v12, p12

    .line 611
    move/from16 v13, p13

    .line 613
    move/from16 v14, p14

    .line 615
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/mw;-><init>(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;III)V

    .line 618
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 620
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 623
    :cond_2f
    return-void
.end method

.method public static final p(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 29
    .param p0    # Landroidx/compose/material3/fy;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/ew;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/fy;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/ew;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/interaction/j;",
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
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move-object/from16 v1, p11

    .line 5
    move/from16 v2, p13

    .line 7
    move/from16 v3, p15

    .line 9
    const v4, 0x5b5117a6

    .line 12
    move-object/from16 v5, p12

    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v14

    .line 18
    const/high16 v5, -0x80000000

    .line 20
    and-int/2addr v5, v3

    .line 21
    if-eqz v5, :cond_0

    .line 23
    or-int/lit8 v5, v2, 0x6

    .line 25
    move v8, v5

    .line 26
    move-object/from16 v5, p0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    and-int/lit8 v5, v2, 0x6

    .line 31
    if-nez v5, :cond_2

    .line 33
    move-object/from16 v5, p0

    .line 35
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 38
    move-result v8

    .line 39
    if-eqz v8, :cond_1

    .line 41
    const/4 v8, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v8, 0x2

    .line 44
    :goto_0
    or-int/2addr v8, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object/from16 v5, p0

    .line 48
    move v8, v2

    .line 49
    :goto_1
    and-int/lit8 v9, v3, 0x1

    .line 51
    if-eqz v9, :cond_3

    .line 53
    or-int/lit8 v8, v8, 0x30

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    and-int/lit8 v9, v2, 0x30

    .line 58
    if-nez v9, :cond_5

    .line 60
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_4

    .line 66
    const/16 v9, 0x20

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    const/16 v9, 0x10

    .line 71
    :goto_2
    or-int/2addr v8, v9

    .line 72
    :cond_5
    :goto_3
    and-int/lit8 v9, v3, 0x2

    .line 74
    if-eqz v9, :cond_7

    .line 76
    or-int/lit16 v8, v8, 0x180

    .line 78
    :cond_6
    move-object/from16 v9, p2

    .line 80
    goto :goto_5

    .line 81
    :cond_7
    and-int/lit16 v9, v2, 0x180

    .line 83
    if-nez v9, :cond_6

    .line 85
    move-object/from16 v9, p2

    .line 87
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 90
    move-result v12

    .line 91
    if-eqz v12, :cond_8

    .line 93
    const/16 v12, 0x100

    .line 95
    goto :goto_4

    .line 96
    :cond_8
    const/16 v12, 0x80

    .line 98
    :goto_4
    or-int/2addr v8, v12

    .line 99
    :goto_5
    and-int/lit8 v12, v3, 0x4

    .line 101
    if-eqz v12, :cond_a

    .line 103
    or-int/lit16 v8, v8, 0xc00

    .line 105
    :cond_9
    move-object/from16 v12, p3

    .line 107
    goto :goto_7

    .line 108
    :cond_a
    and-int/lit16 v12, v2, 0xc00

    .line 110
    if-nez v12, :cond_9

    .line 112
    move-object/from16 v12, p3

    .line 114
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 117
    move-result v13

    .line 118
    if-eqz v13, :cond_b

    .line 120
    const/16 v13, 0x800

    .line 122
    goto :goto_6

    .line 123
    :cond_b
    const/16 v13, 0x400

    .line 125
    :goto_6
    or-int/2addr v8, v13

    .line 126
    :goto_7
    and-int/lit8 v13, v3, 0x8

    .line 128
    if-eqz v13, :cond_d

    .line 130
    or-int/lit16 v8, v8, 0x6000

    .line 132
    :cond_c
    move-object/from16 v15, p4

    .line 134
    goto :goto_9

    .line 135
    :cond_d
    and-int/lit16 v15, v2, 0x6000

    .line 137
    if-nez v15, :cond_c

    .line 139
    move-object/from16 v15, p4

    .line 141
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_e

    .line 147
    const/16 v16, 0x4000

    .line 149
    goto :goto_8

    .line 150
    :cond_e
    const/16 v16, 0x2000

    .line 152
    :goto_8
    or-int v8, v8, v16

    .line 154
    :goto_9
    and-int/lit8 v16, v3, 0x10

    .line 156
    const/high16 v17, 0x30000

    .line 158
    if-eqz v16, :cond_f

    .line 160
    or-int v8, v8, v17

    .line 162
    move/from16 v6, p5

    .line 164
    goto :goto_b

    .line 165
    :cond_f
    and-int v17, v2, v17

    .line 167
    move/from16 v6, p5

    .line 169
    if-nez v17, :cond_11

    .line 171
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 174
    move-result v17

    .line 175
    if-eqz v17, :cond_10

    .line 177
    const/high16 v17, 0x20000

    .line 179
    goto :goto_a

    .line 180
    :cond_10
    const/high16 v17, 0x10000

    .line 182
    :goto_a
    or-int v8, v8, v17

    .line 184
    :cond_11
    :goto_b
    const/high16 v17, 0x180000

    .line 186
    and-int v17, v2, v17

    .line 188
    if-nez v17, :cond_13

    .line 190
    and-int/lit8 v17, v3, 0x20

    .line 192
    move-object/from16 v7, p6

    .line 194
    if-nez v17, :cond_12

    .line 196
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 199
    move-result v18

    .line 200
    if-eqz v18, :cond_12

    .line 202
    const/high16 v18, 0x100000

    .line 204
    goto :goto_c

    .line 205
    :cond_12
    const/high16 v18, 0x80000

    .line 207
    :goto_c
    or-int v8, v8, v18

    .line 209
    goto :goto_d

    .line 210
    :cond_13
    move-object/from16 v7, p6

    .line 212
    :goto_d
    const/high16 v18, 0xc00000

    .line 214
    and-int v18, v2, v18

    .line 216
    if-nez v18, :cond_15

    .line 218
    and-int/lit8 v18, v3, 0x40

    .line 220
    move-object/from16 v10, p7

    .line 222
    if-nez v18, :cond_14

    .line 224
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 227
    move-result v19

    .line 228
    if-eqz v19, :cond_14

    .line 230
    const/high16 v19, 0x800000

    .line 232
    goto :goto_e

    .line 233
    :cond_14
    const/high16 v19, 0x400000

    .line 235
    :goto_e
    or-int v8, v8, v19

    .line 237
    goto :goto_f

    .line 238
    :cond_15
    move-object/from16 v10, p7

    .line 240
    :goto_f
    and-int/lit16 v11, v3, 0x80

    .line 242
    const/high16 v20, 0x6000000

    .line 244
    if-eqz v11, :cond_16

    .line 246
    or-int v8, v8, v20

    .line 248
    move-object/from16 v4, p8

    .line 250
    goto :goto_11

    .line 251
    :cond_16
    and-int v20, v2, v20

    .line 253
    move-object/from16 v4, p8

    .line 255
    if-nez v20, :cond_18

    .line 257
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 260
    move-result v21

    .line 261
    if-eqz v21, :cond_17

    .line 263
    const/high16 v21, 0x4000000

    .line 265
    goto :goto_10

    .line 266
    :cond_17
    const/high16 v21, 0x2000000

    .line 268
    :goto_10
    or-int v8, v8, v21

    .line 270
    :cond_18
    :goto_11
    and-int/lit16 v2, v3, 0x100

    .line 272
    const/high16 v21, 0x30000000

    .line 274
    if-eqz v2, :cond_1a

    .line 276
    or-int v8, v8, v21

    .line 278
    :cond_19
    move/from16 v21, v2

    .line 280
    move-object/from16 v2, p9

    .line 282
    goto :goto_13

    .line 283
    :cond_1a
    and-int v21, p13, v21

    .line 285
    if-nez v21, :cond_19

    .line 287
    move/from16 v21, v2

    .line 289
    move-object/from16 v2, p9

    .line 291
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 294
    move-result v22

    .line 295
    if-eqz v22, :cond_1b

    .line 297
    const/high16 v22, 0x20000000

    .line 299
    goto :goto_12

    .line 300
    :cond_1b
    const/high16 v22, 0x10000000

    .line 302
    :goto_12
    or-int v8, v8, v22

    .line 304
    :goto_13
    and-int/lit16 v2, v3, 0x200

    .line 306
    if-eqz v2, :cond_1c

    .line 308
    or-int/lit8 v17, p14, 0x6

    .line 310
    move/from16 v22, v2

    .line 312
    move-object/from16 v2, p10

    .line 314
    goto :goto_15

    .line 315
    :cond_1c
    and-int/lit8 v22, p14, 0x6

    .line 317
    if-nez v22, :cond_1e

    .line 319
    move/from16 v22, v2

    .line 321
    move-object/from16 v2, p10

    .line 323
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 326
    move-result v23

    .line 327
    if-eqz v23, :cond_1d

    .line 329
    const/16 v17, 0x4

    .line 331
    goto :goto_14

    .line 332
    :cond_1d
    const/16 v17, 0x2

    .line 334
    :goto_14
    or-int v17, p14, v17

    .line 336
    goto :goto_15

    .line 337
    :cond_1e
    move/from16 v22, v2

    .line 339
    move-object/from16 v2, p10

    .line 341
    move/from16 v17, p14

    .line 343
    :goto_15
    and-int/lit16 v2, v3, 0x400

    .line 345
    if-eqz v2, :cond_20

    .line 347
    or-int/lit8 v17, v17, 0x30

    .line 349
    :cond_1f
    :goto_16
    move/from16 v2, v17

    .line 351
    goto :goto_18

    .line 352
    :cond_20
    and-int/lit8 v2, p14, 0x30

    .line 354
    if-nez v2, :cond_1f

    .line 356
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_21

    .line 362
    const/16 v18, 0x20

    .line 364
    goto :goto_17

    .line 365
    :cond_21
    const/16 v18, 0x10

    .line 367
    :goto_17
    or-int v17, v17, v18

    .line 369
    goto :goto_16

    .line 370
    :goto_18
    const v17, 0x12492493

    .line 373
    and-int v3, v8, v17

    .line 375
    const v4, 0x12492492

    .line 378
    if-ne v3, v4, :cond_23

    .line 380
    and-int/lit8 v3, v2, 0x13

    .line 382
    const/16 v4, 0x12

    .line 384
    if-eq v3, v4, :cond_22

    .line 386
    goto :goto_19

    .line 387
    :cond_22
    const/4 v3, 0x0

    .line 388
    goto :goto_1a

    .line 389
    :cond_23
    :goto_19
    const/4 v3, 0x1

    .line 390
    :goto_1a
    and-int/lit8 v4, v8, 0x1

    .line 392
    invoke-interface {v14, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 395
    move-result v3

    .line 396
    if-eqz v3, :cond_34

    .line 398
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u0()V

    .line 401
    and-int/lit8 v3, p13, 0x1

    .line 403
    const/4 v5, 0x6

    .line 404
    const v19, -0x1c00001

    .line 407
    const v23, -0x380001

    .line 410
    if-eqz v3, :cond_27

    .line 412
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->H()Z

    .line 415
    move-result v3

    .line 416
    if-eqz v3, :cond_24

    .line 418
    goto :goto_1b

    .line 419
    :cond_24
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 422
    and-int/lit8 v3, p15, 0x20

    .line 424
    if-eqz v3, :cond_25

    .line 426
    and-int v8, v8, v23

    .line 428
    :cond_25
    and-int/lit8 v3, p15, 0x40

    .line 430
    if-eqz v3, :cond_26

    .line 432
    and-int v8, v8, v19

    .line 434
    :cond_26
    move-object/from16 v21, p9

    .line 436
    move/from16 v16, v5

    .line 438
    move v3, v6

    .line 439
    move-object v4, v7

    .line 440
    move-object v11, v10

    .line 441
    move-object/from16 v5, p8

    .line 443
    move-object/from16 v6, p10

    .line 445
    goto/16 :goto_20

    .line 447
    :cond_27
    :goto_1b
    if-eqz v13, :cond_28

    .line 449
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 451
    goto :goto_1c

    .line 452
    :cond_28
    move-object v3, v15

    .line 453
    :goto_1c
    if-eqz v16, :cond_29

    .line 455
    const/4 v6, 0x1

    .line 456
    :cond_29
    and-int/lit8 v13, p15, 0x20

    .line 458
    if-eqz v13, :cond_2a

    .line 460
    sget-object v7, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 462
    invoke-virtual {v7, v14, v5}, Landroidx/compose/material3/jw;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ew;

    .line 465
    move-result-object v7

    .line 466
    and-int v8, v8, v23

    .line 468
    :cond_2a
    and-int/lit8 v13, p15, 0x40

    .line 470
    if-eqz v13, :cond_2b

    .line 472
    sget-object v23, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 474
    invoke-virtual {v7, v6, v0}, Landroidx/compose/material3/ew;->a(ZZ)J

    .line 477
    move-result-wide v24

    .line 478
    const/16 v28, 0x0

    .line 480
    const/16 v26, 0x0

    .line 482
    const/16 v27, 0x2

    .line 484
    invoke-static/range {v23 .. v28}, Landroidx/compose/material3/jw;->h(Landroidx/compose/material3/jw;JFILjava/lang/Object;)Landroidx/compose/foundation/l1;

    .line 487
    move-result-object v10

    .line 488
    and-int v8, v8, v19

    .line 490
    :cond_2b
    if-eqz v11, :cond_2c

    .line 492
    sget-object v11, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 494
    invoke-virtual {v11}, Landroidx/compose/material3/jw;->m()Landroidx/compose/foundation/layout/g8;

    .line 497
    move-result-object v11

    .line 498
    goto :goto_1d

    .line 499
    :cond_2c
    move-object/from16 v11, p8

    .line 501
    :goto_1d
    if-eqz v21, :cond_2d

    .line 503
    const/4 v13, 0x0

    .line 504
    goto :goto_1e

    .line 505
    :cond_2d
    move-object/from16 v13, p9

    .line 507
    :goto_1e
    if-eqz v22, :cond_2e

    .line 509
    new-instance v15, Landroidx/compose/material3/uw$d;

    .line 511
    invoke-direct {v15, v0}, Landroidx/compose/material3/uw$d;-><init>(Z)V

    .line 514
    move/from16 v16, v5

    .line 516
    const v5, -0x265fab81

    .line 519
    move-object/from16 p4, v3

    .line 521
    const/16 v3, 0x36

    .line 523
    const/4 v4, 0x1

    .line 524
    invoke-static {v5, v4, v15, v14, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 527
    move-result-object v5

    .line 528
    move-object/from16 v15, p4

    .line 530
    move v3, v6

    .line 531
    move-object v4, v7

    .line 532
    move-object/from16 v21, v13

    .line 534
    move-object v6, v5

    .line 535
    move-object v5, v11

    .line 536
    :goto_1f
    move-object v11, v10

    .line 537
    goto :goto_20

    .line 538
    :cond_2e
    move-object/from16 p4, v3

    .line 540
    move/from16 v16, v5

    .line 542
    move-object/from16 v15, p4

    .line 544
    move v3, v6

    .line 545
    move-object v4, v7

    .line 546
    move-object v5, v11

    .line 547
    move-object/from16 v21, v13

    .line 549
    move-object/from16 v6, p10

    .line 551
    goto :goto_1f

    .line 552
    :goto_20
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->i0()V

    .line 555
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 558
    move-result v7

    .line 559
    if-eqz v7, :cond_2f

    .line 561
    const-string v7, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)"

    .line 563
    const v10, 0x5b5117a6

    .line 566
    invoke-static {v10, v8, v2, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 569
    :cond_2f
    if-nez v21, :cond_31

    .line 571
    const v2, -0x5e2631cb

    .line 574
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 577
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 580
    move-result-object v2

    .line 581
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 583
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 586
    move-result-object v7

    .line 587
    if-ne v2, v7, :cond_30

    .line 589
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 592
    move-result-object v2

    .line 593
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 596
    :cond_30
    check-cast v2, Landroidx/compose/foundation/interaction/j;

    .line 598
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 601
    goto :goto_21

    .line 602
    :cond_31
    const v2, -0x3495e31e    # -1.5342818E7f

    .line 605
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 608
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 611
    move-object/from16 v2, v21

    .line 613
    :goto_21
    invoke-virtual {v4, v3, v0}, Landroidx/compose/material3/ew;->b(ZZ)J

    .line 616
    move-result-wide v22

    .line 617
    move v10, v8

    .line 618
    invoke-virtual {v4, v3, v0}, Landroidx/compose/material3/ew;->c(ZZ)J

    .line 621
    move-result-wide v7

    .line 622
    move/from16 v20, v3

    .line 624
    const/4 v13, 0x0

    .line 625
    invoke-static {v2, v14, v13}, Landroidx/compose/material3/uw;->B(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 628
    move-result-object v3

    .line 629
    const/high16 v13, 0x3f800000    # 1.0f

    .line 631
    const/16 v24, 0x0

    .line 633
    const/16 v25, 0x2

    .line 635
    const/16 v26, 0x0

    .line 637
    move-object/from16 p4, p0

    .line 639
    move/from16 p6, v13

    .line 641
    move-object/from16 p5, v15

    .line 643
    move/from16 p7, v24

    .line 645
    move/from16 p8, v25

    .line 647
    move-object/from16 p9, v26

    .line 649
    invoke-static/range {p4 .. p9}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 652
    move-result-object v13

    .line 653
    move-object/from16 v24, p5

    .line 655
    invoke-static {v13, v0, v3}, Landroidx/compose/material3/uw;->C(Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;

    .line 658
    move-result-object v3

    .line 659
    sget-object v13, Landroidx/compose/material3/t3;->a:Landroidx/compose/material3/t3;

    .line 661
    invoke-virtual {v13}, Landroidx/compose/material3/t3;->v()F

    .line 664
    move-result v15

    .line 665
    invoke-virtual {v13}, Landroidx/compose/material3/t3;->u()F

    .line 668
    move-result v13

    .line 669
    invoke-static {v3, v15, v13}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 672
    move-result-object v3

    .line 673
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 676
    move-result-object v13

    .line 677
    sget-object v15, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 679
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 682
    move-result-object v15

    .line 683
    if-ne v13, v15, :cond_32

    .line 685
    new-instance v13, Landroidx/compose/material3/ow;

    .line 687
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 690
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 693
    :cond_32
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 695
    move-object/from16 v17, v2

    .line 697
    const/4 v0, 0x0

    .line 698
    const/4 v2, 0x0

    .line 699
    const/4 v15, 0x1

    .line 700
    invoke-static {v3, v0, v13, v15, v2}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 703
    move-result-object v2

    .line 704
    new-instance v0, Landroidx/compose/material3/uw$e;

    .line 706
    invoke-direct {v0, v6, v1, v5}, Landroidx/compose/material3/uw$e;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;)V

    .line 709
    const v3, -0x4801d9c4

    .line 712
    const/16 v13, 0x36

    .line 714
    invoke-static {v3, v15, v0, v14, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 717
    move-result-object v13

    .line 718
    shr-int/lit8 v0, v10, 0x3

    .line 720
    and-int/lit8 v0, v0, 0x7e

    .line 722
    shr-int/lit8 v3, v10, 0x6

    .line 724
    and-int/lit16 v3, v3, 0x1c00

    .line 726
    or-int/2addr v0, v3

    .line 727
    shl-int/lit8 v3, v10, 0x3

    .line 729
    const v15, 0xe000

    .line 732
    and-int/2addr v3, v15

    .line 733
    or-int/2addr v0, v3

    .line 734
    const/high16 v3, 0x70000000

    .line 736
    shl-int/lit8 v10, v10, 0x6

    .line 738
    and-int/2addr v3, v10

    .line 739
    or-int v15, v0, v3

    .line 741
    const/4 v9, 0x0

    .line 742
    const/4 v10, 0x0

    .line 743
    const/16 v16, 0x30

    .line 745
    move-object/from16 v12, v17

    .line 747
    const/16 v17, 0x180

    .line 749
    move/from16 v0, p1

    .line 751
    move-object/from16 v1, p2

    .line 753
    move-object/from16 v18, v4

    .line 755
    move-object/from16 v19, v6

    .line 757
    move/from16 v3, v20

    .line 759
    move-object/from16 v4, p3

    .line 761
    move-object/from16 v20, v5

    .line 763
    move-wide/from16 v5, v22

    .line 765
    invoke-static/range {v0 .. v17}, Landroidx/compose/material3/t10;->d(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 768
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 771
    move-result v0

    .line 772
    if-eqz v0, :cond_33

    .line 774
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 777
    :cond_33
    move v6, v3

    .line 778
    move-object v8, v11

    .line 779
    move-object/from16 v7, v18

    .line 781
    move-object/from16 v11, v19

    .line 783
    move-object/from16 v9, v20

    .line 785
    move-object/from16 v10, v21

    .line 787
    move-object/from16 v5, v24

    .line 789
    goto :goto_22

    .line 790
    :cond_34
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 793
    move-object/from16 v9, p8

    .line 795
    move-object/from16 v11, p10

    .line 797
    move-object v8, v10

    .line 798
    move-object v5, v15

    .line 799
    move-object/from16 v10, p9

    .line 801
    :goto_22
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 804
    move-result-object v16

    .line 805
    if-eqz v16, :cond_35

    .line 807
    new-instance v0, Landroidx/compose/material3/pw;

    .line 809
    move-object/from16 v1, p0

    .line 811
    move/from16 v2, p1

    .line 813
    move-object/from16 v3, p2

    .line 815
    move-object/from16 v4, p3

    .line 817
    move-object/from16 v12, p11

    .line 819
    move/from16 v13, p13

    .line 821
    move/from16 v14, p14

    .line 823
    move/from16 v15, p15

    .line 825
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/pw;-><init>(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;III)V

    .line 828
    move-object/from16 v1, v16

    .line 830
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 832
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 835
    :cond_35
    return-void
.end method

.method private static final q(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v1, p0

    .line 13
    move/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/uw;->n(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 42
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object v0
.end method

.method private static final r(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/n;->f()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final s(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v1, p0

    .line 13
    move/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/uw;->p(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 42
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object v0
.end method

.method private static final t(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    invoke-static/range {p12 .. p12}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v14

    .line 11
    move-object/from16 v1, p0

    .line 13
    move/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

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
    move/from16 v15, p13

    .line 35
    move-object/from16 v12, p14

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/uw;->m(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final u(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    invoke-static/range {p12 .. p12}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v14

    .line 11
    move-object/from16 v1, p0

    .line 13
    move/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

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
    move/from16 v15, p13

    .line 35
    move-object/from16 v12, p14

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/uw;->o(Landroidx/compose/material3/fy;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V
    .locals 8
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_]]"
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
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x3fbbb0b1

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    and-int/lit16 v2, p4, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    and-int/lit16 v2, v1, 0x93

    .line 58
    const/4 v3, 0x1

    .line 59
    const/16 v4, 0x92

    .line 61
    const/4 v5, 0x0

    .line 62
    if-eq v2, v4, :cond_6

    .line 64
    move v2, v3

    .line 65
    goto :goto_4

    .line 66
    :cond_6
    move v2, v5

    .line 67
    :goto_4
    and-int/lit8 v4, v1, 0x1

    .line 69
    invoke-interface {p3, v2, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_c

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_7

    .line 81
    const/4 v2, -0x1

    .line 82
    const-string v4, "androidx.compose.material3.SegmentedButtonContent (SegmentedButton.kt:386)"

    .line 84
    invoke-static {v0, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 87
    :cond_7
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 89
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 92
    move-result-object v0

    .line 93
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 95
    invoke-static {v1, p2}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 98
    move-result-object v1

    .line 99
    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 102
    move-result-object v0

    .line 103
    invoke-static {p3, v5}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 106
    move-result v2

    .line 107
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 110
    move-result-object v4

    .line 111
    invoke-static {p3, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 114
    move-result-object v1

    .line 115
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 117
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 120
    move-result-object v6

    .line 121
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 124
    move-result-object v7

    .line 125
    if-eqz v7, :cond_b

    .line 127
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 130
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 133
    move-result v7

    .line 134
    if-eqz v7, :cond_8

    .line 136
    invoke-interface {p3, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 139
    goto :goto_5

    .line 140
    :cond_8
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 143
    :goto_5
    invoke-static {v5, p3, v0, p3, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 146
    move-result-object v0

    .line 147
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 150
    move-result v4

    .line 151
    if-nez v4, :cond_9

    .line 153
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 156
    move-result-object v4

    .line 157
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    move-result-object v6

    .line 161
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    move-result v4

    .line 165
    if-nez v4, :cond_a

    .line 167
    :cond_9
    invoke-static {v2, p3, v2, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 170
    :cond_a
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 173
    move-result-object v0

    .line 174
    invoke-static {p3, v1, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 177
    sget-object v0, Lc0/x1;->a:Lc0/x1;

    .line 179
    invoke-virtual {v0}, Lc0/x1;->i()Lc0/f3;

    .line 182
    move-result-object v0

    .line 183
    const/4 v1, 0x6

    .line 184
    invoke-static {v0, p3, v1}, Landroidx/compose/material3/ma0;->e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;

    .line 187
    move-result-object v0

    .line 188
    sget-object v2, Lc0/h1;->FastSpatial:Lc0/h1;

    .line 190
    invoke-static {v2, p3, v1}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 193
    move-result-object v1

    .line 194
    new-instance v2, Landroidx/compose/material3/uw$g;

    .line 196
    invoke-direct {v2, p0, p1, v1}, Landroidx/compose/material3/uw$g;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/core/z0;)V

    .line 199
    const/16 v1, 0x36

    .line 201
    const v4, -0x51d06dc8

    .line 204
    invoke-static {v4, v3, v2, p3, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 207
    move-result-object v1

    .line 208
    const/16 v2, 0x30

    .line 210
    invoke-static {v0, v1, p3, v2}, Landroidx/compose/material3/q50;->o(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 213
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->y()V

    .line 216
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_d

    .line 222
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 225
    goto :goto_6

    .line 226
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 229
    const/4 p0, 0x0

    .line 230
    throw p0

    .line 231
    :cond_c
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 234
    :cond_d
    :goto_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 237
    move-result-object p3

    .line 238
    if-eqz p3, :cond_e

    .line 240
    new-instance v0, Landroidx/compose/material3/tw;

    .line 242
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/compose/material3/tw;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;I)V

    .line 245
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 247
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 250
    :cond_e
    return-void
.end method

.method private static final w(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/material3/uw;->v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final x(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "F",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/fy;",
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
    const v0, 0x79ad6569

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v2, p4, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p4, 0x6

    .line 17
    if-nez v2, :cond_2

    .line 19
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p4

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p4

    .line 31
    :goto_1
    and-int/lit8 v3, p5, 0x2

    .line 33
    if-eqz v3, :cond_3

    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v4, p4, 0x30

    .line 40
    if-nez v4, :cond_5

    .line 42
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_4

    .line 48
    const/16 v4, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v4, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v4

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v4, p5, 0x4

    .line 56
    if-eqz v4, :cond_6

    .line 58
    or-int/lit16 v2, v2, 0x180

    .line 60
    goto :goto_5

    .line 61
    :cond_6
    and-int/lit16 v4, p4, 0x180

    .line 63
    if-nez v4, :cond_8

    .line 65
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_7

    .line 71
    const/16 v4, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_7
    const/16 v4, 0x80

    .line 76
    :goto_4
    or-int/2addr v2, v4

    .line 77
    :cond_8
    :goto_5
    and-int/lit16 v4, v2, 0x93

    .line 79
    const/4 v5, 0x1

    .line 80
    const/16 v6, 0x92

    .line 82
    const/4 v7, 0x0

    .line 83
    if-eq v4, v6, :cond_9

    .line 85
    move v4, v5

    .line 86
    goto :goto_6

    .line 87
    :cond_9
    move v4, v7

    .line 88
    :goto_6
    and-int/lit8 v6, v2, 0x1

    .line 90
    invoke-interface {p3, v4, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_13

    .line 96
    if-eqz v1, :cond_a

    .line 98
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 100
    :cond_a
    if-eqz v3, :cond_b

    .line 102
    sget-object p1, Landroidx/compose/material3/jw;->a:Landroidx/compose/material3/jw;

    .line 104
    invoke-virtual {p1}, Landroidx/compose/material3/jw;->l()F

    .line 107
    move-result p1

    .line 108
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_c

    .line 114
    const/4 v1, -0x1

    .line 115
    const-string v3, "androidx.compose.material3.SingleChoiceSegmentedButtonRow (SegmentedButton.kt:331)"

    .line 117
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 120
    :cond_c
    invoke-static {p0}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 123
    move-result-object v0

    .line 124
    sget-object v1, Lc0/x1;->a:Lc0/x1;

    .line 126
    invoke-virtual {v1}, Lc0/x1;->a()F

    .line 129
    move-result v1

    .line 130
    const/4 v3, 0x0

    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-static {v0, v3, v1, v5, v4}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 135
    move-result-object v0

    .line 136
    sget-object v1, Landroidx/compose/foundation/layout/z6;->Min:Landroidx/compose/foundation/layout/z6;

    .line 138
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/x6;->d(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/z6;)Landroidx/compose/ui/g0;

    .line 141
    move-result-object v0

    .line 142
    sget-object v1, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 144
    neg-float v3, p1

    .line 145
    invoke-virtual {v1, v3}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 148
    move-result-object v1

    .line 149
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 151
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 154
    move-result-object v3

    .line 155
    const/16 v5, 0x30

    .line 157
    invoke-static {v1, v3, p3, v5}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 160
    move-result-object v1

    .line 161
    invoke-static {p3, v7}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 164
    move-result v3

    .line 165
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 168
    move-result-object v5

    .line 169
    invoke-static {p3, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 172
    move-result-object v0

    .line 173
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 175
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 178
    move-result-object v7

    .line 179
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 182
    move-result-object v8

    .line 183
    if-eqz v8, :cond_12

    .line 185
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 188
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 191
    move-result v4

    .line 192
    if-eqz v4, :cond_d

    .line 194
    invoke-interface {p3, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 197
    goto :goto_7

    .line 198
    :cond_d
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 201
    :goto_7
    invoke-static {v6, p3, v1, p3, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 204
    move-result-object v1

    .line 205
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 208
    move-result v4

    .line 209
    if-nez v4, :cond_e

    .line 211
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 214
    move-result-object v4

    .line 215
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    move-result-object v5

    .line 219
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    move-result v4

    .line 223
    if-nez v4, :cond_f

    .line 225
    :cond_e
    invoke-static {v3, p3, v3, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 228
    :cond_f
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 231
    move-result-object v1

    .line 232
    invoke-static {p3, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 235
    sget-object v0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 237
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 240
    move-result-object v1

    .line 241
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 243
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 246
    move-result-object v3

    .line 247
    if-ne v1, v3, :cond_10

    .line 249
    new-instance v1, Landroidx/compose/material3/gy;

    .line 251
    invoke-direct {v1, v0}, Landroidx/compose/material3/gy;-><init>(Landroidx/compose/foundation/layout/f9;)V

    .line 254
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 257
    :cond_10
    check-cast v1, Landroidx/compose/material3/gy;

    .line 259
    shr-int/lit8 v0, v2, 0x3

    .line 261
    and-int/lit8 v0, v0, 0x70

    .line 263
    or-int/lit8 v0, v0, 0x6

    .line 265
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    move-result-object v0

    .line 269
    invoke-interface {p2, v1, p3, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->y()V

    .line 275
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_11

    .line 281
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 284
    :cond_11
    :goto_8
    move-object v2, p0

    .line 285
    move v3, p1

    .line 286
    goto :goto_9

    .line 287
    :cond_12
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 290
    throw v4

    .line 291
    :cond_13
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 294
    goto :goto_8

    .line 295
    :goto_9
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 298
    move-result-object p0

    .line 299
    if-eqz p0, :cond_14

    .line 301
    new-instance v1, Landroidx/compose/material3/kw;

    .line 303
    move-object v4, p2

    .line 304
    move v5, p4

    .line 305
    move v6, p5

    .line 306
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material3/kw;-><init>(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;II)V

    .line 309
    check-cast p0, Landroidx/compose/runtime/m6;

    .line 311
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 314
    :cond_14
    return-void
.end method

.method private static final y(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/uw;->x(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final synthetic z(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/uw;->v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method
