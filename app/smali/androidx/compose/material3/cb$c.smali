.class final Landroidx/compose/material3/cb$c;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/cb;->i(Landroidx/compose/material3/kb;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$5\n*L\n143#1:1119,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$DateRangePicker$5\n*L\n143#1:1119,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/kb;

.field final synthetic b:Landroidx/compose/material3/u7;


# direct methods
.method constructor <init>(Landroidx/compose/material3/kb;Landroidx/compose/material3/u7;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/cb$c;->a:Landroidx/compose/material3/kb;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/cb$c;->b:Landroidx/compose/material3/u7;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic d(Landroidx/compose/material3/kb;Landroidx/compose/material3/hd;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/cb$c;->h(Landroidx/compose/material3/kb;Landroidx/compose/material3/hd;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/material3/kb;Landroidx/compose/material3/hd;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/hd;->i()I

    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/compose/material3/kb;->d(I)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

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
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_5

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const-string v0, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:139)"

    .line 25
    const v1, 0x50102ab2

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 34
    invoke-static {}, Landroidx/compose/material3/l9;->T0()Landroidx/compose/foundation/layout/g8;

    .line 37
    move-result-object v0

    .line 38
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object v1

    .line 42
    iget-object p2, p0, Landroidx/compose/material3/cb$c;->a:Landroidx/compose/material3/kb;

    .line 44
    invoke-interface {p2}, Landroidx/compose/material3/kb;->e()I

    .line 47
    move-result v2

    .line 48
    iget-object p2, p0, Landroidx/compose/material3/cb$c;->a:Landroidx/compose/material3/kb;

    .line 50
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 53
    move-result p2

    .line 54
    iget-object v0, p0, Landroidx/compose/material3/cb$c;->a:Landroidx/compose/material3/kb;

    .line 56
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    if-nez p2, :cond_2

    .line 62
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 64
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 67
    move-result-object p2

    .line 68
    if-ne v3, p2, :cond_3

    .line 70
    :cond_2
    new-instance v3, Landroidx/compose/material3/db;

    .line 72
    invoke-direct {v3, v0}, Landroidx/compose/material3/db;-><init>(Landroidx/compose/material3/kb;)V

    .line 75
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 78
    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 80
    iget-object v4, p0, Landroidx/compose/material3/cb$c;->b:Landroidx/compose/material3/u7;

    .line 82
    const/4 v6, 0x6

    .line 83
    move-object v5, p1

    .line 84
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/l9;->c0(Landroidx/compose/ui/g0;ILkotlin/jvm/functions/Function1;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_4

    .line 93
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 96
    :cond_4
    return-void

    .line 97
    :cond_5
    move-object v5, p1

    .line 98
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 101
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/cb$c;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
