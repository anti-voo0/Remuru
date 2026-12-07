.class final Landroidx/compose/material3/t70$b;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70;->O(Landroidx/compose/material3/i80;Landroidx/compose/material3/v50;Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2144:1\n99#2:2145\n95#2,10:2146\n106#2:2186\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2185\n347#4,9:2162\n356#4,3:2182\n4206#5,6:2174\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n*L\n1180#1:2145\n1180#1:2146,10\n1180#1:2186\n1180#1:2156,6\n1180#1:2171,3\n1180#1:2180,2\n1180#1:2185\n1180#1:2162,9\n1180#1:2182,3\n1180#1:2174,6\n*E\n"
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
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2144:1\n99#2:2145\n95#2,10:2146\n106#2:2186\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2185\n347#4,9:2162\n356#4,3:2182\n4206#5,6:2174\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n*L\n1180#1:2145\n1180#1:2146,10\n1180#1:2186\n1180#1:2156,6\n1180#1:2171,3\n1180#1:2180,2\n1180#1:2185\n1180#1:2162,9\n1180#1:2182,3\n1180#1:2174,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/i80;

.field final synthetic b:Landroidx/compose/material3/v50;


# direct methods
.method constructor <init>(Landroidx/compose/material3/i80;Landroidx/compose/material3/v50;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$b;->a:Landroidx/compose/material3/i80;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$b;->b:Landroidx/compose/material3/v50;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
    if-eqz v0, :cond_7

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.ClockDisplayNumbers.<anonymous> (TimePicker.kt:1179)"

    .line 26
    const v1, -0x1c7c60b5

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object v6, p0, Landroidx/compose/material3/t70$b;->a:Landroidx/compose/material3/i80;

    .line 35
    iget-object v8, p0, Landroidx/compose/material3/t70$b;->b:Landroidx/compose/material3/v50;

    .line 37
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 39
    sget-object v0, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 41
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 44
    move-result-object v0

    .line 45
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 47
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 50
    move-result-object v1

    .line 51
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 58
    move-result v1

    .line 59
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 62
    move-result-object v2

    .line 63
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 66
    move-result-object v3

    .line 67
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 69
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 72
    move-result-object v5

    .line 73
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 76
    move-result-object v7

    .line 77
    if-eqz v7, :cond_6

    .line 79
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 82
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_2

    .line 88
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 95
    :goto_1
    invoke-static {v4, p1, v0, p1, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 98
    move-result-object v0

    .line 99
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_3

    .line 105
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 108
    move-result-object v2

    .line 109
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    move-result-object v5

    .line 113
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_4

    .line 119
    :cond_3
    invoke-static {v1, p1, v1, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 122
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 125
    move-result-object v0

    .line 126
    invoke-static {p1, v3, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 129
    sget-object v0, Lc0/b3;->a:Lc0/b3;

    .line 131
    invoke-virtual {v0}, Lc0/b3;->N()F

    .line 134
    move-result v1

    .line 135
    invoke-virtual {v0}, Lc0/b3;->L()F

    .line 138
    move-result v2

    .line 139
    invoke-static {p2, v1, v2}, Landroidx/compose/foundation/layout/u9;->y(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 142
    move-result-object v4

    .line 143
    invoke-static {v6}, Landroidx/compose/material3/t70;->L1(Landroidx/compose/material3/i80;)I

    .line 146
    move-result v5

    .line 147
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 149
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 155
    move-result v7

    .line 156
    const/16 v10, 0xc06

    .line 158
    move-object v9, p1

    .line 159
    invoke-static/range {v4 .. v10}, Landroidx/compose/material3/t70;->p1(Landroidx/compose/ui/g0;ILandroidx/compose/material3/i80;ILandroidx/compose/material3/v50;Landroidx/compose/runtime/h0;I)V

    .line 162
    invoke-static {}, Landroidx/compose/material3/t70;->s1()F

    .line 165
    move-result p1

    .line 166
    invoke-virtual {v0}, Lc0/b3;->I()F

    .line 169
    move-result v1

    .line 170
    invoke-static {p2, p1, v1}, Landroidx/compose/foundation/layout/u9;->y(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 173
    move-result-object p1

    .line 174
    const/4 v1, 0x6

    .line 175
    invoke-static {p1, v9, v1}, Landroidx/compose/material3/t70;->h1(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 178
    invoke-virtual {v0}, Lc0/b3;->N()F

    .line 181
    move-result p1

    .line 182
    invoke-virtual {v0}, Lc0/b3;->L()F

    .line 185
    move-result v0

    .line 186
    invoke-static {p2, p1, v0}, Landroidx/compose/foundation/layout/u9;->y(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 189
    move-result-object v4

    .line 190
    invoke-interface {v6}, Landroidx/compose/material3/i80;->c()I

    .line 193
    move-result v5

    .line 194
    invoke-static {}, Landroidx/compose/material3/h80;->b()I

    .line 197
    move-result v7

    .line 198
    const/16 v10, 0xc06

    .line 200
    invoke-static/range {v4 .. v10}, Landroidx/compose/material3/t70;->p1(Landroidx/compose/ui/g0;ILandroidx/compose/material3/i80;ILandroidx/compose/material3/v50;Landroidx/compose/runtime/h0;I)V

    .line 203
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->y()V

    .line 206
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_5

    .line 212
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 215
    :cond_5
    return-void

    .line 216
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 219
    const/4 p1, 0x0

    .line 220
    throw p1

    .line 221
    :cond_7
    move-object v9, p1

    .line 222
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 225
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
