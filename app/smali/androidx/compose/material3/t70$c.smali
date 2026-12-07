.class final Landroidx/compose/material3/t70$c;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70;->Q(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;Landroidx/compose/material3/v50;ZLandroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/collection/m0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n1282#2,6:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n*L\n1611#1:2145,6\n*E\n"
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
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n1282#2,6:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n*L\n1611#1:2145,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/v50;

.field final synthetic b:Landroidx/compose/material3/k;

.field final synthetic c:Z


# direct methods
.method constructor <init>(Landroidx/compose/material3/v50;Landroidx/compose/material3/k;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$c;->a:Landroidx/compose/material3/v50;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$c;->b:Landroidx/compose/material3/k;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/t70$c;->c:Z

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method

.method public static d(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/semantics/h0;->y1(Landroidx/compose/ui/semantics/k0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/semantics/h0;->y1(Landroidx/compose/ui/semantics/k0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/collection/m0;Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.ClockFace.<anonymous> (TimePicker.kt:1609)"

    .line 9
    const v1, 0x2c867b11

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 18
    sget-object v0, Lc0/b3;->a:Lc0/b3;

    .line 20
    invoke-virtual {v0}, Lc0/b3;->b()F

    .line 23
    move-result v0

    .line 24
    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 34
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    if-ne v0, v1, :cond_1

    .line 40
    new-instance v0, Landroidx/compose/material3/u70;

    .line 42
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 45
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 48
    :cond_1
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 50
    const/4 v1, 0x0

    .line 51
    const/4 v2, 0x1

    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-static {p3, v1, v0, v2, v3}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 56
    move-result-object v4

    .line 57
    invoke-static {}, Landroidx/compose/material3/t70;->y1()F

    .line 60
    move-result v5

    .line 61
    new-instance p3, Landroidx/compose/material3/t70$c$a;

    .line 63
    iget-object v0, p0, Landroidx/compose/material3/t70$c;->a:Landroidx/compose/material3/v50;

    .line 65
    iget-object v1, p0, Landroidx/compose/material3/t70$c;->b:Landroidx/compose/material3/k;

    .line 67
    iget-boolean v3, p0, Landroidx/compose/material3/t70$c;->c:Z

    .line 69
    invoke-direct {p3, v0, p1, v1, v3}, Landroidx/compose/material3/t70$c$a;-><init>(Landroidx/compose/material3/v50;Landroidx/collection/m0;Landroidx/compose/material3/k;Z)V

    .line 72
    const/16 p1, 0x36

    .line 74
    const v0, -0x5e79827

    .line 77
    invoke-static {v0, v2, p3, p2, p1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 80
    move-result-object v6

    .line 81
    const/16 v8, 0x1b0

    .line 83
    const/4 v9, 0x0

    .line 84
    move-object v7, p2

    .line 85
    invoke-static/range {v4 .. v9}, Landroidx/compose/material3/t70;->d1(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_2

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 97
    :cond_2
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/collection/m0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/t70$c;->e(Landroidx/collection/m0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
