.class final Landroidx/compose/material3/k10$e;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k10;->j(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJJJLandroidx/compose/runtime/h0;II)V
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
    value = "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n*L\n225#1:446,6\n*E\n"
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
        "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n*L\n225#1:446,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/t00;


# direct methods
.method constructor <init>(Landroidx/compose/material3/t00;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/k10$e;->a:Landroidx/compose/material3/t00;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static d(Landroidx/compose/material3/t00;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/t00;->dismiss()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final h(Landroidx/compose/material3/t00;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/t00;->dismiss()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 12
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
    const-string v0, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:223)"

    .line 25
    const v1, -0x6c0a98b1

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    iget-object p2, p0, Landroidx/compose/material3/k10$e;->a:Landroidx/compose/material3/t00;

    .line 34
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 37
    move-result p2

    .line 38
    iget-object v0, p0, Landroidx/compose/material3/k10$e;->a:Landroidx/compose/material3/t00;

    .line 40
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    if-nez p2, :cond_2

    .line 46
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 48
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 51
    move-result-object p2

    .line 52
    if-ne v1, p2, :cond_3

    .line 54
    :cond_2
    new-instance v1, Landroidx/compose/material3/m10;

    .line 56
    invoke-direct {v1, v0}, Landroidx/compose/material3/m10;-><init>(Landroidx/compose/material3/t00;)V

    .line 59
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 62
    :cond_3
    move-object v2, v1

    .line 63
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 65
    sget-object p2, Landroidx/compose/material3/b7;->a:Landroidx/compose/material3/b7;

    .line 67
    invoke-virtual {p2}, Landroidx/compose/material3/b7;->a()Lkotlin/jvm/functions/Function2;

    .line 70
    move-result-object v8

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v4, 0x0

    .line 75
    const/4 v5, 0x0

    .line 76
    const/high16 v10, 0x180000

    .line 78
    const/16 v11, 0x3e

    .line 80
    move-object v9, p1

    .line 81
    invoke-static/range {v2 .. v11}, Landroidx/compose/material3/ei;->D(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 84
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_4

    .line 90
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 93
    :cond_4
    return-void

    .line 94
    :cond_5
    move-object v9, p1

    .line 95
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 98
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/k10$e;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
