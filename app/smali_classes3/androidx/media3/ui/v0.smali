.class final Landroidx/media3/ui/v0;
.super Ljava/lang/Object;
.source "SpannedToHtmlConverter.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/ui/v0$b;,
        Landroidx/media3/ui/v0$d;,
        Landroidx/media3/ui/v0$c;
    }
.end annotation


# static fields
.field private static final a:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "(&#13;)?&#10;"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/ui/v0;->a:Ljava/util/regex/Pattern;

    .line 9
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

.method public static a(Ljava/lang/CharSequence;F)Landroidx/media3/ui/v0$b;
    .locals 8
    .param p0    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    new-instance p0, Landroidx/media3/ui/v0$b;

    .line 6
    const-string p1, ""

    .line 8
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 11
    move-result-object v1

    .line 12
    invoke-direct {p0, p1, v1, v0}, Landroidx/media3/ui/v0$b;-><init>(Ljava/lang/String;Ljava/util/Map;Landroidx/media3/ui/v0$a;)V

    .line 15
    return-object p0

    .line 16
    :cond_0
    instance-of v1, p0, Landroid/text/Spanned;

    .line 18
    if-nez v1, :cond_1

    .line 20
    new-instance p1, Landroidx/media3/ui/v0$b;

    .line 22
    invoke-static {p0}, Landroidx/media3/ui/v0;->b(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 29
    move-result-object v1

    .line 30
    invoke-direct {p1, p0, v1, v0}, Landroidx/media3/ui/v0$b;-><init>(Ljava/lang/String;Ljava/util/Map;Landroidx/media3/ui/v0$a;)V

    .line 33
    return-object p1

    .line 34
    :cond_1
    check-cast p0, Landroid/text/Spanned;

    .line 36
    new-instance v1, Ljava/util/HashSet;

    .line 38
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 41
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 44
    move-result v2

    .line 45
    const-class v3, Landroid/text/style/BackgroundColorSpan;

    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-interface {p0, v4, v2, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, [Landroid/text/style/BackgroundColorSpan;

    .line 54
    array-length v3, v2

    .line 55
    move v5, v4

    .line 56
    :goto_0
    if-ge v5, v3, :cond_2

    .line 58
    aget-object v6, v2, v5

    .line 60
    invoke-virtual {v6}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    .line 63
    move-result v6

    .line 64
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 71
    add-int/lit8 v5, v5, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    new-instance v2, Ljava/util/HashMap;

    .line 76
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 79
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 82
    move-result-object v1

    .line 83
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_3

    .line 89
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ljava/lang/Integer;

    .line 95
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 98
    move-result v3

    .line 99
    const-string v5, "bg_"

    .line 101
    invoke-static {v5, v3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 104
    move-result-object v5

    .line 105
    invoke-static {v5}, Landroidx/media3/ui/i;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    move-result-object v5

    .line 109
    invoke-static {v3}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 112
    move-result-object v3

    .line 113
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 116
    move-result-object v3

    .line 117
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 119
    const-string v7, "background-color:%s;"

    .line 121
    invoke-static {v6, v7, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    goto :goto_1

    .line 129
    :cond_3
    invoke-static {p0, p1}, Landroidx/media3/ui/v0;->c(Landroid/text/Spanned;F)Landroid/util/SparseArray;

    .line 132
    move-result-object p1

    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 135
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 138
    move-result v3

    .line 139
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 142
    move v3, v4

    .line 143
    :goto_2
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 146
    move-result v5

    .line 147
    if-ge v4, v5, :cond_6

    .line 149
    invoke-virtual {p1, v4}, Landroid/util/SparseArray;->keyAt(I)I

    .line 152
    move-result v5

    .line 153
    invoke-interface {p0, v3, v5}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 156
    move-result-object v3

    .line 157
    invoke-static {v3}, Landroidx/media3/ui/v0;->b(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    invoke-virtual {p1, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 167
    move-result-object v3

    .line 168
    check-cast v3, Landroidx/media3/ui/v0$d;

    .line 170
    invoke-static {v3}, Landroidx/media3/ui/v0$d;->a(Landroidx/media3/ui/v0$d;)Ljava/util/List;

    .line 173
    move-result-object v6

    .line 174
    invoke-static {}, Landroidx/media3/ui/v0$c;->c()Ljava/util/Comparator;

    .line 177
    move-result-object v7

    .line 178
    invoke-static {v6, v7}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 181
    invoke-static {v3}, Landroidx/media3/ui/v0$d;->a(Landroidx/media3/ui/v0$d;)Ljava/util/List;

    .line 184
    move-result-object v6

    .line 185
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 188
    move-result-object v6

    .line 189
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    move-result v7

    .line 193
    if-eqz v7, :cond_4

    .line 195
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    move-result-object v7

    .line 199
    check-cast v7, Landroidx/media3/ui/v0$c;

    .line 201
    iget-object v7, v7, Landroidx/media3/ui/v0$c;->d:Ljava/lang/String;

    .line 203
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    goto :goto_3

    .line 207
    :cond_4
    invoke-static {v3}, Landroidx/media3/ui/v0$d;->b(Landroidx/media3/ui/v0$d;)Ljava/util/List;

    .line 210
    move-result-object v6

    .line 211
    invoke-static {}, Landroidx/media3/ui/v0$c;->d()Ljava/util/Comparator;

    .line 214
    move-result-object v7

    .line 215
    invoke-static {v6, v7}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 218
    invoke-static {v3}, Landroidx/media3/ui/v0$d;->b(Landroidx/media3/ui/v0$d;)Ljava/util/List;

    .line 221
    move-result-object v3

    .line 222
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 225
    move-result-object v3

    .line 226
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    move-result v6

    .line 230
    if-eqz v6, :cond_5

    .line 232
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 235
    move-result-object v6

    .line 236
    check-cast v6, Landroidx/media3/ui/v0$c;

    .line 238
    iget-object v6, v6, Landroidx/media3/ui/v0$c;->c:Ljava/lang/String;

    .line 240
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    goto :goto_4

    .line 244
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 246
    move v3, v5

    .line 247
    goto :goto_2

    .line 248
    :cond_6
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 251
    move-result p1

    .line 252
    invoke-interface {p0, v3, p1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 255
    move-result-object p0

    .line 256
    invoke-static {p0}, Landroidx/media3/ui/v0;->b(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 259
    move-result-object p0

    .line 260
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    new-instance p0, Landroidx/media3/ui/v0$b;

    .line 265
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    move-result-object p1

    .line 269
    invoke-direct {p0, p1, v2, v0}, Landroidx/media3/ui/v0$b;-><init>(Ljava/lang/String;Ljava/util/Map;Landroidx/media3/ui/v0$a;)V

    .line 272
    return-object p0
.end method

.method private static b(Ljava/lang/CharSequence;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroid/text/Html;->escapeHtml(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/media3/ui/v0;->a:Ljava/util/regex/Pattern;

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 10
    move-result-object p0

    .line 11
    const-string v0, "<br>"

    .line 13
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static c(Landroid/text/Spanned;F)Landroid/util/SparseArray;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/text/Spanned;",
            "F)",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/ui/v0$d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 6
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 9
    move-result v1

    .line 10
    const-class v2, Ljava/lang/Object;

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-interface {p0, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    array-length v2, v1

    .line 18
    :goto_0
    if-ge v3, v2, :cond_1

    .line 20
    aget-object v4, v1, v3

    .line 22
    invoke-static {v4, p1}, Landroidx/media3/ui/v0;->e(Ljava/lang/Object;F)Ljava/lang/String;

    .line 25
    move-result-object v8

    .line 26
    invoke-static {v4}, Landroidx/media3/ui/v0;->d(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    move-result-object v9

    .line 30
    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 33
    move-result v6

    .line 34
    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 37
    move-result v7

    .line 38
    if-eqz v8, :cond_0

    .line 40
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    new-instance v5, Landroidx/media3/ui/v0$c;

    .line 45
    const/4 v10, 0x0

    .line 46
    invoke-direct/range {v5 .. v10}, Landroidx/media3/ui/v0$c;-><init>(IILjava/lang/String;Ljava/lang/String;Landroidx/media3/ui/v0$a;)V

    .line 49
    invoke-static {v0, v6}, Landroidx/media3/ui/v0;->f(Landroid/util/SparseArray;I)Landroidx/media3/ui/v0$d;

    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4}, Landroidx/media3/ui/v0$d;->b(Landroidx/media3/ui/v0$d;)Ljava/util/List;

    .line 56
    move-result-object v4

    .line 57
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    invoke-static {v0, v7}, Landroidx/media3/ui/v0;->f(Landroid/util/SparseArray;I)Landroidx/media3/ui/v0$d;

    .line 63
    move-result-object v4

    .line 64
    invoke-static {v4}, Landroidx/media3/ui/v0$d;->a(Landroidx/media3/ui/v0$d;)Ljava/util/List;

    .line 67
    move-result-object v4

    .line 68
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    return-object v0
.end method

.method private static d(Ljava/lang/Object;)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroid/text/style/StrikethroughSpan;

    .line 3
    const-string v1, "</span>"

    .line 5
    if-nez v0, :cond_9

    .line 7
    instance-of v0, p0, Landroid/text/style/ForegroundColorSpan;

    .line 9
    if-nez v0, :cond_9

    .line 11
    instance-of v0, p0, Landroid/text/style/BackgroundColorSpan;

    .line 13
    if-nez v0, :cond_9

    .line 15
    instance-of v0, p0, Landroidx/media3/common/text/g;

    .line 17
    if-nez v0, :cond_9

    .line 19
    instance-of v0, p0, Landroid/text/style/AbsoluteSizeSpan;

    .line 21
    if-nez v0, :cond_9

    .line 23
    instance-of v0, p0, Landroid/text/style/RelativeSizeSpan;

    .line 25
    if-nez v0, :cond_9

    .line 27
    instance-of v0, p0, Landroidx/media3/common/text/l;

    .line 29
    if-eqz v0, :cond_0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    instance-of v0, p0, Landroid/text/style/TypefaceSpan;

    .line 34
    const/4 v2, 0x0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    check-cast p0, Landroid/text/style/TypefaceSpan;

    .line 39
    invoke-virtual {p0}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_1

    .line 45
    return-object v1

    .line 46
    :cond_1
    return-object v2

    .line 47
    :cond_2
    instance-of v0, p0, Landroid/text/style/StyleSpan;

    .line 49
    if-eqz v0, :cond_6

    .line 51
    check-cast p0, Landroid/text/style/StyleSpan;

    .line 53
    invoke-virtual {p0}, Landroid/text/style/StyleSpan;->getStyle()I

    .line 56
    move-result p0

    .line 57
    const/4 v0, 0x1

    .line 58
    if-eq p0, v0, :cond_5

    .line 60
    const/4 v0, 0x2

    .line 61
    if-eq p0, v0, :cond_4

    .line 63
    const/4 v0, 0x3

    .line 64
    if-eq p0, v0, :cond_3

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const-string p0, "</i></b>"

    .line 69
    return-object p0

    .line 70
    :cond_4
    const-string p0, "</i>"

    .line 72
    return-object p0

    .line 73
    :cond_5
    const-string p0, "</b>"

    .line 75
    return-object p0

    .line 76
    :cond_6
    instance-of v0, p0, Landroidx/media3/common/text/i;

    .line 78
    if-eqz v0, :cond_7

    .line 80
    check-cast p0, Landroidx/media3/common/text/i;

    .line 82
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    const-string v1, "<rt>"

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    iget-object p0, p0, Landroidx/media3/common/text/i;->a:Ljava/lang/String;

    .line 91
    invoke-static {p0}, Landroidx/media3/ui/v0;->b(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 94
    move-result-object p0

    .line 95
    const-string v1, "</rt></ruby>"

    .line 97
    invoke-static {v0, p0, v1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :cond_7
    instance-of p0, p0, Landroid/text/style/UnderlineSpan;

    .line 104
    if-eqz p0, :cond_8

    .line 106
    const-string p0, "</u>"

    .line 108
    return-object p0

    .line 109
    :cond_8
    :goto_0
    return-object v2

    .line 110
    :cond_9
    :goto_1
    return-object v1
.end method

.method private static e(Ljava/lang/Object;F)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroid/text/style/StrikethroughSpan;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string p0, "<span style=\'text-decoration:line-through;\'>"

    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Landroid/text/style/ForegroundColorSpan;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    check-cast p0, Landroid/text/style/ForegroundColorSpan;

    .line 14
    invoke-virtual {p0}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 25
    move-result-object p0

    .line 26
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 28
    const-string v0, "<span style=\'color:%s;\'>"

    .line 30
    invoke-static {p1, v0, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_1
    instance-of v0, p0, Landroid/text/style/BackgroundColorSpan;

    .line 37
    if-eqz v0, :cond_2

    .line 39
    check-cast p0, Landroid/text/style/BackgroundColorSpan;

    .line 41
    invoke-virtual {p0}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object p0

    .line 49
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 52
    move-result-object p0

    .line 53
    const-string p1, "<span class=\'bg_%s\'>"

    .line 55
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_2
    instance-of v0, p0, Landroidx/media3/common/text/g;

    .line 62
    if-eqz v0, :cond_3

    .line 64
    const-string p0, "<span style=\'text-combine-upright:all;\'>"

    .line 66
    return-object p0

    .line 67
    :cond_3
    instance-of v0, p0, Landroid/text/style/AbsoluteSizeSpan;

    .line 69
    if-eqz v0, :cond_5

    .line 71
    check-cast p0, Landroid/text/style/AbsoluteSizeSpan;

    .line 73
    invoke-virtual {p0}, Landroid/text/style/AbsoluteSizeSpan;->getDip()Z

    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_4

    .line 79
    invoke-virtual {p0}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    .line 82
    move-result p0

    .line 83
    int-to-float p0, p0

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    invoke-virtual {p0}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    .line 88
    move-result p0

    .line 89
    int-to-float p0, p0

    .line 90
    div-float/2addr p0, p1

    .line 91
    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 94
    move-result-object p0

    .line 95
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 98
    move-result-object p0

    .line 99
    const-string p1, "<span style=\'font-size:%.2fpx;\'>"

    .line 101
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :cond_5
    instance-of p1, p0, Landroid/text/style/RelativeSizeSpan;

    .line 108
    if-eqz p1, :cond_6

    .line 110
    check-cast p0, Landroid/text/style/RelativeSizeSpan;

    .line 112
    invoke-virtual {p0}, Landroid/text/style/RelativeSizeSpan;->getSizeChange()F

    .line 115
    move-result p0

    .line 116
    const/high16 p1, 0x42c80000    # 100.0f

    .line 118
    mul-float/2addr p0, p1

    .line 119
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 122
    move-result-object p0

    .line 123
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 126
    move-result-object p0

    .line 127
    const-string p1, "<span style=\'font-size:%.2f%%;\'>"

    .line 129
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :cond_6
    instance-of p1, p0, Landroid/text/style/TypefaceSpan;

    .line 136
    const/4 v0, 0x0

    .line 137
    if-eqz p1, :cond_8

    .line 139
    check-cast p0, Landroid/text/style/TypefaceSpan;

    .line 141
    invoke-virtual {p0}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 144
    move-result-object p0

    .line 145
    if-eqz p0, :cond_7

    .line 147
    const-string p1, "<span style=\'font-family:\"%s\";\'>"

    .line 149
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 152
    move-result-object p0

    .line 153
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :cond_7
    return-object v0

    .line 159
    :cond_8
    instance-of p1, p0, Landroid/text/style/StyleSpan;

    .line 161
    const/4 v1, 0x2

    .line 162
    const/4 v2, 0x1

    .line 163
    if-eqz p1, :cond_c

    .line 165
    check-cast p0, Landroid/text/style/StyleSpan;

    .line 167
    invoke-virtual {p0}, Landroid/text/style/StyleSpan;->getStyle()I

    .line 170
    move-result p0

    .line 171
    if-eq p0, v2, :cond_b

    .line 173
    if-eq p0, v1, :cond_a

    .line 175
    const/4 p1, 0x3

    .line 176
    if-eq p0, p1, :cond_9

    .line 178
    return-object v0

    .line 179
    :cond_9
    const-string p0, "<b><i>"

    .line 181
    return-object p0

    .line 182
    :cond_a
    const-string p0, "<i>"

    .line 184
    return-object p0

    .line 185
    :cond_b
    const-string p0, "<b>"

    .line 187
    return-object p0

    .line 188
    :cond_c
    instance-of p1, p0, Landroidx/media3/common/text/i;

    .line 190
    if-eqz p1, :cond_10

    .line 192
    check-cast p0, Landroidx/media3/common/text/i;

    .line 194
    iget p0, p0, Landroidx/media3/common/text/i;->b:I

    .line 196
    const/4 p1, -0x1

    .line 197
    if-eq p0, p1, :cond_f

    .line 199
    if-eq p0, v2, :cond_e

    .line 201
    if-eq p0, v1, :cond_d

    .line 203
    return-object v0

    .line 204
    :cond_d
    const-string p0, "<ruby style=\'ruby-position:under;\'>"

    .line 206
    return-object p0

    .line 207
    :cond_e
    const-string p0, "<ruby style=\'ruby-position:over;\'>"

    .line 209
    return-object p0

    .line 210
    :cond_f
    const-string p0, "<ruby style=\'ruby-position:unset;\'>"

    .line 212
    return-object p0

    .line 213
    :cond_10
    instance-of p1, p0, Landroid/text/style/UnderlineSpan;

    .line 215
    if-eqz p1, :cond_11

    .line 217
    const-string p0, "<u>"

    .line 219
    return-object p0

    .line 220
    :cond_11
    instance-of p1, p0, Landroidx/media3/common/text/l;

    .line 222
    if-eqz p1, :cond_12

    .line 224
    check-cast p0, Landroidx/media3/common/text/l;

    .line 226
    iget p1, p0, Landroidx/media3/common/text/l;->a:I

    .line 228
    iget v0, p0, Landroidx/media3/common/text/l;->b:I

    .line 230
    invoke-static {p1, v0}, Landroidx/media3/ui/v0;->h(II)Ljava/lang/String;

    .line 233
    move-result-object p1

    .line 234
    iget p0, p0, Landroidx/media3/common/text/l;->c:I

    .line 236
    invoke-static {p0}, Landroidx/media3/ui/v0;->g(I)Ljava/lang/String;

    .line 239
    move-result-object p0

    .line 240
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 243
    move-result-object p0

    .line 244
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 246
    const-string v0, "<span style=\'-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;\'>"

    .line 248
    invoke-static {p1, v0, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
    :cond_12
    return-object v0
.end method

.method private static f(Landroid/util/SparseArray;I)Landroidx/media3/ui/v0$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/ui/v0$d;",
            ">;I)",
            "Landroidx/media3/ui/v0$d;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/ui/v0$d;

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Landroidx/media3/ui/v0$d;

    .line 11
    invoke-direct {v0}, Landroidx/media3/ui/v0$d;-><init>()V

    .line 14
    invoke-virtual {p0, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 17
    :cond_0
    return-object v0
.end method

.method private static g(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_0

    .line 4
    const-string p0, "over right"

    .line 6
    return-object p0

    .line 7
    :cond_0
    const-string p0, "under left"

    .line 9
    return-object p0
.end method

.method private static h(II)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq p1, v2, :cond_1

    .line 10
    if-eq p1, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string p1, "open "

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string p1, "filled "

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    :goto_0
    if-eqz p0, :cond_5

    .line 26
    if-eq p0, v2, :cond_4

    .line 28
    if-eq p0, v1, :cond_3

    .line 30
    const/4 p1, 0x3

    .line 31
    if-eq p0, p1, :cond_2

    .line 33
    const-string p0, "unset"

    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const-string p0, "sesame"

    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    const-string p0, "dot"

    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    goto :goto_1

    .line 51
    :cond_4
    const-string p0, "circle"

    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    goto :goto_1

    .line 57
    :cond_5
    const-string p0, "none"

    .line 59
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
