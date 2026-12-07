.class public final Landroidx/core/text/util/c;
.super Ljava/lang/Object;
.source "LinkifyCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/text/util/c$b;,
        Landroidx/core/text/util/c$a;,
        Landroidx/core/text/util/c$c;
    }
.end annotation


# static fields
.field private static final a:[Ljava/lang/String;

.field private static final b:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/core/text/util/c$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/String;

    .line 4
    sput-object v0, Landroidx/core/text/util/c;->a:[Ljava/lang/String;

    .line 6
    new-instance v0, Landroidx/core/text/util/b;

    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    sput-object v0, Landroidx/core/text/util/c;->b:Ljava/util/Comparator;

    .line 13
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

.method public static synthetic a(Landroidx/core/text/util/c$b;Landroidx/core/text/util/c$b;)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/text/util/c$b;->c:I

    .line 3
    iget v1, p1, Landroidx/core/text/util/c$b;->c:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    const/4 p0, -0x1

    .line 8
    return p0

    .line 9
    :cond_0
    if-le v0, v1, :cond_1

    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_1
    iget p1, p1, Landroidx/core/text/util/c$b;->d:I

    .line 15
    iget p0, p0, Landroidx/core/text/util/c$b;->d:I

    .line 17
    invoke-static {p1, p0}, Ljava/lang/Integer;->compare(II)I

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method private static b(Landroid/widget/TextView;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getMovementMethod()Landroid/text/method/MovementMethod;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/text/method/LinkMovementMethod;

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroid/widget/TextView;->getLinksClickable()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 22
    :cond_0
    return-void
.end method

.method public static c(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1, p2}, Landroid/text/util/Linkify;->addLinks(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    invoke-static/range {v1 .. v6}, Landroidx/core/text/util/c;->e(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V

    .line 20
    return-void
.end method

.method public static d(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1, p2, p3, p4}, Landroid/text/util/Linkify;->addLinks(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V

    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    move-object v3, p2

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    invoke-static/range {v1 .. v6}, Landroidx/core/text/util/c;->e(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V

    .line 20
    return-void
.end method

.method public static e(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static/range {p0 .. p5}, Landroid/text/util/Linkify;->addLinks(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/SpannableString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 18
    move-result-object v0

    .line 19
    move-object v1, p1

    .line 20
    move-object v2, p2

    .line 21
    move-object v3, p3

    .line 22
    move-object v4, p4

    .line 23
    move-object v5, p5

    .line 24
    invoke-static/range {v0 .. v5}, Landroidx/core/text/util/c;->i(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z

    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 30
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    invoke-static {p0}, Landroidx/core/text/util/c;->b(Landroid/widget/TextView;)V

    .line 36
    :cond_1
    return-void
.end method

.method public static f(Landroid/text/Spannable;I)Z
    .locals 10

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1}, Landroid/text/util/Linkify;->addLinks(Landroid/text/Spannable;I)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_1

    .line 15
    return v0

    .line 16
    :cond_1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 19
    move-result v1

    .line 20
    const-class v2, Landroid/text/style/URLSpan;

    .line 22
    invoke-interface {p0, v0, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, [Landroid/text/style/URLSpan;

    .line 28
    array-length v2, v1

    .line 29
    const/4 v3, 0x1

    .line 30
    sub-int/2addr v2, v3

    .line 31
    :goto_0
    if-ltz v2, :cond_2

    .line 33
    aget-object v4, v1, v2

    .line 35
    invoke-interface {p0, v4}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    and-int/lit8 v1, p1, 0x4

    .line 43
    if-eqz v1, :cond_3

    .line 45
    const/4 v1, 0x4

    .line 46
    invoke-static {p0, v1}, Landroid/text/util/Linkify;->addLinks(Landroid/text/Spannable;I)Z

    .line 49
    :cond_3
    new-instance v4, Ljava/util/ArrayList;

    .line 51
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 54
    and-int/lit8 v1, p1, 0x1

    .line 56
    if-eqz v1, :cond_4

    .line 58
    sget-object v6, Landroidx/core/util/r;->w:Ljava/util/regex/Pattern;

    .line 60
    const-string v1, "https://"

    .line 62
    const-string v2, "rtsp://"

    .line 64
    const-string v5, "http://"

    .line 66
    filled-new-array {v5, v1, v2}, [Ljava/lang/String;

    .line 69
    move-result-object v7

    .line 70
    sget-object v8, Landroid/text/util/Linkify;->sUrlMatchFilter:Landroid/text/util/Linkify$MatchFilter;

    .line 72
    const/4 v9, 0x0

    .line 73
    move-object v5, p0

    .line 74
    invoke-static/range {v4 .. v9}, Landroidx/core/text/util/c;->m(Ljava/util/ArrayList;Landroid/text/Spannable;Ljava/util/regex/Pattern;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    move-object v5, p0

    .line 79
    :goto_1
    and-int/lit8 p0, p1, 0x2

    .line 81
    if-eqz p0, :cond_5

    .line 83
    sget-object v6, Landroidx/core/util/r;->A:Ljava/util/regex/Pattern;

    .line 85
    const-string p0, "mailto:"

    .line 87
    filled-new-array {p0}, [Ljava/lang/String;

    .line 90
    move-result-object v7

    .line 91
    const/4 v8, 0x0

    .line 92
    const/4 v9, 0x0

    .line 93
    invoke-static/range {v4 .. v9}, Landroidx/core/text/util/c;->m(Ljava/util/ArrayList;Landroid/text/Spannable;Ljava/util/regex/Pattern;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V

    .line 96
    :cond_5
    and-int/lit8 p0, p1, 0x8

    .line 98
    if-eqz p0, :cond_6

    .line 100
    invoke-static {v4, v5}, Landroidx/core/text/util/c;->n(Ljava/util/ArrayList;Landroid/text/Spannable;)V

    .line 103
    :cond_6
    invoke-static {v4, v5}, Landroidx/core/text/util/c;->p(Ljava/util/ArrayList;Landroid/text/Spannable;)V

    .line 106
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 109
    move-result p0

    .line 110
    if-nez p0, :cond_7

    .line 112
    return v0

    .line 113
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 116
    move-result p0

    .line 117
    :cond_8
    :goto_2
    if-ge v0, p0, :cond_9

    .line 119
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    move-result-object p1

    .line 123
    add-int/lit8 v0, v0, 0x1

    .line 125
    check-cast p1, Landroidx/core/text/util/c$b;

    .line 127
    iget-object v1, p1, Landroidx/core/text/util/c$b;->a:Landroid/text/style/URLSpan;

    .line 129
    if-nez v1, :cond_8

    .line 131
    iget-object v1, p1, Landroidx/core/text/util/c$b;->b:Ljava/lang/String;

    .line 133
    iget v2, p1, Landroidx/core/text/util/c$b;->c:I

    .line 135
    iget p1, p1, Landroidx/core/text/util/c$b;->d:I

    .line 137
    invoke-static {v1, v2, p1, v5}, Landroidx/core/text/util/c;->k(Ljava/lang/String;IILandroid/text/Spannable;)V

    .line 140
    goto :goto_2

    .line 141
    :cond_9
    return v3
.end method

.method public static g(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;)Z
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1, p2}, Landroid/text/util/Linkify;->addLinks(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move-object v2, p2

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/core/text/util/c;->i(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z

    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static h(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1, p2, p3, p4}, Landroid/text/util/Linkify;->addLinks(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 v3, 0x0

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move-object v4, p3

    .line 17
    move-object v5, p4

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/core/text/util/c;->i(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z

    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static i(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static/range {p0 .. p5}, Landroid/text/util/Linkify;->addLinks(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const-string v0, ""

    .line 14
    if-nez p2, :cond_1

    .line 16
    move-object p2, v0

    .line 17
    :cond_1
    const/4 v1, 0x1

    .line 18
    if-eqz p3, :cond_2

    .line 20
    array-length v2, p3

    .line 21
    if-ge v2, v1, :cond_3

    .line 23
    :cond_2
    sget-object p3, Landroidx/core/text/util/c;->a:[Ljava/lang/String;

    .line 25
    :cond_3
    array-length v2, p3

    .line 26
    add-int/2addr v2, v1

    .line 27
    new-array v2, v2, [Ljava/lang/String;

    .line 29
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 31
    invoke-virtual {p2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 34
    move-result-object p2

    .line 35
    const/4 v3, 0x0

    .line 36
    aput-object p2, v2, v3

    .line 38
    move p2, v3

    .line 39
    :goto_0
    array-length v4, p3

    .line 40
    if-ge p2, v4, :cond_5

    .line 42
    aget-object v4, p3, p2

    .line 44
    add-int/lit8 p2, p2, 0x1

    .line 46
    if-nez v4, :cond_4

    .line 48
    move-object v4, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_4
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 55
    move-result-object v4

    .line 56
    :goto_1
    aput-object v4, v2, p2

    .line 58
    goto :goto_0

    .line 59
    :cond_5
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 62
    move-result-object p1

    .line 63
    move p2, v3

    .line 64
    :cond_6
    :goto_2
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 67
    move-result p3

    .line 68
    if-eqz p3, :cond_8

    .line 70
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->start()I

    .line 73
    move-result p3

    .line 74
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->end()I

    .line 77
    move-result v0

    .line 78
    invoke-virtual {p1, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 81
    move-result-object v4

    .line 82
    if-eqz p4, :cond_7

    .line 84
    invoke-interface {p4, p0, p3, v0}, Landroid/text/util/Linkify$MatchFilter;->acceptMatch(Ljava/lang/CharSequence;II)Z

    .line 87
    move-result v5

    .line 88
    goto :goto_3

    .line 89
    :cond_7
    move v5, v1

    .line 90
    :goto_3
    if-eqz v5, :cond_6

    .line 92
    if-eqz v4, :cond_6

    .line 94
    invoke-static {v4, v2, p1, p5}, Landroidx/core/text/util/c;->o(Ljava/lang/String;[Ljava/lang/String;Ljava/util/regex/Matcher;Landroid/text/util/Linkify$TransformFilter;)Ljava/lang/String;

    .line 97
    move-result-object p2

    .line 98
    invoke-static {p2, p3, v0, p0}, Landroidx/core/text/util/c;->k(Ljava/lang/String;IILandroid/text/Spannable;)V

    .line 101
    move p2, v1

    .line 102
    goto :goto_2

    .line 103
    :cond_8
    return p2
.end method

.method public static j(Landroid/widget/TextView;I)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/text/util/c;->q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1}, Landroid/text/util/Linkify;->addLinks(Landroid/widget/TextView;I)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_1

    .line 15
    return v0

    .line 16
    :cond_1
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 19
    move-result-object v1

    .line 20
    instance-of v2, v1, Landroid/text/Spannable;

    .line 22
    const/4 v3, 0x1

    .line 23
    if-eqz v2, :cond_2

    .line 25
    check-cast v1, Landroid/text/Spannable;

    .line 27
    invoke-static {v1, p1}, Landroidx/core/text/util/c;->f(Landroid/text/Spannable;I)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_3

    .line 33
    invoke-static {p0}, Landroidx/core/text/util/c;->b(Landroid/widget/TextView;)V

    .line 36
    return v3

    .line 37
    :cond_2
    invoke-static {v1}, Landroid/text/SpannableString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1, p1}, Landroidx/core/text/util/c;->f(Landroid/text/Spannable;I)Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_3

    .line 47
    invoke-static {p0}, Landroidx/core/text/util/c;->b(Landroid/widget/TextView;)V

    .line 50
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    return v3

    .line 54
    :cond_3
    return v0
.end method

.method private static k(Ljava/lang/String;IILandroid/text/Spannable;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/text/style/URLSpan;

    .line 3
    invoke-direct {v0, p0}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 6
    const/16 p0, 0x21

    .line 8
    invoke-interface {p3, v0, p1, p2, p0}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 11
    return-void
.end method

.method private static l(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0}, Landroid/webkit/WebView;->findAddress(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/core/text/util/a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static m(Ljava/util/ArrayList;Landroid/text/Spannable;Ljava/util/regex/Pattern;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/core/text/util/c$b;",
            ">;",
            "Landroid/text/Spannable;",
            "Ljava/util/regex/Pattern;",
            "[",
            "Ljava/lang/String;",
            "Landroid/text/util/Linkify$MatchFilter;",
            "Landroid/text/util/Linkify$TransformFilter;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    move-result-object p2

    .line 5
    :cond_0
    :goto_0
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->find()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 11
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->start()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->end()I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p2, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    if-eqz p4, :cond_1

    .line 26
    invoke-interface {p4, p1, v0, v1}, Landroid/text/util/Linkify$MatchFilter;->acceptMatch(Ljava/lang/CharSequence;II)Z

    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 32
    :cond_1
    if-eqz v2, :cond_0

    .line 34
    new-instance v3, Landroidx/core/text/util/c$b;

    .line 36
    invoke-direct {v3}, Landroidx/core/text/util/c$b;-><init>()V

    .line 39
    invoke-static {v2, p3, p2, p5}, Landroidx/core/text/util/c;->o(Ljava/lang/String;[Ljava/lang/String;Ljava/util/regex/Matcher;Landroid/text/util/Linkify$TransformFilter;)Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    iput-object v2, v3, Landroidx/core/text/util/c$b;->b:Ljava/lang/String;

    .line 45
    iput v0, v3, Landroidx/core/text/util/c$b;->c:I

    .line 47
    iput v1, v3, Landroidx/core/text/util/c$b;->d:I

    .line 49
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void
.end method

.method private static n(Ljava/util/ArrayList;Landroid/text/Spannable;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/core/text/util/c$b;",
            ">;",
            "Landroid/text/Spannable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :catch_0
    :goto_0
    :try_start_0
    invoke-static {p1}, Landroidx/core/text/util/c;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_1

    .line 12
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 15
    move-result v2

    .line 16
    if-gez v2, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v3, Landroidx/core/text/util/c$b;

    .line 21
    invoke-direct {v3}, Landroidx/core/text/util/c$b;-><init>()V

    .line 24
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 27
    move-result v4

    .line 28
    add-int/2addr v4, v2

    .line 29
    add-int/2addr v2, v0

    .line 30
    iput v2, v3, Landroidx/core/text/util/c$b;->c:I

    .line 32
    add-int/2addr v0, v4

    .line 33
    iput v0, v3, Landroidx/core/text/util/c$b;->d:I

    .line 35
    invoke-virtual {p1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 38
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1

    .line 39
    :try_start_1
    const-string v2, "UTF-8"

    .line 41
    invoke-static {v1, v2}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    move-result-object v1
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 45
    :try_start_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    const-string v4, "geo:0,0?q="

    .line 52
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object v1

    .line 62
    iput-object v1, v3, Landroidx/core/text/util/c$b;->b:Ljava/lang/String;

    .line 64
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_2 .. :try_end_2} :catch_1

    .line 67
    goto :goto_0

    .line 68
    :catch_1
    :cond_1
    :goto_1
    return-void
.end method

.method private static o(Ljava/lang/String;[Ljava/lang/String;Ljava/util/regex/Matcher;Landroid/text/util/Linkify$TransformFilter;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-interface {p3, p2, p0}, Landroid/text/util/Linkify$TransformFilter;->transformUrl(Ljava/util/regex/Matcher;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    :cond_0
    move-object v0, p0

    .line 8
    array-length p0, p1

    .line 9
    const/4 p2, 0x0

    .line 10
    move p3, p2

    .line 11
    :goto_0
    if-ge p3, p0, :cond_2

    .line 13
    aget-object v3, p1, p3

    .line 15
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 18
    move-result v5

    .line 19
    const/4 v1, 0x1

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual/range {v0 .. v5}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 32
    move-result v5

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-virtual/range {v0 .. v5}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 38
    move-result p0

    .line 39
    const/4 p3, 0x1

    .line 40
    if-nez p0, :cond_3

    .line 42
    invoke-static {v3}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 49
    move-result v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    add-int/lit8 p3, p3, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move p3, p2

    .line 66
    :cond_3
    :goto_1
    if-nez p3, :cond_4

    .line 68
    array-length p0, p1

    .line 69
    if-lez p0, :cond_4

    .line 71
    new-instance p0, Ljava/lang/StringBuilder;

    .line 73
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    aget-object p1, p1, p2

    .line 78
    invoke-static {p0, p1, v0}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :cond_4
    return-object v0
.end method

.method private static p(Ljava/util/ArrayList;Landroid/text/Spannable;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/core/text/util/c$b;",
            ">;",
            "Landroid/text/Spannable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    const-class v1, Landroid/text/style/URLSpan;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {p1, v2, v0, v1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, [Landroid/text/style/URLSpan;

    .line 14
    array-length v1, v0

    .line 15
    move v3, v2

    .line 16
    :goto_0
    if-ge v3, v1, :cond_0

    .line 18
    aget-object v4, v0, v3

    .line 20
    new-instance v5, Landroidx/core/text/util/c$b;

    .line 22
    invoke-direct {v5}, Landroidx/core/text/util/c$b;-><init>()V

    .line 25
    iput-object v4, v5, Landroidx/core/text/util/c$b;->a:Landroid/text/style/URLSpan;

    .line 27
    invoke-interface {p1, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 30
    move-result v6

    .line 31
    iput v6, v5, Landroidx/core/text/util/c$b;->c:I

    .line 33
    invoke-interface {p1, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 36
    move-result v4

    .line 37
    iput v4, v5, Landroidx/core/text/util/c$b;->d:I

    .line 39
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    add-int/lit8 v3, v3, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object v0, Landroidx/core/text/util/c;->b:Ljava/util/Comparator;

    .line 47
    invoke-static {p0, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 50
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 53
    move-result v0

    .line 54
    :goto_1
    add-int/lit8 v1, v0, -0x1

    .line 56
    if-ge v2, v1, :cond_6

    .line 58
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroidx/core/text/util/c$b;

    .line 64
    add-int/lit8 v3, v2, 0x1

    .line 66
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Landroidx/core/text/util/c$b;

    .line 72
    iget v5, v1, Landroidx/core/text/util/c$b;->c:I

    .line 74
    iget v6, v4, Landroidx/core/text/util/c$b;->c:I

    .line 76
    if-gt v5, v6, :cond_5

    .line 78
    iget v1, v1, Landroidx/core/text/util/c$b;->d:I

    .line 80
    if-le v1, v6, :cond_5

    .line 82
    iget v4, v4, Landroidx/core/text/util/c$b;->d:I

    .line 84
    const/4 v7, -0x1

    .line 85
    if-gt v4, v1, :cond_1

    .line 87
    :goto_2
    move v1, v3

    .line 88
    goto :goto_3

    .line 89
    :cond_1
    sub-int v8, v1, v5

    .line 91
    sub-int v9, v4, v6

    .line 93
    if-le v8, v9, :cond_2

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    sub-int/2addr v1, v5

    .line 97
    sub-int/2addr v4, v6

    .line 98
    if-ge v1, v4, :cond_3

    .line 100
    move v1, v2

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    move v1, v7

    .line 103
    :goto_3
    if-eq v1, v7, :cond_5

    .line 105
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Landroidx/core/text/util/c$b;

    .line 111
    iget-object v3, v3, Landroidx/core/text/util/c$b;->a:Landroid/text/style/URLSpan;

    .line 113
    if-eqz v3, :cond_4

    .line 115
    invoke-interface {p1, v3}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 118
    :cond_4
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 121
    add-int/lit8 v0, v0, -0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_5
    move v2, v3

    .line 125
    goto :goto_1

    .line 126
    :cond_6
    return-void
.end method

.method private static q()Z
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method
