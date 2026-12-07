.class public Lcom/google/android/material/resources/d;
.super Ljava/lang/Object;
.source "TextAppearance.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final t:Ljava/lang/String;

.field private static final u:I = 0x1

.field private static final v:I = 0x2

.field private static final w:I = 0x3


# instance fields
.field public final a:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final b:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final c:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final d:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public e:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final f:I

.field public final g:I

.field public final h:Z

.field public final i:F

.field public final j:F

.field public final k:F

.field public final l:Z

.field public final m:F

.field private n:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:F

.field private final p:I
    .annotation build Landroidx/annotation/y;
    .end annotation
.end field

.field private q:Z

.field private r:Z

.field private s:Landroid/graphics/Typeface;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "TextAppearance"

    sput-object v0, Lcom/google/android/material/resources/d;->t:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/resources/d;->r:Z

    .line 9
    sget-object v1, Ld/a$m;->c6:[I

    .line 11
    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 14
    move-result-object v1

    .line 15
    sget v2, Ld/a$m;->d6:I

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 21
    move-result v2

    .line 22
    invoke-virtual {p0, v2}, Lcom/google/android/material/resources/d;->q(F)V

    .line 25
    sget v2, Ld/a$m;->g6:I

    .line 27
    invoke-static {p1, v1, v2}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p0, v2}, Lcom/google/android/material/resources/d;->p(Landroid/content/res/ColorStateList;)V

    .line 34
    sget v2, Ld/a$m;->h6:I

    .line 36
    invoke-static {p1, v1, v2}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 39
    move-result-object v2

    .line 40
    iput-object v2, p0, Lcom/google/android/material/resources/d;->a:Landroid/content/res/ColorStateList;

    .line 42
    sget v2, Ld/a$m;->i6:I

    .line 44
    invoke-static {p1, v1, v2}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 47
    move-result-object v2

    .line 48
    iput-object v2, p0, Lcom/google/android/material/resources/d;->b:Landroid/content/res/ColorStateList;

    .line 50
    sget v2, Ld/a$m;->f6:I

    .line 52
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 55
    move-result v2

    .line 56
    iput v2, p0, Lcom/google/android/material/resources/d;->f:I

    .line 58
    sget v2, Ld/a$m;->e6:I

    .line 60
    const/4 v4, 0x1

    .line 61
    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 64
    move-result v2

    .line 65
    iput v2, p0, Lcom/google/android/material/resources/d;->g:I

    .line 67
    sget v2, Ld/a$m;->p6:I

    .line 69
    sget v4, Ld/a$m;->n6:I

    .line 71
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_0

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    move v2, v4

    .line 79
    :goto_0
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 82
    move-result v4

    .line 83
    iput v4, p0, Lcom/google/android/material/resources/d;->p:I

    .line 85
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 88
    move-result-object v2

    .line 89
    iput-object v2, p0, Lcom/google/android/material/resources/d;->d:Ljava/lang/String;

    .line 91
    sget v2, Ld/a$m;->r6:I

    .line 93
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 96
    move-result v0

    .line 97
    iput-boolean v0, p0, Lcom/google/android/material/resources/d;->h:Z

    .line 99
    sget v0, Ld/a$m;->j6:I

    .line 101
    invoke-static {p1, v1, v0}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 104
    move-result-object v0

    .line 105
    iput-object v0, p0, Lcom/google/android/material/resources/d;->c:Landroid/content/res/ColorStateList;

    .line 107
    sget v0, Ld/a$m;->k6:I

    .line 109
    invoke-virtual {v1, v0, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 112
    move-result v0

    .line 113
    iput v0, p0, Lcom/google/android/material/resources/d;->i:F

    .line 115
    sget v0, Ld/a$m;->l6:I

    .line 117
    invoke-virtual {v1, v0, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 120
    move-result v0

    .line 121
    iput v0, p0, Lcom/google/android/material/resources/d;->j:F

    .line 123
    sget v0, Ld/a$m;->m6:I

    .line 125
    invoke-virtual {v1, v0, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 128
    move-result v0

    .line 129
    iput v0, p0, Lcom/google/android/material/resources/d;->k:F

    .line 131
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 134
    sget-object v0, Lk5/a$o;->d8:[I

    .line 136
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 139
    move-result-object p1

    .line 140
    sget p2, Lk5/a$o;->e8:I

    .line 142
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 145
    move-result p2

    .line 146
    iput-boolean p2, p0, Lcom/google/android/material/resources/d;->l:Z

    .line 148
    sget p2, Lk5/a$o;->e8:I

    .line 150
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 153
    move-result p2

    .line 154
    iput p2, p0, Lcom/google/android/material/resources/d;->m:F

    .line 156
    sget p2, Lk5/a$o;->h8:I

    .line 158
    sget v0, Lk5/a$o;->f8:I

    .line 160
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_1

    .line 166
    goto :goto_1

    .line 167
    :cond_1
    move p2, v0

    .line 168
    :goto_1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 171
    move-result-object p2

    .line 172
    iput-object p2, p0, Lcom/google/android/material/resources/d;->e:Ljava/lang/String;

    .line 174
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 177
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/resources/d;)Landroid/graphics/Typeface;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 3
    return-object p0
.end method

.method static synthetic b(Lcom/google/android/material/resources/d;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 3
    return-object p1
.end method

.method static synthetic c(Lcom/google/android/material/resources/d;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 3
    return p1
.end method

.method private d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/resources/d;->d:Ljava/lang/String;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget v1, p0, Lcom/google/android/material/resources/d;->f:I

    .line 11
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 19
    if-nez v0, :cond_4

    .line 21
    iget v0, p0, Lcom/google/android/material/resources/d;->g:I

    .line 23
    const/4 v1, 0x1

    .line 24
    if-eq v0, v1, :cond_3

    .line 26
    const/4 v1, 0x2

    .line 27
    if-eq v0, v1, :cond_2

    .line 29
    const/4 v1, 0x3

    .line 30
    if-eq v0, v1, :cond_1

    .line 32
    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 34
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 39
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    sget-object v0, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 44
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    sget-object v0, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 49
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 51
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 53
    iget v1, p0, Lcom/google/android/material/resources/d;->f:I

    .line 55
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 61
    :cond_4
    return-void
.end method

.method private j(Landroid/content/Context;)Landroid/graphics/Typeface;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/resources/d;->r:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/google/android/material/resources/d;->r:Z

    .line 10
    iget v0, p0, Lcom/google/android/material/resources/d;->p:I

    .line 12
    invoke-static {p1, v0}, Lcom/google/android/material/resources/d;->n(Landroid/content/Context;I)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 18
    return-object v1

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    invoke-static {p1, v0}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 23
    move-result-object p1

    .line 24
    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 26
    if-ne p1, v0, :cond_2

    .line 28
    return-object v1

    .line 29
    :cond_2
    iget v0, p0, Lcom/google/android/material/resources/d;->f:I

    .line 31
    invoke-static {p1, v0}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method private m(Landroid/content/Context;)Z
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/material/resources/e;->b()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/material/resources/d;->f(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 11
    return v1

    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 14
    if-eqz v0, :cond_1

    .line 16
    return v1

    .line 17
    :cond_1
    iget v0, p0, Lcom/google/android/material/resources/d;->p:I

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v0, :cond_2

    .line 22
    return v2

    .line 23
    :cond_2
    invoke-static {p1, v0}, Landroidx/core/content/res/i;->d(Landroid/content/Context;I)Landroid/graphics/Typeface;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_3

    .line 29
    iput-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 31
    iput-boolean v1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 33
    return v1

    .line 34
    :cond_3
    invoke-direct {p0, p1}, Lcom/google/android/material/resources/d;->j(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_4

    .line 40
    iput-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 42
    iput-boolean v1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 44
    return v1

    .line 45
    :cond_4
    return v2
.end method

.method private static n(Landroid/content/Context;I)Ljava/lang/String;
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/y;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    const-string v2, "font"

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 24
    move-result-object p1

    .line 25
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x1

    .line 30
    if-eq v1, v2, :cond_2

    .line 32
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x2

    .line 37
    if-ne v1, v2, :cond_1

    .line 39
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 42
    move-result-object v1

    .line 43
    const-string v2, "font-family"

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 51
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 54
    move-result-object p1

    .line 55
    sget-object v1, Lk1/a$j;->j:[I

    .line 57
    invoke-virtual {p0, p1, v1}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 60
    move-result-object p0

    .line 61
    sget p1, Lk1/a$j;->r:I

    .line 63
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 70
    return-object p1

    .line 71
    :cond_1
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    goto :goto_0

    .line 75
    :catchall_0
    :cond_2
    :goto_1
    return-object v0
.end method


# virtual methods
.method public e()Landroid/graphics/Typeface;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/resources/d;->d()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 6
    return-object v0
.end method

.method public f(Landroid/content/Context;)Landroid/graphics/Typeface;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    :try_start_0
    iget v0, p0, Lcom/google/android/material/resources/d;->p:I

    .line 16
    invoke-static {p1, v0}, Landroidx/core/content/res/i;->j(Landroid/content/Context;I)Landroid/graphics/Typeface;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 22
    if-eqz p1, :cond_1

    .line 24
    iget v0, p0, Lcom/google/android/material/resources/d;->f:I

    .line 26
    invoke-static {p1, v0}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    :catch_0
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/resources/d;->d()V

    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 38
    iget-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 40
    return-object p1
.end method

.method public g(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/f;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/text/TextPaint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/resources/f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/resources/d;->e()Landroid/graphics/Typeface;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/resources/d;->t(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    .line 8
    new-instance v0, Lcom/google/android/material/resources/d$b;

    .line 10
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/google/android/material/resources/d$b;-><init>(Lcom/google/android/material/resources/d;Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/f;)V

    .line 13
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/resources/d;->h(Landroid/content/Context;Lcom/google/android/material/resources/f;)V

    .line 16
    return-void
.end method

.method public h(Landroid/content/Context;Lcom/google/android/material/resources/f;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/resources/f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/resources/d;->m(Landroid/content/Context;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/resources/d;->d()V

    .line 10
    :cond_0
    iget v0, p0, Lcom/google/android/material/resources/d;->p:I

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 15
    iput-boolean v1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 17
    :cond_1
    iget-boolean v2, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 19
    if-eqz v2, :cond_2

    .line 21
    iget-object p1, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 23
    invoke-virtual {p2, p1, v1}, Lcom/google/android/material/resources/f;->b(Landroid/graphics/Typeface;Z)V

    .line 26
    return-void

    .line 27
    :cond_2
    :try_start_0
    new-instance v2, Lcom/google/android/material/resources/d$a;

    .line 29
    invoke-direct {v2, p0, p2}, Lcom/google/android/material/resources/d$a;-><init>(Lcom/google/android/material/resources/d;Lcom/google/android/material/resources/f;)V

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {p1, v0, v2, v3}, Landroidx/core/content/res/i;->l(Landroid/content/Context;ILandroidx/core/content/res/i$f;Landroid/os/Handler;)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return-void

    .line 37
    :catch_0
    iput-boolean v1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 39
    const/4 p1, -0x3

    .line 40
    invoke-virtual {p2, p1}, Lcom/google/android/material/resources/f;->a(I)V

    .line 43
    goto :goto_0

    .line 44
    :catch_1
    iput-boolean v1, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 46
    invoke-virtual {p2, v1}, Lcom/google/android/material/resources/f;->a(I)V

    .line 49
    :goto_0
    return-void
.end method

.method public i()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/resources/d;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public k()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/resources/d;->n:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method public l()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/resources/d;->o:F

    .line 3
    return v0
.end method

.method public o(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/resources/d;->e:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public p(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/resources/d;->n:Landroid/content/res/ColorStateList;

    .line 3
    return-void
.end method

.method public q(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/resources/d;->o:F

    .line 3
    return-void
.end method

.method public r(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/f;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/text/TextPaint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/resources/f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/resources/d;->s(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/f;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/resources/d;->n:Landroid/content/res/ColorStateList;

    .line 6
    if-eqz p1, :cond_0

    .line 8
    iget-object p3, p2, Landroid/text/TextPaint;->drawableState:[I

    .line 10
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, p3, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 17
    move-result p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/high16 p1, -0x1000000

    .line 21
    :goto_0
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 24
    iget p1, p0, Lcom/google/android/material/resources/d;->k:F

    .line 26
    iget p3, p0, Lcom/google/android/material/resources/d;->i:F

    .line 28
    iget v0, p0, Lcom/google/android/material/resources/d;->j:F

    .line 30
    iget-object v1, p0, Lcom/google/android/material/resources/d;->c:Landroid/content/res/ColorStateList;

    .line 32
    if-eqz v1, :cond_1

    .line 34
    iget-object v2, p2, Landroid/text/TextPaint;->drawableState:[I

    .line 36
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 39
    move-result v3

    .line 40
    invoke-virtual {v1, v2, v3}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 43
    move-result v1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v1, 0x0

    .line 46
    :goto_1
    invoke-virtual {p2, p1, p3, v0, v1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 49
    return-void
.end method

.method public s(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/f;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/text/TextPaint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/resources/f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/resources/d;->m(Landroid/content/Context;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean v0, p0, Lcom/google/android/material/resources/d;->q:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/google/android/material/resources/d;->s:Landroid/graphics/Typeface;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/android/material/resources/d;->t(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/resources/d;->g(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/f;)V

    .line 22
    return-void
.end method

.method public t(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/text/TextPaint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Typeface;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1, p3}, Lcom/google/android/material/resources/h;->a(Landroid/content/Context;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    move-object p3, p1

    .line 8
    :cond_0
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 11
    iget p1, p0, Lcom/google/android/material/resources/d;->f:I

    .line 13
    invoke-virtual {p3}, Landroid/graphics/Typeface;->getStyle()I

    .line 16
    move-result p3

    .line 17
    not-int p3, p3

    .line 18
    and-int/2addr p1, p3

    .line 19
    and-int/lit8 p3, p1, 0x1

    .line 21
    if-eqz p3, :cond_1

    .line 23
    const/4 p3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p3, 0x0

    .line 26
    :goto_0
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 29
    and-int/lit8 p1, p1, 0x2

    .line 31
    if-eqz p1, :cond_2

    .line 33
    const/high16 p1, -0x41800000    # -0.25f

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const/4 p1, 0x0

    .line 37
    :goto_1
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 40
    iget p1, p0, Lcom/google/android/material/resources/d;->o:F

    .line 42
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 45
    const/4 p1, 0x0

    .line 46
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setFontVariationSettings(Ljava/lang/String;)Z

    .line 49
    iget-object p1, p0, Lcom/google/android/material/resources/d;->e:Ljava/lang/String;

    .line 51
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setFontVariationSettings(Ljava/lang/String;)Z

    .line 54
    iget-boolean p1, p0, Lcom/google/android/material/resources/d;->l:Z

    .line 56
    if-eqz p1, :cond_3

    .line 58
    iget p1, p0, Lcom/google/android/material/resources/d;->m:F

    .line 60
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 63
    :cond_3
    return-void
.end method
