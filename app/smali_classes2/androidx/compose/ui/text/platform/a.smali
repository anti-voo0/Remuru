.class public final Landroidx/compose/ui/text/platform/a;
.super Ljava/lang/Object;
.source "AndroidAccessibilitySpannableString.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidAccessibilitySpannableString.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,198:1\n35#2,5:199\n35#2,5:204\n35#2,5:209\n35#2,5:214\n*S KotlinDebug\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n*L\n59#1:199,5\n66#1:204,5\n76#1:209,5\n85#1:214,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a+\u0010\u0008\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0012*\u0008\u0012\u0004\u0012\u00020\u00130\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/ui/text/f;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/text/platform/e0;",
        "urlSpanCache",
        "Landroid/text/SpannableString;",
        "b",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/platform/e0;)Landroid/text/SpannableString;",
        "Landroidx/compose/ui/text/z3;",
        "spanStyle",
        "",
        "start",
        "end",
        "",
        "a",
        "(Landroid/text/SpannableString;Landroidx/compose/ui/text/z3;IILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/c0;",
        "Landroidx/compose/ui/text/c0$b;",
        "c",
        "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;",
        "ui-text"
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
        "SMAP\nAndroidAccessibilitySpannableString.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,198:1\n35#2,5:199\n35#2,5:204\n35#2,5:209\n35#2,5:214\n*S KotlinDebug\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n*L\n59#1:199,5\n66#1:204,5\n76#1:209,5\n85#1:214,5\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Landroid/text/SpannableString;Landroidx/compose/ui/text/z3;IILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v5, p3

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->m()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {p0, v0, v1, p2, v5}, Lb1/d;->n(Landroid/text/Spannable;JII)V

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->q()J

    .line 13
    move-result-wide v1

    .line 14
    move-object v0, p0

    .line 15
    move v4, p2

    .line 16
    move-object/from16 v3, p4

    .line 18
    invoke-static/range {v0 .. v5}, Lb1/d;->s(Landroid/text/Spannable;JLandroidx/compose/ui/unit/e;II)V

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->t()Landroidx/compose/ui/text/font/v0;

    .line 24
    move-result-object v1

    .line 25
    const/16 v2, 0x21

    .line 27
    if-nez v1, :cond_0

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->r()Landroidx/compose/ui/text/font/q0;

    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_3

    .line 35
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->t()Landroidx/compose/ui/text/font/v0;

    .line 38
    move-result-object v1

    .line 39
    if-nez v1, :cond_1

    .line 41
    sget-object v1, Landroidx/compose/ui/text/font/v0;->b:Landroidx/compose/ui/text/font/v0$a;

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/text/font/v0;->g()Landroidx/compose/ui/text/font/v0;

    .line 49
    move-result-object v1

    .line 50
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->r()Landroidx/compose/ui/text/font/q0;

    .line 53
    move-result-object v3

    .line 54
    if-eqz v3, :cond_2

    .line 56
    invoke-virtual {v3}, Landroidx/compose/ui/text/font/q0;->j()I

    .line 59
    move-result v3

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    sget-object v3, Landroidx/compose/ui/text/font/q0;->b:Landroidx/compose/ui/text/font/q0$a;

    .line 63
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/ui/text/font/q0;->b()I

    .line 69
    move-result v3

    .line 70
    :goto_0
    new-instance v6, Landroid/text/style/StyleSpan;

    .line 72
    invoke-static {v1, v3}, Landroidx/compose/ui/text/font/j;->c(Landroidx/compose/ui/text/font/v0;I)I

    .line 75
    move-result v1

    .line 76
    invoke-direct {v6, v1}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 79
    invoke-virtual {p0, v6, p2, v5, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 82
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->o()Landroidx/compose/ui/text/font/y;

    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_6

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->o()Landroidx/compose/ui/text/font/y;

    .line 91
    move-result-object v1

    .line 92
    instance-of v1, v1, Landroidx/compose/ui/text/font/z0;

    .line 94
    if-eqz v1, :cond_4

    .line 96
    new-instance v1, Landroid/text/style/TypefaceSpan;

    .line 98
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->o()Landroidx/compose/ui/text/font/y;

    .line 101
    move-result-object v3

    .line 102
    check-cast v3, Landroidx/compose/ui/text/font/z0;

    .line 104
    invoke-virtual {v3}, Landroidx/compose/ui/text/font/z0;->n()Ljava/lang/String;

    .line 107
    move-result-object v3

    .line 108
    invoke-direct {v1, v3}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 111
    invoke-virtual {p0, v1, p2, v5, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 114
    goto :goto_3

    .line 115
    :cond_4
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 117
    const/16 v3, 0x1c

    .line 119
    if-lt v1, v3, :cond_6

    .line 121
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->o()Landroidx/compose/ui/text/font/y;

    .line 124
    move-result-object v7

    .line 125
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->s()Landroidx/compose/ui/text/font/r0;

    .line 128
    move-result-object v1

    .line 129
    if-eqz v1, :cond_5

    .line 131
    invoke-virtual {v1}, Landroidx/compose/ui/text/font/r0;->n()I

    .line 134
    move-result v1

    .line 135
    :goto_1
    move v10, v1

    .line 136
    goto :goto_2

    .line 137
    :cond_5
    sget-object v1, Landroidx/compose/ui/text/font/r0;->b:Landroidx/compose/ui/text/font/r0$a;

    .line 139
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    invoke-static {}, Landroidx/compose/ui/text/font/r0;->a()I

    .line 145
    move-result v1

    .line 146
    goto :goto_1

    .line 147
    :goto_2
    const/4 v8, 0x0

    .line 148
    const/4 v9, 0x0

    .line 149
    const/4 v11, 0x6

    .line 150
    const/4 v12, 0x0

    .line 151
    move-object/from16 v6, p5

    .line 153
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/text/font/y$b;->c(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;IIILjava/lang/Object;)Landroidx/compose/runtime/d9;

    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 160
    move-result-object v1

    .line 161
    const-string v3, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 163
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    check-cast v1, Landroid/graphics/Typeface;

    .line 168
    sget-object v3, Landroidx/compose/ui/text/platform/t;->a:Landroidx/compose/ui/text/platform/t;

    .line 170
    invoke-virtual {v3, v1}, Landroidx/compose/ui/text/platform/t;->a(Landroid/graphics/Typeface;)Landroid/text/style/TypefaceSpan;

    .line 173
    move-result-object v1

    .line 174
    invoke-virtual {p0, v1, p2, v5, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 177
    :cond_6
    :goto_3
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->y()Landroidx/compose/ui/text/style/n;

    .line 180
    move-result-object v1

    .line 181
    if-eqz v1, :cond_8

    .line 183
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->y()Landroidx/compose/ui/text/style/n;

    .line 186
    move-result-object v1

    .line 187
    sget-object v3, Landroidx/compose/ui/text/style/n;->b:Landroidx/compose/ui/text/style/n$a;

    .line 189
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    invoke-static {}, Landroidx/compose/ui/text/style/n;->c()Landroidx/compose/ui/text/style/n;

    .line 195
    move-result-object v3

    .line 196
    invoke-virtual {v1, v3}, Landroidx/compose/ui/text/style/n;->d(Landroidx/compose/ui/text/style/n;)Z

    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_7

    .line 202
    new-instance v1, Landroid/text/style/UnderlineSpan;

    .line 204
    invoke-direct {v1}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 207
    invoke-virtual {p0, v1, p2, v5, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 210
    :cond_7
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->y()Landroidx/compose/ui/text/style/n;

    .line 213
    move-result-object v1

    .line 214
    invoke-static {}, Landroidx/compose/ui/text/style/n;->a()Landroidx/compose/ui/text/style/n;

    .line 217
    move-result-object v3

    .line 218
    invoke-virtual {v1, v3}, Landroidx/compose/ui/text/style/n;->d(Landroidx/compose/ui/text/style/n;)Z

    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_8

    .line 224
    new-instance v1, Landroid/text/style/StrikethroughSpan;

    .line 226
    invoke-direct {v1}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 229
    invoke-virtual {p0, v1, p2, v5, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 232
    :cond_8
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->A()Landroidx/compose/ui/text/style/u;

    .line 235
    move-result-object v1

    .line 236
    if-eqz v1, :cond_9

    .line 238
    new-instance v1, Landroid/text/style/ScaleXSpan;

    .line 240
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->A()Landroidx/compose/ui/text/style/u;

    .line 243
    move-result-object v3

    .line 244
    invoke-virtual {v3}, Landroidx/compose/ui/text/style/u;->d()F

    .line 247
    move-result v3

    .line 248
    invoke-direct {v1, v3}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    .line 251
    invoke-virtual {p0, v1, p2, v5, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 254
    :cond_9
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->v()La1/e;

    .line 257
    move-result-object v1

    .line 258
    invoke-static {p0, v1, p2, v5}, Lb1/d;->w(Landroid/text/Spannable;La1/e;II)V

    .line 261
    invoke-virtual {p1}, Landroidx/compose/ui/text/z3;->j()J

    .line 264
    move-result-wide v1

    .line 265
    invoke-static {p0, v1, v2, p2, v5}, Lb1/d;->j(Landroid/text/Spannable;JII)V

    .line 268
    return-void
.end method

.method public static final b(Landroidx/compose/ui/text/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/platform/e0;)Landroid/text/SpannableString;
    .locals 35
    .param p0    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/platform/e0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/compose/ui/text/z;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    new-instance v2, Landroid/text/SpannableString;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 10
    move-result-object v3

    .line 11
    invoke-direct {v2, v3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->j()Ljava/util/List;

    .line 17
    move-result-object v8

    .line 18
    const/4 v9, 0x0

    .line 19
    if-eqz v8, :cond_0

    .line 21
    move-object v3, v8

    .line 22
    check-cast v3, Ljava/util/Collection;

    .line 24
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 27
    move-result v10

    .line 28
    move v11, v9

    .line 29
    :goto_0
    if-ge v11, v10, :cond_0

    .line 31
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroidx/compose/ui/text/f$e;

    .line 37
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->a()Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    move-object v12, v4

    .line 42
    check-cast v12, Landroidx/compose/ui/text/z3;

    .line 44
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->b()I

    .line 47
    move-result v4

    .line 48
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->c()I

    .line 51
    move-result v5

    .line 52
    const v33, 0xffdf

    .line 55
    const/16 v34, 0x0

    .line 57
    const-wide/16 v13, 0x0

    .line 59
    const-wide/16 v15, 0x0

    .line 61
    const/16 v17, 0x0

    .line 63
    const/16 v18, 0x0

    .line 65
    const/16 v19, 0x0

    .line 67
    const/16 v20, 0x0

    .line 69
    const/16 v21, 0x0

    .line 71
    const-wide/16 v22, 0x0

    .line 73
    const/16 v24, 0x0

    .line 75
    const/16 v25, 0x0

    .line 77
    const/16 v26, 0x0

    .line 79
    const-wide/16 v27, 0x0

    .line 81
    const/16 v29, 0x0

    .line 83
    const/16 v30, 0x0

    .line 85
    const/16 v31, 0x0

    .line 87
    const/16 v32, 0x0

    .line 89
    invoke-static/range {v12 .. v34}, Landroidx/compose/ui/text/z3;->d(Landroidx/compose/ui/text/z3;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;ILjava/lang/Object;)Landroidx/compose/ui/text/z3;

    .line 92
    move-result-object v3

    .line 93
    move-object/from16 v6, p1

    .line 95
    move-object/from16 v7, p2

    .line 97
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/text/platform/a;->a(Landroid/text/SpannableString;Landroidx/compose/ui/text/z3;IILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 100
    add-int/lit8 v11, v11, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 106
    move-result v3

    .line 107
    invoke-virtual {v0, v9, v3}, Landroidx/compose/ui/text/f;->n(II)Ljava/util/List;

    .line 110
    move-result-object v3

    .line 111
    move-object v4, v3

    .line 112
    check-cast v4, Ljava/util/Collection;

    .line 114
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 117
    move-result v4

    .line 118
    move v5, v9

    .line 119
    :goto_1
    const/16 v6, 0x21

    .line 121
    if-ge v5, v4, :cond_1

    .line 123
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 126
    move-result-object v7

    .line 127
    check-cast v7, Landroidx/compose/ui/text/f$e;

    .line 129
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->a()Ljava/lang/Object;

    .line 132
    move-result-object v8

    .line 133
    check-cast v8, Landroidx/compose/ui/text/x4;

    .line 135
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->b()I

    .line 138
    move-result v10

    .line 139
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->c()I

    .line 142
    move-result v7

    .line 143
    invoke-static {v8}, Lb1/f;->a(Landroidx/compose/ui/text/x4;)Landroid/text/style/TtsSpan;

    .line 146
    move-result-object v8

    .line 147
    invoke-virtual {v2, v8, v10, v7, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 150
    add-int/lit8 v5, v5, 0x1

    .line 152
    goto :goto_1

    .line 153
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 156
    move-result v3

    .line 157
    invoke-virtual {v0, v9, v3}, Landroidx/compose/ui/text/f;->o(II)Ljava/util/List;

    .line 160
    move-result-object v3

    .line 161
    move-object v4, v3

    .line 162
    check-cast v4, Ljava/util/Collection;

    .line 164
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 167
    move-result v4

    .line 168
    move v5, v9

    .line 169
    :goto_2
    if-ge v5, v4, :cond_2

    .line 171
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 174
    move-result-object v7

    .line 175
    check-cast v7, Landroidx/compose/ui/text/f$e;

    .line 177
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->a()Ljava/lang/Object;

    .line 180
    move-result-object v8

    .line 181
    check-cast v8, Landroidx/compose/ui/text/y4;

    .line 183
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->b()I

    .line 186
    move-result v10

    .line 187
    invoke-virtual {v7}, Landroidx/compose/ui/text/f$e;->c()I

    .line 190
    move-result v7

    .line 191
    invoke-virtual {v1, v8}, Landroidx/compose/ui/text/platform/e0;->c(Landroidx/compose/ui/text/y4;)Landroid/text/style/URLSpan;

    .line 194
    move-result-object v8

    .line 195
    invoke-virtual {v2, v8, v10, v7, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 198
    add-int/lit8 v5, v5, 0x1

    .line 200
    goto :goto_2

    .line 201
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 204
    move-result v3

    .line 205
    invoke-virtual {v0, v9, v3}, Landroidx/compose/ui/text/f;->f(II)Ljava/util/List;

    .line 208
    move-result-object v0

    .line 209
    move-object v3, v0

    .line 210
    check-cast v3, Ljava/util/Collection;

    .line 212
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 215
    move-result v3

    .line 216
    :goto_3
    if-ge v9, v3, :cond_5

    .line 218
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    move-result-object v4

    .line 222
    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 224
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 227
    move-result v5

    .line 228
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 231
    move-result v7

    .line 232
    if-eq v5, v7, :cond_4

    .line 234
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 237
    move-result-object v5

    .line 238
    check-cast v5, Landroidx/compose/ui/text/c0;

    .line 240
    instance-of v7, v5, Landroidx/compose/ui/text/c0$b;

    .line 242
    if-eqz v7, :cond_3

    .line 244
    check-cast v5, Landroidx/compose/ui/text/c0$b;

    .line 246
    invoke-virtual {v5}, Landroidx/compose/ui/text/c0$b;->a()Landroidx/compose/ui/text/d0;

    .line 249
    move-result-object v5

    .line 250
    if-nez v5, :cond_3

    .line 252
    invoke-static {v4}, Landroidx/compose/ui/text/platform/a;->c(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;

    .line 255
    move-result-object v5

    .line 256
    invoke-virtual {v1, v5}, Landroidx/compose/ui/text/platform/e0;->b(Landroidx/compose/ui/text/f$e;)Landroid/text/style/URLSpan;

    .line 259
    move-result-object v5

    .line 260
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 263
    move-result v7

    .line 264
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 267
    move-result v4

    .line 268
    invoke-virtual {v2, v5, v7, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 271
    goto :goto_4

    .line 272
    :cond_3
    invoke-virtual {v1, v4}, Landroidx/compose/ui/text/platform/e0;->a(Landroidx/compose/ui/text/f$e;)Landroid/text/style/ClickableSpan;

    .line 275
    move-result-object v5

    .line 276
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 279
    move-result v7

    .line 280
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 283
    move-result v4

    .line 284
    invoke-virtual {v2, v5, v7, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 287
    :cond_4
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 289
    goto :goto_3

    .line 290
    :cond_5
    return-object v2
.end method

.method private static final c(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/c0;",
            ">;)",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/c0$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$e;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"

    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    check-cast v1, Landroidx/compose/ui/text/c0$b;

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->i()I

    .line 17
    move-result v2

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$e;->g()I

    .line 21
    move-result p0

    .line 22
    invoke-direct {v0, v1, v2, p0}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 25
    return-object v0
.end method
