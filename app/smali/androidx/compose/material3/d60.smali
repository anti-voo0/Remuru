.class public final Landroidx/compose/material3/d60;
.super Ljava/lang/Object;
.source "TimePickerDialog.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,336:1\n1282#2,6:337\n79#3:343\n77#3,8:344\n86#3,3:361\n89#3,2:370\n93#3:375\n347#4,9:352\n356#4,3:372\n4206#5,6:364\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt\n*L\n139#1:337,6\n235#1:343\n235#1:344,8\n235#1:361,3\n235#1:370,2\n235#1:375\n235#1:352,9\n235#1:372,3\n235#1:364,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u001a\u00b7\u0001\u0010\u0014\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0015\u0008\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0015\u0008\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0012H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u009f\u0001\u0010\u0016\u001a\u00020\u00012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0015\u0008\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0015\u0008\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0012H\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001aS\u0010\u0019\u001a\u00020\u00012\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00032\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0012H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Landroidx/compose/runtime/q;",
        "confirmButton",
        "title",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/window/l;",
        "properties",
        "modeToggleButton",
        "dismissButton",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "f",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "g",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "actions",
        "d",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,336:1\n1282#2,6:337\n79#3:343\n77#3,8:344\n86#3,3:361\n89#3,2:370\n93#3:375\n347#4,9:352\n356#4,3:372\n4206#5,6:364\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt\n*L\n139#1:337,6\n235#1:343\n235#1:344,8\n235#1:361,3\n235#1:370,2\n235#1:375\n235#1:352,9\n235#1:372,3\n235#1:364,6\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/d60;->h(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p14}, Landroidx/compose/material3/d60;->i(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/d60;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final d(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
    .locals 8
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x1d69e4e2

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 58
    const/4 v3, 0x1

    .line 59
    const/16 v4, 0x92

    .line 61
    const/4 v5, 0x0

    .line 62
    if-eq v2, v4, :cond_6

    .line 64
    move v2, v3

    .line 65
    goto :goto_4

    .line 66
    :cond_6
    move v2, v5

    .line 67
    :goto_4
    and-int/lit8 v4, v1, 0x1

    .line 69
    invoke-interface {p3, v2, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_d

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_7

    .line 81
    const/4 v2, -0x1

    .line 82
    const-string v4, "androidx.compose.material3.TimePickerCustomLayout (TimePickerDialog.kt:130)"

    .line 84
    invoke-static {v0, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 87
    :cond_7
    new-instance v0, Landroidx/compose/material3/d60$a;

    .line 89
    invoke-direct {v0, p2, p0, p1}, Landroidx/compose/material3/d60$a;-><init>(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 92
    const/16 v1, 0x36

    .line 94
    const v2, 0x1be9c75f

    .line 97
    invoke-static {v2, v3, v0, p3, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 100
    move-result-object v0

    .line 101
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 104
    move-result-object v1

    .line 105
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 107
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 110
    move-result-object v2

    .line 111
    if-ne v1, v2, :cond_8

    .line 113
    sget-object v1, Landroidx/compose/material3/d60$b;->a:Landroidx/compose/material3/d60$b;

    .line 115
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 118
    :cond_8
    check-cast v1, Landroidx/compose/ui/layout/f1;

    .line 120
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 122
    invoke-static {p3, v5}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 125
    move-result v3

    .line 126
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 129
    move-result-object v4

    .line 130
    invoke-static {p3, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 133
    move-result-object v2

    .line 134
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 136
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 139
    move-result-object v6

    .line 140
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 143
    move-result-object v7

    .line 144
    if-eqz v7, :cond_c

    .line 146
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 149
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 152
    move-result v7

    .line 153
    if-eqz v7, :cond_9

    .line 155
    invoke-interface {p3, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 158
    goto :goto_5

    .line 159
    :cond_9
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 162
    :goto_5
    invoke-static {v5, p3, v1, p3, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 165
    move-result-object v1

    .line 166
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 169
    move-result v4

    .line 170
    if-nez v4, :cond_a

    .line 172
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 175
    move-result-object v4

    .line 176
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    move-result-object v6

    .line 180
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    move-result v4

    .line 184
    if-nez v4, :cond_b

    .line 186
    :cond_a
    invoke-static {v3, p3, v3, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 189
    :cond_b
    const/4 v1, 0x6

    .line 190
    invoke-static {v5, p3, v2, v1}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 193
    move-result-object v1

    .line 194
    check-cast v0, Landroidx/compose/runtime/internal/z;

    .line 196
    invoke-virtual {v0, p3, v1}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->y()V

    .line 202
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 205
    move-result v0

    .line 206
    if-eqz v0, :cond_e

    .line 208
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 211
    goto :goto_6

    .line 212
    :cond_c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 215
    const/4 p0, 0x0

    .line 216
    throw p0

    .line 217
    :cond_d
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 220
    :cond_e
    :goto_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 223
    move-result-object p3

    .line 224
    if-eqz p3, :cond_f

    .line 226
    new-instance v0, Landroidx/compose/material3/a60;

    .line 228
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/compose/material3/a60;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;I)V

    .line 231
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 233
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 236
    :cond_f
    return-void
.end method

.method private static final e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/material3/d60;->d(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final f(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 25
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/window/l;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/window/l;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "J",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v12, p12

    .line 3
    move/from16 v13, p13

    .line 5
    const v0, 0x38b2ed97

    .line 8
    move-object/from16 v1, p11

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v13, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v12, 0x6

    .line 20
    move v3, v2

    .line 21
    move-object/from16 v2, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v2, v12, 0x6

    .line 26
    if-nez v2, :cond_2

    .line 28
    move-object/from16 v2, p0

    .line 30
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    const/4 v3, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x2

    .line 39
    :goto_0
    or-int/2addr v3, v12

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v2, p0

    .line 43
    move v3, v12

    .line 44
    :goto_1
    and-int/lit8 v4, v13, 0x2

    .line 46
    if-eqz v4, :cond_3

    .line 48
    or-int/lit8 v3, v3, 0x30

    .line 50
    move-object/from16 v15, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    and-int/lit8 v4, v12, 0x30

    .line 55
    move-object/from16 v15, p1

    .line 57
    if-nez v4, :cond_5

    .line 59
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_4

    .line 65
    const/16 v4, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    const/16 v4, 0x10

    .line 70
    :goto_2
    or-int/2addr v3, v4

    .line 71
    :cond_5
    :goto_3
    and-int/lit8 v4, v13, 0x4

    .line 73
    if-eqz v4, :cond_7

    .line 75
    or-int/lit16 v3, v3, 0x180

    .line 77
    :cond_6
    move-object/from16 v4, p2

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v4, v12, 0x180

    .line 82
    if-nez v4, :cond_6

    .line 84
    move-object/from16 v4, p2

    .line 86
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_8

    .line 92
    const/16 v5, 0x100

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v5, 0x80

    .line 97
    :goto_4
    or-int/2addr v3, v5

    .line 98
    :goto_5
    and-int/lit8 v5, v13, 0x8

    .line 100
    if-eqz v5, :cond_a

    .line 102
    or-int/lit16 v3, v3, 0xc00

    .line 104
    :cond_9
    move-object/from16 v6, p3

    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v6, v12, 0xc00

    .line 109
    if-nez v6, :cond_9

    .line 111
    move-object/from16 v6, p3

    .line 113
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 116
    move-result v7

    .line 117
    if-eqz v7, :cond_b

    .line 119
    const/16 v7, 0x800

    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v7, 0x400

    .line 124
    :goto_6
    or-int/2addr v3, v7

    .line 125
    :goto_7
    and-int/lit8 v7, v13, 0x10

    .line 127
    if-eqz v7, :cond_d

    .line 129
    or-int/lit16 v3, v3, 0x6000

    .line 131
    :cond_c
    move-object/from16 v8, p4

    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/lit16 v8, v12, 0x6000

    .line 136
    if-nez v8, :cond_c

    .line 138
    move-object/from16 v8, p4

    .line 140
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 143
    move-result v9

    .line 144
    if-eqz v9, :cond_e

    .line 146
    const/16 v9, 0x4000

    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/16 v9, 0x2000

    .line 151
    :goto_8
    or-int/2addr v3, v9

    .line 152
    :goto_9
    and-int/lit8 v9, v13, 0x20

    .line 154
    const/high16 v10, 0x30000

    .line 156
    if-eqz v9, :cond_10

    .line 158
    or-int/2addr v3, v10

    .line 159
    :cond_f
    move-object/from16 v10, p5

    .line 161
    goto :goto_b

    .line 162
    :cond_10
    and-int/2addr v10, v12

    .line 163
    if-nez v10, :cond_f

    .line 165
    move-object/from16 v10, p5

    .line 167
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 170
    move-result v11

    .line 171
    if-eqz v11, :cond_11

    .line 173
    const/high16 v11, 0x20000

    .line 175
    goto :goto_a

    .line 176
    :cond_11
    const/high16 v11, 0x10000

    .line 178
    :goto_a
    or-int/2addr v3, v11

    .line 179
    :goto_b
    and-int/lit8 v11, v13, 0x40

    .line 181
    const/high16 v14, 0x180000

    .line 183
    if-eqz v11, :cond_13

    .line 185
    or-int/2addr v3, v14

    .line 186
    :cond_12
    move-object/from16 v14, p6

    .line 188
    goto :goto_d

    .line 189
    :cond_13
    and-int/2addr v14, v12

    .line 190
    if-nez v14, :cond_12

    .line 192
    move-object/from16 v14, p6

    .line 194
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 197
    move-result v16

    .line 198
    if-eqz v16, :cond_14

    .line 200
    const/high16 v16, 0x100000

    .line 202
    goto :goto_c

    .line 203
    :cond_14
    const/high16 v16, 0x80000

    .line 205
    :goto_c
    or-int v3, v3, v16

    .line 207
    :goto_d
    const/high16 v16, 0xc00000

    .line 209
    and-int v16, v12, v16

    .line 211
    if-nez v16, :cond_17

    .line 213
    and-int/lit16 v0, v13, 0x80

    .line 215
    if-nez v0, :cond_15

    .line 217
    move-object/from16 v0, p7

    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 222
    move-result v17

    .line 223
    if-eqz v17, :cond_16

    .line 225
    const/high16 v17, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_15
    move-object/from16 v0, p7

    .line 230
    :cond_16
    const/high16 v17, 0x400000

    .line 232
    :goto_e
    or-int v3, v3, v17

    .line 234
    goto :goto_f

    .line 235
    :cond_17
    move-object/from16 v0, p7

    .line 237
    :goto_f
    const/high16 v17, 0x6000000

    .line 239
    and-int v17, v12, v17

    .line 241
    if-nez v17, :cond_19

    .line 243
    and-int/lit16 v0, v13, 0x100

    .line 245
    move/from16 p11, v3

    .line 247
    move-wide/from16 v2, p8

    .line 249
    if-nez v0, :cond_18

    .line 251
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 254
    move-result v0

    .line 255
    if-eqz v0, :cond_18

    .line 257
    const/high16 v0, 0x4000000

    .line 259
    goto :goto_10

    .line 260
    :cond_18
    const/high16 v0, 0x2000000

    .line 262
    :goto_10
    or-int v0, p11, v0

    .line 264
    goto :goto_11

    .line 265
    :cond_19
    move/from16 p11, v3

    .line 267
    move-wide/from16 v2, p8

    .line 269
    move/from16 v0, p11

    .line 271
    :goto_11
    move/from16 p11, v0

    .line 273
    and-int/lit16 v0, v13, 0x200

    .line 275
    const/high16 v17, 0x30000000

    .line 277
    if-eqz v0, :cond_1a

    .line 279
    or-int v0, p11, v17

    .line 281
    move/from16 v17, v0

    .line 283
    move-object/from16 v0, p10

    .line 285
    goto :goto_13

    .line 286
    :cond_1a
    and-int v0, v12, v17

    .line 288
    if-nez v0, :cond_1c

    .line 290
    move-object/from16 v0, p10

    .line 292
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 295
    move-result v17

    .line 296
    if-eqz v17, :cond_1b

    .line 298
    const/high16 v17, 0x20000000

    .line 300
    goto :goto_12

    .line 301
    :cond_1b
    const/high16 v17, 0x10000000

    .line 303
    :goto_12
    or-int v17, p11, v17

    .line 305
    goto :goto_13

    .line 306
    :cond_1c
    move-object/from16 v0, p10

    .line 308
    move/from16 v17, p11

    .line 310
    :goto_13
    const v18, 0x12492493

    .line 313
    and-int v0, v17, v18

    .line 315
    const v2, 0x12492492

    .line 318
    const/4 v3, 0x1

    .line 319
    if-eq v0, v2, :cond_1d

    .line 321
    move v0, v3

    .line 322
    goto :goto_14

    .line 323
    :cond_1d
    const/4 v0, 0x0

    .line 324
    :goto_14
    and-int/lit8 v2, v17, 0x1

    .line 326
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_2a

    .line 332
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 335
    and-int/lit8 v0, v12, 0x1

    .line 337
    const v2, -0xe000001

    .line 340
    const v18, -0x1c00001

    .line 343
    if-eqz v0, :cond_21

    .line 345
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 348
    move-result v0

    .line 349
    if-eqz v0, :cond_1e

    .line 351
    goto :goto_15

    .line 352
    :cond_1e
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 355
    and-int/lit16 v0, v13, 0x80

    .line 357
    if-eqz v0, :cond_1f

    .line 359
    and-int v17, v17, v18

    .line 361
    :cond_1f
    and-int/lit16 v0, v13, 0x100

    .line 363
    if-eqz v0, :cond_20

    .line 365
    and-int v17, v17, v2

    .line 367
    :cond_20
    move-object/from16 v20, p7

    .line 369
    move-wide/from16 v21, p8

    .line 371
    move-object/from16 v18, v10

    .line 373
    move-object/from16 v19, v14

    .line 375
    move/from16 v0, v17

    .line 377
    move-object/from16 v17, v6

    .line 379
    goto :goto_19

    .line 380
    :cond_21
    :goto_15
    if-eqz v5, :cond_22

    .line 382
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 384
    move-object v6, v0

    .line 385
    :cond_22
    if-eqz v7, :cond_23

    .line 387
    new-instance v19, Landroidx/compose/ui/window/l;

    .line 389
    const/16 v21, 0x0

    .line 391
    const/16 v22, 0x0

    .line 393
    const/16 v20, 0x0

    .line 395
    const/16 v23, 0x3

    .line 397
    const/16 v24, 0x0

    .line 399
    invoke-direct/range {v19 .. v24}, Landroidx/compose/ui/window/l;-><init>(ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 402
    goto :goto_16

    .line 403
    :cond_23
    move-object/from16 v19, v8

    .line 405
    :goto_16
    const/4 v0, 0x0

    .line 406
    if-eqz v9, :cond_24

    .line 408
    move-object v10, v0

    .line 409
    :cond_24
    if-eqz v11, :cond_25

    .line 411
    move-object v14, v0

    .line 412
    :cond_25
    and-int/lit16 v0, v13, 0x80

    .line 414
    const/4 v5, 0x6

    .line 415
    if-eqz v0, :cond_26

    .line 417
    sget-object v0, Landroidx/compose/material3/z50;->a:Landroidx/compose/material3/z50;

    .line 419
    invoke-virtual {v0, v1, v5}, Landroidx/compose/material3/z50;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 422
    move-result-object v0

    .line 423
    and-int v17, v17, v18

    .line 425
    goto :goto_17

    .line 426
    :cond_26
    move-object/from16 v0, p7

    .line 428
    :goto_17
    and-int/lit16 v7, v13, 0x100

    .line 430
    if-eqz v7, :cond_27

    .line 432
    sget-object v7, Landroidx/compose/material3/z50;->a:Landroidx/compose/material3/z50;

    .line 434
    invoke-virtual {v7, v1, v5}, Landroidx/compose/material3/z50;->g(Landroidx/compose/runtime/h0;I)J

    .line 437
    move-result-wide v7

    .line 438
    and-int v17, v17, v2

    .line 440
    move-object/from16 v20, v0

    .line 442
    move-wide/from16 v21, v7

    .line 444
    :goto_18
    move-object/from16 v18, v10

    .line 446
    move/from16 v0, v17

    .line 448
    move-object/from16 v8, v19

    .line 450
    move-object/from16 v17, v6

    .line 452
    move-object/from16 v19, v14

    .line 454
    goto :goto_19

    .line 455
    :cond_27
    move-wide/from16 v21, p8

    .line 457
    move-object/from16 v20, v0

    .line 459
    goto :goto_18

    .line 460
    :goto_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 463
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 466
    move-result v2

    .line 467
    if-eqz v2, :cond_28

    .line 469
    const/4 v2, -0x1

    .line 470
    const-string v5, "androidx.compose.material3.TimePickerDialog (TimePickerDialog.kt:79)"

    .line 472
    const v6, 0x38b2ed97

    .line 475
    invoke-static {v6, v0, v2, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 478
    :cond_28
    new-instance v14, Landroidx/compose/material3/d60$c;

    .line 480
    move-object/from16 v23, p10

    .line 482
    move-object/from16 v16, v4

    .line 484
    invoke-direct/range {v14 .. v23}, Landroidx/compose/material3/d60$c;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;)V

    .line 487
    const/16 v2, 0x36

    .line 489
    const v4, 0x11a9a92e

    .line 492
    invoke-static {v4, v3, v14, v1, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 495
    move-result-object v2

    .line 496
    and-int/lit8 v3, v0, 0xe

    .line 498
    or-int/lit16 v3, v3, 0x180

    .line 500
    shr-int/lit8 v0, v0, 0x9

    .line 502
    and-int/lit8 v0, v0, 0x70

    .line 504
    or-int/2addr v0, v3

    .line 505
    const/4 v3, 0x0

    .line 506
    move-object/from16 p3, p0

    .line 508
    move/from16 p7, v0

    .line 510
    move-object/from16 p6, v1

    .line 512
    move-object/from16 p5, v2

    .line 514
    move/from16 p8, v3

    .line 516
    move-object/from16 p4, v8

    .line 518
    invoke-static/range {p3 .. p8}, Landroidx/compose/ui/window/b;->a(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 521
    move-object/from16 v0, p6

    .line 523
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 526
    move-result v1

    .line 527
    if-eqz v1, :cond_29

    .line 529
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 532
    :cond_29
    move-object v5, v8

    .line 533
    move-object/from16 v4, v17

    .line 535
    move-object/from16 v6, v18

    .line 537
    move-object/from16 v7, v19

    .line 539
    move-object/from16 v8, v20

    .line 541
    move-wide/from16 v9, v21

    .line 543
    goto :goto_1a

    .line 544
    :cond_2a
    move-object v0, v1

    .line 545
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 548
    move-object v4, v6

    .line 549
    move-object v5, v8

    .line 550
    move-object v6, v10

    .line 551
    move-object v7, v14

    .line 552
    move-object/from16 v8, p7

    .line 554
    move-wide/from16 v9, p8

    .line 556
    :goto_1a
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 559
    move-result-object v14

    .line 560
    if-eqz v14, :cond_2b

    .line 562
    new-instance v0, Landroidx/compose/material3/c60;

    .line 564
    move-object/from16 v1, p0

    .line 566
    move-object/from16 v2, p1

    .line 568
    move-object/from16 v3, p2

    .line 570
    move-object/from16 v11, p10

    .line 572
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/c60;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;II)V

    .line 575
    check-cast v14, Landroidx/compose/runtime/m6;

    .line 577
    invoke-virtual {v14, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 580
    :cond_2b
    return-void
.end method

.method public static final g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "J",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v10, p10

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, -0x17f41aec

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v11, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v10, 0x6

    .line 20
    move v3, v2

    .line 21
    move-object/from16 v2, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v2, v10, 0x6

    .line 26
    if-nez v2, :cond_2

    .line 28
    move-object/from16 v2, p0

    .line 30
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    const/4 v3, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x2

    .line 39
    :goto_0
    or-int/2addr v3, v10

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v2, p0

    .line 43
    move v3, v10

    .line 44
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 46
    if-eqz v4, :cond_4

    .line 48
    or-int/lit8 v3, v3, 0x30

    .line 50
    :cond_3
    move-object/from16 v4, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v4, v10, 0x30

    .line 55
    if-nez v4, :cond_3

    .line 57
    move-object/from16 v4, p1

    .line 59
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_5

    .line 65
    const/16 v5, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v5, 0x10

    .line 70
    :goto_2
    or-int/2addr v3, v5

    .line 71
    :goto_3
    and-int/lit8 v5, v11, 0x4

    .line 73
    if-eqz v5, :cond_7

    .line 75
    or-int/lit16 v3, v3, 0x180

    .line 77
    :cond_6
    move-object/from16 v6, p2

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v6, v10, 0x180

    .line 82
    if-nez v6, :cond_6

    .line 84
    move-object/from16 v6, p2

    .line 86
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_8

    .line 92
    const/16 v7, 0x100

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v7, 0x80

    .line 97
    :goto_4
    or-int/2addr v3, v7

    .line 98
    :goto_5
    and-int/lit8 v7, v11, 0x8

    .line 100
    if-eqz v7, :cond_a

    .line 102
    or-int/lit16 v3, v3, 0xc00

    .line 104
    :cond_9
    move-object/from16 v8, p3

    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v8, v10, 0xc00

    .line 109
    if-nez v8, :cond_9

    .line 111
    move-object/from16 v8, p3

    .line 113
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_b

    .line 119
    const/16 v9, 0x800

    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v9, 0x400

    .line 124
    :goto_6
    or-int/2addr v3, v9

    .line 125
    :goto_7
    and-int/lit8 v9, v11, 0x10

    .line 127
    if-eqz v9, :cond_d

    .line 129
    or-int/lit16 v3, v3, 0x6000

    .line 131
    :cond_c
    move-object/from16 v12, p4

    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/lit16 v12, v10, 0x6000

    .line 136
    if-nez v12, :cond_c

    .line 138
    move-object/from16 v12, p4

    .line 140
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 143
    move-result v13

    .line 144
    if-eqz v13, :cond_e

    .line 146
    const/16 v13, 0x4000

    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/16 v13, 0x2000

    .line 151
    :goto_8
    or-int/2addr v3, v13

    .line 152
    :goto_9
    const/high16 v13, 0x30000

    .line 154
    and-int/2addr v13, v10

    .line 155
    if-nez v13, :cond_11

    .line 157
    and-int/lit8 v13, v11, 0x20

    .line 159
    if-nez v13, :cond_f

    .line 161
    move-object/from16 v13, p5

    .line 163
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_10

    .line 169
    const/high16 v14, 0x20000

    .line 171
    goto :goto_a

    .line 172
    :cond_f
    move-object/from16 v13, p5

    .line 174
    :cond_10
    const/high16 v14, 0x10000

    .line 176
    :goto_a
    or-int/2addr v3, v14

    .line 177
    goto :goto_b

    .line 178
    :cond_11
    move-object/from16 v13, p5

    .line 180
    :goto_b
    const/high16 v14, 0x180000

    .line 182
    and-int/2addr v14, v10

    .line 183
    if-nez v14, :cond_14

    .line 185
    and-int/lit8 v14, v11, 0x40

    .line 187
    if-nez v14, :cond_12

    .line 189
    move-wide/from16 v14, p6

    .line 191
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 194
    move-result v16

    .line 195
    if-eqz v16, :cond_13

    .line 197
    const/high16 v16, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_12
    move-wide/from16 v14, p6

    .line 202
    :cond_13
    const/high16 v16, 0x80000

    .line 204
    :goto_c
    or-int v3, v3, v16

    .line 206
    goto :goto_d

    .line 207
    :cond_14
    move-wide/from16 v14, p6

    .line 209
    :goto_d
    and-int/lit16 v0, v11, 0x80

    .line 211
    const/high16 v17, 0xc00000

    .line 213
    if-eqz v0, :cond_16

    .line 215
    or-int v3, v3, v17

    .line 217
    :cond_15
    move-object/from16 v0, p8

    .line 219
    goto :goto_f

    .line 220
    :cond_16
    and-int v0, v10, v17

    .line 222
    if-nez v0, :cond_15

    .line 224
    move-object/from16 v0, p8

    .line 226
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 229
    move-result v17

    .line 230
    if-eqz v17, :cond_17

    .line 232
    const/high16 v17, 0x800000

    .line 234
    goto :goto_e

    .line 235
    :cond_17
    const/high16 v17, 0x400000

    .line 237
    :goto_e
    or-int v3, v3, v17

    .line 239
    :goto_f
    const v17, 0x492493

    .line 242
    and-int v0, v3, v17

    .line 244
    const v2, 0x492492

    .line 247
    move/from16 p9, v3

    .line 249
    const/4 v3, 0x1

    .line 250
    if-eq v0, v2, :cond_18

    .line 252
    move v0, v3

    .line 253
    goto :goto_10

    .line 254
    :cond_18
    const/4 v0, 0x0

    .line 255
    :goto_10
    and-int/lit8 v2, p9, 0x1

    .line 257
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_24

    .line 263
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 266
    and-int/lit8 v0, v10, 0x1

    .line 268
    const v2, -0x380001

    .line 271
    const v17, -0x70001

    .line 274
    if-eqz v0, :cond_1b

    .line 276
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 279
    move-result v0

    .line 280
    if-eqz v0, :cond_19

    .line 282
    goto :goto_12

    .line 283
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 286
    and-int/lit8 v0, v11, 0x20

    .line 288
    if-eqz v0, :cond_1a

    .line 290
    and-int v0, p9, v17

    .line 292
    goto :goto_11

    .line 293
    :cond_1a
    move/from16 v0, p9

    .line 295
    :goto_11
    and-int/lit8 v5, v11, 0x40

    .line 297
    if-eqz v5, :cond_21

    .line 299
    and-int/2addr v0, v2

    .line 300
    goto :goto_14

    .line 301
    :cond_1b
    :goto_12
    if-eqz v5, :cond_1c

    .line 303
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 305
    move-object v6, v0

    .line 306
    :cond_1c
    const/4 v0, 0x0

    .line 307
    if-eqz v7, :cond_1d

    .line 309
    move-object v8, v0

    .line 310
    :cond_1d
    if-eqz v9, :cond_1e

    .line 312
    move-object v12, v0

    .line 313
    :cond_1e
    and-int/lit8 v0, v11, 0x20

    .line 315
    const/4 v5, 0x6

    .line 316
    if-eqz v0, :cond_1f

    .line 318
    sget-object v0, Landroidx/compose/material3/z50;->a:Landroidx/compose/material3/z50;

    .line 320
    invoke-virtual {v0, v1, v5}, Landroidx/compose/material3/z50;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 323
    move-result-object v0

    .line 324
    and-int v7, p9, v17

    .line 326
    move-object v13, v0

    .line 327
    goto :goto_13

    .line 328
    :cond_1f
    move/from16 v7, p9

    .line 330
    :goto_13
    and-int/lit8 v0, v11, 0x40

    .line 332
    if-eqz v0, :cond_20

    .line 334
    sget-object v0, Landroidx/compose/material3/z50;->a:Landroidx/compose/material3/z50;

    .line 336
    invoke-virtual {v0, v1, v5}, Landroidx/compose/material3/z50;->g(Landroidx/compose/runtime/h0;I)J

    .line 339
    move-result-wide v14

    .line 340
    and-int v0, v7, v2

    .line 342
    goto :goto_14

    .line 343
    :cond_20
    move v0, v7

    .line 344
    :cond_21
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 347
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 350
    move-result v2

    .line 351
    if-eqz v2, :cond_22

    .line 353
    const/4 v2, -0x1

    .line 354
    const-string v5, "androidx.compose.material3.TimePickerDialogLayout (TimePickerDialog.kt:104)"

    .line 356
    const v7, -0x17f41aec

    .line 359
    invoke-static {v7, v0, v2, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 362
    :cond_22
    sget-object v2, Lc0/y;->a:Lc0/y;

    .line 364
    invoke-virtual {v2}, Lc0/y;->g()F

    .line 367
    move-result v18

    .line 368
    move-object v2, v12

    .line 369
    invoke-static {v6, v14, v15, v13}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 372
    move-result-object v12

    .line 373
    new-instance v5, Landroidx/compose/material3/d60$d;

    .line 375
    move-object/from16 p7, p0

    .line 377
    move-object/from16 p4, p8

    .line 379
    move-object/from16 p6, v2

    .line 381
    move-object/from16 p3, v4

    .line 383
    move-object/from16 p2, v5

    .line 385
    move-object/from16 p5, v8

    .line 387
    invoke-direct/range {p2 .. p7}, Landroidx/compose/material3/d60$d;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 390
    move-object/from16 v4, p2

    .line 392
    const/16 v5, 0x36

    .line 394
    const v7, 0x5aba1199

    .line 397
    invoke-static {v7, v3, v4, v1, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 400
    move-result-object v21

    .line 401
    shr-int/lit8 v0, v0, 0xc

    .line 403
    and-int/lit8 v0, v0, 0x70

    .line 405
    const v3, 0xc06000

    .line 408
    or-int v23, v0, v3

    .line 410
    const/16 v19, 0x0

    .line 412
    const/16 v20, 0x0

    .line 414
    move-wide v3, v14

    .line 415
    const-wide/16 v14, 0x0

    .line 417
    const-wide/16 v16, 0x0

    .line 419
    const/16 v24, 0x6c

    .line 421
    move-object/from16 v22, v1

    .line 423
    invoke-static/range {v12 .. v24}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 426
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_23

    .line 432
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 435
    :cond_23
    move-wide/from16 v25, v3

    .line 437
    move-object v4, v8

    .line 438
    move-wide/from16 v7, v25

    .line 440
    move-object v5, v2

    .line 441
    :goto_15
    move-object v3, v6

    .line 442
    move-object v6, v13

    .line 443
    goto :goto_16

    .line 444
    :cond_24
    move-object/from16 v22, v1

    .line 446
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->E()V

    .line 449
    move-object v4, v8

    .line 450
    move-object v5, v12

    .line 451
    move-wide v7, v14

    .line 452
    goto :goto_15

    .line 453
    :goto_16
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 456
    move-result-object v12

    .line 457
    if-eqz v12, :cond_25

    .line 459
    new-instance v0, Landroidx/compose/material3/b60;

    .line 461
    move-object/from16 v1, p0

    .line 463
    move-object/from16 v2, p1

    .line 465
    move-object/from16 v9, p8

    .line 467
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/b60;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;II)V

    .line 470
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 472
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 475
    :cond_25
    return-void
.end method

.method private static final h(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move-object/from16 v5, p4

    .line 14
    move-object/from16 v6, p5

    .line 16
    move-wide/from16 v7, p6

    .line 18
    move-object/from16 v9, p8

    .line 20
    move/from16 v12, p10

    .line 22
    move-object/from16 v10, p11

    .line 24
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/d60;->g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p0
.end method

.method private static final i(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 15

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    move-object v1, p0

    .line 8
    move-object/from16 v2, p1

    .line 10
    move-object/from16 v3, p2

    .line 12
    move-object/from16 v4, p3

    .line 14
    move-object/from16 v5, p4

    .line 16
    move-object/from16 v6, p5

    .line 18
    move-object/from16 v7, p6

    .line 20
    move-object/from16 v8, p7

    .line 22
    move-wide/from16 v9, p8

    .line 24
    move-object/from16 v11, p10

    .line 26
    move/from16 v14, p12

    .line 28
    move-object/from16 v12, p13

    .line 30
    invoke-static/range {v1 .. v14}, Landroidx/compose/material3/d60;->f(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method
