.class public final Landroidx/compose/foundation/contextmenu/f0;
.super Ljava/lang/Object;
.source "ContextMenuUi.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUiKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,378:1\n87#2:379\n84#2,9:380\n94#2:414\n81#3,6:389\n88#3,6:404\n96#3:413\n81#3,6:427\n88#3,6:442\n81#3,6:459\n88#3,6:474\n96#3:483\n96#3:487\n402#4,9:395\n411#4,3:410\n402#4,9:433\n411#4:448\n402#4,9:465\n411#4,3:480\n412#4,2:485\n1047#5,6:415\n1047#5,6:489\n99#6,6:421\n106#6:488\n70#7:449\n67#7,9:450\n77#7:484\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUiKt\n*L\n155#1:379\n155#1:380,9\n155#1:414\n155#1:389,6\n155#1:404,6\n155#1:413\n193#1:427,6\n193#1:442,6\n213#1:459,6\n213#1:474,6\n213#1:483\n193#1:487\n155#1:395,9\n155#1:410,3\n193#1:433,9\n193#1:448\n213#1:465,9\n213#1:480,3\n193#1:485,2\n198#1:415,6\n135#1:489,6\n193#1:421,6\n193#1:488\n213#1:449\n213#1:450,9\n213#1:484\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\t\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0008\tH\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001aP\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0008\tH\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a<\u0010\u0011\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0008\tH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a?\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008\tH\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001ak\u0010\"\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052*\u0008\u0002\u0010 \u001a$\u0012\u0013\u0012\u00110\u001c\u00a2\u0006\u000c\u0008\u001d\u0012\u0008\u0008\u001e\u0012\u0004\u0008\u0008(\u001f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u00a2\u0006\u0002\u0008\u00142\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0001\u00a2\u0006\u0004\u0008\"\u0010#\"\u0014\u0010\'\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008)\u0010*\"\u001a\u00100\u001a\u00020\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/\u00a8\u00061"
    }
    d2 = {
        "Landroidx/compose/ui/window/v;",
        "popupPositionProvider",
        "Lkotlin/Function0;",
        "",
        "onDismiss",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/contextmenu/s;",
        "Lkotlin/ExtensionFunctionType;",
        "contextMenuBuilderBlock",
        "r",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/contextmenu/j;",
        "colors",
        "q",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "k",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/layout/s0;",
        "Landroidx/compose/runtime/q;",
        "content",
        "i",
        "(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "",
        "label",
        "",
        "enabled",
        "Landroidx/compose/ui/graphics/h2;",
        "Lkotlin/ParameterName;",
        "name",
        "iconColor",
        "leadingIcon",
        "onClick",
        "n",
        "(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/window/w;",
        "a",
        "Landroidx/compose/ui/window/w;",
        "DefaultPopupProperties",
        "",
        "b",
        "F",
        "DisabledAlpha",
        "c",
        "Landroidx/compose/foundation/contextmenu/j;",
        "v",
        "()Landroidx/compose/foundation/contextmenu/j;",
        "DefaultContextMenuColors",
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
        "SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUiKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,378:1\n87#2:379\n84#2,9:380\n94#2:414\n81#3,6:389\n88#3,6:404\n96#3:413\n81#3,6:427\n88#3,6:442\n81#3,6:459\n88#3,6:474\n96#3:483\n96#3:487\n402#4,9:395\n411#4,3:410\n402#4,9:433\n411#4:448\n402#4,9:465\n411#4,3:480\n412#4,2:485\n1047#5,6:415\n1047#5,6:489\n99#6,6:421\n106#6:488\n70#7:449\n67#7,9:450\n77#7:484\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUiKt\n*L\n155#1:379\n155#1:380,9\n155#1:414\n155#1:389,6\n155#1:404,6\n155#1:413\n193#1:427,6\n193#1:442,6\n213#1:459,6\n213#1:474,6\n213#1:483\n193#1:487\n155#1:395,9\n155#1:410,3\n193#1:433,9\n193#1:448\n213#1:465,9\n213#1:480,3\n193#1:485,2\n198#1:415,6\n135#1:489,6\n193#1:421,6\n193#1:488\n213#1:449\n213#1:450,9\n213#1:484\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/ui/window/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F = 0.38f

.field private static final c:Landroidx/compose/foundation/contextmenu/j;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/window/w;

    .line 3
    const/16 v6, 0x1e

    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/window/w;-><init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    sput-object v0, Landroidx/compose/foundation/contextmenu/f0;->a:Landroidx/compose/ui/window/w;

    .line 16
    new-instance v1, Landroidx/compose/foundation/contextmenu/j;

    .line 18
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->l()J

    .line 26
    move-result-wide v2

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 33
    move-result-wide v4

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 40
    move-result-wide v6

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 47
    move-result-wide v8

    .line 48
    const/16 v14, 0xe

    .line 50
    const/4 v15, 0x0

    .line 51
    const v10, 0x3ec28f5c    # 0.38f

    .line 54
    const/4 v11, 0x0

    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v13, 0x0

    .line 57
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 60
    move-result-wide v8

    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 67
    move-result-wide v10

    .line 68
    const/16 v16, 0xe

    .line 70
    const/16 v17, 0x0

    .line 72
    const v12, 0x3ec28f5c    # 0.38f

    .line 75
    const/4 v13, 0x0

    .line 76
    const/4 v14, 0x0

    .line 77
    const/4 v15, 0x0

    .line 78
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 81
    move-result-wide v10

    .line 82
    const/4 v12, 0x0

    .line 83
    invoke-direct/range {v1 .. v12}, Landroidx/compose/foundation/contextmenu/j;-><init>(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 86
    sput-object v1, Landroidx/compose/foundation/contextmenu/f0;->c:Landroidx/compose/foundation/contextmenu/j;

    .line 88
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/contextmenu/f0;->t(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/contextmenu/f0;->s(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/contextmenu/f0;->m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ZLkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/contextmenu/f0;->o(ZLkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/foundation/layout/s0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/contextmenu/f0;->l(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/foundation/layout/s0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/contextmenu/f0;->j(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/foundation/contextmenu/f0;->u(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/foundation/contextmenu/f0;->p(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final i(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .param p0    # Landroidx/compose/foundation/contextmenu/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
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
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x16fd
        key = -0x1f76910f
        startOffset = 0x1491
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Landroidx/compose/ui/g0;",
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
    move-object/from16 v3, p2

    .line 3
    move/from16 v4, p4

    .line 5
    const v0, -0x1f76910f

    .line 8
    move-object/from16 v1, p3

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v4, 0x6

    .line 16
    if-nez v2, :cond_1

    .line 18
    move-object/from16 v2, p0

    .line 20
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 26
    const/4 v5, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v5, 0x2

    .line 29
    :goto_0
    or-int/2addr v5, v4

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v2, p0

    .line 33
    move v5, v4

    .line 34
    :goto_1
    and-int/lit8 v6, p5, 0x2

    .line 36
    if-eqz v6, :cond_3

    .line 38
    or-int/lit8 v5, v5, 0x30

    .line 40
    :cond_2
    move-object/from16 v7, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v7, v4, 0x30

    .line 45
    if-nez v7, :cond_2

    .line 47
    move-object/from16 v7, p1

    .line 49
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v8

    .line 53
    if-eqz v8, :cond_4

    .line 55
    const/16 v8, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v8, 0x10

    .line 60
    :goto_2
    or-int/2addr v5, v8

    .line 61
    :goto_3
    and-int/lit16 v8, v4, 0x180

    .line 63
    if-nez v8, :cond_6

    .line 65
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v8

    .line 69
    if-eqz v8, :cond_5

    .line 71
    const/16 v8, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v8, 0x80

    .line 76
    :goto_4
    or-int/2addr v5, v8

    .line 77
    :cond_6
    and-int/lit16 v8, v5, 0x93

    .line 79
    const/4 v9, 0x1

    .line 80
    const/16 v10, 0x92

    .line 82
    const/4 v11, 0x0

    .line 83
    if-eq v8, v10, :cond_7

    .line 85
    move v8, v9

    .line 86
    goto :goto_5

    .line 87
    :cond_7
    move v8, v11

    .line 88
    :goto_5
    and-int/lit8 v10, v5, 0x1

    .line 90
    invoke-interface {v1, v8, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_c

    .line 96
    if-eqz v6, :cond_8

    .line 98
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 100
    move-object v12, v6

    .line 101
    goto :goto_6

    .line 102
    :cond_8
    move-object v12, v7

    .line 103
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 106
    move-result v6

    .line 107
    if-eqz v6, :cond_9

    .line 109
    const/4 v6, -0x1

    .line 110
    const-string v7, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.kt:153)"

    .line 112
    invoke-static {v0, v5, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 115
    :cond_9
    sget-object v0, Landroidx/compose/foundation/contextmenu/t;->a:Landroidx/compose/foundation/contextmenu/t;

    .line 117
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->o()F

    .line 120
    move-result v13

    .line 121
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->c()F

    .line 124
    move-result v6

    .line 125
    invoke-static {v6}, Landroidx/compose/foundation/shape/o;->h(F)Landroidx/compose/foundation/shape/n;

    .line 128
    move-result-object v14

    .line 129
    const-wide/16 v16, 0x0

    .line 131
    const-wide/16 v18, 0x0

    .line 133
    const/4 v15, 0x0

    .line 134
    const/16 v20, 0x1c

    .line 136
    const/16 v21, 0x0

    .line 138
    invoke-static/range {v12 .. v21}, Landroidx/compose/ui/draw/f0;->h(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;ZJJILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 141
    move-result-object v22

    .line 142
    invoke-virtual {v2}, Landroidx/compose/foundation/contextmenu/j;->a()J

    .line 145
    move-result-wide v23

    .line 146
    const/16 v27, 0x0

    .line 148
    const/16 v25, 0x0

    .line 150
    const/16 v26, 0x2

    .line 152
    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 155
    move-result-object v6

    .line 156
    sget-object v7, Landroidx/compose/foundation/layout/z6;->Max:Landroidx/compose/foundation/layout/z6;

    .line 158
    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/x6;->d(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/z6;)Landroidx/compose/ui/g0;

    .line 161
    move-result-object v6

    .line 162
    const/4 v7, 0x0

    .line 163
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->p()F

    .line 166
    move-result v0

    .line 167
    const/4 v8, 0x0

    .line 168
    invoke-static {v6, v7, v0, v9, v8}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 171
    move-result-object v13

    .line 172
    invoke-static {v11, v1, v11, v9}, Landroidx/compose/foundation/b6;->f(ILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/m6;

    .line 175
    move-result-object v14

    .line 176
    const/16 v16, 0x0

    .line 178
    const/16 v17, 0x0

    .line 180
    const/16 v18, 0xe

    .line 182
    const/16 v19, 0x0

    .line 184
    invoke-static/range {v13 .. v19}, Landroidx/compose/foundation/b6;->m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/foundation/gestures/y2;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 187
    move-result-object v0

    .line 188
    shl-int/lit8 v5, v5, 0x3

    .line 190
    and-int/lit16 v5, v5, 0x1c00

    .line 192
    sget-object v6, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 194
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 197
    move-result-object v6

    .line 198
    sget-object v7, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 200
    invoke-virtual {v7}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 203
    move-result-object v7

    .line 204
    invoke-static {v6, v7, v1, v11}, Landroidx/compose/foundation/layout/p0;->b(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 207
    move-result-object v6

    .line 208
    invoke-static {v1, v11}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 211
    move-result-wide v9

    .line 212
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 215
    move-result v7

    .line 216
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 219
    move-result-object v9

    .line 220
    invoke-static {v1, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 223
    move-result-object v0

    .line 224
    sget-object v10, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 226
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 229
    move-result-object v11

    .line 230
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 233
    move-result-object v13

    .line 234
    if-eqz v13, :cond_b

    .line 236
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->A()V

    .line 239
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 242
    move-result v8

    .line 243
    if-eqz v8, :cond_a

    .line 245
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 248
    goto :goto_7

    .line 249
    :cond_a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->v()V

    .line 252
    :goto_7
    invoke-static {v10, v1, v6, v1, v9}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 255
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    move-result-object v6

    .line 259
    invoke-static {v10, v1, v6, v1}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 262
    move-result-object v6

    .line 263
    invoke-static {v1, v0, v6}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 266
    sget-object v0, Landroidx/compose/foundation/layout/u0;->a:Landroidx/compose/foundation/layout/u0;

    .line 268
    shr-int/lit8 v5, v5, 0x6

    .line 270
    and-int/lit8 v5, v5, 0x70

    .line 272
    or-int/lit8 v5, v5, 0x6

    .line 274
    invoke-static {v5, v3, v0, v1}, Landroidx/compose/foundation/contextmenu/e0;->a(ILkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/u0;Landroidx/compose/runtime/h0;)Z

    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_d

    .line 280
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 283
    goto :goto_8

    .line 284
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 287
    throw v8

    .line 288
    :cond_c
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 291
    move-object v12, v7

    .line 292
    :cond_d
    :goto_8
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 295
    move-result-object v6

    .line 296
    if-eqz v6, :cond_e

    .line 298
    new-instance v0, Landroidx/compose/foundation/contextmenu/w;

    .line 300
    move/from16 v5, p5

    .line 302
    move-object v1, v2

    .line 303
    move-object v2, v12

    .line 304
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/contextmenu/w;-><init>(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 307
    check-cast v6, Landroidx/compose/runtime/m6;

    .line 309
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 312
    :cond_e
    return-void
.end method

.method private static final j(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/contextmenu/f0;->i(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 11
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/contextmenu/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1467
        key = -0x2548d191
        startOffset = 0x121f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/contextmenu/s;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x2548d191

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v8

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
    invoke-interface {v8, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    and-int/lit8 v5, p4, 0x30

    .line 40
    if-nez v5, :cond_5

    .line 42
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_4

    .line 48
    const/16 v5, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v5, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v5

    .line 54
    :cond_5
    :goto_3
    and-int/lit16 v5, p4, 0x180

    .line 56
    if-nez v5, :cond_7

    .line 58
    invoke-interface {v8, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_6

    .line 64
    const/16 v5, 0x100

    .line 66
    goto :goto_4

    .line 67
    :cond_6
    const/16 v5, 0x80

    .line 69
    :goto_4
    or-int/2addr v2, v5

    .line 70
    :cond_7
    and-int/lit16 v5, v2, 0x93

    .line 72
    const/16 v6, 0x92

    .line 74
    const/4 v7, 0x1

    .line 75
    if-eq v5, v6, :cond_8

    .line 77
    move v5, v7

    .line 78
    goto :goto_5

    .line 79
    :cond_8
    const/4 v5, 0x0

    .line 80
    :goto_5
    and-int/lit8 v6, v2, 0x1

    .line 82
    invoke-interface {v8, v5, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_d

    .line 88
    if-eqz v1, :cond_9

    .line 90
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 92
    :cond_9
    move-object v6, p0

    .line 93
    if-eqz v3, :cond_a

    .line 95
    sget-object p1, Landroidx/compose/foundation/contextmenu/f0;->c:Landroidx/compose/foundation/contextmenu/j;

    .line 97
    :cond_a
    move-object v5, p1

    .line 98
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_b

    .line 104
    const/4 p0, -0x1

    .line 105
    const-string p1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.kt:132)"

    .line 107
    invoke-static {v0, v2, p0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 110
    :cond_b
    new-instance p0, Landroidx/compose/foundation/contextmenu/x;

    .line 112
    invoke-direct {p0, p2, v5}, Landroidx/compose/foundation/contextmenu/x;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/contextmenu/j;)V

    .line 115
    const/16 p1, 0x36

    .line 117
    const v0, -0xeebf658

    .line 120
    invoke-static {v0, v7, p0, v8, p1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 123
    move-result-object v7

    .line 124
    shr-int/lit8 p0, v2, 0x3

    .line 126
    and-int/lit8 p0, p0, 0xe

    .line 128
    or-int/lit16 p0, p0, 0x180

    .line 130
    shl-int/lit8 p1, v2, 0x3

    .line 132
    and-int/lit8 p1, p1, 0x70

    .line 134
    or-int v9, p0, p1

    .line 136
    const/4 v10, 0x0

    .line 137
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/contextmenu/f0;->i(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 140
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 143
    move-result p0

    .line 144
    if-eqz p0, :cond_c

    .line 146
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 149
    :cond_c
    move-object v2, v5

    .line 150
    move-object v1, v6

    .line 151
    goto :goto_6

    .line 152
    :cond_d
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 155
    move-object v1, p0

    .line 156
    move-object v2, p1

    .line 157
    :goto_6
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 160
    move-result-object p0

    .line 161
    if-eqz p0, :cond_e

    .line 163
    new-instance v0, Landroidx/compose/foundation/contextmenu/y;

    .line 165
    move-object v3, p2

    .line 166
    move v4, p4

    .line 167
    move/from16 v5, p5

    .line 169
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/contextmenu/y;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;II)V

    .line 172
    check-cast p0, Landroidx/compose/runtime/m6;

    .line 174
    invoke-virtual {p0, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 177
    :cond_e
    return-void
.end method

.method private static final l(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/foundation/layout/s0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1465
        key = -0xeebf658
        startOffset = 0x1300
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p2, p4, 0x11

    .line 3
    const/16 v0, 0x10

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p2, v0, :cond_0

    .line 8
    const/4 p2, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p2, v1

    .line 11
    :goto_0
    and-int/lit8 v0, p4, 0x1

    .line 13
    invoke-interface {p3, p2, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_3

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 25
    const-string p2, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.kt:134)"

    .line 27
    const v0, -0xeebf658

    .line 30
    const/4 v2, -0x1

    .line 31
    invoke-static {v0, p4, v2, p2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 37
    move-result-object p2

    .line 38
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 40
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 43
    move-result-object p4

    .line 44
    if-ne p2, p4, :cond_2

    .line 46
    new-instance p2, Landroidx/compose/foundation/contextmenu/s;

    .line 48
    sget-object p4, Landroidx/compose/foundation/contextmenu/c;->a:Landroidx/compose/foundation/contextmenu/c;

    .line 50
    invoke-virtual {p4}, Landroidx/compose/foundation/contextmenu/c;->d()Lkotlin/jvm/functions/Function8;

    .line 53
    move-result-object p4

    .line 54
    invoke-direct {p2, p4}, Landroidx/compose/foundation/contextmenu/s;-><init>(Lkotlin/jvm/functions/Function8;)V

    .line 57
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 60
    :cond_2
    check-cast p2, Landroidx/compose/foundation/contextmenu/s;

    .line 62
    invoke-virtual {p2}, Landroidx/compose/foundation/contextmenu/s;->e()V

    .line 65
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    invoke-virtual {p2, p1, p3, v1}, Landroidx/compose/foundation/contextmenu/s;->c(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/runtime/h0;I)V

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_4

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 84
    :cond_4
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    return-object p0
.end method

.method private static final m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/contextmenu/f0;->k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final n(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/contextmenu/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x20db
        key = -0x774762b3
        startOffset = 0x1784
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/graphics/h2;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p1

    .line 3
    move-object/from16 v8, p5

    .line 5
    move/from16 v9, p7

    .line 7
    const v0, -0x774762b3

    .line 10
    move-object/from16 v2, p6

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v10

    .line 16
    and-int/lit8 v2, v9, 0x6

    .line 18
    if-nez v2, :cond_1

    .line 20
    move-object/from16 v2, p0

    .line 22
    invoke-interface {v10, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 28
    const/4 v3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v3, 0x2

    .line 31
    :goto_0
    or-int/2addr v3, v9

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v2, p0

    .line 35
    move v3, v9

    .line 36
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 38
    const/16 v5, 0x20

    .line 40
    if-nez v4, :cond_3

    .line 42
    invoke-interface {v10, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 48
    move v4, v5

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v4, 0x10

    .line 52
    :goto_2
    or-int/2addr v3, v4

    .line 53
    :cond_3
    and-int/lit16 v4, v9, 0x180

    .line 55
    move-object/from16 v12, p2

    .line 57
    if-nez v4, :cond_5

    .line 59
    invoke-interface {v10, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_4

    .line 65
    const/16 v4, 0x100

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v4, 0x80

    .line 70
    :goto_3
    or-int/2addr v3, v4

    .line 71
    :cond_5
    and-int/lit8 v4, p8, 0x8

    .line 73
    if-eqz v4, :cond_7

    .line 75
    or-int/lit16 v3, v3, 0xc00

    .line 77
    :cond_6
    move-object/from16 v6, p3

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v6, v9, 0xc00

    .line 82
    if-nez v6, :cond_6

    .line 84
    move-object/from16 v6, p3

    .line 86
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_8

    .line 92
    const/16 v7, 0x800

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v7, 0x400

    .line 97
    :goto_4
    or-int/2addr v3, v7

    .line 98
    :goto_5
    and-int/lit8 v7, p8, 0x10

    .line 100
    if-eqz v7, :cond_a

    .line 102
    or-int/lit16 v3, v3, 0x6000

    .line 104
    :cond_9
    move-object/from16 v13, p4

    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v13, v9, 0x6000

    .line 109
    if-nez v13, :cond_9

    .line 111
    move-object/from16 v13, p4

    .line 113
    invoke-interface {v10, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 116
    move-result v14

    .line 117
    if-eqz v14, :cond_b

    .line 119
    const/16 v14, 0x4000

    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v14, 0x2000

    .line 124
    :goto_6
    or-int/2addr v3, v14

    .line 125
    :goto_7
    const/high16 v14, 0x30000

    .line 127
    and-int/2addr v14, v9

    .line 128
    const/high16 v15, 0x20000

    .line 130
    if-nez v14, :cond_d

    .line 132
    invoke-interface {v10, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 135
    move-result v14

    .line 136
    if-eqz v14, :cond_c

    .line 138
    move v14, v15

    .line 139
    goto :goto_8

    .line 140
    :cond_c
    const/high16 v14, 0x10000

    .line 142
    :goto_8
    or-int/2addr v3, v14

    .line 143
    :cond_d
    move v14, v3

    .line 144
    const v3, 0x12493

    .line 147
    and-int/2addr v3, v14

    .line 148
    const v11, 0x12492

    .line 151
    move/from16 v17, v4

    .line 153
    if-eq v3, v11, :cond_e

    .line 155
    const/4 v3, 0x1

    .line 156
    goto :goto_9

    .line 157
    :cond_e
    const/4 v3, 0x0

    .line 158
    :goto_9
    and-int/lit8 v11, v14, 0x1

    .line 160
    invoke-interface {v10, v3, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 163
    move-result v3

    .line 164
    if-eqz v3, :cond_1e

    .line 166
    if-eqz v17, :cond_f

    .line 168
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 170
    goto :goto_a

    .line 171
    :cond_f
    move-object v3, v6

    .line 172
    :goto_a
    const/4 v11, 0x0

    .line 173
    if-eqz v7, :cond_10

    .line 175
    move-object v13, v11

    .line 176
    :cond_10
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 179
    move-result v6

    .line 180
    if-eqz v6, :cond_11

    .line 182
    const/4 v6, -0x1

    .line 183
    const-string v7, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.kt:191)"

    .line 185
    invoke-static {v0, v14, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 188
    :cond_11
    sget-object v0, Landroidx/compose/foundation/contextmenu/t;->a:Landroidx/compose/foundation/contextmenu/t;

    .line 190
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->k()Landroidx/compose/ui/e$c;

    .line 193
    move-result-object v6

    .line 194
    sget-object v7, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 196
    invoke-virtual {v0}, Landroidx/compose/foundation/contextmenu/t;->h()F

    .line 199
    move-result v4

    .line 200
    invoke-virtual {v7, v4}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 203
    move-result-object v4

    .line 204
    and-int/lit8 v7, v14, 0x70

    .line 206
    if-ne v7, v5, :cond_12

    .line 208
    const/4 v5, 0x1

    .line 209
    goto :goto_b

    .line 210
    :cond_12
    const/4 v5, 0x0

    .line 211
    :goto_b
    const/high16 v7, 0x70000

    .line 213
    and-int/2addr v7, v14

    .line 214
    if-ne v7, v15, :cond_13

    .line 216
    const/4 v7, 0x1

    .line 217
    goto :goto_c

    .line 218
    :cond_13
    const/4 v7, 0x0

    .line 219
    :goto_c
    or-int/2addr v5, v7

    .line 220
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 223
    move-result-object v7

    .line 224
    if-nez v5, :cond_14

    .line 226
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 228
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 231
    move-result-object v5

    .line 232
    if-ne v7, v5, :cond_15

    .line 234
    :cond_14
    new-instance v7, Landroidx/compose/foundation/contextmenu/a0;

    .line 236
    invoke-direct {v7, v1, v8}, Landroidx/compose/foundation/contextmenu/a0;-><init>(ZLkotlin/jvm/functions/Function0;)V

    .line 239
    invoke-interface {v10, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 242
    :cond_15
    move-object v5, v7

    .line 243
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 245
    move-object v7, v0

    .line 246
    move-object v0, v3

    .line 247
    const/4 v3, 0x0

    .line 248
    move-object v15, v4

    .line 249
    const/4 v4, 0x0

    .line 250
    move-object/from16 v18, v6

    .line 252
    const/16 v6, 0xc

    .line 254
    move-object/from16 v19, v7

    .line 256
    const/4 v7, 0x0

    .line 257
    move-object/from16 v23, v15

    .line 259
    move-object/from16 v15, v18

    .line 261
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/a2;->s(Landroidx/compose/ui/g0;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 264
    move-result-object v3

    .line 265
    const/4 v1, 0x0

    .line 266
    const/4 v2, 0x1

    .line 267
    invoke-static {v3, v1, v2, v11}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 270
    move-result-object v3

    .line 271
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->b()F

    .line 274
    move-result v2

    .line 275
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->a()F

    .line 278
    move-result v4

    .line 279
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->n()F

    .line 282
    move-result v5

    .line 283
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->n()F

    .line 286
    move-result v6

    .line 287
    invoke-static {v3, v2, v5, v4, v6}, Landroidx/compose/foundation/layout/u9;->z(Landroidx/compose/ui/g0;FFFF)Landroidx/compose/ui/g0;

    .line 290
    move-result-object v2

    .line 291
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->h()F

    .line 294
    move-result v3

    .line 295
    const/4 v4, 0x2

    .line 296
    invoke-static {v2, v3, v1, v4, v11}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 299
    move-result-object v1

    .line 300
    const/16 v2, 0x36

    .line 302
    move-object/from16 v3, v23

    .line 304
    invoke-static {v3, v15, v10, v2}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 307
    move-result-object v2

    .line 308
    const/4 v3, 0x0

    .line 309
    invoke-static {v10, v3}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 312
    move-result-wide v4

    .line 313
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 316
    move-result v3

    .line 317
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 320
    move-result-object v4

    .line 321
    invoke-static {v10, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 324
    move-result-object v1

    .line 325
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 327
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 330
    move-result-object v6

    .line 331
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 334
    move-result-object v7

    .line 335
    if-eqz v7, :cond_1d

    .line 337
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->A()V

    .line 340
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 343
    move-result v7

    .line 344
    if-eqz v7, :cond_16

    .line 346
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 349
    goto :goto_d

    .line 350
    :cond_16
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->v()V

    .line 353
    :goto_d
    invoke-static {v5, v10, v2, v10, v4}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 356
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 359
    move-result-object v2

    .line 360
    invoke-static {v5, v10, v2, v10}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 363
    move-result-object v2

    .line 364
    invoke-static {v10, v1, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 367
    sget-object v1, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 369
    if-nez v13, :cond_17

    .line 371
    const v2, -0x5f3ebcd6

    .line 374
    invoke-interface {v10, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 377
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->J()V

    .line 380
    goto/16 :goto_10

    .line 382
    :cond_17
    const v2, -0x5f3ebcd5

    .line 385
    invoke-interface {v10, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 388
    sget-object v20, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 390
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->i()F

    .line 393
    move-result v21

    .line 394
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->i()F

    .line 397
    move-result v23

    .line 398
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/contextmenu/t;->i()F

    .line 401
    move-result v24

    .line 402
    const/16 v26, 0x0

    .line 404
    const/16 v22, 0x0

    .line 406
    const/16 v25, 0x2

    .line 408
    invoke-static/range {v20 .. v26}, Landroidx/compose/foundation/layout/u9;->s(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 411
    move-result-object v2

    .line 412
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 414
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 417
    move-result-object v3

    .line 418
    const/4 v4, 0x0

    .line 419
    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 422
    move-result-object v3

    .line 423
    invoke-static {v10, v4}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 426
    move-result-wide v6

    .line 427
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 430
    move-result v4

    .line 431
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 434
    move-result-object v6

    .line 435
    invoke-static {v10, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 438
    move-result-object v2

    .line 439
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 442
    move-result-object v7

    .line 443
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 446
    move-result-object v15

    .line 447
    if-eqz v15, :cond_1c

    .line 449
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->A()V

    .line 452
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 455
    move-result v11

    .line 456
    if-eqz v11, :cond_18

    .line 458
    invoke-interface {v10, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 461
    goto :goto_e

    .line 462
    :cond_18
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->v()V

    .line 465
    :goto_e
    invoke-static {v5, v10, v3, v10, v6}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 468
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 471
    move-result-object v3

    .line 472
    invoke-static {v5, v10, v3, v10}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 475
    move-result-object v3

    .line 476
    invoke-static {v10, v2, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 479
    if-eqz p1, :cond_19

    .line 481
    invoke-virtual {v12}, Landroidx/compose/foundation/contextmenu/j;->d()J

    .line 484
    move-result-wide v2

    .line 485
    goto :goto_f

    .line 486
    :cond_19
    invoke-virtual {v12}, Landroidx/compose/foundation/contextmenu/j;->b()J

    .line 489
    move-result-wide v2

    .line 490
    :goto_f
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 493
    move-result-object v2

    .line 494
    const/16 v17, 0x0

    .line 496
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 499
    move-result-object v3

    .line 500
    invoke-interface {v13, v2, v10, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->y()V

    .line 506
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->J()V

    .line 509
    :goto_10
    if-eqz p1, :cond_1a

    .line 511
    invoke-virtual {v12}, Landroidx/compose/foundation/contextmenu/j;->e()J

    .line 514
    move-result-wide v2

    .line 515
    :goto_11
    move-object/from16 v7, v19

    .line 517
    goto :goto_12

    .line 518
    :cond_1a
    invoke-virtual {v12}, Landroidx/compose/foundation/contextmenu/j;->c()J

    .line 521
    move-result-wide v2

    .line 522
    goto :goto_11

    .line 523
    :goto_12
    invoke-virtual {v7, v2, v3}, Landroidx/compose/foundation/contextmenu/t;->q(J)Landroidx/compose/ui/text/v4;

    .line 526
    move-result-object v2

    .line 527
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 529
    const/high16 v4, 0x3f800000    # 1.0f

    .line 531
    const/4 v5, 0x1

    .line 532
    invoke-virtual {v1, v3, v4, v5}, Landroidx/compose/foundation/layout/h9;->g(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;

    .line 535
    move-result-object v11

    .line 536
    and-int/lit8 v1, v14, 0xe

    .line 538
    const/high16 v3, 0x180000

    .line 540
    or-int v21, v1, v3

    .line 542
    const/16 v18, 0x0

    .line 544
    const/16 v19, 0x0

    .line 546
    move-object v1, v13

    .line 547
    const/4 v13, 0x0

    .line 548
    const/4 v14, 0x0

    .line 549
    const/4 v15, 0x0

    .line 550
    const/16 v16, 0x1

    .line 552
    const/16 v17, 0x0

    .line 554
    const/16 v22, 0x3b8

    .line 556
    move-object v12, v2

    .line 557
    move-object/from16 v20, v10

    .line 559
    move-object/from16 v10, p0

    .line 561
    invoke-static/range {v10 .. v22}, Landroidx/compose/foundation/text/y1;->A(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V

    .line 564
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->y()V

    .line 567
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 570
    move-result v2

    .line 571
    if-eqz v2, :cond_1b

    .line 573
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 576
    :cond_1b
    move-object v4, v0

    .line 577
    move-object v5, v1

    .line 578
    goto :goto_13

    .line 579
    :cond_1c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 582
    throw v11

    .line 583
    :cond_1d
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 586
    throw v11

    .line 587
    :cond_1e
    move-object/from16 v20, v10

    .line 589
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->E()V

    .line 592
    move-object v4, v6

    .line 593
    move-object v5, v13

    .line 594
    :goto_13
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 597
    move-result-object v10

    .line 598
    if-eqz v10, :cond_1f

    .line 600
    new-instance v0, Landroidx/compose/foundation/contextmenu/b0;

    .line 602
    move-object/from16 v1, p0

    .line 604
    move/from16 v2, p1

    .line 606
    move-object/from16 v3, p2

    .line 608
    move-object v6, v8

    .line 609
    move v7, v9

    .line 610
    move/from16 v8, p8

    .line 612
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/contextmenu/b0;-><init>(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;II)V

    .line 615
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 617
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 620
    :cond_1f
    return-void
.end method

.method private static final o(ZLkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method

.method private static final p(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v2, p1

    .line 9
    move-object v3, p2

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
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/contextmenu/f0;->n(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method public static final q(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 14
    .param p0    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/contextmenu/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1208
        key = -0x12340d84
        startOffset = 0x1035
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/contextmenu/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/contextmenu/s;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p3

    .line 3
    move-object/from16 v5, p4

    .line 5
    move/from16 v6, p6

    .line 7
    const v0, -0x12340d84

    .line 10
    move-object/from16 v1, p5

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v11

    .line 16
    and-int/lit8 v1, v6, 0x6

    .line 18
    if-nez v1, :cond_1

    .line 20
    invoke-interface {v11, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    const/4 v1, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x2

    .line 29
    :goto_0
    or-int/2addr v1, v6

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v1, v6

    .line 32
    :goto_1
    and-int/lit8 v2, v6, 0x30

    .line 34
    if-nez v2, :cond_3

    .line 36
    invoke-interface {v11, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 42
    const/16 v2, 0x20

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v2, 0x10

    .line 47
    :goto_2
    or-int/2addr v1, v2

    .line 48
    :cond_3
    and-int/lit8 v2, p7, 0x4

    .line 50
    if-eqz v2, :cond_5

    .line 52
    or-int/lit16 v1, v1, 0x180

    .line 54
    :cond_4
    move-object/from16 v3, p2

    .line 56
    goto :goto_4

    .line 57
    :cond_5
    and-int/lit16 v3, v6, 0x180

    .line 59
    if-nez v3, :cond_4

    .line 61
    move-object/from16 v3, p2

    .line 63
    invoke-interface {v11, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_6

    .line 69
    const/16 v7, 0x100

    .line 71
    goto :goto_3

    .line 72
    :cond_6
    const/16 v7, 0x80

    .line 74
    :goto_3
    or-int/2addr v1, v7

    .line 75
    :goto_4
    and-int/lit16 v7, v6, 0xc00

    .line 77
    if-nez v7, :cond_8

    .line 79
    invoke-interface {v11, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_7

    .line 85
    const/16 v7, 0x800

    .line 87
    goto :goto_5

    .line 88
    :cond_7
    const/16 v7, 0x400

    .line 90
    :goto_5
    or-int/2addr v1, v7

    .line 91
    :cond_8
    and-int/lit16 v7, v6, 0x6000

    .line 93
    if-nez v7, :cond_a

    .line 95
    invoke-interface {v11, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_9

    .line 101
    const/16 v7, 0x4000

    .line 103
    goto :goto_6

    .line 104
    :cond_9
    const/16 v7, 0x2000

    .line 106
    :goto_6
    or-int/2addr v1, v7

    .line 107
    :cond_a
    and-int/lit16 v7, v1, 0x2493

    .line 109
    const/16 v8, 0x2492

    .line 111
    const/4 v9, 0x1

    .line 112
    if-eq v7, v8, :cond_b

    .line 114
    move v7, v9

    .line 115
    goto :goto_7

    .line 116
    :cond_b
    const/4 v7, 0x0

    .line 117
    :goto_7
    and-int/lit8 v8, v1, 0x1

    .line 119
    invoke-interface {v11, v7, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_f

    .line 125
    if-eqz v2, :cond_c

    .line 127
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 129
    goto :goto_8

    .line 130
    :cond_c
    move-object v2, v3

    .line 131
    :goto_8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_d

    .line 137
    const/4 v3, -0x1

    .line 138
    const-string v7, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:117)"

    .line 140
    invoke-static {v0, v1, v3, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 143
    :cond_d
    sget-object v0, Landroidx/compose/foundation/contextmenu/f0;->a:Landroidx/compose/ui/window/w;

    .line 145
    new-instance v3, Landroidx/compose/foundation/contextmenu/c0;

    .line 147
    invoke-direct {v3, v2, v4, v5}, Landroidx/compose/foundation/contextmenu/c0;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;)V

    .line 150
    const/16 v7, 0x36

    .line 152
    const v8, -0x4bc78862

    .line 155
    invoke-static {v8, v9, v3, v11, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 158
    move-result-object v10

    .line 159
    and-int/lit8 v3, v1, 0xe

    .line 161
    or-int/lit16 v3, v3, 0xd80

    .line 163
    and-int/lit8 v1, v1, 0x70

    .line 165
    or-int v12, v3, v1

    .line 167
    const/4 v13, 0x0

    .line 168
    move-object v7, p0

    .line 169
    move-object v8, p1

    .line 170
    move-object v9, v0

    .line 171
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 174
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_e

    .line 180
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 183
    :cond_e
    move-object v3, v2

    .line 184
    goto :goto_9

    .line 185
    :cond_f
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 188
    :goto_9
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 191
    move-result-object v8

    .line 192
    if-eqz v8, :cond_10

    .line 194
    new-instance v0, Landroidx/compose/foundation/contextmenu/d0;

    .line 196
    move-object v1, p0

    .line 197
    move-object v2, p1

    .line 198
    move/from16 v7, p7

    .line 200
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/contextmenu/d0;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;II)V

    .line 203
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 205
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 208
    :cond_10
    return-void
.end method

.method public static final r(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 9
    .param p0    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x100b
        key = 0x12594aee
        startOffset = 0xe4f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/contextmenu/s;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x12594aee

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p4, p5, 0x6

    .line 10
    if-nez p4, :cond_1

    .line 12
    invoke-interface {v6, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_0

    .line 18
    const/4 p4, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p4, 0x2

    .line 21
    :goto_0
    or-int/2addr p4, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p4, p5

    .line 24
    :goto_1
    and-int/lit8 v1, p5, 0x30

    .line 26
    if-nez v1, :cond_3

    .line 28
    invoke-interface {v6, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    or-int/2addr p4, v1

    .line 40
    :cond_3
    and-int/lit8 v1, p6, 0x4

    .line 42
    if-eqz v1, :cond_4

    .line 44
    or-int/lit16 p4, p4, 0x180

    .line 46
    goto :goto_4

    .line 47
    :cond_4
    and-int/lit16 v2, p5, 0x180

    .line 49
    if-nez v2, :cond_6

    .line 51
    invoke-interface {v6, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_5

    .line 57
    const/16 v2, 0x100

    .line 59
    goto :goto_3

    .line 60
    :cond_5
    const/16 v2, 0x80

    .line 62
    :goto_3
    or-int/2addr p4, v2

    .line 63
    :cond_6
    :goto_4
    and-int/lit16 v2, p5, 0xc00

    .line 65
    if-nez v2, :cond_8

    .line 67
    invoke-interface {v6, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_7

    .line 73
    const/16 v2, 0x800

    .line 75
    goto :goto_5

    .line 76
    :cond_7
    const/16 v2, 0x400

    .line 78
    :goto_5
    or-int/2addr p4, v2

    .line 79
    :cond_8
    and-int/lit16 v2, p4, 0x493

    .line 81
    const/16 v3, 0x492

    .line 83
    const/4 v4, 0x0

    .line 84
    if-eq v2, v3, :cond_9

    .line 86
    const/4 v2, 0x1

    .line 87
    goto :goto_6

    .line 88
    :cond_9
    move v2, v4

    .line 89
    :goto_6
    and-int/lit8 v3, p4, 0x1

    .line 91
    invoke-interface {v6, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_d

    .line 97
    if-eqz v1, :cond_a

    .line 99
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 101
    :cond_a
    move-object v3, p2

    .line 102
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 105
    move-result p2

    .line 106
    if-eqz p2, :cond_b

    .line 108
    const/4 p2, -0x1

    .line 109
    const-string v1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:99)"

    .line 111
    invoke-static {v0, p4, p2, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 114
    :cond_b
    invoke-static {v6, v4}, Landroidx/compose/foundation/contextmenu/g0;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/contextmenu/j;

    .line 117
    move-result-object v4

    .line 118
    and-int/lit16 p2, p4, 0x3fe

    .line 120
    shl-int/lit8 p4, p4, 0x3

    .line 122
    const v0, 0xe000

    .line 125
    and-int/2addr p4, v0

    .line 126
    or-int v7, p2, p4

    .line 128
    const/4 v8, 0x0

    .line 129
    move-object v1, p0

    .line 130
    move-object v2, p1

    .line 131
    move-object v5, p3

    .line 132
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/contextmenu/f0;->q(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 135
    move-object p1, v1

    .line 136
    move-object p4, v5

    .line 137
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_c

    .line 143
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 146
    :cond_c
    move-object p3, v3

    .line 147
    goto :goto_7

    .line 148
    :cond_d
    move-object v2, p1

    .line 149
    move-object p4, p3

    .line 150
    move-object p1, p0

    .line 151
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 154
    move-object p3, p2

    .line 155
    :goto_7
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 158
    move-result-object v0

    .line 159
    if-eqz v0, :cond_e

    .line 161
    new-instance p0, Landroidx/compose/foundation/contextmenu/z;

    .line 163
    move-object p2, v2

    .line 164
    invoke-direct/range {p0 .. p6}, Landroidx/compose/foundation/contextmenu/z;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;II)V

    .line 167
    check-cast v0, Landroidx/compose/runtime/m6;

    .line 169
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 172
    :cond_e
    return-void
.end method

.method private static final s(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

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
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/contextmenu/f0;->r(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final t(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1206
        key = -0x4bc78862
        startOffset = 0x11b3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p4, 0x1

    .line 11
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.kt:123)"

    .line 26
    const v2, -0x4bc78862

    .line 29
    invoke-static {v2, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    move-object v3, p0

    .line 35
    move-object v4, p1

    .line 36
    move-object v5, p2

    .line 37
    move-object v6, p3

    .line 38
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/contextmenu/f0;->k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_3

    .line 47
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-object v6, p3

    .line 52
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 55
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    return-object p0
.end method

.method private static final u(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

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
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/contextmenu/f0;->q(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method public static final v()Landroidx/compose/foundation/contextmenu/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/contextmenu/f0;->c:Landroidx/compose/foundation/contextmenu/j;

    .line 3
    return-object v0
.end method
