.class public final Landroidx/compose/ui/window/c;
.super Ljava/lang/Object;
.source "AndroidPopup.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1140:1\n32#2:1141\n80#3:1142\n1047#4,6:1143\n1047#4,6:1153\n1047#4,6:1160\n1047#4,6:1166\n1047#4,6:1172\n1047#4,6:1178\n1047#4,6:1184\n1047#4,6:1190\n1047#4,6:1196\n1047#4,6:1227\n75#5:1149\n75#5:1150\n75#5:1151\n75#5:1152\n75#5:1159\n81#6,6:1202\n88#6,6:1217\n96#6:1226\n81#6,6:1233\n88#6,6:1248\n96#6:1257\n402#7,9:1208\n411#7,3:1223\n402#7,9:1239\n411#7,3:1254\n85#8:1258\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n*L\n123#1:1141\n123#1:1142\n389#1:1143,6\n425#1:1153,6\n428#1:1160,6\n458#1:1166,6\n473#1:1172,6\n482#1:1178,6\n494#1:1184,6\n507#1:1190,6\n515#1:1196,6\n569#1:1227,6\n419#1:1149\n420#1:1150\n421#1:1151\n422#1:1152\n427#1:1159\n504#1:1202,6\n504#1:1217,6\n504#1:1226\n569#1:1233,6\n569#1:1248,6\n569#1:1257\n504#1:1208,9\n504#1:1223,3\n569#1:1239,9\n569#1:1254,3\n424#1:1258\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\u001aR\u0010\u000b\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001aF\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\tH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a*\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\tH\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a-\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0013\u0008\u0008\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\tH\u0083\u0008\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020\u0011*\u00020!H\u0000\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u001b\u0010%\u001a\u00020\u0016*\u00020\u00072\u0006\u0010$\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020\'H\u0002\u00a2\u0006\u0004\u0008)\u0010*\u001a#\u0010-\u001a\u00020\u00112\u0006\u0010+\u001a\u00020!2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010\u0019H\u0007\u00a2\u0006\u0004\u0008-\u0010.\"\u0014\u00100\u001a\u00020\u00168\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010/\" \u00106\u001a\u0008\u0012\u0004\u0012\u00020\u0019018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u00105\" \u00108\u001a\u0008\u0012\u0004\u0012\u00020\u0011018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u00103\u001a\u0004\u00087\u00105\u00a8\u0006:\u00b2\u0006\u0017\u00109\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\t8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/e;",
        "alignment",
        "Landroidx/compose/ui/unit/r;",
        "offset",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Landroidx/compose/ui/window/w;",
        "properties",
        "Landroidx/compose/runtime/q;",
        "content",
        "c",
        "(Landroidx/compose/ui/e;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/window/v;",
        "popupPositionProvider",
        "a",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "",
        "focusable",
        "Landroidx/compose/ui/window/x;",
        "securePolicy",
        "clippingEnabled",
        "",
        "j",
        "(ZLandroidx/compose/ui/window/x;Z)I",
        "",
        "tag",
        "d",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "e",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroid/view/View;",
        "n",
        "(Landroid/view/View;)Z",
        "isParentFlagSecureEnabled",
        "k",
        "(Landroidx/compose/ui/window/w;Z)I",
        "Landroid/graphics/Rect;",
        "Landroidx/compose/ui/unit/t;",
        "q",
        "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;",
        "view",
        "testTag",
        "o",
        "(Landroid/view/View;Ljava/lang/String;)Z",
        "I",
        "PopupPropertiesBaseFlags",
        "Landroidx/compose/runtime/g6;",
        "b",
        "Landroidx/compose/runtime/g6;",
        "m",
        "()Landroidx/compose/runtime/g6;",
        "LocalPopupTestTag",
        "l",
        "LocalIsInPopupLayout",
        "currentContent",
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
        "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1140:1\n32#2:1141\n80#3:1142\n1047#4,6:1143\n1047#4,6:1153\n1047#4,6:1160\n1047#4,6:1166\n1047#4,6:1172\n1047#4,6:1178\n1047#4,6:1184\n1047#4,6:1190\n1047#4,6:1196\n1047#4,6:1227\n75#5:1149\n75#5:1150\n75#5:1151\n75#5:1152\n75#5:1159\n81#6,6:1202\n88#6,6:1217\n96#6:1226\n81#6,6:1233\n88#6,6:1248\n96#6:1257\n402#7,9:1208\n411#7,3:1223\n402#7,9:1239\n411#7,3:1254\n85#8:1258\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n*L\n123#1:1141\n123#1:1142\n389#1:1143,6\n425#1:1153,6\n428#1:1160,6\n458#1:1166,6\n473#1:1172,6\n482#1:1178,6\n494#1:1184,6\n507#1:1190,6\n515#1:1196,6\n569#1:1227,6\n419#1:1149\n420#1:1150\n421#1:1151\n422#1:1152\n427#1:1159\n504#1:1202,6\n504#1:1217,6\n504#1:1226\n569#1:1233,6\n569#1:1248,6\n569#1:1257\n504#1:1208,9\n504#1:1223,3\n569#1:1239,9\n569#1:1254,3\n424#1:1258\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x40000

.field private static final b:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/window/c$b;->b:Landroidx/compose/ui/window/c$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {v1, v0, v2, v1}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/compose/ui/window/c;->b:Landroidx/compose/runtime/g6;

    .line 11
    sget-object v0, Landroidx/compose/ui/window/c$a;->b:Landroidx/compose/ui/window/c$a;

    .line 13
    invoke-static {v1, v0, v2, v1}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/compose/ui/window/c;->c:Landroidx/compose/runtime/g6;

    .line 19
    return-void
.end method

.method public static final a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 29
    .param p0    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/w;
        .annotation build Lqd/m;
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
        endOffset = 0x5f0d
        key = -0x699ff8ef
        startOffset = 0x4de1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/w;",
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
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v12, p3

    .line 5
    move/from16 v13, p5

    .line 7
    const v0, -0x699ff8ef

    .line 10
    move-object/from16 v2, p4

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v14

    .line 16
    and-int/lit8 v2, v13, 0x6

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v13

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v13

    .line 32
    :goto_1
    and-int/lit8 v3, p6, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 38
    :cond_2
    move-object/from16 v5, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v5, v13, 0x30

    .line 43
    if-nez v5, :cond_2

    .line 45
    move-object/from16 v5, p1

    .line 47
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 53
    const/16 v6, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 58
    :goto_2
    or-int/2addr v2, v6

    .line 59
    :goto_3
    and-int/lit8 v6, p6, 0x4

    .line 61
    if-eqz v6, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v8, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v8, v13, 0x180

    .line 70
    if-nez v8, :cond_5

    .line 72
    move-object/from16 v8, p2

    .line 74
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_7

    .line 80
    const/16 v9, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v9, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v9

    .line 86
    :goto_5
    and-int/lit16 v9, v13, 0xc00

    .line 88
    if-nez v9, :cond_9

    .line 90
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 93
    move-result v9

    .line 94
    if-eqz v9, :cond_8

    .line 96
    const/16 v9, 0x800

    .line 98
    goto :goto_6

    .line 99
    :cond_8
    const/16 v9, 0x400

    .line 101
    :goto_6
    or-int/2addr v2, v9

    .line 102
    :cond_9
    and-int/lit16 v9, v2, 0x493

    .line 104
    const/4 v10, 0x1

    .line 105
    const/16 v11, 0x492

    .line 107
    const/4 v15, 0x0

    .line 108
    if-eq v9, v11, :cond_a

    .line 110
    move v9, v10

    .line 111
    goto :goto_7

    .line 112
    :cond_a
    move v9, v15

    .line 113
    :goto_7
    and-int/lit8 v11, v2, 0x1

    .line 115
    invoke-interface {v14, v9, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 118
    move-result v9

    .line 119
    if-eqz v9, :cond_24

    .line 121
    const/4 v9, 0x0

    .line 122
    if-eqz v3, :cond_b

    .line 124
    move-object/from16 v18, v9

    .line 126
    goto :goto_8

    .line 127
    :cond_b
    move-object/from16 v18, v5

    .line 129
    :goto_8
    if-eqz v6, :cond_c

    .line 131
    new-instance v19, Landroidx/compose/ui/window/w;

    .line 133
    const/16 v23, 0x0

    .line 135
    const/16 v24, 0x0

    .line 137
    const/16 v20, 0x0

    .line 139
    const/16 v21, 0x0

    .line 141
    const/16 v22, 0x0

    .line 143
    const/16 v25, 0x1f

    .line 145
    const/16 v26, 0x0

    .line 147
    invoke-direct/range {v19 .. v26}, Landroidx/compose/ui/window/w;-><init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 150
    goto :goto_9

    .line 151
    :cond_c
    move-object/from16 v19, v8

    .line 153
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 156
    move-result v3

    .line 157
    if-eqz v3, :cond_d

    .line 159
    const/4 v3, -0x1

    .line 160
    const-string v5, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:417)"

    .line 162
    invoke-static {v0, v2, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 165
    :cond_d
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 168
    move-result-object v0

    .line 169
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Landroid/view/View;

    .line 175
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 178
    move-result-object v3

    .line 179
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 182
    move-result-object v3

    .line 183
    move-object v5, v3

    .line 184
    check-cast v5, Landroidx/compose/ui/unit/e;

    .line 186
    sget-object v3, Landroidx/compose/ui/window/c;->b:Landroidx/compose/runtime/g6;

    .line 188
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 191
    move-result-object v3

    .line 192
    move-object/from16 v20, v3

    .line 194
    check-cast v20, Ljava/lang/String;

    .line 196
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 199
    move-result-object v3

    .line 200
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 203
    move-result-object v3

    .line 204
    move-object/from16 v21, v3

    .line 206
    check-cast v21, Landroidx/compose/ui/unit/x;

    .line 208
    invoke-static {v14, v15}, Landroidx/compose/runtime/a0;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/m0;

    .line 211
    move-result-object v3

    .line 212
    shr-int/lit8 v6, v2, 0x9

    .line 214
    and-int/lit8 v6, v6, 0xe

    .line 216
    invoke-static {v12, v14, v6}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 219
    move-result-object v6

    .line 220
    new-array v8, v15, [Ljava/lang/Object;

    .line 222
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 225
    move-result-object v11

    .line 226
    sget-object v22, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 228
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 231
    move-result-object v4

    .line 232
    if-ne v11, v4, :cond_e

    .line 234
    sget-object v11, Landroidx/compose/ui/window/c$k;->b:Landroidx/compose/ui/window/c$k;

    .line 236
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 239
    :cond_e
    check-cast v11, Lkotlin/jvm/functions/Function0;

    .line 241
    const/16 v4, 0x30

    .line 243
    invoke-static {v8, v11, v14, v4}, Landroidx/compose/runtime/saveable/j;->m([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 246
    move-result-object v4

    .line 247
    check-cast v4, Ljava/util/UUID;

    .line 249
    sget-object v8, Landroidx/compose/ui/window/c;->c:Landroidx/compose/runtime/g6;

    .line 251
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 254
    move-result-object v8

    .line 255
    check-cast v8, Ljava/lang/Boolean;

    .line 257
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 260
    move-result v8

    .line 261
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 264
    move-result-object v11

    .line 265
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 268
    move-result-object v7

    .line 269
    if-ne v11, v7, :cond_f

    .line 271
    move-object v7, v4

    .line 272
    move-object v4, v0

    .line 273
    new-instance v0, Landroidx/compose/ui/window/PopupLayout;

    .line 275
    const/4 v11, 0x0

    .line 276
    move-object/from16 v23, v9

    .line 278
    const/4 v9, 0x0

    .line 279
    move/from16 v24, v10

    .line 281
    const/16 v10, 0x100

    .line 283
    move/from16 v27, v2

    .line 285
    move-object/from16 v28, v3

    .line 287
    move-object v15, v6

    .line 288
    move-object/from16 v2, v19

    .line 290
    move-object/from16 v3, v20

    .line 292
    move-object v6, v1

    .line 293
    move-object/from16 v1, v18

    .line 295
    invoke-direct/range {v0 .. v11}, Landroidx/compose/ui/window/PopupLayout;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;ZLandroidx/compose/ui/window/p;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 298
    move-object v1, v6

    .line 299
    new-instance v2, Landroidx/compose/ui/window/c$l;

    .line 301
    invoke-direct {v2, v0, v15}, Landroidx/compose/ui/window/c$l;-><init>(Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/runtime/d9;)V

    .line 304
    new-instance v4, Landroidx/compose/runtime/internal/z;

    .line 306
    const v5, -0x11bbdae4

    .line 309
    const/4 v6, 0x1

    .line 310
    invoke-direct {v4, v5, v6, v2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 313
    move-object/from16 v2, v28

    .line 315
    invoke-virtual {v0, v2, v4}, Landroidx/compose/ui/window/PopupLayout;->Z(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V

    .line 318
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 321
    move-object v11, v0

    .line 322
    goto :goto_a

    .line 323
    :cond_f
    move/from16 v27, v2

    .line 325
    move v6, v10

    .line 326
    move-object/from16 v3, v20

    .line 328
    :goto_a
    check-cast v11, Landroidx/compose/ui/window/PopupLayout;

    .line 330
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 333
    move-result v0

    .line 334
    move/from16 v2, v27

    .line 336
    and-int/lit8 v4, v2, 0x70

    .line 338
    const/16 v5, 0x20

    .line 340
    if-ne v4, v5, :cond_10

    .line 342
    move v10, v6

    .line 343
    goto :goto_b

    .line 344
    :cond_10
    const/4 v10, 0x0

    .line 345
    :goto_b
    or-int/2addr v0, v10

    .line 346
    and-int/lit16 v7, v2, 0x380

    .line 348
    const/16 v8, 0x100

    .line 350
    if-ne v7, v8, :cond_11

    .line 352
    move v10, v6

    .line 353
    goto :goto_c

    .line 354
    :cond_11
    const/4 v10, 0x0

    .line 355
    :goto_c
    or-int/2addr v0, v10

    .line 356
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 359
    move-result v9

    .line 360
    or-int/2addr v0, v9

    .line 361
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Enum;->ordinal()I

    .line 364
    move-result v9

    .line 365
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 368
    move-result v9

    .line 369
    or-int/2addr v0, v9

    .line 370
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 373
    move-result-object v9

    .line 374
    if-nez v0, :cond_12

    .line 376
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 379
    move-result-object v0

    .line 380
    if-ne v9, v0, :cond_13

    .line 382
    :cond_12
    new-instance v16, Landroidx/compose/ui/window/c$d;

    .line 384
    move-object/from16 v20, v3

    .line 386
    move-object/from16 v17, v11

    .line 388
    invoke-direct/range {v16 .. v21}, Landroidx/compose/ui/window/c$d;-><init>(Landroidx/compose/ui/window/PopupLayout;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 391
    move-object/from16 v9, v16

    .line 393
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 396
    :cond_13
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 398
    const/4 v0, 0x0

    .line 399
    invoke-static {v11, v9, v14, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 402
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 405
    move-result v0

    .line 406
    if-ne v4, v5, :cond_14

    .line 408
    move v10, v6

    .line 409
    goto :goto_d

    .line 410
    :cond_14
    const/4 v10, 0x0

    .line 411
    :goto_d
    or-int/2addr v0, v10

    .line 412
    if-ne v7, v8, :cond_15

    .line 414
    move v10, v6

    .line 415
    goto :goto_e

    .line 416
    :cond_15
    const/4 v10, 0x0

    .line 417
    :goto_e
    or-int/2addr v0, v10

    .line 418
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 421
    move-result v4

    .line 422
    or-int/2addr v0, v4

    .line 423
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Enum;->ordinal()I

    .line 426
    move-result v4

    .line 427
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 430
    move-result v4

    .line 431
    or-int/2addr v0, v4

    .line 432
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 435
    move-result-object v4

    .line 436
    if-nez v0, :cond_17

    .line 438
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 441
    move-result-object v0

    .line 442
    if-ne v4, v0, :cond_16

    .line 444
    goto :goto_f

    .line 445
    :cond_16
    move-object/from16 v3, v21

    .line 447
    goto :goto_10

    .line 448
    :cond_17
    :goto_f
    new-instance v16, Landroidx/compose/ui/window/c$e;

    .line 450
    move-object/from16 v20, v3

    .line 452
    move-object/from16 v17, v11

    .line 454
    invoke-direct/range {v16 .. v21}, Landroidx/compose/ui/window/c$e;-><init>(Landroidx/compose/ui/window/PopupLayout;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 457
    move-object/from16 v4, v16

    .line 459
    move-object/from16 v3, v21

    .line 461
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 464
    :goto_10
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 466
    const/4 v0, 0x0

    .line 467
    invoke-static {v4, v14, v0}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 470
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 473
    move-result v0

    .line 474
    and-int/lit8 v2, v2, 0xe

    .line 476
    const/4 v4, 0x4

    .line 477
    if-ne v2, v4, :cond_18

    .line 479
    move v10, v6

    .line 480
    goto :goto_11

    .line 481
    :cond_18
    const/4 v10, 0x0

    .line 482
    :goto_11
    or-int/2addr v0, v10

    .line 483
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 486
    move-result-object v4

    .line 487
    if-nez v0, :cond_19

    .line 489
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 492
    move-result-object v0

    .line 493
    if-ne v4, v0, :cond_1a

    .line 495
    :cond_19
    new-instance v4, Landroidx/compose/ui/window/c$f;

    .line 497
    invoke-direct {v4, v11, v1}, Landroidx/compose/ui/window/c$f;-><init>(Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/ui/window/v;)V

    .line 500
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 503
    :cond_1a
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 505
    invoke-static {v1, v4, v14, v2}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 508
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 511
    move-result v0

    .line 512
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 515
    move-result-object v2

    .line 516
    if-nez v0, :cond_1c

    .line 518
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 521
    move-result-object v0

    .line 522
    if-ne v2, v0, :cond_1b

    .line 524
    goto :goto_12

    .line 525
    :cond_1b
    const/4 v0, 0x0

    .line 526
    goto :goto_13

    .line 527
    :cond_1c
    :goto_12
    new-instance v2, Landroidx/compose/ui/window/c$g;

    .line 529
    const/4 v0, 0x0

    .line 530
    invoke-direct {v2, v11, v0}, Landroidx/compose/ui/window/c$g;-><init>(Landroidx/compose/ui/window/PopupLayout;Lkotlin/coroutines/Continuation;)V

    .line 533
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 536
    :goto_13
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 538
    const/4 v4, 0x0

    .line 539
    invoke-static {v11, v2, v14, v4}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 542
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 544
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 547
    move-result v4

    .line 548
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 551
    move-result-object v5

    .line 552
    if-nez v4, :cond_1d

    .line 554
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 557
    move-result-object v4

    .line 558
    if-ne v5, v4, :cond_1e

    .line 560
    :cond_1d
    new-instance v5, Landroidx/compose/ui/window/c$h;

    .line 562
    invoke-direct {v5, v11}, Landroidx/compose/ui/window/c$h;-><init>(Landroidx/compose/ui/window/PopupLayout;)V

    .line 565
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 568
    :cond_1e
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 570
    invoke-static {v2, v5}, Landroidx/compose/ui/layout/x1;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 573
    move-result-object v2

    .line 574
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 577
    move-result v4

    .line 578
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 581
    move-result v5

    .line 582
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 585
    move-result v5

    .line 586
    or-int/2addr v4, v5

    .line 587
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 590
    move-result-object v5

    .line 591
    if-nez v4, :cond_1f

    .line 593
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 596
    move-result-object v4

    .line 597
    if-ne v5, v4, :cond_20

    .line 599
    :cond_1f
    new-instance v5, Landroidx/compose/ui/window/c$i;

    .line 601
    invoke-direct {v5, v11, v3}, Landroidx/compose/ui/window/c$i;-><init>(Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/ui/unit/x;)V

    .line 604
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 607
    :cond_20
    check-cast v5, Landroidx/compose/ui/layout/f1;

    .line 609
    const/4 v4, 0x0

    .line 610
    invoke-static {v14, v4}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 613
    move-result-wide v3

    .line 614
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 617
    move-result v3

    .line 618
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 621
    move-result-object v4

    .line 622
    invoke-static {v14, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 625
    move-result-object v2

    .line 626
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 628
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 631
    move-result-object v7

    .line 632
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 635
    move-result-object v8

    .line 636
    if-eqz v8, :cond_23

    .line 638
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->A()V

    .line 641
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 644
    move-result v0

    .line 645
    if-eqz v0, :cond_21

    .line 647
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 650
    goto :goto_14

    .line 651
    :cond_21
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->v()V

    .line 654
    :goto_14
    invoke-static {v6, v14, v5, v14, v4}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 657
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 660
    move-result-object v0

    .line 661
    invoke-static {v6, v14, v0, v14}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 664
    move-result-object v0

    .line 665
    invoke-static {v14, v2, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 668
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->y()V

    .line 671
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 674
    move-result v0

    .line 675
    if-eqz v0, :cond_22

    .line 677
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 680
    :cond_22
    move-object/from16 v2, v18

    .line 682
    move-object/from16 v3, v19

    .line 684
    goto :goto_15

    .line 685
    :cond_23
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 688
    throw v0

    .line 689
    :cond_24
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 692
    move-object v2, v5

    .line 693
    move-object v3, v8

    .line 694
    :goto_15
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 697
    move-result-object v7

    .line 698
    if-eqz v7, :cond_25

    .line 700
    new-instance v0, Landroidx/compose/ui/window/c$j;

    .line 702
    move/from16 v6, p6

    .line 704
    move-object v4, v12

    .line 705
    move v5, v13

    .line 706
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/window/c$j;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;II)V

    .line 709
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 711
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 714
    :cond_25
    return-void
.end method

.method private static final b(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 7
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/e;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 25
    .param p0    # Landroidx/compose/ui/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/window/w;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4bd6
        key = 0x43b737e
        startOffset = 0x49c6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/e;",
            "J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/w;",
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
    move/from16 v7, p7

    .line 3
    const v0, 0x43b737e

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v12

    .line 12
    and-int/lit8 v1, p8, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    or-int/lit8 v3, v7, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v7, 0x6

    .line 24
    if-nez v3, :cond_2

    .line 26
    move-object/from16 v3, p0

    .line 28
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v7

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v7

    .line 42
    :goto_1
    and-int/lit8 v5, p8, 0x2

    .line 44
    if-eqz v5, :cond_4

    .line 46
    or-int/lit8 v4, v4, 0x30

    .line 48
    :cond_3
    move-wide/from16 v8, p1

    .line 50
    goto :goto_3

    .line 51
    :cond_4
    and-int/lit8 v8, v7, 0x30

    .line 53
    if-nez v8, :cond_3

    .line 55
    move-wide/from16 v8, p1

    .line 57
    invoke-interface {v12, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 60
    move-result v10

    .line 61
    if-eqz v10, :cond_5

    .line 63
    const/16 v10, 0x20

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    const/16 v10, 0x10

    .line 68
    :goto_2
    or-int/2addr v4, v10

    .line 69
    :goto_3
    and-int/lit8 v10, p8, 0x4

    .line 71
    if-eqz v10, :cond_7

    .line 73
    or-int/lit16 v4, v4, 0x180

    .line 75
    :cond_6
    move-object/from16 v11, p3

    .line 77
    goto :goto_5

    .line 78
    :cond_7
    and-int/lit16 v11, v7, 0x180

    .line 80
    if-nez v11, :cond_6

    .line 82
    move-object/from16 v11, p3

    .line 84
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 87
    move-result v13

    .line 88
    if-eqz v13, :cond_8

    .line 90
    const/16 v13, 0x100

    .line 92
    goto :goto_4

    .line 93
    :cond_8
    const/16 v13, 0x80

    .line 95
    :goto_4
    or-int/2addr v4, v13

    .line 96
    :goto_5
    and-int/lit8 v13, p8, 0x8

    .line 98
    if-eqz v13, :cond_a

    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 102
    :cond_9
    move-object/from16 v14, p4

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v14, v7, 0xc00

    .line 107
    if-nez v14, :cond_9

    .line 109
    move-object/from16 v14, p4

    .line 111
    invoke-interface {v12, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 114
    move-result v15

    .line 115
    if-eqz v15, :cond_b

    .line 117
    const/16 v15, 0x800

    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v15, 0x400

    .line 122
    :goto_6
    or-int/2addr v4, v15

    .line 123
    :goto_7
    and-int/lit16 v15, v7, 0x6000

    .line 125
    if-nez v15, :cond_d

    .line 127
    move-object/from16 v15, p5

    .line 129
    invoke-interface {v12, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 132
    move-result v16

    .line 133
    if-eqz v16, :cond_c

    .line 135
    const/16 v16, 0x4000

    .line 137
    goto :goto_8

    .line 138
    :cond_c
    const/16 v16, 0x2000

    .line 140
    :goto_8
    or-int v4, v4, v16

    .line 142
    goto :goto_9

    .line 143
    :cond_d
    move-object/from16 v15, p5

    .line 145
    :goto_9
    const/16 p6, 0x20

    .line 147
    and-int/lit16 v6, v4, 0x2493

    .line 149
    const/16 v16, 0x1

    .line 151
    const/16 v2, 0x2492

    .line 153
    const/4 v0, 0x0

    .line 154
    if-eq v6, v2, :cond_e

    .line 156
    move/from16 v2, v16

    .line 158
    goto :goto_a

    .line 159
    :cond_e
    move v2, v0

    .line 160
    :goto_a
    and-int/lit8 v6, v4, 0x1

    .line 162
    invoke-interface {v12, v2, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_19

    .line 168
    if-eqz v1, :cond_f

    .line 170
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 172
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 175
    move-result-object v1

    .line 176
    goto :goto_b

    .line 177
    :cond_f
    move-object v1, v3

    .line 178
    :goto_b
    if-eqz v5, :cond_10

    .line 180
    int-to-long v2, v0

    .line 181
    shl-long v5, v2, p6

    .line 183
    const-wide v8, 0xffffffffL

    .line 188
    and-long/2addr v2, v8

    .line 189
    or-long/2addr v2, v5

    .line 190
    goto :goto_c

    .line 191
    :cond_10
    move-wide v2, v8

    .line 192
    :goto_c
    const/4 v5, 0x0

    .line 193
    if-eqz v10, :cond_11

    .line 195
    move-object v9, v5

    .line 196
    goto :goto_d

    .line 197
    :cond_11
    move-object v9, v11

    .line 198
    :goto_d
    if-eqz v13, :cond_12

    .line 200
    new-instance v17, Landroidx/compose/ui/window/w;

    .line 202
    const/16 v21, 0x0

    .line 204
    const/16 v22, 0x0

    .line 206
    const/16 v18, 0x0

    .line 208
    const/16 v19, 0x0

    .line 210
    const/16 v20, 0x0

    .line 212
    const/16 v23, 0x1f

    .line 214
    const/16 v24, 0x0

    .line 216
    invoke-direct/range {v17 .. v24}, Landroidx/compose/ui/window/w;-><init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 219
    move-object/from16 v10, v17

    .line 221
    goto :goto_e

    .line 222
    :cond_12
    move-object v10, v14

    .line 223
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_13

    .line 229
    const/4 v6, -0x1

    .line 230
    const-string v8, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:386)"

    .line 232
    const v11, 0x43b737e

    .line 235
    invoke-static {v11, v4, v6, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 238
    :cond_13
    invoke-virtual {v10}, Landroidx/compose/ui/window/w;->k()I

    .line 241
    move-result v6

    .line 242
    invoke-virtual {v10}, Landroidx/compose/ui/window/w;->j()Landroid/os/IBinder;

    .line 245
    move-result-object v8

    .line 246
    and-int/lit8 v11, v4, 0xe

    .line 248
    const/4 v13, 0x4

    .line 249
    if-ne v11, v13, :cond_14

    .line 251
    move/from16 v11, v16

    .line 253
    goto :goto_f

    .line 254
    :cond_14
    move v11, v0

    .line 255
    :goto_f
    and-int/lit8 v13, v4, 0x70

    .line 257
    move/from16 v14, p6

    .line 259
    if-ne v13, v14, :cond_15

    .line 261
    goto :goto_10

    .line 262
    :cond_15
    move/from16 v16, v0

    .line 264
    :goto_10
    or-int v0, v11, v16

    .line 266
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 269
    move-result v6

    .line 270
    or-int/2addr v0, v6

    .line 271
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 274
    move-result v6

    .line 275
    or-int/2addr v0, v6

    .line 276
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 279
    move-result-object v6

    .line 280
    if-nez v0, :cond_16

    .line 282
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 284
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 287
    move-result-object v0

    .line 288
    if-ne v6, v0, :cond_17

    .line 290
    :cond_16
    new-instance v6, Landroidx/compose/ui/window/a;

    .line 292
    invoke-direct {v6, v1, v2, v3, v5}, Landroidx/compose/ui/window/a;-><init>(Landroidx/compose/ui/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 295
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 298
    :cond_17
    move-object v8, v6

    .line 299
    check-cast v8, Landroidx/compose/ui/window/a;

    .line 301
    shr-int/lit8 v0, v4, 0x3

    .line 303
    and-int/lit16 v13, v0, 0x1ff0

    .line 305
    const/4 v14, 0x0

    .line 306
    move-object v11, v15

    .line 307
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 310
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 313
    move-result v0

    .line 314
    if-eqz v0, :cond_18

    .line 316
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 319
    :cond_18
    move-object v4, v9

    .line 320
    move-object v5, v10

    .line 321
    goto :goto_11

    .line 322
    :cond_19
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 325
    move-object v1, v3

    .line 326
    move-wide v2, v8

    .line 327
    move-object v4, v11

    .line 328
    move-object v5, v14

    .line 329
    :goto_11
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 332
    move-result-object v9

    .line 333
    if-eqz v9, :cond_1a

    .line 335
    new-instance v0, Landroidx/compose/ui/window/c$c;

    .line 337
    move-object/from16 v6, p5

    .line 339
    move/from16 v8, p8

    .line 341
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/window/c$c;-><init>(Landroidx/compose/ui/e;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;II)V

    .line 344
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 346
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 349
    :cond_1a
    return-void
.end method

.method public static final d(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x633d
        key = 0x50ea043d
        startOffset = 0x62ab
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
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
    const v0, 0x50ea043d

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p3, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int/2addr v1, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p3

    .line 24
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    and-int/lit8 v2, v1, 0x13

    .line 42
    const/16 v3, 0x12

    .line 44
    if-eq v2, v3, :cond_4

    .line 46
    const/4 v2, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/4 v2, 0x0

    .line 49
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 51
    invoke-interface {p2, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_6

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_5

    .line 63
    const/4 v2, -0x1

    .line 64
    const-string v3, "androidx.compose.ui.window.PopupTestTag (AndroidPopup.android.kt:547)"

    .line 66
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 69
    :cond_5
    sget-object v0, Landroidx/compose/ui/window/c;->b:Landroidx/compose/runtime/g6;

    .line 71
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 74
    move-result-object v0

    .line 75
    sget v2, Landroidx/compose/runtime/h6;->i:I

    .line 77
    and-int/lit8 v1, v1, 0x70

    .line 79
    or-int/2addr v1, v2

    .line 80
    invoke-static {v0, p1, p2, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_7

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 96
    :cond_7
    :goto_4
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 99
    move-result-object p2

    .line 100
    if-eqz p2, :cond_8

    .line 102
    new-instance v0, Landroidx/compose/ui/window/c$m;

    .line 104
    invoke-direct {v0, p0, p1, p3}, Landroidx/compose/ui/window/c$m;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;I)V

    .line 107
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 109
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 112
    :cond_8
    return-void
.end method

.method private static final e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 6
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x6a76
        key = 0x190ffb5
        startOffset = 0x666e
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
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    sget-object v0, Landroidx/compose/ui/window/c$n;->a:Landroidx/compose/ui/window/c$n;

    .line 15
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 18
    :cond_0
    check-cast v0, Landroidx/compose/ui/layout/f1;

    .line 20
    shr-int/lit8 v1, p3, 0x3

    .line 22
    and-int/lit8 v1, v1, 0xe

    .line 24
    or-int/lit16 v1, v1, 0x180

    .line 26
    shl-int/lit8 p3, p3, 0x3

    .line 28
    and-int/lit8 p3, p3, 0x70

    .line 30
    or-int/2addr p3, v1

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {p2, v1}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 35
    move-result-wide v1

    .line 36
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 39
    move-result v1

    .line 40
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 43
    move-result-object v2

    .line 44
    invoke-static {p2, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 47
    move-result-object p0

    .line 48
    sget-object v3, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 50
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 53
    move-result-object v4

    .line 54
    shl-int/lit8 p3, p3, 0x6

    .line 56
    and-int/lit16 p3, p3, 0x380

    .line 58
    or-int/lit8 p3, p3, 0x6

    .line 60
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 63
    move-result-object v5

    .line 64
    if-eqz v5, :cond_2

    .line 66
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 69
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_1

    .line 75
    invoke-interface {p2, v4}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 82
    :goto_0
    invoke-static {v3, p2, v0, p2, v2}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 85
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    move-result-object v0

    .line 89
    invoke-static {v3, p2, v0, p2}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 92
    move-result-object v0

    .line 93
    invoke-static {p2, p0, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 96
    shr-int/lit8 p0, p3, 0x6

    .line 98
    and-int/lit8 p0, p0, 0xe

    .line 100
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    move-result-object p0

    .line 104
    invoke-interface {p1, p2, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->y()V

    .line 110
    return-void

    .line 111
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 114
    const/4 p0, 0x0

    .line 115
    throw p0
.end method

.method public static final f(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 7
    return-object p0
.end method

.method public static final synthetic g(ZLandroidx/compose/ui/window/x;Z)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/window/c;->j(ZLandroidx/compose/ui/window/x;Z)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic h(Landroidx/compose/ui/window/w;Z)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/window/c;->k(Landroidx/compose/ui/window/w;Z)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic i(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/window/c;->q(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(ZLandroidx/compose/ui/window/x;Z)I
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const p0, 0x40008

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/high16 p0, 0x40000

    .line 9
    :goto_0
    sget-object v0, Landroidx/compose/ui/window/x;->SecureOn:Landroidx/compose/ui/window/x;

    .line 11
    if-ne p1, v0, :cond_1

    .line 13
    or-int/lit16 p0, p0, 0x2000

    .line 15
    :cond_1
    if-nez p2, :cond_2

    .line 17
    or-int/lit16 p0, p0, 0x200

    .line 19
    :cond_2
    return p0
.end method

.method private static final k(Landroidx/compose/ui/window/w;Z)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/window/w;->g()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/window/w;->e()I

    .line 12
    move-result p0

    .line 13
    or-int/lit16 p0, p0, 0x2000

    .line 15
    return p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/window/w;->g()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    if-nez p1, :cond_1

    .line 24
    invoke-virtual {p0}, Landroidx/compose/ui/window/w;->e()I

    .line 27
    move-result p0

    .line 28
    and-int/lit16 p0, p0, -0x2001

    .line 30
    return p0

    .line 31
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/window/w;->e()I

    .line 34
    move-result p0

    .line 35
    return p0
.end method

.method public static final l()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/window/c;->c:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final m()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/window/c;->b:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final n(Landroid/view/View;)Z
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Landroid/view/WindowManager$LayoutParams;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    check-cast p0, Landroid/view/WindowManager$LayoutParams;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_1

    .line 20
    iget p0, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 22
    and-int/lit16 p0, p0, 0x2000

    .line 24
    if-eqz p0, :cond_1

    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    return v0
.end method

.method public static final o(Landroid/view/View;Ljava/lang/String;)Z
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/compose/ui/window/PopupLayout;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    check-cast p0, Landroidx/compose/ui/window/PopupLayout;

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/window/PopupLayout;->V()Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 19
    :cond_0
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static synthetic p(Landroid/view/View;Ljava/lang/String;ILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/window/c;->o(Landroid/view/View;Ljava/lang/String;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final q(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    iget v1, p0, Landroid/graphics/Rect;->left:I

    .line 5
    iget v2, p0, Landroid/graphics/Rect;->top:I

    .line 7
    iget v3, p0, Landroid/graphics/Rect;->right:I

    .line 9
    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    .line 11
    invoke-direct {v0, v1, v2, v3, p0}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 14
    return-object v0
.end method
