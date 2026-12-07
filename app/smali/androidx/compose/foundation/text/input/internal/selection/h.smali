.class public final Landroidx/compose/foundation/text/input/internal/selection/h;
.super Ljava/lang/Object;
.source "TextFieldMagnifier.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/selection/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n278#2:124\n30#2:130\n65#3:125\n60#4:126\n85#4:129\n53#4,3:131\n23#5:127\n54#6:128\n1#7:134\n*S KotlinDebug\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n*L\n73#1:124\n117#1:130\n89#1:125\n89#1:126\n107#1:129\n117#1:131,3\n89#1:127\n107#1:128\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a/\u0010\t\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "selectionState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/ui/unit/v;",
        "magnifierSize",
        "Lo0/g;",
        "a",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;J)J",
        "foundation"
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
        "SMAP\nTextFieldMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n278#2:124\n30#2:130\n65#3:125\n60#4:126\n85#4:129\n53#4,3:131\n23#5:127\n54#6:128\n1#7:134\n*S KotlinDebug\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n*L\n73#1:124\n117#1:130\n89#1:125\n89#1:126\n107#1:129\n117#1:131,3\n89#1:127\n107#1:128\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;J)J
    .locals 6
    .param p0    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->q0()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v2, v0

    .line 11
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long v2, v2, v4

    .line 18
    if-nez v2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 31
    :goto_0
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Lo0/g;->b()J

    .line 39
    move-result-wide p0

    .line 40
    return-wide p0

    .line 41
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 48
    move-result-wide v2

    .line 49
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m0()Landroidx/compose/foundation/text/m4;

    .line 52
    move-result-object p0

    .line 53
    const/4 p1, -0x1

    .line 54
    if-nez p0, :cond_2

    .line 56
    move p0, p1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    sget-object v4, Landroidx/compose/foundation/text/input/internal/selection/h$a;->a:[I

    .line 60
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 63
    move-result p0

    .line 64
    aget p0, v4, p0

    .line 66
    :goto_1
    if-eq p0, p1, :cond_9

    .line 68
    const/4 p1, 0x1

    .line 69
    const/4 v4, 0x2

    .line 70
    if-eq p0, p1, :cond_4

    .line 72
    if-eq p0, v4, :cond_4

    .line 74
    const/4 p1, 0x3

    .line 75
    if-ne p0, p1, :cond_3

    .line 77
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 80
    move-result p0

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 84
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 87
    throw p0

    .line 88
    :cond_4
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 91
    move-result p0

    .line 92
    :goto_2
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 95
    move-result-object p1

    .line 96
    if-nez p1, :cond_5

    .line 98
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 100
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Lo0/g;->b()J

    .line 106
    move-result-wide p0

    .line 107
    return-wide p0

    .line 108
    :cond_5
    const/16 v2, 0x20

    .line 110
    shr-long/2addr v0, v2

    .line 111
    long-to-int v0, v0

    .line 112
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 115
    move-result v0

    .line 116
    invoke-virtual {p1, p0}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 119
    move-result p0

    .line 120
    invoke-virtual {p1, p0}, Landroidx/compose/ui/text/m4;->t(I)F

    .line 123
    move-result v1

    .line 124
    invoke-virtual {p1, p0}, Landroidx/compose/ui/text/m4;->u(I)F

    .line 127
    move-result v3

    .line 128
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 131
    move-result v5

    .line 132
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 135
    move-result v1

    .line 136
    invoke-static {v0, v5, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 139
    move-result v1

    .line 140
    sget-object v3, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 142
    invoke-static {v3, p3, p4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 145
    move-result v3

    .line 146
    if-nez v3, :cond_6

    .line 148
    sub-float/2addr v0, v1

    .line 149
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 152
    move-result v0

    .line 153
    shr-long/2addr p3, v2

    .line 154
    long-to-int p3, p3

    .line 155
    div-int/2addr p3, v4

    .line 156
    int-to-float p3, p3

    .line 157
    cmpl-float p3, v0, p3

    .line 159
    if-lez p3, :cond_6

    .line 161
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 163
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    invoke-static {}, Lo0/g;->b()J

    .line 169
    move-result-wide p0

    .line 170
    return-wide p0

    .line 171
    :cond_6
    invoke-virtual {p1, p0}, Landroidx/compose/ui/text/m4;->w(I)F

    .line 174
    move-result p3

    .line 175
    invoke-virtual {p1, p0}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 178
    move-result p0

    .line 179
    sub-float/2addr p0, p3

    .line 180
    int-to-float p1, v4

    .line 181
    div-float/2addr p0, p1

    .line 182
    add-float/2addr p0, p3

    .line 183
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 186
    move-result p1

    .line 187
    int-to-long p3, p1

    .line 188
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 191
    move-result p0

    .line 192
    int-to-long p0, p0

    .line 193
    shl-long/2addr p3, v2

    .line 194
    const-wide v0, 0xffffffffL

    .line 199
    and-long/2addr p0, v0

    .line 200
    or-long/2addr p0, p3

    .line 201
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/d7;->k()Landroidx/compose/ui/layout/j0;

    .line 204
    move-result-object p3

    .line 205
    if-eqz p3, :cond_8

    .line 207
    invoke-interface {p3}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 210
    move-result p4

    .line 211
    if-eqz p4, :cond_7

    .line 213
    goto :goto_3

    .line 214
    :cond_7
    const/4 p3, 0x0

    .line 215
    :goto_3
    if-eqz p3, :cond_8

    .line 217
    invoke-static {p3}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 220
    move-result-object p3

    .line 221
    invoke-static {p0, p1, p3}, Landroidx/compose/foundation/text/input/internal/e7;->a(JLo0/j;)J

    .line 224
    move-result-wide p0

    .line 225
    :cond_8
    invoke-static {p2, p0, p1}, Landroidx/compose/foundation/text/input/internal/e7;->c(Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 228
    move-result-wide p0

    .line 229
    return-wide p0

    .line 230
    :cond_9
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 232
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    invoke-static {}, Lo0/g;->b()J

    .line 238
    move-result-wide p0

    .line 239
    return-wide p0
.end method
