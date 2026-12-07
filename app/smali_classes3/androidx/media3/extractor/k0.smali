.class public final Landroidx/media3/extractor/k0;
.super Ljava/lang/Object;
.source "GaplessInfoHolder.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/util/regex/Pattern;


# instance fields
.field public a:I

.field public b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "com.apple.iTunes"

    sput-object v0, Landroidx/media3/extractor/k0;->c:Ljava/lang/String;

    const-string v0, "iTunSMPB"

    sput-object v0, Landroidx/media3/extractor/k0;->d:Ljava/lang/String;

    .line 1
    const-string v0, "^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/k0;->e:Ljava/util/regex/Pattern;

    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media3/extractor/k0;->a:I

    .line 7
    iput v0, p0, Landroidx/media3/extractor/k0;->b:I

    .line 9
    return-void
.end method

.method public static synthetic a(Landroidx/media3/extractor/metadata/id3/e;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/extractor/metadata/id3/e;->c:Ljava/lang/String;

    .line 3
    const-string v0, "iTunSMPB"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic b(Landroidx/media3/extractor/metadata/id3/k;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/k;->b:Ljava/lang/String;

    .line 3
    const-string v1, "com.apple.iTunes"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object p0, p0, Landroidx/media3/extractor/metadata/id3/k;->c:Ljava/lang/String;

    .line 13
    const-string v0, "iTunSMPB"

    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private d(Ljava/lang/String;)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/k0;->e:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    const/4 v0, 0x1

    .line 14
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    const/16 v2, 0x10

    .line 23
    invoke-static {v1, v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 26
    move-result v1

    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-virtual {p1, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1, v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 35
    move-result p1

    .line 36
    if-gtz v1, :cond_0

    .line 38
    if-lez p1, :cond_1

    .line 40
    :cond_0
    iput v1, p0, Landroidx/media3/extractor/k0;->a:I

    .line 42
    iput p1, p0, Landroidx/media3/extractor/k0;->b:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    return v0

    .line 45
    :catch_0
    :cond_1
    const/4 p1, 0x0

    .line 46
    return p1
.end method


# virtual methods
.method public c()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/k0;->a:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iget v0, p0, Landroidx/media3/extractor/k0;->b:I

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public e(Landroidx/media3/common/g1;)Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/i0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-class v1, Landroidx/media3/extractor/metadata/id3/e;

    .line 8
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/g1;->i(Ljava/lang/Class;Lcom/google/common/base/k0;)Lcom/google/common/collect/k6;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/google/common/collect/k6;->l()Lcom/google/common/collect/mb;

    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroidx/media3/extractor/metadata/id3/e;

    .line 28
    iget-object v1, v1, Landroidx/media3/extractor/metadata/id3/e;->d:Ljava/lang/String;

    .line 30
    invoke-direct {p0, v1}, Landroidx/media3/extractor/k0;->d(Ljava/lang/String;)Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance v0, Landroidx/media3/extractor/j0;

    .line 39
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 42
    const-class v1, Landroidx/media3/extractor/metadata/id3/k;

    .line 44
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/g1;->i(Ljava/lang/Class;Lcom/google/common/base/k0;)Lcom/google/common/collect/k6;

    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/google/common/collect/k6;->l()Lcom/google/common/collect/mb;

    .line 51
    move-result-object p1

    .line 52
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_3

    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroidx/media3/extractor/metadata/id3/k;

    .line 64
    iget-object v0, v0, Landroidx/media3/extractor/metadata/id3/k;->d:Ljava/lang/String;

    .line 66
    invoke-direct {p0, v0}, Landroidx/media3/extractor/k0;->d(Ljava/lang/String;)Z

    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 72
    :goto_0
    const/4 p1, 0x1

    .line 73
    return p1

    .line 74
    :cond_3
    const/4 p1, 0x0

    .line 75
    return p1
.end method
