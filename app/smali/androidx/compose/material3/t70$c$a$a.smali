.class final Landroidx/compose/material3/t70$c$a$a;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70$c$a;->d(Landroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n*L\n1617#1:2145\n1625#1:2146,6\n*E\n"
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
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n*L\n1617#1:2145\n1625#1:2146,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/collection/m0;

.field final synthetic b:Landroidx/compose/material3/k;

.field final synthetic c:Z


# direct methods
.method constructor <init>(Landroidx/collection/m0;Landroidx/compose/material3/k;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$c$a$a;->a:Landroidx/collection/m0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$c$a$a;->b:Landroidx/compose/material3/k;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/t70$c$a$a;->c:Z

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method

.method public static synthetic d(ILandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/t70$c$a$a;->h(ILandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(ILandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    int-to-float p0, p0

    .line 2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    add-float/2addr p0, v0

    .line 5
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->n2(Landroidx/compose/ui/semantics/k0;F)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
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
    move v0, p2

    .line 2
    and-int/lit8 v1, v0, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x1

    .line 7
    if-eq v1, v2, :cond_0

    .line 9
    move v1, v7

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v6

    .line 12
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 14
    invoke-interface {p1, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_9

    .line 20
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 26
    const-string v1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1616)"

    .line 28
    const v2, -0x239494e7

    .line 31
    const/4 v4, -0x1

    .line 32
    invoke-static {v2, p2, v4, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 35
    :cond_1
    const v0, 0x6f3d0d90

    .line 38
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 41
    iget-object v8, p0, Landroidx/compose/material3/t70$c$a$a;->a:Landroidx/collection/m0;

    .line 43
    iget v9, v8, Landroidx/collection/m0;->b:I

    .line 45
    iget-object v1, p0, Landroidx/compose/material3/t70$c$a$a;->b:Landroidx/compose/material3/k;

    .line 47
    iget-boolean v0, p0, Landroidx/compose/material3/t70$c$a$a;->c:Z

    .line 49
    move v10, v6

    .line 50
    :goto_1
    if-ge v10, v9, :cond_6

    .line 52
    invoke-virtual {v1}, Landroidx/compose/material3/k;->h()Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_3

    .line 58
    invoke-virtual {v1}, Landroidx/compose/material3/k;->e()I

    .line 61
    move-result v2

    .line 62
    sget-object v4, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 64
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Landroidx/compose/material3/h80;->b()I

    .line 70
    move-result v4

    .line 71
    if-ne v2, v4, :cond_2

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    invoke-virtual {v8, v10}, Landroidx/collection/m0;->w(I)I

    .line 77
    move-result v2

    .line 78
    rem-int/lit8 v2, v2, 0xc

    .line 80
    goto :goto_3

    .line 81
    :cond_3
    :goto_2
    invoke-virtual {v8, v10}, Landroidx/collection/m0;->w(I)I

    .line 84
    move-result v2

    .line 85
    :goto_3
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 87
    invoke-interface {p1, v10}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 90
    move-result v5

    .line 91
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v11

    .line 95
    if-nez v5, :cond_4

    .line 97
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 99
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 102
    move-result-object v5

    .line 103
    if-ne v11, v5, :cond_5

    .line 105
    :cond_4
    new-instance v11, Landroidx/compose/material3/v70;

    .line 107
    invoke-direct {v11, v10}, Landroidx/compose/material3/v70;-><init>(I)V

    .line 110
    invoke-interface {p1, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 113
    :cond_5
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 115
    const/4 v5, 0x0

    .line 116
    invoke-static {v4, v6, v11, v7, v5}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 119
    move-result-object v4

    .line 120
    const/4 v5, 0x0

    .line 121
    move v3, v0

    .line 122
    move-object v0, v4

    .line 123
    move-object v4, p1

    .line 124
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/t70;->e1(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;IZLandroidx/compose/runtime/h0;I)V

    .line 127
    move v0, v3

    .line 128
    add-int/lit8 v10, v10, 0x1

    .line 130
    goto :goto_1

    .line 131
    :cond_6
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 134
    iget-object v0, p0, Landroidx/compose/material3/t70$c$a$a;->b:Landroidx/compose/material3/k;

    .line 136
    invoke-virtual {v0}, Landroidx/compose/material3/k;->e()I

    .line 139
    move-result v0

    .line 140
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 142
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 148
    move-result v1

    .line 149
    if-ne v0, v1, :cond_7

    .line 151
    iget-object v0, p0, Landroidx/compose/material3/t70$c$a$a;->b:Landroidx/compose/material3/k;

    .line 153
    invoke-virtual {v0}, Landroidx/compose/material3/k;->h()Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_7

    .line 159
    const v0, 0x786fb1ec

    .line 162
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 165
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 167
    sget-object v1, Landroidx/compose/material3/ej;->InnerCircle:Landroidx/compose/material3/ej;

    .line 169
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 172
    move-result-object v0

    .line 173
    sget-object v1, Lc0/b3;->a:Lc0/b3;

    .line 175
    invoke-virtual {v1}, Lc0/b3;->b()F

    .line 178
    move-result v1

    .line 179
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 182
    move-result-object v0

    .line 183
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 186
    move-result-object v1

    .line 187
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 189
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 195
    move-result-wide v4

    .line 196
    invoke-static {v0, v4, v5, v1}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 199
    move-result-object v0

    .line 200
    invoke-static {}, Landroidx/compose/material3/t70;->v1()F

    .line 203
    move-result v1

    .line 204
    new-instance v2, Landroidx/compose/material3/t70$c$a$a$a;

    .line 206
    iget-object v4, p0, Landroidx/compose/material3/t70$c$a$a;->b:Landroidx/compose/material3/k;

    .line 208
    iget-boolean v5, p0, Landroidx/compose/material3/t70$c$a$a;->c:Z

    .line 210
    invoke-direct {v2, v4, v5}, Landroidx/compose/material3/t70$c$a$a$a;-><init>(Landroidx/compose/material3/k;Z)V

    .line 213
    const/16 v4, 0x36

    .line 215
    const v5, -0x5299225a

    .line 218
    invoke-static {v5, v7, v2, p1, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 221
    move-result-object v2

    .line 222
    const/16 v4, 0x1b0

    .line 224
    const/4 v5, 0x0

    .line 225
    move-object v3, p1

    .line 226
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/t70;->d1(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 229
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 232
    goto :goto_4

    .line 233
    :cond_7
    const v0, 0x787dba69

    .line 236
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 239
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 242
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_8

    .line 248
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 251
    :cond_8
    return-void

    .line 252
    :cond_9
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 255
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$c$a$a;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
