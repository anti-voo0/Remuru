.class final Landroidx/compose/material3/t70$c$a$a$a;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70$c$a$a;->e(Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n*L\n1640#1:2145\n1644#1:2146,6\n*E\n"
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
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n*L\n1640#1:2145\n1644#1:2146,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/k;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Landroidx/compose/material3/k;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$c$a$a$a;->a:Landroidx/compose/material3/k;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/t70$c$a$a$a;->b:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic d(ILandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/t70$c$a$a$a;->h(ILandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(ILandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    int-to-float v0, v0

    .line 4
    int-to-float p0, p0

    .line 5
    add-float/2addr v0, p0

    .line 6
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->n2(Landroidx/compose/ui/semantics/k0;F)V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 10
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
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1639)"

    .line 27
    const v1, -0x5299225a

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    invoke-static {}, Landroidx/compose/material3/t70;->t1()Landroidx/collection/m0;

    .line 37
    move-result-object p2

    .line 38
    iget p2, p2, Landroidx/collection/m0;->b:I

    .line 40
    iget-object v5, p0, Landroidx/compose/material3/t70$c$a$a$a;->a:Landroidx/compose/material3/k;

    .line 42
    iget-boolean v7, p0, Landroidx/compose/material3/t70$c$a$a$a;->b:Z

    .line 44
    move v0, v2

    .line 45
    :goto_1
    if-ge v0, p2, :cond_4

    .line 47
    invoke-static {}, Landroidx/compose/material3/t70;->t1()Landroidx/collection/m0;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, v0}, Landroidx/collection/m0;->w(I)I

    .line 54
    move-result v6

    .line 55
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 57
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 60
    move-result v4

    .line 61
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 64
    move-result-object v8

    .line 65
    if-nez v4, :cond_2

    .line 67
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 69
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 72
    move-result-object v4

    .line 73
    if-ne v8, v4, :cond_3

    .line 75
    :cond_2
    new-instance v8, Landroidx/compose/material3/w70;

    .line 77
    invoke-direct {v8, v0}, Landroidx/compose/material3/w70;-><init>(I)V

    .line 80
    invoke-interface {p1, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 83
    :cond_3
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-static {v1, v2, v8, v3, v4}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 89
    move-result-object v4

    .line 90
    const/4 v9, 0x0

    .line 91
    move-object v8, p1

    .line 92
    invoke-static/range {v4 .. v9}, Landroidx/compose/material3/t70;->e1(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;IZLandroidx/compose/runtime/h0;I)V

    .line 95
    add-int/lit8 v0, v0, 0x1

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_5

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 107
    :cond_5
    return-void

    .line 108
    :cond_6
    move-object v8, p1

    .line 109
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 112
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$c$a$a$a;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
