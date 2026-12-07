.class public final Landroidx/compose/material/yk;
.super Ljava/lang/Object;
.source "Strings.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,42:1\n75#2:43\n75#2:44\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n*L\n27#1:43\n28#1:44\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroidx/compose/material/xk;",
        "string",
        "",
        "a",
        "(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;",
        "material"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,42:1\n75#2:43\n75#2:44\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n*L\n27#1:43\n28#1:44\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x6e5
        key = -0x2b4f9f6b
        startOffset = 0x389
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material.getString (Strings.android.kt:25)"

    .line 10
    const v2, -0x2b4f9f6b

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 26
    move-result-object p2

    .line 27
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/content/Context;

    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    move-result-object p1

    .line 37
    sget-object p2, Landroidx/compose/material/xk;->b:Landroidx/compose/material/xk$a;

    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/material/xk;->e()I

    .line 45
    move-result v0

    .line 46
    if-ne p0, v0, :cond_1

    .line 48
    sget p0, Landroidx/compose/ui/i0$c;->i:I

    .line 50
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    move-result-object p0

    .line 54
    goto/16 :goto_0

    .line 56
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {}, Landroidx/compose/material/xk;->a()I

    .line 62
    move-result v0

    .line 63
    if-ne p0, v0, :cond_2

    .line 65
    sget p0, Landroidx/compose/ui/i0$c;->b:I

    .line 67
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 70
    move-result-object p0

    .line 71
    goto :goto_0

    .line 72
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-static {}, Landroidx/compose/material/xk;->b()I

    .line 78
    move-result v0

    .line 79
    if-ne p0, v0, :cond_3

    .line 81
    sget p0, Landroidx/compose/ui/i0$c;->c:I

    .line 83
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 86
    move-result-object p0

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    invoke-static {}, Landroidx/compose/material/xk;->c()I

    .line 94
    move-result v0

    .line 95
    if-ne p0, v0, :cond_4

    .line 97
    sget p0, Landroidx/compose/ui/i0$c;->d:I

    .line 99
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 102
    move-result-object p0

    .line 103
    goto :goto_0

    .line 104
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    invoke-static {}, Landroidx/compose/material/xk;->d()I

    .line 110
    move-result v0

    .line 111
    if-ne p0, v0, :cond_5

    .line 113
    sget p0, Landroidx/compose/ui/i0$c;->f:I

    .line 115
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 118
    move-result-object p0

    .line 119
    goto :goto_0

    .line 120
    :cond_5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    invoke-static {}, Landroidx/compose/material/xk;->g()I

    .line 126
    move-result v0

    .line 127
    if-ne p0, v0, :cond_6

    .line 129
    sget p0, Landroidx/compose/ui/i0$c;->l:I

    .line 131
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 134
    move-result-object p0

    .line 135
    goto :goto_0

    .line 136
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    invoke-static {}, Landroidx/compose/material/xk;->f()I

    .line 142
    move-result v0

    .line 143
    if-ne p0, v0, :cond_7

    .line 145
    sget p0, Landroidx/compose/ui/i0$c;->k:I

    .line 147
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 150
    move-result-object p0

    .line 151
    goto :goto_0

    .line 152
    :cond_7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-static {}, Landroidx/compose/material/xk;->h()I

    .line 158
    move-result p2

    .line 159
    if-ne p0, p2, :cond_8

    .line 161
    sget p0, Landroidx/compose/material/yg$a;->a:I

    .line 163
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 166
    move-result-object p0

    .line 167
    goto :goto_0

    .line 168
    :cond_8
    const-string p0, ""

    .line 170
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 173
    move-result p1

    .line 174
    if-eqz p1, :cond_9

    .line 176
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 179
    :cond_9
    return-object p0
.end method
