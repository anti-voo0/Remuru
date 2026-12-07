.class public final Landroidx/compose/ui/text/o4$a;
.super Ljava/lang/Object;
.source "TextMeasurer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/text/o4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n*S KotlinDebug\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer$Companion\n*L\n343#1:456\n343#1:457\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/text/o4$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/text/l4;",
        "textLayoutInput",
        "Landroidx/compose/ui/text/m4;",
        "b",
        "(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n*S KotlinDebug\n*F\n+ 1 TextMeasurer.kt\nandroidx/compose/ui/text/TextMeasurer$Companion\n*L\n343#1:456\n343#1:457\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/text/o4$a;Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/o4$a;->b(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final b(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->f()Landroidx/compose/ui/unit/x;

    .line 12
    move-result-object v2

    .line 13
    invoke-static {v0, v2}, Landroidx/compose/ui/text/w4;->d(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->d()Landroidx/compose/ui/unit/e;

    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->e()Landroidx/compose/ui/text/font/y$b;

    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->i()Ljava/util/List;

    .line 28
    move-result-object v3

    .line 29
    new-instance v0, Landroidx/compose/ui/text/j0;

    .line 31
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->c()J

    .line 37
    move-result-wide v1

    .line 38
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 41
    move-result v1

    .line 42
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->l()Z

    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 48
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->h()I

    .line 51
    move-result v2

    .line 52
    invoke-static {v2}, Landroidx/compose/ui/text/q4;->a(I)Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 58
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->c()J

    .line 61
    move-result-wide v2

    .line 62
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_1

    .line 68
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->c()J

    .line 71
    move-result-wide v2

    .line 72
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 75
    move-result v2

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    const v2, 0x7fffffff

    .line 80
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->l()Z

    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_2

    .line 86
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->h()I

    .line 89
    move-result v3

    .line 90
    invoke-static {v3}, Landroidx/compose/ui/text/q4;->a(I)Z

    .line 93
    move-result v3

    .line 94
    if-eqz v3, :cond_2

    .line 96
    const/4 v3, 0x1

    .line 97
    :goto_1
    move v10, v3

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->g()I

    .line 102
    move-result v3

    .line 103
    goto :goto_1

    .line 104
    :goto_2
    if-ne v1, v2, :cond_3

    .line 106
    goto :goto_3

    .line 107
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->e()F

    .line 110
    move-result v3

    .line 111
    invoke-static {v3}, Landroidx/compose/ui/text/t0;->o(F)I

    .line 114
    move-result v3

    .line 115
    invoke-static {v3, v1, v2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 118
    move-result v2

    .line 119
    :goto_3
    new-instance v5, Landroidx/compose/ui/text/g0;

    .line 121
    sget-object v1, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 123
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->c()J

    .line 126
    move-result-wide v3

    .line 127
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 130
    move-result v3

    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-virtual {v1, v4, v2, v4, v3}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 135
    move-result-wide v8

    .line 136
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->h()I

    .line 139
    move-result v11

    .line 140
    const/4 v12, 0x0

    .line 141
    move-object v7, v0

    .line 142
    move-object v6, v5

    .line 143
    invoke-direct/range {v6 .. v12}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 146
    new-instance v3, Landroidx/compose/ui/text/m4;

    .line 148
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->c()J

    .line 151
    move-result-wide v0

    .line 152
    invoke-virtual {v5}, Landroidx/compose/ui/text/g0;->L()F

    .line 155
    move-result v2

    .line 156
    float-to-double v6, v2

    .line 157
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 160
    move-result-wide v6

    .line 161
    double-to-float v2, v6

    .line 162
    float-to-int v2, v2

    .line 163
    invoke-virtual {v5}, Landroidx/compose/ui/text/g0;->k()F

    .line 166
    move-result v4

    .line 167
    float-to-double v6, v4

    .line 168
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 171
    move-result-wide v6

    .line 172
    double-to-float v4, v6

    .line 173
    float-to-int v4, v4

    .line 174
    int-to-long v6, v2

    .line 175
    const/16 v2, 0x20

    .line 177
    shl-long/2addr v6, v2

    .line 178
    int-to-long v8, v4

    .line 179
    const-wide v10, 0xffffffffL

    .line 184
    and-long/2addr v8, v10

    .line 185
    or-long/2addr v6, v8

    .line 186
    invoke-static {v0, v1, v6, v7}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 189
    move-result-wide v6

    .line 190
    const/4 v8, 0x0

    .line 191
    move-object v4, p1

    .line 192
    invoke-direct/range {v3 .. v8}, Landroidx/compose/ui/text/m4;-><init>(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/g0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 195
    return-object v3
.end method
