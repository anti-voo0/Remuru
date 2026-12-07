.class public final Landroidx/compose/ui/text/android/selection/i;
.super Ljava/lang/Object;
.source "WordIterator.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/android/selection/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWordIterator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WordIterator.android.kt\nandroidx/compose/ui/text/android/selection/WordIterator\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,377:1\n118#2,4:378\n118#2,4:382\n118#2,4:386\n*S KotlinDebug\n*F\n+ 1 WordIterator.android.kt\nandroidx/compose/ui/text/android/selection/WordIterator\n*L\n44#1:378,4\n47#1:382,4\n323#1:386,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u0000  2\u00020\u0001:\u0001\u0018B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0013J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008 \u0010\u001dJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008!\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\"\u0010\u001dJ\u0015\u0010#\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008#\u0010\u0013J\u0015\u0010$\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008$\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010%\u001a\u0004\u0008&\u0010\'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010(R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010*\u00a8\u0006,"
    }
    d2 = {
        "Landroidx/compose/ui/text/android/selection/i;",
        "",
        "",
        "charSequence",
        "",
        "start",
        "end",
        "Ljava/util/Locale;",
        "locale",
        "<init>",
        "(Ljava/lang/CharSequence;IILjava/util/Locale;)V",
        "offset",
        "",
        "getPrevWordBeginningOnTwoWordsBoundary",
        "b",
        "(IZ)I",
        "getNextWordEndOnTwoWordBoundary",
        "d",
        "p",
        "(I)Z",
        "o",
        "i",
        "m",
        "",
        "a",
        "(I)V",
        "k",
        "l",
        "q",
        "(I)I",
        "r",
        "f",
        "e",
        "g",
        "h",
        "j",
        "n",
        "Ljava/lang/CharSequence;",
        "c",
        "()Ljava/lang/CharSequence;",
        "I",
        "Ljava/text/BreakIterator;",
        "Ljava/text/BreakIterator;",
        "iterator",
        "ui-text"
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
        "SMAP\nWordIterator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WordIterator.android.kt\nandroidx/compose/ui/text/android/selection/WordIterator\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,377:1\n118#2,4:378\n118#2,4:382\n118#2,4:386\n*S KotlinDebug\n*F\n+ 1 WordIterator.android.kt\nandroidx/compose/ui/text/android/selection/WordIterator\n*L\n44#1:378,4\n47#1:382,4\n323#1:386,4\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/compose/ui/text/android/selection/i$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I = 0x8

.field private static final g:I = 0x32


# instance fields
.field private final a:Ljava/lang/CharSequence;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:I

.field private final d:Ljava/text/BreakIterator;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/android/selection/i$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/android/selection/i;->e:Landroidx/compose/ui/text/android/selection/i$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/CharSequence;IILjava/util/Locale;)V
    .locals 3
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/Locale;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 6
    const/4 v0, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    if-ltz p2, :cond_0

    .line 10
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 13
    move-result v2

    .line 14
    if-gt p2, v2, :cond_0

    .line 16
    move v2, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v2, v1

    .line 19
    :goto_0
    if-nez v2, :cond_1

    .line 21
    const-string v2, "input start index is outside the CharSequence"

    .line 23
    invoke-static {v2}, Lz0/a;->e(Ljava/lang/String;)V

    .line 26
    :cond_1
    if-ltz p3, :cond_2

    .line 28
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 31
    move-result v2

    .line 32
    if-gt p3, v2, :cond_2

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move v0, v1

    .line 36
    :goto_1
    if-nez v0, :cond_3

    .line 38
    const-string v0, "input end index is outside the CharSequence"

    .line 40
    invoke-static {v0}, Lz0/a;->e(Ljava/lang/String;)V

    .line 43
    :cond_3
    invoke-static {p4}, Ljava/text/BreakIterator;->getWordInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 46
    move-result-object p4

    .line 47
    iput-object p4, p0, Landroidx/compose/ui/text/android/selection/i;->d:Ljava/text/BreakIterator;

    .line 49
    add-int/lit8 v0, p2, -0x32

    .line 51
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 54
    move-result v0

    .line 55
    iput v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 57
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 60
    move-result v0

    .line 61
    add-int/lit8 v1, p3, 0x32

    .line 63
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 66
    move-result v0

    .line 67
    iput v0, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 69
    new-instance v0, Landroidx/compose/ui/text/android/d0;

    .line 71
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/ui/text/android/d0;-><init>(Ljava/lang/CharSequence;II)V

    .line 74
    invoke-virtual {p4, v0}, Ljava/text/BreakIterator;->setText(Ljava/text/CharacterIterator;)V

    .line 77
    return-void
.end method

.method private final a(I)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 5
    const/4 v2, 0x0

    .line 6
    if-gt p1, v1, :cond_0

    .line 8
    if-gt v0, p1, :cond_0

    .line 10
    const/4 v2, 0x1

    .line 11
    :cond_0
    if-nez v2, :cond_1

    .line 13
    const-string v0, "Invalid offset: "

    .line 15
    const-string v1, ". Valid range is ["

    .line 17
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    move-result-object p1

    .line 21
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    const-string v0, " , "

    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    const/16 v0, 0x5d

    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lz0/a;->e(Ljava/lang/String;)V

    .line 48
    :cond_1
    return-void
.end method

.method private final b(IZ)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->k(I)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->i(I)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    if-nez p2, :cond_1

    .line 24
    :cond_0
    return p1

    .line 25
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->r(I)I

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->i(I)Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_3

    .line 36
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->r(I)I

    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :cond_3
    const/4 p1, -0x1

    .line 42
    return p1
.end method

.method private final d(IZ)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->i(I)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->k(I)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    if-nez p2, :cond_1

    .line 24
    :cond_0
    return p1

    .line 25
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->q(I)I

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_3

    .line 36
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->q(I)I

    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :cond_3
    const/4 p1, -0x1

    .line 42
    return p1
.end method

.method private final i(I)Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget v2, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 7
    if-gt p1, v2, :cond_2

    .line 9
    if-gt v0, p1, :cond_2

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 13
    invoke-static {v0, p1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 26
    sub-int/2addr p1, v1

    .line 27
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Ljava/lang/Character;->isSurrogate(C)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-static {}, Landroidx/emoji2/text/g;->q()Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 44
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroidx/emoji2/text/g;->i()I

    .line 51
    move-result v2

    .line 52
    if-ne v2, v1, :cond_2

    .line 54
    iget-object v2, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 56
    invoke-virtual {v0, v2, p1}, Landroidx/emoji2/text/g;->h(Ljava/lang/CharSequence;I)I

    .line 59
    move-result p1

    .line 60
    const/4 v0, -0x1

    .line 61
    if-eq p1, v0, :cond_2

    .line 63
    :goto_0
    return v1

    .line 64
    :cond_2
    const/4 p1, 0x0

    .line 65
    return p1
.end method

.method private final k(I)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->d:Ljava/text/BreakIterator;

    .line 6
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->isBoundary(I)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 12
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    add-int/lit8 v0, p1, -0x1

    .line 20
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    add-int/lit8 v0, p1, 0x1

    .line 28
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 34
    :cond_0
    const/4 v0, 0x1

    .line 35
    if-lez p1, :cond_1

    .line 37
    iget-object v1, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 39
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 42
    move-result v1

    .line 43
    sub-int/2addr v1, v0

    .line 44
    if-ge p1, v1, :cond_1

    .line 46
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->l(I)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 52
    add-int/2addr p1, v0

    .line 53
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->l(I)Z

    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_2

    .line 59
    :cond_1
    return v0

    .line 60
    :cond_2
    const/4 p1, 0x0

    .line 61
    return p1
.end method

.method private final l(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 3
    add-int/lit8 v1, p1, -0x1

    .line 5
    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    .line 12
    move-result-object v0

    .line 13
    sget-object v2, Ljava/lang/Character$UnicodeBlock;->HIRAGANA:Ljava/lang/Character$UnicodeBlock;

    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 23
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    .line 30
    move-result-object v0

    .line 31
    sget-object v3, Ljava/lang/Character$UnicodeBlock;->KATAKANA:Ljava/lang/Character$UnicodeBlock;

    .line 33
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 39
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 41
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 44
    move-result p1

    .line 45
    invoke-static {p1}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 55
    iget-object p1, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 57
    invoke-interface {p1, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 60
    move-result p1

    .line 61
    invoke-static {p1}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    .line 64
    move-result-object p1

    .line 65
    sget-object v0, Ljava/lang/Character$UnicodeBlock;->KATAKANA:Ljava/lang/Character$UnicodeBlock;

    .line 67
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 73
    :cond_1
    const/4 p1, 0x1

    .line 74
    return p1

    .line 75
    :cond_2
    const/4 p1, 0x0

    .line 76
    return p1
.end method

.method private final m(I)Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 5
    if-ge p1, v1, :cond_2

    .line 7
    if-gt v0, p1, :cond_2

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 11
    invoke-static {v0, p1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 25
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 28
    move-result v0

    .line 29
    invoke-static {v0}, Ljava/lang/Character;->isSurrogate(C)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {}, Landroidx/emoji2/text/g;->q()Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 42
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Landroidx/emoji2/text/g;->i()I

    .line 49
    move-result v2

    .line 50
    if-ne v2, v1, :cond_2

    .line 52
    iget-object v2, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 54
    invoke-virtual {v0, v2, p1}, Landroidx/emoji2/text/g;->h(Ljava/lang/CharSequence;I)I

    .line 57
    move-result p1

    .line 58
    const/4 v0, -0x1

    .line 59
    if-eq p1, v0, :cond_2

    .line 61
    :goto_0
    return v1

    .line 62
    :cond_2
    const/4 p1, 0x0

    .line 63
    return p1
.end method

.method private final o(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->n(I)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->j(I)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private final p(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->n(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->j(I)Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method


# virtual methods
.method public final c()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 3
    return-object v0
.end method

.method public final e(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/text/android/selection/i;->d(IZ)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public final f(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/text/android/selection/i;->b(IZ)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public final g(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    :goto_0
    const/4 v0, -0x1

    .line 5
    if-eq p1, v0, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->p(I)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->r(I)I

    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return p1
.end method

.method public final h(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    :goto_0
    const/4 v0, -0x1

    .line 5
    if-eq p1, v0, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->o(I)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->q(I)I

    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return p1
.end method

.method public final j(I)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iget v1, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 7
    if-gt p1, v1, :cond_0

    .line 9
    if-gt v0, p1, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 13
    invoke-static {v0, p1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    .line 16
    move-result p1

    .line 17
    sget-object v0, Landroidx/compose/ui/text/android/selection/i;->e:Landroidx/compose/ui/text/android/selection/i$a;

    .line 19
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/selection/i$a;->a(I)Z

    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public final n(I)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/selection/i;->b:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/android/selection/i;->c:I

    .line 5
    if-ge p1, v1, :cond_0

    .line 7
    if-gt v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->a:Ljava/lang/CharSequence;

    .line 11
    invoke-static {v0, p1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 14
    move-result p1

    .line 15
    sget-object v0, Landroidx/compose/ui/text/android/selection/i;->e:Landroidx/compose/ui/text/android/selection/i$a;

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/selection/i$a;->a(I)Z

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public final q(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->d:Ljava/text/BreakIterator;

    .line 6
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->following(I)I

    .line 9
    move-result p1

    .line 10
    add-int/lit8 v0, p1, -0x1

    .line 12
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->l(I)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 30
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->q(I)I

    .line 33
    move-result p1

    .line 34
    :cond_0
    return p1
.end method

.method public final r(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->a(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/android/selection/i;->d:Ljava/text/BreakIterator;

    .line 6
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->preceding(I)I

    .line 9
    move-result p1

    .line 10
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->m(I)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->i(I)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->l(I)Z

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 28
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/selection/i;->r(I)I

    .line 31
    move-result p1

    .line 32
    :cond_0
    return p1
.end method
