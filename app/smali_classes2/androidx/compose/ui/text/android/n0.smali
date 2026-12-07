.class public final Landroidx/compose/ui/text/android/n0;
.super Ljava/lang/Object;
.source "LayoutIntrinsics.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0010\r\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\'\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\"\u001a\u0010\u000f\u001a\u00020\u00088\u0002X\u0082D\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u0012\u0004\u0008\r\u0010\u000e\"$\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\u0008\u0012\u0004\u0012\u00020\u0011`\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "",
        "charSequence",
        "i",
        "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;",
        "",
        "desiredWidth",
        "Landroid/text/TextPaint;",
        "textPaint",
        "",
        "h",
        "(FLjava/lang/CharSequence;Landroid/text/TextPaint;)Z",
        "a",
        "Z",
        "g",
        "()V",
        "stripNonMetricAffectingCharSpans",
        "Ljava/util/Comparator;",
        "Lkotlin/ranges/IntRange;",
        "Lkotlin/Comparator;",
        "b",
        "Ljava/util/Comparator;",
        "IntRangeComparator",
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


# static fields
.field private static final a:Z = true

.field private static final b:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lkotlin/ranges/IntRange;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/android/m0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/android/n0;->b:Ljava/util/Comparator;

    .line 8
    return-void
.end method

.method public static synthetic a(Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/text/android/n0;->b(Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlin/ranges/IntProgression;->l()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lkotlin/ranges/IntProgression;->j()I

    .line 8
    move-result p0

    .line 9
    sub-int/2addr v0, p0

    .line 10
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->l()I

    .line 13
    move-result p0

    .line 14
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->j()I

    .line 17
    move-result p1

    .line 18
    sub-int/2addr p0, p1

    .line 19
    sub-int/2addr v0, p0

    .line 20
    return v0
.end method

.method public static final synthetic c()Ljava/util/Comparator;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/android/n0;->b:Ljava/util/Comparator;

    .line 3
    return-object v0
.end method

.method public static final synthetic d()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/text/android/n0;->a:Z

    .line 3
    return v0
.end method

.method public static final synthetic e(FLjava/lang/CharSequence;Landroid/text/TextPaint;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/text/android/n0;->h(FLjava/lang/CharSequence;Landroid/text/TextPaint;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/text/android/n0;->i(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic g()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static final h(FLjava/lang/CharSequence;Landroid/text/TextPaint;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float p0, p0, v0

    .line 4
    if-nez p0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    instance-of p0, p1, Landroid/text/Spanned;

    .line 9
    if-eqz p0, :cond_1

    .line 11
    check-cast p1, Landroid/text/Spanned;

    .line 13
    const-class p0, Ly0/f;

    .line 15
    invoke-static {p1, p0}, Landroidx/compose/ui/text/android/s0;->a(Landroid/text/Spanned;Ljava/lang/Class;)Z

    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_2

    .line 21
    const-class p0, Ly0/e;

    .line 23
    invoke-static {p1, p0}, Landroidx/compose/ui/text/android/s0;->a(Landroid/text/Spanned;Ljava/lang/Class;)Z

    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_2

    .line 29
    :cond_1
    invoke-virtual {p2}, Landroid/graphics/Paint;->getLetterSpacing()F

    .line 32
    move-result p0

    .line 33
    cmpg-float p0, p0, v0

    .line 35
    if-nez p0, :cond_2

    .line 37
    :goto_0
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 p0, 0x1

    .line 40
    return p0
.end method

.method private static final i(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 6

    .prologue
    .line 1
    instance-of v0, p0, Landroid/text/Spanned;

    .line 3
    if-eqz v0, :cond_5

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Landroid/text/Spanned;

    .line 8
    const-class v1, Landroid/text/style/CharacterStyle;

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/ui/text/android/s0;->a(Landroid/text/Spanned;Ljava/lang/Class;)Z

    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-interface {v0, v3, v2, v1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, [Landroid/text/style/CharacterStyle;

    .line 28
    if-eqz v0, :cond_5

    .line 30
    array-length v1, v0

    .line 31
    if-nez v1, :cond_1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    array-length v1, v0

    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-ge v3, v1, :cond_4

    .line 38
    aget-object v4, v0, v3

    .line 40
    instance-of v5, v4, Landroid/text/style/MetricAffectingSpan;

    .line 42
    if-nez v5, :cond_3

    .line 44
    if-nez v2, :cond_2

    .line 46
    new-instance v2, Landroid/text/SpannableString;

    .line 48
    invoke-direct {v2, p0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 51
    :cond_2
    invoke-virtual {v2, v4}, Landroid/text/SpannableString;->removeSpan(Ljava/lang/Object;)V

    .line 54
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_4
    if-eqz v2, :cond_5

    .line 59
    return-object v2

    .line 60
    :cond_5
    :goto_1
    return-object p0
.end method
