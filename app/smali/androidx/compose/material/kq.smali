.class final Landroidx/compose/material/kq;
.super Ljava/lang/Object;
.source "ListItem.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ThreeLine\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,444:1\n99#2:445\n96#2,9:446\n106#2:527\n79#3,6:455\n86#3,3:470\n89#3,2:479\n79#3,6:492\n86#3,3:507\n89#3,2:516\n93#3:521\n93#3:526\n347#4,9:461\n356#4:481\n347#4,9:498\n356#4,3:518\n357#4,2:524\n4206#5,6:473\n4206#5,6:510\n49#6:482\n52#6:523\n70#7:483\n68#7,8:484\n77#7:522\n113#8:528\n113#8:529\n113#8:530\n113#8:531\n113#8:532\n113#8:533\n113#8:534\n113#8:535\n113#8:536\n113#8:537\n113#8:538\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ThreeLine\n*L\n316#1:445\n316#1:446,9\n316#1:527\n316#1:455,6\n316#1:470,3\n316#1:479,2\n319#1:492,6\n319#1:507,3\n319#1:516,2\n319#1:521\n316#1:526\n316#1:461,9\n316#1:481\n319#1:498,9\n319#1:518,3\n316#1:524,2\n316#1:473,6\n319#1:510,6\n318#1:482\n345#1:523\n319#1:483\n319#1:484,8\n319#1:522\n289#1:528\n292#1:529\n293#1:530\n294#1:531\n297#1:532\n298#1:533\n299#1:534\n300#1:535\n301#1:536\n302#1:537\n305#1:538\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J~\u0010\u000e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\u00082\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0008\u00082\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0008\u00082\u0013\u0010\u000c\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\u00082\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0008\u0008H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0012R\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0012R\u0014\u0010\"\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u0012R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u0012R\u0014\u0010&\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010\u0012\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/material/kq;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "icon",
        "text",
        "secondaryText",
        "overlineText",
        "trailing",
        "c",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "MinHeight",
        "IconMinPaddedWidth",
        "d",
        "IconLeftPadding",
        "e",
        "IconThreeLineVerticalPadding",
        "f",
        "ContentLeftPadding",
        "g",
        "ContentRightPadding",
        "h",
        "ThreeLineBaselineFirstOffset",
        "i",
        "ThreeLineBaselineSecondOffset",
        "j",
        "ThreeLineBaselineThirdOffset",
        "k",
        "ThreeLineTrailingTopPadding",
        "l",
        "TrailingRightPadding",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ThreeLine\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,444:1\n99#2:445\n96#2,9:446\n106#2:527\n79#3,6:455\n86#3,3:470\n89#3,2:479\n79#3,6:492\n86#3,3:507\n89#3,2:516\n93#3:521\n93#3:526\n347#4,9:461\n356#4:481\n347#4,9:498\n356#4,3:518\n357#4,2:524\n4206#5,6:473\n4206#5,6:510\n49#6:482\n52#6:523\n70#7:483\n68#7,8:484\n77#7:522\n113#8:528\n113#8:529\n113#8:530\n113#8:531\n113#8:532\n113#8:533\n113#8:534\n113#8:535\n113#8:536\n113#8:537\n113#8:538\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ThreeLine\n*L\n316#1:445\n316#1:446,9\n316#1:527\n316#1:455,6\n316#1:470,3\n316#1:479,2\n319#1:492,6\n319#1:507,3\n319#1:516,2\n319#1:521\n316#1:526\n316#1:461,9\n316#1:481\n319#1:498,9\n319#1:518,3\n316#1:524,2\n316#1:473,6\n319#1:510,6\n318#1:482\n345#1:523\n319#1:483\n319#1:484,8\n319#1:522\n289#1:528\n292#1:529\n293#1:530\n294#1:531\n297#1:532\n298#1:533\n299#1:534\n300#1:535\n301#1:536\n302#1:537\n305#1:538\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/kq;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F

.field private static final i:F

.field private static final j:F

.field private static final k:F

.field private static final l:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/kq;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/kq;->a:Landroidx/compose/material/kq;

    .line 8
    const/16 v0, 0x58

    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Landroidx/compose/material/kq;->b:F

    .line 13
    const/16 v0, 0x28

    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Landroidx/compose/material/kq;->c:F

    .line 18
    const/16 v0, 0x10

    .line 20
    int-to-float v0, v0

    .line 21
    sput v0, Landroidx/compose/material/kq;->d:F

    .line 23
    sput v0, Landroidx/compose/material/kq;->e:F

    .line 25
    sput v0, Landroidx/compose/material/kq;->f:F

    .line 27
    sput v0, Landroidx/compose/material/kq;->g:F

    .line 29
    const/16 v1, 0x1c

    .line 31
    int-to-float v1, v1

    .line 32
    sput v1, Landroidx/compose/material/kq;->h:F

    .line 34
    const/16 v1, 0x14

    .line 36
    int-to-float v1, v1

    .line 37
    sput v1, Landroidx/compose/material/kq;->i:F

    .line 39
    sput v1, Landroidx/compose/material/kq;->j:F

    .line 41
    sput v0, Landroidx/compose/material/kq;->k:F

    .line 43
    sput v0, Landroidx/compose/material/kq;->l:F

    .line 45
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/kq;->d(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material/kq;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/kq;->e(Landroidx/compose/material/kq;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x30e2
        key = -0x23812d66
        startOffset = 0x3063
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
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    move-result-object v2

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eq v0, v3, :cond_0

    .line 11
    const/4 v1, 0x1

    .line 12
    :cond_0
    and-int/lit8 v0, p4, 0x1

    .line 14
    invoke-interface {p3, v1, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 20
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    const-string v0, "androidx.compose.material.ThreeLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:338)"

    .line 28
    const v1, -0x23812d66

    .line 31
    const/4 v3, -0x1

    .line 32
    invoke-static {v1, p4, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 35
    :cond_1
    if-eqz p0, :cond_2

    .line 37
    const p4, -0x47eb6658

    .line 40
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 43
    invoke-interface {p0, p3, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    :goto_0
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const p0, 0x4a7ecfe8    # 4174842.0f

    .line 53
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 56
    goto :goto_0

    .line 57
    :goto_1
    invoke-interface {p1, p3, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    invoke-interface {p2, p3, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_4

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 76
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    return-object p0
.end method

.method private static final e(Landroidx/compose/material/kq;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v3, p2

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
    invoke-virtual/range {v1 .. v10}, Landroidx/compose/material/kq;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method


# virtual methods
.method public final c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 30
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3233
        key = 0x6275daec
        startOffset = 0x2b76
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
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
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v3, p2

    .line 3
    move-object/from16 v4, p3

    .line 5
    move-object/from16 v5, p4

    .line 7
    move-object/from16 v6, p5

    .line 9
    move-object/from16 v7, p6

    .line 11
    move/from16 v0, p8

    .line 13
    const v1, 0x6275daec

    .line 16
    move-object/from16 v2, p7

    .line 18
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v10

    .line 22
    and-int/lit8 v2, p9, 0x1

    .line 24
    const/4 v8, 0x2

    .line 25
    if-eqz v2, :cond_0

    .line 27
    or-int/lit8 v9, v0, 0x6

    .line 29
    move v11, v9

    .line 30
    move-object/from16 v9, p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    and-int/lit8 v9, v0, 0x6

    .line 35
    if-nez v9, :cond_2

    .line 37
    move-object/from16 v9, p1

    .line 39
    invoke-interface {v10, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 42
    move-result v11

    .line 43
    if-eqz v11, :cond_1

    .line 45
    const/4 v11, 0x4

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v11, v8

    .line 48
    :goto_0
    or-int/2addr v11, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object/from16 v9, p1

    .line 52
    move v11, v0

    .line 53
    :goto_1
    and-int/lit8 v12, v0, 0x30

    .line 55
    if-nez v12, :cond_4

    .line 57
    invoke-interface {v10, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 60
    move-result v12

    .line 61
    if-eqz v12, :cond_3

    .line 63
    const/16 v12, 0x20

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    const/16 v12, 0x10

    .line 68
    :goto_2
    or-int/2addr v11, v12

    .line 69
    :cond_4
    and-int/lit16 v12, v0, 0x180

    .line 71
    if-nez v12, :cond_6

    .line 73
    invoke-interface {v10, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 76
    move-result v12

    .line 77
    if-eqz v12, :cond_5

    .line 79
    const/16 v12, 0x100

    .line 81
    goto :goto_3

    .line 82
    :cond_5
    const/16 v12, 0x80

    .line 84
    :goto_3
    or-int/2addr v11, v12

    .line 85
    :cond_6
    and-int/lit16 v12, v0, 0xc00

    .line 87
    if-nez v12, :cond_8

    .line 89
    invoke-interface {v10, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 92
    move-result v12

    .line 93
    if-eqz v12, :cond_7

    .line 95
    const/16 v12, 0x800

    .line 97
    goto :goto_4

    .line 98
    :cond_7
    const/16 v12, 0x400

    .line 100
    :goto_4
    or-int/2addr v11, v12

    .line 101
    :cond_8
    and-int/lit16 v12, v0, 0x6000

    .line 103
    if-nez v12, :cond_a

    .line 105
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 108
    move-result v12

    .line 109
    if-eqz v12, :cond_9

    .line 111
    const/16 v12, 0x4000

    .line 113
    goto :goto_5

    .line 114
    :cond_9
    const/16 v12, 0x2000

    .line 116
    :goto_5
    or-int/2addr v11, v12

    .line 117
    :cond_a
    const/high16 v12, 0x30000

    .line 119
    and-int/2addr v12, v0

    .line 120
    if-nez v12, :cond_c

    .line 122
    invoke-interface {v10, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 125
    move-result v12

    .line 126
    if-eqz v12, :cond_b

    .line 128
    const/high16 v12, 0x20000

    .line 130
    goto :goto_6

    .line 131
    :cond_b
    const/high16 v12, 0x10000

    .line 133
    :goto_6
    or-int/2addr v11, v12

    .line 134
    :cond_c
    const/high16 v12, 0x180000

    .line 136
    and-int/2addr v12, v0

    .line 137
    move-object/from16 v14, p0

    .line 139
    if-nez v12, :cond_e

    .line 141
    invoke-interface {v10, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 144
    move-result v12

    .line 145
    if-eqz v12, :cond_d

    .line 147
    const/high16 v12, 0x100000

    .line 149
    goto :goto_7

    .line 150
    :cond_d
    const/high16 v12, 0x80000

    .line 152
    :goto_7
    or-int/2addr v11, v12

    .line 153
    :cond_e
    move v15, v11

    .line 154
    const v11, 0x92493

    .line 157
    and-int/2addr v11, v15

    .line 158
    const v13, 0x92492

    .line 161
    const/4 v12, 0x0

    .line 162
    if-eq v11, v13, :cond_f

    .line 164
    const/4 v11, 0x1

    .line 165
    goto :goto_8

    .line 166
    :cond_f
    move v11, v12

    .line 167
    :goto_8
    and-int/lit8 v13, v15, 0x1

    .line 169
    invoke-interface {v10, v11, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 172
    move-result v11

    .line 173
    if-eqz v11, :cond_1c

    .line 175
    if-eqz v2, :cond_10

    .line 177
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 179
    goto :goto_9

    .line 180
    :cond_10
    move-object v2, v9

    .line 181
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 184
    move-result v9

    .line 185
    if-eqz v9, :cond_11

    .line 187
    const/4 v9, -0x1

    .line 188
    const-string v11, "androidx.compose.material.ThreeLine.ListItem (ListItem.kt:314)"

    .line 190
    invoke-static {v1, v15, v9, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 193
    :cond_11
    sget v1, Landroidx/compose/material/kq;->b:F

    .line 195
    const/4 v9, 0x0

    .line 196
    const/4 v11, 0x0

    .line 197
    invoke-static {v2, v1, v9, v8, v11}, Landroidx/compose/foundation/layout/u9;->k(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 200
    move-result-object v1

    .line 201
    sget-object v8, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 203
    invoke-virtual {v8}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 206
    move-result-object v8

    .line 207
    sget-object v9, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 209
    invoke-virtual {v9}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 212
    move-result-object v13

    .line 213
    invoke-static {v8, v13, v10, v12}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 216
    move-result-object v8

    .line 217
    invoke-static {v10, v12}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 220
    move-result v13

    .line 221
    move-object/from16 p1, v11

    .line 223
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 226
    move-result-object v11

    .line 227
    invoke-static {v10, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 230
    move-result-object v1

    .line 231
    sget-object v12, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 233
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 236
    move-result-object v0

    .line 237
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 240
    move-result-object v16

    .line 241
    if-eqz v16, :cond_1b

    .line 243
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->A()V

    .line 246
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 249
    move-result v16

    .line 250
    if-eqz v16, :cond_12

    .line 252
    invoke-interface {v10, v0}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 255
    goto :goto_a

    .line 256
    :cond_12
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->v()V

    .line 259
    :goto_a
    invoke-static {v12, v10, v8, v10, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 262
    move-result-object v0

    .line 263
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 266
    move-result v8

    .line 267
    if-nez v8, :cond_13

    .line 269
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 272
    move-result-object v8

    .line 273
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    move-result-object v11

    .line 277
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    move-result v8

    .line 281
    if-nez v8, :cond_14

    .line 283
    :cond_13
    invoke-static {v13, v10, v13, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 286
    :cond_14
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 289
    move-result-object v0

    .line 290
    invoke-static {v10, v1, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 293
    sget-object v16, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 295
    if-eqz v3, :cond_19

    .line 297
    const v0, 0x78881b8a

    .line 300
    invoke-interface {v10, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 303
    sget v18, Landroidx/compose/material/kq;->d:F

    .line 305
    sget v0, Landroidx/compose/material/kq;->c:F

    .line 307
    add-float v20, v18, v0

    .line 309
    sget-object v19, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 311
    const/16 v22, 0x0

    .line 313
    const/16 v23, 0x0

    .line 315
    const/16 v24, 0xc

    .line 317
    const/16 v25, 0x0

    .line 319
    move/from16 v21, v20

    .line 321
    invoke-static/range {v19 .. v25}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 324
    move-result-object v17

    .line 325
    sget v19, Landroidx/compose/material/kq;->e:F

    .line 327
    const/16 v23, 0x0

    .line 329
    const/16 v20, 0x0

    .line 331
    const/16 v22, 0x4

    .line 333
    move/from16 v21, v19

    .line 335
    invoke-static/range {v17 .. v23}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {v9}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 342
    move-result-object v1

    .line 343
    const/4 v8, 0x0

    .line 344
    invoke-static {v1, v8}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 347
    move-result-object v1

    .line 348
    invoke-static {v10, v8}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 351
    move-result v8

    .line 352
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 355
    move-result-object v9

    .line 356
    invoke-static {v10, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 363
    move-result-object v11

    .line 364
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 367
    move-result-object v13

    .line 368
    if-eqz v13, :cond_18

    .line 370
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->A()V

    .line 373
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 376
    move-result v13

    .line 377
    if-eqz v13, :cond_15

    .line 379
    invoke-interface {v10, v11}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 382
    goto :goto_b

    .line 383
    :cond_15
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->v()V

    .line 386
    :goto_b
    invoke-static {v12, v10, v1, v10, v9}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 389
    move-result-object v1

    .line 390
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 393
    move-result v9

    .line 394
    if-nez v9, :cond_16

    .line 396
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 399
    move-result-object v9

    .line 400
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 403
    move-result-object v11

    .line 404
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    move-result v9

    .line 408
    if-nez v9, :cond_17

    .line 410
    :cond_16
    invoke-static {v8, v10, v8, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 413
    :cond_17
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 416
    move-result-object v1

    .line 417
    invoke-static {v10, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 420
    shr-int/lit8 v0, v15, 0x3

    .line 422
    and-int/lit8 v0, v0, 0xe

    .line 424
    invoke-static {v0, v3, v10}, Landroidx/compose/foundation/text/contextmenu/internal/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)V

    .line 427
    goto :goto_c

    .line 428
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 431
    throw p1

    .line 432
    :cond_19
    const v0, 0x789033b2

    .line 435
    invoke-interface {v10, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 438
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->J()V

    .line 441
    :goto_c
    sget v0, Landroidx/compose/material/kq;->h:F

    .line 443
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 446
    move-result-object v1

    .line 447
    sget v8, Landroidx/compose/material/kq;->i:F

    .line 449
    invoke-static {v8}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 452
    move-result-object v8

    .line 453
    sget v9, Landroidx/compose/material/kq;->j:F

    .line 455
    invoke-static {v9}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 458
    move-result-object v9

    .line 459
    filled-new-array {v1, v8, v9}, [Landroidx/compose/ui/unit/i;

    .line 462
    move-result-object v1

    .line 463
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 466
    move-result-object v8

    .line 467
    sget-object v17, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 469
    const/high16 v18, 0x3f800000    # 1.0f

    .line 471
    const/16 v19, 0x0

    .line 473
    const/16 v20, 0x2

    .line 475
    const/16 v21, 0x0

    .line 477
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 480
    move-result-object v22

    .line 481
    sget v23, Landroidx/compose/material/kq;->f:F

    .line 483
    sget v25, Landroidx/compose/material/kq;->g:F

    .line 485
    const/16 v24, 0x0

    .line 487
    const/16 v26, 0x0

    .line 489
    const/16 v27, 0xa

    .line 491
    const/16 v28, 0x0

    .line 493
    invoke-static/range {v22 .. v28}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 496
    move-result-object v9

    .line 497
    new-instance v1, Landroidx/compose/material/iq;

    .line 499
    invoke-direct {v1, v6, v4, v5}, Landroidx/compose/material/iq;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 502
    const v11, -0x23812d66

    .line 505
    const/16 v12, 0x36

    .line 507
    const/4 v13, 0x1

    .line 508
    invoke-static {v11, v13, v1, v10, v12}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 511
    move-result-object v1

    .line 512
    move v11, v12

    .line 513
    const/16 v12, 0x186

    .line 515
    const/4 v13, 0x0

    .line 516
    move-object/from16 v29, v10

    .line 518
    move-object v10, v1

    .line 519
    move v1, v11

    .line 520
    move-object/from16 v11, v29

    .line 522
    invoke-static/range {v8 .. v13}, Landroidx/compose/material/nc;->n(Ljava/util/List;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 525
    move-object v10, v11

    .line 526
    if-eqz v7, :cond_1a

    .line 528
    const v8, 0x7897ff14

    .line 531
    invoke-interface {v10, v8}, Landroidx/compose/runtime/h0;->N(I)V

    .line 534
    sget v19, Landroidx/compose/material/kq;->k:F

    .line 536
    sub-float v0, v0, v19

    .line 538
    sget v20, Landroidx/compose/material/kq;->l:F

    .line 540
    const/16 v18, 0x0

    .line 542
    const/16 v21, 0x0

    .line 544
    const/16 v22, 0x9

    .line 546
    const/16 v23, 0x0

    .line 548
    invoke-static/range {v17 .. v23}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 551
    move-result-object v8

    .line 552
    shr-int/lit8 v9, v15, 0x9

    .line 554
    and-int/lit16 v9, v9, 0x380

    .line 556
    or-int/lit8 v11, v9, 0x36

    .line 558
    const/4 v12, 0x0

    .line 559
    move-object v9, v7

    .line 560
    move v7, v0

    .line 561
    invoke-static/range {v7 .. v12}, Landroidx/compose/material/nc;->o(FLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 564
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->J()V

    .line 567
    goto :goto_d

    .line 568
    :cond_1a
    const v0, 0x789c30b2

    .line 571
    invoke-interface {v10, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 574
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->J()V

    .line 577
    :goto_d
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->y()V

    .line 580
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 583
    move-result v0

    .line 584
    if-eqz v0, :cond_1d

    .line 586
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 589
    goto :goto_e

    .line 590
    :cond_1b
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 593
    throw p1

    .line 594
    :cond_1c
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 597
    move-object v2, v9

    .line 598
    :cond_1d
    :goto_e
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 601
    move-result-object v10

    .line 602
    if-eqz v10, :cond_1e

    .line 604
    new-instance v0, Landroidx/compose/material/jq;

    .line 606
    move-object/from16 v7, p6

    .line 608
    move/from16 v8, p8

    .line 610
    move/from16 v9, p9

    .line 612
    move-object v1, v14

    .line 613
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/jq;-><init>(Landroidx/compose/material/kq;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;II)V

    .line 616
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 618
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 621
    :cond_1e
    return-void
.end method
