.class public final Landroidx/compose/ui/text/r4;
.super Ljava/lang/Object;
.source "TextPainter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,389:1\n54#2:390\n59#2:392\n85#3:391\n90#3:393\n53#3,3:395\n33#4:394\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n*L\n57#1:390\n58#1:392\n57#1:391\n58#1:393\n59#1:395,3\n59#1:394\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/text/r4;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "",
        "a",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/text/m4;)V",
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
        "SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,389:1\n54#2:390\n59#2:392\n85#3:391\n90#3:393\n53#3,3:395\n33#4:394\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n*L\n57#1:390\n58#1:392\n57#1:391\n58#1:393\n59#1:395,3\n59#1:394\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/text/r4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/r4;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/r4;->a:Landroidx/compose/ui/text/r4;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/text/m4;)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->i()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->h()I

    .line 15
    move-result v0

    .line 16
    sget-object v2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/text/style/z;->e()I

    .line 24
    move-result v2

    .line 25
    if-ne v0, v2, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x1

    .line 29
    move v2, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    move v2, v1

    .line 32
    :goto_1
    if-eqz v2, :cond_2

    .line 34
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->C()J

    .line 37
    move-result-wide v3

    .line 38
    const/16 v0, 0x20

    .line 40
    shr-long/2addr v3, v0

    .line 41
    long-to-int v3, v3

    .line 42
    int-to-float v3, v3

    .line 43
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->C()J

    .line 46
    move-result-wide v4

    .line 47
    const-wide v6, 0xffffffffL

    .line 52
    and-long/2addr v4, v6

    .line 53
    long-to-int v4, v4

    .line 54
    int-to-float v4, v4

    .line 55
    sget-object v5, Lo0/g;->b:Lo0/g$a;

    .line 57
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Lo0/g;->c()J

    .line 63
    move-result-wide v8

    .line 64
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 67
    move-result v3

    .line 68
    int-to-long v10, v3

    .line 69
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 72
    move-result v3

    .line 73
    int-to-long v3, v3

    .line 74
    shl-long/2addr v10, v0

    .line 75
    and-long/2addr v3, v6

    .line 76
    or-long/2addr v3, v10

    .line 77
    invoke-static {v8, v9, v3, v4}, Lo0/k;->c(JJ)Lo0/j;

    .line 80
    move-result-object v0

    .line 81
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 84
    const/4 v3, 0x2

    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-static {p1, v0, v1, v3, v4}, Landroidx/compose/ui/graphics/z1;->f(Landroidx/compose/ui/graphics/z1;Lo0/j;IILjava/lang/Object;)V

    .line 89
    :cond_2
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->O()Landroidx/compose/ui/text/z3;

    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->y()Landroidx/compose/ui/text/style/n;

    .line 104
    move-result-object v1

    .line 105
    if-nez v1, :cond_3

    .line 107
    sget-object v1, Landroidx/compose/ui/text/style/n;->b:Landroidx/compose/ui/text/style/n$a;

    .line 109
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    invoke-static {}, Landroidx/compose/ui/text/style/n;->b()Landroidx/compose/ui/text/style/n;

    .line 115
    move-result-object v1

    .line 116
    :cond_3
    move-object v8, v1

    .line 117
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->x()Landroidx/compose/ui/graphics/h5;

    .line 120
    move-result-object v1

    .line 121
    if-nez v1, :cond_4

    .line 123
    sget-object v1, Landroidx/compose/ui/graphics/h5;->d:Landroidx/compose/ui/graphics/h5$a;

    .line 125
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    invoke-static {}, Landroidx/compose/ui/graphics/h5;->a()Landroidx/compose/ui/graphics/h5;

    .line 131
    move-result-object v1

    .line 132
    :cond_4
    move-object v7, v1

    .line 133
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->n()Landroidx/compose/ui/graphics/drawscope/i;

    .line 136
    move-result-object v1

    .line 137
    if-nez v1, :cond_5

    .line 139
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 141
    :cond_5
    move-object v9, v1

    .line 142
    :try_start_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->l()Landroidx/compose/ui/graphics/x1;

    .line 145
    move-result-object v5

    .line 146
    if-eqz v5, :cond_7

    .line 148
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->z()Landroidx/compose/ui/text/style/t;

    .line 151
    move-result-object v1

    .line 152
    sget-object v3, Landroidx/compose/ui/text/style/t$b;->b:Landroidx/compose/ui/text/style/t$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 154
    if-eq v1, v3, :cond_6

    .line 156
    :try_start_1
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->z()Landroidx/compose/ui/text/style/t;

    .line 159
    move-result-object v0

    .line 160
    invoke-interface {v0}, Landroidx/compose/ui/text/style/t;->getAlpha()F

    .line 163
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 164
    :goto_2
    move v6, v0

    .line 165
    goto :goto_3

    .line 166
    :catchall_0
    move-exception v0

    .line 167
    move-object p2, v0

    .line 168
    move-object v4, p1

    .line 169
    goto :goto_9

    .line 170
    :cond_6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 172
    goto :goto_2

    .line 173
    :goto_3
    :try_start_2
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 176
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 177
    const/4 v12, 0x0

    .line 178
    const/4 v10, 0x0

    .line 179
    const/16 v11, 0x40

    .line 181
    move-object v4, p1

    .line 182
    :try_start_3
    invoke-static/range {v3 .. v12}, Landroidx/compose/ui/text/g0;->T(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V

    .line 185
    goto :goto_7

    .line 186
    :catchall_1
    move-exception v0

    .line 187
    :goto_4
    move-object p2, v0

    .line 188
    goto :goto_9

    .line 189
    :catchall_2
    move-exception v0

    .line 190
    move-object v4, p1

    .line 191
    goto :goto_4

    .line 192
    :cond_7
    move-object v4, p1

    .line 193
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->z()Landroidx/compose/ui/text/style/t;

    .line 196
    move-result-object p1

    .line 197
    sget-object v1, Landroidx/compose/ui/text/style/t$b;->b:Landroidx/compose/ui/text/style/t$b;

    .line 199
    if-eq p1, v1, :cond_8

    .line 201
    invoke-virtual {v0}, Landroidx/compose/ui/text/z3;->z()Landroidx/compose/ui/text/style/t;

    .line 204
    move-result-object p1

    .line 205
    invoke-interface {p1}, Landroidx/compose/ui/text/style/t;->l()J

    .line 208
    move-result-wide v0

    .line 209
    :goto_5
    move-wide v5, v0

    .line 210
    goto :goto_6

    .line 211
    :cond_8
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 213
    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 219
    move-result-wide v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 220
    goto :goto_5

    .line 221
    :goto_6
    :try_start_5
    invoke-virtual {p2}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 224
    move-result-object v3

    .line 225
    const/4 v12, 0x0

    .line 226
    const/4 v10, 0x0

    .line 227
    const/16 v11, 0x20

    .line 229
    invoke-static/range {v3 .. v12}, Landroidx/compose/ui/text/g0;->P(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 232
    :goto_7
    if-eqz v2, :cond_9

    .line 234
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 237
    :cond_9
    return-void

    .line 238
    :goto_8
    move-object p2, p1

    .line 239
    goto :goto_9

    .line 240
    :catchall_3
    move-exception v0

    .line 241
    move-object p1, v0

    .line 242
    goto :goto_8

    .line 243
    :goto_9
    if-eqz v2, :cond_a

    .line 245
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 248
    :cond_a
    throw p2
.end method
