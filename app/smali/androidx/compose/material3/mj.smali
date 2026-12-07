.class public final Landroidx/compose/material3/mj;
.super Ljava/lang/Object;
.source "ListItem.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,769:1\n1282#2,6:770\n1282#2,6:776\n1247#2,6:790\n165#3:782\n163#3,7:783\n79#3,6:796\n86#3,3:811\n89#3,2:820\n93#3:825\n171#3:826\n347#4,9:802\n356#4,3:822\n4206#5,6:814\n113#6:827\n113#6:828\n113#6:829\n113#6:830\n113#6:831\n113#6:832\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt\n*L\n158#1:770,6\n183#1:776,6\n184#1:790,6\n184#1:782\n184#1:783,7\n184#1:796,6\n184#1:811,3\n184#1:820,2\n184#1:825\n184#1:826\n184#1:802,9\n184#1:822,3\n184#1:814,6\n743#1:827\n745#1:828\n747#1:829\n749#1:830\n753#1:831\n757#1:832\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001f\u001a\u00a6\u0001\u0010\u000f\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0015\u0008\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0015\u0008\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0015\u0008\u0002\u0010\u0008\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0015\u0008\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001av\u0010\u0016\u001a\u00020\u00012\u0013\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0013\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0013\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0013\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u0002H\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001aK\u0010\"\u001a\u00020\u0019*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#\u001aS\u0010,\u001a\u00020\u0019*\u00020\u00182\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008,\u0010-\u001au\u0010=\u001a\u00020<*\u00020.2\u0006\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00192\u0008\u00102\u001a\u0004\u0018\u0001012\u0008\u00103\u001a\u0004\u0018\u0001012\u0008\u00104\u001a\u0004\u0018\u0001012\u0008\u00105\u001a\u0004\u0018\u0001012\u0008\u00106\u001a\u0004\u0018\u0001012\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008=\u0010>\u001a2\u0010D\u001a\u00020\u00012\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0011\u0010C\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u0002H\u0003\u00a2\u0006\u0004\u0008D\u0010E\u001a\u001b\u0010H\u001a\u000207*\u00020F2\u0006\u0010G\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008H\u0010I\u001a\u0017\u0010J\u001a\u00020\u000c2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008J\u0010K\" \u0010R\u001a\u00020\u000c8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008L\u0010M\u0012\u0004\u0008P\u0010Q\u001a\u0004\u0008N\u0010O\" \u0010V\u001a\u00020\u000c8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008S\u0010M\u0012\u0004\u0008U\u0010Q\u001a\u0004\u0008T\u0010O\" \u0010Z\u001a\u00020\u000c8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008W\u0010M\u0012\u0004\u0008Y\u0010Q\u001a\u0004\u0008X\u0010O\" \u0010^\u001a\u00020\u000c8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008[\u0010M\u0012\u0004\u0008]\u0010Q\u001a\u0004\u0008\\\u0010O\" \u0010b\u001a\u00020\u000c8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008_\u0010M\u0012\u0004\u0008a\u0010Q\u001a\u0004\u0008`\u0010O\" \u0010d\u001a\u00020\u000c8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010M\u0012\u0004\u0008c\u0010Q\u001a\u0004\u0008M\u0010O\u00a8\u0006e"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "headlineContent",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "overlineContent",
        "supportingContent",
        "leadingContent",
        "trailingContent",
        "Landroidx/compose/material3/fj;",
        "colors",
        "Landroidx/compose/ui/unit/i;",
        "tonalElevation",
        "shadowElevation",
        "f",
        "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFLandroidx/compose/runtime/h0;II)V",
        "leading",
        "trailing",
        "headline",
        "overline",
        "supporting",
        "g",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/layout/b0;",
        "",
        "leadingWidth",
        "trailingWidth",
        "headlineWidth",
        "overlineWidth",
        "supportingWidth",
        "horizontalPadding",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "u",
        "(Landroidx/compose/ui/layout/b0;IIIIIIJ)I",
        "leadingHeight",
        "trailingHeight",
        "headlineHeight",
        "overlineHeight",
        "supportingHeight",
        "Landroidx/compose/material3/oj;",
        "listItemType",
        "verticalPadding",
        "t",
        "(Landroidx/compose/ui/layout/b0;IIIIIIIJ)I",
        "Landroidx/compose/ui/layout/h1;",
        "width",
        "height",
        "Landroidx/compose/ui/layout/t2;",
        "leadingPlaceable",
        "trailingPlaceable",
        "headlinePlaceable",
        "overlinePlaceable",
        "supportingPlaceable",
        "",
        "isThreeLine",
        "startPadding",
        "endPadding",
        "topPadding",
        "Landroidx/compose/ui/layout/g1;",
        "I",
        "(Landroidx/compose/ui/layout/h1;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZIII)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Lc0/f3;",
        "textToken",
        "content",
        "k",
        "(JLc0/f3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/unit/e;",
        "estimatedSupportingHeight",
        "H",
        "(Landroidx/compose/ui/unit/e;I)Z",
        "K",
        "(I)F",
        "a",
        "F",
        "D",
        "()F",
        "E",
        "()V",
        "ListItemVerticalPadding",
        "b",
        "B",
        "C",
        "ListItemThreeLineVerticalPadding",
        "c",
        "z",
        "A",
        "ListItemStartPadding",
        "d",
        "x",
        "y",
        "ListItemEndPadding",
        "e",
        "v",
        "w",
        "LeadingContentEndPadding",
        "G",
        "TrailingContentStartPadding",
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
        "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,769:1\n1282#2,6:770\n1282#2,6:776\n1247#2,6:790\n165#3:782\n163#3,7:783\n79#3,6:796\n86#3,3:811\n89#3,2:820\n93#3:825\n171#3:826\n347#4,9:802\n356#4,3:822\n4206#5,6:814\n113#6:827\n113#6:828\n113#6:829\n113#6:830\n113#6:831\n113#6:832\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemKt\n*L\n158#1:770,6\n183#1:776,6\n184#1:790,6\n184#1:782\n184#1:783,7\n184#1:796,6\n184#1:811,3\n184#1:820,2\n184#1:825\n184#1:826\n184#1:802,9\n184#1:822,3\n184#1:814,6\n743#1:827\n745#1:828\n747#1:829\n749#1:830\n753#1:831\n757#1:832\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/mj;->a:F

    .line 6
    const/16 v0, 0xc

    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Landroidx/compose/material3/mj;->b:F

    .line 11
    const/16 v0, 0x10

    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Landroidx/compose/material3/mj;->c:F

    .line 16
    sput v0, Landroidx/compose/material3/mj;->d:F

    .line 18
    sput v0, Landroidx/compose/material3/mj;->e:F

    .line 20
    sput v0, Landroidx/compose/material3/mj;->f:F

    .line 22
    return-void
.end method

.method public static synthetic A()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final B()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/mj;->b:F

    .line 3
    return v0
.end method

.method public static synthetic C()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final D()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/mj;->a:F

    .line 3
    return v0
.end method

.method public static synthetic E()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final F()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/mj;->f:F

    .line 3
    return v0
.end method

.method public static synthetic G()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final H(Landroidx/compose/ui/unit/e;I)Z
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x1e

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-interface {p0, v0, v1}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 10
    move-result p0

    .line 11
    if-le p1, p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final I(Landroidx/compose/ui/layout/h1;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZIII)Landroidx/compose/ui/layout/g1;
    .locals 12

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/hj;

    .line 3
    move v10, p1

    .line 4
    move v8, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object/from16 v9, p4

    .line 8
    move-object/from16 v5, p5

    .line 10
    move-object/from16 v6, p6

    .line 12
    move-object/from16 v7, p7

    .line 14
    move/from16 v3, p8

    .line 16
    move/from16 v2, p9

    .line 18
    move/from16 v11, p10

    .line 20
    move/from16 v4, p11

    .line 22
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/hj;-><init>(Landroidx/compose/ui/layout/t2;IZILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;II)V

    .line 25
    const/4 p3, 0x4

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    move/from16 p4, p1

    .line 30
    move/from16 p5, p2

    .line 32
    move/from16 p8, p3

    .line 34
    move-object/from16 p7, v0

    .line 36
    move-object/from16 p9, v1

    .line 38
    move-object/from16 p6, v2

    .line 40
    move-object p3, p0

    .line 41
    invoke-static/range {p3 .. p9}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method private static final J(Landroidx/compose/ui/layout/t2;IZILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    move/from16 v0, p7

    .line 3
    if-eqz p0, :cond_1

    .line 5
    if-eqz p2, :cond_0

    .line 7
    move v5, p3

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 18
    move-result v2

    .line 19
    invoke-interface {v1, v2, v0}, Landroidx/compose/ui/e$c;->a(II)I

    .line 22
    move-result v1

    .line 23
    move v5, v1

    .line 24
    :goto_0
    const/4 v7, 0x4

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v3, p0

    .line 28
    move v4, p1

    .line 29
    move-object/from16 v2, p11

    .line 31
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 34
    :cond_1
    invoke-static {p0}, Landroidx/compose/material3/internal/u2;->c(Landroidx/compose/ui/layout/t2;)I

    .line 37
    move-result p0

    .line 38
    add-int v3, p0, p1

    .line 40
    if-eqz p2, :cond_2

    .line 42
    move v4, p3

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {p4}, Landroidx/compose/material3/internal/u2;->a(Landroidx/compose/ui/layout/t2;)I

    .line 47
    move-result p0

    .line 48
    invoke-static {p5}, Landroidx/compose/material3/internal/u2;->a(Landroidx/compose/ui/layout/t2;)I

    .line 51
    move-result p1

    .line 52
    add-int/2addr p1, p0

    .line 53
    invoke-static {p6}, Landroidx/compose/material3/internal/u2;->a(Landroidx/compose/ui/layout/t2;)I

    .line 56
    move-result p0

    .line 57
    add-int/2addr p0, p1

    .line 58
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 60
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1, p0, v0}, Landroidx/compose/ui/e$c;->a(II)I

    .line 67
    move-result p0

    .line 68
    move v4, p0

    .line 69
    :goto_1
    if-eqz p5, :cond_3

    .line 71
    const/4 v6, 0x4

    .line 72
    const/4 v7, 0x0

    .line 73
    const/4 v5, 0x0

    .line 74
    move-object v2, p5

    .line 75
    move-object/from16 v1, p11

    .line 77
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 80
    :cond_3
    invoke-static {p5}, Landroidx/compose/material3/internal/u2;->a(Landroidx/compose/ui/layout/t2;)I

    .line 83
    move-result p0

    .line 84
    add-int/2addr v4, p0

    .line 85
    if-eqz p4, :cond_4

    .line 87
    const/4 v6, 0x4

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    move-object v2, p4

    .line 91
    move-object/from16 v1, p11

    .line 93
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 96
    :cond_4
    invoke-static {p4}, Landroidx/compose/material3/internal/u2;->a(Landroidx/compose/ui/layout/t2;)I

    .line 99
    move-result p0

    .line 100
    add-int/2addr v4, p0

    .line 101
    if-eqz p6, :cond_5

    .line 103
    const/4 v6, 0x4

    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v5, 0x0

    .line 106
    move-object v2, p6

    .line 107
    move-object/from16 v1, p11

    .line 109
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 112
    :cond_5
    if-eqz p8, :cond_7

    .line 114
    sub-int p0, p9, p10

    .line 116
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 119
    move-result p1

    .line 120
    sub-int/2addr p0, p1

    .line 121
    if-eqz p2, :cond_6

    .line 123
    goto :goto_2

    .line 124
    :cond_6
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 126
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 129
    move-result-object p1

    .line 130
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 133
    move-result p2

    .line 134
    invoke-interface {p1, p2, v0}, Landroidx/compose/ui/e$c;->a(II)I

    .line 137
    move-result p3

    .line 138
    :goto_2
    const/4 p5, 0x4

    .line 139
    const/4 p6, 0x0

    .line 140
    const/4 p4, 0x0

    .line 141
    move p2, p0

    .line 142
    move-object/from16 p1, p8

    .line 144
    move-object/from16 p0, p11

    .line 146
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 149
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    return-object p0
.end method

.method private static final K(I)F
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/oj;->b:Landroidx/compose/material3/oj$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/material3/oj;->b()I

    .line 9
    move-result v0

    .line 10
    if-ne p0, v0, :cond_0

    .line 12
    sget p0, Landroidx/compose/material3/mj;->b:F

    .line 14
    return p0

    .line 15
    :cond_0
    sget p0, Landroidx/compose/material3/mj;->a:F

    .line 17
    return p0
.end method

.method public static a(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/mj;->h(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/mj;->j(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/layout/t2;IZILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/mj;->J(Landroidx/compose/ui/layout/t2;IZILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(JLc0/f3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/mj;->l(JLc0/f3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFLandroidx/compose/runtime/h0;II)V
    .locals 25
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/fj;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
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
            "Landroidx/compose/material3/fj;",
            "FF",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move/from16 v10, p10

    move/from16 v11, p11

    const v0, 0x1d090fc6

    move-object/from16 v2, p9

    .line 1
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v2

    and-int/lit8 v3, v11, 0x1

    if-eqz v3, :cond_0

    or-int/lit8 v3, v10, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v3, v10, 0x6

    if-nez v3, :cond_2

    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x4

    goto :goto_0

    :cond_1
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v10

    goto :goto_1

    :cond_2
    move v3, v10

    :goto_1
    and-int/lit8 v4, v11, 0x2

    if-eqz v4, :cond_4

    or-int/lit8 v3, v3, 0x30

    :cond_3
    move-object/from16 v5, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v5, v10, 0x30

    if-nez v5, :cond_3

    move-object/from16 v5, p1

    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    const/16 v6, 0x20

    goto :goto_2

    :cond_5
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v3, v6

    :goto_3
    and-int/lit8 v6, v11, 0x4

    if-eqz v6, :cond_7

    or-int/lit16 v3, v3, 0x180

    :cond_6
    move-object/from16 v7, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v7, v10, 0x180

    if-nez v7, :cond_6

    move-object/from16 v7, p2

    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    const/16 v8, 0x100

    goto :goto_4

    :cond_8
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v3, v8

    :goto_5
    and-int/lit8 v8, v11, 0x8

    if-eqz v8, :cond_a

    or-int/lit16 v3, v3, 0xc00

    :cond_9
    move-object/from16 v9, p3

    goto :goto_7

    :cond_a
    and-int/lit16 v9, v10, 0xc00

    if-nez v9, :cond_9

    move-object/from16 v9, p3

    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_b

    const/16 v12, 0x800

    goto :goto_6

    :cond_b
    const/16 v12, 0x400

    :goto_6
    or-int/2addr v3, v12

    :goto_7
    and-int/lit8 v12, v11, 0x10

    if-eqz v12, :cond_d

    or-int/lit16 v3, v3, 0x6000

    :cond_c
    move-object/from16 v13, p4

    goto :goto_9

    :cond_d
    and-int/lit16 v13, v10, 0x6000

    if-nez v13, :cond_c

    move-object/from16 v13, p4

    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_e

    const/16 v14, 0x4000

    goto :goto_8

    :cond_e
    const/16 v14, 0x2000

    :goto_8
    or-int/2addr v3, v14

    :goto_9
    and-int/lit8 v14, v11, 0x20

    const/high16 v15, 0x30000

    if-eqz v14, :cond_10

    or-int/2addr v3, v15

    :cond_f
    move-object/from16 v15, p5

    goto :goto_b

    :cond_10
    and-int/2addr v15, v10

    if-nez v15, :cond_f

    move-object/from16 v15, p5

    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x20000

    goto :goto_a

    :cond_11
    const/high16 v16, 0x10000

    :goto_a
    or-int v3, v3, v16

    :goto_b
    const/high16 v16, 0x180000

    and-int v16, v10, v16

    if-nez v16, :cond_13

    and-int/lit8 v16, v11, 0x40

    move-object/from16 v0, p6

    if-nez v16, :cond_12

    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_12

    const/high16 v17, 0x100000

    goto :goto_c

    :cond_12
    const/high16 v17, 0x80000

    :goto_c
    or-int v3, v3, v17

    goto :goto_d

    :cond_13
    move-object/from16 v0, p6

    :goto_d
    and-int/lit16 v0, v11, 0x80

    const/high16 v17, 0xc00000

    if-eqz v0, :cond_15

    or-int v3, v3, v17

    :cond_14
    move/from16 v18, v0

    move/from16 v0, p7

    goto :goto_f

    :cond_15
    and-int v18, v10, v17

    if-nez v18, :cond_14

    move/from16 v18, v0

    move/from16 v0, p7

    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    move-result v19

    if-eqz v19, :cond_16

    const/high16 v19, 0x800000

    goto :goto_e

    :cond_16
    const/high16 v19, 0x400000

    :goto_e
    or-int v3, v3, v19

    :goto_f
    and-int/lit16 v0, v11, 0x100

    const/high16 v19, 0x6000000

    if-eqz v0, :cond_18

    or-int v3, v3, v19

    :cond_17
    move/from16 v19, v0

    move/from16 v0, p8

    goto :goto_11

    :cond_18
    and-int v19, v10, v19

    if-nez v19, :cond_17

    move/from16 v19, v0

    move/from16 v0, p8

    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    move-result v20

    if-eqz v20, :cond_19

    const/high16 v20, 0x4000000

    goto :goto_10

    :cond_19
    const/high16 v20, 0x2000000

    :goto_10
    or-int v3, v3, v20

    :goto_11
    const v20, 0x2492493

    and-int v0, v3, v20

    move/from16 p9, v3

    const v3, 0x2492492

    move/from16 v20, v4

    const/4 v4, 0x1

    if-eq v0, v3, :cond_1a

    move v0, v4

    goto :goto_12

    :cond_1a
    const/4 v0, 0x0

    :goto_12
    and-int/lit8 v3, p9, 0x1

    invoke-interface {v2, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_2d

    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v0, v10, 0x1

    const/4 v3, 0x6

    const v21, -0x380001

    const/16 v22, 0x0

    if-eqz v0, :cond_1d

    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    move-result v0

    if-eqz v0, :cond_1b

    goto :goto_14

    .line 2
    :cond_1b
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit8 v0, v11, 0x40

    if-eqz v0, :cond_1c

    and-int v0, p9, v21

    move-object/from16 v8, p6

    move/from16 v18, p7

    move/from16 v19, p8

    move v12, v0

    :goto_13
    move-object v0, v13

    move-object v6, v15

    goto/16 :goto_17

    :cond_1c
    move-object/from16 v8, p6

    move/from16 v18, p7

    move/from16 v19, p8

    move/from16 v12, p9

    goto :goto_13

    :cond_1d
    :goto_14
    if-eqz v20, :cond_1e

    .line 3
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object v5, v0

    :cond_1e
    if-eqz v6, :cond_1f

    move-object/from16 v7, v22

    :cond_1f
    if-eqz v8, :cond_20

    move-object/from16 v9, v22

    :cond_20
    if-eqz v12, :cond_21

    move-object/from16 v13, v22

    :cond_21
    if-eqz v14, :cond_22

    move-object/from16 v15, v22

    :cond_22
    and-int/lit8 v0, v11, 0x40

    if-eqz v0, :cond_23

    .line 4
    sget-object v0, Landroidx/compose/material3/gj;->a:Landroidx/compose/material3/gj;

    invoke-virtual {v0, v2, v3}, Landroidx/compose/material3/gj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/fj;

    move-result-object v0

    and-int v6, p9, v21

    goto :goto_15

    :cond_23
    move-object/from16 v0, p6

    move/from16 v6, p9

    :goto_15
    if-eqz v18, :cond_24

    .line 5
    sget-object v8, Landroidx/compose/material3/gj;->a:Landroidx/compose/material3/gj;

    invoke-virtual {v8}, Landroidx/compose/material3/gj;->f()F

    move-result v8

    goto :goto_16

    :cond_24
    move/from16 v8, p7

    :goto_16
    if-eqz v19, :cond_25

    .line 6
    sget-object v12, Landroidx/compose/material3/gj;->a:Landroidx/compose/material3/gj;

    invoke-virtual {v12}, Landroidx/compose/material3/gj;->f()F

    move-result v12

    move/from16 v18, v8

    move/from16 v19, v12

    move-object v8, v0

    move v12, v6

    goto :goto_13

    :cond_25
    move/from16 v19, p8

    move v12, v6

    move/from16 v18, v8

    move-object v6, v15

    move-object v8, v0

    move-object v0, v13

    .line 7
    :goto_17
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v13

    if-eqz v13, :cond_26

    const/4 v13, -0x1

    const-string v14, "androidx.compose.material3.ListItem (ListItem.kt:104)"

    const v15, 0x1d090fc6

    invoke-static {v15, v12, v13, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 8
    :cond_26
    new-instance v13, Landroidx/compose/material3/mj$b;

    invoke-direct {v13, v8, v1}, Landroidx/compose/material3/mj$b;-><init>(Landroidx/compose/material3/fj;Lkotlin/jvm/functions/Function2;)V

    const v14, 0x258aca4e

    const/16 v15, 0x36

    invoke-static {v14, v4, v13, v2, v15}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v13

    if-nez v9, :cond_27

    const v14, -0x1e70e00e

    .line 9
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v3, v22

    goto :goto_18

    :cond_27
    const v14, -0x1e70e00d

    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 10
    new-instance v14, Landroidx/compose/material3/mj$e;

    invoke-direct {v14, v8, v9}, Landroidx/compose/material3/mj$e;-><init>(Landroidx/compose/material3/fj;Lkotlin/jvm/functions/Function2;)V

    const v3, -0x4cf6537c

    invoke-static {v3, v4, v14, v2, v15}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v3

    .line 11
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    :goto_18
    if-nez v7, :cond_28

    const v14, -0x1e6c0526

    .line 12
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v1, v22

    goto :goto_19

    :cond_28
    const v14, -0x1e6c0525

    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 13
    new-instance v14, Landroidx/compose/material3/mj$d;

    invoke-direct {v14, v8, v7}, Landroidx/compose/material3/mj$d;-><init>(Landroidx/compose/material3/fj;Lkotlin/jvm/functions/Function2;)V

    const v1, 0x16329a0f

    invoke-static {v1, v4, v14, v2, v15}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v1

    .line 14
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    :goto_19
    if-nez v0, :cond_29

    const v14, -0x1e674330

    .line 15
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 p7, v0

    move-object/from16 v0, v22

    goto :goto_1a

    :cond_29
    const v14, -0x1e67432f

    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 16
    new-instance v14, Landroidx/compose/material3/mj$c;

    invoke-direct {v14, v8, v0}, Landroidx/compose/material3/mj$c;-><init>(Landroidx/compose/material3/fj;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 p7, v0

    const v0, 0x1acb90a3

    invoke-static {v0, v4, v14, v2, v15}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    .line 17
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    :goto_1a
    if-nez v6, :cond_2a

    const v14, -0x1e60e563

    .line 18
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 p2, v0

    goto :goto_1b

    :cond_2a
    const v14, -0x1e60e562

    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 19
    new-instance v14, Landroidx/compose/material3/mj$f;

    invoke-direct {v14, v8, v6}, Landroidx/compose/material3/mj$f;-><init>(Landroidx/compose/material3/fj;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 p2, v0

    const v0, 0x7403e03b

    invoke-static {v0, v4, v14, v2, v15}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v22

    .line 20
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 21
    :goto_1b
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 22
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v14

    .line 23
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v15

    if-ne v14, v15, :cond_2b

    .line 24
    new-instance v14, Landroidx/compose/material3/jj;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 25
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 26
    :cond_2b
    check-cast v14, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v4, v14}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    move-result-object v0

    invoke-interface {v0, v5}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v0

    .line 27
    sget-object v14, Landroidx/compose/material3/gj;->a:Landroidx/compose/material3/gj;

    const/4 v15, 0x6

    invoke-virtual {v14, v2, v15}, Landroidx/compose/material3/gj;->g(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v14

    move-object/from16 v16, v13

    move-object v13, v14

    .line 28
    invoke-virtual {v8}, Landroidx/compose/material3/fj;->a()J

    move-result-wide v14

    move-object/from16 v21, v16

    move/from16 v20, v17

    .line 29
    invoke-virtual {v8, v4}, Landroidx/compose/material3/fj;->m(Z)J

    move-result-wide v16

    .line 30
    new-instance v23, Landroidx/compose/material3/mj$a;

    move-object/from16 p5, v1

    move-object/from16 p6, v3

    move-object/from16 p4, v21

    move-object/from16 p3, v22

    move-object/from16 p1, v23

    invoke-direct/range {p1 .. p6}, Landroidx/compose/material3/mj$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v1, p1

    const v3, 0x4713ef21

    move-object/from16 p1, v0

    const/16 v0, 0x36

    invoke-static {v3, v4, v1, v2, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v21

    shr-int/lit8 v0, v12, 0x9

    const v1, 0xe000

    and-int/2addr v1, v0

    or-int v1, v1, v20

    const/high16 v3, 0x70000

    and-int/2addr v0, v3

    or-int v23, v1, v0

    const/16 v24, 0x40

    const/16 v20, 0x0

    move-object/from16 v12, p1

    move-object/from16 v22, v2

    .line 31
    invoke-static/range {v12 .. v24}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v0

    if-eqz v0, :cond_2c

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_2c
    move-object v2, v5

    move-object v3, v7

    move-object v7, v8

    move-object v4, v9

    move/from16 v8, v18

    move/from16 v9, v19

    move-object/from16 v5, p7

    goto :goto_1c

    :cond_2d
    move-object/from16 v22, v2

    .line 32
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->E()V

    move/from16 v8, p7

    move-object v2, v5

    move-object v3, v7

    move-object v4, v9

    move-object v5, v13

    move-object v6, v15

    move-object/from16 v7, p6

    move/from16 v9, p8

    .line 33
    :goto_1c
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v12

    if-eqz v12, :cond_2e

    new-instance v0, Landroidx/compose/material3/kj;

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/kj;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFII)V

    check-cast v12, Landroidx/compose/runtime/m6;

    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_2e
    return-void
.end method

.method private static final g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 18
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]"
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
    move/from16 v6, p6

    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v8, 0x4

    .line 15
    const/4 v9, 0x1

    .line 16
    const v10, -0x3a70552

    .line 19
    move-object/from16 v11, p5

    .line 21
    invoke-interface {v11, v10}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 24
    move-result-object v11

    .line 25
    and-int/lit8 v12, v6, 0x6

    .line 27
    if-nez v12, :cond_1

    .line 29
    invoke-interface {v11, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v12

    .line 33
    if-eqz v12, :cond_0

    .line 35
    move v12, v8

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v12, 0x2

    .line 38
    :goto_0
    or-int/2addr v12, v6

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v12, v6

    .line 41
    :goto_1
    and-int/lit8 v13, v6, 0x30

    .line 43
    if-nez v13, :cond_3

    .line 45
    invoke-interface {v11, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 48
    move-result v13

    .line 49
    if-eqz v13, :cond_2

    .line 51
    const/16 v13, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v13, 0x10

    .line 56
    :goto_2
    or-int/2addr v12, v13

    .line 57
    :cond_3
    and-int/lit16 v13, v6, 0x180

    .line 59
    if-nez v13, :cond_5

    .line 61
    invoke-interface {v11, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 64
    move-result v13

    .line 65
    if-eqz v13, :cond_4

    .line 67
    const/16 v13, 0x100

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v13, 0x80

    .line 72
    :goto_3
    or-int/2addr v12, v13

    .line 73
    :cond_5
    and-int/lit16 v13, v6, 0xc00

    .line 75
    if-nez v13, :cond_7

    .line 77
    invoke-interface {v11, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 80
    move-result v13

    .line 81
    if-eqz v13, :cond_6

    .line 83
    const/16 v13, 0x800

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v13, 0x400

    .line 88
    :goto_4
    or-int/2addr v12, v13

    .line 89
    :cond_7
    and-int/lit16 v13, v6, 0x6000

    .line 91
    if-nez v13, :cond_9

    .line 93
    invoke-interface {v11, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 96
    move-result v13

    .line 97
    if-eqz v13, :cond_8

    .line 99
    const/16 v13, 0x4000

    .line 101
    goto :goto_5

    .line 102
    :cond_8
    const/16 v13, 0x2000

    .line 104
    :goto_5
    or-int/2addr v12, v13

    .line 105
    :cond_9
    and-int/lit16 v13, v12, 0x2493

    .line 107
    const/16 v14, 0x2492

    .line 109
    if-eq v13, v14, :cond_a

    .line 111
    move v13, v9

    .line 112
    goto :goto_6

    .line 113
    :cond_a
    move v13, v0

    .line 114
    :goto_6
    and-int/lit8 v14, v12, 0x1

    .line 116
    invoke-interface {v11, v13, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 119
    move-result v13

    .line 120
    if-eqz v13, :cond_16

    .line 122
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_b

    .line 128
    const/4 v13, -0x1

    .line 129
    const-string v14, "androidx.compose.material3.ListItemLayout (ListItem.kt:181)"

    .line 131
    invoke-static {v10, v12, v13, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 134
    :cond_b
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 137
    move-result-object v10

    .line 138
    sget-object v12, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 140
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 143
    move-result-object v13

    .line 144
    if-ne v10, v13, :cond_c

    .line 146
    new-instance v10, Landroidx/compose/material3/nj;

    .line 148
    invoke-direct {v10}, Landroidx/compose/material3/nj;-><init>()V

    .line 151
    invoke-interface {v11, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 154
    :cond_c
    check-cast v10, Landroidx/compose/material3/nj;

    .line 156
    if-nez v4, :cond_d

    .line 158
    sget-object v13, Landroidx/compose/material3/u6;->a:Landroidx/compose/material3/u6;

    .line 160
    invoke-virtual {v13}, Landroidx/compose/material3/u6;->a()Lkotlin/jvm/functions/Function2;

    .line 163
    move-result-object v13

    .line 164
    goto :goto_7

    .line 165
    :cond_d
    move-object v13, v4

    .line 166
    :goto_7
    if-nez v5, :cond_e

    .line 168
    sget-object v14, Landroidx/compose/material3/u6;->a:Landroidx/compose/material3/u6;

    .line 170
    invoke-virtual {v14}, Landroidx/compose/material3/u6;->d()Lkotlin/jvm/functions/Function2;

    .line 173
    move-result-object v14

    .line 174
    goto :goto_8

    .line 175
    :cond_e
    move-object v14, v5

    .line 176
    :goto_8
    if-nez v1, :cond_f

    .line 178
    sget-object v15, Landroidx/compose/material3/u6;->a:Landroidx/compose/material3/u6;

    .line 180
    invoke-virtual {v15}, Landroidx/compose/material3/u6;->b()Lkotlin/jvm/functions/Function2;

    .line 183
    move-result-object v15

    .line 184
    goto :goto_9

    .line 185
    :cond_f
    move-object v15, v1

    .line 186
    :goto_9
    if-nez v2, :cond_10

    .line 188
    sget-object v16, Landroidx/compose/material3/u6;->a:Landroidx/compose/material3/u6;

    .line 190
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/material3/u6;->c()Lkotlin/jvm/functions/Function2;

    .line 193
    move-result-object v16

    .line 194
    :goto_a
    const/16 v17, 0x2

    .line 196
    goto :goto_b

    .line 197
    :cond_10
    move-object/from16 v16, v2

    .line 199
    goto :goto_a

    .line 200
    :goto_b
    const/4 v7, 0x5

    .line 201
    new-array v7, v7, [Lkotlin/jvm/functions/Function2;

    .line 203
    aput-object v3, v7, v0

    .line 205
    aput-object v13, v7, v9

    .line 207
    aput-object v14, v7, v17

    .line 209
    const/4 v9, 0x3

    .line 210
    aput-object v15, v7, v9

    .line 212
    aput-object v16, v7, v8

    .line 214
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 217
    move-result-object v7

    .line 218
    sget-object v8, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 220
    invoke-static {v7}, Landroidx/compose/ui/layout/s0;->e(Ljava/util/List;)Lkotlin/jvm/functions/Function2;

    .line 223
    move-result-object v7

    .line 224
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 227
    move-result-object v9

    .line 228
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 231
    move-result-object v12

    .line 232
    if-ne v9, v12, :cond_11

    .line 234
    new-instance v9, Landroidx/compose/ui/layout/n1;

    .line 236
    invoke-direct {v9, v10}, Landroidx/compose/ui/layout/n1;-><init>(Landroidx/compose/ui/layout/m1;)V

    .line 239
    invoke-interface {v11, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 242
    :cond_11
    check-cast v9, Landroidx/compose/ui/layout/f1;

    .line 244
    invoke-static {v11, v0}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 247
    move-result v10

    .line 248
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 251
    move-result-object v12

    .line 252
    invoke-static {v11, v8}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 255
    move-result-object v8

    .line 256
    sget-object v13, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 258
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 261
    move-result-object v14

    .line 262
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 265
    move-result-object v15

    .line 266
    if-eqz v15, :cond_15

    .line 268
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->A()V

    .line 271
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->Y()Z

    .line 274
    move-result v15

    .line 275
    if-eqz v15, :cond_12

    .line 277
    invoke-interface {v11, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 280
    goto :goto_c

    .line 281
    :cond_12
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->v()V

    .line 284
    :goto_c
    invoke-static {v13, v11, v9, v11, v12}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 287
    move-result-object v9

    .line 288
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->Y()Z

    .line 291
    move-result v12

    .line 292
    if-nez v12, :cond_13

    .line 294
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 297
    move-result-object v12

    .line 298
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 301
    move-result-object v14

    .line 302
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    move-result v12

    .line 306
    if-nez v12, :cond_14

    .line 308
    :cond_13
    invoke-static {v10, v11, v10, v9}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 311
    :cond_14
    invoke-static {v13, v11, v8, v0}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 314
    move-result-object v0

    .line 315
    check-cast v7, Landroidx/compose/runtime/internal/z;

    .line 317
    invoke-virtual {v7, v11, v0}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->y()V

    .line 323
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_17

    .line 329
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 332
    goto :goto_d

    .line 333
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 336
    const/4 v0, 0x0

    .line 337
    throw v0

    .line 338
    :cond_16
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 341
    :cond_17
    :goto_d
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 344
    move-result-object v7

    .line 345
    if-eqz v7, :cond_18

    .line 347
    new-instance v0, Landroidx/compose/material3/ij;

    .line 349
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/ij;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)V

    .line 352
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 354
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 357
    :cond_18
    return-void
.end method

.method private static final h(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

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
    move-object v5, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/mj;->g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final i(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final j(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move-object/from16 v5, p4

    .line 14
    move-object/from16 v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    move/from16 v8, p7

    .line 20
    move/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/mj;->f(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/fj;FFLandroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final k(JLc0/f3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lc0/f3;",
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
    const v0, -0x1102d020

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p4, p5, 0x6

    .line 10
    if-nez p4, :cond_1

    .line 12
    invoke-interface {v5, p0, p1}, Landroidx/compose/runtime/h0;->U(J)Z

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
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 31
    move-result v1

    .line 32
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 38
    const/16 v1, 0x20

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/16 v1, 0x10

    .line 43
    :goto_2
    or-int/2addr p4, v1

    .line 44
    :cond_3
    and-int/lit16 v1, p5, 0x180

    .line 46
    if-nez v1, :cond_5

    .line 48
    invoke-interface {v5, p3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_4

    .line 54
    const/16 v1, 0x100

    .line 56
    goto :goto_3

    .line 57
    :cond_4
    const/16 v1, 0x80

    .line 59
    :goto_3
    or-int/2addr p4, v1

    .line 60
    :cond_5
    and-int/lit16 v1, p4, 0x93

    .line 62
    const/16 v2, 0x92

    .line 64
    if-eq v1, v2, :cond_6

    .line 66
    const/4 v1, 0x1

    .line 67
    goto :goto_4

    .line 68
    :cond_6
    const/4 v1, 0x0

    .line 69
    :goto_4
    and-int/lit8 v2, p4, 0x1

    .line 71
    invoke-interface {v5, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_8

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_7

    .line 83
    const/4 v1, -0x1

    .line 84
    const-string v2, "androidx.compose.material3.ProvideTextStyleFromToken (ListItem.kt:703)"

    .line 86
    invoke-static {v0, p4, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 89
    :cond_7
    shr-int/lit8 v0, p4, 0x3

    .line 91
    and-int/lit8 v0, v0, 0xe

    .line 93
    invoke-static {p2, v5, v0}, Landroidx/compose/material3/ma0;->e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;

    .line 96
    move-result-object v3

    .line 97
    and-int/lit16 v6, p4, 0x38e

    .line 99
    move-wide v1, p0

    .line 100
    move-object v4, p3

    .line 101
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/internal/k3;->b(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 104
    move-object p4, v4

    .line 105
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 108
    move-result p0

    .line 109
    if-eqz p0, :cond_9

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 114
    goto :goto_5

    .line 115
    :cond_8
    move-wide v1, p0

    .line 116
    move-object p4, p3

    .line 117
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 120
    :cond_9
    :goto_5
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 123
    move-result-object v0

    .line 124
    if-eqz v0, :cond_a

    .line 126
    new-instance p0, Landroidx/compose/material3/lj;

    .line 128
    move-object p3, p2

    .line 129
    move-wide p1, v1

    .line 130
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material3/lj;-><init>(JLc0/f3;Lkotlin/jvm/functions/Function2;I)V

    .line 133
    check-cast v0, Landroidx/compose/runtime/m6;

    .line 135
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 138
    :cond_a
    return-void
.end method

.method private static final l(JLc0/f3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move-wide v0, p0

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p5

    .line 11
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/mj;->k(JLc0/f3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method public static final synthetic m(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/mj;->g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

.method public static final synthetic n(JLc0/f3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/mj;->k(JLc0/f3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

.method public static final synthetic o(Landroidx/compose/ui/layout/b0;IIIIIIIJ)I
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/mj;->t(Landroidx/compose/ui/layout/b0;IIIIIIIJ)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic p(Landroidx/compose/ui/layout/b0;IIIIIIJ)I
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/mj;->u(Landroidx/compose/ui/layout/b0;IIIIIIJ)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic q(Landroidx/compose/ui/unit/e;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/mj;->H(Landroidx/compose/ui/unit/e;I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic r(Landroidx/compose/ui/layout/h1;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZIII)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/mj;->I(Landroidx/compose/ui/layout/h1;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZIII)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic s(I)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/mj;->K(I)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final t(Landroidx/compose/ui/layout/b0;IIIIIIIJ)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/oj;->b:Landroidx/compose/material3/oj$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/material3/oj;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p6, v1, :cond_0

    .line 12
    sget-object p6, Lc0/d1;->a:Lc0/d1;

    .line 14
    invoke-virtual {p6}, Lc0/d1;->M()F

    .line 17
    move-result p6

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/material3/oj;->c()I

    .line 25
    move-result v0

    .line 26
    if-ne p6, v0, :cond_1

    .line 28
    sget-object p6, Lc0/d1;->a:Lc0/d1;

    .line 30
    invoke-virtual {p6}, Lc0/d1;->c0()F

    .line 33
    move-result p6

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object p6, Lc0/d1;->a:Lc0/d1;

    .line 37
    invoke-virtual {p6}, Lc0/d1;->W()F

    .line 40
    move-result p6

    .line 41
    :goto_0
    invoke-static {p8, p9}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 44
    move-result v0

    .line 45
    invoke-interface {p0, p6}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 48
    move-result p0

    .line 49
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 52
    move-result p0

    .line 53
    add-int/2addr p3, p4

    .line 54
    add-int/2addr p3, p5

    .line 55
    invoke-static {p3, p2}, Ljava/lang/Math;->max(II)I

    .line 58
    move-result p2

    .line 59
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 62
    move-result p1

    .line 63
    add-int/2addr p1, p7

    .line 64
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 67
    move-result p0

    .line 68
    invoke-static {p8, p9}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 71
    move-result p1

    .line 72
    if-le p0, p1, :cond_2

    .line 74
    return p1

    .line 75
    :cond_2
    return p0
.end method

.method private static final u(Landroidx/compose/ui/layout/b0;IIIIIIJ)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p7, p8}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-static {p7, p8}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p4, p5}, Ljava/lang/Math;->max(II)I

    .line 15
    move-result p0

    .line 16
    invoke-static {p3, p0}, Ljava/lang/Math;->max(II)I

    .line 19
    move-result p0

    .line 20
    add-int/2addr p6, p1

    .line 21
    add-int/2addr p6, p0

    .line 22
    add-int/2addr p6, p2

    .line 23
    return p6
.end method

.method public static final v()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/mj;->e:F

    .line 3
    return v0
.end method

.method public static synthetic w()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final x()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/mj;->d:F

    .line 3
    return v0
.end method

.method public static synthetic y()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final z()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/mj;->c:F

    .line 3
    return v0
.end method
