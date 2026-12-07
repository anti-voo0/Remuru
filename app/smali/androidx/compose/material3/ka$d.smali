.class final Landroidx/compose/material3/ka$d;
.super Ljava/lang/Object;
.source "DateRangeInput.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ka;->d(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,129:1\n1282#2,6:130\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$6\n*L\n110#1:130,6\n*E\n"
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
        "SMAP\nDateRangeInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,129:1\n1282#2,6:130\n*S KotlinDebug\n*F\n+ 1 DateRangeInput.kt\nandroidx/compose/material3/DateRangeInputKt$DateRangeInputContent$2$6\n*L\n110#1:130,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ka$d;->a:Ljava/lang/String;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static d(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 26
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v2, v3, :cond_0

    .line 10
    const/4 v2, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 15
    invoke-interface {v0, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_4

    .line 21
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 27
    const-string v2, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:109)"

    .line 29
    const v3, 0x7498fd34

    .line 32
    const/4 v4, -0x1

    .line 33
    invoke-static {v3, v1, v4, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 36
    :cond_1
    move-object/from16 v1, p0

    .line 38
    iget-object v2, v1, Landroidx/compose/material3/ka$d;->a:Ljava/lang/String;

    .line 40
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 42
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 48
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 51
    move-result-object v5

    .line 52
    if-ne v4, v5, :cond_2

    .line 54
    new-instance v4, Landroidx/compose/material3/na;

    .line 56
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 59
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 62
    :cond_2
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 64
    invoke-static {v3, v4}, Landroidx/compose/ui/semantics/y;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 67
    move-result-object v3

    .line 68
    const/16 v21, 0x0

    .line 70
    const/16 v23, 0x0

    .line 72
    move-object v0, v2

    .line 73
    move-object v1, v3

    .line 74
    const-wide/16 v2, 0x0

    .line 76
    const/4 v4, 0x0

    .line 77
    const-wide/16 v5, 0x0

    .line 79
    const/4 v7, 0x0

    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v9, 0x0

    .line 82
    const-wide/16 v10, 0x0

    .line 84
    const/4 v12, 0x0

    .line 85
    const/4 v13, 0x0

    .line 86
    const-wide/16 v14, 0x0

    .line 88
    const/16 v16, 0x0

    .line 90
    const/16 v17, 0x0

    .line 92
    const/16 v18, 0x0

    .line 94
    const/16 v19, 0x0

    .line 96
    const/16 v20, 0x0

    .line 98
    const/16 v24, 0x0

    .line 100
    const v25, 0x3fffc

    .line 103
    move-object/from16 v22, p1

    .line 105
    invoke-static/range {v0 .. v25}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 108
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_3

    .line 114
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 117
    :cond_3
    return-void

    .line 118
    :cond_4
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 121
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ka$d;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
