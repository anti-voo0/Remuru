.class public final Landroidx/compose/ui/text/platform/f;
.super Ljava/lang/Object;
.source "AndroidParagraphHelper.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidParagraphHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,145:1\n252#2:146\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n*L\n79#1:146\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\u0008\u0004\n\u0002\u0008\u0004*\u0001\u001c\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00080\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\u000c2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "",
        "text",
        "",
        "contextFontSize",
        "Landroidx/compose/ui/text/v4;",
        "contextTextStyle",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "annotations",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/Function4;",
        "Landroidx/compose/ui/text/font/y;",
        "Landroidx/compose/ui/text/font/v0;",
        "Landroidx/compose/ui/text/font/q0;",
        "Landroidx/compose/ui/text/font/r0;",
        "Landroid/graphics/Typeface;",
        "resolveTypeface",
        "",
        "useEmojiCompat",
        "",
        "a",
        "(Ljava/lang/String;FLandroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;",
        "b",
        "(Landroidx/compose/ui/text/v4;)Z",
        "androidx/compose/ui/text/platform/f$a",
        "Landroidx/compose/ui/text/platform/f$a;",
        "NoopSpan",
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
        "SMAP\nAndroidParagraphHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,145:1\n252#2:146\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n*L\n79#1:146\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/ui/text/platform/f$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/platform/f$a;

    .line 3
    invoke-direct {v0}, Landroid/text/style/CharacterStyle;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/platform/f;->a:Landroidx/compose/ui/text/platform/f$a;

    .line 8
    return-void
.end method

.method public static final a(Ljava/lang/String;FLandroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;
    .locals 7
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "F",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/ui/text/font/y;",
            "-",
            "Landroidx/compose/ui/text/font/v0;",
            "-",
            "Landroidx/compose/ui/text/font/q0;",
            "-",
            "Landroidx/compose/ui/text/font/r0;",
            "+",
            "Landroid/graphics/Typeface;",
            ">;Z)",
            "Ljava/lang/CharSequence;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p7, :cond_3

    .line 4
    invoke-static {}, Landroidx/emoji2/text/g;->q()Z

    .line 7
    move-result p7

    .line 8
    if-eqz p7, :cond_3

    .line 10
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->M()Landroidx/compose/ui/text/b1;

    .line 13
    move-result-object p7

    .line 14
    if-eqz p7, :cond_0

    .line 16
    invoke-virtual {p7}, Landroidx/compose/ui/text/b1;->a()Landroidx/compose/ui/text/y0;

    .line 19
    move-result-object p7

    .line 20
    if-eqz p7, :cond_0

    .line 22
    invoke-virtual {p7}, Landroidx/compose/ui/text/y0;->b()I

    .line 25
    move-result p7

    .line 26
    invoke-static {p7}, Landroidx/compose/ui/text/w;->d(I)Landroidx/compose/ui/text/w;

    .line 29
    move-result-object p7

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p7, 0x0

    .line 32
    :goto_0
    sget-object v1, Landroidx/compose/ui/text/w;->b:Landroidx/compose/ui/text/w$a;

    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/text/w;->a()I

    .line 40
    move-result v1

    .line 41
    if-nez p7, :cond_1

    .line 43
    move v6, v0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    invoke-virtual {p7}, Landroidx/compose/ui/text/w;->j()I

    .line 48
    move-result p7

    .line 49
    if-ne p7, v1, :cond_2

    .line 51
    const/4 p7, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move p7, v0

    .line 54
    :goto_1
    move v6, p7

    .line 55
    :goto_2
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 62
    move-result v4

    .line 63
    const v5, 0x7fffffff

    .line 66
    const/4 v3, 0x0

    .line 67
    move-object v2, p0

    .line 68
    invoke-virtual/range {v1 .. v6}, Landroidx/emoji2/text/g;->A(Ljava/lang/CharSequence;IIII)Ljava/lang/CharSequence;

    .line 71
    move-result-object p0

    .line 72
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    move-object v2, p0

    .line 77
    move-object p0, v2

    .line 78
    :goto_3
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 81
    move-result p7

    .line 82
    if-eqz p7, :cond_4

    .line 84
    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    .line 87
    move-result p7

    .line 88
    if-eqz p7, :cond_4

    .line 90
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->X()Landroidx/compose/ui/text/style/w;

    .line 93
    move-result-object p7

    .line 94
    sget-object v1, Landroidx/compose/ui/text/style/w;->c:Landroidx/compose/ui/text/style/w$a;

    .line 96
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-static {}, Landroidx/compose/ui/text/style/w;->a()Landroidx/compose/ui/text/style/w;

    .line 102
    move-result-object v1

    .line 103
    invoke-static {p7, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    move-result p7

    .line 107
    if-eqz p7, :cond_4

    .line 109
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->I()J

    .line 112
    move-result-wide v3

    .line 113
    const-wide v5, 0xff00000000L

    .line 118
    and-long/2addr v3, v5

    .line 119
    const-wide/16 v5, 0x0

    .line 121
    cmp-long p7, v3, v5

    .line 123
    if-nez p7, :cond_4

    .line 125
    return-object p0

    .line 126
    :cond_4
    instance-of p7, p0, Landroid/text/Spannable;

    .line 128
    if-eqz p7, :cond_5

    .line 130
    check-cast p0, Landroid/text/Spannable;

    .line 132
    move-object v1, p0

    .line 133
    goto :goto_4

    .line 134
    :cond_5
    new-instance p7, Landroid/text/SpannableString;

    .line 136
    invoke-direct {p7, p0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 139
    move-object v1, p7

    .line 140
    :goto_4
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->S()Landroidx/compose/ui/text/style/n;

    .line 143
    move-result-object p0

    .line 144
    sget-object p7, Landroidx/compose/ui/text/style/n;->b:Landroidx/compose/ui/text/style/n$a;

    .line 146
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    invoke-static {}, Landroidx/compose/ui/text/style/n;->c()Landroidx/compose/ui/text/style/n;

    .line 152
    move-result-object p7

    .line 153
    invoke-static {p0, p7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_6

    .line 159
    sget-object p0, Landroidx/compose/ui/text/platform/f;->a:Landroidx/compose/ui/text/platform/f$a;

    .line 161
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 164
    move-result p7

    .line 165
    invoke-static {v1, p0, v0, p7}, Lb1/d;->y(Landroid/text/Spannable;Ljava/lang/Object;II)V

    .line 168
    :cond_6
    invoke-static {p2}, Landroidx/compose/ui/text/platform/f;->b(Landroidx/compose/ui/text/v4;)Z

    .line 171
    move-result p0

    .line 172
    if-eqz p0, :cond_7

    .line 174
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->J()Landroidx/compose/ui/text/style/j;

    .line 177
    move-result-object p0

    .line 178
    if-nez p0, :cond_7

    .line 180
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->I()J

    .line 183
    move-result-wide v2

    .line 184
    invoke-static {v1, v2, v3, p1, p5}, Lb1/d;->v(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/e;)V

    .line 187
    move v4, p1

    .line 188
    move-object v5, p5

    .line 189
    goto :goto_5

    .line 190
    :cond_7
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->J()Landroidx/compose/ui/text/style/j;

    .line 193
    move-result-object p0

    .line 194
    if-nez p0, :cond_8

    .line 196
    sget-object p0, Landroidx/compose/ui/text/style/j;->d:Landroidx/compose/ui/text/style/j$b;

    .line 198
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    invoke-static {}, Landroidx/compose/ui/text/style/j;->a()Landroidx/compose/ui/text/style/j;

    .line 204
    move-result-object p0

    .line 205
    :cond_8
    move-object v6, p0

    .line 206
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->I()J

    .line 209
    move-result-wide v2

    .line 210
    move v4, p1

    .line 211
    move-object v5, p5

    .line 212
    invoke-static/range {v1 .. v6}, Lb1/d;->u(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/style/j;)V

    .line 215
    :goto_5
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->X()Landroidx/compose/ui/text/style/w;

    .line 218
    move-result-object p0

    .line 219
    invoke-static {v1, p0, v4, v5}, Lb1/d;->C(Landroid/text/Spannable;Landroidx/compose/ui/text/style/w;FLandroidx/compose/ui/unit/e;)V

    .line 222
    invoke-static {v1, p2, p3, v5, p6}, Lb1/d;->A(Landroid/text/Spannable;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function4;)V

    .line 225
    invoke-virtual {p2}, Landroidx/compose/ui/text/v4;->X()Landroidx/compose/ui/text/style/w;

    .line 228
    move-result-object p0

    .line 229
    invoke-static {v1, p3, v4, v5, p0}, Lb1/d;->m(Landroid/text/Spannable;Ljava/util/List;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/style/w;)V

    .line 232
    invoke-static {v1, p4, v5}, Lb1/b;->f(Landroid/text/Spannable;Ljava/util/List;Landroidx/compose/ui/unit/e;)V

    .line 235
    return-object v1
.end method

.method public static final b(Landroidx/compose/ui/text/v4;)Z
    .locals 0
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->M()Landroidx/compose/ui/text/b1;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/text/b1;->a()Landroidx/compose/ui/text/y0;

    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/text/y0;->c()Z

    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method
