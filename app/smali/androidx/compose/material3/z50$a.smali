.class final Landroidx/compose/material3/z50$a;
.super Ljava/lang/Object;
.source "TimePickerDialog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/z50;->c(Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V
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
    value = "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults$DisplayModeToggle$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,336:1\n249#2:337\n246#2:338\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults$DisplayModeToggle$1\n*L\n279#1:337\n281#1:338\n*E\n"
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
        "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults$DisplayModeToggle$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,336:1\n249#2:337\n246#2:338\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults$DisplayModeToggle$1\n*L\n279#1:337\n281#1:338\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/z50$a;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 11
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
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_5

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material3.TimePickerDialogDefaults.DisplayModeToggle.<anonymous> (TimePickerDialog.kt:266)"

    .line 27
    const v3, -0x299b08b1

    .line 30
    invoke-static {v3, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget p2, p0, Landroidx/compose/material3/z50$a;->a:I

    .line 35
    sget-object v0, Landroidx/compose/material3/f60;->b:Landroidx/compose/material3/f60$a;

    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/material3/f60;->b()I

    .line 43
    move-result v1

    .line 44
    if-ne p2, v1, :cond_2

    .line 46
    sget-object p2, Landroidx/compose/material3/internal/p2$c;->a:Landroidx/compose/material3/internal/p2$c;

    .line 48
    invoke-virtual {p2}, Landroidx/compose/material3/internal/p2$c;->a()Landroidx/compose/ui/graphics/vector/d;

    .line 51
    move-result-object p2

    .line 52
    :goto_1
    move-object v3, p2

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    sget-object p2, Landroidx/compose/material3/internal/p2$c;->a:Landroidx/compose/material3/internal/p2$c;

    .line 56
    invoke-virtual {p2}, Landroidx/compose/material3/internal/p2$c;->b()Landroidx/compose/ui/graphics/vector/d;

    .line 59
    move-result-object p2

    .line 60
    goto :goto_1

    .line 61
    :goto_2
    iget p2, p0, Landroidx/compose/material3/z50$a;->a:I

    .line 63
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/material3/f60;->b()I

    .line 69
    move-result v0

    .line 70
    if-ne p2, v0, :cond_3

    .line 72
    sget p2, Landroidx/compose/material3/qs$b;->j0:I

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    sget p2, Landroidx/compose/material3/qs$b;->i0:I

    .line 77
    :goto_3
    invoke-static {p2, p1, v2}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 80
    move-result-object v4

    .line 81
    const/4 v9, 0x0

    .line 82
    const/16 v10, 0xc

    .line 84
    const/4 v5, 0x0

    .line 85
    const-wide/16 v6, 0x0

    .line 87
    move-object v8, p1

    .line 88
    invoke-static/range {v3 .. v10}, Landroidx/compose/material3/ni;->p(Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 91
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_4

    .line 97
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 100
    :cond_4
    return-void

    .line 101
    :cond_5
    move-object v8, p1

    .line 102
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 105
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/z50$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
