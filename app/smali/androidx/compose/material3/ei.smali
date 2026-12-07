.class public final Landroidx/compose/material3/ei;
.super Ljava/lang/Object;
.source "IconButton.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n1282#2,6:936\n1282#2,6:982\n1282#2,6:1028\n1282#2,6:1034\n1282#2,6:1040\n1282#2,6:1046\n1282#2,6:1052\n70#3:942\n68#3,8:943\n77#3:981\n70#3:988\n68#3,8:989\n77#3:1027\n79#4,6:951\n86#4,3:966\n89#4,2:975\n93#4:980\n79#4,6:997\n86#4,3:1012\n89#4,2:1021\n93#4:1026\n347#5,9:957\n356#5,3:977\n347#5,9:1003\n356#5,3:1023\n4206#6,6:969\n4206#6,6:1015\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n*L\n174#1:936,6\n323#1:982,6\n442#1:1028,6\n558#1:1034,6\n678#1:1040,6\n701#1:1046,6\n733#1:1052,6\n175#1:942\n175#1:943,8\n175#1:981\n324#1:988\n324#1:989,8\n324#1:1027\n175#1:951,6\n175#1:966,3\n175#1:975,2\n175#1:980\n324#1:997,6\n324#1:1012,3\n324#1:1021,2\n324#1:1026\n175#1:957,9\n175#1:977,3\n324#1:1003,9\n324#1:1023,3\n175#1:969,6\n324#1:1015,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\n\u001aZ\u0010\r\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001ad\u0010\u0011\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aZ\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001ah\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00182\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001ar\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00182\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001ar\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00182\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001c\u001ad\u0010\u001e\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001ar\u0010 \u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00182\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008 \u0010!\u001ad\u0010\"\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\"\u0010\u001f\u001ar\u0010#\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00182\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008#\u0010!\u001ap\u0010&\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008&\u0010\'\u001a~\u0010(\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00182\n\u0008\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008(\u0010)\u001ad\u0010*\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010%\u001a\u0004\u0018\u00010$2\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0003\u00a2\u0006\u0004\u0008*\u0010+\u001ar\u0010,\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00182\u0008\u0010%\u001a\u0004\u0018\u00010$2\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u000bH\u0003\u00a2\u0006\u0004\u0008,\u0010-\u00a8\u0006."
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onClick",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "enabled",
        "Landroidx/compose/material3/jh;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/runtime/q;",
        "content",
        "E",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "D",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "H",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "checked",
        "Lkotlin/Function1;",
        "onCheckedChange",
        "Landroidx/compose/material3/oi;",
        "K",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "J",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "N",
        "t",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "v",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "y",
        "A",
        "Landroidx/compose/foundation/l1;",
        "border",
        "P",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "R",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "U",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "X",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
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
        "SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,935:1\n1282#2,6:936\n1282#2,6:982\n1282#2,6:1028\n1282#2,6:1034\n1282#2,6:1040\n1282#2,6:1046\n1282#2,6:1052\n70#3:942\n68#3,8:943\n77#3:981\n70#3:988\n68#3,8:989\n77#3:1027\n79#4,6:951\n86#4,3:966\n89#4,2:975\n93#4:980\n79#4,6:997\n86#4,3:1012\n89#4,2:1021\n93#4:1026\n347#5,9:957\n356#5,3:977\n347#5,9:1003\n356#5,3:1023\n4206#6,6:969\n4206#6,6:1015\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonKt\n*L\n174#1:936,6\n323#1:982,6\n442#1:1028,6\n558#1:1034,6\n678#1:1040,6\n701#1:1046,6\n733#1:1052,6\n175#1:942\n175#1:943,8\n175#1:981\n324#1:988\n324#1:989,8\n324#1:1027\n175#1:951,6\n175#1:966,3\n175#1:975,2\n175#1:980\n324#1:997,6\n324#1:1012,3\n324#1:1021,2\n324#1:1026\n175#1:957,9\n175#1:977,3\n324#1:1003,9\n324#1:1023,3\n175#1:969,6\n324#1:1015,6\n*E\n"
    }
.end annotation


# direct methods
.method public static final A(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/material3/oi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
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
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/oi;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v9, p9

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, -0x1a0313b5

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 20
    move/from16 v11, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 25
    move/from16 v11, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v12, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 52
    move-object/from16 v12, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v10, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v9, 0x180

    .line 79
    if-nez v4, :cond_6

    .line 81
    move-object/from16 v4, p2

    .line 83
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 89
    const/16 v5, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v10, 0x8

    .line 97
    if-eqz v5, :cond_a

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    :cond_9
    move/from16 v6, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v6, v9, 0xc00

    .line 106
    if-nez v6, :cond_9

    .line 108
    move/from16 v6, p3

    .line 110
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_b

    .line 116
    const/16 v7, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v7, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v7

    .line 122
    :goto_7
    and-int/lit16 v7, v9, 0x6000

    .line 124
    if-nez v7, :cond_e

    .line 126
    and-int/lit8 v7, v10, 0x10

    .line 128
    if-nez v7, :cond_c

    .line 130
    move-object/from16 v7, p4

    .line 132
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v8

    .line 136
    if-eqz v8, :cond_d

    .line 138
    const/16 v8, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v7, p4

    .line 143
    :cond_d
    const/16 v8, 0x2000

    .line 145
    :goto_8
    or-int/2addr v2, v8

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v7, p4

    .line 149
    :goto_9
    const/high16 v8, 0x30000

    .line 151
    and-int/2addr v8, v9

    .line 152
    if-nez v8, :cond_11

    .line 154
    and-int/lit8 v8, v10, 0x20

    .line 156
    if-nez v8, :cond_f

    .line 158
    move-object/from16 v8, p5

    .line 160
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_10

    .line 166
    const/high16 v13, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v8, p5

    .line 171
    :cond_10
    const/high16 v13, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v13

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v8, p5

    .line 177
    :goto_b
    and-int/lit8 v13, v10, 0x40

    .line 179
    const/high16 v14, 0x180000

    .line 181
    if-eqz v13, :cond_13

    .line 183
    or-int/2addr v2, v14

    .line 184
    :cond_12
    move-object/from16 v15, p6

    .line 186
    goto :goto_d

    .line 187
    :cond_13
    and-int v15, v9, v14

    .line 189
    if-nez v15, :cond_12

    .line 191
    move-object/from16 v15, p6

    .line 193
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 196
    move-result v16

    .line 197
    if-eqz v16, :cond_14

    .line 199
    const/high16 v16, 0x100000

    .line 201
    goto :goto_c

    .line 202
    :cond_14
    const/high16 v16, 0x80000

    .line 204
    :goto_c
    or-int v2, v2, v16

    .line 206
    :goto_d
    move/from16 p8, v14

    .line 208
    and-int/lit16 v14, v10, 0x80

    .line 210
    const/high16 v16, 0xc00000

    .line 212
    if-eqz v14, :cond_16

    .line 214
    or-int v2, v2, v16

    .line 216
    :cond_15
    move-object/from16 v14, p7

    .line 218
    goto :goto_f

    .line 219
    :cond_16
    and-int v14, v9, v16

    .line 221
    if-nez v14, :cond_15

    .line 223
    move-object/from16 v14, p7

    .line 225
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 228
    move-result v16

    .line 229
    if-eqz v16, :cond_17

    .line 231
    const/high16 v16, 0x800000

    .line 233
    goto :goto_e

    .line 234
    :cond_17
    const/high16 v16, 0x400000

    .line 236
    :goto_e
    or-int v2, v2, v16

    .line 238
    :goto_f
    const v16, 0x492493

    .line 241
    and-int v0, v2, v16

    .line 243
    move/from16 v16, v2

    .line 245
    const v2, 0x492492

    .line 248
    move/from16 v19, v3

    .line 250
    const/4 v3, 0x0

    .line 251
    if-eq v0, v2, :cond_18

    .line 253
    const/4 v0, 0x1

    .line 254
    goto :goto_10

    .line 255
    :cond_18
    move v0, v3

    .line 256
    :goto_10
    and-int/lit8 v2, v16, 0x1

    .line 258
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_25

    .line 264
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 267
    and-int/lit8 v0, v9, 0x1

    .line 269
    const/4 v2, 0x0

    .line 270
    const v20, -0x70001

    .line 273
    const v21, -0xe001

    .line 276
    if-eqz v0, :cond_1d

    .line 278
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 281
    move-result v0

    .line 282
    if-eqz v0, :cond_19

    .line 284
    goto :goto_12

    .line 285
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 288
    and-int/lit8 v0, v10, 0x10

    .line 290
    if-eqz v0, :cond_1a

    .line 292
    and-int v0, v16, v21

    .line 294
    goto :goto_11

    .line 295
    :cond_1a
    move/from16 v0, v16

    .line 297
    :goto_11
    and-int/lit8 v5, v10, 0x20

    .line 299
    if-eqz v5, :cond_1b

    .line 301
    and-int v0, v0, v20

    .line 303
    :cond_1b
    move v5, v0

    .line 304
    move-object v0, v4

    .line 305
    :cond_1c
    move v14, v6

    .line 306
    move-object/from16 v16, v8

    .line 308
    move-object/from16 v18, v15

    .line 310
    const/4 v4, 0x1

    .line 311
    move-object v15, v7

    .line 312
    goto :goto_15

    .line 313
    :cond_1d
    :goto_12
    if-eqz v19, :cond_1e

    .line 315
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 317
    goto :goto_13

    .line 318
    :cond_1e
    move-object v0, v4

    .line 319
    :goto_13
    if-eqz v5, :cond_1f

    .line 321
    const/4 v6, 0x1

    .line 322
    :cond_1f
    and-int/lit8 v4, v10, 0x10

    .line 324
    const/4 v5, 0x6

    .line 325
    if-eqz v4, :cond_20

    .line 327
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 329
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->u(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 332
    move-result-object v4

    .line 333
    and-int v7, v16, v21

    .line 335
    move/from16 v16, v7

    .line 337
    move-object v7, v4

    .line 338
    :cond_20
    and-int/lit8 v4, v10, 0x20

    .line 340
    if-eqz v4, :cond_21

    .line 342
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 344
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->o(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;

    .line 347
    move-result-object v4

    .line 348
    and-int v5, v16, v20

    .line 350
    move-object v8, v4

    .line 351
    goto :goto_14

    .line 352
    :cond_21
    move/from16 v5, v16

    .line 354
    :goto_14
    if-eqz v13, :cond_1c

    .line 356
    move-object/from16 v18, v2

    .line 358
    move v14, v6

    .line 359
    move-object v15, v7

    .line 360
    move-object/from16 v16, v8

    .line 362
    const/4 v4, 0x1

    .line 363
    :goto_15
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 366
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 369
    move-result v6

    .line 370
    if-eqz v6, :cond_22

    .line 372
    const/4 v6, -0x1

    .line 373
    const-string v7, "androidx.compose.material3.FilledTonalIconToggleButton (IconButton.kt:554)"

    .line 375
    const v8, -0x1a0313b5

    .line 378
    invoke-static {v8, v5, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 381
    :cond_22
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 384
    move-result-object v6

    .line 385
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 387
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 390
    move-result-object v7

    .line 391
    if-ne v6, v7, :cond_23

    .line 393
    new-instance v6, Landroidx/compose/material3/vh;

    .line 395
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 398
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 401
    :cond_23
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 403
    invoke-static {v0, v3, v6, v4, v2}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 406
    move-result-object v13

    .line 407
    and-int/lit8 v2, v5, 0xe

    .line 409
    or-int v2, v2, p8

    .line 411
    and-int/lit8 v3, v5, 0x70

    .line 413
    or-int/2addr v2, v3

    .line 414
    and-int/lit16 v3, v5, 0x1c00

    .line 416
    or-int/2addr v2, v3

    .line 417
    const v3, 0xe000

    .line 420
    and-int/2addr v3, v5

    .line 421
    or-int/2addr v2, v3

    .line 422
    const/high16 v3, 0x70000

    .line 424
    and-int/2addr v3, v5

    .line 425
    or-int/2addr v2, v3

    .line 426
    shl-int/lit8 v3, v5, 0x3

    .line 428
    const/high16 v4, 0x1c00000

    .line 430
    and-int/2addr v4, v3

    .line 431
    or-int/2addr v2, v4

    .line 432
    const/high16 v4, 0xe000000

    .line 434
    and-int/2addr v3, v4

    .line 435
    or-int v21, v2, v3

    .line 437
    const/16 v17, 0x0

    .line 439
    move-object/from16 v19, p7

    .line 441
    move-object/from16 v20, v1

    .line 443
    invoke-static/range {v11 .. v21}, Landroidx/compose/material3/ei;->X(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 446
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_24

    .line 452
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 455
    :cond_24
    move-object v3, v0

    .line 456
    move v4, v14

    .line 457
    move-object v5, v15

    .line 458
    move-object/from16 v6, v16

    .line 460
    move-object/from16 v7, v18

    .line 462
    goto :goto_16

    .line 463
    :cond_25
    move-object/from16 v20, v1

    .line 465
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->E()V

    .line 468
    move-object v3, v4

    .line 469
    move v4, v6

    .line 470
    move-object v5, v7

    .line 471
    move-object v6, v8

    .line 472
    move-object v7, v15

    .line 473
    :goto_16
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 476
    move-result-object v11

    .line 477
    if-eqz v11, :cond_26

    .line 479
    new-instance v0, Landroidx/compose/material3/wh;

    .line 481
    move/from16 v1, p0

    .line 483
    move-object/from16 v2, p1

    .line 485
    move-object/from16 v8, p7

    .line 487
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/wh;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 490
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 492
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 495
    :cond_26
    return-void
.end method

.method private static final B(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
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

.method private static final C(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ei;->A(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static final D(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 18
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/material3/jh;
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
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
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
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/jh;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/ui/graphics/j5;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v8, p8

    .line 3
    const v0, 0x5438da46

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 18
    move-object/from16 v10, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    move-object/from16 v10, p0

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_4

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 50
    if-nez v4, :cond_3

    .line 52
    move-object/from16 v4, p1

    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 60
    const/16 v5, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 68
    if-eqz v5, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move/from16 v6, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 77
    if-nez v6, :cond_6

    .line 79
    move/from16 v6, p2

    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 87
    const/16 v7, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit16 v7, v8, 0xc00

    .line 95
    if-nez v7, :cond_b

    .line 97
    and-int/lit8 v7, p9, 0x8

    .line 99
    if-nez v7, :cond_9

    .line 101
    move-object/from16 v7, p3

    .line 103
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v9

    .line 107
    if-eqz v9, :cond_a

    .line 109
    const/16 v9, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move-object/from16 v7, p3

    .line 114
    :cond_a
    const/16 v9, 0x400

    .line 116
    :goto_6
    or-int/2addr v2, v9

    .line 117
    goto :goto_7

    .line 118
    :cond_b
    move-object/from16 v7, p3

    .line 120
    :goto_7
    and-int/lit8 v9, p9, 0x10

    .line 122
    if-eqz v9, :cond_d

    .line 124
    or-int/lit16 v2, v2, 0x6000

    .line 126
    :cond_c
    move-object/from16 v11, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v11, v8, 0x6000

    .line 131
    if-nez v11, :cond_c

    .line 133
    move-object/from16 v11, p4

    .line 135
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 138
    move-result v12

    .line 139
    if-eqz v12, :cond_e

    .line 141
    const/16 v12, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v12, 0x2000

    .line 146
    :goto_8
    or-int/2addr v2, v12

    .line 147
    :goto_9
    const/high16 v12, 0x30000

    .line 149
    and-int/2addr v12, v8

    .line 150
    if-nez v12, :cond_11

    .line 152
    and-int/lit8 v12, p9, 0x20

    .line 154
    if-nez v12, :cond_f

    .line 156
    move-object/from16 v12, p5

    .line 158
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_10

    .line 164
    const/high16 v13, 0x20000

    .line 166
    goto :goto_a

    .line 167
    :cond_f
    move-object/from16 v12, p5

    .line 169
    :cond_10
    const/high16 v13, 0x10000

    .line 171
    :goto_a
    or-int/2addr v2, v13

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    move-object/from16 v12, p5

    .line 175
    :goto_b
    and-int/lit8 v13, p9, 0x40

    .line 177
    const/high16 v14, 0x180000

    .line 179
    if-eqz v13, :cond_12

    .line 181
    or-int/2addr v2, v14

    .line 182
    move-object/from16 v15, p6

    .line 184
    goto :goto_d

    .line 185
    :cond_12
    and-int v13, v8, v14

    .line 187
    move-object/from16 v15, p6

    .line 189
    if-nez v13, :cond_14

    .line 191
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 194
    move-result v13

    .line 195
    if-eqz v13, :cond_13

    .line 197
    const/high16 v13, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_13
    const/high16 v13, 0x80000

    .line 202
    :goto_c
    or-int/2addr v2, v13

    .line 203
    :cond_14
    :goto_d
    const v13, 0x92493

    .line 206
    and-int/2addr v13, v2

    .line 207
    const v14, 0x92492

    .line 210
    const/16 v16, 0x1

    .line 212
    if-eq v13, v14, :cond_15

    .line 214
    move/from16 v13, v16

    .line 216
    goto :goto_e

    .line 217
    :cond_15
    const/4 v13, 0x0

    .line 218
    :goto_e
    and-int/lit8 v14, v2, 0x1

    .line 220
    invoke-interface {v1, v13, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 223
    move-result v13

    .line 224
    if-eqz v13, :cond_21

    .line 226
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 229
    and-int/lit8 v13, v8, 0x1

    .line 231
    const v14, -0x70001

    .line 234
    if-eqz v13, :cond_19

    .line 236
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 239
    move-result v13

    .line 240
    if-eqz v13, :cond_16

    .line 242
    goto :goto_10

    .line 243
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 246
    and-int/lit8 v3, p9, 0x8

    .line 248
    if-eqz v3, :cond_17

    .line 250
    and-int/lit16 v2, v2, -0x1c01

    .line 252
    :cond_17
    and-int/lit8 v3, p9, 0x20

    .line 254
    if-eqz v3, :cond_18

    .line 256
    and-int/2addr v2, v14

    .line 257
    :cond_18
    move-object v9, v4

    .line 258
    :goto_f
    move-object v13, v7

    .line 259
    move-object v14, v11

    .line 260
    move v11, v6

    .line 261
    goto :goto_12

    .line 262
    :cond_19
    :goto_10
    if-eqz v3, :cond_1a

    .line 264
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 266
    goto :goto_11

    .line 267
    :cond_1a
    move-object v3, v4

    .line 268
    :goto_11
    if-eqz v5, :cond_1b

    .line 270
    move/from16 v6, v16

    .line 272
    :cond_1b
    and-int/lit8 v4, p9, 0x8

    .line 274
    const/4 v5, 0x6

    .line 275
    if-eqz v4, :cond_1c

    .line 277
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 279
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->x(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;

    .line 282
    move-result-object v4

    .line 283
    and-int/lit16 v2, v2, -0x1c01

    .line 285
    move-object v7, v4

    .line 286
    :cond_1c
    if-eqz v9, :cond_1d

    .line 288
    const/4 v4, 0x0

    .line 289
    move-object v11, v4

    .line 290
    :cond_1d
    and-int/lit8 v4, p9, 0x20

    .line 292
    if-eqz v4, :cond_1e

    .line 294
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 296
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->w(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 299
    move-result-object v4

    .line 300
    and-int/2addr v2, v14

    .line 301
    move-object v9, v3

    .line 302
    move-object v12, v4

    .line 303
    goto :goto_f

    .line 304
    :cond_1e
    move-object v9, v3

    .line 305
    goto :goto_f

    .line 306
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 309
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 312
    move-result v3

    .line 313
    if-eqz v3, :cond_1f

    .line 315
    const/4 v3, -0x1

    .line 316
    const-string v4, "androidx.compose.material3.IconButton (IconButton.kt:151)"

    .line 318
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 321
    :cond_1f
    shr-int/lit8 v0, v2, 0x3

    .line 323
    and-int/lit8 v0, v0, 0xe

    .line 325
    shl-int/lit8 v3, v2, 0x3

    .line 327
    and-int/lit8 v4, v3, 0x70

    .line 329
    or-int/2addr v0, v4

    .line 330
    and-int/lit16 v4, v2, 0x380

    .line 332
    or-int/2addr v0, v4

    .line 333
    shr-int/lit8 v4, v2, 0x6

    .line 335
    and-int/lit16 v4, v4, 0x1c00

    .line 337
    or-int/2addr v0, v4

    .line 338
    const v4, 0xe000

    .line 341
    and-int/2addr v4, v3

    .line 342
    or-int/2addr v0, v4

    .line 343
    const/high16 v4, 0x70000

    .line 345
    and-int/2addr v3, v4

    .line 346
    or-int/2addr v0, v3

    .line 347
    const/high16 v3, 0x380000

    .line 349
    and-int/2addr v2, v3

    .line 350
    or-int v17, v0, v2

    .line 352
    move-object/from16 v16, v1

    .line 354
    invoke-static/range {v9 .. v17}, Landroidx/compose/material3/ei;->H(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 357
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_20

    .line 363
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 366
    :cond_20
    move-object v2, v9

    .line 367
    move v3, v11

    .line 368
    move-object v4, v13

    .line 369
    move-object v5, v14

    .line 370
    :goto_13
    move-object v6, v12

    .line 371
    goto :goto_14

    .line 372
    :cond_21
    move-object/from16 v16, v1

    .line 374
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->E()V

    .line 377
    move-object v2, v4

    .line 378
    move v3, v6

    .line 379
    move-object v4, v7

    .line 380
    move-object v5, v11

    .line 381
    goto :goto_13

    .line 382
    :goto_14
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 385
    move-result-object v10

    .line 386
    if-eqz v10, :cond_22

    .line 388
    new-instance v0, Landroidx/compose/material3/zh;

    .line 390
    move-object/from16 v1, p0

    .line 392
    move-object/from16 v7, p6

    .line 394
    move/from16 v9, p9

    .line 396
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/zh;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;II)V

    .line 399
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 401
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 404
    :cond_22
    return-void
.end method

.method public static final synthetic E(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 18
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use overload with `shape`"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "IconButton(onClick, modifier, enabled, colors, interactionSource, shape, content)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    move/from16 v7, p7

    .line 3
    const v0, -0x7cf1ad45

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v1, p8, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    or-int/lit8 v1, v7, 0x6

    .line 18
    move-object/from16 v8, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v1, v7, 0x6

    .line 23
    move-object/from16 v8, p0

    .line 25
    if-nez v1, :cond_2

    .line 27
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    const/4 v1, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v1, 0x2

    .line 36
    :goto_0
    or-int/2addr v1, v7

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v1, v7

    .line 39
    :goto_1
    and-int/lit8 v2, p8, 0x2

    .line 41
    if-eqz v2, :cond_4

    .line 43
    or-int/lit8 v1, v1, 0x30

    .line 45
    :cond_3
    move-object/from16 v3, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v3, v7, 0x30

    .line 50
    if-nez v3, :cond_3

    .line 52
    move-object/from16 v3, p1

    .line 54
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_5

    .line 60
    const/16 v4, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v4, 0x10

    .line 65
    :goto_2
    or-int/2addr v1, v4

    .line 66
    :goto_3
    and-int/lit8 v4, p8, 0x4

    .line 68
    if-eqz v4, :cond_7

    .line 70
    or-int/lit16 v1, v1, 0x180

    .line 72
    :cond_6
    move/from16 v5, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v5, v7, 0x180

    .line 77
    if-nez v5, :cond_6

    .line 79
    move/from16 v5, p2

    .line 81
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_8

    .line 87
    const/16 v6, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v6, 0x80

    .line 92
    :goto_4
    or-int/2addr v1, v6

    .line 93
    :goto_5
    and-int/lit16 v6, v7, 0xc00

    .line 95
    if-nez v6, :cond_b

    .line 97
    and-int/lit8 v6, p8, 0x8

    .line 99
    if-nez v6, :cond_9

    .line 101
    move-object/from16 v6, p3

    .line 103
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v9

    .line 107
    if-eqz v9, :cond_a

    .line 109
    const/16 v9, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move-object/from16 v6, p3

    .line 114
    :cond_a
    const/16 v9, 0x400

    .line 116
    :goto_6
    or-int/2addr v1, v9

    .line 117
    goto :goto_7

    .line 118
    :cond_b
    move-object/from16 v6, p3

    .line 120
    :goto_7
    and-int/lit8 v9, p8, 0x10

    .line 122
    if-eqz v9, :cond_d

    .line 124
    or-int/lit16 v1, v1, 0x6000

    .line 126
    :cond_c
    move-object/from16 v10, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v10, v7, 0x6000

    .line 131
    if-nez v10, :cond_c

    .line 133
    move-object/from16 v10, p4

    .line 135
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_e

    .line 141
    const/16 v11, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v11, 0x2000

    .line 146
    :goto_8
    or-int/2addr v1, v11

    .line 147
    :goto_9
    and-int/lit8 v11, p8, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v11, :cond_f

    .line 153
    or-int/2addr v1, v12

    .line 154
    move-object/from16 v14, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_f
    and-int v11, v7, v12

    .line 159
    move-object/from16 v14, p5

    .line 161
    if-nez v11, :cond_11

    .line 163
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 166
    move-result v11

    .line 167
    if-eqz v11, :cond_10

    .line 169
    const/high16 v11, 0x20000

    .line 171
    goto :goto_a

    .line 172
    :cond_10
    const/high16 v11, 0x10000

    .line 174
    :goto_a
    or-int/2addr v1, v11

    .line 175
    :cond_11
    :goto_b
    const v11, 0x12493

    .line 178
    and-int/2addr v11, v1

    .line 179
    const v12, 0x12492

    .line 182
    const/4 v13, 0x1

    .line 183
    if-eq v11, v12, :cond_12

    .line 185
    move v11, v13

    .line 186
    goto :goto_c

    .line 187
    :cond_12
    const/4 v11, 0x0

    .line 188
    :goto_c
    and-int/lit8 v12, v1, 0x1

    .line 190
    invoke-interface {v15, v11, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 193
    move-result v11

    .line 194
    if-eqz v11, :cond_1c

    .line 196
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 199
    and-int/lit8 v11, v7, 0x1

    .line 201
    const/4 v12, 0x6

    .line 202
    if-eqz v11, :cond_15

    .line 204
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 207
    move-result v11

    .line 208
    if-eqz v11, :cond_13

    .line 210
    goto :goto_d

    .line 211
    :cond_13
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 214
    and-int/lit8 v2, p8, 0x8

    .line 216
    if-eqz v2, :cond_14

    .line 218
    and-int/lit16 v1, v1, -0x1c01

    .line 220
    :cond_14
    move-object v9, v3

    .line 221
    move-object v11, v6

    .line 222
    move-object v4, v10

    .line 223
    move v10, v5

    .line 224
    goto :goto_12

    .line 225
    :cond_15
    :goto_d
    if-eqz v2, :cond_16

    .line 227
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 229
    goto :goto_e

    .line 230
    :cond_16
    move-object v2, v3

    .line 231
    :goto_e
    if-eqz v4, :cond_17

    .line 233
    goto :goto_f

    .line 234
    :cond_17
    move v13, v5

    .line 235
    :goto_f
    and-int/lit8 v3, p8, 0x8

    .line 237
    if-eqz v3, :cond_18

    .line 239
    sget-object v3, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 241
    invoke-virtual {v3, v15, v12}, Landroidx/compose/material3/kh;->x(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;

    .line 244
    move-result-object v3

    .line 245
    and-int/lit16 v1, v1, -0x1c01

    .line 247
    goto :goto_10

    .line 248
    :cond_18
    move-object v3, v6

    .line 249
    :goto_10
    if-eqz v9, :cond_19

    .line 251
    const/4 v4, 0x0

    .line 252
    move-object v9, v2

    .line 253
    move-object v11, v3

    .line 254
    :goto_11
    move v10, v13

    .line 255
    goto :goto_12

    .line 256
    :cond_19
    move-object v9, v2

    .line 257
    move-object v11, v3

    .line 258
    move-object v4, v10

    .line 259
    goto :goto_11

    .line 260
    :goto_12
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    .line 263
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 266
    move-result v2

    .line 267
    if-eqz v2, :cond_1a

    .line 269
    const/4 v2, -0x1

    .line 270
    const-string v3, "androidx.compose.material3.IconButton (IconButton.kt:93)"

    .line 272
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 275
    :cond_1a
    sget-object v0, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 277
    invoke-virtual {v0, v15, v12}, Landroidx/compose/material3/kh;->w(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 280
    move-result-object v13

    .line 281
    const v0, 0xfffe

    .line 284
    and-int/2addr v0, v1

    .line 285
    shl-int/lit8 v1, v1, 0x3

    .line 287
    const/high16 v2, 0x380000

    .line 289
    and-int/2addr v1, v2

    .line 290
    or-int v16, v0, v1

    .line 292
    const/16 v17, 0x0

    .line 294
    move-object v12, v4

    .line 295
    invoke-static/range {v8 .. v17}, Landroidx/compose/material3/ei;->D(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 298
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 301
    move-result v0

    .line 302
    if-eqz v0, :cond_1b

    .line 304
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 307
    :cond_1b
    move-object v2, v9

    .line 308
    move v3, v10

    .line 309
    move-object v4, v11

    .line 310
    move-object v5, v12

    .line 311
    goto :goto_13

    .line 312
    :cond_1c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 315
    move-object v2, v3

    .line 316
    move v3, v5

    .line 317
    move-object v4, v6

    .line 318
    move-object v5, v10

    .line 319
    :goto_13
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 322
    move-result-object v9

    .line 323
    if-eqz v9, :cond_1d

    .line 325
    new-instance v0, Landroidx/compose/material3/di;

    .line 327
    move-object/from16 v1, p0

    .line 329
    move-object/from16 v6, p5

    .line 331
    move/from16 v8, p8

    .line 333
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/di;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 336
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 338
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 341
    :cond_1d
    return-void
.end method

.method private static final F(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v8

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/ei;->E(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final G(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/ei;->D(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final H(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 23
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/jh;",
            "Landroidx/compose/foundation/interaction/j;",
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
    move/from16 v3, p2

    .line 3
    move-object/from16 v9, p3

    .line 5
    move-object/from16 v10, p4

    .line 7
    move-object/from16 v11, p5

    .line 9
    move-object/from16 v12, p6

    .line 11
    move/from16 v13, p8

    .line 13
    const v0, -0x439bfd92

    .line 16
    move-object/from16 v1, p7

    .line 18
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v14

    .line 22
    and-int/lit8 v1, v13, 0x6

    .line 24
    move-object/from16 v15, p0

    .line 26
    if-nez v1, :cond_1

    .line 28
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 34
    const/4 v1, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x2

    .line 37
    :goto_0
    or-int/2addr v1, v13

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v1, v13

    .line 40
    :goto_1
    and-int/lit8 v2, v13, 0x30

    .line 42
    if-nez v2, :cond_3

    .line 44
    move-object/from16 v2, p1

    .line 46
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_2

    .line 52
    const/16 v4, 0x20

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v4, 0x10

    .line 57
    :goto_2
    or-int/2addr v1, v4

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    move-object/from16 v2, p1

    .line 61
    :goto_3
    and-int/lit16 v4, v13, 0x180

    .line 63
    if-nez v4, :cond_5

    .line 65
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_4

    .line 71
    const/16 v4, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_4
    const/16 v4, 0x80

    .line 76
    :goto_4
    or-int/2addr v1, v4

    .line 77
    :cond_5
    and-int/lit16 v4, v13, 0xc00

    .line 79
    if-nez v4, :cond_7

    .line 81
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_6

    .line 87
    const/16 v4, 0x800

    .line 89
    goto :goto_5

    .line 90
    :cond_6
    const/16 v4, 0x400

    .line 92
    :goto_5
    or-int/2addr v1, v4

    .line 93
    :cond_7
    and-int/lit16 v4, v13, 0x6000

    .line 95
    if-nez v4, :cond_9

    .line 97
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_8

    .line 103
    const/16 v4, 0x4000

    .line 105
    goto :goto_6

    .line 106
    :cond_8
    const/16 v4, 0x2000

    .line 108
    :goto_6
    or-int/2addr v1, v4

    .line 109
    :cond_9
    const/high16 v4, 0x30000

    .line 111
    and-int/2addr v4, v13

    .line 112
    if-nez v4, :cond_b

    .line 114
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_a

    .line 120
    const/high16 v4, 0x20000

    .line 122
    goto :goto_7

    .line 123
    :cond_a
    const/high16 v4, 0x10000

    .line 125
    :goto_7
    or-int/2addr v1, v4

    .line 126
    :cond_b
    const/high16 v4, 0x180000

    .line 128
    and-int/2addr v4, v13

    .line 129
    if-nez v4, :cond_d

    .line 131
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 134
    move-result v4

    .line 135
    if-eqz v4, :cond_c

    .line 137
    const/high16 v4, 0x100000

    .line 139
    goto :goto_8

    .line 140
    :cond_c
    const/high16 v4, 0x80000

    .line 142
    :goto_8
    or-int/2addr v1, v4

    .line 143
    :cond_d
    const v4, 0x92493

    .line 146
    and-int/2addr v4, v1

    .line 147
    const/4 v5, 0x1

    .line 148
    const v6, 0x92492

    .line 151
    const/4 v7, 0x0

    .line 152
    if-eq v4, v6, :cond_e

    .line 154
    move v4, v5

    .line 155
    goto :goto_9

    .line 156
    :cond_e
    move v4, v7

    .line 157
    :goto_9
    and-int/lit8 v6, v1, 0x1

    .line 159
    invoke-interface {v14, v4, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 162
    move-result v4

    .line 163
    if-eqz v4, :cond_16

    .line 165
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_f

    .line 171
    const/4 v4, -0x1

    .line 172
    const-string v6, "androidx.compose.material3.IconButtonImpl (IconButton.kt:171)"

    .line 174
    invoke-static {v0, v1, v4, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 177
    :cond_f
    if-nez v11, :cond_11

    .line 179
    const v0, 0x3a3c87ed

    .line 182
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 185
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 188
    move-result-object v0

    .line 189
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 191
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 194
    move-result-object v4

    .line 195
    if-ne v0, v4, :cond_10

    .line 197
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 200
    move-result-object v0

    .line 201
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 204
    :cond_10
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    .line 206
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 209
    goto :goto_a

    .line 210
    :cond_11
    const v0, 0x336d4c2a

    .line 213
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 216
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 219
    move-object v0, v11

    .line 220
    :goto_a
    invoke-static {v15}, Landroidx/compose/material3/xi;->j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 223
    move-result-object v4

    .line 224
    sget-object v6, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 226
    const/4 v8, 0x0

    .line 227
    move-object/from16 v16, v0

    .line 229
    move/from16 p7, v1

    .line 231
    invoke-static {v6, v7, v5, v8}, Landroidx/compose/material3/kh;->S(Landroidx/compose/material3/kh;IILjava/lang/Object;)J

    .line 234
    move-result-wide v0

    .line 235
    invoke-static {v4, v0, v1}, Landroidx/compose/foundation/layout/u9;->x(Landroidx/compose/ui/g0;J)Landroidx/compose/ui/g0;

    .line 238
    move-result-object v0

    .line 239
    invoke-static {v0, v9}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {v10, v3}, Landroidx/compose/material3/jh;->a(Z)J

    .line 246
    move-result-wide v5

    .line 247
    invoke-static {v0, v5, v6, v9}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 250
    move-result-object v0

    .line 251
    sget-object v4, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 253
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    invoke-static {}, Landroidx/compose/ui/semantics/n;->a()I

    .line 259
    move-result v4

    .line 260
    const/16 v18, 0x0

    .line 262
    const-wide/16 v19, 0x0

    .line 264
    const/16 v17, 0x0

    .line 266
    const/16 v21, 0x7

    .line 268
    const/16 v22, 0x0

    .line 270
    invoke-static/range {v17 .. v22}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 273
    move-result-object v5

    .line 274
    invoke-static {v4}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 277
    move-result-object v4

    .line 278
    move-object v6, v8

    .line 279
    const/4 v8, 0x0

    .line 280
    move-object v2, v5

    .line 281
    move-object v5, v4

    .line 282
    const/4 v4, 0x0

    .line 283
    move/from16 v17, v7

    .line 285
    const/16 v7, 0x8

    .line 287
    move-object v11, v6

    .line 288
    move-object/from16 v1, v16

    .line 290
    const/4 v9, 0x1

    .line 291
    move-object/from16 v6, p1

    .line 293
    move/from16 v16, p7

    .line 295
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/a2;->o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 298
    move-result-object v0

    .line 299
    invoke-static {v0, v11, v9, v11}, Landroidx/compose/material3/internal/n1;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 302
    move-result-object v0

    .line 303
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 305
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 308
    move-result-object v1

    .line 309
    const/4 v2, 0x0

    .line 310
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 313
    move-result-object v1

    .line 314
    invoke-static {v14, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 317
    move-result v2

    .line 318
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 321
    move-result-object v4

    .line 322
    invoke-static {v14, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 325
    move-result-object v0

    .line 326
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 328
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 331
    move-result-object v6

    .line 332
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 335
    move-result-object v7

    .line 336
    if-eqz v7, :cond_15

    .line 338
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->A()V

    .line 341
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 344
    move-result v7

    .line 345
    if-eqz v7, :cond_12

    .line 347
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 350
    goto :goto_b

    .line 351
    :cond_12
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->v()V

    .line 354
    :goto_b
    invoke-static {v5, v14, v1, v14, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 361
    move-result v4

    .line 362
    if-nez v4, :cond_13

    .line 364
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 367
    move-result-object v4

    .line 368
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 371
    move-result-object v6

    .line 372
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 375
    move-result v4

    .line 376
    if-nez v4, :cond_14

    .line 378
    :cond_13
    invoke-static {v2, v14, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 381
    :cond_14
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 384
    move-result-object v1

    .line 385
    invoke-static {v14, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 388
    invoke-virtual {v10, v3}, Landroidx/compose/material3/jh;->b(Z)J

    .line 391
    move-result-wide v0

    .line 392
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 395
    move-result-object v2

    .line 396
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 399
    move-result-object v0

    .line 400
    invoke-virtual {v2, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 403
    move-result-object v0

    .line 404
    sget v1, Landroidx/compose/runtime/h6;->i:I

    .line 406
    shr-int/lit8 v2, v16, 0xf

    .line 408
    and-int/lit8 v2, v2, 0x70

    .line 410
    or-int/2addr v1, v2

    .line 411
    invoke-static {v0, v12, v14, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 414
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->y()V

    .line 417
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 420
    move-result v0

    .line 421
    if-eqz v0, :cond_17

    .line 423
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 426
    goto :goto_c

    .line 427
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 430
    throw v11

    .line 431
    :cond_16
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 434
    :cond_17
    :goto_c
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 437
    move-result-object v9

    .line 438
    if-eqz v9, :cond_18

    .line 440
    new-instance v0, Landroidx/compose/material3/lh;

    .line 442
    move-object/from16 v2, p1

    .line 444
    move-object/from16 v4, p3

    .line 446
    move-object/from16 v6, p5

    .line 448
    move-object v5, v10

    .line 449
    move-object v7, v12

    .line 450
    move v8, v13

    .line 451
    move-object v1, v15

    .line 452
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/lh;-><init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;I)V

    .line 455
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 457
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 460
    :cond_18
    return-void
.end method

.method private static final I(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 15
    move-object/from16 v8, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/ei;->H(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method public static final J(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/oi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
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
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/oi;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/ui/graphics/j5;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v9, p9

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, -0x3d79f235

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 20
    move/from16 v11, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 25
    move/from16 v11, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v12, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 52
    move-object/from16 v12, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v10, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v9, 0x180

    .line 79
    if-nez v4, :cond_6

    .line 81
    move-object/from16 v4, p2

    .line 83
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 89
    const/16 v5, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v10, 0x8

    .line 97
    if-eqz v5, :cond_a

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    :cond_9
    move/from16 v6, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v6, v9, 0xc00

    .line 106
    if-nez v6, :cond_9

    .line 108
    move/from16 v6, p3

    .line 110
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_b

    .line 116
    const/16 v7, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v7, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v7

    .line 122
    :goto_7
    and-int/lit16 v7, v9, 0x6000

    .line 124
    if-nez v7, :cond_e

    .line 126
    and-int/lit8 v7, v10, 0x10

    .line 128
    if-nez v7, :cond_c

    .line 130
    move-object/from16 v7, p4

    .line 132
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v8

    .line 136
    if-eqz v8, :cond_d

    .line 138
    const/16 v8, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v7, p4

    .line 143
    :cond_d
    const/16 v8, 0x2000

    .line 145
    :goto_8
    or-int/2addr v2, v8

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v7, p4

    .line 149
    :goto_9
    and-int/lit8 v8, v10, 0x20

    .line 151
    const/high16 v13, 0x30000

    .line 153
    if-eqz v8, :cond_10

    .line 155
    or-int/2addr v2, v13

    .line 156
    :cond_f
    move-object/from16 v13, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v13, v9

    .line 160
    if-nez v13, :cond_f

    .line 162
    move-object/from16 v13, p5

    .line 164
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_11

    .line 170
    const/high16 v14, 0x20000

    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v14, 0x10000

    .line 175
    :goto_a
    or-int/2addr v2, v14

    .line 176
    :goto_b
    const/high16 v14, 0x180000

    .line 178
    and-int/2addr v14, v9

    .line 179
    if-nez v14, :cond_14

    .line 181
    and-int/lit8 v14, v10, 0x40

    .line 183
    if-nez v14, :cond_12

    .line 185
    move-object/from16 v14, p6

    .line 187
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 190
    move-result v15

    .line 191
    if-eqz v15, :cond_13

    .line 193
    const/high16 v15, 0x100000

    .line 195
    goto :goto_c

    .line 196
    :cond_12
    move-object/from16 v14, p6

    .line 198
    :cond_13
    const/high16 v15, 0x80000

    .line 200
    :goto_c
    or-int/2addr v2, v15

    .line 201
    goto :goto_d

    .line 202
    :cond_14
    move-object/from16 v14, p6

    .line 204
    :goto_d
    and-int/lit16 v15, v10, 0x80

    .line 206
    const/high16 v16, 0xc00000

    .line 208
    if-eqz v15, :cond_16

    .line 210
    or-int v2, v2, v16

    .line 212
    :cond_15
    move-object/from16 v15, p7

    .line 214
    goto :goto_f

    .line 215
    :cond_16
    and-int v15, v9, v16

    .line 217
    if-nez v15, :cond_15

    .line 219
    move-object/from16 v15, p7

    .line 221
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 224
    move-result v16

    .line 225
    if-eqz v16, :cond_17

    .line 227
    const/high16 v16, 0x800000

    .line 229
    goto :goto_e

    .line 230
    :cond_17
    const/high16 v16, 0x400000

    .line 232
    :goto_e
    or-int v2, v2, v16

    .line 234
    :goto_f
    const v16, 0x492493

    .line 237
    and-int v0, v2, v16

    .line 239
    move/from16 p8, v2

    .line 241
    const v2, 0x492492

    .line 244
    const/16 v16, 0x1

    .line 246
    if-eq v0, v2, :cond_18

    .line 248
    move/from16 v0, v16

    .line 250
    goto :goto_10

    .line 251
    :cond_18
    const/4 v0, 0x0

    .line 252
    :goto_10
    and-int/lit8 v2, p8, 0x1

    .line 254
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_24

    .line 260
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 263
    and-int/lit8 v0, v9, 0x1

    .line 265
    const v2, -0x380001

    .line 268
    const v18, -0xe001

    .line 271
    if-eqz v0, :cond_1c

    .line 273
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_19

    .line 279
    goto :goto_13

    .line 280
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 283
    and-int/lit8 v0, v10, 0x10

    .line 285
    if-eqz v0, :cond_1a

    .line 287
    and-int v0, p8, v18

    .line 289
    goto :goto_11

    .line 290
    :cond_1a
    move/from16 v0, p8

    .line 292
    :goto_11
    and-int/lit8 v3, v10, 0x40

    .line 294
    if-eqz v3, :cond_1b

    .line 296
    and-int/2addr v0, v2

    .line 297
    :cond_1b
    move-object v15, v7

    .line 298
    move-object/from16 v16, v13

    .line 300
    move-object/from16 v17, v14

    .line 302
    const v2, -0x3d79f235

    .line 305
    move-object v13, v4

    .line 306
    :goto_12
    move v14, v6

    .line 307
    goto :goto_16

    .line 308
    :cond_1c
    :goto_13
    if-eqz v3, :cond_1d

    .line 310
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 312
    goto :goto_14

    .line 313
    :cond_1d
    move-object v0, v4

    .line 314
    :goto_14
    if-eqz v5, :cond_1e

    .line 316
    move/from16 v6, v16

    .line 318
    :cond_1e
    and-int/lit8 v3, v10, 0x10

    .line 320
    const/4 v4, 0x6

    .line 321
    if-eqz v3, :cond_1f

    .line 323
    sget-object v3, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 325
    invoke-virtual {v3, v1, v4}, Landroidx/compose/material3/kh;->B(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;

    .line 328
    move-result-object v3

    .line 329
    and-int v5, p8, v18

    .line 331
    move-object v7, v3

    .line 332
    goto :goto_15

    .line 333
    :cond_1f
    move/from16 v5, p8

    .line 335
    :goto_15
    if-eqz v8, :cond_20

    .line 337
    const/4 v3, 0x0

    .line 338
    move-object v13, v3

    .line 339
    :cond_20
    and-int/lit8 v3, v10, 0x40

    .line 341
    if-eqz v3, :cond_21

    .line 343
    sget-object v3, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 345
    invoke-virtual {v3, v1, v4}, Landroidx/compose/material3/kh;->w(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 348
    move-result-object v3

    .line 349
    and-int/2addr v2, v5

    .line 350
    move-object/from16 v17, v3

    .line 352
    move v14, v6

    .line 353
    move-object v15, v7

    .line 354
    move-object/from16 v16, v13

    .line 356
    move-object v13, v0

    .line 357
    move v0, v2

    .line 358
    const v2, -0x3d79f235

    .line 361
    goto :goto_16

    .line 362
    :cond_21
    move-object v15, v7

    .line 363
    move-object/from16 v16, v13

    .line 365
    move-object/from16 v17, v14

    .line 367
    const v2, -0x3d79f235

    .line 370
    move-object v13, v0

    .line 371
    move v0, v5

    .line 372
    goto :goto_12

    .line 373
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 376
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 379
    move-result v3

    .line 380
    if-eqz v3, :cond_22

    .line 382
    const/4 v3, -0x1

    .line 383
    const-string v4, "androidx.compose.material3.IconToggleButton (IconButton.kt:299)"

    .line 385
    invoke-static {v2, v0, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 388
    :cond_22
    const v2, 0x1fffffe

    .line 391
    and-int v20, v0, v2

    .line 393
    const/16 v21, 0x0

    .line 395
    move-object/from16 v18, p7

    .line 397
    move-object/from16 v19, v1

    .line 399
    invoke-static/range {v11 .. v21}, Landroidx/compose/material3/ei;->N(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 402
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 405
    move-result v0

    .line 406
    if-eqz v0, :cond_23

    .line 408
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 411
    :cond_23
    move-object v3, v13

    .line 412
    move v4, v14

    .line 413
    move-object v5, v15

    .line 414
    move-object/from16 v6, v16

    .line 416
    move-object/from16 v7, v17

    .line 418
    goto :goto_17

    .line 419
    :cond_24
    move-object/from16 v19, v1

    .line 421
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 424
    move-object v3, v4

    .line 425
    move v4, v6

    .line 426
    move-object v5, v7

    .line 427
    move-object v6, v13

    .line 428
    move-object v7, v14

    .line 429
    :goto_17
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 432
    move-result-object v11

    .line 433
    if-eqz v11, :cond_25

    .line 435
    new-instance v0, Landroidx/compose/material3/rh;

    .line 437
    move/from16 v1, p0

    .line 439
    move-object/from16 v2, p1

    .line 441
    move-object/from16 v8, p7

    .line 443
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/rh;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;II)V

    .line 446
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 448
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 451
    :cond_25
    return-void
.end method

.method public static final synthetic K(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use overload with `shape`"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "IconToggleButton(checked, onCheckedChange, modifier, enabled, colors, interactionSource, shape, content)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, -0x4dea3200

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 18
    move/from16 v9, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    move/from16 v9, p0

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_3

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    move-object/from16 v10, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v8, 0x30

    .line 50
    move-object/from16 v10, p1

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const/16 v3, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, p9, 0x4

    .line 68
    if-eqz v3, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v8, 0x180

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p2

    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 87
    const/16 v5, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p9, 0x8

    .line 95
    if-eqz v5, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 99
    :cond_9
    move/from16 v6, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v8, 0xc00

    .line 104
    if-nez v6, :cond_9

    .line 106
    move/from16 v6, p3

    .line 108
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_b

    .line 114
    const/16 v7, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v7, 0x400

    .line 119
    :goto_6
    or-int/2addr v2, v7

    .line 120
    :goto_7
    and-int/lit16 v7, v8, 0x6000

    .line 122
    if-nez v7, :cond_e

    .line 124
    and-int/lit8 v7, p9, 0x10

    .line 126
    if-nez v7, :cond_c

    .line 128
    move-object/from16 v7, p4

    .line 130
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v11

    .line 134
    if-eqz v11, :cond_d

    .line 136
    const/16 v11, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v7, p4

    .line 141
    :cond_d
    const/16 v11, 0x2000

    .line 143
    :goto_8
    or-int/2addr v2, v11

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v7, p4

    .line 147
    :goto_9
    and-int/lit8 v11, p9, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v11, :cond_10

    .line 153
    or-int/2addr v2, v12

    .line 154
    :cond_f
    move-object/from16 v12, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v12, v8

    .line 158
    if-nez v12, :cond_f

    .line 160
    move-object/from16 v12, p5

    .line 162
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 165
    move-result v13

    .line 166
    if-eqz v13, :cond_11

    .line 168
    const/high16 v13, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v13, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v13

    .line 174
    :goto_b
    and-int/lit8 v13, p9, 0x40

    .line 176
    const/high16 v14, 0x180000

    .line 178
    if-eqz v13, :cond_13

    .line 180
    or-int/2addr v2, v14

    .line 181
    :cond_12
    move-object/from16 v13, p6

    .line 183
    goto :goto_d

    .line 184
    :cond_13
    and-int v13, v8, v14

    .line 186
    if-nez v13, :cond_12

    .line 188
    move-object/from16 v13, p6

    .line 190
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 193
    move-result v14

    .line 194
    if-eqz v14, :cond_14

    .line 196
    const/high16 v14, 0x100000

    .line 198
    goto :goto_c

    .line 199
    :cond_14
    const/high16 v14, 0x80000

    .line 201
    :goto_c
    or-int/2addr v2, v14

    .line 202
    :goto_d
    const v14, 0x92493

    .line 205
    and-int/2addr v14, v2

    .line 206
    const v15, 0x92492

    .line 209
    const/16 v16, 0x1

    .line 211
    if-eq v14, v15, :cond_15

    .line 213
    move/from16 v14, v16

    .line 215
    goto :goto_e

    .line 216
    :cond_15
    const/4 v14, 0x0

    .line 217
    :goto_e
    and-int/lit8 v15, v2, 0x1

    .line 219
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 222
    move-result v14

    .line 223
    if-eqz v14, :cond_1f

    .line 225
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 228
    and-int/lit8 v14, v8, 0x1

    .line 230
    const/4 v15, 0x6

    .line 231
    const v17, -0xe001

    .line 234
    if-eqz v14, :cond_18

    .line 236
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 239
    move-result v14

    .line 240
    if-eqz v14, :cond_16

    .line 242
    goto :goto_10

    .line 243
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 246
    and-int/lit8 v3, p9, 0x10

    .line 248
    if-eqz v3, :cond_17

    .line 250
    and-int v2, v2, v17

    .line 252
    :cond_17
    move-object v11, v4

    .line 253
    :goto_f
    move-object v13, v7

    .line 254
    move-object v14, v12

    .line 255
    move v12, v6

    .line 256
    goto :goto_12

    .line 257
    :cond_18
    :goto_10
    if-eqz v3, :cond_19

    .line 259
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 261
    goto :goto_11

    .line 262
    :cond_19
    move-object v3, v4

    .line 263
    :goto_11
    if-eqz v5, :cond_1a

    .line 265
    move/from16 v6, v16

    .line 267
    :cond_1a
    and-int/lit8 v4, p9, 0x10

    .line 269
    if-eqz v4, :cond_1b

    .line 271
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 273
    invoke-virtual {v4, v1, v15}, Landroidx/compose/material3/kh;->B(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;

    .line 276
    move-result-object v4

    .line 277
    and-int v2, v2, v17

    .line 279
    move-object v7, v4

    .line 280
    :cond_1b
    if-eqz v11, :cond_1c

    .line 282
    const/4 v4, 0x0

    .line 283
    move-object v11, v3

    .line 284
    move-object v14, v4

    .line 285
    move v12, v6

    .line 286
    move-object v13, v7

    .line 287
    goto :goto_12

    .line 288
    :cond_1c
    move-object v11, v3

    .line 289
    goto :goto_f

    .line 290
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 293
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 296
    move-result v3

    .line 297
    if-eqz v3, :cond_1d

    .line 299
    const/4 v3, -0x1

    .line 300
    const-string v4, "androidx.compose.material3.IconToggleButton (IconButton.kt:243)"

    .line 302
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 305
    :cond_1d
    sget-object v0, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 307
    invoke-virtual {v0, v1, v15}, Landroidx/compose/material3/kh;->w(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 310
    move-result-object v15

    .line 311
    const v0, 0x7fffe

    .line 314
    and-int/2addr v0, v2

    .line 315
    shl-int/lit8 v2, v2, 0x3

    .line 317
    const/high16 v3, 0x1c00000

    .line 319
    and-int/2addr v2, v3

    .line 320
    or-int v18, v0, v2

    .line 322
    const/16 v19, 0x0

    .line 324
    move-object/from16 v16, p6

    .line 326
    move-object/from16 v17, v1

    .line 328
    invoke-static/range {v9 .. v19}, Landroidx/compose/material3/ei;->J(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 331
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 334
    move-result v0

    .line 335
    if-eqz v0, :cond_1e

    .line 337
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 340
    :cond_1e
    move-object v3, v11

    .line 341
    move v4, v12

    .line 342
    move-object v5, v13

    .line 343
    move-object v6, v14

    .line 344
    goto :goto_13

    .line 345
    :cond_1f
    move-object/from16 v17, v1

    .line 347
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 350
    move-object v3, v4

    .line 351
    move v4, v6

    .line 352
    move-object v5, v7

    .line 353
    move-object v6, v12

    .line 354
    :goto_13
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 357
    move-result-object v10

    .line 358
    if-eqz v10, :cond_20

    .line 360
    new-instance v0, Landroidx/compose/material3/sh;

    .line 362
    move/from16 v1, p0

    .line 364
    move-object/from16 v2, p1

    .line 366
    move-object/from16 v7, p6

    .line 368
    move/from16 v9, p9

    .line 370
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/sh;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 373
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 375
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 378
    :cond_20
    return-void
.end method

.method private static final L(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/ei;->K(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final M(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ei;->J(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final N(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/oi;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/ui/graphics/j5;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v1, p0

    .line 3
    move-object/from16 v8, p7

    .line 5
    move/from16 v9, p9

    .line 7
    move/from16 v10, p10

    .line 9
    const v0, 0x66cd858b

    .line 12
    move-object/from16 v2, p8

    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v7

    .line 18
    and-int/lit8 v2, v10, 0x1

    .line 20
    if-eqz v2, :cond_0

    .line 22
    or-int/lit8 v2, v9, 0x6

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v6, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 52
    move-object/from16 v6, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v10, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v9, 0x180

    .line 79
    if-nez v4, :cond_6

    .line 81
    move-object/from16 v4, p2

    .line 83
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 89
    const/16 v5, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v10, 0x8

    .line 97
    if-eqz v5, :cond_a

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    :cond_9
    move/from16 v11, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v11, v9, 0xc00

    .line 106
    if-nez v11, :cond_9

    .line 108
    move/from16 v11, p3

    .line 110
    invoke-interface {v7, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v12

    .line 114
    if-eqz v12, :cond_b

    .line 116
    const/16 v12, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v12, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v12

    .line 122
    :goto_7
    and-int/lit16 v12, v9, 0x6000

    .line 124
    if-nez v12, :cond_e

    .line 126
    and-int/lit8 v12, v10, 0x10

    .line 128
    if-nez v12, :cond_c

    .line 130
    move-object/from16 v12, p4

    .line 132
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v13

    .line 136
    if-eqz v13, :cond_d

    .line 138
    const/16 v13, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v12, p4

    .line 143
    :cond_d
    const/16 v13, 0x2000

    .line 145
    :goto_8
    or-int/2addr v2, v13

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v12, p4

    .line 149
    :goto_9
    and-int/lit8 v13, v10, 0x20

    .line 151
    const/high16 v14, 0x30000

    .line 153
    if-eqz v13, :cond_10

    .line 155
    or-int/2addr v2, v14

    .line 156
    :cond_f
    move-object/from16 v14, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v14, v9

    .line 160
    if-nez v14, :cond_f

    .line 162
    move-object/from16 v14, p5

    .line 164
    invoke-interface {v7, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 167
    move-result v15

    .line 168
    if-eqz v15, :cond_11

    .line 170
    const/high16 v15, 0x20000

    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v15, 0x10000

    .line 175
    :goto_a
    or-int/2addr v2, v15

    .line 176
    :goto_b
    const/high16 v15, 0x180000

    .line 178
    and-int/2addr v15, v9

    .line 179
    if-nez v15, :cond_14

    .line 181
    and-int/lit8 v15, v10, 0x40

    .line 183
    if-nez v15, :cond_12

    .line 185
    move-object/from16 v15, p6

    .line 187
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 190
    move-result v16

    .line 191
    if-eqz v16, :cond_13

    .line 193
    const/high16 v16, 0x100000

    .line 195
    goto :goto_c

    .line 196
    :cond_12
    move-object/from16 v15, p6

    .line 198
    :cond_13
    const/high16 v16, 0x80000

    .line 200
    :goto_c
    or-int v2, v2, v16

    .line 202
    goto :goto_d

    .line 203
    :cond_14
    move-object/from16 v15, p6

    .line 205
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 207
    const/high16 v17, 0xc00000

    .line 209
    if-eqz v0, :cond_15

    .line 211
    or-int v2, v2, v17

    .line 213
    goto :goto_f

    .line 214
    :cond_15
    and-int v0, v9, v17

    .line 216
    if-nez v0, :cond_17

    .line 218
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_16

    .line 224
    const/high16 v0, 0x800000

    .line 226
    goto :goto_e

    .line 227
    :cond_16
    const/high16 v0, 0x400000

    .line 229
    :goto_e
    or-int/2addr v2, v0

    .line 230
    :cond_17
    :goto_f
    const v0, 0x492493

    .line 233
    and-int/2addr v0, v2

    .line 234
    move/from16 p8, v2

    .line 236
    const v2, 0x492492

    .line 239
    const/4 v9, 0x0

    .line 240
    if-eq v0, v2, :cond_18

    .line 242
    const/4 v0, 0x1

    .line 243
    goto :goto_10

    .line 244
    :cond_18
    move v0, v9

    .line 245
    :goto_10
    and-int/lit8 v2, p8, 0x1

    .line 247
    invoke-interface {v7, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_2a

    .line 253
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u0()V

    .line 256
    and-int/lit8 v0, p9, 0x1

    .line 258
    const/4 v2, 0x0

    .line 259
    const v18, -0x380001

    .line 262
    const v19, -0xe001

    .line 265
    if-eqz v0, :cond_1c

    .line 267
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->H()Z

    .line 270
    move-result v0

    .line 271
    if-eqz v0, :cond_19

    .line 273
    goto :goto_12

    .line 274
    :cond_19
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 277
    and-int/lit8 v0, v10, 0x10

    .line 279
    if-eqz v0, :cond_1a

    .line 281
    and-int v0, p8, v19

    .line 283
    goto :goto_11

    .line 284
    :cond_1a
    move/from16 v0, p8

    .line 286
    :goto_11
    and-int/lit8 v3, v10, 0x40

    .line 288
    if-eqz v3, :cond_1b

    .line 290
    and-int v0, v0, v18

    .line 292
    :cond_1b
    move v13, v11

    .line 293
    move-object v11, v4

    .line 294
    move v4, v13

    .line 295
    move v13, v0

    .line 296
    goto :goto_16

    .line 297
    :cond_1c
    :goto_12
    if-eqz v3, :cond_1d

    .line 299
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 301
    goto :goto_13

    .line 302
    :cond_1d
    move-object v0, v4

    .line 303
    :goto_13
    if-eqz v5, :cond_1e

    .line 305
    const/4 v11, 0x1

    .line 306
    :cond_1e
    and-int/lit8 v3, v10, 0x10

    .line 308
    const/4 v4, 0x6

    .line 309
    if-eqz v3, :cond_1f

    .line 311
    sget-object v3, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 313
    invoke-virtual {v3, v7, v4}, Landroidx/compose/material3/kh;->D(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;

    .line 316
    move-result-object v3

    .line 317
    and-int v5, p8, v19

    .line 319
    move-object v12, v3

    .line 320
    goto :goto_14

    .line 321
    :cond_1f
    move/from16 v5, p8

    .line 323
    :goto_14
    if-eqz v13, :cond_20

    .line 325
    move-object v14, v2

    .line 326
    :cond_20
    and-int/lit8 v3, v10, 0x40

    .line 328
    if-eqz v3, :cond_21

    .line 330
    sget-object v3, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 332
    invoke-virtual {v3, v7, v4}, Landroidx/compose/material3/kh;->w(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 335
    move-result-object v3

    .line 336
    and-int v4, v5, v18

    .line 338
    move-object v15, v3

    .line 339
    move v13, v4

    .line 340
    :goto_15
    move v4, v11

    .line 341
    move-object v11, v0

    .line 342
    goto :goto_16

    .line 343
    :cond_21
    move v13, v5

    .line 344
    goto :goto_15

    .line 345
    :goto_16
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->i0()V

    .line 348
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_22

    .line 354
    const/4 v0, -0x1

    .line 355
    const-string v3, "androidx.compose.material3.IconToggleButtonImpl (IconButton.kt:320)"

    .line 357
    const v5, 0x66cd858b

    .line 360
    invoke-static {v5, v13, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 363
    :cond_22
    if-nez v14, :cond_24

    .line 365
    const v0, 0x46cf05b0

    .line 368
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 371
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 374
    move-result-object v0

    .line 375
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 377
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 380
    move-result-object v3

    .line 381
    if-ne v0, v3, :cond_23

    .line 383
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 386
    move-result-object v0

    .line 387
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 390
    :cond_23
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    .line 392
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 395
    goto :goto_17

    .line 396
    :cond_24
    const v0, -0x167d75f9

    .line 399
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 402
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 405
    move-object v0, v14

    .line 406
    :goto_17
    invoke-static {v11}, Landroidx/compose/material3/xi;->j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 409
    move-result-object v3

    .line 410
    sget-object v5, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 412
    move-object/from16 p2, v0

    .line 414
    const/4 v0, 0x1

    .line 415
    invoke-static {v5, v9, v0, v2}, Landroidx/compose/material3/kh;->S(Landroidx/compose/material3/kh;IILjava/lang/Object;)J

    .line 418
    move-result-wide v5

    .line 419
    invoke-static {v3, v5, v6}, Landroidx/compose/foundation/layout/u9;->x(Landroidx/compose/ui/g0;J)Landroidx/compose/ui/g0;

    .line 422
    move-result-object v0

    .line 423
    invoke-static {v0, v15}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 426
    move-result-object v16

    .line 427
    shr-int/lit8 v0, v13, 0x9

    .line 429
    and-int/lit8 v0, v0, 0xe

    .line 431
    shl-int/lit8 v3, v13, 0x3

    .line 433
    and-int/lit8 v3, v3, 0x70

    .line 435
    or-int/2addr v0, v3

    .line 436
    shr-int/lit8 v3, v13, 0x6

    .line 438
    and-int/lit16 v3, v3, 0x380

    .line 440
    or-int/2addr v0, v3

    .line 441
    invoke-virtual {v12, v4, v1, v7, v0}, Landroidx/compose/material3/oi;->a(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 444
    move-result-object v3

    .line 445
    invoke-interface {v3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 448
    move-result-object v3

    .line 449
    check-cast v3, Landroidx/compose/ui/graphics/h2;

    .line 451
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 454
    move-result-wide v17

    .line 455
    const/16 v21, 0x0

    .line 457
    const/16 v19, 0x0

    .line 459
    const/16 v20, 0x2

    .line 461
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 464
    move-result-object v3

    .line 465
    sget-object v5, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 467
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 470
    invoke-static {}, Landroidx/compose/ui/semantics/n;->c()I

    .line 473
    move-result v5

    .line 474
    const/16 v17, 0x0

    .line 476
    const-wide/16 v18, 0x0

    .line 478
    const/16 v16, 0x0

    .line 480
    const/16 v20, 0x7

    .line 482
    const/16 v21, 0x0

    .line 484
    invoke-static/range {v16 .. v21}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 487
    move-result-object v6

    .line 488
    invoke-static {v5}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 491
    move-result-object v5

    .line 492
    move/from16 v22, v0

    .line 494
    move-object/from16 v16, v2

    .line 496
    move-object v0, v3

    .line 497
    move-object v3, v6

    .line 498
    move-object/from16 v6, p1

    .line 500
    move-object/from16 v2, p2

    .line 502
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 505
    move-result-object v0

    .line 506
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 508
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 511
    move-result-object v2

    .line 512
    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 515
    move-result-object v2

    .line 516
    invoke-static {v7, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 519
    move-result v3

    .line 520
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 523
    move-result-object v5

    .line 524
    invoke-static {v7, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 527
    move-result-object v0

    .line 528
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 530
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 533
    move-result-object v9

    .line 534
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 537
    move-result-object v17

    .line 538
    if-eqz v17, :cond_29

    .line 540
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->A()V

    .line 543
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 546
    move-result v16

    .line 547
    if-eqz v16, :cond_25

    .line 549
    invoke-interface {v7, v9}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 552
    goto :goto_18

    .line 553
    :cond_25
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->v()V

    .line 556
    :goto_18
    invoke-static {v6, v7, v2, v7, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 559
    move-result-object v2

    .line 560
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 563
    move-result v5

    .line 564
    if-nez v5, :cond_26

    .line 566
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 569
    move-result-object v5

    .line 570
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 573
    move-result-object v9

    .line 574
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 577
    move-result v5

    .line 578
    if-nez v5, :cond_27

    .line 580
    :cond_26
    invoke-static {v3, v7, v3, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 583
    :cond_27
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 586
    move-result-object v2

    .line 587
    invoke-static {v7, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 590
    move/from16 v0, v22

    .line 592
    invoke-virtual {v12, v4, v1, v7, v0}, Landroidx/compose/material3/oi;->b(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 595
    move-result-object v0

    .line 596
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 599
    move-result-object v0

    .line 600
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 602
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 605
    move-result-wide v2

    .line 606
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 609
    move-result-object v0

    .line 610
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 613
    move-result-object v2

    .line 614
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 617
    move-result-object v0

    .line 618
    sget v2, Landroidx/compose/runtime/h6;->i:I

    .line 620
    shr-int/lit8 v3, v13, 0x12

    .line 622
    and-int/lit8 v3, v3, 0x70

    .line 624
    or-int/2addr v2, v3

    .line 625
    invoke-static {v0, v8, v7, v2}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 628
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->y()V

    .line 631
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 634
    move-result v0

    .line 635
    if-eqz v0, :cond_28

    .line 637
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 640
    :cond_28
    move-object v3, v11

    .line 641
    :goto_19
    move-object v0, v7

    .line 642
    move-object v5, v12

    .line 643
    move-object v6, v14

    .line 644
    move-object v7, v15

    .line 645
    goto :goto_1a

    .line 646
    :cond_29
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 649
    throw v16

    .line 650
    :cond_2a
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 653
    move-object v3, v4

    .line 654
    move v4, v11

    .line 655
    goto :goto_19

    .line 656
    :goto_1a
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 659
    move-result-object v11

    .line 660
    if-eqz v11, :cond_2b

    .line 662
    new-instance v0, Landroidx/compose/material3/bi;

    .line 664
    move-object/from16 v2, p1

    .line 666
    move/from16 v9, p9

    .line 668
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/bi;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;II)V

    .line 671
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 673
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 676
    :cond_2b
    return-void
.end method

.method private static final O(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ei;->N(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static final P(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/jh;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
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
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/jh;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v9, p9

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, -0x584ba8a4

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 20
    move-object/from16 v11, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 25
    move-object/from16 v11, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 43
    if-eqz v3, :cond_4

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    :cond_3
    move-object/from16 v4, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v4, v9, 0x30

    .line 52
    if-nez v4, :cond_3

    .line 54
    move-object/from16 v4, p1

    .line 56
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 62
    const/16 v5, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v5, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v5

    .line 68
    :goto_3
    and-int/lit8 v5, v10, 0x4

    .line 70
    if-eqz v5, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move/from16 v6, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v9, 0x180

    .line 79
    if-nez v6, :cond_6

    .line 81
    move/from16 v6, p2

    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 89
    const/16 v7, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit16 v7, v9, 0xc00

    .line 97
    if-nez v7, :cond_b

    .line 99
    and-int/lit8 v7, v10, 0x8

    .line 101
    if-nez v7, :cond_9

    .line 103
    move-object/from16 v7, p3

    .line 105
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 108
    move-result v8

    .line 109
    if-eqz v8, :cond_a

    .line 111
    const/16 v8, 0x800

    .line 113
    goto :goto_6

    .line 114
    :cond_9
    move-object/from16 v7, p3

    .line 116
    :cond_a
    const/16 v8, 0x400

    .line 118
    :goto_6
    or-int/2addr v2, v8

    .line 119
    goto :goto_7

    .line 120
    :cond_b
    move-object/from16 v7, p3

    .line 122
    :goto_7
    and-int/lit16 v8, v9, 0x6000

    .line 124
    if-nez v8, :cond_e

    .line 126
    and-int/lit8 v8, v10, 0x10

    .line 128
    if-nez v8, :cond_c

    .line 130
    move-object/from16 v8, p4

    .line 132
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_d

    .line 138
    const/16 v12, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v8, p4

    .line 143
    :cond_d
    const/16 v12, 0x2000

    .line 145
    :goto_8
    or-int/2addr v2, v12

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v8, p4

    .line 149
    :goto_9
    const/high16 v12, 0x30000

    .line 151
    and-int/2addr v12, v9

    .line 152
    if-nez v12, :cond_11

    .line 154
    and-int/lit8 v12, v10, 0x20

    .line 156
    if-nez v12, :cond_f

    .line 158
    move-object/from16 v12, p5

    .line 160
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_10

    .line 166
    const/high16 v13, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v12, p5

    .line 171
    :cond_10
    const/high16 v13, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v13

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v12, p5

    .line 177
    :goto_b
    and-int/lit8 v13, v10, 0x40

    .line 179
    const/high16 v14, 0x180000

    .line 181
    if-eqz v13, :cond_13

    .line 183
    or-int/2addr v2, v14

    .line 184
    :cond_12
    move-object/from16 v14, p6

    .line 186
    goto :goto_d

    .line 187
    :cond_13
    and-int/2addr v14, v9

    .line 188
    if-nez v14, :cond_12

    .line 190
    move-object/from16 v14, p6

    .line 192
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 195
    move-result v15

    .line 196
    if-eqz v15, :cond_14

    .line 198
    const/high16 v15, 0x100000

    .line 200
    goto :goto_c

    .line 201
    :cond_14
    const/high16 v15, 0x80000

    .line 203
    :goto_c
    or-int/2addr v2, v15

    .line 204
    :goto_d
    and-int/lit16 v15, v10, 0x80

    .line 206
    const/high16 v16, 0xc00000

    .line 208
    if-eqz v15, :cond_16

    .line 210
    or-int v2, v2, v16

    .line 212
    :cond_15
    move-object/from16 v15, p7

    .line 214
    goto :goto_f

    .line 215
    :cond_16
    and-int v15, v9, v16

    .line 217
    if-nez v15, :cond_15

    .line 219
    move-object/from16 v15, p7

    .line 221
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 224
    move-result v16

    .line 225
    if-eqz v16, :cond_17

    .line 227
    const/high16 v16, 0x800000

    .line 229
    goto :goto_e

    .line 230
    :cond_17
    const/high16 v16, 0x400000

    .line 232
    :goto_e
    or-int v2, v2, v16

    .line 234
    :goto_f
    const v16, 0x492493

    .line 237
    and-int v0, v2, v16

    .line 239
    move/from16 p8, v3

    .line 241
    const v3, 0x492492

    .line 244
    const/16 v16, 0x1

    .line 246
    if-eq v0, v3, :cond_18

    .line 248
    move/from16 v0, v16

    .line 250
    goto :goto_10

    .line 251
    :cond_18
    const/4 v0, 0x0

    .line 252
    :goto_10
    and-int/lit8 v3, v2, 0x1

    .line 254
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_26

    .line 260
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 263
    and-int/lit8 v0, v9, 0x1

    .line 265
    const v3, -0x70001

    .line 268
    const v18, -0xe001

    .line 271
    if-eqz v0, :cond_1d

    .line 273
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_19

    .line 279
    goto :goto_11

    .line 280
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 283
    and-int/lit8 v0, v10, 0x8

    .line 285
    if-eqz v0, :cond_1a

    .line 287
    and-int/lit16 v2, v2, -0x1c01

    .line 289
    :cond_1a
    and-int/lit8 v0, v10, 0x10

    .line 291
    if-eqz v0, :cond_1b

    .line 293
    and-int v2, v2, v18

    .line 295
    :cond_1b
    and-int/lit8 v0, v10, 0x20

    .line 297
    if-eqz v0, :cond_1c

    .line 299
    and-int/2addr v2, v3

    .line 300
    :cond_1c
    move v13, v6

    .line 301
    move-object v15, v8

    .line 302
    move-object/from16 v16, v12

    .line 304
    move-object/from16 v17, v14

    .line 306
    const v0, -0x584ba8a4

    .line 309
    move-object v12, v4

    .line 310
    move-object v14, v7

    .line 311
    goto :goto_14

    .line 312
    :cond_1d
    :goto_11
    if-eqz p8, :cond_1e

    .line 314
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 316
    goto :goto_12

    .line 317
    :cond_1e
    move-object v0, v4

    .line 318
    :goto_12
    if-eqz v5, :cond_1f

    .line 320
    move/from16 v6, v16

    .line 322
    :cond_1f
    and-int/lit8 v4, v10, 0x8

    .line 324
    const/4 v5, 0x6

    .line 325
    if-eqz v4, :cond_20

    .line 327
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 329
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->v(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 332
    move-result-object v4

    .line 333
    and-int/lit16 v2, v2, -0x1c01

    .line 335
    move-object v7, v4

    .line 336
    :cond_20
    and-int/lit8 v4, v10, 0x10

    .line 338
    if-eqz v4, :cond_21

    .line 340
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 342
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->G(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;

    .line 345
    move-result-object v4

    .line 346
    and-int v2, v2, v18

    .line 348
    move-object v8, v4

    .line 349
    :cond_21
    and-int/lit8 v4, v10, 0x20

    .line 351
    if-eqz v4, :cond_22

    .line 353
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 355
    shr-int/lit8 v5, v2, 0x6

    .line 357
    and-int/lit8 v5, v5, 0xe

    .line 359
    or-int/lit8 v5, v5, 0x30

    .line 361
    invoke-virtual {v4, v6, v1, v5}, Landroidx/compose/material3/kh;->F(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;

    .line 364
    move-result-object v4

    .line 365
    and-int/2addr v2, v3

    .line 366
    move-object v12, v4

    .line 367
    :cond_22
    if-eqz v13, :cond_23

    .line 369
    const/4 v3, 0x0

    .line 370
    move-object/from16 v17, v3

    .line 372
    move v13, v6

    .line 373
    move-object v14, v7

    .line 374
    move-object v15, v8

    .line 375
    move-object/from16 v16, v12

    .line 377
    move-object v12, v0

    .line 378
    :goto_13
    const v0, -0x584ba8a4

    .line 381
    goto :goto_14

    .line 382
    :cond_23
    move v13, v6

    .line 383
    move-object v15, v8

    .line 384
    move-object/from16 v16, v12

    .line 386
    move-object/from16 v17, v14

    .line 388
    move-object v12, v0

    .line 389
    move-object v14, v7

    .line 390
    goto :goto_13

    .line 391
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 394
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 397
    move-result v3

    .line 398
    if-eqz v3, :cond_24

    .line 400
    const/4 v3, -0x1

    .line 401
    const-string v4, "androidx.compose.material3.OutlinedIconButton (IconButton.kt:616)"

    .line 403
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 406
    :cond_24
    const v0, 0x1fffffe

    .line 409
    and-int v20, v2, v0

    .line 411
    move-object/from16 v18, p7

    .line 413
    move-object/from16 v19, v1

    .line 415
    invoke-static/range {v11 .. v20}, Landroidx/compose/material3/ei;->U(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 418
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 421
    move-result v0

    .line 422
    if-eqz v0, :cond_25

    .line 424
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 427
    :cond_25
    move-object v2, v12

    .line 428
    move v3, v13

    .line 429
    move-object v4, v14

    .line 430
    move-object v5, v15

    .line 431
    move-object/from16 v6, v16

    .line 433
    move-object/from16 v7, v17

    .line 435
    goto :goto_15

    .line 436
    :cond_26
    move-object/from16 v19, v1

    .line 438
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 441
    move-object v2, v4

    .line 442
    move v3, v6

    .line 443
    move-object v4, v7

    .line 444
    move-object v5, v8

    .line 445
    move-object v6, v12

    .line 446
    move-object v7, v14

    .line 447
    :goto_15
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 450
    move-result-object v11

    .line 451
    if-eqz v11, :cond_27

    .line 453
    new-instance v0, Landroidx/compose/material3/mh;

    .line 455
    move-object/from16 v1, p0

    .line 457
    move-object/from16 v8, p7

    .line 459
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/mh;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 462
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 464
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 467
    :cond_27
    return-void
.end method

.method private static final Q(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ei;->P(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static final R(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/material3/oi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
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
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/oi;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v0, p0

    .line 3
    move/from16 v11, p10

    .line 5
    move/from16 v12, p11

    .line 7
    const v1, -0x658c81c9

    .line 10
    move-object/from16 v2, p9

    .line 12
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v9

    .line 16
    and-int/lit8 v2, v12, 0x1

    .line 18
    if-eqz v2, :cond_0

    .line 20
    or-int/lit8 v2, v11, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v11, 0x6

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v11

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v11

    .line 39
    :goto_1
    and-int/lit8 v3, v12, 0x2

    .line 41
    if-eqz v3, :cond_4

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    :cond_3
    move-object/from16 v3, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v3, v11, 0x30

    .line 50
    if-nez v3, :cond_3

    .line 52
    move-object/from16 v3, p1

    .line 54
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_5

    .line 60
    const/16 v4, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v4, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v4

    .line 66
    :goto_3
    and-int/lit8 v4, v12, 0x4

    .line 68
    if-eqz v4, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move-object/from16 v5, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v5, v11, 0x180

    .line 77
    if-nez v5, :cond_6

    .line 79
    move-object/from16 v5, p2

    .line 81
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_8

    .line 87
    const/16 v6, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v6, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v6

    .line 93
    :goto_5
    and-int/lit8 v6, v12, 0x8

    .line 95
    if-eqz v6, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 99
    :cond_9
    move/from16 v7, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v7, v11, 0xc00

    .line 104
    if-nez v7, :cond_9

    .line 106
    move/from16 v7, p3

    .line 108
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_b

    .line 114
    const/16 v8, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v8, 0x400

    .line 119
    :goto_6
    or-int/2addr v2, v8

    .line 120
    :goto_7
    and-int/lit16 v8, v11, 0x6000

    .line 122
    if-nez v8, :cond_e

    .line 124
    and-int/lit8 v8, v12, 0x10

    .line 126
    if-nez v8, :cond_c

    .line 128
    move-object/from16 v8, p4

    .line 130
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v10

    .line 134
    if-eqz v10, :cond_d

    .line 136
    const/16 v10, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v8, p4

    .line 141
    :cond_d
    const/16 v10, 0x2000

    .line 143
    :goto_8
    or-int/2addr v2, v10

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v8, p4

    .line 147
    :goto_9
    const/high16 v10, 0x30000

    .line 149
    and-int/2addr v10, v11

    .line 150
    if-nez v10, :cond_11

    .line 152
    and-int/lit8 v10, v12, 0x20

    .line 154
    if-nez v10, :cond_f

    .line 156
    move-object/from16 v10, p5

    .line 158
    invoke-interface {v9, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_10

    .line 164
    const/high16 v13, 0x20000

    .line 166
    goto :goto_a

    .line 167
    :cond_f
    move-object/from16 v10, p5

    .line 169
    :cond_10
    const/high16 v13, 0x10000

    .line 171
    :goto_a
    or-int/2addr v2, v13

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    move-object/from16 v10, p5

    .line 175
    :goto_b
    const/high16 v13, 0x180000

    .line 177
    and-int/2addr v13, v11

    .line 178
    if-nez v13, :cond_14

    .line 180
    and-int/lit8 v13, v12, 0x40

    .line 182
    if-nez v13, :cond_12

    .line 184
    move-object/from16 v13, p6

    .line 186
    invoke-interface {v9, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 189
    move-result v14

    .line 190
    if-eqz v14, :cond_13

    .line 192
    const/high16 v14, 0x100000

    .line 194
    goto :goto_c

    .line 195
    :cond_12
    move-object/from16 v13, p6

    .line 197
    :cond_13
    const/high16 v14, 0x80000

    .line 199
    :goto_c
    or-int/2addr v2, v14

    .line 200
    goto :goto_d

    .line 201
    :cond_14
    move-object/from16 v13, p6

    .line 203
    :goto_d
    and-int/lit16 v14, v12, 0x80

    .line 205
    const/high16 v15, 0xc00000

    .line 207
    if-eqz v14, :cond_16

    .line 209
    or-int/2addr v2, v15

    .line 210
    :cond_15
    move-object/from16 v15, p7

    .line 212
    goto :goto_f

    .line 213
    :cond_16
    and-int/2addr v15, v11

    .line 214
    if-nez v15, :cond_15

    .line 216
    move-object/from16 v15, p7

    .line 218
    invoke-interface {v9, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 221
    move-result v16

    .line 222
    if-eqz v16, :cond_17

    .line 224
    const/high16 v16, 0x800000

    .line 226
    goto :goto_e

    .line 227
    :cond_17
    const/high16 v16, 0x400000

    .line 229
    :goto_e
    or-int v2, v2, v16

    .line 231
    :goto_f
    and-int/lit16 v1, v12, 0x100

    .line 233
    const/high16 v17, 0x6000000

    .line 235
    if-eqz v1, :cond_19

    .line 237
    or-int v2, v2, v17

    .line 239
    :cond_18
    move-object/from16 v1, p8

    .line 241
    goto :goto_11

    .line 242
    :cond_19
    and-int v1, v11, v17

    .line 244
    if-nez v1, :cond_18

    .line 246
    move-object/from16 v1, p8

    .line 248
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 251
    move-result v17

    .line 252
    if-eqz v17, :cond_1a

    .line 254
    const/high16 v17, 0x4000000

    .line 256
    goto :goto_10

    .line 257
    :cond_1a
    const/high16 v17, 0x2000000

    .line 259
    :goto_10
    or-int v2, v2, v17

    .line 261
    :goto_11
    const v17, 0x2492493

    .line 264
    and-int v1, v2, v17

    .line 266
    move/from16 p9, v2

    .line 268
    const v2, 0x2492492

    .line 271
    const/4 v3, 0x0

    .line 272
    if-eq v1, v2, :cond_1b

    .line 274
    const/4 v1, 0x1

    .line 275
    goto :goto_12

    .line 276
    :cond_1b
    move v1, v3

    .line 277
    :goto_12
    and-int/lit8 v2, p9, 0x1

    .line 279
    invoke-interface {v9, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 282
    move-result v1

    .line 283
    if-eqz v1, :cond_29

    .line 285
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u0()V

    .line 288
    and-int/lit8 v1, v11, 0x1

    .line 290
    const/4 v2, 0x0

    .line 291
    const v18, -0x380001

    .line 294
    const v19, -0x70001

    .line 297
    const v20, -0xe001

    .line 300
    if-eqz v1, :cond_20

    .line 302
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->H()Z

    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_1c

    .line 308
    goto :goto_15

    .line 309
    :cond_1c
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 312
    and-int/lit8 v1, v12, 0x10

    .line 314
    if-eqz v1, :cond_1d

    .line 316
    and-int v1, p9, v20

    .line 318
    goto :goto_13

    .line 319
    :cond_1d
    move/from16 v1, p9

    .line 321
    :goto_13
    and-int/lit8 v4, v12, 0x20

    .line 323
    if-eqz v4, :cond_1e

    .line 325
    and-int v1, v1, v19

    .line 327
    :cond_1e
    and-int/lit8 v4, v12, 0x40

    .line 329
    if-eqz v4, :cond_1f

    .line 331
    and-int v1, v1, v18

    .line 333
    :cond_1f
    :goto_14
    move-object v4, v8

    .line 334
    move-object v6, v13

    .line 335
    move-object v13, v5

    .line 336
    move-object v5, v10

    .line 337
    goto :goto_18

    .line 338
    :cond_20
    :goto_15
    if-eqz v4, :cond_21

    .line 340
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 342
    move-object v5, v1

    .line 343
    :cond_21
    if-eqz v6, :cond_22

    .line 345
    const/4 v7, 0x1

    .line 346
    :cond_22
    and-int/lit8 v1, v12, 0x10

    .line 348
    const/4 v4, 0x6

    .line 349
    if-eqz v1, :cond_23

    .line 351
    sget-object v1, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 353
    invoke-virtual {v1, v9, v4}, Landroidx/compose/material3/kh;->v(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 356
    move-result-object v1

    .line 357
    and-int v6, p9, v20

    .line 359
    move-object v8, v1

    .line 360
    goto :goto_16

    .line 361
    :cond_23
    move/from16 v6, p9

    .line 363
    :goto_16
    and-int/lit8 v1, v12, 0x20

    .line 365
    if-eqz v1, :cond_24

    .line 367
    sget-object v1, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 369
    invoke-virtual {v1, v9, v4}, Landroidx/compose/material3/kh;->M(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;

    .line 372
    move-result-object v1

    .line 373
    and-int v6, v6, v19

    .line 375
    move-object v10, v1

    .line 376
    :cond_24
    and-int/lit8 v1, v12, 0x40

    .line 378
    if-eqz v1, :cond_25

    .line 380
    sget-object v1, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 382
    shr-int/lit8 v4, v6, 0x9

    .line 384
    and-int/lit8 v4, v4, 0xe

    .line 386
    or-int/lit16 v4, v4, 0x180

    .line 388
    shl-int/lit8 v13, v6, 0x3

    .line 390
    and-int/lit8 v13, v13, 0x70

    .line 392
    or-int/2addr v4, v13

    .line 393
    invoke-virtual {v1, v7, v0, v9, v4}, Landroidx/compose/material3/kh;->L(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;

    .line 396
    move-result-object v1

    .line 397
    and-int v4, v6, v18

    .line 399
    move-object v13, v1

    .line 400
    move v1, v4

    .line 401
    goto :goto_17

    .line 402
    :cond_25
    move v1, v6

    .line 403
    :goto_17
    if-eqz v14, :cond_1f

    .line 405
    move-object v15, v2

    .line 406
    goto :goto_14

    .line 407
    :goto_18
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->i0()V

    .line 410
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 413
    move-result v8

    .line 414
    if-eqz v8, :cond_26

    .line 416
    const/4 v8, -0x1

    .line 417
    const-string v10, "androidx.compose.material3.OutlinedIconToggleButton (IconButton.kt:674)"

    .line 419
    const v14, -0x658c81c9

    .line 422
    invoke-static {v14, v1, v8, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 425
    :cond_26
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 428
    move-result-object v8

    .line 429
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 431
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 434
    move-result-object v10

    .line 435
    if-ne v8, v10, :cond_27

    .line 437
    new-instance v8, Landroidx/compose/material3/ph;

    .line 439
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 442
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 445
    :cond_27
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 447
    const/4 v10, 0x1

    .line 448
    invoke-static {v13, v3, v8, v10, v2}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 451
    move-result-object v2

    .line 452
    const v3, 0xffffc7e

    .line 455
    and-int v10, v1, v3

    .line 457
    move-object/from16 v1, p1

    .line 459
    move-object/from16 v8, p8

    .line 461
    move v3, v7

    .line 462
    move-object v7, v15

    .line 463
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ei;->X(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 466
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 469
    move-result v0

    .line 470
    if-eqz v0, :cond_28

    .line 472
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 475
    :cond_28
    move-object v8, v7

    .line 476
    move-object v7, v6

    .line 477
    move-object v6, v5

    .line 478
    move-object v5, v4

    .line 479
    move v4, v3

    .line 480
    move-object v3, v13

    .line 481
    goto :goto_19

    .line 482
    :cond_29
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 485
    move-object v3, v5

    .line 486
    move v4, v7

    .line 487
    move-object v5, v8

    .line 488
    move-object v6, v10

    .line 489
    move-object v7, v13

    .line 490
    move-object v8, v15

    .line 491
    :goto_19
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 494
    move-result-object v13

    .line 495
    if-eqz v13, :cond_2a

    .line 497
    new-instance v0, Landroidx/compose/material3/qh;

    .line 499
    move/from16 v1, p0

    .line 501
    move-object/from16 v2, p1

    .line 503
    move-object/from16 v9, p8

    .line 505
    move v10, v11

    .line 506
    move v11, v12

    .line 507
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/qh;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 510
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 512
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 515
    :cond_2a
    return-void
.end method

.method private static final S(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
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

.method private static final T(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move/from16 v4, p3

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
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/ei;->R(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final U(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 20
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/jh;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/foundation/interaction/j;",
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
    move-object/from16 v2, p1

    .line 3
    move/from16 v3, p2

    .line 5
    move-object/from16 v0, p4

    .line 7
    move-object/from16 v1, p7

    .line 9
    move/from16 v4, p9

    .line 11
    const v5, -0xa3f8573

    .line 14
    move-object/from16 v6, p8

    .line 16
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v6

    .line 20
    and-int/lit8 v7, v4, 0x6

    .line 22
    if-nez v7, :cond_1

    .line 24
    move-object/from16 v7, p0

    .line 26
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 29
    move-result v8

    .line 30
    if-eqz v8, :cond_0

    .line 32
    const/4 v8, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v8, 0x2

    .line 35
    :goto_0
    or-int/2addr v8, v4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object/from16 v7, p0

    .line 39
    move v8, v4

    .line 40
    :goto_1
    and-int/lit8 v9, v4, 0x30

    .line 42
    if-nez v9, :cond_3

    .line 44
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v9

    .line 48
    if-eqz v9, :cond_2

    .line 50
    const/16 v9, 0x20

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v9, 0x10

    .line 55
    :goto_2
    or-int/2addr v8, v9

    .line 56
    :cond_3
    and-int/lit16 v9, v4, 0x180

    .line 58
    if-nez v9, :cond_5

    .line 60
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_4

    .line 66
    const/16 v9, 0x100

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v9, 0x80

    .line 71
    :goto_3
    or-int/2addr v8, v9

    .line 72
    :cond_5
    and-int/lit16 v9, v4, 0xc00

    .line 74
    if-nez v9, :cond_7

    .line 76
    move-object/from16 v9, p3

    .line 78
    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_6

    .line 84
    const/16 v10, 0x800

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v10, 0x400

    .line 89
    :goto_4
    or-int/2addr v8, v10

    .line 90
    goto :goto_5

    .line 91
    :cond_7
    move-object/from16 v9, p3

    .line 93
    :goto_5
    and-int/lit16 v10, v4, 0x6000

    .line 95
    if-nez v10, :cond_9

    .line 97
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 100
    move-result v10

    .line 101
    if-eqz v10, :cond_8

    .line 103
    const/16 v10, 0x4000

    .line 105
    goto :goto_6

    .line 106
    :cond_8
    const/16 v10, 0x2000

    .line 108
    :goto_6
    or-int/2addr v8, v10

    .line 109
    :cond_9
    const/high16 v10, 0x30000

    .line 111
    and-int/2addr v10, v4

    .line 112
    move-object/from16 v13, p5

    .line 114
    if-nez v10, :cond_b

    .line 116
    invoke-interface {v6, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 119
    move-result v10

    .line 120
    if-eqz v10, :cond_a

    .line 122
    const/high16 v10, 0x20000

    .line 124
    goto :goto_7

    .line 125
    :cond_a
    const/high16 v10, 0x10000

    .line 127
    :goto_7
    or-int/2addr v8, v10

    .line 128
    :cond_b
    const/high16 v10, 0x180000

    .line 130
    and-int/2addr v10, v4

    .line 131
    move-object/from16 v14, p6

    .line 133
    if-nez v10, :cond_d

    .line 135
    invoke-interface {v6, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 138
    move-result v10

    .line 139
    if-eqz v10, :cond_c

    .line 141
    const/high16 v10, 0x100000

    .line 143
    goto :goto_8

    .line 144
    :cond_c
    const/high16 v10, 0x80000

    .line 146
    :goto_8
    or-int/2addr v8, v10

    .line 147
    :cond_d
    const/high16 v10, 0xc00000

    .line 149
    and-int/2addr v10, v4

    .line 150
    if-nez v10, :cond_f

    .line 152
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 155
    move-result v10

    .line 156
    if-eqz v10, :cond_e

    .line 158
    const/high16 v10, 0x800000

    .line 160
    goto :goto_9

    .line 161
    :cond_e
    const/high16 v10, 0x400000

    .line 163
    :goto_9
    or-int/2addr v8, v10

    .line 164
    :cond_f
    const v10, 0x492493

    .line 167
    and-int/2addr v10, v8

    .line 168
    const/4 v11, 0x1

    .line 169
    const v12, 0x492492

    .line 172
    const/4 v15, 0x0

    .line 173
    if-eq v10, v12, :cond_10

    .line 175
    move v10, v11

    .line 176
    goto :goto_a

    .line 177
    :cond_10
    move v10, v15

    .line 178
    :goto_a
    and-int/lit8 v12, v8, 0x1

    .line 180
    invoke-interface {v6, v10, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 183
    move-result v10

    .line 184
    if-eqz v10, :cond_13

    .line 186
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 189
    move-result v10

    .line 190
    if-eqz v10, :cond_11

    .line 192
    const/4 v10, -0x1

    .line 193
    const-string v12, "androidx.compose.material3.SurfaceIconButton (IconButton.kt:698)"

    .line 195
    invoke-static {v5, v8, v10, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 198
    :cond_11
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 201
    move-result-object v5

    .line 202
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 204
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 207
    move-result-object v10

    .line 208
    if-ne v5, v10, :cond_12

    .line 210
    new-instance v5, Landroidx/compose/material3/xh;

    .line 212
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 215
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 218
    :cond_12
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 220
    const/4 v10, 0x0

    .line 221
    invoke-static {v2, v15, v5, v11, v10}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 224
    move-result-object v5

    .line 225
    invoke-virtual {v0, v3}, Landroidx/compose/material3/jh;->a(Z)J

    .line 228
    move-result-wide v15

    .line 229
    invoke-virtual {v0, v3}, Landroidx/compose/material3/jh;->b(Z)J

    .line 232
    move-result-wide v9

    .line 233
    new-instance v12, Landroidx/compose/material3/ei$a;

    .line 235
    invoke-direct {v12, v1}, Landroidx/compose/material3/ei$a;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 238
    const/16 v0, 0x36

    .line 240
    const v1, 0x27e3aa62

    .line 243
    invoke-static {v1, v11, v12, v6, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 246
    move-result-object v0

    .line 247
    and-int/lit16 v1, v8, 0x1f8e

    .line 249
    shl-int/lit8 v8, v8, 0x9

    .line 251
    const/high16 v11, 0xe000000

    .line 253
    and-int/2addr v11, v8

    .line 254
    or-int/2addr v1, v11

    .line 255
    const/high16 v11, 0x70000000

    .line 257
    and-int/2addr v8, v11

    .line 258
    or-int v17, v1, v8

    .line 260
    const/4 v11, 0x0

    .line 261
    const/4 v12, 0x0

    .line 262
    const/16 v18, 0x6

    .line 264
    const/16 v19, 0xc0

    .line 266
    move-object v4, v5

    .line 267
    move v5, v3

    .line 268
    move-object v3, v7

    .line 269
    move-wide v7, v15

    .line 270
    move-object v15, v0

    .line 271
    move-object/from16 v16, v6

    .line 273
    move-object/from16 v6, p3

    .line 275
    invoke-static/range {v3 .. v19}, Landroidx/compose/material3/t10;->f(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 278
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 281
    move-result v0

    .line 282
    if-eqz v0, :cond_14

    .line 284
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 287
    goto :goto_b

    .line 288
    :cond_13
    move-object/from16 v16, v6

    .line 290
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->E()V

    .line 293
    :cond_14
    :goto_b
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 296
    move-result-object v10

    .line 297
    if-eqz v10, :cond_15

    .line 299
    new-instance v0, Landroidx/compose/material3/yh;

    .line 301
    move-object/from16 v1, p0

    .line 303
    move/from16 v3, p2

    .line 305
    move-object/from16 v4, p3

    .line 307
    move-object/from16 v5, p4

    .line 309
    move-object/from16 v6, p5

    .line 311
    move-object/from16 v7, p6

    .line 313
    move-object/from16 v8, p7

    .line 315
    move/from16 v9, p9

    .line 317
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/yh;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;I)V

    .line 320
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 322
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 325
    :cond_15
    return-void
.end method

.method private static final V(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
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

.method private static final W(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move-object/from16 v8, p7

    .line 18
    move-object/from16 v9, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/ei;->U(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final X(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 19
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/oi;",
            "Landroidx/compose/foundation/l1;",
            "Landroidx/compose/foundation/interaction/j;",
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
    move/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move/from16 v3, p3

    .line 7
    move-object/from16 v2, p5

    .line 9
    move-object/from16 v4, p8

    .line 11
    move/from16 v5, p10

    .line 13
    const v6, -0x42a8e118

    .line 16
    move-object/from16 v7, p9

    .line 18
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v14

    .line 22
    and-int/lit8 v7, v5, 0x6

    .line 24
    if-nez v7, :cond_1

    .line 26
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_0

    .line 32
    const/4 v7, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v7, 0x2

    .line 35
    :goto_0
    or-int/2addr v7, v5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v7, v5

    .line 38
    :goto_1
    and-int/lit8 v8, v5, 0x30

    .line 40
    if-nez v8, :cond_3

    .line 42
    move-object/from16 v8, p1

    .line 44
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v9

    .line 48
    if-eqz v9, :cond_2

    .line 50
    const/16 v9, 0x20

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v9, 0x10

    .line 55
    :goto_2
    or-int/2addr v7, v9

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move-object/from16 v8, p1

    .line 59
    :goto_3
    and-int/lit16 v9, v5, 0x180

    .line 61
    if-nez v9, :cond_5

    .line 63
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 66
    move-result v9

    .line 67
    if-eqz v9, :cond_4

    .line 69
    const/16 v9, 0x100

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    const/16 v9, 0x80

    .line 74
    :goto_4
    or-int/2addr v7, v9

    .line 75
    :cond_5
    and-int/lit16 v9, v5, 0xc00

    .line 77
    if-nez v9, :cond_7

    .line 79
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_6

    .line 85
    const/16 v9, 0x800

    .line 87
    goto :goto_5

    .line 88
    :cond_6
    const/16 v9, 0x400

    .line 90
    :goto_5
    or-int/2addr v7, v9

    .line 91
    :cond_7
    and-int/lit16 v9, v5, 0x6000

    .line 93
    if-nez v9, :cond_9

    .line 95
    move-object/from16 v9, p4

    .line 97
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 100
    move-result v10

    .line 101
    if-eqz v10, :cond_8

    .line 103
    const/16 v10, 0x4000

    .line 105
    goto :goto_6

    .line 106
    :cond_8
    const/16 v10, 0x2000

    .line 108
    :goto_6
    or-int/2addr v7, v10

    .line 109
    goto :goto_7

    .line 110
    :cond_9
    move-object/from16 v9, p4

    .line 112
    :goto_7
    const/high16 v10, 0x30000

    .line 114
    and-int/2addr v10, v5

    .line 115
    if-nez v10, :cond_b

    .line 117
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 120
    move-result v10

    .line 121
    if-eqz v10, :cond_a

    .line 123
    const/high16 v10, 0x20000

    .line 125
    goto :goto_8

    .line 126
    :cond_a
    const/high16 v10, 0x10000

    .line 128
    :goto_8
    or-int/2addr v7, v10

    .line 129
    :cond_b
    const/high16 v10, 0x180000

    .line 131
    and-int/2addr v10, v5

    .line 132
    move-object/from16 v11, p6

    .line 134
    if-nez v10, :cond_d

    .line 136
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 139
    move-result v10

    .line 140
    if-eqz v10, :cond_c

    .line 142
    const/high16 v10, 0x100000

    .line 144
    goto :goto_9

    .line 145
    :cond_c
    const/high16 v10, 0x80000

    .line 147
    :goto_9
    or-int/2addr v7, v10

    .line 148
    :cond_d
    const/high16 v10, 0xc00000

    .line 150
    and-int/2addr v10, v5

    .line 151
    move-object/from16 v12, p7

    .line 153
    if-nez v10, :cond_f

    .line 155
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 158
    move-result v10

    .line 159
    if-eqz v10, :cond_e

    .line 161
    const/high16 v10, 0x800000

    .line 163
    goto :goto_a

    .line 164
    :cond_e
    const/high16 v10, 0x400000

    .line 166
    :goto_a
    or-int/2addr v7, v10

    .line 167
    :cond_f
    const/high16 v10, 0x6000000

    .line 169
    and-int/2addr v10, v5

    .line 170
    if-nez v10, :cond_11

    .line 172
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 175
    move-result v10

    .line 176
    if-eqz v10, :cond_10

    .line 178
    const/high16 v10, 0x4000000

    .line 180
    goto :goto_b

    .line 181
    :cond_10
    const/high16 v10, 0x2000000

    .line 183
    :goto_b
    or-int/2addr v7, v10

    .line 184
    :cond_11
    const v10, 0x2492493

    .line 187
    and-int/2addr v10, v7

    .line 188
    const v15, 0x2492492

    .line 191
    const/4 v13, 0x0

    .line 192
    if-eq v10, v15, :cond_12

    .line 194
    const/4 v10, 0x1

    .line 195
    goto :goto_c

    .line 196
    :cond_12
    move v10, v13

    .line 197
    :goto_c
    and-int/lit8 v15, v7, 0x1

    .line 199
    invoke-interface {v14, v10, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 202
    move-result v10

    .line 203
    if-eqz v10, :cond_15

    .line 205
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 208
    move-result v10

    .line 209
    if-eqz v10, :cond_13

    .line 211
    const/4 v10, -0x1

    .line 212
    const-string v15, "androidx.compose.material3.SurfaceIconToggleButton (IconButton.kt:728)"

    .line 214
    invoke-static {v6, v7, v10, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 217
    :cond_13
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 220
    move-result-object v6

    .line 221
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 223
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 226
    move-result-object v10

    .line 227
    if-ne v6, v10, :cond_14

    .line 229
    new-instance v6, Landroidx/compose/material3/nh;

    .line 231
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 234
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 237
    :cond_14
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 239
    const/4 v10, 0x0

    .line 240
    const/4 v15, 0x1

    .line 241
    invoke-static {v1, v13, v6, v15, v10}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 244
    move-result-object v6

    .line 245
    shr-int/lit8 v10, v7, 0x9

    .line 247
    and-int/lit8 v13, v10, 0xe

    .line 249
    shl-int/lit8 v15, v7, 0x3

    .line 251
    and-int/lit8 v15, v15, 0x70

    .line 253
    or-int/2addr v13, v15

    .line 254
    and-int/lit16 v10, v10, 0x380

    .line 256
    or-int/2addr v10, v13

    .line 257
    invoke-virtual {v2, v3, v0, v14, v10}, Landroidx/compose/material3/oi;->a(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 260
    move-result-object v13

    .line 261
    invoke-interface {v13}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 264
    move-result-object v13

    .line 265
    check-cast v13, Landroidx/compose/ui/graphics/h2;

    .line 267
    invoke-virtual {v13}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 270
    move-result-wide v15

    .line 271
    invoke-virtual {v2, v3, v0, v14, v10}, Landroidx/compose/material3/oi;->b(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 274
    move-result-object v10

    .line 275
    invoke-interface {v10}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 278
    move-result-object v10

    .line 279
    check-cast v10, Landroidx/compose/ui/graphics/h2;

    .line 281
    invoke-virtual {v10}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 284
    move-result-wide v17

    .line 285
    new-instance v10, Landroidx/compose/material3/ei$b;

    .line 287
    invoke-direct {v10, v4}, Landroidx/compose/material3/ei$b;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 290
    const/16 v13, 0x36

    .line 292
    const v0, 0x58ee8afe

    .line 295
    const/4 v1, 0x1

    .line 296
    invoke-static {v0, v1, v10, v14, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 299
    move-result-object v13

    .line 300
    const v0, 0xfc7e

    .line 303
    and-int/2addr v0, v7

    .line 304
    const/high16 v1, 0x70000000

    .line 306
    shl-int/lit8 v10, v7, 0x9

    .line 308
    and-int/2addr v1, v10

    .line 309
    or-int/2addr v0, v1

    .line 310
    shr-int/lit8 v1, v7, 0x15

    .line 312
    and-int/lit8 v1, v1, 0xe

    .line 314
    or-int/lit8 v1, v1, 0x30

    .line 316
    const/4 v9, 0x0

    .line 317
    const/4 v10, 0x0

    .line 318
    move-wide/from16 v7, v17

    .line 320
    const/16 v17, 0x180

    .line 322
    move-object/from16 v4, p4

    .line 324
    move-object v2, v6

    .line 325
    move-wide v5, v15

    .line 326
    move v15, v0

    .line 327
    move/from16 v16, v1

    .line 329
    move/from16 v0, p0

    .line 331
    move-object/from16 v1, p1

    .line 333
    invoke-static/range {v0 .. v17}, Landroidx/compose/material3/t10;->e(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 336
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 339
    move-result v0

    .line 340
    if-eqz v0, :cond_16

    .line 342
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 345
    goto :goto_d

    .line 346
    :cond_15
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 349
    :cond_16
    :goto_d
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 352
    move-result-object v11

    .line 353
    if-eqz v11, :cond_17

    .line 355
    new-instance v0, Landroidx/compose/material3/oh;

    .line 357
    move/from16 v1, p0

    .line 359
    move-object/from16 v2, p1

    .line 361
    move-object/from16 v3, p2

    .line 363
    move/from16 v4, p3

    .line 365
    move-object/from16 v5, p4

    .line 367
    move-object/from16 v6, p5

    .line 369
    move-object/from16 v7, p6

    .line 371
    move-object/from16 v8, p7

    .line 373
    move-object/from16 v9, p8

    .line 375
    move/from16 v10, p10

    .line 377
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/oh;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;I)V

    .line 380
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 382
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 385
    :cond_17
    return-void
.end method

.method private static final Y(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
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

.method private static final Z(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move-object/from16 v9, p8

    .line 21
    move-object/from16 v10, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ei;->X(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static synthetic a(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/ei;->L(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ei;->C(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ei;->B(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/ei;->F(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/ei;->I(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ei;->x(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/ei;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ei;->V(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ei;->w(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ei;->O(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/ei;->z(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/ei;->T(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/ei;->G(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ei;->Y(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ei;->S(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ei;->M(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/ei;->W(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic r(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ei;->Z(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ei;->Q(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final t(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 19
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/jh;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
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
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/jh;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v8, p8

    .line 3
    const v0, 0x38754288

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 18
    move-object/from16 v9, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    move-object/from16 v9, p0

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_4

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 50
    if-nez v4, :cond_3

    .line 52
    move-object/from16 v4, p1

    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 60
    const/16 v5, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 68
    if-eqz v5, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move/from16 v6, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 77
    if-nez v6, :cond_6

    .line 79
    move/from16 v6, p2

    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 87
    const/16 v7, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit16 v7, v8, 0xc00

    .line 95
    if-nez v7, :cond_b

    .line 97
    and-int/lit8 v7, p9, 0x8

    .line 99
    if-nez v7, :cond_9

    .line 101
    move-object/from16 v7, p3

    .line 103
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v10

    .line 107
    if-eqz v10, :cond_a

    .line 109
    const/16 v10, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move-object/from16 v7, p3

    .line 114
    :cond_a
    const/16 v10, 0x400

    .line 116
    :goto_6
    or-int/2addr v2, v10

    .line 117
    goto :goto_7

    .line 118
    :cond_b
    move-object/from16 v7, p3

    .line 120
    :goto_7
    and-int/lit16 v10, v8, 0x6000

    .line 122
    if-nez v10, :cond_e

    .line 124
    and-int/lit8 v10, p9, 0x10

    .line 126
    if-nez v10, :cond_c

    .line 128
    move-object/from16 v10, p4

    .line 130
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v11

    .line 134
    if-eqz v11, :cond_d

    .line 136
    const/16 v11, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v10, p4

    .line 141
    :cond_d
    const/16 v11, 0x2000

    .line 143
    :goto_8
    or-int/2addr v2, v11

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v10, p4

    .line 147
    :goto_9
    and-int/lit8 v11, p9, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v11, :cond_10

    .line 153
    or-int/2addr v2, v12

    .line 154
    :cond_f
    move-object/from16 v13, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int v13, v8, v12

    .line 159
    if-nez v13, :cond_f

    .line 161
    move-object/from16 v13, p5

    .line 163
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_11

    .line 169
    const/high16 v14, 0x20000

    .line 171
    goto :goto_a

    .line 172
    :cond_11
    const/high16 v14, 0x10000

    .line 174
    :goto_a
    or-int/2addr v2, v14

    .line 175
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 177
    const/high16 v15, 0x180000

    .line 179
    if-eqz v14, :cond_13

    .line 181
    or-int/2addr v2, v15

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int v14, v8, v15

    .line 187
    if-nez v14, :cond_12

    .line 189
    move-object/from16 v14, p6

    .line 191
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 194
    move-result v15

    .line 195
    if-eqz v15, :cond_14

    .line 197
    const/high16 v15, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_14
    const/high16 v15, 0x80000

    .line 202
    :goto_c
    or-int/2addr v2, v15

    .line 203
    :goto_d
    const v15, 0x92493

    .line 206
    and-int/2addr v15, v2

    .line 207
    move/from16 p7, v12

    .line 209
    const v12, 0x92492

    .line 212
    const/16 v16, 0x1

    .line 214
    if-eq v15, v12, :cond_15

    .line 216
    move/from16 v12, v16

    .line 218
    goto :goto_e

    .line 219
    :cond_15
    const/4 v12, 0x0

    .line 220
    :goto_e
    and-int/lit8 v15, v2, 0x1

    .line 222
    invoke-interface {v1, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 225
    move-result v12

    .line 226
    if-eqz v12, :cond_21

    .line 228
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 231
    and-int/lit8 v12, v8, 0x1

    .line 233
    const v15, -0xe001

    .line 236
    if-eqz v12, :cond_19

    .line 238
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 241
    move-result v12

    .line 242
    if-eqz v12, :cond_16

    .line 244
    goto :goto_f

    .line 245
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 248
    and-int/lit8 v3, p9, 0x8

    .line 250
    if-eqz v3, :cond_17

    .line 252
    and-int/lit16 v2, v2, -0x1c01

    .line 254
    :cond_17
    and-int/lit8 v3, p9, 0x10

    .line 256
    if-eqz v3, :cond_18

    .line 258
    and-int/2addr v2, v15

    .line 259
    :cond_18
    move v11, v6

    .line 260
    move-object v12, v7

    .line 261
    move-object v15, v13

    .line 262
    move-object v13, v10

    .line 263
    move-object v10, v4

    .line 264
    goto :goto_12

    .line 265
    :cond_19
    :goto_f
    if-eqz v3, :cond_1a

    .line 267
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 269
    goto :goto_10

    .line 270
    :cond_1a
    move-object v3, v4

    .line 271
    :goto_10
    if-eqz v5, :cond_1b

    .line 273
    move/from16 v6, v16

    .line 275
    :cond_1b
    and-int/lit8 v4, p9, 0x8

    .line 277
    const/4 v5, 0x6

    .line 278
    if-eqz v4, :cond_1c

    .line 280
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 282
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->u(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 285
    move-result-object v4

    .line 286
    and-int/lit16 v2, v2, -0x1c01

    .line 288
    move-object v7, v4

    .line 289
    :cond_1c
    and-int/lit8 v4, p9, 0x10

    .line 291
    if-eqz v4, :cond_1d

    .line 293
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 295
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;

    .line 298
    move-result-object v4

    .line 299
    and-int/2addr v2, v15

    .line 300
    move-object v10, v4

    .line 301
    :cond_1d
    if-eqz v11, :cond_1e

    .line 303
    const/4 v4, 0x0

    .line 304
    move-object v15, v4

    .line 305
    move v11, v6

    .line 306
    move-object v12, v7

    .line 307
    :goto_11
    move-object v13, v10

    .line 308
    move-object v10, v3

    .line 309
    goto :goto_12

    .line 310
    :cond_1e
    move v11, v6

    .line 311
    move-object v12, v7

    .line 312
    move-object v15, v13

    .line 313
    goto :goto_11

    .line 314
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 317
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_1f

    .line 323
    const/4 v3, -0x1

    .line 324
    const-string v4, "androidx.compose.material3.FilledIconButton (IconButton.kt:385)"

    .line 326
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 329
    :cond_1f
    and-int/lit8 v0, v2, 0xe

    .line 331
    or-int v0, v0, p7

    .line 333
    and-int/lit8 v3, v2, 0x70

    .line 335
    or-int/2addr v0, v3

    .line 336
    and-int/lit16 v3, v2, 0x380

    .line 338
    or-int/2addr v0, v3

    .line 339
    and-int/lit16 v3, v2, 0x1c00

    .line 341
    or-int/2addr v0, v3

    .line 342
    const v3, 0xe000

    .line 345
    and-int/2addr v3, v2

    .line 346
    or-int/2addr v0, v3

    .line 347
    shl-int/lit8 v2, v2, 0x3

    .line 349
    const/high16 v3, 0x380000

    .line 351
    and-int/2addr v3, v2

    .line 352
    or-int/2addr v0, v3

    .line 353
    const/high16 v3, 0x1c00000

    .line 355
    and-int/2addr v2, v3

    .line 356
    or-int v18, v0, v2

    .line 358
    const/4 v14, 0x0

    .line 359
    move-object/from16 v16, p6

    .line 361
    move-object/from16 v17, v1

    .line 363
    invoke-static/range {v9 .. v18}, Landroidx/compose/material3/ei;->U(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 366
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 369
    move-result v0

    .line 370
    if-eqz v0, :cond_20

    .line 372
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 375
    :cond_20
    move-object v2, v10

    .line 376
    move v3, v11

    .line 377
    move-object v4, v12

    .line 378
    move-object v5, v13

    .line 379
    move-object v6, v15

    .line 380
    goto :goto_13

    .line 381
    :cond_21
    move-object/from16 v17, v1

    .line 383
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 386
    move-object v2, v4

    .line 387
    move v3, v6

    .line 388
    move-object v4, v7

    .line 389
    move-object v5, v10

    .line 390
    move-object v6, v13

    .line 391
    :goto_13
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 394
    move-result-object v10

    .line 395
    if-eqz v10, :cond_22

    .line 397
    new-instance v0, Landroidx/compose/material3/ai;

    .line 399
    move-object/from16 v1, p0

    .line 401
    move-object/from16 v7, p6

    .line 403
    move/from16 v9, p9

    .line 405
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/ai;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 408
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 410
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 413
    :cond_22
    return-void
.end method

.method private static final u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/ei;->t(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final v(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/material3/oi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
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
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/oi;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v9, p9

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, -0x2a8c2c33

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 20
    move/from16 v11, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 25
    move/from16 v11, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v12, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 52
    move-object/from16 v12, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v10, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v9, 0x180

    .line 79
    if-nez v4, :cond_6

    .line 81
    move-object/from16 v4, p2

    .line 83
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 89
    const/16 v5, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v10, 0x8

    .line 97
    if-eqz v5, :cond_a

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    :cond_9
    move/from16 v6, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v6, v9, 0xc00

    .line 106
    if-nez v6, :cond_9

    .line 108
    move/from16 v6, p3

    .line 110
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_b

    .line 116
    const/16 v7, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v7, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v7

    .line 122
    :goto_7
    and-int/lit16 v7, v9, 0x6000

    .line 124
    if-nez v7, :cond_e

    .line 126
    and-int/lit8 v7, v10, 0x10

    .line 128
    if-nez v7, :cond_c

    .line 130
    move-object/from16 v7, p4

    .line 132
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v8

    .line 136
    if-eqz v8, :cond_d

    .line 138
    const/16 v8, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v7, p4

    .line 143
    :cond_d
    const/16 v8, 0x2000

    .line 145
    :goto_8
    or-int/2addr v2, v8

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v7, p4

    .line 149
    :goto_9
    const/high16 v8, 0x30000

    .line 151
    and-int/2addr v8, v9

    .line 152
    if-nez v8, :cond_11

    .line 154
    and-int/lit8 v8, v10, 0x20

    .line 156
    if-nez v8, :cond_f

    .line 158
    move-object/from16 v8, p5

    .line 160
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_10

    .line 166
    const/high16 v13, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v8, p5

    .line 171
    :cond_10
    const/high16 v13, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v13

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v8, p5

    .line 177
    :goto_b
    and-int/lit8 v13, v10, 0x40

    .line 179
    const/high16 v14, 0x180000

    .line 181
    if-eqz v13, :cond_13

    .line 183
    or-int/2addr v2, v14

    .line 184
    :cond_12
    move-object/from16 v15, p6

    .line 186
    goto :goto_d

    .line 187
    :cond_13
    and-int v15, v9, v14

    .line 189
    if-nez v15, :cond_12

    .line 191
    move-object/from16 v15, p6

    .line 193
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 196
    move-result v16

    .line 197
    if-eqz v16, :cond_14

    .line 199
    const/high16 v16, 0x100000

    .line 201
    goto :goto_c

    .line 202
    :cond_14
    const/high16 v16, 0x80000

    .line 204
    :goto_c
    or-int v2, v2, v16

    .line 206
    :goto_d
    move/from16 p8, v14

    .line 208
    and-int/lit16 v14, v10, 0x80

    .line 210
    const/high16 v16, 0xc00000

    .line 212
    if-eqz v14, :cond_16

    .line 214
    or-int v2, v2, v16

    .line 216
    :cond_15
    move-object/from16 v14, p7

    .line 218
    goto :goto_f

    .line 219
    :cond_16
    and-int v14, v9, v16

    .line 221
    if-nez v14, :cond_15

    .line 223
    move-object/from16 v14, p7

    .line 225
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 228
    move-result v16

    .line 229
    if-eqz v16, :cond_17

    .line 231
    const/high16 v16, 0x800000

    .line 233
    goto :goto_e

    .line 234
    :cond_17
    const/high16 v16, 0x400000

    .line 236
    :goto_e
    or-int v2, v2, v16

    .line 238
    :goto_f
    const v16, 0x492493

    .line 241
    and-int v0, v2, v16

    .line 243
    move/from16 v16, v2

    .line 245
    const v2, 0x492492

    .line 248
    move/from16 v19, v3

    .line 250
    const/4 v3, 0x0

    .line 251
    if-eq v0, v2, :cond_18

    .line 253
    const/4 v0, 0x1

    .line 254
    goto :goto_10

    .line 255
    :cond_18
    move v0, v3

    .line 256
    :goto_10
    and-int/lit8 v2, v16, 0x1

    .line 258
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_25

    .line 264
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 267
    and-int/lit8 v0, v9, 0x1

    .line 269
    const/4 v2, 0x0

    .line 270
    const v20, -0x70001

    .line 273
    const v21, -0xe001

    .line 276
    if-eqz v0, :cond_1d

    .line 278
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 281
    move-result v0

    .line 282
    if-eqz v0, :cond_19

    .line 284
    goto :goto_12

    .line 285
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 288
    and-int/lit8 v0, v10, 0x10

    .line 290
    if-eqz v0, :cond_1a

    .line 292
    and-int v0, v16, v21

    .line 294
    goto :goto_11

    .line 295
    :cond_1a
    move/from16 v0, v16

    .line 297
    :goto_11
    and-int/lit8 v5, v10, 0x20

    .line 299
    if-eqz v5, :cond_1b

    .line 301
    and-int v0, v0, v20

    .line 303
    :cond_1b
    move v5, v0

    .line 304
    move-object v0, v4

    .line 305
    :cond_1c
    move v14, v6

    .line 306
    move-object/from16 v16, v8

    .line 308
    move-object/from16 v18, v15

    .line 310
    const/4 v4, 0x1

    .line 311
    move-object v15, v7

    .line 312
    goto :goto_15

    .line 313
    :cond_1d
    :goto_12
    if-eqz v19, :cond_1e

    .line 315
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 317
    goto :goto_13

    .line 318
    :cond_1e
    move-object v0, v4

    .line 319
    :goto_13
    if-eqz v5, :cond_1f

    .line 321
    const/4 v6, 0x1

    .line 322
    :cond_1f
    and-int/lit8 v4, v10, 0x10

    .line 324
    const/4 v5, 0x6

    .line 325
    if-eqz v4, :cond_20

    .line 327
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 329
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->u(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 332
    move-result-object v4

    .line 333
    and-int v7, v16, v21

    .line 335
    move/from16 v16, v7

    .line 337
    move-object v7, v4

    .line 338
    :cond_20
    and-int/lit8 v4, v10, 0x20

    .line 340
    if-eqz v4, :cond_21

    .line 342
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 344
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->k(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;

    .line 347
    move-result-object v4

    .line 348
    and-int v5, v16, v20

    .line 350
    move-object v8, v4

    .line 351
    goto :goto_14

    .line 352
    :cond_21
    move/from16 v5, v16

    .line 354
    :goto_14
    if-eqz v13, :cond_1c

    .line 356
    move-object/from16 v18, v2

    .line 358
    move v14, v6

    .line 359
    move-object v15, v7

    .line 360
    move-object/from16 v16, v8

    .line 362
    const/4 v4, 0x1

    .line 363
    :goto_15
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 366
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 369
    move-result v6

    .line 370
    if-eqz v6, :cond_22

    .line 372
    const/4 v6, -0x1

    .line 373
    const-string v7, "androidx.compose.material3.FilledIconToggleButton (IconButton.kt:438)"

    .line 375
    const v8, -0x2a8c2c33

    .line 378
    invoke-static {v8, v5, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 381
    :cond_22
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 384
    move-result-object v6

    .line 385
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 387
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 390
    move-result-object v7

    .line 391
    if-ne v6, v7, :cond_23

    .line 393
    new-instance v6, Landroidx/compose/material3/th;

    .line 395
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 398
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 401
    :cond_23
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 403
    invoke-static {v0, v3, v6, v4, v2}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 406
    move-result-object v13

    .line 407
    and-int/lit8 v2, v5, 0xe

    .line 409
    or-int v2, v2, p8

    .line 411
    and-int/lit8 v3, v5, 0x70

    .line 413
    or-int/2addr v2, v3

    .line 414
    and-int/lit16 v3, v5, 0x1c00

    .line 416
    or-int/2addr v2, v3

    .line 417
    const v3, 0xe000

    .line 420
    and-int/2addr v3, v5

    .line 421
    or-int/2addr v2, v3

    .line 422
    const/high16 v3, 0x70000

    .line 424
    and-int/2addr v3, v5

    .line 425
    or-int/2addr v2, v3

    .line 426
    shl-int/lit8 v3, v5, 0x3

    .line 428
    const/high16 v4, 0x1c00000

    .line 430
    and-int/2addr v4, v3

    .line 431
    or-int/2addr v2, v4

    .line 432
    const/high16 v4, 0xe000000

    .line 434
    and-int/2addr v3, v4

    .line 435
    or-int v21, v2, v3

    .line 437
    const/16 v17, 0x0

    .line 439
    move-object/from16 v19, p7

    .line 441
    move-object/from16 v20, v1

    .line 443
    invoke-static/range {v11 .. v21}, Landroidx/compose/material3/ei;->X(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 446
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_24

    .line 452
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 455
    :cond_24
    move-object v3, v0

    .line 456
    move v4, v14

    .line 457
    move-object v5, v15

    .line 458
    move-object/from16 v6, v16

    .line 460
    move-object/from16 v7, v18

    .line 462
    goto :goto_16

    .line 463
    :cond_25
    move-object/from16 v20, v1

    .line 465
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->E()V

    .line 468
    move-object v3, v4

    .line 469
    move v4, v6

    .line 470
    move-object v5, v7

    .line 471
    move-object v6, v8

    .line 472
    move-object v7, v15

    .line 473
    :goto_16
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 476
    move-result-object v11

    .line 477
    if-eqz v11, :cond_26

    .line 479
    new-instance v0, Landroidx/compose/material3/uh;

    .line 481
    move/from16 v1, p0

    .line 483
    move-object/from16 v2, p1

    .line 485
    move-object/from16 v8, p7

    .line 487
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/uh;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 490
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 492
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 495
    :cond_26
    return-void
.end method

.method private static final w(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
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

.method private static final x(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ei;->v(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static final y(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 19
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/jh;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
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
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/jh;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v8, p8

    .line 3
    const v0, -0x17caf9fa

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 18
    move-object/from16 v9, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    move-object/from16 v9, p0

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_4

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 50
    if-nez v4, :cond_3

    .line 52
    move-object/from16 v4, p1

    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 60
    const/16 v5, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 68
    if-eqz v5, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move/from16 v6, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 77
    if-nez v6, :cond_6

    .line 79
    move/from16 v6, p2

    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 87
    const/16 v7, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit16 v7, v8, 0xc00

    .line 95
    if-nez v7, :cond_b

    .line 97
    and-int/lit8 v7, p9, 0x8

    .line 99
    if-nez v7, :cond_9

    .line 101
    move-object/from16 v7, p3

    .line 103
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v10

    .line 107
    if-eqz v10, :cond_a

    .line 109
    const/16 v10, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move-object/from16 v7, p3

    .line 114
    :cond_a
    const/16 v10, 0x400

    .line 116
    :goto_6
    or-int/2addr v2, v10

    .line 117
    goto :goto_7

    .line 118
    :cond_b
    move-object/from16 v7, p3

    .line 120
    :goto_7
    and-int/lit16 v10, v8, 0x6000

    .line 122
    if-nez v10, :cond_e

    .line 124
    and-int/lit8 v10, p9, 0x10

    .line 126
    if-nez v10, :cond_c

    .line 128
    move-object/from16 v10, p4

    .line 130
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v11

    .line 134
    if-eqz v11, :cond_d

    .line 136
    const/16 v11, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v10, p4

    .line 141
    :cond_d
    const/16 v11, 0x2000

    .line 143
    :goto_8
    or-int/2addr v2, v11

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v10, p4

    .line 147
    :goto_9
    and-int/lit8 v11, p9, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v11, :cond_10

    .line 153
    or-int/2addr v2, v12

    .line 154
    :cond_f
    move-object/from16 v13, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int v13, v8, v12

    .line 159
    if-nez v13, :cond_f

    .line 161
    move-object/from16 v13, p5

    .line 163
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_11

    .line 169
    const/high16 v14, 0x20000

    .line 171
    goto :goto_a

    .line 172
    :cond_11
    const/high16 v14, 0x10000

    .line 174
    :goto_a
    or-int/2addr v2, v14

    .line 175
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 177
    const/high16 v15, 0x180000

    .line 179
    if-eqz v14, :cond_13

    .line 181
    or-int/2addr v2, v15

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int v14, v8, v15

    .line 187
    if-nez v14, :cond_12

    .line 189
    move-object/from16 v14, p6

    .line 191
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 194
    move-result v15

    .line 195
    if-eqz v15, :cond_14

    .line 197
    const/high16 v15, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_14
    const/high16 v15, 0x80000

    .line 202
    :goto_c
    or-int/2addr v2, v15

    .line 203
    :goto_d
    const v15, 0x92493

    .line 206
    and-int/2addr v15, v2

    .line 207
    move/from16 p7, v12

    .line 209
    const v12, 0x92492

    .line 212
    const/16 v16, 0x1

    .line 214
    if-eq v15, v12, :cond_15

    .line 216
    move/from16 v12, v16

    .line 218
    goto :goto_e

    .line 219
    :cond_15
    const/4 v12, 0x0

    .line 220
    :goto_e
    and-int/lit8 v15, v2, 0x1

    .line 222
    invoke-interface {v1, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 225
    move-result v12

    .line 226
    if-eqz v12, :cond_21

    .line 228
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 231
    and-int/lit8 v12, v8, 0x1

    .line 233
    const v15, -0xe001

    .line 236
    if-eqz v12, :cond_19

    .line 238
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 241
    move-result v12

    .line 242
    if-eqz v12, :cond_16

    .line 244
    goto :goto_f

    .line 245
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 248
    and-int/lit8 v3, p9, 0x8

    .line 250
    if-eqz v3, :cond_17

    .line 252
    and-int/lit16 v2, v2, -0x1c01

    .line 254
    :cond_17
    and-int/lit8 v3, p9, 0x10

    .line 256
    if-eqz v3, :cond_18

    .line 258
    and-int/2addr v2, v15

    .line 259
    :cond_18
    move v11, v6

    .line 260
    move-object v12, v7

    .line 261
    move-object v15, v13

    .line 262
    move-object v13, v10

    .line 263
    move-object v10, v4

    .line 264
    goto :goto_12

    .line 265
    :cond_19
    :goto_f
    if-eqz v3, :cond_1a

    .line 267
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 269
    goto :goto_10

    .line 270
    :cond_1a
    move-object v3, v4

    .line 271
    :goto_10
    if-eqz v5, :cond_1b

    .line 273
    move/from16 v6, v16

    .line 275
    :cond_1b
    and-int/lit8 v4, p9, 0x8

    .line 277
    const/4 v5, 0x6

    .line 278
    if-eqz v4, :cond_1c

    .line 280
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 282
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->u(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 285
    move-result-object v4

    .line 286
    and-int/lit16 v2, v2, -0x1c01

    .line 288
    move-object v7, v4

    .line 289
    :cond_1c
    and-int/lit8 v4, p9, 0x10

    .line 291
    if-eqz v4, :cond_1d

    .line 293
    sget-object v4, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 295
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/kh;->m(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;

    .line 298
    move-result-object v4

    .line 299
    and-int/2addr v2, v15

    .line 300
    move-object v10, v4

    .line 301
    :cond_1d
    if-eqz v11, :cond_1e

    .line 303
    const/4 v4, 0x0

    .line 304
    move-object v15, v4

    .line 305
    move v11, v6

    .line 306
    move-object v12, v7

    .line 307
    :goto_11
    move-object v13, v10

    .line 308
    move-object v10, v3

    .line 309
    goto :goto_12

    .line 310
    :cond_1e
    move v11, v6

    .line 311
    move-object v12, v7

    .line 312
    move-object v15, v13

    .line 313
    goto :goto_11

    .line 314
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 317
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_1f

    .line 323
    const/4 v3, -0x1

    .line 324
    const-string v4, "androidx.compose.material3.FilledTonalIconButton (IconButton.kt:495)"

    .line 326
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 329
    :cond_1f
    and-int/lit8 v0, v2, 0xe

    .line 331
    or-int v0, v0, p7

    .line 333
    and-int/lit8 v3, v2, 0x70

    .line 335
    or-int/2addr v0, v3

    .line 336
    and-int/lit16 v3, v2, 0x380

    .line 338
    or-int/2addr v0, v3

    .line 339
    and-int/lit16 v3, v2, 0x1c00

    .line 341
    or-int/2addr v0, v3

    .line 342
    const v3, 0xe000

    .line 345
    and-int/2addr v3, v2

    .line 346
    or-int/2addr v0, v3

    .line 347
    shl-int/lit8 v2, v2, 0x3

    .line 349
    const/high16 v3, 0x380000

    .line 351
    and-int/2addr v3, v2

    .line 352
    or-int/2addr v0, v3

    .line 353
    const/high16 v3, 0x1c00000

    .line 355
    and-int/2addr v2, v3

    .line 356
    or-int v18, v0, v2

    .line 358
    const/4 v14, 0x0

    .line 359
    move-object/from16 v16, p6

    .line 361
    move-object/from16 v17, v1

    .line 363
    invoke-static/range {v9 .. v18}, Landroidx/compose/material3/ei;->U(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 366
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 369
    move-result v0

    .line 370
    if-eqz v0, :cond_20

    .line 372
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 375
    :cond_20
    move-object v2, v10

    .line 376
    move v3, v11

    .line 377
    move-object v4, v12

    .line 378
    move-object v5, v13

    .line 379
    move-object v6, v15

    .line 380
    goto :goto_13

    .line 381
    :cond_21
    move-object/from16 v17, v1

    .line 383
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 386
    move-object v2, v4

    .line 387
    move v3, v6

    .line 388
    move-object v4, v7

    .line 389
    move-object v5, v10

    .line 390
    move-object v6, v13

    .line 391
    :goto_13
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 394
    move-result-object v10

    .line 395
    if-eqz v10, :cond_22

    .line 397
    new-instance v0, Landroidx/compose/material3/ci;

    .line 399
    move-object/from16 v1, p0

    .line 401
    move-object/from16 v7, p6

    .line 403
    move/from16 v9, p9

    .line 405
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/ci;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 408
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 410
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 413
    :cond_22
    return-void
.end method

.method private static final z(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/ei;->y(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method
