.class public final Landroidx/compose/material3/y7;
.super Ljava/lang/Object;
.source "DatePicker.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1#2:2306\n87#3:2307\n126#3:2308\n114#3:2309\n138#3:2310\n90#3:2311\n129#3:2312\n111#3:2313\n135#3:2314\n35#4:2315\n1282#5,6:2316\n1282#5,6:2322\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n*L\n654#1:2307\n660#1:2308\n696#1:2309\n697#1:2310\n704#1:2311\n705#1:2312\n712#1:2313\n713#1:2314\n710#1:2315\n722#1:2316,6\n745#1:2322,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u008b\u0002\u0010\"\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00072\u0008\u0008\u0002\u0010\r\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u00072\n\u0008\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007\u00a2\u0006\u0004\u0008\"\u0010#J+\u0010)\u001a\u00020(2\u0008\u0008\u0002\u0010%\u001a\u00020$2\u0008\u0008\u0002\u0010&\u001a\u00020$2\u0008\u0008\u0002\u0010\'\u001a\u00020$\u00a2\u0006\u0004\u0008)\u0010*J+\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010.\u001a\u00020-2\u0008\u0008\u0002\u0010/\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u00081\u00102J=\u00106\u001a\u0002002\u0008\u00104\u001a\u0004\u0018\u0001032\u0006\u0010,\u001a\u00020+2\u0006\u00105\u001a\u00020(2\u0008\u0008\u0002\u0010.\u001a\u00020-2\u0008\u0008\u0002\u0010/\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u00086\u00107J\'\u0010>\u001a\u00020=2\u0006\u00109\u001a\u0002082\u000e\u0008\u0002\u0010<\u001a\u0008\u0012\u0004\u0012\u00020;0:H\u0001\u00a2\u0006\u0004\u0008>\u0010?R\u0017\u0010E\u001a\u00020@8\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u0017\u0010K\u001a\u00020F8\u0006\u00a2\u0006\u000c\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010JR\u0017\u0010P\u001a\u00020L8\u0006\u00a2\u0006\u000c\n\u0004\u00086\u0010M\u001a\u0004\u0008N\u0010OR\u0014\u0010S\u001a\u00020$8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0014\u0010U\u001a\u00020$8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008T\u0010RR\u0014\u0010V\u001a\u00020$8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00081\u0010RR\u0018\u0010Z\u001a\u00020\u0004*\u00020W8AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010YR\u0011\u0010^\u001a\u00020[8G\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]\u00a8\u0006_"
    }
    d2 = {
        "Landroidx/compose/material3/y7;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/u7;",
        "i",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "titleContentColor",
        "headlineContentColor",
        "weekdayContentColor",
        "subheadContentColor",
        "navigationContentColor",
        "yearContentColor",
        "disabledYearContentColor",
        "currentYearContentColor",
        "selectedYearContentColor",
        "disabledSelectedYearContentColor",
        "selectedYearContainerColor",
        "disabledSelectedYearContainerColor",
        "dayContentColor",
        "disabledDayContentColor",
        "selectedDayContentColor",
        "disabledSelectedDayContentColor",
        "selectedDayContainerColor",
        "disabledSelectedDayContainerColor",
        "todayContentColor",
        "todayDateBorderColor",
        "dayInSelectionRangeContentColor",
        "dayInSelectionRangeContainerColor",
        "dividerColor",
        "Landroidx/compose/material3/j40;",
        "dateTextFieldColors",
        "j",
        "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/u7;",
        "",
        "yearSelectionSkeleton",
        "selectedDateSkeleton",
        "selectedDateDescriptionSkeleton",
        "Landroidx/compose/material3/b8;",
        "k",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/b8;",
        "Landroidx/compose/material3/hd;",
        "displayMode",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "contentColor",
        "",
        "g",
        "(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V",
        "",
        "selectedDateMillis",
        "dateFormatter",
        "d",
        "(Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/lazy/o1;",
        "lazyListState",
        "Landroidx/compose/animation/core/g0;",
        "",
        "decayAnimationSpec",
        "Landroidx/compose/foundation/gestures/y2;",
        "r",
        "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/animation/core/g0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;",
        "Lkotlin/ranges/IntRange;",
        "b",
        "Lkotlin/ranges/IntRange;",
        "q",
        "()Lkotlin/ranges/IntRange;",
        "YearRange",
        "Landroidx/compose/ui/unit/i;",
        "c",
        "F",
        "p",
        "()F",
        "TonalElevation",
        "Landroidx/compose/material3/xw;",
        "Landroidx/compose/material3/xw;",
        "m",
        "()Landroidx/compose/material3/xw;",
        "AllDates",
        "e",
        "Ljava/lang/String;",
        "YearMonthSkeleton",
        "f",
        "YearAbbrMonthDaySkeleton",
        "YearMonthWeekdayDaySkeleton",
        "Landroidx/compose/material3/o6;",
        "n",
        "(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;",
        "defaultDatePickerColors",
        "Landroidx/compose/ui/graphics/j5;",
        "o",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "shape",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1#2:2306\n87#3:2307\n126#3:2308\n114#3:2309\n138#3:2310\n90#3:2311\n129#3:2312\n111#3:2313\n135#3:2314\n35#4:2315\n1282#5,6:2316\n1282#5,6:2322\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerDefaults\n*L\n654#1:2307\n660#1:2308\n696#1:2309\n697#1:2310\n704#1:2311\n705#1:2312\n712#1:2313\n713#1:2314\n710#1:2315\n722#1:2316,6\n745#1:2322,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/y7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lkotlin/ranges/IntRange;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:F

.field private static final d:Landroidx/compose/material3/xw;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "yMMMM"

    sput-object v0, Landroidx/compose/material3/y7;->e:Ljava/lang/String;

    const-string v0, "yMMMd"

    sput-object v0, Landroidx/compose/material3/y7;->f:Ljava/lang/String;

    const-string v0, "yMMMMEEEEd"

    sput-object v0, Landroidx/compose/material3/y7;->g:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/material3/y7;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/y7;->a:Landroidx/compose/material3/y7;

    .line 8
    new-instance v0, Lkotlin/ranges/IntRange;

    .line 10
    const/4 v1, 0x1

    .line 11
    const/16 v2, 0x76c

    .line 13
    const/16 v3, 0x834

    .line 15
    invoke-direct {v0, v2, v3, v1}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 18
    sput-object v0, Landroidx/compose/material3/y7;->b:Lkotlin/ranges/IntRange;

    .line 20
    sget-object v0, Lc0/e0;->a:Lc0/e0;

    .line 22
    invoke-virtual {v0}, Lc0/e0;->a()F

    .line 25
    move-result v0

    .line 26
    sput v0, Landroidx/compose/material3/y7;->c:F

    .line 28
    new-instance v0, Landroidx/compose/material3/y7$a;

    .line 30
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    sput-object v0, Landroidx/compose/material3/y7;->d:Landroidx/compose/material3/xw;

    .line 35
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

.method public static synthetic a(Landroidx/compose/material3/y7;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/y7;->f(Landroidx/compose/material3/y7;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/y7;->e(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/y7;ILandroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/y7;->h(Landroidx/compose/material3/y7;ILandroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/k;->b:Landroidx/compose/ui/semantics/k$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/k;->b()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->O1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final f(Landroidx/compose/material3/y7;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide/from16 v6, p5

    .line 14
    move/from16 v10, p8

    .line 16
    move-object/from16 v8, p9

    .line 18
    invoke-virtual/range {v1 .. v10}, Landroidx/compose/material3/y7;->d(Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method private static final h(Landroidx/compose/material3/y7;ILandroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-wide v3, p3

    .line 11
    move v7, p6

    .line 12
    move-object v5, p7

    .line 13
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/material3/y7;->g(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method public static l(Landroidx/compose/material3/y7;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Landroidx/compose/material3/b8;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const-string p1, "yMMMM"

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    const-string p2, "yMMMd"

    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    if-eqz p4, :cond_2

    .line 17
    const-string p3, "yMMMMEEEEd"

    .line 19
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    new-instance p0, Landroidx/compose/material3/c8;

    .line 24
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/material3/c8;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    return-object p0
.end method


# virtual methods
.method public final d(Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V
    .locals 36
    .param p1    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/material3/b8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v0, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move/from16 v8, p8

    .line 11
    const v3, 0x72111f7c

    .line 14
    move-object/from16 v5, p7

    .line 16
    invoke-interface {v5, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v9

    .line 20
    and-int/lit8 v5, p9, 0x1

    .line 22
    if-eqz v5, :cond_0

    .line 24
    or-int/lit8 v5, v8, 0x6

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    and-int/lit8 v5, v8, 0x6

    .line 29
    if-nez v5, :cond_2

    .line 31
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_1

    .line 37
    const/4 v5, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v5, 0x2

    .line 40
    :goto_0
    or-int/2addr v5, v8

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v5, v8

    .line 43
    :goto_1
    and-int/lit8 v6, p9, 0x2

    .line 45
    if-eqz v6, :cond_3

    .line 47
    or-int/lit8 v5, v5, 0x30

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v6, v8, 0x30

    .line 52
    if-nez v6, :cond_5

    .line 54
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_4

    .line 60
    const/16 v6, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v6, 0x10

    .line 65
    :goto_2
    or-int/2addr v5, v6

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v6, p9, 0x4

    .line 68
    if-eqz v6, :cond_6

    .line 70
    or-int/lit16 v5, v5, 0x180

    .line 72
    goto :goto_6

    .line 73
    :cond_6
    and-int/lit16 v6, v8, 0x180

    .line 75
    if-nez v6, :cond_9

    .line 77
    and-int/lit16 v6, v8, 0x200

    .line 79
    if-nez v6, :cond_7

    .line 81
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v6

    .line 85
    goto :goto_4

    .line 86
    :cond_7
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 89
    move-result v6

    .line 90
    :goto_4
    if-eqz v6, :cond_8

    .line 92
    const/16 v6, 0x100

    .line 94
    goto :goto_5

    .line 95
    :cond_8
    const/16 v6, 0x80

    .line 97
    :goto_5
    or-int/2addr v5, v6

    .line 98
    :cond_9
    :goto_6
    and-int/lit8 v6, p9, 0x8

    .line 100
    if-eqz v6, :cond_b

    .line 102
    or-int/lit16 v5, v5, 0xc00

    .line 104
    :cond_a
    move-object/from16 v7, p4

    .line 106
    goto :goto_8

    .line 107
    :cond_b
    and-int/lit16 v7, v8, 0xc00

    .line 109
    if-nez v7, :cond_a

    .line 111
    move-object/from16 v7, p4

    .line 113
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 116
    move-result v10

    .line 117
    if-eqz v10, :cond_c

    .line 119
    const/16 v10, 0x800

    .line 121
    goto :goto_7

    .line 122
    :cond_c
    const/16 v10, 0x400

    .line 124
    :goto_7
    or-int/2addr v5, v10

    .line 125
    :goto_8
    and-int/lit16 v10, v8, 0x6000

    .line 127
    if-nez v10, :cond_f

    .line 129
    and-int/lit8 v10, p9, 0x10

    .line 131
    if-nez v10, :cond_d

    .line 133
    move-wide/from16 v10, p5

    .line 135
    invoke-interface {v9, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 138
    move-result v12

    .line 139
    if-eqz v12, :cond_e

    .line 141
    const/16 v12, 0x4000

    .line 143
    goto :goto_9

    .line 144
    :cond_d
    move-wide/from16 v10, p5

    .line 146
    :cond_e
    const/16 v12, 0x2000

    .line 148
    :goto_9
    or-int/2addr v5, v12

    .line 149
    goto :goto_a

    .line 150
    :cond_f
    move-wide/from16 v10, p5

    .line 152
    :goto_a
    and-int/lit8 v12, p9, 0x20

    .line 154
    const/high16 v13, 0x30000

    .line 156
    if-eqz v12, :cond_10

    .line 158
    or-int/2addr v5, v13

    .line 159
    goto :goto_c

    .line 160
    :cond_10
    and-int v12, v8, v13

    .line 162
    if-nez v12, :cond_12

    .line 164
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 167
    move-result v12

    .line 168
    if-eqz v12, :cond_11

    .line 170
    const/high16 v12, 0x20000

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    const/high16 v12, 0x10000

    .line 175
    :goto_b
    or-int/2addr v5, v12

    .line 176
    :cond_12
    :goto_c
    const v12, 0x12493

    .line 179
    and-int/2addr v12, v5

    .line 180
    const/4 v13, 0x1

    .line 181
    const v14, 0x12492

    .line 184
    const/4 v15, 0x0

    .line 185
    if-eq v12, v14, :cond_13

    .line 187
    move v12, v13

    .line 188
    goto :goto_d

    .line 189
    :cond_13
    move v12, v15

    .line 190
    :goto_d
    and-int/lit8 v14, v5, 0x1

    .line 192
    invoke-interface {v9, v12, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 195
    move-result v12

    .line 196
    if-eqz v12, :cond_2b

    .line 198
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u0()V

    .line 201
    and-int/lit8 v12, v8, 0x1

    .line 203
    const v14, -0xe001

    .line 206
    if-eqz v12, :cond_16

    .line 208
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->H()Z

    .line 211
    move-result v12

    .line 212
    if-eqz v12, :cond_14

    .line 214
    goto :goto_e

    .line 215
    :cond_14
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 218
    and-int/lit8 v6, p9, 0x10

    .line 220
    if-eqz v6, :cond_15

    .line 222
    and-int/2addr v5, v14

    .line 223
    :cond_15
    move v14, v5

    .line 224
    move-wide v11, v10

    .line 225
    move-object v10, v7

    .line 226
    goto :goto_10

    .line 227
    :cond_16
    :goto_e
    if-eqz v6, :cond_17

    .line 229
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 231
    goto :goto_f

    .line 232
    :cond_17
    move-object v6, v7

    .line 233
    :goto_f
    and-int/lit8 v7, p9, 0x10

    .line 235
    if-eqz v7, :cond_18

    .line 237
    shr-int/lit8 v7, v5, 0xf

    .line 239
    and-int/lit8 v7, v7, 0xe

    .line 241
    invoke-virtual {v1, v9, v7}, Landroidx/compose/material3/y7;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;

    .line 244
    move-result-object v7

    .line 245
    invoke-virtual {v7}, Landroidx/compose/material3/u7;->t()J

    .line 248
    move-result-wide v10

    .line 249
    and-int/2addr v5, v14

    .line 250
    :cond_18
    move v14, v5

    .line 251
    move-wide v11, v10

    .line 252
    move-object v10, v6

    .line 253
    :goto_10
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->i0()V

    .line 256
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 259
    move-result v5

    .line 260
    if-eqz v5, :cond_19

    .line 262
    const/4 v5, -0x1

    .line 263
    const-string v6, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:684)"

    .line 265
    invoke-static {v3, v14, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 268
    :cond_19
    invoke-static {v9, v15}, Landroidx/compose/material3/c4;->a(Landroidx/compose/runtime/h0;I)Ljava/util/Locale;

    .line 271
    move-result-object v4

    .line 272
    const/4 v7, 0x0

    .line 273
    const/4 v5, 0x0

    .line 274
    const/4 v6, 0x4

    .line 275
    move-object v3, v2

    .line 276
    move-object/from16 v2, p3

    .line 278
    invoke-static/range {v2 .. v7}, Landroidx/compose/material3/b8;->b(Landroidx/compose/material3/b8;Ljava/lang/Long;Ljava/util/Locale;ZILjava/lang/Object;)Ljava/lang/String;

    .line 281
    move-result-object v5

    .line 282
    move-object/from16 v35, v4

    .line 284
    move-object v4, v2

    .line 285
    move-object v2, v3

    .line 286
    move-object/from16 v3, v35

    .line 288
    invoke-interface {v4, v2, v3, v13}, Landroidx/compose/material3/b8;->c(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    .line 291
    move-result-object v3

    .line 292
    const-string v6, ""

    .line 294
    if-nez v3, :cond_1e

    .line 296
    const v3, 0x16a92d4b

    .line 299
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 302
    sget-object v3, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 304
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 310
    move-result v3

    .line 311
    if-ne v0, v3, :cond_1a

    .line 313
    move v3, v13

    .line 314
    goto :goto_11

    .line 315
    :cond_1a
    move v3, v15

    .line 316
    :goto_11
    if-eqz v3, :cond_1b

    .line 318
    const v3, 0x32478caf

    .line 321
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 324
    sget v3, Landroidx/compose/material3/qs$b;->q:I

    .line 326
    invoke-static {v3, v9, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 329
    move-result-object v3

    .line 330
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 333
    goto :goto_13

    .line 334
    :cond_1b
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 337
    move-result v3

    .line 338
    if-ne v0, v3, :cond_1c

    .line 340
    move v3, v13

    .line 341
    goto :goto_12

    .line 342
    :cond_1c
    move v3, v15

    .line 343
    :goto_12
    if-eqz v3, :cond_1d

    .line 345
    const v3, 0x3247984a

    .line 348
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 351
    sget v3, Landroidx/compose/material3/qs$b;->l:I

    .line 353
    invoke-static {v3, v9, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 356
    move-result-object v3

    .line 357
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 360
    goto :goto_13

    .line 361
    :cond_1d
    const v3, 0x16ac8e42

    .line 364
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 367
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 370
    move-object v3, v6

    .line 371
    :goto_13
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 374
    goto :goto_14

    .line 375
    :cond_1e
    const v7, 0x32476ef2

    .line 378
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 381
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 384
    :goto_14
    if-nez v5, :cond_23

    .line 386
    const v5, 0x16ae15c3

    .line 389
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 392
    sget-object v5, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 394
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 397
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 400
    move-result v5

    .line 401
    if-ne v0, v5, :cond_1f

    .line 403
    move v5, v13

    .line 404
    goto :goto_15

    .line 405
    :cond_1f
    move v5, v15

    .line 406
    :goto_15
    if-eqz v5, :cond_20

    .line 408
    const v5, 0x3247b541

    .line 411
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 414
    sget v5, Landroidx/compose/material3/qs$b;->n:I

    .line 416
    invoke-static {v5, v9, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 419
    move-result-object v5

    .line 420
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 423
    goto :goto_17

    .line 424
    :cond_20
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 427
    move-result v5

    .line 428
    if-ne v0, v5, :cond_21

    .line 430
    move v5, v13

    .line 431
    goto :goto_16

    .line 432
    :cond_21
    move v5, v15

    .line 433
    :goto_16
    if-eqz v5, :cond_22

    .line 435
    const v5, 0x3247bf20

    .line 438
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 441
    sget v5, Landroidx/compose/material3/qs$b;->f:I

    .line 443
    invoke-static {v5, v9, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 446
    move-result-object v5

    .line 447
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 450
    goto :goto_17

    .line 451
    :cond_22
    const v5, 0x16b11ca2

    .line 454
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 457
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 460
    move-object v5, v6

    .line 461
    :goto_17
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 464
    goto :goto_18

    .line 465
    :cond_23
    const v7, 0x3247aa20

    .line 468
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 471
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 474
    :goto_18
    sget-object v7, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 476
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 479
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 482
    move-result v7

    .line 483
    if-ne v0, v7, :cond_24

    .line 485
    move v7, v13

    .line 486
    goto :goto_19

    .line 487
    :cond_24
    move v7, v15

    .line 488
    :goto_19
    if-eqz v7, :cond_25

    .line 490
    const v6, 0x3247dd0c

    .line 493
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 496
    sget v6, Landroidx/compose/material3/qs$b;->o:I

    .line 498
    invoke-static {v6, v9, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 501
    move-result-object v6

    .line 502
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 505
    goto :goto_1b

    .line 506
    :cond_25
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 509
    move-result v7

    .line 510
    if-ne v0, v7, :cond_26

    .line 512
    move v7, v13

    .line 513
    goto :goto_1a

    .line 514
    :cond_26
    move v7, v15

    .line 515
    :goto_1a
    if-eqz v7, :cond_27

    .line 517
    const v6, 0x3247e84b

    .line 520
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 523
    sget v6, Landroidx/compose/material3/qs$b;->g:I

    .line 525
    invoke-static {v6, v9, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 528
    move-result-object v6

    .line 529
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 532
    goto :goto_1b

    .line 533
    :cond_27
    const v7, 0x16b64222

    .line 536
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 539
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 542
    :goto_1b
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 545
    move-result-object v3

    .line 546
    invoke-static {v3, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 549
    move-result-object v3

    .line 550
    invoke-static {v6, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 553
    move-result-object v3

    .line 554
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 557
    move-result v6

    .line 558
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 561
    move-result-object v7

    .line 562
    if-nez v6, :cond_28

    .line 564
    sget-object v6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 566
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 569
    move-result-object v6

    .line 570
    if-ne v7, v6, :cond_29

    .line 572
    :cond_28
    new-instance v7, Landroidx/compose/material3/v7;

    .line 574
    invoke-direct {v7, v3}, Landroidx/compose/material3/v7;-><init>(Ljava/lang/String;)V

    .line 577
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 580
    :cond_29
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 582
    const/4 v3, 0x0

    .line 583
    invoke-static {v10, v15, v7, v13, v3}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 586
    move-result-object v3

    .line 587
    shr-int/lit8 v6, v14, 0x6

    .line 589
    and-int/lit16 v6, v6, 0x380

    .line 591
    const/16 v29, 0x0

    .line 593
    const/16 v30, 0x0

    .line 595
    const/4 v13, 0x0

    .line 596
    const-wide/16 v14, 0x0

    .line 598
    const/16 v16, 0x0

    .line 600
    const/16 v17, 0x0

    .line 602
    const/16 v18, 0x0

    .line 604
    const-wide/16 v19, 0x0

    .line 606
    const/16 v21, 0x0

    .line 608
    const/16 v22, 0x0

    .line 610
    const-wide/16 v23, 0x0

    .line 612
    const/16 v25, 0x0

    .line 614
    const/16 v26, 0x0

    .line 616
    const/16 v27, 0x1

    .line 618
    const/16 v28, 0x0

    .line 620
    const/16 v33, 0x6000

    .line 622
    const v34, 0x3bff8

    .line 625
    move/from16 v32, v6

    .line 627
    move-object/from16 v31, v9

    .line 629
    move-object v6, v10

    .line 630
    move-object v10, v3

    .line 631
    move-object v9, v5

    .line 632
    invoke-static/range {v9 .. v34}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 635
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 638
    move-result v3

    .line 639
    if-eqz v3, :cond_2a

    .line 641
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 644
    :cond_2a
    move-object v5, v6

    .line 645
    move-wide v6, v11

    .line 646
    goto :goto_1c

    .line 647
    :cond_2b
    move-object/from16 v31, v9

    .line 649
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/h0;->E()V

    .line 652
    move-object v5, v7

    .line 653
    move-wide v6, v10

    .line 654
    :goto_1c
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 657
    move-result-object v10

    .line 658
    if-eqz v10, :cond_2c

    .line 660
    new-instance v0, Landroidx/compose/material3/w7;

    .line 662
    move/from16 v3, p2

    .line 664
    move/from16 v9, p9

    .line 666
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/w7;-><init>(Landroidx/compose/material3/y7;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JII)V

    .line 669
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 671
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 674
    :cond_2c
    return-void
.end method

.method public final g(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V
    .locals 33
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v2, p1

    .line 5
    move/from16 v6, p6

    .line 7
    const v0, -0x174c5e2e

    .line 10
    move-object/from16 v3, p5

    .line 12
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v3

    .line 16
    and-int/lit8 v4, p7, 0x1

    .line 18
    if-eqz v4, :cond_0

    .line 20
    or-int/lit8 v4, v6, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v4, v6, 0x6

    .line 25
    if-nez v4, :cond_2

    .line 27
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 33
    const/4 v4, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v4, 0x2

    .line 36
    :goto_0
    or-int/2addr v4, v6

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v4, v6

    .line 39
    :goto_1
    and-int/lit8 v5, p7, 0x2

    .line 41
    if-eqz v5, :cond_4

    .line 43
    or-int/lit8 v4, v4, 0x30

    .line 45
    :cond_3
    move-object/from16 v7, p2

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v7, v6, 0x30

    .line 50
    if-nez v7, :cond_3

    .line 52
    move-object/from16 v7, p2

    .line 54
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v8

    .line 58
    if-eqz v8, :cond_5

    .line 60
    const/16 v8, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v8, 0x10

    .line 65
    :goto_2
    or-int/2addr v4, v8

    .line 66
    :goto_3
    and-int/lit16 v8, v6, 0x180

    .line 68
    if-nez v8, :cond_8

    .line 70
    and-int/lit8 v8, p7, 0x4

    .line 72
    if-nez v8, :cond_6

    .line 74
    move-wide/from16 v8, p3

    .line 76
    invoke-interface {v3, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 79
    move-result v10

    .line 80
    if-eqz v10, :cond_7

    .line 82
    const/16 v10, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_6
    move-wide/from16 v8, p3

    .line 87
    :cond_7
    const/16 v10, 0x80

    .line 89
    :goto_4
    or-int/2addr v4, v10

    .line 90
    goto :goto_5

    .line 91
    :cond_8
    move-wide/from16 v8, p3

    .line 93
    :goto_5
    and-int/lit8 v10, p7, 0x8

    .line 95
    if-eqz v10, :cond_9

    .line 97
    or-int/lit16 v4, v4, 0xc00

    .line 99
    goto :goto_7

    .line 100
    :cond_9
    and-int/lit16 v10, v6, 0xc00

    .line 102
    if-nez v10, :cond_b

    .line 104
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 107
    move-result v10

    .line 108
    if-eqz v10, :cond_a

    .line 110
    const/16 v10, 0x800

    .line 112
    goto :goto_6

    .line 113
    :cond_a
    const/16 v10, 0x400

    .line 115
    :goto_6
    or-int/2addr v4, v10

    .line 116
    :cond_b
    :goto_7
    and-int/lit16 v10, v4, 0x493

    .line 118
    const/16 v11, 0x492

    .line 120
    const/4 v12, 0x0

    .line 121
    if-eq v10, v11, :cond_c

    .line 123
    const/4 v10, 0x1

    .line 124
    goto :goto_8

    .line 125
    :cond_c
    move v10, v12

    .line 126
    :goto_8
    and-int/lit8 v11, v4, 0x1

    .line 128
    invoke-interface {v3, v10, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 131
    move-result v10

    .line 132
    if-eqz v10, :cond_16

    .line 134
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u0()V

    .line 137
    and-int/lit8 v10, v6, 0x1

    .line 139
    if-eqz v10, :cond_f

    .line 141
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->H()Z

    .line 144
    move-result v10

    .line 145
    if-eqz v10, :cond_d

    .line 147
    goto :goto_9

    .line 148
    :cond_d
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 151
    and-int/lit8 v5, p7, 0x4

    .line 153
    if-eqz v5, :cond_e

    .line 155
    and-int/lit16 v4, v4, -0x381

    .line 157
    :cond_e
    move-wide v9, v8

    .line 158
    move-object v8, v7

    .line 159
    goto :goto_c

    .line 160
    :cond_f
    :goto_9
    if-eqz v5, :cond_10

    .line 162
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 164
    goto :goto_a

    .line 165
    :cond_10
    move-object v5, v7

    .line 166
    :goto_a
    and-int/lit8 v7, p7, 0x4

    .line 168
    if-eqz v7, :cond_11

    .line 170
    shr-int/lit8 v7, v4, 0x9

    .line 172
    and-int/lit8 v7, v7, 0xe

    .line 174
    invoke-virtual {v1, v3, v7}, Landroidx/compose/material3/y7;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;

    .line 177
    move-result-object v7

    .line 178
    invoke-virtual {v7}, Landroidx/compose/material3/u7;->A()J

    .line 181
    move-result-wide v7

    .line 182
    and-int/lit16 v4, v4, -0x381

    .line 184
    move-wide v9, v7

    .line 185
    :goto_b
    move-object v8, v5

    .line 186
    goto :goto_c

    .line 187
    :cond_11
    move-wide v9, v8

    .line 188
    goto :goto_b

    .line 189
    :goto_c
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->i0()V

    .line 192
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_12

    .line 198
    const/4 v5, -0x1

    .line 199
    const-string v7, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:649)"

    .line 201
    invoke-static {v0, v4, v5, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 204
    :cond_12
    sget-object v0, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 206
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 212
    move-result v0

    .line 213
    if-ne v2, v0, :cond_13

    .line 215
    const v0, -0x75ad6a1c

    .line 218
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 221
    sget v0, Landroidx/compose/material3/qs$b;->z:I

    .line 223
    invoke-static {v0, v3, v12}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 226
    move-result-object v7

    .line 227
    and-int/lit16 v0, v4, 0x3f0

    .line 229
    const/16 v27, 0x0

    .line 231
    const/16 v28, 0x0

    .line 233
    const/4 v11, 0x0

    .line 234
    const-wide/16 v12, 0x0

    .line 236
    const/4 v14, 0x0

    .line 237
    const/4 v15, 0x0

    .line 238
    const/16 v16, 0x0

    .line 240
    const-wide/16 v17, 0x0

    .line 242
    const/16 v19, 0x0

    .line 244
    const/16 v20, 0x0

    .line 246
    const-wide/16 v21, 0x0

    .line 248
    const/16 v23, 0x0

    .line 250
    const/16 v24, 0x0

    .line 252
    const/16 v25, 0x0

    .line 254
    const/16 v26, 0x0

    .line 256
    const/16 v31, 0x0

    .line 258
    const v32, 0x3fff8

    .line 261
    move/from16 v30, v0

    .line 263
    move-object/from16 v29, v3

    .line 265
    invoke-static/range {v7 .. v32}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 268
    move-object/from16 v0, v29

    .line 270
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 273
    goto :goto_d

    .line 274
    :cond_13
    move-object v0, v3

    .line 275
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 278
    move-result v3

    .line 279
    if-ne v2, v3, :cond_14

    .line 281
    const v3, -0x75ad4d9d

    .line 284
    invoke-interface {v0, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 287
    sget v3, Landroidx/compose/material3/qs$b;->m:I

    .line 289
    invoke-static {v3, v0, v12}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 292
    move-result-object v7

    .line 293
    and-int/lit16 v3, v4, 0x3f0

    .line 295
    const/16 v27, 0x0

    .line 297
    const/16 v28, 0x0

    .line 299
    const/4 v11, 0x0

    .line 300
    const-wide/16 v12, 0x0

    .line 302
    const/4 v14, 0x0

    .line 303
    const/4 v15, 0x0

    .line 304
    const/16 v16, 0x0

    .line 306
    const-wide/16 v17, 0x0

    .line 308
    const/16 v19, 0x0

    .line 310
    const/16 v20, 0x0

    .line 312
    const-wide/16 v21, 0x0

    .line 314
    const/16 v23, 0x0

    .line 316
    const/16 v24, 0x0

    .line 318
    const/16 v25, 0x0

    .line 320
    const/16 v26, 0x0

    .line 322
    const/16 v31, 0x0

    .line 324
    const v32, 0x3fff8

    .line 327
    move-object/from16 v29, v0

    .line 329
    move/from16 v30, v3

    .line 331
    invoke-static/range {v7 .. v32}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 334
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 337
    goto :goto_d

    .line 338
    :cond_14
    const v3, -0x3ff9a6d0

    .line 341
    invoke-interface {v0, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 344
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 347
    :goto_d
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_15

    .line 353
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 356
    :cond_15
    move-object v3, v8

    .line 357
    move-wide v4, v9

    .line 358
    goto :goto_e

    .line 359
    :cond_16
    move-object v0, v3

    .line 360
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 363
    move-object v3, v7

    .line 364
    move-wide v4, v8

    .line 365
    :goto_e
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 368
    move-result-object v8

    .line 369
    if-eqz v8, :cond_17

    .line 371
    new-instance v0, Landroidx/compose/material3/x7;

    .line 373
    move/from16 v7, p7

    .line 375
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/x7;-><init>(Landroidx/compose/material3/y7;ILandroidx/compose/ui/g0;JII)V

    .line 378
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 380
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 383
    :cond_17
    return-void
.end method

.method public final i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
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
    const-string v1, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:447)"

    .line 10
    const v2, -0x1067849b

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v0, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v1, 0x6

    .line 19
    invoke-virtual {v0, p1, v1}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object v0

    .line 23
    shl-int/lit8 p2, p2, 0x3

    .line 25
    and-int/lit8 p2, p2, 0x70

    .line 27
    invoke-virtual {p0, v0, p1, p2}, Landroidx/compose/material3/y7;->n(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    return-object p1
.end method

.method public final j(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/u7;
    .locals 38
    .param p49    # Landroidx/compose/material3/j40;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p50    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    move-object/from16 v0, p50

    move/from16 v1, p54

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    .line 1
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_0

    :cond_0
    move-wide/from16 v2, p1

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    .line 3
    sget-object v4, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v4

    goto :goto_1

    :cond_1
    move-wide/from16 v4, p3

    :goto_1
    and-int/lit8 v6, v1, 0x4

    if-eqz v6, :cond_2

    .line 5
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v6

    goto :goto_2

    :cond_2
    move-wide/from16 v6, p5

    :goto_2
    and-int/lit8 v8, v1, 0x8

    if-eqz v8, :cond_3

    .line 7
    sget-object v8, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v8

    goto :goto_3

    :cond_3
    move-wide/from16 v8, p7

    :goto_3
    and-int/lit8 v10, v1, 0x10

    if-eqz v10, :cond_4

    .line 9
    sget-object v10, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v10

    goto :goto_4

    :cond_4
    move-wide/from16 v10, p9

    :goto_4
    and-int/lit8 v12, v1, 0x20

    if-eqz v12, :cond_5

    .line 11
    sget-object v12, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v12

    goto :goto_5

    :cond_5
    move-wide/from16 v12, p11

    :goto_5
    and-int/lit8 v14, v1, 0x40

    if-eqz v14, :cond_6

    .line 13
    sget-object v14, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v14

    goto :goto_6

    :cond_6
    move-wide/from16 v14, p13

    :goto_6
    move-wide/from16 v16, v2

    and-int/lit16 v2, v1, 0x80

    if-eqz v2, :cond_7

    .line 15
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_7

    :cond_7
    move-wide/from16 v2, p15

    :goto_7
    move-wide/from16 p1, v2

    and-int/lit16 v2, v1, 0x100

    if-eqz v2, :cond_8

    .line 17
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_8

    :cond_8
    move-wide/from16 v2, p17

    :goto_8
    move-wide/from16 p3, v2

    and-int/lit16 v2, v1, 0x200

    if-eqz v2, :cond_9

    .line 19
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_9

    :cond_9
    move-wide/from16 v2, p19

    :goto_9
    move-wide/from16 p5, v2

    and-int/lit16 v2, v1, 0x400

    if-eqz v2, :cond_a

    .line 21
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_a

    :cond_a
    move-wide/from16 v2, p21

    :goto_a
    move-wide/from16 p7, v2

    and-int/lit16 v2, v1, 0x800

    if-eqz v2, :cond_b

    .line 23
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_b

    :cond_b
    move-wide/from16 v2, p23

    :goto_b
    move-wide/from16 p9, v2

    and-int/lit16 v2, v1, 0x1000

    if-eqz v2, :cond_c

    .line 25
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_c

    :cond_c
    move-wide/from16 v2, p25

    :goto_c
    move-wide/from16 p11, v2

    and-int/lit16 v2, v1, 0x2000

    if-eqz v2, :cond_d

    .line 27
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_d

    :cond_d
    move-wide/from16 v2, p27

    :goto_d
    move-wide/from16 p13, v2

    and-int/lit16 v2, v1, 0x4000

    if-eqz v2, :cond_e

    .line 29
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v2

    goto :goto_e

    :cond_e
    move-wide/from16 v2, p29

    :goto_e
    const v18, 0x8000

    and-int v18, v1, v18

    if-eqz v18, :cond_f

    .line 31
    sget-object v18, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v18

    goto :goto_f

    :cond_f
    move-wide/from16 v18, p31

    :goto_f
    const/high16 v20, 0x10000

    and-int v20, v1, v20

    if-eqz v20, :cond_10

    .line 33
    sget-object v20, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v20

    goto :goto_10

    :cond_10
    move-wide/from16 v20, p33

    :goto_10
    const/high16 v22, 0x20000

    and-int v22, v1, v22

    if-eqz v22, :cond_11

    .line 35
    sget-object v22, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v22

    goto :goto_11

    :cond_11
    move-wide/from16 v22, p35

    :goto_11
    const/high16 v24, 0x40000

    and-int v24, v1, v24

    if-eqz v24, :cond_12

    .line 37
    sget-object v24, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v24 .. v24}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v24

    goto :goto_12

    :cond_12
    move-wide/from16 v24, p37

    :goto_12
    const/high16 v26, 0x80000

    and-int v26, v1, v26

    if-eqz v26, :cond_13

    .line 39
    sget-object v26, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v26 .. v26}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v26

    goto :goto_13

    :cond_13
    move-wide/from16 v26, p39

    :goto_13
    const/high16 v28, 0x100000

    and-int v28, v1, v28

    if-eqz v28, :cond_14

    .line 41
    sget-object v28, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v28

    goto :goto_14

    :cond_14
    move-wide/from16 v28, p41

    :goto_14
    const/high16 v30, 0x200000

    and-int v30, v1, v30

    if-eqz v30, :cond_15

    .line 43
    sget-object v30, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v30

    goto :goto_15

    :cond_15
    move-wide/from16 v30, p43

    :goto_15
    const/high16 v32, 0x400000

    and-int v32, v1, v32

    if-eqz v32, :cond_16

    .line 45
    sget-object v32, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v32 .. v32}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v32

    goto :goto_16

    :cond_16
    move-wide/from16 v32, p45

    :goto_16
    const/high16 v34, 0x800000

    and-int v34, v1, v34

    if-eqz v34, :cond_17

    .line 47
    sget-object v34, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual/range {v34 .. v34}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    move-result-wide v34

    goto :goto_17

    :cond_17
    move-wide/from16 v34, p47

    :goto_17
    const/high16 v36, 0x1000000

    and-int v1, v1, v36

    if-eqz v1, :cond_18

    const/4 v1, 0x0

    goto :goto_18

    :cond_18
    move-object/from16 v1, p49

    .line 49
    :goto_18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v36

    move-object/from16 p15, v1

    if-eqz v36, :cond_19

    const v1, 0x76b5ce76

    move-wide/from16 p16, v2

    const-string v2, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:516)"

    move/from16 v3, p51

    move-wide/from16 v36, v4

    move/from16 v4, p52

    invoke-static {v1, v3, v4, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    goto :goto_19

    :cond_19
    move-wide/from16 p16, v2

    move-wide/from16 v36, v4

    .line 50
    :goto_19
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    const/4 v2, 0x6

    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    move-result-object v1

    shr-int/lit8 v2, p53, 0xc

    and-int/lit8 v2, v2, 0x70

    move-object/from16 v3, p0

    invoke-virtual {v3, v1, v0, v2}, Landroidx/compose/material3/y7;->n(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;

    move-result-object v0

    move-wide/from16 p18, p3

    move-wide/from16 p20, p5

    move-wide/from16 p22, p7

    move-wide/from16 p24, p9

    move-wide/from16 p26, p11

    move-wide/from16 p28, p13

    move-object/from16 p50, p15

    move-wide/from16 p30, p16

    move-wide/from16 p6, v6

    move-wide/from16 p8, v8

    move-wide/from16 p10, v10

    move-wide/from16 p12, v12

    move-wide/from16 p14, v14

    move-wide/from16 p32, v18

    move-wide/from16 p34, v20

    move-wide/from16 p36, v22

    move-wide/from16 p38, v24

    move-wide/from16 p40, v26

    move-wide/from16 p42, v28

    move-wide/from16 p46, v30

    move-wide/from16 p44, v32

    move-wide/from16 p48, v34

    move-wide/from16 p4, v36

    move-wide/from16 p16, p1

    move-object/from16 p1, v0

    move-wide/from16 p2, v16

    invoke-virtual/range {p1 .. p50}, Landroidx/compose/material3/u7;->b(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;)Landroidx/compose/material3/u7;

    move-result-object v0

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_1a
    return-object v0
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/b8;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/c8;

    .line 3
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/material3/c8;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method public final m()Landroidx/compose/material3/xw;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/y7;->d:Landroidx/compose/material3/xw;

    .line 3
    return-object v0
.end method

.method public final n(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;
    .locals 56
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getDefaultDatePickerColors"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move/from16 v2, p3

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 13
    const-string v3, "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:546)"

    .line 15
    const v4, 0x465dd82c

    .line 18
    const/4 v5, -0x1

    .line 19
    invoke-static {v4, v2, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->l()Landroidx/compose/material3/u7;

    .line 25
    move-result-object v3

    .line 26
    if-nez v3, :cond_1

    .line 28
    const v3, 0x264a7f77

    .line 31
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 34
    sget-object v3, Lc0/x;->a:Lc0/x;

    .line 36
    invoke-virtual {v3}, Lc0/x;->a()Lc0/u;

    .line 39
    move-result-object v4

    .line 40
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 43
    move-result-wide v6

    .line 44
    invoke-virtual {v3}, Lc0/x;->w()Lc0/u;

    .line 47
    move-result-object v4

    .line 48
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 51
    move-result-wide v8

    .line 52
    invoke-virtual {v3}, Lc0/x;->u()Lc0/u;

    .line 55
    move-result-object v4

    .line 56
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 59
    move-result-wide v10

    .line 60
    invoke-virtual {v3}, Lc0/x;->R()Lc0/u;

    .line 63
    move-result-object v4

    .line 64
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 67
    move-result-wide v12

    .line 68
    invoke-virtual {v3}, Lc0/x;->F()Lc0/u;

    .line 71
    move-result-object v4

    .line 72
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 75
    move-result-wide v14

    .line 76
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->w0()J

    .line 79
    move-result-wide v16

    .line 80
    invoke-virtual {v3}, Lc0/x;->Q()Lc0/u;

    .line 83
    move-result-object v4

    .line 84
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 87
    move-result-wide v18

    .line 88
    invoke-virtual {v3}, Lc0/x;->Q()Lc0/u;

    .line 91
    move-result-object v4

    .line 92
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 95
    move-result-wide v20

    .line 96
    const/16 v24, 0x0

    .line 98
    const/16 v25, 0x0

    .line 100
    const v22, 0x3ec28f5c    # 0.38f

    .line 103
    const/16 v23, 0x0

    .line 105
    const/16 v26, 0xe

    .line 107
    const/16 v27, 0x0

    .line 109
    invoke-static/range {v20 .. v27}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 112
    move-result-wide v20

    .line 113
    invoke-virtual {v3}, Lc0/x;->q()Lc0/u;

    .line 116
    move-result-object v4

    .line 117
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 120
    move-result-wide v22

    .line 121
    invoke-virtual {v3}, Lc0/x;->M()Lc0/u;

    .line 124
    move-result-object v4

    .line 125
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 128
    move-result-wide v24

    .line 129
    invoke-virtual {v3}, Lc0/x;->M()Lc0/u;

    .line 132
    move-result-object v4

    .line 133
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 136
    move-result-wide v26

    .line 137
    const/16 v30, 0x0

    .line 139
    const/16 v31, 0x0

    .line 141
    const v28, 0x3ec28f5c    # 0.38f

    .line 144
    const/16 v29, 0x0

    .line 146
    const/16 v32, 0xe

    .line 148
    const/16 v33, 0x0

    .line 150
    invoke-static/range {v26 .. v33}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 153
    move-result-wide v26

    .line 154
    invoke-virtual {v3}, Lc0/x;->L()Lc0/u;

    .line 157
    move-result-object v4

    .line 158
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 161
    move-result-wide v28

    .line 162
    invoke-virtual {v3}, Lc0/x;->L()Lc0/u;

    .line 165
    move-result-object v4

    .line 166
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 169
    move-result-wide v30

    .line 170
    const/16 v34, 0x0

    .line 172
    const/16 v35, 0x0

    .line 174
    const v32, 0x3ec28f5c    # 0.38f

    .line 177
    const/16 v33, 0x0

    .line 179
    const/16 v36, 0xe

    .line 181
    const/16 v37, 0x0

    .line 183
    invoke-static/range {v30 .. v37}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 186
    move-result-wide v30

    .line 187
    invoke-virtual {v3}, Lc0/x;->r()Lc0/u;

    .line 190
    move-result-object v4

    .line 191
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 194
    move-result-wide v32

    .line 195
    invoke-virtual {v3}, Lc0/x;->r()Lc0/u;

    .line 198
    move-result-object v4

    .line 199
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 202
    move-result-wide v34

    .line 203
    const/16 v38, 0x0

    .line 205
    const/16 v39, 0x0

    .line 207
    const v36, 0x3ec28f5c    # 0.38f

    .line 210
    const/16 v37, 0x0

    .line 212
    const/16 v40, 0xe

    .line 214
    const/16 v41, 0x0

    .line 216
    invoke-static/range {v34 .. v41}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 219
    move-result-wide v34

    .line 220
    invoke-virtual {v3}, Lc0/x;->k()Lc0/u;

    .line 223
    move-result-object v4

    .line 224
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 227
    move-result-wide v36

    .line 228
    invoke-virtual {v3}, Lc0/x;->k()Lc0/u;

    .line 231
    move-result-object v4

    .line 232
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 235
    move-result-wide v38

    .line 236
    const/16 v42, 0x0

    .line 238
    const/16 v43, 0x0

    .line 240
    const v40, 0x3ec28f5c    # 0.38f

    .line 243
    const/16 v41, 0x0

    .line 245
    const/16 v44, 0xe

    .line 247
    const/16 v45, 0x0

    .line 249
    invoke-static/range {v38 .. v45}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 252
    move-result-wide v38

    .line 253
    invoke-virtual {v3}, Lc0/x;->j()Lc0/u;

    .line 256
    move-result-object v4

    .line 257
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 260
    move-result-wide v40

    .line 261
    invoke-virtual {v3}, Lc0/x;->j()Lc0/u;

    .line 264
    move-result-object v4

    .line 265
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 268
    move-result-wide v42

    .line 269
    const/16 v46, 0x0

    .line 271
    const/16 v47, 0x0

    .line 273
    const v44, 0x3ec28f5c    # 0.38f

    .line 276
    const/16 v45, 0x0

    .line 278
    const/16 v48, 0xe

    .line 280
    const/16 v49, 0x0

    .line 282
    invoke-static/range {v42 .. v49}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 285
    move-result-wide v42

    .line 286
    invoke-virtual {v3}, Lc0/x;->q()Lc0/u;

    .line 289
    move-result-object v4

    .line 290
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 293
    move-result-wide v44

    .line 294
    invoke-virtual {v3}, Lc0/x;->o()Lc0/u;

    .line 297
    move-result-object v4

    .line 298
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 301
    move-result-wide v46

    .line 302
    invoke-virtual {v3}, Lc0/x;->H()Lc0/u;

    .line 305
    move-result-object v4

    .line 306
    invoke-static {v0, v4}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 309
    move-result-wide v50

    .line 310
    invoke-virtual {v3}, Lc0/x;->y()Lc0/u;

    .line 313
    move-result-object v3

    .line 314
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 317
    move-result-wide v48

    .line 318
    sget-object v3, Lc0/z;->a:Lc0/z;

    .line 320
    invoke-virtual {v3}, Lc0/z;->a()Lc0/u;

    .line 323
    move-result-object v3

    .line 324
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 327
    move-result-wide v52

    .line 328
    sget-object v3, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    .line 330
    and-int/lit8 v2, v2, 0xe

    .line 332
    or-int/lit8 v2, v2, 0x30

    .line 334
    invoke-virtual {v3, v0, v1, v2}, Landroidx/compose/material3/nq;->o(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/j40;

    .line 337
    move-result-object v54

    .line 338
    new-instance v5, Landroidx/compose/material3/u7;

    .line 340
    const/16 v55, 0x0

    .line 342
    invoke-direct/range {v5 .. v55}, Landroidx/compose/material3/u7;-><init>(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/j40;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 345
    invoke-virtual {v0, v5}, Landroidx/compose/material3/o6;->e1(Landroidx/compose/material3/u7;)V

    .line 348
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 351
    move-object v3, v5

    .line 352
    goto :goto_0

    .line 353
    :cond_1
    const v0, 0x26489319

    .line 356
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 359
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 362
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 365
    move-result v0

    .line 366
    if-eqz v0, :cond_2

    .line 368
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 371
    :cond_2
    return-object v3
.end method

.method public final o(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getShape"
    .end annotation

    .annotation build Lqd/l;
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
    const-string v1, "androidx.compose.material3.DatePickerDefaults.<get-shape> (DatePicker.kt:770)"

    .line 10
    const v2, 0x29c74eb3

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/x;->a:Lc0/x;

    .line 18
    invoke-virtual {p2}, Lc0/x;->d()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final p()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/y7;->c:F

    .line 3
    return v0
.end method

.method public final q()Lkotlin/ranges/IntRange;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/y7;->b:Lkotlin/ranges/IntRange;

    .line 3
    return-object v0
.end method

.method public final r(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/animation/core/g0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;
    .locals 6
    .param p1    # Landroidx/compose/foundation/lazy/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/o1;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/foundation/gestures/y2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    and-int/2addr p5, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    const/4 p2, 0x3

    .line 7
    const/4 p5, 0x0

    .line 8
    invoke-static {p5, p5, p2, v1}, Landroidx/compose/animation/core/i0;->d(FFILjava/lang/Object;)Landroidx/compose/animation/core/g0;

    .line 11
    move-result-object p2

    .line 12
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 15
    move-result p5

    .line 16
    if-eqz p5, :cond_1

    .line 18
    const-string p5, "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:741)"

    .line 20
    const v2, -0x795af2a6

    .line 23
    const/4 v3, -0x1

    .line 24
    invoke-static {v2, p4, v3, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_1
    sget-object p5, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 29
    const/4 v2, 0x6

    .line 30
    invoke-static {p5, p3, v2}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 33
    move-result-object p5

    .line 34
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 37
    move-result v3

    .line 38
    and-int/lit8 v4, p4, 0xe

    .line 40
    xor-int/2addr v4, v2

    .line 41
    const/4 v5, 0x4

    .line 42
    if-le v4, v5, :cond_2

    .line 44
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_3

    .line 50
    :cond_2
    and-int/2addr p4, v2

    .line 51
    if-ne p4, v5, :cond_4

    .line 53
    :cond_3
    const/4 p4, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    const/4 p4, 0x0

    .line 56
    :goto_0
    or-int/2addr p4, v3

    .line 57
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 60
    move-result-object v2

    .line 61
    if-nez p4, :cond_5

    .line 63
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 65
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 68
    move-result-object p4

    .line 69
    if-ne v2, p4, :cond_6

    .line 71
    :cond_5
    invoke-static {p1, v1, v0, v1}, Landroidx/compose/foundation/gestures/snapping/f;->b(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;ILjava/lang/Object;)Landroidx/compose/foundation/gestures/snapping/n;

    .line 74
    move-result-object p1

    .line 75
    new-instance p4, Landroidx/compose/material3/y7$b;

    .line 77
    invoke-direct {p4, p1}, Landroidx/compose/material3/y7$b;-><init>(Landroidx/compose/foundation/gestures/snapping/n;)V

    .line 80
    invoke-static {p4, p2, p5}, Landroidx/compose/foundation/gestures/snapping/m;->t(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;

    .line 83
    move-result-object v2

    .line 84
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 87
    :cond_6
    check-cast v2, Landroidx/compose/foundation/gestures/l5;

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_7

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 98
    :cond_7
    return-object v2
.end method
