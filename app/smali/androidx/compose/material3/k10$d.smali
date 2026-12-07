.class final Landroidx/compose/material3/k10$d;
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
    value = "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n*L\n214#1:446,6\n*E\n"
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
        "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n*L\n214#1:446,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:J

.field final synthetic b:Landroidx/compose/material3/t00;

.field final synthetic c:Ljava/lang/String;


# direct methods
.method constructor <init>(JLandroidx/compose/material3/t00;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/material3/k10$d;->a:J

    .line 3
    iput-object p3, p0, Landroidx/compose/material3/k10$d;->b:Landroidx/compose/material3/t00;

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/k10$d;->c:Ljava/lang/String;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method

.method public static d(Landroidx/compose/material3/t00;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/t00;->c()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final h(Landroidx/compose/material3/t00;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/t00;->c()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 13
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move v0, p2

    .line 2
    and-int/lit8 v1, v0, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v12, 0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 8
    move v1, v12

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 13
    invoke-interface {p1, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_5

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 25
    const-string v1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:211)"

    .line 27
    const v2, -0x5227657f

    .line 30
    const/4 v3, -0x1

    .line 31
    invoke-static {v2, p2, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object v0, Landroidx/compose/material3/t3;->a:Landroidx/compose/material3/t3;

    .line 36
    iget-wide v3, p0, Landroidx/compose/material3/k10$d;->a:J

    .line 38
    const-wide/16 v5, 0x0

    .line 40
    const-wide/16 v7, 0x0

    .line 42
    const-wide/16 v1, 0x0

    .line 44
    const/16 v10, 0x6000

    .line 46
    const/16 v11, 0xd

    .line 48
    move-object v9, p1

    .line 49
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/material3/t3;->G(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/s3;

    .line 52
    move-result-object v4

    .line 53
    iget-object v0, p0, Landroidx/compose/material3/k10$d;->b:Landroidx/compose/material3/t00;

    .line 55
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 58
    move-result v0

    .line 59
    iget-object v1, p0, Landroidx/compose/material3/k10$d;->b:Landroidx/compose/material3/t00;

    .line 61
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    if-nez v0, :cond_2

    .line 67
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 69
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 72
    move-result-object v0

    .line 73
    if-ne v2, v0, :cond_3

    .line 75
    :cond_2
    new-instance v2, Landroidx/compose/material3/l10;

    .line 77
    invoke-direct {v2, v1}, Landroidx/compose/material3/l10;-><init>(Landroidx/compose/material3/t00;)V

    .line 80
    invoke-interface {p1, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 83
    :cond_3
    move-object v0, v2

    .line 84
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 86
    new-instance v1, Landroidx/compose/material3/k10$d$a;

    .line 88
    iget-object v2, p0, Landroidx/compose/material3/k10$d;->c:Ljava/lang/String;

    .line 90
    invoke-direct {v1, v2}, Landroidx/compose/material3/k10$d$a;-><init>(Ljava/lang/String;)V

    .line 93
    const/16 v2, 0x36

    .line 95
    const v3, 0x1f0f8424

    .line 98
    invoke-static {v3, v12, v1, p1, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 101
    move-result-object v1

    .line 102
    const/4 v7, 0x0

    .line 103
    const/4 v8, 0x0

    .line 104
    move-object v9, v1

    .line 105
    const/4 v1, 0x0

    .line 106
    const/4 v2, 0x0

    .line 107
    const/4 v3, 0x0

    .line 108
    const/4 v5, 0x0

    .line 109
    const/4 v6, 0x0

    .line 110
    const/high16 v11, 0x30000000

    .line 112
    const/16 v12, 0x1ee

    .line 114
    move-object v10, p1

    .line 115
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/b4;->p(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/s3;Landroidx/compose/material3/u3;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 118
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_4

    .line 124
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 127
    :cond_4
    return-void

    .line 128
    :cond_5
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 131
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/k10$d;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
