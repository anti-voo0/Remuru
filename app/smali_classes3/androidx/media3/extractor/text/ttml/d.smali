.class public final Landroidx/media3/extractor/text/ttml/d;
.super Ljava/lang/Object;
.source "TtmlParser.java"

# interfaces
.implements Landroidx/media3/extractor/text/q;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/ttml/d$a;,
        Landroidx/media3/extractor/text/ttml/d$b;
    }
.end annotation


# static fields
.field public static final b:I = 0x1

.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/util/regex/Pattern;

.field private static final l:Ljava/util/regex/Pattern;

.field private static final m:Ljava/util/regex/Pattern;

.field static final n:Ljava/util/regex/Pattern;

.field static final o:Ljava/util/regex/Pattern;

.field private static final p:Ljava/util/regex/Pattern;

.field private static final q:Ljava/util/regex/Pattern;

.field private static final r:I = 0x1e

.field private static final s:Landroidx/media3/extractor/text/ttml/d$a;

.field private static final t:I = 0xf


# instance fields
.field private final a:Lorg/xmlpull/v1/XmlPullParserFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "TtmlParser"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->c:Ljava/lang/String;

    const-string v0, "http://www.w3.org/ns/ttml#parameter"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->d:Ljava/lang/String;

    const-string v0, "begin"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->e:Ljava/lang/String;

    const-string v0, "dur"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->f:Ljava/lang/String;

    const-string v0, "end"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->g:Ljava/lang/String;

    const-string v0, "style"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->h:Ljava/lang/String;

    const-string v0, "region"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->i:Ljava/lang/String;

    const-string v0, "backgroundImage"

    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->j:Ljava/lang/String;

    .line 1
    const-string v0, "^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->k:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->l:Ljava/util/regex/Pattern;

    .line 17
    const-string v0, "^(([0-9]*.)?[0-9]+)(px|em|%)$"

    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->m:Ljava/util/regex/Pattern;

    .line 25
    const-string v0, "^([-+]?\\d+\\.?\\d*?)%$"

    .line 27
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->n:Ljava/util/regex/Pattern;

    .line 33
    const-string v0, "^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$"

    .line 35
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->o:Ljava/util/regex/Pattern;

    .line 41
    const-string v0, "^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$"

    .line 43
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->p:Ljava/util/regex/Pattern;

    .line 49
    const-string v0, "^(\\d+) (\\d+)$"

    .line 51
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->q:Ljava/util/regex/Pattern;

    .line 57
    new-instance v0, Landroidx/media3/extractor/text/ttml/d$a;

    .line 59
    const/high16 v1, 0x41f00000    # 30.0f

    .line 61
    const/4 v2, 0x1

    .line 62
    invoke-direct {v0, v1, v2, v2}, Landroidx/media3/extractor/text/ttml/d$a;-><init>(FII)V

    .line 65
    sput-object v0, Landroidx/media3/extractor/text/ttml/d;->s:Landroidx/media3/extractor/text/ttml/d$a;

    .line 67
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    :try_start_0
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/d;->a:Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Lorg/xmlpull/v1/XmlPullParserFactory;->setNamespaceAware(Z)V
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-void

    .line 15
    :catch_0
    move-exception v0

    .line 16
    new-instance v1, Ljava/lang/RuntimeException;

    .line 18
    const-string v2, "Couldn\'t create XmlPullParserFactory instance"

    .line 20
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    throw v1
.end method

.method private static e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p0    # Landroidx/media3/extractor/text/ttml/g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    new-instance p0, Landroidx/media3/extractor/text/ttml/g;

    .line 5
    invoke-direct {p0}, Landroidx/media3/extractor/text/ttml/g;-><init>()V

    .line 8
    :cond_0
    return-object p0
.end method

.method private static f(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "tt"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const-string v0, "head"

    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    const-string v0, "body"

    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-string v0, "div"

    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 33
    const-string v0, "p"

    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 41
    const-string v0, "span"

    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 49
    const-string v0, "br"

    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_1

    .line 57
    const-string v0, "style"

    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_1

    .line 65
    const-string v0, "styling"

    .line 67
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_1

    .line 73
    const-string v0, "layout"

    .line 75
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_1

    .line 81
    const-string v0, "region"

    .line 83
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_1

    .line 89
    const-string v0, "metadata"

    .line 91
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_1

    .line 97
    const-string v0, "image"

    .line 99
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_1

    .line 105
    const-string v0, "data"

    .line 107
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_1

    .line 113
    const-string v0, "information"

    .line 115
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_0

    .line 121
    goto :goto_0

    .line 122
    :cond_0
    const/4 p0, 0x0

    .line 123
    return p0

    .line 124
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 125
    return p0
.end method

.method private static g(Ljava/lang/String;)Landroid/text/Layout$Alignment;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    const/4 v0, -0x1

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 12
    move-result v1

    .line 13
    sparse-switch v1, :sswitch_data_0

    .line 16
    goto :goto_0

    .line 17
    :sswitch_0
    const-string v1, "start"

    .line 19
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :sswitch_1
    const-string v1, "right"

    .line 30
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v0, 0x3

    .line 38
    goto :goto_0

    .line 39
    :sswitch_2
    const-string v1, "left"

    .line 41
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result p0

    .line 45
    if-nez p0, :cond_2

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 v0, 0x2

    .line 49
    goto :goto_0

    .line 50
    :sswitch_3
    const-string v1, "end"

    .line 52
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result p0

    .line 56
    if-nez p0, :cond_3

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const/4 v0, 0x1

    .line 60
    goto :goto_0

    .line 61
    :sswitch_4
    const-string v1, "center"

    .line 63
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result p0

    .line 67
    if-nez p0, :cond_4

    .line 69
    goto :goto_0

    .line 70
    :cond_4
    const/4 v0, 0x0

    .line 71
    :goto_0
    packed-switch v0, :pswitch_data_0

    .line 74
    const/4 p0, 0x0

    .line 75
    return-object p0

    .line 76
    :pswitch_0
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 78
    return-object p0

    .line 79
    :pswitch_1
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 81
    return-object p0

    .line 82
    :pswitch_2
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 84
    return-object p0

    .line 13
    :sswitch_data_0
    .sparse-switch
        -0x514d33ab -> :sswitch_4
        0x188db -> :sswitch_3
        0x32a007 -> :sswitch_2
        0x677c21c -> :sswitch_1
        0x68ac462 -> :sswitch_0
    .end sparse-switch

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static h(Lorg/xmlpull/v1/XmlPullParser;I)I
    .locals 6

    .prologue
    .line 1
    const-string v0, "http://www.w3.org/ns/ttml#parameter"

    .line 3
    const-string v1, "cellResolution"

    .line 5
    invoke-interface {p0, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 11
    return p1

    .line 12
    :cond_0
    sget-object v0, Landroidx/media3/extractor/text/ttml/d;->q:Ljava/util/regex/Pattern;

    .line 14
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 21
    move-result v1

    .line 22
    const-string v2, "Ignoring malformed cell resolution: "

    .line 24
    const-string v3, "TtmlParser"

    .line 26
    if-nez v1, :cond_1

    .line 28
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    move-result-object p0

    .line 32
    invoke-static {v3, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    return p1

    .line 36
    :cond_1
    const/4 v1, 0x1

    .line 37
    :try_start_0
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 47
    move-result v4

    .line 48
    const/4 v5, 0x2

    .line 49
    invoke-virtual {v0, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 59
    move-result v0

    .line 60
    if-eqz v4, :cond_2

    .line 62
    if-eqz v0, :cond_2

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 v1, 0x0

    .line 66
    :goto_0
    const-string v5, "Invalid cell resolution %s %s"

    .line 68
    invoke-static {v1, v5, v4, v0}, Lcom/google/common/base/j0;->m(ZLjava/lang/String;II)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    return v0

    .line 72
    :catch_0
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    move-result-object p0

    .line 76
    invoke-static {v3, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    return p1
.end method

.method private static i(Ljava/lang/String;Landroidx/media3/extractor/text/ttml/g;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/text/SubtitleDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "\\s+"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x1

    .line 10
    if-ne v1, v3, :cond_0

    .line 12
    sget-object v0, Landroidx/media3/extractor/text/ttml/d;->m:Ljava/util/regex/Pattern;

    .line 14
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    array-length v1, v0

    .line 20
    if-ne v1, v2, :cond_5

    .line 22
    sget-object v1, Landroidx/media3/extractor/text/ttml/d;->m:Ljava/util/regex/Pattern;

    .line 24
    aget-object v0, v0, v3

    .line 26
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 29
    move-result-object v0

    .line 30
    const-string v1, "TtmlParser"

    .line 32
    const-string v4, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first."

    .line 34
    invoke-static {v1, v4}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 40
    move-result v1

    .line 41
    const-string v4, "\'."

    .line 43
    if-eqz v1, :cond_4

    .line 45
    const/4 p0, 0x3

    .line 46
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    const/4 v5, -0x1

    .line 54
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 57
    move-result v6

    .line 58
    sparse-switch v6, :sswitch_data_0

    .line 61
    goto :goto_1

    .line 62
    :sswitch_0
    const-string v6, "px"

    .line 64
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    move-result v6

    .line 68
    if-nez v6, :cond_1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v5, v2

    .line 72
    goto :goto_1

    .line 73
    :sswitch_1
    const-string v6, "em"

    .line 75
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v6

    .line 79
    if-nez v6, :cond_2

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move v5, v3

    .line 83
    goto :goto_1

    .line 84
    :sswitch_2
    const-string v6, "%"

    .line 86
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    move-result v6

    .line 90
    if-nez v6, :cond_3

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    const/4 v5, 0x0

    .line 94
    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 97
    new-instance p0, Landroidx/media3/extractor/text/SubtitleDecoderException;

    .line 99
    const-string p1, "Invalid unit for fontSize: \'"

    .line 101
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    move-result-object p1

    .line 105
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 108
    throw p0

    .line 109
    :pswitch_0
    invoke-virtual {p1, v3}, Landroidx/media3/extractor/text/ttml/g;->D(I)Landroidx/media3/extractor/text/ttml/g;

    .line 112
    goto :goto_2

    .line 113
    :pswitch_1
    invoke-virtual {p1, v2}, Landroidx/media3/extractor/text/ttml/g;->D(I)Landroidx/media3/extractor/text/ttml/g;

    .line 116
    goto :goto_2

    .line 117
    :pswitch_2
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/ttml/g;->D(I)Landroidx/media3/extractor/text/ttml/g;

    .line 120
    :goto_2
    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 130
    move-result p0

    .line 131
    invoke-virtual {p1, p0}, Landroidx/media3/extractor/text/ttml/g;->C(F)Landroidx/media3/extractor/text/ttml/g;

    .line 134
    return-void

    .line 135
    :cond_4
    new-instance p1, Landroidx/media3/extractor/text/SubtitleDecoderException;

    .line 137
    const-string v0, "Invalid expression for fontSize: \'"

    .line 139
    invoke-static {v0, p0, v4}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    move-result-object p0

    .line 143
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 146
    throw p1

    .line 147
    :cond_5
    new-instance p0, Landroidx/media3/extractor/text/SubtitleDecoderException;

    .line 149
    new-instance p1, Ljava/lang/StringBuilder;

    .line 151
    const-string v1, "Invalid number of entries for fontSize: "

    .line 153
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    array-length v0, v0

    .line 157
    const-string v1, "."

    .line 159
    invoke-static {p1, v0, v1}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 162
    move-result-object p1

    .line 163
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 166
    throw p0

    .line 58
    :sswitch_data_0
    .sparse-switch
        0x25 -> :sswitch_2
        0xca8 -> :sswitch_1
        0xe08 -> :sswitch_0
    .end sparse-switch

    .line 94
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static j(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/extractor/text/ttml/d$a;
    .locals 7

    .prologue
    .line 1
    const-string v0, "frameRate"

    .line 3
    const-string v1, "http://www.w3.org/ns/ttml#parameter"

    .line 5
    invoke-interface {p0, v1, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/16 v0, 0x1e

    .line 18
    :goto_0
    const-string v2, "frameRateMultiplier"

    .line 20
    invoke-interface {p0, v1, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_2

    .line 26
    const-string v3, " "

    .line 28
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 31
    move-result-object v2

    .line 32
    array-length v3, v2

    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-ne v3, v4, :cond_1

    .line 38
    move v3, v6

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v3, v5

    .line 41
    :goto_1
    const-string v4, "frameRateMultiplier doesn\'t have 2 parts"

    .line 43
    invoke-static {v3, v4}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 46
    aget-object v3, v2, v5

    .line 48
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 51
    move-result v3

    .line 52
    int-to-float v3, v3

    .line 53
    aget-object v2, v2, v6

    .line 55
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 58
    move-result v2

    .line 59
    int-to-float v2, v2

    .line 60
    div-float/2addr v3, v2

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/high16 v3, 0x3f800000    # 1.0f

    .line 64
    :goto_2
    sget-object v2, Landroidx/media3/extractor/text/ttml/d;->s:Landroidx/media3/extractor/text/ttml/d$a;

    .line 66
    iget v4, v2, Landroidx/media3/extractor/text/ttml/d$a;->b:I

    .line 68
    const-string v5, "subFrameRate"

    .line 70
    invoke-interface {p0, v1, v5}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object v5

    .line 74
    if-eqz v5, :cond_3

    .line 76
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 79
    move-result v4

    .line 80
    :cond_3
    iget v2, v2, Landroidx/media3/extractor/text/ttml/d$a;->c:I

    .line 82
    const-string v5, "tickRate"

    .line 84
    invoke-interface {p0, v1, v5}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object p0

    .line 88
    if-eqz p0, :cond_4

    .line 90
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 93
    move-result v2

    .line 94
    :cond_4
    new-instance p0, Landroidx/media3/extractor/text/ttml/d$a;

    .line 96
    int-to-float v0, v0

    .line 97
    mul-float/2addr v0, v3

    .line 98
    invoke-direct {p0, v0, v4, v2}, Landroidx/media3/extractor/text/ttml/d$a;-><init>(FII)V

    .line 101
    return-object p0
.end method

.method private static k(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/Map;ILandroidx/media3/extractor/text/ttml/d$b;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;
    .locals 5
    .param p3    # Landroidx/media3/extractor/text/ttml/d$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ttml/g;",
            ">;I",
            "Landroidx/media3/extractor/text/ttml/d$b;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ttml/e;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ttml/g;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 4
    const-string v0, "style"

    .line 6
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_2

    .line 12
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Landroidx/media3/extractor/text/ttml/g;

    .line 18
    invoke-direct {v1}, Landroidx/media3/extractor/text/ttml/g;-><init>()V

    .line 21
    invoke-static {p0, v1}, Landroidx/media3/extractor/text/ttml/d;->p(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 24
    move-result-object v1

    .line 25
    if-eqz v0, :cond_1

    .line 27
    invoke-static {v0}, Landroidx/media3/extractor/text/ttml/d;->q(Ljava/lang/String;)[Ljava/lang/String;

    .line 30
    move-result-object v0

    .line 31
    array-length v2, v0

    .line 32
    const/4 v3, 0x0

    .line 33
    :goto_0
    if-ge v3, v2, :cond_1

    .line 35
    aget-object v4, v0, v3

    .line 37
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Landroidx/media3/extractor/text/ttml/g;

    .line 43
    invoke-virtual {v1, v4}, Landroidx/media3/extractor/text/ttml/g;->a(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {v1}, Landroidx/media3/extractor/text/ttml/g;->h()Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_4

    .line 55
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const-string v0, "region"

    .line 61
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 67
    invoke-static {p0, p2, p3, p1}, Landroidx/media3/extractor/text/ttml/d;->n(Lorg/xmlpull/v1/XmlPullParser;ILandroidx/media3/extractor/text/ttml/d$b;Ljava/util/Map;)Landroidx/media3/extractor/text/ttml/e;

    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_4

    .line 73
    iget-object v1, v0, Landroidx/media3/extractor/text/ttml/e;->a:Ljava/lang/String;

    .line 75
    invoke-interface {p4, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    const-string v0, "metadata"

    .line 81
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 87
    invoke-static {p0, p5}, Landroidx/media3/extractor/text/ttml/d;->l(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/Map;)V

    .line 90
    :cond_4
    :goto_1
    const-string v0, "head"

    .line 92
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_0

    .line 98
    return-object p1
.end method

.method private static l(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 4
    const-string v0, "image"

    .line 6
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    const-string v0, "id"

    .line 14
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->nextText()Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    :cond_1
    const-string v0, "metadata"

    .line 29
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 35
    return-void
.end method

.method private static m(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/extractor/text/ttml/c;Ljava/util/Map;Landroidx/media3/extractor/text/ttml/d$a;)Landroidx/media3/extractor/text/ttml/c;
    .locals 22
    .param p1    # Landroidx/media3/extractor/text/ttml/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Landroidx/media3/extractor/text/ttml/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ttml/e;",
            ">;",
            "Landroidx/media3/extractor/text/ttml/d$a;",
            ")",
            "Landroidx/media3/extractor/text/ttml/c;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/text/SubtitleDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v9, p1

    .line 5
    move-object/from16 v1, p3

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v0, v4}, Landroidx/media3/extractor/text/ttml/d;->p(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 16
    move-result-object v5

    .line 17
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    const-string v8, ""

    .line 24
    move-wide v11, v6

    .line 25
    move-wide v13, v11

    .line 26
    move-wide v15, v13

    .line 27
    move-wide/from16 v17, v15

    .line 29
    move-object v7, v8

    .line 30
    const/4 v6, 0x0

    .line 31
    move-object v8, v4

    .line 32
    :goto_0
    if-ge v6, v3, :cond_8

    .line 34
    invoke-interface {v0, v6}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    .line 37
    move-result-object v10

    .line 38
    move-wide/from16 v19, v11

    .line 40
    invoke-interface {v0, v6}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    .line 43
    move-result-object v11

    .line 44
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 50
    move-result v21

    .line 51
    sparse-switch v21, :sswitch_data_0

    .line 54
    :goto_1
    const/4 v12, -0x1

    .line 55
    goto :goto_2

    .line 56
    :sswitch_0
    const-string v12, "backgroundImage"

    .line 58
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v10

    .line 62
    if-nez v10, :cond_0

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    const/4 v12, 0x5

    .line 66
    goto :goto_2

    .line 67
    :sswitch_1
    const-string v12, "style"

    .line 69
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    move-result v10

    .line 73
    if-nez v10, :cond_1

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/4 v12, 0x4

    .line 77
    goto :goto_2

    .line 78
    :sswitch_2
    const-string v12, "begin"

    .line 80
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result v10

    .line 84
    if-nez v10, :cond_2

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    const/4 v12, 0x3

    .line 88
    goto :goto_2

    .line 89
    :sswitch_3
    const-string v12, "end"

    .line 91
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v10

    .line 95
    if-nez v10, :cond_3

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const/4 v12, 0x2

    .line 99
    goto :goto_2

    .line 100
    :sswitch_4
    const-string v12, "dur"

    .line 102
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result v10

    .line 106
    if-nez v10, :cond_4

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    move v12, v2

    .line 110
    goto :goto_2

    .line 111
    :sswitch_5
    const-string v12, "region"

    .line 113
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    move-result v10

    .line 117
    if-nez v10, :cond_5

    .line 119
    goto :goto_1

    .line 120
    :cond_5
    const/4 v12, 0x0

    .line 121
    :goto_2
    packed-switch v12, :pswitch_data_0

    .line 124
    goto :goto_3

    .line 125
    :pswitch_0
    const-string v10, "#"

    .line 127
    invoke-virtual {v11, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 130
    move-result v10

    .line 131
    if-eqz v10, :cond_6

    .line 133
    invoke-virtual {v11, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 136
    move-result-object v8

    .line 137
    :cond_6
    :goto_3
    move-object/from16 v10, p2

    .line 139
    goto :goto_4

    .line 140
    :pswitch_1
    invoke-static {v11}, Landroidx/media3/extractor/text/ttml/d;->q(Ljava/lang/String;)[Ljava/lang/String;

    .line 143
    move-result-object v10

    .line 144
    array-length v11, v10

    .line 145
    if-lez v11, :cond_6

    .line 147
    move-object v4, v10

    .line 148
    goto :goto_3

    .line 149
    :pswitch_2
    invoke-static {v11, v1}, Landroidx/media3/extractor/text/ttml/d;->r(Ljava/lang/String;Landroidx/media3/extractor/text/ttml/d$a;)J

    .line 152
    move-result-wide v13

    .line 153
    goto :goto_3

    .line 154
    :pswitch_3
    invoke-static {v11, v1}, Landroidx/media3/extractor/text/ttml/d;->r(Ljava/lang/String;Landroidx/media3/extractor/text/ttml/d$a;)J

    .line 157
    move-result-wide v15

    .line 158
    goto :goto_3

    .line 159
    :pswitch_4
    invoke-static {v11, v1}, Landroidx/media3/extractor/text/ttml/d;->r(Ljava/lang/String;Landroidx/media3/extractor/text/ttml/d$a;)J

    .line 162
    move-result-wide v17

    .line 163
    goto :goto_3

    .line 164
    :pswitch_5
    move-object/from16 v10, p2

    .line 166
    invoke-interface {v10, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 169
    move-result v12

    .line 170
    if-eqz v12, :cond_7

    .line 172
    move-object v7, v11

    .line 173
    :cond_7
    :goto_4
    add-int/2addr v6, v2

    .line 174
    move-wide/from16 v11, v19

    .line 176
    goto/16 :goto_0

    .line 178
    :cond_8
    move-wide/from16 v19, v11

    .line 180
    if-eqz v9, :cond_a

    .line 182
    iget-wide v1, v9, Landroidx/media3/extractor/text/ttml/c;->d:J

    .line 184
    cmp-long v3, v1, v19

    .line 186
    if-eqz v3, :cond_a

    .line 188
    cmp-long v3, v13, v19

    .line 190
    if-eqz v3, :cond_9

    .line 192
    add-long/2addr v13, v1

    .line 193
    :cond_9
    cmp-long v3, v15, v19

    .line 195
    if-eqz v3, :cond_a

    .line 197
    add-long/2addr v15, v1

    .line 198
    :cond_a
    move-wide v1, v13

    .line 199
    cmp-long v3, v15, v19

    .line 201
    if-nez v3, :cond_c

    .line 203
    cmp-long v3, v17, v19

    .line 205
    if-eqz v3, :cond_b

    .line 207
    add-long v15, v1, v17

    .line 209
    goto :goto_5

    .line 210
    :cond_b
    if-eqz v9, :cond_c

    .line 212
    iget-wide v10, v9, Landroidx/media3/extractor/text/ttml/c;->e:J

    .line 214
    cmp-long v3, v10, v19

    .line 216
    if-eqz v3, :cond_c

    .line 218
    move-wide v15, v10

    .line 219
    :cond_c
    :goto_5
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 222
    move-result-object v0

    .line 223
    move-object v6, v4

    .line 224
    move-wide v3, v15

    .line 225
    invoke-static/range {v0 .. v9}, Landroidx/media3/extractor/text/ttml/c;->c(Ljava/lang/String;JJLandroidx/media3/extractor/text/ttml/g;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/extractor/text/ttml/c;)Landroidx/media3/extractor/text/ttml/c;

    .line 228
    move-result-object v0

    .line 229
    return-object v0

    .line 51
    nop

    :sswitch_data_0
    .sparse-switch
        -0x37b7d90c -> :sswitch_5
        0x18601 -> :sswitch_4
        0x188db -> :sswitch_3
        0x59478a9 -> :sswitch_2
        0x68b1db1 -> :sswitch_1
        0x4d0b70cd -> :sswitch_0
    .end sparse-switch

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static n(Lorg/xmlpull/v1/XmlPullParser;ILandroidx/media3/extractor/text/ttml/d$b;Ljava/util/Map;)Landroidx/media3/extractor/text/ttml/e;
    .locals 18
    .param p2    # Landroidx/media3/extractor/text/ttml/d$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "I",
            "Landroidx/media3/extractor/text/ttml/d$b;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/media3/extractor/text/ttml/g;",
            ">;)",
            "Landroidx/media3/extractor/text/ttml/e;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x2

    .line 9
    const-string v6, "id"

    .line 11
    invoke-static {v0, v6}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object v8

    .line 15
    const/4 v6, 0x0

    .line 16
    if-nez v8, :cond_0

    .line 18
    return-object v6

    .line 19
    :cond_0
    const-string v7, "origin"

    .line 21
    invoke-static {v0, v7}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v7

    .line 25
    const-string v9, "style"

    .line 27
    if-nez v7, :cond_1

    .line 29
    invoke-static {v0, v9}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object v10

    .line 33
    if-eqz v10, :cond_1

    .line 35
    invoke-interface {v2, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v10

    .line 39
    check-cast v10, Landroidx/media3/extractor/text/ttml/g;

    .line 41
    if-eqz v10, :cond_1

    .line 43
    invoke-virtual {v10}, Landroidx/media3/extractor/text/ttml/g;->j()Ljava/lang/String;

    .line 46
    move-result-object v7

    .line 47
    :cond_1
    const-string v10, "Ignoring region with missing tts:extent: "

    .line 49
    const/high16 v11, 0x42c80000    # 100.0f

    .line 51
    const-string v12, "TtmlParser"

    .line 53
    if-eqz v7, :cond_5

    .line 55
    sget-object v13, Landroidx/media3/extractor/text/ttml/d;->o:Ljava/util/regex/Pattern;

    .line 57
    invoke-virtual {v13, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 60
    move-result-object v13

    .line 61
    sget-object v14, Landroidx/media3/extractor/text/ttml/d;->p:Ljava/util/regex/Pattern;

    .line 63
    invoke-virtual {v14, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 66
    move-result-object v14

    .line 67
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->matches()Z

    .line 70
    move-result v15

    .line 71
    const-string v3, "Ignoring region with malformed origin: "

    .line 73
    if-eqz v15, :cond_2

    .line 75
    :try_start_0
    invoke-virtual {v13, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 78
    move-result-object v14

    .line 79
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-static {v14}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 85
    move-result v14

    .line 86
    div-float/2addr v14, v11

    .line 87
    invoke-virtual {v13, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 90
    move-result-object v13

    .line 91
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {v13}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 97
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    div-float/2addr v3, v11

    .line 99
    goto :goto_0

    .line 100
    :catch_0
    invoke-virtual {v3, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    move-result-object v0

    .line 104
    invoke-static {v12, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    return-object v6

    .line 108
    :cond_2
    invoke-virtual {v14}, Ljava/util/regex/Matcher;->matches()Z

    .line 111
    move-result v13

    .line 112
    if-eqz v13, :cond_4

    .line 114
    if-nez v1, :cond_3

    .line 116
    invoke-virtual {v10, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    move-result-object v0

    .line 120
    invoke-static {v12, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    return-object v6

    .line 124
    :cond_3
    :try_start_1
    invoke-virtual {v14, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 127
    move-result-object v13

    .line 128
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    invoke-static {v13}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 134
    move-result v13

    .line 135
    invoke-virtual {v14, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 138
    move-result-object v14

    .line 139
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    invoke-static {v14}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 145
    move-result v14

    .line 146
    int-to-float v13, v13

    .line 147
    iget v15, v1, Landroidx/media3/extractor/text/ttml/d$b;->a:I

    .line 149
    int-to-float v15, v15

    .line 150
    div-float/2addr v13, v15

    .line 151
    int-to-float v14, v14

    .line 152
    iget v3, v1, Landroidx/media3/extractor/text/ttml/d$b;->b:I
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 154
    int-to-float v3, v3

    .line 155
    div-float v3, v14, v3

    .line 157
    move v14, v13

    .line 158
    goto :goto_0

    .line 159
    :catch_1
    invoke-virtual {v3, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 162
    move-result-object v0

    .line 163
    invoke-static {v12, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    return-object v6

    .line 167
    :cond_4
    const-string v0, "Ignoring region with unsupported origin: "

    .line 169
    invoke-virtual {v0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    move-result-object v0

    .line 173
    invoke-static {v12, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    return-object v6

    .line 177
    :cond_5
    const/4 v3, 0x0

    .line 178
    move v14, v3

    .line 179
    :goto_0
    const-string v13, "extent"

    .line 181
    invoke-static {v0, v13}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 184
    move-result-object v13

    .line 185
    if-nez v13, :cond_6

    .line 187
    invoke-static {v0, v9}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    move-result-object v9

    .line 191
    if-eqz v9, :cond_6

    .line 193
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    move-result-object v2

    .line 197
    check-cast v2, Landroidx/media3/extractor/text/ttml/g;

    .line 199
    if-eqz v2, :cond_6

    .line 201
    invoke-virtual {v2}, Landroidx/media3/extractor/text/ttml/g;->c()Ljava/lang/String;

    .line 204
    move-result-object v13

    .line 205
    :cond_6
    if-eqz v13, :cond_a

    .line 207
    sget-object v9, Landroidx/media3/extractor/text/ttml/d;->o:Ljava/util/regex/Pattern;

    .line 209
    invoke-virtual {v9, v13}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 212
    move-result-object v9

    .line 213
    sget-object v15, Landroidx/media3/extractor/text/ttml/d;->p:Ljava/util/regex/Pattern;

    .line 215
    invoke-virtual {v15, v13}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 218
    move-result-object v13

    .line 219
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->matches()Z

    .line 222
    move-result v15

    .line 223
    const/high16 p3, 0x3f800000    # 1.0f

    .line 225
    const-string v2, "Ignoring region with malformed extent: "

    .line 227
    if-eqz v15, :cond_7

    .line 229
    :try_start_2
    invoke-virtual {v9, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 239
    move-result v1

    .line 240
    div-float/2addr v1, v11

    .line 241
    invoke-virtual {v9, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 244
    move-result-object v9

    .line 245
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    invoke-static {v9}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 251
    move-result v2
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 252
    div-float/2addr v2, v11

    .line 253
    goto :goto_1

    .line 254
    :catch_2
    invoke-static {v2, v7, v12}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    return-object v6

    .line 258
    :cond_7
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->matches()Z

    .line 261
    move-result v9

    .line 262
    if-eqz v9, :cond_9

    .line 264
    if-nez v1, :cond_8

    .line 266
    invoke-static {v10, v7, v12}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 269
    return-object v6

    .line 270
    :cond_8
    :try_start_3
    invoke-virtual {v13, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 273
    move-result-object v9

    .line 274
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 280
    move-result v9

    .line 281
    invoke-virtual {v13, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 284
    move-result-object v10

    .line 285
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 291
    move-result v10

    .line 292
    int-to-float v9, v9

    .line 293
    iget v11, v1, Landroidx/media3/extractor/text/ttml/d$b;->a:I

    .line 295
    int-to-float v11, v11

    .line 296
    div-float/2addr v9, v11

    .line 297
    int-to-float v10, v10

    .line 298
    iget v1, v1, Landroidx/media3/extractor/text/ttml/d$b;->b:I
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_3

    .line 300
    int-to-float v1, v1

    .line 301
    div-float v2, v10, v1

    .line 303
    move v1, v9

    .line 304
    :goto_1
    move v13, v1

    .line 305
    goto :goto_2

    .line 306
    :catch_3
    invoke-static {v2, v7, v12}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 309
    return-object v6

    .line 310
    :cond_9
    const-string v0, "Ignoring region with unsupported extent: "

    .line 312
    invoke-static {v0, v7, v12}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 315
    return-object v6

    .line 316
    :cond_a
    const/high16 p3, 0x3f800000    # 1.0f

    .line 318
    move/from16 v2, p3

    .line 320
    move v13, v2

    .line 321
    :goto_2
    const-string v1, "displayAlign"

    .line 323
    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 326
    move-result-object v1

    .line 327
    if-eqz v1, :cond_d

    .line 329
    invoke-static {v1}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    move-result-object v1

    .line 333
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    const-string v6, "center"

    .line 338
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    move-result v6

    .line 342
    if-nez v6, :cond_c

    .line 344
    const-string v6, "after"

    .line 346
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 349
    move-result v1

    .line 350
    if-nez v1, :cond_b

    .line 352
    goto :goto_3

    .line 353
    :cond_b
    add-float/2addr v3, v2

    .line 354
    move/from16 v1, p1

    .line 356
    move v10, v3

    .line 357
    move v12, v5

    .line 358
    goto :goto_4

    .line 359
    :cond_c
    const/high16 v1, 0x40000000    # 2.0f

    .line 361
    div-float v1, v2, v1

    .line 363
    add-float/2addr v3, v1

    .line 364
    move/from16 v1, p1

    .line 366
    move v10, v3

    .line 367
    move v12, v4

    .line 368
    goto :goto_4

    .line 369
    :cond_d
    :goto_3
    move/from16 v1, p1

    .line 371
    move v10, v3

    .line 372
    const/4 v12, 0x0

    .line 373
    :goto_4
    int-to-float v1, v1

    .line 374
    div-float v1, p3, v1

    .line 376
    const-string v3, "writingMode"

    .line 378
    invoke-static {v0, v3}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 381
    move-result-object v0

    .line 382
    if-eqz v0, :cond_11

    .line 384
    invoke-static {v0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 391
    const/4 v3, -0x1

    .line 392
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 395
    move-result v6

    .line 396
    sparse-switch v6, :sswitch_data_0

    .line 399
    goto :goto_5

    .line 400
    :sswitch_0
    const-string v6, "tbrl"

    .line 402
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 405
    move-result v0

    .line 406
    if-nez v0, :cond_e

    .line 408
    goto :goto_5

    .line 409
    :cond_e
    move v3, v5

    .line 410
    goto :goto_5

    .line 411
    :sswitch_1
    const-string v6, "tblr"

    .line 413
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    move-result v0

    .line 417
    if-nez v0, :cond_f

    .line 419
    goto :goto_5

    .line 420
    :cond_f
    move v3, v4

    .line 421
    goto :goto_5

    .line 422
    :sswitch_2
    const-string v6, "tb"

    .line 424
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 427
    move-result v0

    .line 428
    if-nez v0, :cond_10

    .line 430
    goto :goto_5

    .line 431
    :cond_10
    const/4 v3, 0x0

    .line 432
    :goto_5
    packed-switch v3, :pswitch_data_0

    .line 435
    goto :goto_7

    .line 436
    :goto_6
    :pswitch_0
    move/from16 v17, v4

    .line 438
    goto :goto_8

    .line 439
    :pswitch_1
    move/from16 v17, v5

    .line 441
    goto :goto_8

    .line 442
    :cond_11
    :goto_7
    const/high16 v4, -0x80000000

    .line 444
    goto :goto_6

    .line 445
    :goto_8
    new-instance v7, Landroidx/media3/extractor/text/ttml/e;

    .line 447
    const/4 v11, 0x0

    .line 448
    const/4 v15, 0x1

    .line 449
    move/from16 v16, v1

    .line 451
    move v9, v14

    .line 452
    move v14, v2

    .line 453
    invoke-direct/range {v7 .. v17}, Landroidx/media3/extractor/text/ttml/e;-><init>(Ljava/lang/String;FFIIFFIFI)V

    .line 456
    return-object v7

    .line 396
    :sswitch_data_0
    .sparse-switch
        0xe6e -> :sswitch_2
        0x363874 -> :sswitch_1
        0x363928 -> :sswitch_0
    .end sparse-switch

    .line 432
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static o(Ljava/lang/String;)F
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/text/ttml/d;->n:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 10
    move-result v1

    .line 11
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 14
    const-string v3, "TtmlParser"

    .line 16
    if-nez v1, :cond_0

    .line 18
    const-string v0, "Invalid value for shear: "

    .line 20
    invoke-static {v0, p0, v3}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    return v2

    .line 24
    :cond_0
    const/4 v1, 0x1

    .line 25
    :try_start_0
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 35
    move-result v0

    .line 36
    const/high16 v1, -0x3d380000    # -100.0f

    .line 38
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 41
    move-result v0

    .line 42
    const/high16 v1, 0x42c80000    # 100.0f

    .line 44
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 47
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    return p0

    .line 49
    :catch_0
    move-exception v0

    .line 50
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    const-string v4, "Failed to parse shear: "

    .line 54
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object p0

    .line 64
    invoke-static {v3, p0, v0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    return v2
.end method

.method private static p(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;
    .locals 13

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, -0x1

    .line 4
    const/4 v3, 0x3

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x1

    .line 7
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    .line 10
    move-result v6

    .line 11
    const/4 v7, 0x0

    .line 12
    move v8, v7

    .line 13
    :goto_0
    if-ge v8, v6, :cond_20

    .line 15
    invoke-interface {p0, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    .line 18
    move-result-object v9

    .line 19
    invoke-interface {p0, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    .line 22
    move-result-object v10

    .line 23
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    const-string v11, "TtmlParser"

    .line 28
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 31
    move-result v12

    .line 32
    sparse-switch v12, :sswitch_data_0

    .line 35
    :goto_1
    move v10, v2

    .line 36
    goto/16 :goto_2

    .line 38
    :sswitch_0
    const-string v12, "multiRowAlign"

    .line 40
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result v10

    .line 44
    if-nez v10, :cond_0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const/16 v10, 0x10

    .line 49
    goto/16 :goto_2

    .line 51
    :sswitch_1
    const-string v12, "backgroundColor"

    .line 53
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v10

    .line 57
    if-nez v10, :cond_1

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/16 v10, 0xf

    .line 62
    goto/16 :goto_2

    .line 64
    :sswitch_2
    const-string v12, "rubyPosition"

    .line 66
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v10

    .line 70
    if-nez v10, :cond_2

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    const/16 v10, 0xe

    .line 75
    goto/16 :goto_2

    .line 77
    :sswitch_3
    const-string v12, "textEmphasis"

    .line 79
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result v10

    .line 83
    if-nez v10, :cond_3

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    const/16 v10, 0xd

    .line 88
    goto/16 :goto_2

    .line 90
    :sswitch_4
    const-string v12, "fontSize"

    .line 92
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    move-result v10

    .line 96
    if-nez v10, :cond_4

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    const/16 v10, 0xc

    .line 101
    goto/16 :goto_2

    .line 103
    :sswitch_5
    const-string v12, "textCombine"

    .line 105
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result v10

    .line 109
    if-nez v10, :cond_5

    .line 111
    goto :goto_1

    .line 112
    :cond_5
    const/16 v10, 0xb

    .line 114
    goto/16 :goto_2

    .line 116
    :sswitch_6
    const-string v12, "shear"

    .line 118
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    move-result v10

    .line 122
    if-nez v10, :cond_6

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    const/16 v10, 0xa

    .line 127
    goto/16 :goto_2

    .line 129
    :sswitch_7
    const-string v12, "color"

    .line 131
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    move-result v10

    .line 135
    if-nez v10, :cond_7

    .line 137
    goto :goto_1

    .line 138
    :cond_7
    const/16 v10, 0x9

    .line 140
    goto/16 :goto_2

    .line 142
    :sswitch_8
    const-string v12, "ruby"

    .line 144
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    move-result v10

    .line 148
    if-nez v10, :cond_8

    .line 150
    goto :goto_1

    .line 151
    :cond_8
    const/16 v10, 0x8

    .line 153
    goto/16 :goto_2

    .line 155
    :sswitch_9
    const-string v12, "id"

    .line 157
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v10

    .line 161
    if-nez v10, :cond_9

    .line 163
    goto/16 :goto_1

    .line 165
    :cond_9
    const/4 v10, 0x7

    .line 166
    goto :goto_2

    .line 167
    :sswitch_a
    const-string v12, "fontWeight"

    .line 169
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    move-result v10

    .line 173
    if-nez v10, :cond_a

    .line 175
    goto/16 :goto_1

    .line 177
    :cond_a
    const/4 v10, 0x6

    .line 178
    goto :goto_2

    .line 179
    :sswitch_b
    const-string v12, "textDecoration"

    .line 181
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    move-result v10

    .line 185
    if-nez v10, :cond_b

    .line 187
    goto/16 :goto_1

    .line 189
    :cond_b
    move v10, v0

    .line 190
    goto :goto_2

    .line 191
    :sswitch_c
    const-string v12, "origin"

    .line 193
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result v10

    .line 197
    if-nez v10, :cond_c

    .line 199
    goto/16 :goto_1

    .line 201
    :cond_c
    move v10, v1

    .line 202
    goto :goto_2

    .line 203
    :sswitch_d
    const-string v12, "textAlign"

    .line 205
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    move-result v10

    .line 209
    if-nez v10, :cond_d

    .line 211
    goto/16 :goto_1

    .line 213
    :cond_d
    move v10, v3

    .line 214
    goto :goto_2

    .line 215
    :sswitch_e
    const-string v12, "fontFamily"

    .line 217
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    move-result v10

    .line 221
    if-nez v10, :cond_e

    .line 223
    goto/16 :goto_1

    .line 225
    :cond_e
    move v10, v4

    .line 226
    goto :goto_2

    .line 227
    :sswitch_f
    const-string v12, "extent"

    .line 229
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    move-result v10

    .line 233
    if-nez v10, :cond_f

    .line 235
    goto/16 :goto_1

    .line 237
    :cond_f
    move v10, v5

    .line 238
    goto :goto_2

    .line 239
    :sswitch_10
    const-string v12, "fontStyle"

    .line 241
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 244
    move-result v10

    .line 245
    if-nez v10, :cond_10

    .line 247
    goto/16 :goto_1

    .line 249
    :cond_10
    move v10, v7

    .line 250
    :goto_2
    packed-switch v10, :pswitch_data_0

    .line 253
    goto/16 :goto_7

    .line 255
    :pswitch_0
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 258
    move-result-object p1

    .line 259
    invoke-static {v9}, Landroidx/media3/extractor/text/ttml/d;->g(Ljava/lang/String;)Landroid/text/Layout$Alignment;

    .line 262
    move-result-object v9

    .line 263
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->H(Landroid/text/Layout$Alignment;)Landroidx/media3/extractor/text/ttml/g;

    .line 266
    goto/16 :goto_7

    .line 268
    :pswitch_1
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 271
    move-result-object p1

    .line 272
    :try_start_0
    invoke-static {v9}, Landroidx/media3/common/util/o;->c(Ljava/lang/String;)I

    .line 275
    move-result v10

    .line 276
    invoke-virtual {p1, v10}, Landroidx/media3/extractor/text/ttml/g;->x(I)Landroidx/media3/extractor/text/ttml/g;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 279
    goto/16 :goto_7

    .line 281
    :catch_0
    const-string v10, "Failed parsing background value: "

    .line 283
    invoke-static {v10, v9, v11}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    goto/16 :goto_7

    .line 288
    :pswitch_2
    invoke-static {v9}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    move-result-object v9

    .line 292
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    const-string v10, "before"

    .line 297
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 300
    move-result v10

    .line 301
    if-nez v10, :cond_12

    .line 303
    const-string v10, "after"

    .line 305
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    move-result v9

    .line 309
    if-nez v9, :cond_11

    .line 311
    goto/16 :goto_7

    .line 313
    :cond_11
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 316
    move-result-object p1

    .line 317
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/text/ttml/g;->J(I)Landroidx/media3/extractor/text/ttml/g;

    .line 320
    goto/16 :goto_7

    .line 322
    :cond_12
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 325
    move-result-object p1

    .line 326
    invoke-virtual {p1, v5}, Landroidx/media3/extractor/text/ttml/g;->J(I)Landroidx/media3/extractor/text/ttml/g;

    .line 329
    goto/16 :goto_7

    .line 331
    :pswitch_3
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 334
    move-result-object p1

    .line 335
    invoke-static {v9}, Landroidx/media3/extractor/text/ttml/b;->a(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/b;

    .line 338
    move-result-object v9

    .line 339
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->O(Landroidx/media3/extractor/text/ttml/b;)Landroidx/media3/extractor/text/ttml/g;

    .line 342
    goto/16 :goto_7

    .line 344
    :pswitch_4
    :try_start_1
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 347
    move-result-object p1

    .line 348
    invoke-static {v9, p1}, Landroidx/media3/extractor/text/ttml/d;->i(Ljava/lang/String;Landroidx/media3/extractor/text/ttml/g;)V
    :try_end_1
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_1 .. :try_end_1} :catch_1

    .line 351
    goto/16 :goto_7

    .line 353
    :catch_1
    const-string v10, "Failed parsing fontSize value: "

    .line 355
    invoke-static {v10, v9, v11}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    goto/16 :goto_7

    .line 360
    :pswitch_5
    invoke-static {v9}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 363
    move-result-object v9

    .line 364
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    const-string v10, "all"

    .line 369
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 372
    move-result v10

    .line 373
    if-nez v10, :cond_14

    .line 375
    const-string v10, "none"

    .line 377
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    move-result v9

    .line 381
    if-nez v9, :cond_13

    .line 383
    goto/16 :goto_7

    .line 385
    :cond_13
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 388
    move-result-object p1

    .line 389
    invoke-virtual {p1, v7}, Landroidx/media3/extractor/text/ttml/g;->N(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 392
    goto/16 :goto_7

    .line 394
    :cond_14
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 397
    move-result-object p1

    .line 398
    invoke-virtual {p1, v5}, Landroidx/media3/extractor/text/ttml/g;->N(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 401
    goto/16 :goto_7

    .line 403
    :pswitch_6
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 406
    move-result-object p1

    .line 407
    invoke-static {v9}, Landroidx/media3/extractor/text/ttml/d;->o(Ljava/lang/String;)F

    .line 410
    move-result v9

    .line 411
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->L(F)Landroidx/media3/extractor/text/ttml/g;

    .line 414
    goto/16 :goto_7

    .line 416
    :pswitch_7
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 419
    move-result-object p1

    .line 420
    :try_start_2
    invoke-static {v9}, Landroidx/media3/common/util/o;->c(Ljava/lang/String;)I

    .line 423
    move-result v10

    .line 424
    invoke-virtual {p1, v10}, Landroidx/media3/extractor/text/ttml/g;->A(I)Landroidx/media3/extractor/text/ttml/g;
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 427
    goto/16 :goto_7

    .line 429
    :catch_2
    const-string v10, "Failed parsing color value: "

    .line 431
    invoke-static {v10, v9, v11}, Landroidx/media3/common/util/l;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 434
    goto/16 :goto_7

    .line 436
    :pswitch_8
    invoke-static {v9}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 439
    move-result-object v9

    .line 440
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 443
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 446
    move-result v10

    .line 447
    sparse-switch v10, :sswitch_data_1

    .line 450
    :goto_3
    move v9, v2

    .line 451
    goto :goto_4

    .line 452
    :sswitch_11
    const-string v10, "text"

    .line 454
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 457
    move-result v9

    .line 458
    if-nez v9, :cond_15

    .line 460
    goto :goto_3

    .line 461
    :cond_15
    move v9, v0

    .line 462
    goto :goto_4

    .line 463
    :sswitch_12
    const-string v10, "base"

    .line 465
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 468
    move-result v9

    .line 469
    if-nez v9, :cond_16

    .line 471
    goto :goto_3

    .line 472
    :cond_16
    move v9, v1

    .line 473
    goto :goto_4

    .line 474
    :sswitch_13
    const-string v10, "textContainer"

    .line 476
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    move-result v9

    .line 480
    if-nez v9, :cond_17

    .line 482
    goto :goto_3

    .line 483
    :cond_17
    move v9, v3

    .line 484
    goto :goto_4

    .line 485
    :sswitch_14
    const-string v10, "delimiter"

    .line 487
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 490
    move-result v9

    .line 491
    if-nez v9, :cond_18

    .line 493
    goto :goto_3

    .line 494
    :cond_18
    move v9, v4

    .line 495
    goto :goto_4

    .line 496
    :sswitch_15
    const-string v10, "container"

    .line 498
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 501
    move-result v9

    .line 502
    if-nez v9, :cond_19

    .line 504
    goto :goto_3

    .line 505
    :cond_19
    move v9, v5

    .line 506
    goto :goto_4

    .line 507
    :sswitch_16
    const-string v10, "baseContainer"

    .line 509
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 512
    move-result v9

    .line 513
    if-nez v9, :cond_1a

    .line 515
    goto :goto_3

    .line 516
    :cond_1a
    move v9, v7

    .line 517
    :goto_4
    packed-switch v9, :pswitch_data_1

    .line 520
    goto/16 :goto_7

    .line 522
    :pswitch_9
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 525
    move-result-object p1

    .line 526
    invoke-virtual {p1, v3}, Landroidx/media3/extractor/text/ttml/g;->K(I)Landroidx/media3/extractor/text/ttml/g;

    .line 529
    goto/16 :goto_7

    .line 531
    :pswitch_a
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 534
    move-result-object p1

    .line 535
    invoke-virtual {p1, v1}, Landroidx/media3/extractor/text/ttml/g;->K(I)Landroidx/media3/extractor/text/ttml/g;

    .line 538
    goto/16 :goto_7

    .line 540
    :pswitch_b
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 543
    move-result-object p1

    .line 544
    invoke-virtual {p1, v5}, Landroidx/media3/extractor/text/ttml/g;->K(I)Landroidx/media3/extractor/text/ttml/g;

    .line 547
    goto/16 :goto_7

    .line 549
    :pswitch_c
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 552
    move-result-object p1

    .line 553
    invoke-virtual {p1, v4}, Landroidx/media3/extractor/text/ttml/g;->K(I)Landroidx/media3/extractor/text/ttml/g;

    .line 556
    goto/16 :goto_7

    .line 558
    :pswitch_d
    const-string v10, "style"

    .line 560
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 563
    move-result-object v11

    .line 564
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 567
    move-result v10

    .line 568
    if-eqz v10, :cond_1f

    .line 570
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 573
    move-result-object p1

    .line 574
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->E(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;

    .line 577
    goto/16 :goto_7

    .line 579
    :pswitch_e
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 582
    move-result-object p1

    .line 583
    const-string v10, "bold"

    .line 585
    invoke-virtual {v10, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 588
    move-result v9

    .line 589
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->y(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 592
    goto/16 :goto_7

    .line 594
    :pswitch_f
    invoke-static {v9}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 597
    move-result-object v9

    .line 598
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 601
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 604
    move-result v10

    .line 605
    sparse-switch v10, :sswitch_data_2

    .line 608
    :goto_5
    move v9, v2

    .line 609
    goto :goto_6

    .line 610
    :sswitch_17
    const-string v10, "linethrough"

    .line 612
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 615
    move-result v9

    .line 616
    if-nez v9, :cond_1b

    .line 618
    goto :goto_5

    .line 619
    :cond_1b
    move v9, v3

    .line 620
    goto :goto_6

    .line 621
    :sswitch_18
    const-string v10, "nolinethrough"

    .line 623
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 626
    move-result v9

    .line 627
    if-nez v9, :cond_1c

    .line 629
    goto :goto_5

    .line 630
    :cond_1c
    move v9, v4

    .line 631
    goto :goto_6

    .line 632
    :sswitch_19
    const-string v10, "underline"

    .line 634
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 637
    move-result v9

    .line 638
    if-nez v9, :cond_1d

    .line 640
    goto :goto_5

    .line 641
    :cond_1d
    move v9, v5

    .line 642
    goto :goto_6

    .line 643
    :sswitch_1a
    const-string v10, "nounderline"

    .line 645
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 648
    move-result v9

    .line 649
    if-nez v9, :cond_1e

    .line 651
    goto :goto_5

    .line 652
    :cond_1e
    move v9, v7

    .line 653
    :goto_6
    packed-switch v9, :pswitch_data_2

    .line 656
    goto :goto_7

    .line 657
    :pswitch_10
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 660
    move-result-object p1

    .line 661
    invoke-virtual {p1, v5}, Landroidx/media3/extractor/text/ttml/g;->G(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 664
    goto :goto_7

    .line 665
    :pswitch_11
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 668
    move-result-object p1

    .line 669
    invoke-virtual {p1, v7}, Landroidx/media3/extractor/text/ttml/g;->G(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 672
    goto :goto_7

    .line 673
    :pswitch_12
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 676
    move-result-object p1

    .line 677
    invoke-virtual {p1, v5}, Landroidx/media3/extractor/text/ttml/g;->P(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 680
    goto :goto_7

    .line 681
    :pswitch_13
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 684
    move-result-object p1

    .line 685
    invoke-virtual {p1, v7}, Landroidx/media3/extractor/text/ttml/g;->P(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 688
    goto :goto_7

    .line 689
    :pswitch_14
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 692
    move-result-object p1

    .line 693
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->I(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;

    .line 696
    goto :goto_7

    .line 697
    :pswitch_15
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 700
    move-result-object p1

    .line 701
    invoke-static {v9}, Landroidx/media3/extractor/text/ttml/d;->g(Ljava/lang/String;)Landroid/text/Layout$Alignment;

    .line 704
    move-result-object v9

    .line 705
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->M(Landroid/text/Layout$Alignment;)Landroidx/media3/extractor/text/ttml/g;

    .line 708
    goto :goto_7

    .line 709
    :pswitch_16
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 712
    move-result-object p1

    .line 713
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->B(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;

    .line 716
    goto :goto_7

    .line 717
    :pswitch_17
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 720
    move-result-object p1

    .line 721
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->z(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;

    .line 724
    goto :goto_7

    .line 725
    :pswitch_18
    invoke-static {p1}, Landroidx/media3/extractor/text/ttml/d;->e(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;

    .line 728
    move-result-object p1

    .line 729
    const-string v10, "italic"

    .line 731
    invoke-virtual {v10, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 734
    move-result v9

    .line 735
    invoke-virtual {p1, v9}, Landroidx/media3/extractor/text/ttml/g;->F(Z)Landroidx/media3/extractor/text/ttml/g;

    .line 738
    :cond_1f
    :goto_7
    add-int/2addr v8, v5

    .line 739
    goto/16 :goto_0

    .line 741
    :cond_20
    return-object p1

    .line 32
    nop

    :sswitch_data_0
    .sparse-switch
        -0x5c71855e -> :sswitch_10
        -0x4cd540d6 -> :sswitch_f
        -0x48ff636d -> :sswitch_e
        -0x3f826a28 -> :sswitch_d
        -0x3c1e50da -> :sswitch_c
        -0x3468fa43 -> :sswitch_b
        -0x2bc67c59 -> :sswitch_a
        0xd1b -> :sswitch_9
        0x3595da -> :sswitch_8
        0x5a72f63 -> :sswitch_7
        0x6855ce1 -> :sswitch_6
        0x6909352 -> :sswitch_5
        0x15caa0f0 -> :sswitch_4
        0x36e741c9 -> :sswitch_3
        0x42841923 -> :sswitch_2
        0x4cb7f6d5 -> :sswitch_1
        0x6899f5a4 -> :sswitch_0
    .end sparse-switch

    .line 250
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 447
    :sswitch_data_1
    .sparse-switch
        -0x24de7f50 -> :sswitch_16
        -0x187eb37f -> :sswitch_15
        -0xeee99f9 -> :sswitch_14
        -0x81c562c -> :sswitch_13
        0x2e06d1 -> :sswitch_12
        0x36452d -> :sswitch_11
    .end sparse-switch

    .line 517
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_c
        :pswitch_9
    .end packed-switch

    .line 605
    :sswitch_data_2
    .sparse-switch
        -0x57195dd5 -> :sswitch_1a
        -0x3d363934 -> :sswitch_19
        0x36723ff0 -> :sswitch_18
        0x641ec051 -> :sswitch_17
    .end sparse-switch

    .line 653
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch
.end method

.method private static q(Ljava/lang/String;)[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 p0, 0x0

    .line 12
    new-array p0, p0, [Ljava/lang/String;

    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string v0, "\\s+"

    .line 17
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static r(Ljava/lang/String;Landroidx/media3/extractor/text/ttml/d$a;)J
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/text/SubtitleDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    sget-object v2, Landroidx/media3/extractor/text/ttml/d;->k:Ljava/util/regex/Pattern;

    .line 5
    invoke-virtual {v2, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 12
    move-result v3

    .line 13
    const-wide v4, 0x412e848000000000L    # 1000000.0

    .line 18
    const/4 v6, 0x2

    .line 19
    const/4 v7, 0x1

    .line 20
    if-eqz v3, :cond_3

    .line 22
    invoke-virtual {v2, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 32
    move-result-wide v7

    .line 33
    const-wide/16 v9, 0xe10

    .line 35
    mul-long/2addr v7, v9

    .line 36
    long-to-double v7, v7

    .line 37
    invoke-virtual {v2, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 47
    move-result-wide v9

    .line 48
    const-wide/16 v11, 0x3c

    .line 50
    mul-long/2addr v9, v11

    .line 51
    long-to-double v9, v9

    .line 52
    add-double/2addr v7, v9

    .line 53
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 63
    move-result-wide v9

    .line 64
    long-to-double v9, v9

    .line 65
    add-double/2addr v7, v9

    .line 66
    invoke-virtual {v2, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 69
    move-result-object p0

    .line 70
    const-wide/16 v0, 0x0

    .line 72
    if-eqz p0, :cond_0

    .line 74
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 77
    move-result-wide v9

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-wide v9, v0

    .line 80
    :goto_0
    add-double/2addr v7, v9

    .line 81
    const/4 p0, 0x5

    .line 82
    invoke-virtual {v2, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_1

    .line 88
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 91
    move-result-wide v9

    .line 92
    long-to-float p0, v9

    .line 93
    iget v3, p1, Landroidx/media3/extractor/text/ttml/d$a;->a:F

    .line 95
    div-float/2addr p0, v3

    .line 96
    float-to-double v9, p0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    move-wide v9, v0

    .line 99
    :goto_1
    add-double/2addr v7, v9

    .line 100
    const/4 p0, 0x6

    .line 101
    invoke-virtual {v2, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 104
    move-result-object p0

    .line 105
    if-eqz p0, :cond_2

    .line 107
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 110
    move-result-wide v0

    .line 111
    long-to-double v0, v0

    .line 112
    iget p0, p1, Landroidx/media3/extractor/text/ttml/d$a;->b:I

    .line 114
    int-to-double v2, p0

    .line 115
    div-double/2addr v0, v2

    .line 116
    iget p0, p1, Landroidx/media3/extractor/text/ttml/d$a;->a:F

    .line 118
    float-to-double p0, p0

    .line 119
    div-double/2addr v0, p0

    .line 120
    :cond_2
    add-double/2addr v7, v0

    .line 121
    mul-double/2addr v7, v4

    .line 122
    double-to-long p0, v7

    .line 123
    return-wide p0

    .line 124
    :cond_3
    sget-object v2, Landroidx/media3/extractor/text/ttml/d;->l:Ljava/util/regex/Pattern;

    .line 126
    invoke-virtual {v2, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_9

    .line 136
    invoke-virtual {v2, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 146
    move-result-wide v8

    .line 147
    invoke-virtual {v2, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 150
    move-result-object p0

    .line 151
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    const/4 v2, -0x1

    .line 155
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 158
    move-result v3

    .line 159
    sparse-switch v3, :sswitch_data_0

    .line 162
    :goto_2
    move v0, v2

    .line 163
    goto :goto_3

    .line 164
    :sswitch_0
    const-string v1, "ms"

    .line 166
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    move-result p0

    .line 170
    if-nez p0, :cond_8

    .line 172
    goto :goto_2

    .line 173
    :sswitch_1
    const-string v0, "t"

    .line 175
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    move-result p0

    .line 179
    if-nez p0, :cond_4

    .line 181
    goto :goto_2

    .line 182
    :cond_4
    move v0, v1

    .line 183
    goto :goto_3

    .line 184
    :sswitch_2
    const-string v0, "m"

    .line 186
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    move-result p0

    .line 190
    if-nez p0, :cond_5

    .line 192
    goto :goto_2

    .line 193
    :cond_5
    move v0, v6

    .line 194
    goto :goto_3

    .line 195
    :sswitch_3
    const-string v0, "h"

    .line 197
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    move-result p0

    .line 201
    if-nez p0, :cond_6

    .line 203
    goto :goto_2

    .line 204
    :cond_6
    move v0, v7

    .line 205
    goto :goto_3

    .line 206
    :sswitch_4
    const-string v0, "f"

    .line 208
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    move-result p0

    .line 212
    if-nez p0, :cond_7

    .line 214
    goto :goto_2

    .line 215
    :cond_7
    const/4 v0, 0x0

    .line 216
    :cond_8
    :goto_3
    packed-switch v0, :pswitch_data_0

    .line 219
    goto :goto_6

    .line 220
    :pswitch_0
    const-wide p0, 0x408f400000000000L    # 1000.0

    .line 225
    :goto_4
    div-double/2addr v8, p0

    .line 226
    goto :goto_6

    .line 227
    :pswitch_1
    iget p0, p1, Landroidx/media3/extractor/text/ttml/d$a;->c:I

    .line 229
    int-to-double p0, p0

    .line 230
    goto :goto_4

    .line 231
    :pswitch_2
    const-wide/high16 p0, 0x404e000000000000L    # 60.0

    .line 233
    :goto_5
    mul-double/2addr v8, p0

    .line 234
    goto :goto_6

    .line 235
    :pswitch_3
    const-wide p0, 0x40ac200000000000L    # 3600.0

    .line 240
    goto :goto_5

    .line 241
    :pswitch_4
    iget p0, p1, Landroidx/media3/extractor/text/ttml/d$a;->a:F

    .line 243
    float-to-double p0, p0

    .line 244
    goto :goto_4

    .line 245
    :goto_6
    mul-double/2addr v8, v4

    .line 246
    double-to-long p0, v8

    .line 247
    return-wide p0

    .line 248
    :cond_9
    new-instance p1, Landroidx/media3/extractor/text/SubtitleDecoderException;

    .line 250
    const-string v0, "Malformed time expression: "

    .line 252
    invoke-static {v0, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 255
    move-result-object p0

    .line 256
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 259
    throw p1

    .line 159
    nop

    :sswitch_data_0
    .sparse-switch
        0x66 -> :sswitch_4
        0x68 -> :sswitch_3
        0x6d -> :sswitch_2
        0x74 -> :sswitch_1
        0xda6 -> :sswitch_0
    .end sparse-switch

    .line 216
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static s(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/extractor/text/ttml/d$b;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "extent"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/util/d2;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p0, :cond_0

    .line 10
    return-object v0

    .line 11
    :cond_0
    sget-object v1, Landroidx/media3/extractor/text/ttml/d;->p:Ljava/util/regex/Pattern;

    .line 13
    invoke-virtual {v1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 20
    move-result v2

    .line 21
    const-string v3, "TtmlParser"

    .line 23
    if-nez v2, :cond_1

    .line 25
    const-string v1, "Ignoring non-pixel tts extent: "

    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    move-result-object p0

    .line 31
    invoke-static {v3, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    return-object v0

    .line 35
    :cond_1
    const/4 v2, 0x1

    .line 36
    :try_start_0
    invoke-virtual {v1, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    move-result v2

    .line 47
    const/4 v4, 0x2

    .line 48
    invoke-virtual {v1, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 58
    move-result v1

    .line 59
    new-instance v4, Landroidx/media3/extractor/text/ttml/d$b;

    .line 61
    invoke-direct {v4, v2, v1}, Landroidx/media3/extractor/text/ttml/d$b;-><init>(II)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    return-object v4

    .line 65
    :catch_0
    const-string v1, "Ignoring malformed tts extent: "

    .line 67
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    move-result-object p0

    .line 71
    invoke-static {v3, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    return-object v0
.end method


# virtual methods
.method public a([BIILandroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Landroidx/media3/extractor/text/q$b;",
            "Landroidx/media3/common/util/r<",
            "Landroidx/media3/extractor/text/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/extractor/text/ttml/d;->d([BII)Landroidx/media3/extractor/text/j;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p4, p5}, Landroidx/media3/extractor/text/h;->c(Landroidx/media3/extractor/text/j;Landroidx/media3/extractor/text/q$b;Landroidx/media3/common/util/r;)V

    .line 8
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public d([BII)Landroidx/media3/extractor/text/j;
    .locals 16

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    move-object/from16 v1, p0

    .line 5
    :try_start_0
    iget-object v2, v1, Landroidx/media3/extractor/text/ttml/d;->a:Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 7
    invoke-virtual {v2}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 10
    move-result-object v3

    .line 11
    new-instance v4, Ljava/util/HashMap;

    .line 13
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 21
    new-instance v8, Ljava/util/HashMap;

    .line 23
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 26
    new-instance v2, Landroidx/media3/extractor/text/ttml/e;

    .line 28
    invoke-direct {v2, v0}, Landroidx/media3/extractor/text/ttml/e;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v7, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 36
    move-object/from16 v2, p1

    .line 38
    move/from16 v5, p2

    .line 40
    move/from16 v6, p3

    .line 42
    invoke-direct {v0, v2, v5, v6}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-interface {v3, v0, v2}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 49
    new-instance v9, Ljava/util/ArrayDeque;

    .line 51
    invoke-direct {v9}, Ljava/util/ArrayDeque;-><init>()V

    .line 54
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 57
    move-result v0

    .line 58
    sget-object v5, Landroidx/media3/extractor/text/ttml/d;->s:Landroidx/media3/extractor/text/ttml/d$a;

    .line 60
    const/4 v6, 0x0

    .line 61
    move v11, v6

    .line 62
    const/16 v12, 0xf

    .line 64
    move-object v6, v5

    .line 65
    move-object v5, v2

    .line 66
    :goto_0
    const/4 v13, 0x1

    .line 67
    if-eq v0, v13, :cond_b

    .line 69
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 72
    move-result-object v13

    .line 73
    check-cast v13, Landroidx/media3/extractor/text/ttml/c;

    .line 75
    const/4 v15, 0x2

    .line 76
    if-nez v11, :cond_8

    .line 78
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 81
    move-result-object v14
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    const-string v10, "tt"

    .line 84
    if-ne v0, v15, :cond_4

    .line 86
    :try_start_1
    invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_0

    .line 92
    invoke-static {v3}, Landroidx/media3/extractor/text/ttml/d;->j(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/extractor/text/ttml/d$a;

    .line 95
    move-result-object v6

    .line 96
    const/16 v15, 0xf

    .line 98
    invoke-static {v3, v15}, Landroidx/media3/extractor/text/ttml/d;->h(Lorg/xmlpull/v1/XmlPullParser;I)I

    .line 101
    move-result v12

    .line 102
    invoke-static {v3}, Landroidx/media3/extractor/text/ttml/d;->s(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/extractor/text/ttml/d$b;

    .line 105
    move-result-object v5

    .line 106
    :goto_1
    move-object v10, v6

    .line 107
    move-object v6, v5

    .line 108
    move v5, v12

    .line 109
    goto :goto_2

    .line 110
    :catch_0
    move-exception v0

    .line 111
    goto/16 :goto_7

    .line 113
    :catch_1
    move-exception v0

    .line 114
    goto/16 :goto_8

    .line 116
    :cond_0
    const/16 v15, 0xf

    .line 118
    goto :goto_1

    .line 119
    :goto_2
    invoke-static {v14}, Landroidx/media3/extractor/text/ttml/d;->f(Ljava/lang/String;)Z

    .line 122
    move-result v0
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 123
    const-string v12, "TtmlParser"

    .line 125
    if-nez v0, :cond_2

    .line 127
    :try_start_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    const-string v13, "Ignoring unsupported tag: "

    .line 134
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 140
    move-result-object v13

    .line 141
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    move-result-object v0

    .line 148
    invoke-static {v12, v0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    :goto_3
    add-int/lit8 v11, v11, 0x1

    .line 153
    :cond_1
    :goto_4
    move v12, v5

    .line 154
    move-object v5, v6

    .line 155
    move-object v6, v10

    .line 156
    goto :goto_5

    .line 157
    :cond_2
    const-string v0, "head"

    .line 159
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_3

    .line 165
    invoke-static/range {v3 .. v8}, Landroidx/media3/extractor/text/ttml/d;->k(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/Map;ILandroidx/media3/extractor/text/ttml/d$b;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 168
    goto :goto_4

    .line 169
    :cond_3
    :try_start_3
    invoke-static {v3, v13, v7, v10}, Landroidx/media3/extractor/text/ttml/d;->m(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/extractor/text/ttml/c;Ljava/util/Map;Landroidx/media3/extractor/text/ttml/d$a;)Landroidx/media3/extractor/text/ttml/c;

    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {v9, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 176
    if-eqz v13, :cond_1

    .line 178
    invoke-virtual {v13, v0}, Landroidx/media3/extractor/text/ttml/c;->a(Landroidx/media3/extractor/text/ttml/c;)V
    :try_end_3
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 181
    goto :goto_4

    .line 182
    :catch_2
    move-exception v0

    .line 183
    :try_start_4
    const-string v13, "Suppressing parser error"

    .line 185
    invoke-static {v12, v13, v0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 188
    goto :goto_3

    .line 189
    :cond_4
    const/16 v15, 0xf

    .line 191
    const/4 v14, 0x4

    .line 192
    if-ne v0, v14, :cond_5

    .line 194
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 200
    move-result-object v0

    .line 201
    invoke-static {v0}, Landroidx/media3/extractor/text/ttml/c;->d(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/c;

    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v13, v0}, Landroidx/media3/extractor/text/ttml/c;->a(Landroidx/media3/extractor/text/ttml/c;)V

    .line 208
    goto :goto_5

    .line 209
    :cond_5
    const/4 v13, 0x3

    .line 210
    if-ne v0, v13, :cond_7

    .line 212
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_6

    .line 222
    new-instance v2, Landroidx/media3/extractor/text/ttml/h;

    .line 224
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Landroidx/media3/extractor/text/ttml/c;

    .line 230
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    invoke-direct {v2, v0, v4, v7, v8}, Landroidx/media3/extractor/text/ttml/h;-><init>(Landroidx/media3/extractor/text/ttml/c;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V

    .line 236
    :cond_6
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 239
    :cond_7
    :goto_5
    move v10, v15

    .line 240
    goto :goto_6

    .line 241
    :cond_8
    const/16 v10, 0xf

    .line 243
    if-ne v0, v15, :cond_9

    .line 245
    add-int/lit8 v11, v11, 0x1

    .line 247
    goto :goto_6

    .line 248
    :cond_9
    const/4 v13, 0x3

    .line 249
    if-ne v0, v13, :cond_a

    .line 251
    add-int/lit8 v11, v11, -0x1

    .line 253
    :cond_a
    :goto_6
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 256
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 259
    move-result v0

    .line 260
    goto/16 :goto_0

    .line 262
    :cond_b
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 265
    return-object v2

    .line 266
    :goto_7
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 268
    const-string v3, "Unexpected error when reading input."

    .line 270
    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 273
    throw v2

    .line 274
    :goto_8
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 276
    const-string v3, "Unable to decode source"

    .line 278
    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 281
    throw v2
.end method
