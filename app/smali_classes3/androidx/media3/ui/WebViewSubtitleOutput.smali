.class final Landroidx/media3/ui/WebViewSubtitleOutput;
.super Landroid/widget/FrameLayout;
.source "WebViewSubtitleOutput.java"

# interfaces
.implements Landroidx/media3/ui/SubtitleView$a;


# static fields
.field private static final h:F = 1.2f

.field private static final i:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/ui/CanvasSubtitleOutput;

.field private final b:Landroid/webkit/WebView;

.field private c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;"
        }
    .end annotation
.end field

.field private d:Landroidx/media3/ui/c;

.field private e:F

.field private f:I

.field private g:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "default_bg"

    sput-object v0, Landroidx/media3/ui/WebViewSubtitleOutput;->i:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/media3/ui/WebViewSubtitleOutput;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->c:Ljava/util/List;

    .line 4
    sget-object v0, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    iput-object v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->d:Landroidx/media3/ui/c;

    const v0, 0x3d5a511a    # 0.0533f

    .line 5
    iput v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->e:F

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->f:I

    const v1, 0x3da3d70a    # 0.08f

    .line 7
    iput v1, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->g:F

    .line 8
    new-instance v1, Landroidx/media3/ui/CanvasSubtitleOutput;

    invoke-direct {v1, p1, p2}, Landroidx/media3/ui/CanvasSubtitleOutput;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object v1, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->a:Landroidx/media3/ui/CanvasSubtitleOutput;

    .line 9
    new-instance v2, Landroidx/media3/ui/WebViewSubtitleOutput$a;

    invoke-direct {v2, p0, p1, p2}, Landroidx/media3/ui/WebViewSubtitleOutput$a;-><init>(Landroidx/media3/ui/WebViewSubtitleOutput;Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object v2, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->b:Landroid/webkit/WebView;

    .line 10
    invoke-virtual {v2, v0}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 11
    invoke-virtual {v2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    .line 12
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 13
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method

.method private static b(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const/16 p0, -0x64

    .line 11
    return p0

    .line 12
    :cond_1
    const/16 p0, -0x32

    .line 14
    return p0
.end method

.method private static c(Landroid/text/Layout$Alignment;)Ljava/lang/String;
    .locals 2
    .param p0    # Landroid/text/Layout$Alignment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "center"

    .line 3
    if-nez p0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v1, Landroidx/media3/ui/WebViewSubtitleOutput$b;->a:[I

    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p0

    .line 12
    aget p0, v1, p0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq p0, v1, :cond_2

    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p0, v1, :cond_1

    .line 20
    return-object v0

    .line 21
    :cond_1
    const-string p0, "end"

    .line 23
    return-object p0

    .line 24
    :cond_2
    const-string p0, "start"

    .line 26
    return-object p0
.end method

.method private static d(Landroidx/media3/ui/c;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/c;->d:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_3

    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_2

    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_1

    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    const-string p0, "unset"

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget p0, p0, Landroidx/media3/ui/c;->e:I

    .line 20
    invoke-static {p0}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 27
    move-result-object p0

    .line 28
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 30
    const-string v1, "-0.05em -0.05em 0.15em %s"

    .line 32
    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_1
    iget p0, p0, Landroidx/media3/ui/c;->e:I

    .line 39
    invoke-static {p0}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 46
    move-result-object p0

    .line 47
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 49
    const-string v1, "0.06em 0.08em 0.15em %s"

    .line 51
    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_2
    iget p0, p0, Landroidx/media3/ui/c;->e:I

    .line 58
    invoke-static {p0}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 61
    move-result-object p0

    .line 62
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 65
    move-result-object p0

    .line 66
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 68
    const-string v1, "0.1em 0.12em 0.15em %s"

    .line 70
    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_3
    iget p0, p0, Landroidx/media3/ui/c;->e:I

    .line 77
    invoke-static {p0}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 80
    move-result-object p0

    .line 81
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 84
    move-result-object p0

    .line 85
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 87
    const-string v1, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s"

    .line 89
    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method

.method private e(IF)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 12
    move-result v2

    .line 13
    sub-int/2addr v1, v2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 17
    move-result v2

    .line 18
    sub-int/2addr v1, v2

    .line 19
    invoke-static {p1, p2, v0, v1}, Landroidx/media3/ui/b1;->f(IFII)F

    .line 22
    move-result p1

    .line 23
    const p2, -0x800001

    .line 26
    cmpl-float p2, p1, p2

    .line 28
    if-nez p2, :cond_0

    .line 30
    const-string p1, "unset"

    .line 32
    return-object p1

    .line 33
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 44
    move-result-object p2

    .line 45
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    .line 47
    div-float/2addr p1, p2

    .line 48
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    move-result-object p1

    .line 52
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    const-string p2, "%.2fpx"

    .line 58
    invoke-static {p2, p1}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method private static f(I)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    const-string p0, "horizontal-tb"

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "vertical-lr"

    .line 12
    return-object p0

    .line 13
    :cond_1
    const-string p0, "vertical-rl"

    .line 15
    return-object p0
.end method

.method private static h(Landroidx/media3/common/text/a;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/text/a;->q:F

    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v1, v0, v1

    .line 6
    if-eqz v1, :cond_2

    .line 8
    iget p0, p0, Landroidx/media3/common/text/a;->p:I

    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p0, v1, :cond_1

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne p0, v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string p0, "skewX"

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const-string p0, "skewY"

    .line 22
    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 25
    move-result-object v0

    .line 26
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 29
    move-result-object p0

    .line 30
    const-string v0, "%s(%.2fdeg)"

    .line 32
    invoke-static {v0, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_2
    const-string p0, ""

    .line 39
    return-object p0
.end method

.method private i()V
    .locals 32

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    iget-object v2, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->d:Landroidx/media3/ui/c;

    .line 10
    iget v2, v2, Landroidx/media3/ui/c;->a:I

    .line 12
    invoke-static {v2}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 15
    move-result-object v2

    .line 16
    iget v3, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->f:I

    .line 18
    iget v4, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->e:F

    .line 20
    invoke-direct {v0, v3, v4}, Landroidx/media3/ui/WebViewSubtitleOutput;->e(IF)Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    const v4, 0x3f99999a    # 1.2f

    .line 27
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 30
    move-result-object v5

    .line 31
    iget-object v6, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->d:Landroidx/media3/ui/c;

    .line 33
    invoke-static {v6}, Landroidx/media3/ui/WebViewSubtitleOutput;->d(Landroidx/media3/ui/c;)Ljava/lang/String;

    .line 36
    move-result-object v6

    .line 37
    filled-new-array {v2, v3, v5, v6}, [Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 43
    const-string v5, "<body><div style=\'-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;\'>"

    .line 45
    invoke-static {v3, v5, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    new-instance v2, Ljava/util/HashMap;

    .line 54
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 57
    const-string v5, "default_bg"

    .line 59
    invoke-static {v5}, Landroidx/media3/ui/i;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    move-result-object v6

    .line 63
    iget-object v7, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->d:Landroidx/media3/ui/c;

    .line 65
    iget v7, v7, Landroidx/media3/ui/c;->b:I

    .line 67
    invoke-static {v7}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 70
    move-result-object v7

    .line 71
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 74
    move-result-object v7

    .line 75
    const-string v8, "background-color:%s;"

    .line 77
    invoke-static {v3, v8, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v2, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    const/4 v3, 0x0

    .line 85
    move v6, v3

    .line 86
    :goto_0
    iget-object v7, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->c:Ljava/util/List;

    .line 88
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 91
    move-result v7

    .line 92
    const/4 v8, 0x1

    .line 93
    if-ge v6, v7, :cond_12

    .line 95
    iget-object v7, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->c:Ljava/util/List;

    .line 97
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    move-result-object v7

    .line 101
    check-cast v7, Landroidx/media3/common/text/a;

    .line 103
    iget v9, v7, Landroidx/media3/common/text/a;->h:F

    .line 105
    const v10, -0x800001

    .line 108
    cmpl-float v11, v9, v10

    .line 110
    const/high16 v12, 0x42c80000    # 100.0f

    .line 112
    if-eqz v11, :cond_0

    .line 114
    mul-float/2addr v9, v12

    .line 115
    goto :goto_1

    .line 116
    :cond_0
    const/high16 v9, 0x42480000    # 50.0f

    .line 118
    :goto_1
    iget v11, v7, Landroidx/media3/common/text/a;->i:I

    .line 120
    invoke-static {v11}, Landroidx/media3/ui/WebViewSubtitleOutput;->b(I)I

    .line 123
    move-result v11

    .line 124
    iget v13, v7, Landroidx/media3/common/text/a;->e:F

    .line 126
    cmpl-float v14, v13, v10

    .line 128
    const/high16 v15, 0x3f800000    # 1.0f

    .line 130
    move/from16 v16, v4

    .line 132
    const-string v4, "%.2f%%"

    .line 134
    if-eqz v14, :cond_4

    .line 136
    iget v14, v7, Landroidx/media3/common/text/a;->f:I

    .line 138
    if-eq v14, v8, :cond_2

    .line 140
    mul-float/2addr v13, v12

    .line 141
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 144
    move-result-object v13

    .line 145
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 148
    move-result-object v13

    .line 149
    sget-object v14, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 151
    invoke-static {v14, v4, v13}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    move-result-object v13

    .line 155
    iget v14, v7, Landroidx/media3/common/text/a;->p:I

    .line 157
    if-ne v14, v8, :cond_1

    .line 159
    iget v14, v7, Landroidx/media3/common/text/a;->g:I

    .line 161
    invoke-static {v14}, Landroidx/media3/ui/WebViewSubtitleOutput;->b(I)I

    .line 164
    move-result v14

    .line 165
    neg-int v14, v14

    .line 166
    goto :goto_2

    .line 167
    :cond_1
    iget v14, v7, Landroidx/media3/common/text/a;->g:I

    .line 169
    invoke-static {v14}, Landroidx/media3/ui/WebViewSubtitleOutput;->b(I)I

    .line 172
    move-result v14

    .line 173
    :goto_2
    move/from16 v17, v10

    .line 175
    move-object/from16 v22, v13

    .line 177
    move v10, v3

    .line 178
    goto :goto_4

    .line 179
    :cond_2
    const/4 v14, 0x0

    .line 180
    cmpl-float v14, v13, v14

    .line 182
    move/from16 v17, v10

    .line 184
    const-string v10, "%.2fem"

    .line 186
    if-ltz v14, :cond_3

    .line 188
    mul-float v13, v13, v16

    .line 190
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 193
    move-result-object v13

    .line 194
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 197
    move-result-object v13

    .line 198
    sget-object v14, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 200
    invoke-static {v14, v10, v13}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 203
    move-result-object v13

    .line 204
    move v10, v3

    .line 205
    move v14, v10

    .line 206
    :goto_3
    move-object/from16 v22, v13

    .line 208
    goto :goto_4

    .line 209
    :cond_3
    neg-float v13, v13

    .line 210
    sub-float/2addr v13, v15

    .line 211
    mul-float v13, v13, v16

    .line 213
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 216
    move-result-object v13

    .line 217
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 220
    move-result-object v13

    .line 221
    sget-object v14, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 223
    invoke-static {v14, v10, v13}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    move-result-object v13

    .line 227
    move v14, v3

    .line 228
    move v10, v8

    .line 229
    goto :goto_3

    .line 230
    :cond_4
    move/from16 v17, v10

    .line 232
    iget v10, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->g:F

    .line 234
    sub-float/2addr v15, v10

    .line 235
    mul-float/2addr v15, v12

    .line 236
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 239
    move-result-object v10

    .line 240
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 243
    move-result-object v10

    .line 244
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 246
    invoke-static {v13, v4, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 249
    move-result-object v13

    .line 250
    const/16 v14, -0x64

    .line 252
    move v10, v3

    .line 253
    goto :goto_3

    .line 254
    :goto_4
    iget v13, v7, Landroidx/media3/common/text/a;->j:F

    .line 256
    cmpl-float v15, v13, v17

    .line 258
    if-eqz v15, :cond_5

    .line 260
    mul-float/2addr v13, v12

    .line 261
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 264
    move-result-object v12

    .line 265
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 268
    move-result-object v12

    .line 269
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 271
    invoke-static {v13, v4, v12}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 274
    move-result-object v4

    .line 275
    :goto_5
    move-object/from16 v24, v4

    .line 277
    goto :goto_6

    .line 278
    :cond_5
    const-string v4, "fit-content"

    .line 280
    goto :goto_5

    .line 281
    :goto_6
    iget-object v4, v7, Landroidx/media3/common/text/a;->b:Landroid/text/Layout$Alignment;

    .line 283
    invoke-static {v4}, Landroidx/media3/ui/WebViewSubtitleOutput;->c(Landroid/text/Layout$Alignment;)Ljava/lang/String;

    .line 286
    move-result-object v25

    .line 287
    iget v4, v7, Landroidx/media3/common/text/a;->p:I

    .line 289
    invoke-static {v4}, Landroidx/media3/ui/WebViewSubtitleOutput;->f(I)Ljava/lang/String;

    .line 292
    move-result-object v26

    .line 293
    iget v4, v7, Landroidx/media3/common/text/a;->n:I

    .line 295
    iget v12, v7, Landroidx/media3/common/text/a;->o:F

    .line 297
    invoke-direct {v0, v4, v12}, Landroidx/media3/ui/WebViewSubtitleOutput;->e(IF)Ljava/lang/String;

    .line 300
    move-result-object v27

    .line 301
    iget-boolean v4, v7, Landroidx/media3/common/text/a;->l:Z

    .line 303
    if-eqz v4, :cond_6

    .line 305
    iget v4, v7, Landroidx/media3/common/text/a;->m:I

    .line 307
    goto :goto_7

    .line 308
    :cond_6
    iget-object v4, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->d:Landroidx/media3/ui/c;

    .line 310
    iget v4, v4, Landroidx/media3/ui/c;->c:I

    .line 312
    :goto_7
    invoke-static {v4}, Landroidx/media3/ui/i;->b(I)Ljava/lang/String;

    .line 315
    move-result-object v28

    .line 316
    iget v4, v7, Landroidx/media3/common/text/a;->p:I

    .line 318
    const-string v12, "right"

    .line 320
    const/4 v13, 0x2

    .line 321
    const-string v15, "top"

    .line 323
    const-string v17, "left"

    .line 325
    if-eq v4, v8, :cond_b

    .line 327
    if-eq v4, v13, :cond_8

    .line 329
    if-eqz v10, :cond_7

    .line 331
    const-string v15, "bottom"

    .line 333
    :cond_7
    move-object/from16 v21, v15

    .line 335
    move-object/from16 v19, v17

    .line 337
    goto :goto_a

    .line 338
    :cond_8
    if-eqz v10, :cond_9

    .line 340
    goto :goto_9

    .line 341
    :cond_9
    :goto_8
    move-object/from16 v12, v17

    .line 343
    :cond_a
    :goto_9
    move-object/from16 v21, v12

    .line 345
    move-object/from16 v19, v15

    .line 347
    goto :goto_a

    .line 348
    :cond_b
    if-eqz v10, :cond_a

    .line 350
    goto :goto_8

    .line 351
    :goto_a
    if-eq v4, v13, :cond_d

    .line 353
    if-ne v4, v8, :cond_c

    .line 355
    goto :goto_c

    .line 356
    :cond_c
    const-string v4, "width"

    .line 358
    :goto_b
    move-object/from16 v23, v4

    .line 360
    goto :goto_d

    .line 361
    :cond_d
    :goto_c
    const-string v4, "height"

    .line 363
    move/from16 v23, v14

    .line 365
    move v14, v11

    .line 366
    move/from16 v11, v23

    .line 368
    goto :goto_b

    .line 369
    :goto_d
    iget-object v4, v7, Landroidx/media3/common/text/a;->a:Ljava/lang/CharSequence;

    .line 371
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 374
    move-result-object v10

    .line 375
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 378
    move-result-object v10

    .line 379
    invoke-virtual {v10}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 382
    move-result-object v10

    .line 383
    iget v10, v10, Landroid/util/DisplayMetrics;->density:F

    .line 385
    invoke-static {v4, v10}, Landroidx/media3/ui/v0;->a(Ljava/lang/CharSequence;F)Landroidx/media3/ui/v0$b;

    .line 388
    move-result-object v4

    .line 389
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 392
    move-result-object v10

    .line 393
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 396
    move-result-object v10

    .line 397
    :goto_e
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 400
    move-result v12

    .line 401
    if-eqz v12, :cond_10

    .line 403
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 406
    move-result-object v12

    .line 407
    check-cast v12, Ljava/lang/String;

    .line 409
    invoke-virtual {v2, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    move-result-object v13

    .line 413
    check-cast v13, Ljava/lang/String;

    .line 415
    invoke-virtual {v2, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 418
    move-result-object v13

    .line 419
    check-cast v13, Ljava/lang/String;

    .line 421
    if-eqz v13, :cond_f

    .line 423
    invoke-virtual {v2, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 426
    move-result-object v12

    .line 427
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 430
    move-result v12

    .line 431
    if-eqz v12, :cond_e

    .line 433
    goto :goto_f

    .line 434
    :cond_e
    move v12, v3

    .line 435
    goto :goto_10

    .line 436
    :cond_f
    :goto_f
    move v12, v8

    .line 437
    :goto_10
    invoke-static {v12}, Lcom/google/common/base/j0;->g0(Z)V

    .line 440
    goto :goto_e

    .line 441
    :cond_10
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 444
    move-result-object v18

    .line 445
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 448
    move-result-object v20

    .line 449
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    move-result-object v29

    .line 453
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 456
    move-result-object v30

    .line 457
    invoke-static {v7}, Landroidx/media3/ui/WebViewSubtitleOutput;->h(Landroidx/media3/common/text/a;)Ljava/lang/String;

    .line 460
    move-result-object v31

    .line 461
    filled-new-array/range {v18 .. v31}, [Ljava/lang/Object;

    .line 464
    move-result-object v8

    .line 465
    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 467
    const-string v10, "<div style=\'position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;\'>"

    .line 469
    invoke-static {v9, v10, v8}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 472
    move-result-object v8

    .line 473
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 479
    move-result-object v8

    .line 480
    const-string v10, "<span class=\'%s\'>"

    .line 482
    invoke-static {v9, v10, v8}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 485
    move-result-object v8

    .line 486
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    iget-object v7, v7, Landroidx/media3/common/text/a;->c:Landroid/text/Layout$Alignment;

    .line 491
    if-eqz v7, :cond_11

    .line 493
    invoke-static {v7}, Landroidx/media3/ui/WebViewSubtitleOutput;->c(Landroid/text/Layout$Alignment;)Ljava/lang/String;

    .line 496
    move-result-object v7

    .line 497
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 500
    move-result-object v7

    .line 501
    const-string v8, "<span style=\'display:inline-block; text-align:%s;\'>"

    .line 503
    invoke-static {v9, v8, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 506
    move-result-object v7

    .line 507
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    iget-object v4, v4, Landroidx/media3/ui/v0$b;->a:Ljava/lang/String;

    .line 512
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    const-string v4, "</span>"

    .line 517
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    goto :goto_11

    .line 521
    :cond_11
    iget-object v4, v4, Landroidx/media3/ui/v0$b;->a:Ljava/lang/String;

    .line 523
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    :goto_11
    const-string v4, "</span></div>"

    .line 528
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 531
    add-int/lit8 v6, v6, 0x1

    .line 533
    move/from16 v4, v16

    .line 535
    goto/16 :goto_0

    .line 537
    :cond_12
    const-string v4, "</div></body></html>"

    .line 539
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    new-instance v4, Ljava/lang/StringBuilder;

    .line 544
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 547
    const-string v5, "<html><head><style>"

    .line 549
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 555
    move-result-object v5

    .line 556
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 559
    move-result-object v5

    .line 560
    :goto_12
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 563
    move-result v6

    .line 564
    if-eqz v6, :cond_13

    .line 566
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 569
    move-result-object v6

    .line 570
    check-cast v6, Ljava/lang/String;

    .line 572
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    const-string v7, "{"

    .line 577
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 583
    move-result-object v6

    .line 584
    check-cast v6, Ljava/lang/String;

    .line 586
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 589
    const-string v6, "}"

    .line 591
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 594
    goto :goto_12

    .line 595
    :cond_13
    const-string v2, "</style></head>"

    .line 597
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 600
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->insert(ILjava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 603
    iget-object v2, v0, Landroidx/media3/ui/WebViewSubtitleOutput;->b:Landroid/webkit/WebView;

    .line 605
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 608
    move-result-object v1

    .line 609
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 611
    invoke-virtual {v1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 614
    move-result-object v1

    .line 615
    invoke-static {v1, v8}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 618
    move-result-object v1

    .line 619
    const-string v3, "text/html"

    .line 621
    const-string v4, "base64"

    .line 623
    invoke-virtual {v2, v1, v3, v4}, Landroid/webkit/WebView;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 626
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;Landroidx/media3/ui/c;FIF)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;",
            "Landroidx/media3/ui/c;",
            "FIF)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->d:Landroidx/media3/ui/c;

    .line 3
    iput p3, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->e:F

    .line 5
    iput p4, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->f:I

    .line 7
    iput p5, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->g:F

    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    move-result v3

    .line 24
    if-ge v2, v3, :cond_1

    .line 26
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroidx/media3/common/text/a;

    .line 32
    iget-object v4, v3, Landroidx/media3/common/text/a;->d:Landroid/graphics/Bitmap;

    .line 34
    if-eqz v4, :cond_0

    .line 36
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object p1, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->c:Ljava/util/List;

    .line 48
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 54
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_3

    .line 60
    :cond_2
    iput-object v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->c:Ljava/util/List;

    .line 62
    invoke-direct {p0}, Landroidx/media3/ui/WebViewSubtitleOutput;->i()V

    .line 65
    :cond_3
    iget-object v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->a:Landroidx/media3/ui/CanvasSubtitleOutput;

    .line 67
    move-object v2, p2

    .line 68
    move v3, p3

    .line 69
    move v4, p4

    .line 70
    move v5, p5

    .line 71
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/ui/CanvasSubtitleOutput;->a(Ljava/util/List;Landroidx/media3/ui/c;FIF)V

    .line 74
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 77
    return-void
.end method

.method public g()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/WebViewSubtitleOutput;->b:Landroid/webkit/WebView;

    .line 3
    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    .line 6
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    if-eqz p2, :cond_0

    .line 8
    iget-object p2, p1, Landroidx/media3/ui/WebViewSubtitleOutput;->c:Ljava/util/List;

    .line 10
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_0

    .line 16
    invoke-direct {p0}, Landroidx/media3/ui/WebViewSubtitleOutput;->i()V

    .line 19
    :cond_0
    return-void
.end method
