.class public final Landroidx/compose/ui/text/android/j0;
.super Ljava/lang/Object;
.source "LayoutHelper.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/android/j0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,433:1\n1#2:434\n1682#3,6:435\n1682#3,6:441\n*S KotlinDebug\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n*L\n283#1:435,6\n324#1:441,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000c\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0018\n\u0002\u0008\u0002\n\u0002\u0010\u0019\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006\u00a2\u0006\u0004\u0008!\u0010\u0019J\u001d\u0010$\u001a\u0008\u0012\u0004\u0012\u00020#0\"2\u0006\u0010 \u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010\'\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020&\u00a2\u0006\u0004\u0008\'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010)\u001a\u0004\u0008*\u0010+R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010-R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010-R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u00105R\u0017\u0010:\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u00107\u001a\u0004\u00088\u00109\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/ui/text/android/j0;",
        "",
        "Landroid/text/Layout;",
        "layout",
        "<init>",
        "(Landroid/text/Layout;)V",
        "",
        "offset",
        "",
        "primary",
        "",
        "b",
        "(IZ)F",
        "lineEnd",
        "lineStart",
        "n",
        "(II)I",
        "paragraphIndex",
        "Ljava/text/Bidi;",
        "a",
        "(I)Ljava/text/Bidi;",
        "upstream",
        "i",
        "(IZ)I",
        "k",
        "(I)I",
        "h",
        "m",
        "(I)Z",
        "usePrimaryDirection",
        "c",
        "(IZZ)F",
        "lineIndex",
        "f",
        "",
        "Landroidx/compose/ui/text/android/j0$a;",
        "e",
        "(I)[Landroidx/compose/ui/text/android/j0$a;",
        "",
        "l",
        "(C)Z",
        "Landroid/text/Layout;",
        "d",
        "()Landroid/text/Layout;",
        "",
        "Ljava/util/List;",
        "paragraphEnds",
        "",
        "paragraphBidi",
        "",
        "[Z",
        "bidiProcessedParagraphs",
        "",
        "[C",
        "tmpBuffer",
        "I",
        "g",
        "()I",
        "paragraphCount",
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
        "SMAP\nLayoutHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,433:1\n1#2:434\n1682#3,6:435\n1682#3,6:441\n*S KotlinDebug\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n*L\n283#1:435,6\n324#1:441,6\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:Landroid/text/Layout;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/text/Bidi;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:[Z
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:[C
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/text/Layout;)V
    .locals 7
    .param p1    # Landroid/text/Layout;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    const/4 v0, 0x0

    .line 12
    move v3, v0

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 15
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 18
    move-result-object v1

    .line 19
    const/4 v5, 0x4

    .line 20
    const/4 v6, 0x0

    .line 21
    const/16 v2, 0xa

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 27
    move-result v1

    .line 28
    if-gez v1, :cond_1

    .line 30
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 32
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 39
    move-result v1

    .line 40
    :goto_0
    move v3, v1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object v1

    .line 49
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 54
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 61
    move-result v1

    .line 62
    if-lt v3, v1, :cond_0

    .line 64
    iput-object p1, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 66
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 69
    move-result p1

    .line 70
    new-instance v1, Ljava/util/ArrayList;

    .line 72
    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    :goto_2
    if-ge v0, p1, :cond_2

    .line 77
    const/4 v2, 0x0

    .line 78
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    add-int/lit8 v0, v0, 0x1

    .line 83
    goto :goto_2

    .line 84
    :cond_2
    iput-object v1, p0, Landroidx/compose/ui/text/android/j0;->c:Ljava/util/List;

    .line 86
    iget-object p1, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 88
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 91
    move-result p1

    .line 92
    new-array p1, p1, [Z

    .line 94
    iput-object p1, p0, Landroidx/compose/ui/text/android/j0;->d:[Z

    .line 96
    iget-object p1, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 98
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 101
    move-result p1

    .line 102
    iput p1, p0, Landroidx/compose/ui/text/android/j0;->f:I

    .line 104
    return-void
.end method

.method private final b(IZ)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 9
    invoke-virtual {v1, v0}, Landroid/text/Layout;->getLineEnd(I)I

    .line 12
    move-result v0

    .line 13
    if-le p1, v0, :cond_0

    .line 15
    move p1, v0

    .line 16
    :cond_0
    if-eqz p2, :cond_1

    .line 18
    iget-object p2, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 20
    invoke-virtual {p2, p1}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 27
    invoke-virtual {p2, p1}, Landroid/text/Layout;->getSecondaryHorizontal(I)F

    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public static synthetic j(Landroidx/compose/ui/text/android/j0;IZILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/android/j0;->i(IZ)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final n(II)I
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-le p1, p2, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 5
    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 8
    move-result-object v0

    .line 9
    add-int/lit8 v1, p1, -0x1

    .line 11
    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/ui/text/android/j0;->l(C)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    add-int/lit8 p1, p1, -0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return p1
.end method


# virtual methods
.method public final a(I)Ljava/text/Bidi;
    .locals 10
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->d:[Z

    .line 3
    aget-boolean v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->c:Ljava/util/List;

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/text/Bidi;

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    if-nez p1, :cond_1

    .line 19
    move v1, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 23
    add-int/lit8 v2, p1, -0x1

    .line 25
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/lang/Number;

    .line 31
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 34
    move-result v1

    .line 35
    :goto_0
    iget-object v2, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 37
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Ljava/lang/Number;

    .line 43
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 46
    move-result v2

    .line 47
    sub-int v8, v2, v1

    .line 49
    iget-object v3, p0, Landroidx/compose/ui/text/android/j0;->e:[C

    .line 51
    if-eqz v3, :cond_3

    .line 53
    array-length v4, v3

    .line 54
    if-ge v4, v8, :cond_2

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    :goto_1
    move-object v4, v3

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    :goto_2
    new-array v3, v8, [C

    .line 61
    goto :goto_1

    .line 62
    :goto_3
    iget-object v3, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 64
    invoke-virtual {v3}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3, v1, v2, v4, v0}, Landroid/text/TextUtils;->getChars(Ljava/lang/CharSequence;II[CI)V

    .line 71
    invoke-static {v4, v0, v8}, Ljava/text/Bidi;->requiresBidi([CII)Z

    .line 74
    move-result v0

    .line 75
    const/4 v1, 0x0

    .line 76
    const/4 v2, 0x1

    .line 77
    if-eqz v0, :cond_4

    .line 79
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/j0;->m(I)Z

    .line 82
    move-result v9

    .line 83
    new-instance v3, Ljava/text/Bidi;

    .line 85
    const/4 v6, 0x0

    .line 86
    const/4 v7, 0x0

    .line 87
    const/4 v5, 0x0

    .line 88
    invoke-direct/range {v3 .. v9}, Ljava/text/Bidi;-><init>([CI[BIII)V

    .line 91
    invoke-virtual {v3}, Ljava/text/Bidi;->getRunCount()I

    .line 94
    move-result v0

    .line 95
    if-ne v0, v2, :cond_5

    .line 97
    :cond_4
    move-object v3, v1

    .line 98
    :cond_5
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->c:Ljava/util/List;

    .line 100
    invoke-interface {v0, p1, v3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 103
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->d:[Z

    .line 105
    aput-boolean v2, v0, p1

    .line 107
    if-eqz v3, :cond_7

    .line 109
    iget-object p1, p0, Landroidx/compose/ui/text/android/j0;->e:[C

    .line 111
    if-ne v4, p1, :cond_6

    .line 113
    move-object v4, v1

    .line 114
    goto :goto_4

    .line 115
    :cond_6
    move-object v4, p1

    .line 116
    :cond_7
    :goto_4
    iput-object v4, p0, Landroidx/compose/ui/text/android/j0;->e:[C

    .line 118
    return-object v3
.end method

.method public final c(IZZ)F
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p3

    .line 7
    if-nez v2, :cond_0

    .line 9
    invoke-direct/range {p0 .. p2}, Landroidx/compose/ui/text/android/j0;->b(IZ)F

    .line 12
    move-result v1

    .line 13
    return v1

    .line 14
    :cond_0
    iget-object v3, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 16
    invoke-static {v3, v1, v2}, Landroidx/compose/ui/text/android/i0;->a(Landroid/text/Layout;IZ)I

    .line 19
    move-result v3

    .line 20
    iget-object v4, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 22
    invoke-virtual {v4, v3}, Landroid/text/Layout;->getLineStart(I)I

    .line 25
    move-result v4

    .line 26
    iget-object v5, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 28
    invoke-virtual {v5, v3}, Landroid/text/Layout;->getLineEnd(I)I

    .line 31
    move-result v5

    .line 32
    if-eq v1, v4, :cond_1

    .line 34
    if-eq v1, v5, :cond_1

    .line 36
    invoke-direct/range {p0 .. p2}, Landroidx/compose/ui/text/android/j0;->b(IZ)F

    .line 39
    move-result v1

    .line 40
    return v1

    .line 41
    :cond_1
    if-eqz v1, :cond_21

    .line 43
    iget-object v6, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 45
    invoke-virtual {v6}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 48
    move-result-object v6

    .line 49
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 52
    move-result v6

    .line 53
    if-ne v1, v6, :cond_2

    .line 55
    goto/16 :goto_d

    .line 57
    :cond_2
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/text/android/j0;->i(IZ)I

    .line 60
    move-result v2

    .line 61
    invoke-virtual {v0, v2}, Landroidx/compose/ui/text/android/j0;->m(I)Z

    .line 64
    move-result v6

    .line 65
    invoke-direct {v0, v5, v4}, Landroidx/compose/ui/text/android/j0;->n(II)I

    .line 68
    move-result v5

    .line 69
    invoke-virtual {v0, v2}, Landroidx/compose/ui/text/android/j0;->k(I)I

    .line 72
    move-result v7

    .line 73
    sub-int v8, v4, v7

    .line 75
    sub-int v7, v5, v7

    .line 77
    invoke-virtual {v0, v2}, Landroidx/compose/ui/text/android/j0;->a(I)Ljava/text/Bidi;

    .line 80
    move-result-object v2

    .line 81
    if-eqz v2, :cond_3

    .line 83
    invoke-virtual {v2, v8, v7}, Ljava/text/Bidi;->createLineBidi(II)Ljava/text/Bidi;

    .line 86
    move-result-object v2

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    const/4 v2, 0x0

    .line 89
    :goto_0
    const/4 v7, 0x0

    .line 90
    const/4 v8, 0x1

    .line 91
    if-eqz v2, :cond_1a

    .line 93
    invoke-virtual {v2}, Ljava/text/Bidi;->getRunCount()I

    .line 96
    move-result v9

    .line 97
    if-ne v9, v8, :cond_4

    .line 99
    goto/16 :goto_a

    .line 101
    :cond_4
    invoke-virtual {v2}, Ljava/text/Bidi;->getRunCount()I

    .line 104
    move-result v9

    .line 105
    new-array v10, v9, [Landroidx/compose/ui/text/android/j0$a;

    .line 107
    move v11, v7

    .line 108
    :goto_1
    if-ge v11, v9, :cond_6

    .line 110
    new-instance v12, Landroidx/compose/ui/text/android/j0$a;

    .line 112
    invoke-virtual {v2, v11}, Ljava/text/Bidi;->getRunStart(I)I

    .line 115
    move-result v13

    .line 116
    add-int/2addr v13, v4

    .line 117
    invoke-virtual {v2, v11}, Ljava/text/Bidi;->getRunLimit(I)I

    .line 120
    move-result v14

    .line 121
    add-int/2addr v14, v4

    .line 122
    invoke-virtual {v2, v11}, Ljava/text/Bidi;->getRunLevel(I)I

    .line 125
    move-result v15

    .line 126
    rem-int/lit8 v15, v15, 0x2

    .line 128
    if-ne v15, v8, :cond_5

    .line 130
    move v15, v8

    .line 131
    goto :goto_2

    .line 132
    :cond_5
    move v15, v7

    .line 133
    :goto_2
    invoke-direct {v12, v13, v14, v15}, Landroidx/compose/ui/text/android/j0$a;-><init>(IIZ)V

    .line 136
    aput-object v12, v10, v11

    .line 138
    add-int/lit8 v11, v11, 0x1

    .line 140
    goto :goto_1

    .line 141
    :cond_6
    invoke-virtual {v2}, Ljava/text/Bidi;->getRunCount()I

    .line 144
    move-result v11

    .line 145
    new-array v12, v11, [B

    .line 147
    move v13, v7

    .line 148
    :goto_3
    if-ge v13, v11, :cond_7

    .line 150
    invoke-virtual {v2, v13}, Ljava/text/Bidi;->getRunLevel(I)I

    .line 153
    move-result v14

    .line 154
    int-to-byte v14, v14

    .line 155
    aput-byte v14, v12, v13

    .line 157
    add-int/lit8 v13, v13, 0x1

    .line 159
    goto :goto_3

    .line 160
    :cond_7
    invoke-static {v12, v7, v10, v7, v9}, Ljava/text/Bidi;->reorderVisually([BI[Ljava/lang/Object;II)V

    .line 163
    const/4 v2, -0x1

    .line 164
    if-ne v1, v4, :cond_10

    .line 166
    move v4, v7

    .line 167
    :goto_4
    if-ge v4, v9, :cond_9

    .line 169
    aget-object v5, v10, v4

    .line 171
    invoke-virtual {v5}, Landroidx/compose/ui/text/android/j0$a;->g()I

    .line 174
    move-result v5

    .line 175
    if-ne v5, v1, :cond_8

    .line 177
    move v2, v4

    .line 178
    goto :goto_5

    .line 179
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 181
    goto :goto_4

    .line 182
    :cond_9
    :goto_5
    aget-object v1, v10, v2

    .line 184
    if-nez p2, :cond_a

    .line 186
    invoke-virtual {v1}, Landroidx/compose/ui/text/android/j0$a;->h()Z

    .line 189
    move-result v1

    .line 190
    if-ne v6, v1, :cond_c

    .line 192
    :cond_a
    if-nez v6, :cond_b

    .line 194
    move v6, v8

    .line 195
    goto :goto_6

    .line 196
    :cond_b
    move v6, v7

    .line 197
    :cond_c
    :goto_6
    if-nez v2, :cond_d

    .line 199
    if-eqz v6, :cond_d

    .line 201
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 203
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineLeft(I)F

    .line 206
    move-result v1

    .line 207
    return v1

    .line 208
    :cond_d
    invoke-static {v10}, Lkotlin/collections/ArraysKt;->Oe([Ljava/lang/Object;)I

    .line 211
    move-result v1

    .line 212
    if-ne v2, v1, :cond_e

    .line 214
    if-nez v6, :cond_e

    .line 216
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 218
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineRight(I)F

    .line 221
    move-result v1

    .line 222
    return v1

    .line 223
    :cond_e
    if-eqz v6, :cond_f

    .line 225
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 227
    sub-int/2addr v2, v8

    .line 228
    aget-object v2, v10, v2

    .line 230
    invoke-virtual {v2}, Landroidx/compose/ui/text/android/j0$a;->g()I

    .line 233
    move-result v2

    .line 234
    invoke-virtual {v1, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 237
    move-result v1

    .line 238
    return v1

    .line 239
    :cond_f
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 241
    add-int/2addr v2, v8

    .line 242
    aget-object v2, v10, v2

    .line 244
    invoke-virtual {v2}, Landroidx/compose/ui/text/android/j0$a;->g()I

    .line 247
    move-result v2

    .line 248
    invoke-virtual {v1, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 251
    move-result v1

    .line 252
    return v1

    .line 253
    :cond_10
    if-le v1, v5, :cond_11

    .line 255
    invoke-direct {v0, v1, v4}, Landroidx/compose/ui/text/android/j0;->n(II)I

    .line 258
    move-result v1

    .line 259
    :cond_11
    move v4, v7

    .line 260
    :goto_7
    if-ge v4, v9, :cond_13

    .line 262
    aget-object v5, v10, v4

    .line 264
    invoke-virtual {v5}, Landroidx/compose/ui/text/android/j0$a;->f()I

    .line 267
    move-result v5

    .line 268
    if-ne v5, v1, :cond_12

    .line 270
    move v2, v4

    .line 271
    goto :goto_8

    .line 272
    :cond_12
    add-int/lit8 v4, v4, 0x1

    .line 274
    goto :goto_7

    .line 275
    :cond_13
    :goto_8
    aget-object v1, v10, v2

    .line 277
    if-nez p2, :cond_16

    .line 279
    invoke-virtual {v1}, Landroidx/compose/ui/text/android/j0$a;->h()Z

    .line 282
    move-result v1

    .line 283
    if-ne v6, v1, :cond_14

    .line 285
    goto :goto_9

    .line 286
    :cond_14
    if-nez v6, :cond_15

    .line 288
    move v6, v8

    .line 289
    goto :goto_9

    .line 290
    :cond_15
    move v6, v7

    .line 291
    :cond_16
    :goto_9
    if-nez v2, :cond_17

    .line 293
    if-eqz v6, :cond_17

    .line 295
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 297
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineLeft(I)F

    .line 300
    move-result v1

    .line 301
    return v1

    .line 302
    :cond_17
    invoke-static {v10}, Lkotlin/collections/ArraysKt;->Oe([Ljava/lang/Object;)I

    .line 305
    move-result v1

    .line 306
    if-ne v2, v1, :cond_18

    .line 308
    if-nez v6, :cond_18

    .line 310
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 312
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineRight(I)F

    .line 315
    move-result v1

    .line 316
    return v1

    .line 317
    :cond_18
    if-eqz v6, :cond_19

    .line 319
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 321
    sub-int/2addr v2, v8

    .line 322
    aget-object v2, v10, v2

    .line 324
    invoke-virtual {v2}, Landroidx/compose/ui/text/android/j0$a;->f()I

    .line 327
    move-result v2

    .line 328
    invoke-virtual {v1, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 331
    move-result v1

    .line 332
    return v1

    .line 333
    :cond_19
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 335
    add-int/2addr v2, v8

    .line 336
    aget-object v2, v10, v2

    .line 338
    invoke-virtual {v2}, Landroidx/compose/ui/text/android/j0$a;->f()I

    .line 341
    move-result v2

    .line 342
    invoke-virtual {v1, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 345
    move-result v1

    .line 346
    return v1

    .line 347
    :cond_1a
    :goto_a
    iget-object v2, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 349
    invoke-virtual {v2, v4}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 352
    move-result v2

    .line 353
    if-nez p2, :cond_1b

    .line 355
    if-ne v6, v2, :cond_1d

    .line 357
    :cond_1b
    if-nez v6, :cond_1c

    .line 359
    move v6, v8

    .line 360
    goto :goto_b

    .line 361
    :cond_1c
    move v6, v7

    .line 362
    :cond_1d
    :goto_b
    if-ne v1, v4, :cond_1e

    .line 364
    move v7, v6

    .line 365
    goto :goto_c

    .line 366
    :cond_1e
    if-nez v6, :cond_1f

    .line 368
    move v7, v8

    .line 369
    :cond_1f
    :goto_c
    iget-object v1, v0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 371
    if-eqz v7, :cond_20

    .line 373
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineLeft(I)F

    .line 376
    move-result v1

    .line 377
    return v1

    .line 378
    :cond_20
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineRight(I)F

    .line 381
    move-result v1

    .line 382
    return v1

    .line 383
    :cond_21
    :goto_d
    invoke-direct/range {p0 .. p2}, Landroidx/compose/ui/text/android/j0;->b(IZ)F

    .line 386
    move-result v1

    .line 387
    return v1
.end method

.method public final d()Landroid/text/Layout;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 3
    return-object v0
.end method

.method public final e(I)[Landroidx/compose/ui/text/android/j0$a;
    .locals 11
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 9
    invoke-virtual {v1, p1}, Landroid/text/Layout;->getLineEnd(I)I

    .line 12
    move-result p1

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-static {p0, v0, v2, v3, v1}, Landroidx/compose/ui/text/android/j0;->j(Landroidx/compose/ui/text/android/j0;IZILjava/lang/Object;)I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0, v1}, Landroidx/compose/ui/text/android/j0;->k(I)I

    .line 23
    move-result v4

    .line 24
    sub-int v5, v0, v4

    .line 26
    sub-int v4, p1, v4

    .line 28
    invoke-virtual {p0, v1}, Landroidx/compose/ui/text/android/j0;->a(I)Ljava/text/Bidi;

    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_3

    .line 34
    invoke-virtual {v1, v5, v4}, Ljava/text/Bidi;->createLineBidi(II)Ljava/text/Bidi;

    .line 37
    move-result-object v1

    .line 38
    if-nez v1, :cond_0

    .line 40
    goto :goto_2

    .line 41
    :cond_0
    invoke-virtual {v1}, Ljava/text/Bidi;->getRunCount()I

    .line 44
    move-result p1

    .line 45
    new-array v4, p1, [Landroidx/compose/ui/text/android/j0$a;

    .line 47
    move v5, v2

    .line 48
    :goto_0
    if-ge v5, p1, :cond_2

    .line 50
    new-instance v6, Landroidx/compose/ui/text/android/j0$a;

    .line 52
    invoke-virtual {v1, v5}, Ljava/text/Bidi;->getRunStart(I)I

    .line 55
    move-result v7

    .line 56
    add-int/2addr v7, v0

    .line 57
    invoke-virtual {v1, v5}, Ljava/text/Bidi;->getRunLimit(I)I

    .line 60
    move-result v8

    .line 61
    add-int/2addr v8, v0

    .line 62
    invoke-virtual {v1, v5}, Ljava/text/Bidi;->getRunLevel(I)I

    .line 65
    move-result v9

    .line 66
    rem-int/2addr v9, v3

    .line 67
    const/4 v10, 0x1

    .line 68
    if-ne v9, v10, :cond_1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v10, v2

    .line 72
    :goto_1
    invoke-direct {v6, v7, v8, v10}, Landroidx/compose/ui/text/android/j0$a;-><init>(IIZ)V

    .line 75
    aput-object v6, v4, v5

    .line 77
    add-int/lit8 v5, v5, 0x1

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    return-object v4

    .line 81
    :cond_3
    :goto_2
    new-instance v1, Landroidx/compose/ui/text/android/j0$a;

    .line 83
    iget-object v2, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 85
    invoke-virtual {v2, v0}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 88
    move-result v2

    .line 89
    invoke-direct {v1, v0, p1, v2}, Landroidx/compose/ui/text/android/j0$a;-><init>(IIZ)V

    .line 92
    filled-new-array {v1}, [Landroidx/compose/ui/text/android/j0$a;

    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final f(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineEnd(I)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 9
    invoke-virtual {v1, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 12
    move-result p1

    .line 13
    invoke-direct {p0, v0, p1}, Landroidx/compose/ui/text/android/j0;->n(II)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/j0;->f:I

    .line 3
    return v0
.end method

.method public final h(I)I
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Number;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final i(IZ)I
    .locals 6
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v1

    .line 7
    const/4 v4, 0x6

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static/range {v0 .. v5}, Lkotlin/collections/CollectionsKt;->A(Ljava/util/List;Ljava/lang/Comparable;IIILjava/lang/Object;)I

    .line 14
    move-result v0

    .line 15
    if-gez v0, :cond_0

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    neg-int v0, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 23
    :goto_0
    if-eqz p2, :cond_1

    .line 25
    if-lez v0, :cond_1

    .line 27
    iget-object p2, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 29
    add-int/lit8 v1, v0, -0x1

    .line 31
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object p2

    .line 35
    check-cast p2, Ljava/lang/Number;

    .line 37
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 40
    move-result p2

    .line 41
    if-ne p1, p2, :cond_1

    .line 43
    return v1

    .line 44
    :cond_1
    return v0
.end method

.method public final k(I)I
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->b:Ljava/util/List;

    .line 7
    add-int/lit8 p1, p1, -0x1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Number;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final l(C)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    if-eq p1, v0, :cond_2

    .line 5
    const/16 v0, 0xa

    .line 7
    if-eq p1, v0, :cond_2

    .line 9
    const/16 v0, 0x1680

    .line 11
    if-eq p1, v0, :cond_2

    .line 13
    const/16 v0, 0x2000

    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 18
    move-result v0

    .line 19
    if-ltz v0, :cond_0

    .line 21
    const/16 v0, 0x200a

    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 26
    move-result v0

    .line 27
    if-gtz v0, :cond_0

    .line 29
    const/16 v0, 0x2007

    .line 31
    if-ne p1, v0, :cond_2

    .line 33
    :cond_0
    const/16 v0, 0x205f

    .line 35
    if-eq p1, v0, :cond_2

    .line 37
    const/16 v0, 0x3000

    .line 39
    if-ne p1, v0, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1
.end method

.method public final m(I)Z
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/j0;->k(I)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/text/android/j0;->a:Landroid/text/Layout;

    .line 13
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 16
    move-result p1

    .line 17
    const/4 v0, -0x1

    .line 18
    if-ne p1, v0, :cond_0

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method
