.class public final Landroidx/compose/foundation/internal/e;
.super Ljava/lang/Object;
.source "ClipboardUtils.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,571:1\n65#2:572\n69#2:575\n60#3:573\n70#3:576\n23#4:574\n23#4:577\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n*L\n284#1:572\n285#1:575\n284#1:573\n285#1:576\n284#1:574\n285#1:577\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0005\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001e\u0010\u001bJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008%\u0010&J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\'\u00a2\u0006\u0004\u0008)\u0010*J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00085\u0010\u001bJ\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206\u00a2\u0006\u0004\u00088\u0010\"J\u0015\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209\u00a2\u0006\u0004\u0008;\u0010\u0010J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0006\u00a2\u0006\u0004\u0008=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010@\u00a8\u0006B"
    }
    d2 = {
        "Landroidx/compose/foundation/internal/e;",
        "",
        "<init>",
        "()V",
        "",
        "q",
        "",
        "p",
        "()Ljava/lang/String;",
        "Landroidx/compose/ui/text/z3;",
        "spanStyle",
        "e",
        "(Landroidx/compose/ui/text/z3;)V",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "m",
        "(J)V",
        "Landroidx/compose/ui/unit/a0;",
        "textUnit",
        "j",
        "Landroidx/compose/ui/text/font/v0;",
        "fontWeight",
        "f",
        "(Landroidx/compose/ui/text/font/v0;)V",
        "Landroidx/compose/ui/text/font/q0;",
        "fontStyle",
        "o",
        "(I)V",
        "Landroidx/compose/ui/text/font/r0;",
        "fontSynthesis",
        "l",
        "Landroidx/compose/ui/text/style/a;",
        "baselineShift",
        "k",
        "(F)V",
        "Landroidx/compose/ui/text/style/u;",
        "textGeometricTransform",
        "h",
        "(Landroidx/compose/ui/text/style/u;)V",
        "Landroidx/compose/ui/text/style/n;",
        "textDecoration",
        "g",
        "(Landroidx/compose/ui/text/style/n;)V",
        "Landroidx/compose/ui/graphics/h5;",
        "shadow",
        "d",
        "(Landroidx/compose/ui/graphics/h5;)V",
        "",
        "byte",
        "a",
        "(B)V",
        "",
        "int",
        "c",
        "",
        "float",
        "b",
        "Lkotlin/ULong;",
        "uLong",
        "n",
        "string",
        "i",
        "(Ljava/lang/String;)V",
        "Landroid/os/Parcel;",
        "Landroid/os/Parcel;",
        "parcel",
        "foundation"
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
        "SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,571:1\n65#2:572\n69#2:575\n60#3:573\n70#3:576\n23#4:574\n23#4:577\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n*L\n284#1:572\n285#1:575\n284#1:573\n285#1:576\n284#1:574\n285#1:577\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private a:Landroid/os/Parcel;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 10
    return-void
.end method


# virtual methods
.method public final a(B)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeByte(B)V

    .line 6
    return-void
.end method

.method public final b(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeFloat(F)V

    .line 6
    return-void
.end method

.method public final c(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 6
    return-void
.end method

.method public final d(Landroidx/compose/ui/graphics/h5;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h5;->f()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/internal/e;->n(J)V

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h5;->h()J

    .line 11
    move-result-wide v0

    .line 12
    const/16 v2, 0x20

    .line 14
    shr-long/2addr v0, v2

    .line 15
    long-to-int v0, v0

    .line 16
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h5;->h()J

    .line 26
    move-result-wide v0

    .line 27
    const-wide v2, 0xffffffffL

    .line 32
    and-long/2addr v0, v2

    .line 33
    long-to-int v0, v0

    .line 34
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 41
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h5;->d()F

    .line 44
    move-result p1

    .line 45
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 48
    return-void
.end method

.method public final e(Landroidx/compose/ui/text/z3;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/text/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->m()J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide v3

    .line 14
    invoke-static {v0, v1, v3, v4}, Lkotlin/ULong;->o(JJ)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->m()J

    .line 27
    move-result-wide v0

    .line 28
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/internal/e;->n(J)V

    .line 31
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->q()J

    .line 34
    move-result-wide v0

    .line 35
    sget-object v3, Landroidx/compose/ui/unit/a0;->b:Landroidx/compose/ui/unit/a0$a;

    .line 37
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    .line 43
    move-result-wide v4

    .line 44
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_1

    .line 50
    const/4 v0, 0x2

    .line 51
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 54
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->q()J

    .line 57
    move-result-wide v0

    .line 58
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/internal/e;->j(J)V

    .line 61
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->t()Landroidx/compose/ui/text/font/v0;

    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_2

    .line 67
    const/4 v1, 0x3

    .line 68
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/text/font/v0;->u()I

    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->c(I)V

    .line 78
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->r()Landroidx/compose/ui/text/font/q0;

    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_3

    .line 84
    invoke-virtual {v0}, Landroidx/compose/ui/text/font/q0;->j()I

    .line 87
    move-result v0

    .line 88
    const/4 v1, 0x4

    .line 89
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 92
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->o(I)V

    .line 95
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->s()Landroidx/compose/ui/text/font/r0;

    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_4

    .line 101
    invoke-virtual {v0}, Landroidx/compose/ui/text/font/r0;->n()I

    .line 104
    move-result v0

    .line 105
    const/4 v1, 0x5

    .line 106
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 109
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->l(I)V

    .line 112
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->p()Ljava/lang/String;

    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_5

    .line 118
    const/4 v1, 0x6

    .line 119
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 122
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->i(Ljava/lang/String;)V

    .line 125
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->u()J

    .line 128
    move-result-wide v0

    .line 129
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    .line 135
    move-result-wide v3

    .line 136
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_6

    .line 142
    const/4 v0, 0x7

    .line 143
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 146
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->u()J

    .line 149
    move-result-wide v0

    .line 150
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/internal/e;->j(J)V

    .line 153
    :cond_6
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->k()Landroidx/compose/ui/text/style/a;

    .line 156
    move-result-object v0

    .line 157
    if-eqz v0, :cond_7

    .line 159
    invoke-virtual {v0}, Landroidx/compose/ui/text/style/a;->l()F

    .line 162
    move-result v0

    .line 163
    const/16 v1, 0x8

    .line 165
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 168
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 171
    :cond_7
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->A()Landroidx/compose/ui/text/style/u;

    .line 174
    move-result-object v0

    .line 175
    if-eqz v0, :cond_8

    .line 177
    const/16 v1, 0x9

    .line 179
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 182
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->h(Landroidx/compose/ui/text/style/u;)V

    .line 185
    :cond_8
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->j()J

    .line 188
    move-result-wide v0

    .line 189
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 195
    move-result-wide v2

    .line 196
    invoke-static {v0, v1, v2, v3}, Lkotlin/ULong;->o(JJ)Z

    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_9

    .line 202
    const/16 v0, 0xa

    .line 204
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 207
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->j()J

    .line 210
    move-result-wide v0

    .line 211
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/internal/e;->n(J)V

    .line 214
    :cond_9
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->y()Landroidx/compose/ui/text/style/n;

    .line 217
    move-result-object v0

    .line 218
    if-eqz v0, :cond_a

    .line 220
    const/16 v1, 0xb

    .line 222
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 225
    invoke-virtual {v0}, Landroidx/compose/ui/text/style/n;->e()I

    .line 228
    move-result v0

    .line 229
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->c(I)V

    .line 232
    :cond_a
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->x()Landroidx/compose/ui/graphics/h5;

    .line 235
    move-result-object p1

    .line 236
    if-eqz p1, :cond_b

    .line 238
    const/16 v0, 0xc

    .line 240
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 243
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->d(Landroidx/compose/ui/graphics/h5;)V

    .line 246
    :cond_b
    return-void
.end method

.method public final f(Landroidx/compose/ui/text/font/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/v0;->u()I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->c(I)V

    .line 8
    return-void
.end method

.method public final g(Landroidx/compose/ui/text/style/n;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/style/n;->e()I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->c(I)V

    .line 8
    return-void
.end method

.method public final h(Landroidx/compose/ui/text/style/u;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/text/style/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/style/u;->d()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/text/style/u;->e()F

    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 15
    return-void
.end method

.method public final i(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public final j(J)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Landroidx/compose/ui/unit/c0;->b:Landroidx/compose/ui/unit/c0$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/c0;->c()J

    .line 13
    move-result-wide v3

    .line 14
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v3, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/internal/d;->a(Landroidx/compose/ui/unit/c0$a;J)Z

    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 28
    const/4 v4, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/unit/c0;->a()J

    .line 36
    move-result-wide v5

    .line 37
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 43
    const/4 v4, 0x2

    .line 44
    :cond_2
    :goto_0
    invoke-virtual {p0, v4}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 47
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 50
    move-result-wide v0

    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/unit/c0;->c()J

    .line 57
    move-result-wide v2

    .line 58
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 64
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 67
    move-result p1

    .line 68
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 71
    :cond_3
    return-void
.end method

.method public final k(F)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/internal/e;->b(F)V

    .line 4
    return-void
.end method

.method public final l(I)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/r0;->b:Landroidx/compose/ui/text/font/r0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->b()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->a()I

    .line 20
    move-result v1

    .line 21
    if-ne p1, v1, :cond_1

    .line 23
    const/4 v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->d()I

    .line 31
    move-result v1

    .line 32
    if-ne p1, v1, :cond_2

    .line 34
    const/4 v2, 0x2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->c()I

    .line 42
    move-result v0

    .line 43
    if-ne p1, v0, :cond_3

    .line 45
    const/4 v2, 0x3

    .line 46
    :cond_3
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 49
    return-void
.end method

.method public final m(J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/internal/e;->n(J)V

    .line 4
    return-void
.end method

.method public final n(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/os/Parcel;->writeLong(J)V

    .line 6
    return-void
.end method

.method public final o(I)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->b()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->a()I

    .line 20
    move-result v0

    .line 21
    if-ne p1, v0, :cond_1

    .line 23
    const/4 v2, 0x1

    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/internal/e;->a(B)V

    .line 27
    return-void
.end method

.method public final p()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0}, Landroid/os/Parcel;->marshall()[B

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v0, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public final q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 3
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 6
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/internal/e;->a:Landroid/os/Parcel;

    .line 12
    return-void
.end method
