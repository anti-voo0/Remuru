.class final Landroidx/compose/material3/l9$v;
.super Ljava/lang/Object;
.source "DatePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/l9;->F0(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/f9;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n96#2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n*L\n2263#1:2306\n2265#1:2307\n*E\n"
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
        "SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n96#2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n*L\n2263#1:2306\n2265#1:2307\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Z


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/l9$v;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/l9$v;->b:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p1, p3, 0x11

    .line 3
    const/16 v0, 0x10

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v1

    .line 11
    :goto_0
    and-int/lit8 v0, p3, 0x1

    .line 13
    invoke-interface {p2, p1, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_5

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    const-string p1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2256)"

    .line 27
    const v0, 0x7137ea62

    .line 30
    const/4 v2, -0x1

    .line 31
    invoke-static {v0, p3, v2, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/compose/material3/l9$v;->a:Lkotlin/jvm/functions/Function2;

    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object p3

    .line 40
    invoke-interface {p1, p2, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 45
    sget-object p3, Landroidx/compose/material3/t3;->a:Landroidx/compose/material3/t3;

    .line 47
    invoke-virtual {p3}, Landroidx/compose/material3/t3;->t()F

    .line 50
    move-result p3

    .line 51
    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 54
    move-result-object p3

    .line 55
    const/4 v0, 0x6

    .line 56
    invoke-static {p3, p2, v0}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 59
    sget-object p3, Landroidx/compose/material3/internal/p2$b;->a:Landroidx/compose/material3/internal/p2$b;

    .line 61
    invoke-virtual {p3}, Landroidx/compose/material3/internal/p2$b;->a()Landroidx/compose/ui/graphics/vector/d;

    .line 64
    move-result-object v2

    .line 65
    iget-boolean p3, p0, Landroidx/compose/material3/l9$v;->b:Z

    .line 67
    if-eqz p3, :cond_2

    .line 69
    const p3, 0x59f760c7

    .line 72
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 75
    sget p3, Landroidx/compose/material3/qs$b;->u:I

    .line 77
    invoke-static {p3, p2, v1}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 80
    move-result-object p3

    .line 81
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 84
    :goto_1
    move-object v3, p3

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    const p3, 0x59f8d106

    .line 89
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 92
    sget p3, Landroidx/compose/material3/qs$b;->y:I

    .line 94
    invoke-static {p3, p2, v1}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 97
    move-result-object p3

    .line 98
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 101
    goto :goto_1

    .line 102
    :goto_2
    iget-boolean p3, p0, Landroidx/compose/material3/l9$v;->b:Z

    .line 104
    if-eqz p3, :cond_3

    .line 106
    const/high16 p3, 0x43340000    # 180.0f

    .line 108
    goto :goto_3

    .line 109
    :cond_3
    const/4 p3, 0x0

    .line 110
    :goto_3
    invoke-static {p1, p3}, Landroidx/compose/ui/draw/b0;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 113
    move-result-object v4

    .line 114
    const/16 v9, 0x8

    .line 116
    const-wide/16 v5, 0x0

    .line 118
    const/4 v8, 0x0

    .line 119
    move-object v7, p2

    .line 120
    invoke-static/range {v2 .. v9}, Landroidx/compose/material3/ni;->p(Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 123
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_4

    .line 129
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 132
    :cond_4
    return-void

    .line 133
    :cond_5
    move-object v7, p2

    .line 134
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 137
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/layout/f9;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/l9$v;->d(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
